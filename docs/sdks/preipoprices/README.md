# PreIPOPrices
(*preIPOPrices()*)

## Overview

### Available Operations

* [listPreIpoCompanyPrices](#listpreipocompanyprices) - List Pre IPO Company Prices
* [getPreIpoCompanyPrice](#getpreipocompanyprice) - Get Pre IPO Company Price

## listPreIpoCompanyPrices

Lists all price records.

 Returns a paginated list of price records with optional filtering.

### Example Usage

<!-- UsageSnippet language="java" operationID="PreIpoCompanyPrices_ListPreIpoCompanyPrices" method="get" path="/trading/v1/preIpoCompanies/{preIpoCompany_id}/prices" -->
```java
package hello.world;

import com.apexfintechsolutions.ascendsdk.SDK;
import com.apexfintechsolutions.ascendsdk.models.components.Security;
import com.apexfintechsolutions.ascendsdk.models.components.ServiceAccountCreds;
import com.apexfintechsolutions.ascendsdk.models.errors.Status;
import com.apexfintechsolutions.ascendsdk.models.operations.PreIpoCompanyPricesListPreIpoCompanyPricesResponse;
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

        PreIpoCompanyPricesListPreIpoCompanyPricesResponse res = sdk.preIPOPrices().listPreIpoCompanyPrices()
                .preIpoCompanyId("770e8400-e29b-41d4-a716-446655440002")
                .pageSize(50)
                .pageToken("ChQKEjM0NTY3ODkwMTIzNDU2Nzg5MA==")
                .filter("date >= \"2024-01-01\" && date <= \"2024-12-31\"")
                .call();

        if (res.listPreIpoCompanyPricesResponse().isPresent()) {
            // handle response
        }
    }
}
```

### Parameters

| Parameter                                                                                                                                                                                                                                                                                                                | Type                                                                                                                                                                                                                                                                                                                     | Required                                                                                                                                                                                                                                                                                                                 | Description                                                                                                                                                                                                                                                                                                              | Example                                                                                                                                                                                                                                                                                                                  |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `preIpoCompanyId`                                                                                                                                                                                                                                                                                                        | *String*                                                                                                                                                                                                                                                                                                                 | :heavy_check_mark:                                                                                                                                                                                                                                                                                                       | The preIpoCompany id.                                                                                                                                                                                                                                                                                                    | 770e8400-e29b-41d4-a716-446655440002                                                                                                                                                                                                                                                                                     |
| `pageSize`                                                                                                                                                                                                                                                                                                               | *Optional\<Integer>*                                                                                                                                                                                                                                                                                                     | :heavy_minus_sign:                                                                                                                                                                                                                                                                                                       | The maximum number of price records to return. The service may return fewer than this value. If unspecified, at most 100 records will be returned. The maximum value is 1000; values above 1000 will be coerced to 1000.                                                                                                 | 50                                                                                                                                                                                                                                                                                                                       |
| `pageToken`                                                                                                                                                                                                                                                                                                              | *Optional\<String>*                                                                                                                                                                                                                                                                                                      | :heavy_minus_sign:                                                                                                                                                                                                                                                                                                       | A page token, received from a previous `ListPreIpoCompanyPricesRequest` call. Provide this to retrieve the subsequent page. When paginating, all other parameters provided to `ListPreIpoCompanyPricesRequest` must match the call that provided the page token.                                                         | ChQKEjM0NTY3ODkwMTIzNDU2Nzg5MA==                                                                                                                                                                                                                                                                                         |
| `filter`                                                                                                                                                                                                                                                                                                                 | *Optional\<String>*                                                                                                                                                                                                                                                                                                      | :heavy_minus_sign:                                                                                                                                                                                                                                                                                                       | A CEL string to filter results. Supports filtering by:<br/> - date: Minimum date filter (YYYY-MM-DD)<br/> - date: Maximum date filter (YYYY-MM-DD)<br/><br/> Supports CEL operators: &&, <=, =><br/><br/> See the [CEL Search](https://developer.apexclearing.com/apex-fintech-solutions/docs/cel-search) guide for syntax details and examples. | date >= "2024-01-01" && date <= "2024-12-31"                                                                                                                                                                                                                                                                             |

### Response

**[PreIpoCompanyPricesListPreIpoCompanyPricesResponse](../../models/operations/PreIpoCompanyPricesListPreIpoCompanyPricesResponse.md)**

### Errors

| Error Type             | Status Code            | Content Type           |
| ---------------------- | ---------------------- | ---------------------- |
| models/errors/Status   | 400, 401, 403, 404     | application/json       |
| models/errors/Status   | 500                    | application/json       |
| models/errors/SDKError | 4XX, 5XX               | \*/\*                  |

## getPreIpoCompanyPrice

Gets price by resource name.

 Returns a single price record for the specified resource name.

### Example Usage

<!-- UsageSnippet language="java" operationID="PreIpoCompanyPrices_GetPreIpoCompanyPrice" method="get" path="/trading/v1/preIpoCompanies/{preIpoCompany_id}/prices/{price_id}" -->
```java
package hello.world;

import com.apexfintechsolutions.ascendsdk.SDK;
import com.apexfintechsolutions.ascendsdk.models.components.Security;
import com.apexfintechsolutions.ascendsdk.models.components.ServiceAccountCreds;
import com.apexfintechsolutions.ascendsdk.models.errors.Status;
import com.apexfintechsolutions.ascendsdk.models.operations.PreIpoCompanyPricesGetPreIpoCompanyPriceResponse;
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

        PreIpoCompanyPricesGetPreIpoCompanyPriceResponse res = sdk.preIPOPrices().getPreIpoCompanyPrice()
                .preIpoCompanyId("770e8400-e29b-41d4-a716-446655440002")
                .priceId("550e8400-e29b-41d4-a716-446655440000")
                .call();

        if (res.preIpoCompanyPrice().isPresent()) {
            // handle response
        }
    }
}
```

### Parameters

| Parameter                            | Type                                 | Required                             | Description                          | Example                              |
| ------------------------------------ | ------------------------------------ | ------------------------------------ | ------------------------------------ | ------------------------------------ |
| `preIpoCompanyId`                    | *String*                             | :heavy_check_mark:                   | The preIpoCompany id.                | 770e8400-e29b-41d4-a716-446655440002 |
| `priceId`                            | *String*                             | :heavy_check_mark:                   | The price id.                        | 550e8400-e29b-41d4-a716-446655440000 |

### Response

**[PreIpoCompanyPricesGetPreIpoCompanyPriceResponse](../../models/operations/PreIpoCompanyPricesGetPreIpoCompanyPriceResponse.md)**

### Errors

| Error Type             | Status Code            | Content Type           |
| ---------------------- | ---------------------- | ---------------------- |
| models/errors/Status   | 400, 401, 403, 404     | application/json       |
| models/errors/Status   | 500                    | application/json       |
| models/errors/SDKError | 4XX, 5XX               | \*/\*                  |