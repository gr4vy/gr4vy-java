# MerchantAccounts.NetworkTokenEnrollments

## Overview

### Available Operations

* [create](#create) - Create network token enrollment
* [list](#list) - List network token enrollments
* [get](#get) - Get network token enrollment

## create

Enroll a merchant account with a card scheme for network tokens. A rejection or timeout from the provider is not an HTTP error: the enrollment is returned with a `failed` status and an `error_code`.

### Example Usage

<!-- UsageSnippet language="java" operationID="create_network_token_enrollment" method="post" path="/merchant-accounts/{merchant_account_id}/network-token-enrollments" -->
```java
package hello.world;

import com.gr4vy.sdk.Gr4vy;
import com.gr4vy.sdk.models.components.MastercardNetworkTokenEnrollmentCreate;
import com.gr4vy.sdk.models.errors.*;
import com.gr4vy.sdk.models.operations.CreateNetworkTokenEnrollmentResponse;
import java.lang.Exception;

public class Application {

    public static void main(String[] args) throws Exception {

        Gr4vy sdk = Gr4vy.builder()
                .bearerAuth(System.getenv().getOrDefault("BEARER_AUTH", ""))
            .build();

        CreateNetworkTokenEnrollmentResponse res = sdk.merchantAccounts().networkTokenEnrollments().create()
                .merchantAccountId("merchant-12345")
                .requestBody(MastercardNetworkTokenEnrollmentCreate.builder()
                    .legalName("Example Brand Ltd")
                    .displayName("Example Brand")
                    .websiteUrl("https://www.example.com")
                    .build())
                .call();

        if (res.networkTokenEnrollment().isPresent()) {
            System.out.println(res.networkTokenEnrollment().get());
        }
    }
}
```

### Parameters

| Parameter                                                                                       | Type                                                                                            | Required                                                                                        | Description                                                                                     | Example                                                                                         |
| ----------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------- |
| `merchantAccountId`                                                                             | *String*                                                                                        | :heavy_check_mark:                                                                              | The ID of the merchant account.                                                                 | merchant-12345                                                                                  |
| `requestBody`                                                                                   | [CreateNetworkTokenEnrollmentBody](../../models/operations/CreateNetworkTokenEnrollmentBody.md) | :heavy_check_mark:                                                                              | N/A                                                                                             |                                                                                                 |

### Response

**[CreateNetworkTokenEnrollmentResponse](../../models/operations/CreateNetworkTokenEnrollmentResponse.md)**

### Errors

| Error Type                        | Status Code                       | Content Type                      |
| --------------------------------- | --------------------------------- | --------------------------------- |
| models/errors/Error400            | 400                               | application/json                  |
| models/errors/Error401            | 401                               | application/json                  |
| models/errors/Error403            | 403                               | application/json                  |
| models/errors/Error404            | 404                               | application/json                  |
| models/errors/Error405            | 405                               | application/json                  |
| models/errors/Error409            | 409                               | application/json                  |
| models/errors/HTTPValidationError | 422                               | application/json                  |
| models/errors/Error425            | 425                               | application/json                  |
| models/errors/Error429            | 429                               | application/json                  |
| models/errors/Error500            | 500                               | application/json                  |
| models/errors/Error502            | 502                               | application/json                  |
| models/errors/Error504            | 504                               | application/json                  |
| models/errors/APIException        | 4XX, 5XX                          | \*/\*                             |

## list

List the network token enrollments of a merchant account, newest first.

### Example Usage

<!-- UsageSnippet language="java" operationID="list_network_token_enrollments" method="get" path="/merchant-accounts/{merchant_account_id}/network-token-enrollments" -->
```java
package hello.world;

import com.gr4vy.sdk.Gr4vy;
import com.gr4vy.sdk.models.errors.*;
import com.gr4vy.sdk.models.operations.ListNetworkTokenEnrollmentsRequest;
import com.gr4vy.sdk.models.operations.ListNetworkTokenEnrollmentsResponse;
import java.lang.Exception;

public class Application {

    public static void main(String[] args) throws Exception {

        Gr4vy sdk = Gr4vy.builder()
                .bearerAuth(System.getenv().getOrDefault("BEARER_AUTH", ""))
            .build();

        ListNetworkTokenEnrollmentsRequest req = ListNetworkTokenEnrollmentsRequest.builder()
                .merchantAccountId("merchant-12345")
                .build();


        sdk.merchantAccounts().networkTokenEnrollments().list()
                .callAsStream()
                .forEach((ListNetworkTokenEnrollmentsResponse item) -> {
                   // handle page
                });

    }
}
```

### Parameters

| Parameter                                                                                           | Type                                                                                                | Required                                                                                            | Description                                                                                         |
| --------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------- |
| `request`                                                                                           | [ListNetworkTokenEnrollmentsRequest](../../models/operations/ListNetworkTokenEnrollmentsRequest.md) | :heavy_check_mark:                                                                                  | The request object to use for the request.                                                          |

### Response

**[ListNetworkTokenEnrollmentsResponse](../../models/operations/ListNetworkTokenEnrollmentsResponse.md)**

### Errors

| Error Type                        | Status Code                       | Content Type                      |
| --------------------------------- | --------------------------------- | --------------------------------- |
| models/errors/Error400            | 400                               | application/json                  |
| models/errors/Error401            | 401                               | application/json                  |
| models/errors/Error403            | 403                               | application/json                  |
| models/errors/Error404            | 404                               | application/json                  |
| models/errors/Error405            | 405                               | application/json                  |
| models/errors/Error409            | 409                               | application/json                  |
| models/errors/HTTPValidationError | 422                               | application/json                  |
| models/errors/Error425            | 425                               | application/json                  |
| models/errors/Error429            | 429                               | application/json                  |
| models/errors/Error500            | 500                               | application/json                  |
| models/errors/Error502            | 502                               | application/json                  |
| models/errors/Error504            | 504                               | application/json                  |
| models/errors/APIException        | 4XX, 5XX                          | \*/\*                             |

## get

Get a network token enrollment of a merchant account.

### Example Usage

<!-- UsageSnippet language="java" operationID="get_network_token_enrollment" method="get" path="/merchant-accounts/{merchant_account_id}/network-token-enrollments/{network_token_enrollment_id}" -->
```java
package hello.world;

import com.gr4vy.sdk.Gr4vy;
import com.gr4vy.sdk.models.errors.*;
import com.gr4vy.sdk.models.operations.GetNetworkTokenEnrollmentResponse;
import java.lang.Exception;

public class Application {

    public static void main(String[] args) throws Exception {

        Gr4vy sdk = Gr4vy.builder()
                .bearerAuth(System.getenv().getOrDefault("BEARER_AUTH", ""))
            .build();

        GetNetworkTokenEnrollmentResponse res = sdk.merchantAccounts().networkTokenEnrollments().get()
                .merchantAccountId("merchant-12345")
                .networkTokenEnrollmentId("b0a3c3f2-6a8e-4d2e-9a43-1f6f3b1c2d10")
                .call();

        if (res.networkTokenEnrollment().isPresent()) {
            System.out.println(res.networkTokenEnrollment().get());
        }
    }
}
```

### Parameters

| Parameter                               | Type                                    | Required                                | Description                             | Example                                 |
| --------------------------------------- | --------------------------------------- | --------------------------------------- | --------------------------------------- | --------------------------------------- |
| `merchantAccountId`                     | *String*                                | :heavy_check_mark:                      | The ID of the merchant account.         | merchant-12345                          |
| `networkTokenEnrollmentId`              | *String*                                | :heavy_check_mark:                      | The ID of the network token enrollment. | b0a3c3f2-6a8e-4d2e-9a43-1f6f3b1c2d10    |

### Response

**[GetNetworkTokenEnrollmentResponse](../../models/operations/GetNetworkTokenEnrollmentResponse.md)**

### Errors

| Error Type                        | Status Code                       | Content Type                      |
| --------------------------------- | --------------------------------- | --------------------------------- |
| models/errors/Error400            | 400                               | application/json                  |
| models/errors/Error401            | 401                               | application/json                  |
| models/errors/Error403            | 403                               | application/json                  |
| models/errors/Error404            | 404                               | application/json                  |
| models/errors/Error405            | 405                               | application/json                  |
| models/errors/Error409            | 409                               | application/json                  |
| models/errors/HTTPValidationError | 422                               | application/json                  |
| models/errors/Error425            | 425                               | application/json                  |
| models/errors/Error429            | 429                               | application/json                  |
| models/errors/Error500            | 500                               | application/json                  |
| models/errors/Error502            | 502                               | application/json                  |
| models/errors/Error504            | 504                               | application/json                  |
| models/errors/APIException        | 4XX, 5XX                          | \*/\*                             |