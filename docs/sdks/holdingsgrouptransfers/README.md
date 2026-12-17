# HoldingsGroupTransfers
(*holdingsGroupTransfers()*)

## Overview

### Available Operations

* [createHoldingsGroupDeposit](#createholdingsgroupdeposit) - Create Holdings Group Deposit
* [getHoldingsGroupDeposit](#getholdingsgroupdeposit) - Get Holdings Group Deposit
* [cancelHoldingsGroupDeposit](#cancelholdingsgroupdeposit) - Cancel Holdings Group Deposit
* [createHoldingsGroupWithdrawal](#createholdingsgroupwithdrawal) - Create Holdings Group Withdrawal
* [getHoldingsGroupWithdrawal](#getholdingsgroupwithdrawal) - Get Holdings Group Withdrawal
* [cancelHoldingsGroupWithdrawal](#cancelholdingsgroupwithdrawal) - Cancel Holdings Group Withdrawal
* [locateHoldingsGroupReport](#locateholdingsgroupreport) - Locate Holdings Group Report

## createHoldingsGroupDeposit

Creates a Holdings Group deposit

### Example Usage

<!-- UsageSnippet language="java" operationID="HoldingsGroupDeposits_CreateHoldingsGroupDeposit" method="post" path="/transfers/v1/holdingsGroups/{holdingsGroup_id}/deposits" -->
```java
package hello.world;

import com.apexfintechsolutions.ascendsdk.SDK;
import com.apexfintechsolutions.ascendsdk.models.components.*;
import com.apexfintechsolutions.ascendsdk.models.errors.Status;
import com.apexfintechsolutions.ascendsdk.models.operations.HoldingsGroupDepositsCreateHoldingsGroupDepositResponse;
import java.lang.Exception;

public class Application {

    public static void main(String[] args) throws Status, Exception {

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

        HoldingsGroupDepositsCreateHoldingsGroupDepositResponse res = sdk.holdingsGroupTransfers().createHoldingsGroupDeposit()
                .holdingsGroupId("01H8FB90ZRRFWXB4XC2JPJ1D4Y")
                .holdingsGroupDepositCreate(HoldingsGroupDepositCreate.builder()
                    .amount(DecimalCreate.builder()
                        .build())
                    .clientTransferId("ABC-123")
                    .build())
                .call();

        if (res.holdingsGroupDeposit().isPresent()) {
            // handle response
        }
    }
}
```

### Parameters

| Parameter                                                                           | Type                                                                                | Required                                                                            | Description                                                                         | Example                                                                             |
| ----------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------- |
| `holdingsGroupId`                                                                   | *String*                                                                            | :heavy_check_mark:                                                                  | The holdingsGroup id.                                                               | 01H8FB90ZRRFWXB4XC2JPJ1D4Y                                                          |
| `holdingsGroupDepositCreate`                                                        | [HoldingsGroupDepositCreate](../../models/components/HoldingsGroupDepositCreate.md) | :heavy_check_mark:                                                                  | N/A                                                                                 |                                                                                     |

### Response

**[HoldingsGroupDepositsCreateHoldingsGroupDepositResponse](../../models/operations/HoldingsGroupDepositsCreateHoldingsGroupDepositResponse.md)**

### Errors

| Error Type             | Status Code            | Content Type           |
| ---------------------- | ---------------------- | ---------------------- |
| models/errors/Status   | 400, 403, 409          | application/json       |
| models/errors/SDKError | 4XX, 5XX               | \*/\*                  |

## getHoldingsGroupDeposit

Gets an existing Holdings Group deposit

### Example Usage

<!-- UsageSnippet language="java" operationID="HoldingsGroupDeposits_GetHoldingsGroupDeposit" method="get" path="/transfers/v1/holdingsGroups/{holdingsGroup_id}/deposits/{deposit_id}" -->
```java
package hello.world;

import com.apexfintechsolutions.ascendsdk.SDK;
import com.apexfintechsolutions.ascendsdk.models.components.Security;
import com.apexfintechsolutions.ascendsdk.models.components.ServiceAccountCreds;
import com.apexfintechsolutions.ascendsdk.models.errors.Status;
import com.apexfintechsolutions.ascendsdk.models.operations.HoldingsGroupDepositsGetHoldingsGroupDepositResponse;
import java.lang.Exception;

public class Application {

    public static void main(String[] args) throws Status, Exception {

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

        HoldingsGroupDepositsGetHoldingsGroupDepositResponse res = sdk.holdingsGroupTransfers().getHoldingsGroupDeposit()
                .holdingsGroupId("01H8FB90ZRRFWXB4XC2JPJ1D4Y")
                .depositId("20260430000001")
                .call();

        if (res.holdingsGroupDeposit().isPresent()) {
            // handle response
        }
    }
}
```

### Parameters

| Parameter                  | Type                       | Required                   | Description                | Example                    |
| -------------------------- | -------------------------- | -------------------------- | -------------------------- | -------------------------- |
| `holdingsGroupId`          | *String*                   | :heavy_check_mark:         | The holdingsGroup id.      | 01H8FB90ZRRFWXB4XC2JPJ1D4Y |
| `depositId`                | *String*                   | :heavy_check_mark:         | The deposit id.            | 20260430000001             |

### Response

**[HoldingsGroupDepositsGetHoldingsGroupDepositResponse](../../models/operations/HoldingsGroupDepositsGetHoldingsGroupDepositResponse.md)**

### Errors

| Error Type             | Status Code            | Content Type           |
| ---------------------- | ---------------------- | ---------------------- |
| models/errors/Status   | 400, 403, 404          | application/json       |
| models/errors/SDKError | 4XX, 5XX               | \*/\*                  |

## cancelHoldingsGroupDeposit

Cancels an existing Holdings Group deposit

### Example Usage

<!-- UsageSnippet language="java" operationID="HoldingsGroupDeposits_CancelHoldingsGroupDeposit" method="post" path="/transfers/v1/holdingsGroups/{holdingsGroup_id}/deposits/{deposit_id}:cancel" -->
```java
package hello.world;

import com.apexfintechsolutions.ascendsdk.SDK;
import com.apexfintechsolutions.ascendsdk.models.components.*;
import com.apexfintechsolutions.ascendsdk.models.errors.Status;
import com.apexfintechsolutions.ascendsdk.models.operations.HoldingsGroupDepositsCancelHoldingsGroupDepositResponse;
import java.lang.Exception;

public class Application {

    public static void main(String[] args) throws Status, Exception {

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

        HoldingsGroupDepositsCancelHoldingsGroupDepositResponse res = sdk.holdingsGroupTransfers().cancelHoldingsGroupDeposit()
                .holdingsGroupId("01H8FB90ZRRFWXB4XC2JPJ1D4Y")
                .depositId("20260430000001")
                .cancelHoldingsGroupDepositRequestCreate(CancelHoldingsGroupDepositRequestCreate.builder()
                    .name("holdingsGroups/01H8FB90ZRRFWXB4XC2JPJ1D4Y/deposits/20260430000001")
                    .build())
                .call();

        if (res.holdingsGroupDeposit().isPresent()) {
            // handle response
        }
    }
}
```

### Parameters

| Parameter                                                                                                     | Type                                                                                                          | Required                                                                                                      | Description                                                                                                   | Example                                                                                                       |
| ------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------- |
| `holdingsGroupId`                                                                                             | *String*                                                                                                      | :heavy_check_mark:                                                                                            | The holdingsGroup id.                                                                                         | 01H8FB90ZRRFWXB4XC2JPJ1D4Y                                                                                    |
| `depositId`                                                                                                   | *String*                                                                                                      | :heavy_check_mark:                                                                                            | The deposit id.                                                                                               | 20260430000001                                                                                                |
| `cancelHoldingsGroupDepositRequestCreate`                                                                     | [CancelHoldingsGroupDepositRequestCreate](../../models/components/CancelHoldingsGroupDepositRequestCreate.md) | :heavy_check_mark:                                                                                            | N/A                                                                                                           |                                                                                                               |

### Response

**[HoldingsGroupDepositsCancelHoldingsGroupDepositResponse](../../models/operations/HoldingsGroupDepositsCancelHoldingsGroupDepositResponse.md)**

### Errors

| Error Type             | Status Code            | Content Type           |
| ---------------------- | ---------------------- | ---------------------- |
| models/errors/Status   | 400, 403, 404          | application/json       |
| models/errors/SDKError | 4XX, 5XX               | \*/\*                  |

## createHoldingsGroupWithdrawal

Creates a Holdings Group withdrawal

### Example Usage

<!-- UsageSnippet language="java" operationID="HoldingsGroupWithdrawals_CreateHoldingsGroupWithdrawal" method="post" path="/transfers/v1/holdingsGroups/{holdingsGroup_id}/withdrawals" -->
```java
package hello.world;

import com.apexfintechsolutions.ascendsdk.SDK;
import com.apexfintechsolutions.ascendsdk.models.components.*;
import com.apexfintechsolutions.ascendsdk.models.errors.Status;
import com.apexfintechsolutions.ascendsdk.models.operations.HoldingsGroupWithdrawalsCreateHoldingsGroupWithdrawalResponse;
import java.lang.Exception;

public class Application {

    public static void main(String[] args) throws Status, Exception {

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

        HoldingsGroupWithdrawalsCreateHoldingsGroupWithdrawalResponse res = sdk.holdingsGroupTransfers().createHoldingsGroupWithdrawal()
                .holdingsGroupId("01H8FB90ZRRFWXB4XC2JPJ1D4Y")
                .holdingsGroupWithdrawalCreate(HoldingsGroupWithdrawalCreate.builder()
                    .clientTransferId("ABC-123")
                    .build())
                .call();

        if (res.holdingsGroupWithdrawal().isPresent()) {
            // handle response
        }
    }
}
```

### Parameters

| Parameter                                                                                 | Type                                                                                      | Required                                                                                  | Description                                                                               | Example                                                                                   |
| ----------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------- |
| `holdingsGroupId`                                                                         | *String*                                                                                  | :heavy_check_mark:                                                                        | The holdingsGroup id.                                                                     | 01H8FB90ZRRFWXB4XC2JPJ1D4Y                                                                |
| `holdingsGroupWithdrawalCreate`                                                           | [HoldingsGroupWithdrawalCreate](../../models/components/HoldingsGroupWithdrawalCreate.md) | :heavy_check_mark:                                                                        | N/A                                                                                       |                                                                                           |

### Response

**[HoldingsGroupWithdrawalsCreateHoldingsGroupWithdrawalResponse](../../models/operations/HoldingsGroupWithdrawalsCreateHoldingsGroupWithdrawalResponse.md)**

### Errors

| Error Type             | Status Code            | Content Type           |
| ---------------------- | ---------------------- | ---------------------- |
| models/errors/Status   | 400, 403, 409          | application/json       |
| models/errors/SDKError | 4XX, 5XX               | \*/\*                  |

## getHoldingsGroupWithdrawal

Gets an existing Holdings Group withdrawal

### Example Usage

<!-- UsageSnippet language="java" operationID="HoldingsGroupWithdrawals_GetHoldingsGroupWithdrawal" method="get" path="/transfers/v1/holdingsGroups/{holdingsGroup_id}/withdrawals/{withdrawal_id}" -->
```java
package hello.world;

import com.apexfintechsolutions.ascendsdk.SDK;
import com.apexfintechsolutions.ascendsdk.models.components.Security;
import com.apexfintechsolutions.ascendsdk.models.components.ServiceAccountCreds;
import com.apexfintechsolutions.ascendsdk.models.errors.Status;
import com.apexfintechsolutions.ascendsdk.models.operations.HoldingsGroupWithdrawalsGetHoldingsGroupWithdrawalResponse;
import java.lang.Exception;

public class Application {

    public static void main(String[] args) throws Status, Exception {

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

        HoldingsGroupWithdrawalsGetHoldingsGroupWithdrawalResponse res = sdk.holdingsGroupTransfers().getHoldingsGroupWithdrawal()
                .holdingsGroupId("01H8FB90ZRRFWXB4XC2JPJ1D4Y")
                .withdrawalId("20260430000001")
                .call();

        if (res.holdingsGroupWithdrawal().isPresent()) {
            // handle response
        }
    }
}
```

### Parameters

| Parameter                  | Type                       | Required                   | Description                | Example                    |
| -------------------------- | -------------------------- | -------------------------- | -------------------------- | -------------------------- |
| `holdingsGroupId`          | *String*                   | :heavy_check_mark:         | The holdingsGroup id.      | 01H8FB90ZRRFWXB4XC2JPJ1D4Y |
| `withdrawalId`             | *String*                   | :heavy_check_mark:         | The withdrawal id.         | 20260430000001             |

### Response

**[HoldingsGroupWithdrawalsGetHoldingsGroupWithdrawalResponse](../../models/operations/HoldingsGroupWithdrawalsGetHoldingsGroupWithdrawalResponse.md)**

### Errors

| Error Type             | Status Code            | Content Type           |
| ---------------------- | ---------------------- | ---------------------- |
| models/errors/Status   | 400, 403, 404          | application/json       |
| models/errors/SDKError | 4XX, 5XX               | \*/\*                  |

## cancelHoldingsGroupWithdrawal

Cancels an existing Holdings Group withdrawal

### Example Usage

<!-- UsageSnippet language="java" operationID="HoldingsGroupWithdrawals_CancelHoldingsGroupWithdrawal" method="post" path="/transfers/v1/holdingsGroups/{holdingsGroup_id}/withdrawals/{withdrawal_id}:cancel" -->
```java
package hello.world;

import com.apexfintechsolutions.ascendsdk.SDK;
import com.apexfintechsolutions.ascendsdk.models.components.*;
import com.apexfintechsolutions.ascendsdk.models.errors.Status;
import com.apexfintechsolutions.ascendsdk.models.operations.HoldingsGroupWithdrawalsCancelHoldingsGroupWithdrawalResponse;
import java.lang.Exception;

public class Application {

    public static void main(String[] args) throws Status, Exception {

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

        HoldingsGroupWithdrawalsCancelHoldingsGroupWithdrawalResponse res = sdk.holdingsGroupTransfers().cancelHoldingsGroupWithdrawal()
                .holdingsGroupId("01H8FB90ZRRFWXB4XC2JPJ1D4Y")
                .withdrawalId("20260430000001")
                .cancelHoldingsGroupWithdrawalRequestCreate(CancelHoldingsGroupWithdrawalRequestCreate.builder()
                    .name("holdingsGroups/01H8FB90ZRRFWXB4XC2JPJ1D4Y/withdrawals/20260430000001")
                    .build())
                .call();

        if (res.holdingsGroupWithdrawal().isPresent()) {
            // handle response
        }
    }
}
```

### Parameters

| Parameter                                                                                                           | Type                                                                                                                | Required                                                                                                            | Description                                                                                                         | Example                                                                                                             |
| ------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------- |
| `holdingsGroupId`                                                                                                   | *String*                                                                                                            | :heavy_check_mark:                                                                                                  | The holdingsGroup id.                                                                                               | 01H8FB90ZRRFWXB4XC2JPJ1D4Y                                                                                          |
| `withdrawalId`                                                                                                      | *String*                                                                                                            | :heavy_check_mark:                                                                                                  | The withdrawal id.                                                                                                  | 20260430000001                                                                                                      |
| `cancelHoldingsGroupWithdrawalRequestCreate`                                                                        | [CancelHoldingsGroupWithdrawalRequestCreate](../../models/components/CancelHoldingsGroupWithdrawalRequestCreate.md) | :heavy_check_mark:                                                                                                  | N/A                                                                                                                 |                                                                                                                     |

### Response

**[HoldingsGroupWithdrawalsCancelHoldingsGroupWithdrawalResponse](../../models/operations/HoldingsGroupWithdrawalsCancelHoldingsGroupWithdrawalResponse.md)**

### Errors

| Error Type             | Status Code            | Content Type           |
| ---------------------- | ---------------------- | ---------------------- |
| models/errors/Status   | 400, 403, 404          | application/json       |
| models/errors/SDKError | 4XX, 5XX               | \*/\*                  |

## locateHoldingsGroupReport

Returns a signed link pointing to a recon report file for a specific Holdings Group batch. Exactly one of `batch_id` or `process_date` must be set; a request with neither is rejected with INVALID_ARGUMENT. There is no unfiltered "most recent report" lookup.

### Example Usage

<!-- UsageSnippet language="java" operationID="HoldingsGroupReconReports_LocateHoldingsGroupReport" method="get" path="/transfers/v1/correspondents/{correspondent_id}/holdingsGroupReconReports:locate" -->
```java
package hello.world;

import com.apexfintechsolutions.ascendsdk.SDK;
import com.apexfintechsolutions.ascendsdk.models.components.Security;
import com.apexfintechsolutions.ascendsdk.models.components.ServiceAccountCreds;
import com.apexfintechsolutions.ascendsdk.models.errors.Status;
import com.apexfintechsolutions.ascendsdk.models.operations.HoldingsGroupReconReportsLocateHoldingsGroupReportRequest;
import com.apexfintechsolutions.ascendsdk.models.operations.HoldingsGroupReconReportsLocateHoldingsGroupReportResponse;
import java.lang.Exception;

public class Application {

    public static void main(String[] args) throws Status, Exception {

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

        HoldingsGroupReconReportsLocateHoldingsGroupReportRequest req = HoldingsGroupReconReportsLocateHoldingsGroupReportRequest.builder()
                .correspondentId("01H8MCDXH4HYJJAV921BDKCC83")
                .batchId("26120.096.sl001.001")
                .build();

        HoldingsGroupReconReportsLocateHoldingsGroupReportResponse res = sdk.holdingsGroupTransfers().locateHoldingsGroupReport()
                .request(req)
                .call();

        if (res.locateHoldingsGroupReportResponse().isPresent()) {
            // handle response
        }
    }
}
```

### Parameters

| Parameter                                                                                                                                         | Type                                                                                                                                              | Required                                                                                                                                          | Description                                                                                                                                       |
| ------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------- |
| `request`                                                                                                                                         | [HoldingsGroupReconReportsLocateHoldingsGroupReportRequest](../../models/operations/HoldingsGroupReconReportsLocateHoldingsGroupReportRequest.md) | :heavy_check_mark:                                                                                                                                | The request object to use for the request.                                                                                                        |

### Response

**[HoldingsGroupReconReportsLocateHoldingsGroupReportResponse](../../models/operations/HoldingsGroupReconReportsLocateHoldingsGroupReportResponse.md)**

### Errors

| Error Type             | Status Code            | Content Type           |
| ---------------------- | ---------------------- | ---------------------- |
| models/errors/Status   | 400, 403, 404          | application/json       |
| models/errors/SDKError | 4XX, 5XX               | \*/\*                  |