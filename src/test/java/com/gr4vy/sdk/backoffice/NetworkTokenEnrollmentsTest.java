package com.gr4vy.sdk.backoffice;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;

import com.gr4vy.sdk.Gr4vy;
import com.gr4vy.sdk.models.components.MastercardNetworkTokenEnrollmentCreate;
import com.gr4vy.sdk.models.operations.ListNetworkTokenEnrollmentsRequest;
import com.gr4vy.sdk.util.Fixtures;
import com.gr4vy.sdk.util.Harness;
import com.gr4vy.sdk.util.Reaches;

/**
 * E2E coverage for the network token enrollment endpoints. The feature is off in
 * the sandbox, so they answer 403. Create sends an {@code http://} website, so the
 * test never enrolls a merchant if it is turned on.
 */
class NetworkTokenEnrollmentsTest {

    @Test
    @EnabledIfEnvironmentVariable(named = "E2E", matches = "true")
    void list() {
        Gr4vy client = Harness.client();
        String maid = Harness.merchant().merchantAccountId;
        Reaches.reaches("network_token_enrollments.list", () -> client.merchantAccounts().networkTokenEnrollments().list()
                .request(ListNetworkTokenEnrollmentsRequest.builder()
                        .merchantAccountId(maid)
                        .build())
                .call());
    }

    @Test
    @EnabledIfEnvironmentVariable(named = "E2E", matches = "true")
    void create() {
        Gr4vy client = Harness.client();
        String maid = Harness.merchant().merchantAccountId;
        Reaches.reaches("network_token_enrollments.create", () -> client.merchantAccounts().networkTokenEnrollments().create()
                .merchantAccountId(maid)
                .requestBody(MastercardNetworkTokenEnrollmentCreate.builder()
                        .legalName("E2E Merchant Ltd")
                        .displayName("E2E Merchant")
                        .websiteUrl("http://example.com")
                        .build())
                .call());
    }

    @Test
    @EnabledIfEnvironmentVariable(named = "E2E", matches = "true")
    void get() {
        Gr4vy client = Harness.client();
        String maid = Harness.merchant().merchantAccountId;
        Reaches.reaches("network_token_enrollments.get", () -> client.merchantAccounts().networkTokenEnrollments().get()
                .merchantAccountId(maid)
                .networkTokenEnrollmentId(Fixtures.MISSING_ID)
                .call());
    }
}
