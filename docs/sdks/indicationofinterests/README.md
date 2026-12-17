# IndicationOfInterests
(*indicationOfInterests()*)

## Overview

### Available Operations

* [createIndicationOfInterest](#createindicationofinterest) - Create Indication of Interest
* [listIndicationOfInterests](#listindicationofinterests) - List Indication of Interests
* [getIndicationOfInterest](#getindicationofinterest) - Get Indication of Interest
* [updateIndicationOfInterest](#updateindicationofinterest) - Update Indication of Interest
* [deleteIndicationOfInterest](#deleteindicationofinterest) - Delete Indication of Interest

## createIndicationOfInterest

Creates an Indication of Interest.

### Example Usage

<!-- UsageSnippet language="java" operationID="IndicationOfInterests_CreateIndicationOfInterest" method="post" path="/trading/v1/accounts/{account_id}/indicationOfInterests" -->
```java
package hello.world;

import com.apexfintechsolutions.ascendsdk.SDK;
import com.apexfintechsolutions.ascendsdk.models.components.*;
import com.apexfintechsolutions.ascendsdk.models.errors.Status;
import com.apexfintechsolutions.ascendsdk.models.operations.IndicationOfInterestsCreateIndicationOfInterestResponse;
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

        IndicationOfInterestsCreateIndicationOfInterestResponse res = sdk.indicationOfInterests().createIndicationOfInterest()
                .accountId("01JR8YQT40WAQT8S95ZQGS1QN0")
                .indicationOfInterestCreate(IndicationOfInterestCreate.builder()
                    .amount(DecimalCreate.builder()
                        .build())
                    .companyId("3fa85f64-5717-4562-b3fc-2c963f66afa6")
                    .offeringType(OfferingType.PRE_IPO_COMPANY)
                    .build())
                .call();

        if (res.indicationOfInterest().isPresent()) {
            // handle response
        }
    }
}
```

### Parameters

| Parameter                                                                           | Type                                                                                | Required                                                                            | Description                                                                         | Example                                                                             |
| ----------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------- |
| `accountId`                                                                         | *String*                                                                            | :heavy_check_mark:                                                                  | The account id.                                                                     | 01JR8YQT40WAQT8S95ZQGS1QN0                                                          |
| `indicationOfInterestCreate`                                                        | [IndicationOfInterestCreate](../../models/components/IndicationOfInterestCreate.md) | :heavy_check_mark:                                                                  | N/A                                                                                 |                                                                                     |

### Response

**[IndicationOfInterestsCreateIndicationOfInterestResponse](../../models/operations/IndicationOfInterestsCreateIndicationOfInterestResponse.md)**

### Errors

| Error Type             | Status Code            | Content Type           |
| ---------------------- | ---------------------- | ---------------------- |
| models/errors/Status   | 400, 401, 403, 409     | application/json       |
| models/errors/Status   | 500                    | application/json       |
| models/errors/SDKError | 4XX, 5XX               | \*/\*                  |

## listIndicationOfInterests

Lists Indication of Interests.

### Example Usage

<!-- UsageSnippet language="java" operationID="IndicationOfInterests_ListIndicationOfInterests" method="get" path="/trading/v1/accounts/{account_id}/indicationOfInterests" -->
```java
package hello.world;

import com.apexfintechsolutions.ascendsdk.SDK;
import com.apexfintechsolutions.ascendsdk.models.components.Security;
import com.apexfintechsolutions.ascendsdk.models.components.ServiceAccountCreds;
import com.apexfintechsolutions.ascendsdk.models.errors.Status;
import com.apexfintechsolutions.ascendsdk.models.operations.IndicationOfInterestsListIndicationOfInterestsResponse;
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

        IndicationOfInterestsListIndicationOfInterestsResponse res = sdk.indicationOfInterests().listIndicationOfInterests()
                .accountId("01JR8YQT40WAQT8S95ZQGS1QN0")
                .pageSize(50)
                .pageToken("eyJzaXplIjoxMCwib2Zmc2V0IjoxMDAsInBhcmVudElkIjoicGFyZW50SWQifQ==")
                .call();

        if (res.listIndicationOfInterestsResponse().isPresent()) {
            // handle response
        }
    }
}
```

### Parameters

| Parameter                                                                                                                                                                                                                                                            | Type                                                                                                                                                                                                                                                                 | Required                                                                                                                                                                                                                                                             | Description                                                                                                                                                                                                                                                          | Example                                                                                                                                                                                                                                                              |
| -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `accountId`                                                                                                                                                                                                                                                          | *String*                                                                                                                                                                                                                                                             | :heavy_check_mark:                                                                                                                                                                                                                                                   | The account id.                                                                                                                                                                                                                                                      | 01JR8YQT40WAQT8S95ZQGS1QN0                                                                                                                                                                                                                                           |
| `pageSize`                                                                                                                                                                                                                                                           | *Optional\<Integer>*                                                                                                                                                                                                                                                 | :heavy_minus_sign:                                                                                                                                                                                                                                                   | The maximum number of Indication of Interests to return. The service may return fewer than this value. If unspecified, at most 100 Indication of Interests will be returned. The maximum value is 100; values above 100 will be coerced to 100.                      | 50                                                                                                                                                                                                                                                                   |
| `pageToken`                                                                                                                                                                                                                                                          | *Optional\<String>*                                                                                                                                                                                                                                                  | :heavy_minus_sign:                                                                                                                                                                                                                                                   | A page token, received from a previous `ListIndicationOfInterestsRequest` call. Provide this to retrieve the subsequent page. When paginating, all other parameters provided to `ListIndicationOfInterestsRequest` must match the call that provided the page token. | eyJzaXplIjoxMCwib2Zmc2V0IjoxMDAsInBhcmVudElkIjoicGFyZW50SWQifQ==                                                                                                                                                                                                     |

### Response

**[IndicationOfInterestsListIndicationOfInterestsResponse](../../models/operations/IndicationOfInterestsListIndicationOfInterestsResponse.md)**

### Errors

| Error Type             | Status Code            | Content Type           |
| ---------------------- | ---------------------- | ---------------------- |
| models/errors/Status   | 400, 401, 403          | application/json       |
| models/errors/Status   | 500                    | application/json       |
| models/errors/SDKError | 4XX, 5XX               | \*/\*                  |

## getIndicationOfInterest

Gets an Indication of Interest.

### Example Usage

<!-- UsageSnippet language="java" operationID="IndicationOfInterests_GetIndicationOfInterest" method="get" path="/trading/v1/accounts/{account_id}/indicationOfInterests/{indicationOfInterest_id}" -->
```java
package hello.world;

import com.apexfintechsolutions.ascendsdk.SDK;
import com.apexfintechsolutions.ascendsdk.models.components.Security;
import com.apexfintechsolutions.ascendsdk.models.components.ServiceAccountCreds;
import com.apexfintechsolutions.ascendsdk.models.errors.Status;
import com.apexfintechsolutions.ascendsdk.models.operations.IndicationOfInterestsGetIndicationOfInterestResponse;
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

        IndicationOfInterestsGetIndicationOfInterestResponse res = sdk.indicationOfInterests().getIndicationOfInterest()
                .accountId("01JR8YQT40WAQT8S95ZQGS1QN0")
                .indicationOfInterestId("3fa85f64-5717-4562-b3fc-2c963f66afa6")
                .call();

        if (res.indicationOfInterest().isPresent()) {
            // handle response
        }
    }
}
```

### Parameters

| Parameter                            | Type                                 | Required                             | Description                          | Example                              |
| ------------------------------------ | ------------------------------------ | ------------------------------------ | ------------------------------------ | ------------------------------------ |
| `accountId`                          | *String*                             | :heavy_check_mark:                   | The account id.                      | 01JR8YQT40WAQT8S95ZQGS1QN0           |
| `indicationOfInterestId`             | *String*                             | :heavy_check_mark:                   | The indicationOfInterest id.         | 3fa85f64-5717-4562-b3fc-2c963f66afa6 |

### Response

**[IndicationOfInterestsGetIndicationOfInterestResponse](../../models/operations/IndicationOfInterestsGetIndicationOfInterestResponse.md)**

### Errors

| Error Type             | Status Code            | Content Type           |
| ---------------------- | ---------------------- | ---------------------- |
| models/errors/Status   | 400, 401, 403, 404     | application/json       |
| models/errors/Status   | 500                    | application/json       |
| models/errors/SDKError | 4XX, 5XX               | \*/\*                  |

## updateIndicationOfInterest

Updates an Indication of Interest.

### Example Usage

<!-- UsageSnippet language="java" operationID="IndicationOfInterests_UpdateIndicationOfInterest" method="patch" path="/trading/v1/accounts/{account_id}/indicationOfInterests/{indicationOfInterest_id}" -->
```java
package hello.world;

import com.apexfintechsolutions.ascendsdk.SDK;
import com.apexfintechsolutions.ascendsdk.models.components.*;
import com.apexfintechsolutions.ascendsdk.models.errors.Status;
import com.apexfintechsolutions.ascendsdk.models.operations.IndicationOfInterestsUpdateIndicationOfInterestResponse;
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

        IndicationOfInterestsUpdateIndicationOfInterestResponse res = sdk.indicationOfInterests().updateIndicationOfInterest()
                .accountId("01JR8YQT40WAQT8S95ZQGS1QN0")
                .indicationOfInterestId("3fa85f64-5717-4562-b3fc-2c963f66afa6")
                .updateMask("[object Object]")
                .indicationOfInterestUpdate(IndicationOfInterestUpdate.builder()
                    .build())
                .call();

        if (res.indicationOfInterest().isPresent()) {
            // handle response
        }
    }
}
```

### Parameters

| Parameter                                                                           | Type                                                                                | Required                                                                            | Description                                                                         | Example                                                                             |
| ----------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------- |
| `accountId`                                                                         | *String*                                                                            | :heavy_check_mark:                                                                  | The account id.                                                                     | 01JR8YQT40WAQT8S95ZQGS1QN0                                                          |
| `indicationOfInterestId`                                                            | *String*                                                                            | :heavy_check_mark:                                                                  | The indicationOfInterest id.                                                        | 3fa85f64-5717-4562-b3fc-2c963f66afa6                                                |
| `updateMask`                                                                        | *Optional\<String>*                                                                 | :heavy_minus_sign:                                                                  | The list of fields to update. The only updatable field is `amount`.                 | {<br/>"update_mask": "amount"<br/>}                                                 |
| `indicationOfInterestUpdate`                                                        | [IndicationOfInterestUpdate](../../models/components/IndicationOfInterestUpdate.md) | :heavy_check_mark:                                                                  | N/A                                                                                 |                                                                                     |

### Response

**[IndicationOfInterestsUpdateIndicationOfInterestResponse](../../models/operations/IndicationOfInterestsUpdateIndicationOfInterestResponse.md)**

### Errors

| Error Type             | Status Code            | Content Type           |
| ---------------------- | ---------------------- | ---------------------- |
| models/errors/Status   | 400, 401, 403, 404     | application/json       |
| models/errors/Status   | 500                    | application/json       |
| models/errors/SDKError | 4XX, 5XX               | \*/\*                  |

## deleteIndicationOfInterest

Deletes an Indication of Interest.

### Example Usage

<!-- UsageSnippet language="java" operationID="IndicationOfInterests_DeleteIndicationOfInterest" method="delete" path="/trading/v1/accounts/{account_id}/indicationOfInterests/{indicationOfInterest_id}" -->
```java
package hello.world;

import com.apexfintechsolutions.ascendsdk.SDK;
import com.apexfintechsolutions.ascendsdk.models.components.Security;
import com.apexfintechsolutions.ascendsdk.models.components.ServiceAccountCreds;
import com.apexfintechsolutions.ascendsdk.models.errors.Status;
import com.apexfintechsolutions.ascendsdk.models.operations.IndicationOfInterestsDeleteIndicationOfInterestResponse;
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

        IndicationOfInterestsDeleteIndicationOfInterestResponse res = sdk.indicationOfInterests().deleteIndicationOfInterest()
                .accountId("01JR8YQT40WAQT8S95ZQGS1QN0")
                .indicationOfInterestId("3fa85f64-5717-4562-b3fc-2c963f66afa6")
                .call();

        // handle response
    }
}
```

### Parameters

| Parameter                            | Type                                 | Required                             | Description                          | Example                              |
| ------------------------------------ | ------------------------------------ | ------------------------------------ | ------------------------------------ | ------------------------------------ |
| `accountId`                          | *String*                             | :heavy_check_mark:                   | The account id.                      | 01JR8YQT40WAQT8S95ZQGS1QN0           |
| `indicationOfInterestId`             | *String*                             | :heavy_check_mark:                   | The indicationOfInterest id.         | 3fa85f64-5717-4562-b3fc-2c963f66afa6 |

### Response

**[IndicationOfInterestsDeleteIndicationOfInterestResponse](../../models/operations/IndicationOfInterestsDeleteIndicationOfInterestResponse.md)**

### Errors

| Error Type             | Status Code            | Content Type           |
| ---------------------- | ---------------------- | ---------------------- |
| models/errors/Status   | 400, 401, 403, 404     | application/json       |
| models/errors/Status   | 500                    | application/json       |
| models/errors/SDKError | 4XX, 5XX               | \*/\*                  |