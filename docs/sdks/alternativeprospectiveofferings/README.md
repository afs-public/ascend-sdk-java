# AlternativeProspectiveOfferings
(*alternativeProspectiveOfferings()*)

## Overview

### Available Operations

* [listAlternativeProspectiveOfferings](#listalternativeprospectiveofferings) - List Prospective Offerings
* [getAlternativeProspectiveOffering](#getalternativeprospectiveoffering) - Get Prospective Offering

## listAlternativeProspectiveOfferings

Lists Prospective Offerings.

### Example Usage

<!-- UsageSnippet language="java" operationID="AlternativeProspectiveOfferings_ListAlternativeProspectiveOfferings" method="get" path="/trading/v1/alternativeProspectiveOfferings" -->
```java
package hello.world;

import com.apexfintechsolutions.ascendsdk.SDK;
import com.apexfintechsolutions.ascendsdk.models.components.Security;
import com.apexfintechsolutions.ascendsdk.models.components.ServiceAccountCreds;
import com.apexfintechsolutions.ascendsdk.models.errors.Status;
import com.apexfintechsolutions.ascendsdk.models.operations.AlternativeProspectiveOfferingsListAlternativeProspectiveOfferingsResponse;
import java.lang.Exception;

public class Application {

    public static void main(String[] args) throws Status, Status, Exception {

        SDK sdk = SDK.builder()
                .security(Security.builder()
                    .apiKey("ABCDEFGHIJ0123456789abcdefghij0123456789")
                    .serviceAccountCreds(ServiceAccountCreds.builder()
                        .privateKey("-----BEGIN PRIVATE KEY--{OMITTED FOR BREVITY}")
                        .name("FinFirm")
                        .organization("correspondents/00000000-0000-0000-0000-000000000000")
                        .type("serviceAccount")
                        .build())
                    .build())
            .build();

        AlternativeProspectiveOfferingsListAlternativeProspectiveOfferingsResponse res = sdk.alternativeProspectiveOfferings().listAlternativeProspectiveOfferings()
                .pageSize(50)
                .pageToken("eyJzaXplIjoxMCwib2Zmc2V0IjoxMDAsInBhcmVudElkIjoicGFyZW50SWQifQ==")
                .call();

        if (res.listAlternativeProspectiveOfferingsResponse().isPresent()) {
            // handle response
        }
    }
}
```

### Parameters

| Parameter                                                                                                                                                                                                                                                                                | Type                                                                                                                                                                                                                                                                                     | Required                                                                                                                                                                                                                                                                                 | Description                                                                                                                                                                                                                                                                              | Example                                                                                                                                                                                                                                                                                  |
| ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `pageSize`                                                                                                                                                                                                                                                                               | *Optional\<Integer>*                                                                                                                                                                                                                                                                     | :heavy_minus_sign:                                                                                                                                                                                                                                                                       | The maximum number of Prospective Offerings to return. The service may return fewer than this value. If unspecified, at most 100 Prospective Offerings will be returned. The maximum value is 100; values above 100 will be coerced to 100.                                              | 50                                                                                                                                                                                                                                                                                       |
| `pageToken`                                                                                                                                                                                                                                                                              | *Optional\<String>*                                                                                                                                                                                                                                                                      | :heavy_minus_sign:                                                                                                                                                                                                                                                                       | A page token, received from a previous `ListAlternativeProspectiveOfferingsRequest` call. Provide this to retrieve the subsequent page. When paginating, all other parameters provided to `ListAlternativeProspectiveOfferingsRequest` must match the call that provided the page token. | eyJzaXplIjoxMCwib2Zmc2V0IjoxMDAsInBhcmVudElkIjoicGFyZW50SWQifQ==                                                                                                                                                                                                                         |

### Response

**[AlternativeProspectiveOfferingsListAlternativeProspectiveOfferingsResponse](../../models/operations/AlternativeProspectiveOfferingsListAlternativeProspectiveOfferingsResponse.md)**

### Errors

| Error Type             | Status Code            | Content Type           |
| ---------------------- | ---------------------- | ---------------------- |
| models/errors/Status   | 400, 401, 403          | application/json       |
| models/errors/Status   | 500                    | application/json       |
| models/errors/SDKError | 4XX, 5XX               | \*/\*                  |

## getAlternativeProspectiveOffering

Gets a Prospective Offering.

### Example Usage

<!-- UsageSnippet language="java" operationID="AlternativeProspectiveOfferings_GetAlternativeProspectiveOffering" method="get" path="/trading/v1/alternativeProspectiveOfferings/{alternativeProspectiveOffering_id}" -->
```java
package hello.world;

import com.apexfintechsolutions.ascendsdk.SDK;
import com.apexfintechsolutions.ascendsdk.models.components.Security;
import com.apexfintechsolutions.ascendsdk.models.components.ServiceAccountCreds;
import com.apexfintechsolutions.ascendsdk.models.errors.Status;
import com.apexfintechsolutions.ascendsdk.models.operations.AlternativeProspectiveOfferingsGetAlternativeProspectiveOfferingResponse;
import java.lang.Exception;

public class Application {

    public static void main(String[] args) throws Status, Status, Exception {

        SDK sdk = SDK.builder()
                .security(Security.builder()
                    .apiKey("ABCDEFGHIJ0123456789abcdefghij0123456789")
                    .serviceAccountCreds(ServiceAccountCreds.builder()
                        .privateKey("-----BEGIN PRIVATE KEY--{OMITTED FOR BREVITY}")
                        .name("FinFirm")
                        .organization("correspondents/00000000-0000-0000-0000-000000000000")
                        .type("serviceAccount")
                        .build())
                    .build())
            .build();

        AlternativeProspectiveOfferingsGetAlternativeProspectiveOfferingResponse res = sdk.alternativeProspectiveOfferings().getAlternativeProspectiveOffering()
                .alternativeProspectiveOfferingId("3fa85f64-5717-4562-b3fc-2c963f66afa6")
                .call();

        if (res.alternativeProspectiveOffering().isPresent()) {
            // handle response
        }
    }
}
```

### Parameters

| Parameter                              | Type                                   | Required                               | Description                            | Example                                |
| -------------------------------------- | -------------------------------------- | -------------------------------------- | -------------------------------------- | -------------------------------------- |
| `alternativeProspectiveOfferingId`     | *String*                               | :heavy_check_mark:                     | The alternativeProspectiveOffering id. | 3fa85f64-5717-4562-b3fc-2c963f66afa6   |

### Response

**[AlternativeProspectiveOfferingsGetAlternativeProspectiveOfferingResponse](../../models/operations/AlternativeProspectiveOfferingsGetAlternativeProspectiveOfferingResponse.md)**

### Errors

| Error Type             | Status Code            | Content Type           |
| ---------------------- | ---------------------- | ---------------------- |
| models/errors/Status   | 400, 401, 403, 404     | application/json       |
| models/errors/Status   | 500                    | application/json       |
| models/errors/SDKError | 4XX, 5XX               | \*/\*                  |