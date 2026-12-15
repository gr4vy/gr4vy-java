package com.gr4vy.sdk.backoffice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;

import com.gr4vy.sdk.Gr4vy;
import com.gr4vy.sdk.models.components.CardScheme;
import com.gr4vy.sdk.models.components.MastercardNetworkTokenEnrollmentCreate;
import com.gr4vy.sdk.models.components.MerchantAccountCreate;
import com.gr4vy.sdk.models.components.NetworkTokenEnrollment;
import com.gr4vy.sdk.models.components.NetworkTokenEnrollmentStatus;
import com.gr4vy.sdk.models.operations.ListNetworkTokenEnrollmentsRequest;
import com.gr4vy.sdk.util.Harness;

/**
 * E2E coverage for the network token enrollment endpoints. It enrolls a merchant
 * of its own, because an enrollment turns on network tokens for the whole
 * merchant account. The sandbox simulates the card scheme.
 */
class NetworkTokenEnrollmentsTest {

    @Test
    @EnabledIfEnvironmentVariable(named = "E2E", matches = "true")
    void createListAndGet() throws Exception {
        Gr4vy client = Harness.client();
        String maid = UUID.randomUUID().toString().substring(0, 8);
        Harness.trackMerchantAccount(maid, Harness.merchant().privateKey);
        client.merchantAccounts().create()
                .request(MerchantAccountCreate.builder()
                        .id(maid)
                        .displayName(maid)
                        .build())
                .call();

        NetworkTokenEnrollment created = client.merchantAccounts().networkTokenEnrollments().create()
                .merchantAccountId(maid)
                .requestBody(MastercardNetworkTokenEnrollmentCreate.builder()
                        .legalName("E2E Merchant Ltd")
                        .displayName("E2E Merchant")
                        .websiteUrl("https://www.example.com")
                        .build())
                .call()
                .networkTokenEnrollment()
                .orElseThrow(() -> new IllegalStateException("create returned no enrollment"));
        assertEquals(CardScheme.MASTERCARD, created.scheme());
        assertEquals(NetworkTokenEnrollmentStatus.SUCCEEDED, created.status());

        List<NetworkTokenEnrollment> items = client.merchantAccounts().networkTokenEnrollments().list()
                .request(ListNetworkTokenEnrollmentsRequest.builder()
                        .merchantAccountId(maid)
                        .build())
                .call()
                .networkTokenEnrollments()
                .orElseThrow(() -> new IllegalStateException("list returned no page"))
                .items();
        assertEquals(1, items.size());
        assertEquals(created.id(), items.get(0).id());

        NetworkTokenEnrollment fetched = client.merchantAccounts().networkTokenEnrollments().get()
                .merchantAccountId(maid)
                .networkTokenEnrollmentId(created.id())
                .call()
                .networkTokenEnrollment()
                .orElseThrow(() -> new IllegalStateException("get returned no enrollment"));
        assertEquals(created.id(), fetched.id());
    }
}
