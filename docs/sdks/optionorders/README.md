# OptionOrders
(*optionOrders()*)

## Overview

### Available Operations

* [createOptionOrder](#createoptionorder) - Create Option Order
* [getOptionOrder](#getoptionorder) - Get Option Order
* [cancelOptionOrder](#canceloptionorder) - Cancel Option Order
* [setOptionExtraReportingData](#setoptionextrareportingdata) - Set Option Extra Reporting Data
* [reportRejectedOptionOrder](#reportrejectedoptionorder) - Report Rejected Option Order

## createOptionOrder

Creates a new option order.

 Currently only single-leg option orders are supported, but the data structures will support multi-leg orders in the future. The single-leg constraint will be repeated in this documentation, but validation rules related to the initial (future) multi-leg support are also documented.

 Upon successful submission, if the request is a duplicate, returns the existing order in its current state in the system. If the request is not a duplicate, returns the summary of the newly submitted order.

### Example Usage

<!-- UsageSnippet language="java" operationID="OptionOrderService_CreateOptionOrder" method="post" path="/trading/v1/accounts/{account_id}/optionOrders" -->
```java
package hello.world;

import com.apexfintechsolutions.ascendsdk.SDK;
import com.apexfintechsolutions.ascendsdk.models.components.*;
import com.apexfintechsolutions.ascendsdk.models.errors.Status;
import com.apexfintechsolutions.ascendsdk.models.operations.OptionOrderServiceCreateOptionOrderResponse;
import java.lang.Exception;
import java.util.List;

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

        OptionOrderServiceCreateOptionOrderResponse res = sdk.optionOrders().createOptionOrder()
                .accountId("01HBRQ5BW6ZAY4BNWP4GWRD80X")
                .optionOrderCreate(OptionOrderCreate.builder()
                    .brokerCapacity(OptionOrderCreateBrokerCapacity.AGENCY)
                    .clientOrderId("a6d5258b-6b23-478a-8145-98e79d60427a")
                    .currencyCode("USD")
                    .legs(List.of())
                    .orderDate(DateCreate.builder()
                        .build())
                    .orderType(OptionOrderCreateOrderType.LIMIT)
                    .priceDirection(PriceDirection.CREDIT)
                    .quantity(DecimalCreate.builder()
                        .build())
                    .timeInForce(OptionOrderCreateTimeInForce.DAY)
                    .build())
                .call();

        if (res.optionOrder().isPresent()) {
            // handle response
        }
    }
}
```

### Parameters

| Parameter                                                         | Type                                                              | Required                                                          | Description                                                       | Example                                                           |
| ----------------------------------------------------------------- | ----------------------------------------------------------------- | ----------------------------------------------------------------- | ----------------------------------------------------------------- | ----------------------------------------------------------------- |
| `accountId`                                                       | *String*                                                          | :heavy_check_mark:                                                | The account id.                                                   | 01HBRQ5BW6ZAY4BNWP4GWRD80X                                        |
| `optionOrderCreate`                                               | [OptionOrderCreate](../../models/components/OptionOrderCreate.md) | :heavy_check_mark:                                                | N/A                                                               |                                                                   |

### Response

**[OptionOrderServiceCreateOptionOrderResponse](../../models/operations/OptionOrderServiceCreateOptionOrderResponse.md)**

### Errors

| Error Type             | Status Code            | Content Type           |
| ---------------------- | ---------------------- | ---------------------- |
| models/errors/Status   | 400, 401, 403, 409     | application/json       |
| models/errors/Status   | 500, 503               | application/json       |
| models/errors/SDKError | 4XX, 5XX               | \*/\*                  |

## getOptionOrder

Gets an option order by option order ID.

 Upon successful submission, returns the details of the queried order.

### Example Usage

<!-- UsageSnippet language="java" operationID="OptionOrderService_GetOptionOrder" method="get" path="/trading/v1/accounts/{account_id}/optionOrders/{optionOrder_id}" -->
```java
package hello.world;

import com.apexfintechsolutions.ascendsdk.SDK;
import com.apexfintechsolutions.ascendsdk.models.components.Security;
import com.apexfintechsolutions.ascendsdk.models.components.ServiceAccountCreds;
import com.apexfintechsolutions.ascendsdk.models.errors.Status;
import com.apexfintechsolutions.ascendsdk.models.operations.OptionOrderServiceGetOptionOrderResponse;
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

        OptionOrderServiceGetOptionOrderResponse res = sdk.optionOrders().getOptionOrder()
                .accountId("01HBRQ5BW6ZAY4BNWP4GWRD80X")
                .optionOrderId("ebb0c9b5-2c74-45c9-a4ab-40596b778706")
                .call();

        if (res.optionOrder().isPresent()) {
            // handle response
        }
    }
}
```

### Parameters

| Parameter                            | Type                                 | Required                             | Description                          | Example                              |
| ------------------------------------ | ------------------------------------ | ------------------------------------ | ------------------------------------ | ------------------------------------ |
| `accountId`                          | *String*                             | :heavy_check_mark:                   | The account id.                      | 01HBRQ5BW6ZAY4BNWP4GWRD80X           |
| `optionOrderId`                      | *String*                             | :heavy_check_mark:                   | The optionOrder id.                  | ebb0c9b5-2c74-45c9-a4ab-40596b778706 |

### Response

**[OptionOrderServiceGetOptionOrderResponse](../../models/operations/OptionOrderServiceGetOptionOrderResponse.md)**

### Errors

| Error Type             | Status Code            | Content Type           |
| ---------------------- | ---------------------- | ---------------------- |
| models/errors/Status   | 400, 401, 403, 404     | application/json       |
| models/errors/Status   | 500, 503               | application/json       |
| models/errors/SDKError | 4XX, 5XX               | \*/\*                  |

## cancelOptionOrder

Submits an order cancellation request by option order ID. Confirmation of order cancellation requests are provided through asynchronous events.

 Upon successful submission, returns the details of the order pending cancellation.

### Example Usage

<!-- UsageSnippet language="java" operationID="OptionOrderService_CancelOptionOrder" method="post" path="/trading/v1/accounts/{account_id}/optionOrders/{optionOrder_id}:cancel" -->
```java
package hello.world;

import com.apexfintechsolutions.ascendsdk.SDK;
import com.apexfintechsolutions.ascendsdk.models.components.*;
import com.apexfintechsolutions.ascendsdk.models.errors.Status;
import com.apexfintechsolutions.ascendsdk.models.operations.OptionOrderServiceCancelOptionOrderResponse;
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

        OptionOrderServiceCancelOptionOrderResponse res = sdk.optionOrders().cancelOptionOrder()
                .accountId("01HBRQ5BW6ZAY4BNWP4GWRD80X")
                .optionOrderId("ebb0c9b5-2c74-45c9-a4ab-40596b778706")
                .cancelOptionOrderRequestCreate(CancelOptionOrderRequestCreate.builder()
                    .name("accounts/01HBRQ5BW6ZAY4BNWP4GWRD80X/optionOrders/ebb0c9b5-2c74-45c9-a4ab-40596b778706")
                    .build())
                .call();

        if (res.optionOrder().isPresent()) {
            // handle response
        }
    }
}
```

### Parameters

| Parameter                                                                                   | Type                                                                                        | Required                                                                                    | Description                                                                                 | Example                                                                                     |
| ------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------- |
| `accountId`                                                                                 | *String*                                                                                    | :heavy_check_mark:                                                                          | The account id.                                                                             | 01HBRQ5BW6ZAY4BNWP4GWRD80X                                                                  |
| `optionOrderId`                                                                             | *String*                                                                                    | :heavy_check_mark:                                                                          | The optionOrder id.                                                                         | ebb0c9b5-2c74-45c9-a4ab-40596b778706                                                        |
| `cancelOptionOrderRequestCreate`                                                            | [CancelOptionOrderRequestCreate](../../models/components/CancelOptionOrderRequestCreate.md) | :heavy_check_mark:                                                                          | N/A                                                                                         |                                                                                             |

### Response

**[OptionOrderServiceCancelOptionOrderResponse](../../models/operations/OptionOrderServiceCancelOptionOrderResponse.md)**

### Errors

| Error Type             | Status Code            | Content Type           |
| ---------------------- | ---------------------- | ---------------------- |
| models/errors/Status   | 400, 401, 403, 404     | application/json       |
| models/errors/Status   | 500, 503               | application/json       |
| models/errors/SDKError | 4XX, 5XX               | \*/\*                  |

## setOptionExtraReportingData

Sets post-cancel reporting data for an option order.

 The option order must be in a canceled or pending_cancel state. Requires the option order resource name and the cancel_confirmed_time. If cancel_confirmed_time has already been set by a prior call, the existing value is preserved and the response reflects the original value.

### Example Usage

<!-- UsageSnippet language="java" operationID="OptionOrderService_SetOptionExtraReportingData" method="post" path="/trading/v1/accounts/{account_id}/optionOrders/{optionOrder_id}:setExtraReportingData" -->
```java
package hello.world;

import com.apexfintechsolutions.ascendsdk.SDK;
import com.apexfintechsolutions.ascendsdk.models.components.*;
import com.apexfintechsolutions.ascendsdk.models.errors.Status;
import com.apexfintechsolutions.ascendsdk.models.operations.OptionOrderServiceSetOptionExtraReportingDataResponse;
import java.lang.Exception;
import java.time.OffsetDateTime;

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

        OptionOrderServiceSetOptionExtraReportingDataResponse res = sdk.optionOrders().setOptionExtraReportingData()
                .accountId("01HBRQ5BW6ZAY4BNWP4GWRD80X")
                .optionOrderId("ebb0c9b5-2c74-45c9-a4ab-40596b778706")
                .setOptionExtraReportingDataRequestCreate(SetOptionExtraReportingDataRequestCreate.builder()
                    .cancelConfirmedTime(OffsetDateTime.parse("2025-12-13T15:28:17.262732Z"))
                    .name("accounts/01HBRQ5BW6ZAY4BNWP4GWRD80X/optionOrders/ebb0c9b5-2c74-45c9-a4ab-40596b778706")
                    .build())
                .call();

        if (res.optionOrder().isPresent()) {
            // handle response
        }
    }
}
```

### Parameters

| Parameter                                                                                                       | Type                                                                                                            | Required                                                                                                        | Description                                                                                                     | Example                                                                                                         |
| --------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------- |
| `accountId`                                                                                                     | *String*                                                                                                        | :heavy_check_mark:                                                                                              | The account id.                                                                                                 | 01HBRQ5BW6ZAY4BNWP4GWRD80X                                                                                      |
| `optionOrderId`                                                                                                 | *String*                                                                                                        | :heavy_check_mark:                                                                                              | The optionOrder id.                                                                                             | ebb0c9b5-2c74-45c9-a4ab-40596b778706                                                                            |
| `setOptionExtraReportingDataRequestCreate`                                                                      | [SetOptionExtraReportingDataRequestCreate](../../models/components/SetOptionExtraReportingDataRequestCreate.md) | :heavy_check_mark:                                                                                              | N/A                                                                                                             |                                                                                                                 |

### Response

**[OptionOrderServiceSetOptionExtraReportingDataResponse](../../models/operations/OptionOrderServiceSetOptionExtraReportingDataResponse.md)**

### Errors

| Error Type             | Status Code            | Content Type           |
| ---------------------- | ---------------------- | ---------------------- |
| models/errors/Status   | 400, 401, 403, 404     | application/json       |
| models/errors/Status   | 500, 503               | application/json       |
| models/errors/SDKError | 4XX, 5XX               | \*/\*                  |

## reportRejectedOptionOrder

Reports an option order that was rejected before an Apex order ID was assigned, so Apex can file a CAT report on the correspondent's behalf.

 Use this when no Apex order ID exists — either because the option order never reached Apex (e.g., connectivity failure) or because Apex rejected it synchronously at the API layer. If the option order exists in Apex's system (any status), use SetOptionExtraReportingData instead. For non-option orders, use OrderService.ReportRejectedOrder instead.

### Example Usage

<!-- UsageSnippet language="java" operationID="OptionOrderService_ReportRejectedOptionOrder" method="post" path="/trading/v1/accounts/{account_id}/optionOrders:reportRejected" -->
```java
package hello.world;

import com.apexfintechsolutions.ascendsdk.SDK;
import com.apexfintechsolutions.ascendsdk.models.components.*;
import com.apexfintechsolutions.ascendsdk.models.errors.Status;
import com.apexfintechsolutions.ascendsdk.models.operations.OptionOrderServiceReportRejectedOptionOrderResponse;
import java.lang.Exception;
import java.time.OffsetDateTime;
import java.util.List;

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

        OptionOrderServiceReportRejectedOptionOrderResponse res = sdk.optionOrders().reportRejectedOptionOrder()
                .accountId("01HBRQ5BW6ZAY4BNWP4GWRD80X")
                .reportRejectedOptionOrderRequestCreate(ReportRejectedOptionOrderRequestCreate.builder()
                    .cancelConfirmedTime(OffsetDateTime.parse("2026-08-11T14:30:00.900Z"))
                    .optionOrder(OptionOrderCreate.builder()
                        .brokerCapacity(OptionOrderCreateBrokerCapacity.AGENCY)
                        .clientOrderId("a6d5258b-6b23-478a-8145-98e79d60427a")
                        .currencyCode("USD")
                        .legs(List.of(
                            OptionOrderLegCreate.builder()
                                .assetType(OptionOrderLegCreateAssetType.OPTION)
                                .identifier("SBUX250221C00084000")
                                .identifierType(OptionOrderLegCreateIdentifierType.OSI)
                                .ratioQuantity(1)
                                .side(OptionOrderLegCreateSide.SELL)
                                .sideModifier(SideModifier.OPEN)
                                .build()))
                        .orderDate(DateCreate.builder()
                            .build())
                        .orderType(OptionOrderCreateOrderType.LIMIT)
                        .priceDirection(PriceDirection.CREDIT)
                        .quantity(DecimalCreate.builder()
                            .build())
                        .timeInForce(OptionOrderCreateTimeInForce.DAY)
                        .build())
                    .parent("accounts/01HBRQ5BW6ZAY4BNWP4GWRD80X")
                    .rejectInitiator(ReportRejectedOptionOrderRequestCreateRejectInitiator.FIRM)
                    .build())
                .call();

        if (res.reportRejectedOptionOrderResponse().isPresent()) {
            // handle response
        }
    }
}
```

### Parameters

| Parameter                                                                                                   | Type                                                                                                        | Required                                                                                                    | Description                                                                                                 | Example                                                                                                     |
| ----------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------- |
| `accountId`                                                                                                 | *String*                                                                                                    | :heavy_check_mark:                                                                                          | The account id.                                                                                             | 01HBRQ5BW6ZAY4BNWP4GWRD80X                                                                                  |
| `reportRejectedOptionOrderRequestCreate`                                                                    | [ReportRejectedOptionOrderRequestCreate](../../models/components/ReportRejectedOptionOrderRequestCreate.md) | :heavy_check_mark:                                                                                          | N/A                                                                                                         |                                                                                                             |

### Response

**[OptionOrderServiceReportRejectedOptionOrderResponse](../../models/operations/OptionOrderServiceReportRejectedOptionOrderResponse.md)**

### Errors

| Error Type             | Status Code            | Content Type           |
| ---------------------- | ---------------------- | ---------------------- |
| models/errors/Status   | 400, 401, 403, 409     | application/json       |
| models/errors/Status   | 500, 503               | application/json       |
| models/errors/SDKError | 4XX, 5XX               | \*/\*                  |