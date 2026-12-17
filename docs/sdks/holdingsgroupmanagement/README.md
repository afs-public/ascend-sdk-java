# HoldingsGroupManagement
(*holdingsGroupManagement()*)

## Overview

### Available Operations

* [createHoldingsGroup](#createholdingsgroup) - Create Holdings Group
* [listHoldingsGroups](#listholdingsgroups) - List Holdings Groups
* [getHoldingsGroup](#getholdingsgroup) - Get Holdings Group
* [enrollHoldingsGroup](#enrollholdingsgroup) - Enroll Holdings Group
* [listEntitlements](#listentitlements) - List Holdings Group Entitlements
* [listRestrictions](#listrestrictions) - List Holdings Group Restrictions
* [createRestriction](#createrestriction) - Create Holdings Group Restriction
* [endRestriction](#endrestriction) - End Holdings Group Restriction
* [closeHoldingsGroup](#closeholdingsgroup) - Close Holdings Group
* [listAvailableEnrollments](#listavailableenrollments) - List Available Enrollments (by Holdings Group)
* [listEnrollments](#listenrollments) - List Holdings Group Enrollments
* [deactivateEnrollment](#deactivateenrollment) - Deactivate Enrollment (Holdings Group)

## createHoldingsGroup

Creates a Holdings Group.

### Example Usage

<!-- UsageSnippet language="java" operationID="Accounts_CreateHoldingsGroup" method="post" path="/accounts/v1/holdingsGroups" -->
```java
package hello.world;

import com.apexfintechsolutions.ascendsdk.SDK;
import com.apexfintechsolutions.ascendsdk.models.components.*;
import com.apexfintechsolutions.ascendsdk.models.errors.Status;
import com.apexfintechsolutions.ascendsdk.models.operations.AccountsCreateHoldingsGroupResponse;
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

        CreateHoldingsGroupRequestCreate req = CreateHoldingsGroupRequestCreate.builder()
                .holdingsGroup(HoldingsGroupCreate.builder()
                    .accountGroupId("01ARZ3NDEKTSV4RRFFQ69G5FAV")
                    .build())
                .legalEntityId("42567868-9373-4872-9d24-2e33f6c19b75")
                .parentAccountId("01HXYZ1234567890ABCDEFGHIJ")
                .build();

        AccountsCreateHoldingsGroupResponse res = sdk.holdingsGroupManagement().createHoldingsGroup()
                .request(req)
                .call();

        if (res.holdingsGroup().isPresent()) {
            // handle response
        }
    }
}
```

### Parameters

| Parameter                                                                                   | Type                                                                                        | Required                                                                                    | Description                                                                                 |
| ------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------- |
| `request`                                                                                   | [CreateHoldingsGroupRequestCreate](../../models/shared/CreateHoldingsGroupRequestCreate.md) | :heavy_check_mark:                                                                          | The request object to use for the request.                                                  |

### Response

**[AccountsCreateHoldingsGroupResponse](../../models/operations/AccountsCreateHoldingsGroupResponse.md)**

### Errors

| Error Type             | Status Code            | Content Type           |
| ---------------------- | ---------------------- | ---------------------- |
| models/errors/Status   | 400, 403               | application/json       |
| models/errors/Status   | 500, 503               | application/json       |
| models/errors/SDKError | 4XX, 5XX               | \*/\*                  |

## listHoldingsGroups

Lists Holdings Groups with pagination and filtering.

### Example Usage

<!-- UsageSnippet language="java" operationID="Accounts_ListHoldingsGroups" method="get" path="/accounts/v1/holdingsGroups" -->
```java
package hello.world;

import com.apexfintechsolutions.ascendsdk.SDK;
import com.apexfintechsolutions.ascendsdk.models.components.Security;
import com.apexfintechsolutions.ascendsdk.models.components.ServiceAccountCreds;
import com.apexfintechsolutions.ascendsdk.models.errors.Status;
import com.apexfintechsolutions.ascendsdk.models.operations.AccountsListHoldingsGroupsResponse;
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

        AccountsListHoldingsGroupsResponse res = sdk.holdingsGroupManagement().listHoldingsGroups()
                .pageSize(25)
                .pageToken("AbTYnwAkMjIyZDNjYTAtZmVjZS00N2Q5LTgyMDctNzI3MDdkMjFiZj3h")
                .filter("correspondent_id == \"01HPMZZM6RKMVZA1JQ63RQKJRP\"")
                .call();

        if (res.listHoldingsGroupsResponse().isPresent()) {
            // handle response
        }
    }
}
```

### Parameters

| Parameter                                                                                                                                                                                                                                                                                                                                                                                                                                      | Type                                                                                                                                                                                                                                                                                                                                                                                                                                           | Required                                                                                                                                                                                                                                                                                                                                                                                                                                       | Description                                                                                                                                                                                                                                                                                                                                                                                                                                    | Example                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `pageSize`                                                                                                                                                                                                                                                                                                                                                                                                                                     | *Optional\<Integer>*                                                                                                                                                                                                                                                                                                                                                                                                                           | :heavy_minus_sign:                                                                                                                                                                                                                                                                                                                                                                                                                             | The maximum number of holdings groups to return. The service may return fewer than this value. The maximum value is 100; values above 100 will be coerced to 100.                                                                                                                                                                                                                                                                              | 25                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `pageToken`                                                                                                                                                                                                                                                                                                                                                                                                                                    | *Optional\<String>*                                                                                                                                                                                                                                                                                                                                                                                                                            | :heavy_minus_sign:                                                                                                                                                                                                                                                                                                                                                                                                                             | A page token, received from a previous `ListHoldingsGroups` call. Provide this to retrieve the subsequent page.                                                                                                                                                                                                                                                                                                                                | AbTYnwAkMjIyZDNjYTAtZmVjZS00N2Q5LTgyMDctNzI3MDdkMjFiZj3h                                                                                                                                                                                                                                                                                                                                                                                       |
| `filter`                                                                                                                                                                                                                                                                                                                                                                                                                                       | *Optional\<String>*                                                                                                                                                                                                                                                                                                                                                                                                                            | :heavy_minus_sign:                                                                                                                                                                                                                                                                                                                                                                                                                             | A CEL string to filter results; See the [CEL Search](https://developer.apexclearing.com/apex-fintech-solutions/docs/cel-search) page in Guides for more information. Filter options include:<br/> `holdings_group_id`<br/> `holdings_group_number`<br/> `correspondent_id`<br/> `account_group_id`<br/> `state`<br/> `title`<br/> `reserve_class`<br/> `funding_type`<br/> `enrollments.type`<br/> `enrollments.state`<br/> `create_time` with format of timestamp("2026-04-20T12:00:00Z") | correspondent_id == "01HPMZZM6RKMVZA1JQ63RQKJRP"                                                                                                                                                                                                                                                                                                                                                                                               |

### Response

**[AccountsListHoldingsGroupsResponse](../../models/operations/AccountsListHoldingsGroupsResponse.md)**

### Errors

| Error Type             | Status Code            | Content Type           |
| ---------------------- | ---------------------- | ---------------------- |
| models/errors/Status   | 400, 403               | application/json       |
| models/errors/Status   | 500, 503               | application/json       |
| models/errors/SDKError | 4XX, 5XX               | \*/\*                  |

## getHoldingsGroup

Gets a Holdings Group by ID.

### Example Usage

<!-- UsageSnippet language="java" operationID="Accounts_GetHoldingsGroup" method="get" path="/accounts/v1/holdingsGroups/{holdingsGroup_id}" -->
```java
package hello.world;

import com.apexfintechsolutions.ascendsdk.SDK;
import com.apexfintechsolutions.ascendsdk.models.components.Security;
import com.apexfintechsolutions.ascendsdk.models.components.ServiceAccountCreds;
import com.apexfintechsolutions.ascendsdk.models.errors.Status;
import com.apexfintechsolutions.ascendsdk.models.operations.AccountsGetHoldingsGroupResponse;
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

        AccountsGetHoldingsGroupResponse res = sdk.holdingsGroupManagement().getHoldingsGroup()
                .holdingsGroupId("01HXYZ1234567890ABCDEFGHIJ")
                .call();

        if (res.holdingsGroup().isPresent()) {
            // handle response
        }
    }
}
```

### Parameters

| Parameter                  | Type                       | Required                   | Description                | Example                    |
| -------------------------- | -------------------------- | -------------------------- | -------------------------- | -------------------------- |
| `holdingsGroupId`          | *String*                   | :heavy_check_mark:         | The holdingsGroup id.      | 01HXYZ1234567890ABCDEFGHIJ |

### Response

**[AccountsGetHoldingsGroupResponse](../../models/operations/AccountsGetHoldingsGroupResponse.md)**

### Errors

| Error Type             | Status Code            | Content Type           |
| ---------------------- | ---------------------- | ---------------------- |
| models/errors/Status   | 400, 403, 404          | application/json       |
| models/errors/Status   | 500, 503               | application/json       |
| models/errors/SDKError | 4XX, 5XX               | \*/\*                  |

## enrollHoldingsGroup

Adds an Enrollment to a Holdings Group.

### Example Usage

<!-- UsageSnippet language="java" operationID="Accounts_EnrollHoldingsGroup" method="post" path="/accounts/v1/holdingsGroups/{holdingsGroup_id}:enroll" -->
```java
package hello.world;

import com.apexfintechsolutions.ascendsdk.SDK;
import com.apexfintechsolutions.ascendsdk.models.components.*;
import com.apexfintechsolutions.ascendsdk.models.errors.Status;
import com.apexfintechsolutions.ascendsdk.models.operations.AccountsEnrollHoldingsGroupResponse;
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

        AccountsEnrollHoldingsGroupResponse res = sdk.holdingsGroupManagement().enrollHoldingsGroup()
                .holdingsGroupId("01HXYZ1234567890ABCDEFGHIJ")
                .enrollHoldingsGroupRequestCreate(EnrollHoldingsGroupRequestCreate.builder()
                    .enrollment(EnrollmentCreate.builder()
                        .type(EnrollmentCreateType.REGISTRATION_INDIVIDUAL)
                        .build())
                    .name("holdingsGroups/01HXYZ1234567890ABCDEFGHIJ")
                    .build())
                .call();

        if (res.enrollHoldingsGroupResponse().isPresent()) {
            // handle response
        }
    }
}
```

### Parameters

| Parameter                                                                                       | Type                                                                                            | Required                                                                                        | Description                                                                                     | Example                                                                                         |
| ----------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------- |
| `holdingsGroupId`                                                                               | *String*                                                                                        | :heavy_check_mark:                                                                              | The holdingsGroup id.                                                                           | 01HXYZ1234567890ABCDEFGHIJ                                                                      |
| `enrollHoldingsGroupRequestCreate`                                                              | [EnrollHoldingsGroupRequestCreate](../../models/components/EnrollHoldingsGroupRequestCreate.md) | :heavy_check_mark:                                                                              | N/A                                                                                             |                                                                                                 |

### Response

**[AccountsEnrollHoldingsGroupResponse](../../models/operations/AccountsEnrollHoldingsGroupResponse.md)**

### Errors

| Error Type             | Status Code            | Content Type           |
| ---------------------- | ---------------------- | ---------------------- |
| models/errors/Status   | 400, 403, 404          | application/json       |
| models/errors/Status   | 500, 503               | application/json       |
| models/errors/SDKError | 4XX, 5XX               | \*/\*                  |

## listEntitlements

Gets a list of Entitlements for an Account.

### Example Usage

<!-- UsageSnippet language="java" operationID="Accounts_ListEntitlements_1" method="get" path="/accounts/v1/holdingsGroups/{holdingsGroup_id}/entitlements" -->
```java
package hello.world;

import com.apexfintechsolutions.ascendsdk.SDK;
import com.apexfintechsolutions.ascendsdk.models.components.Security;
import com.apexfintechsolutions.ascendsdk.models.components.ServiceAccountCreds;
import com.apexfintechsolutions.ascendsdk.models.errors.Status;
import com.apexfintechsolutions.ascendsdk.models.operations.AccountsListEntitlements1Response;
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

        AccountsListEntitlements1Response res = sdk.holdingsGroupManagement().listEntitlements()
                .holdingsGroupId("01HC3MAQ4DR9QN1V8MJ4CN1HMK")
                .pageSize(5)
                .pageToken("4ZHd3wAaMD1IQ0ZKS2BKV0FSRVdLW4VLWkY1R1B3MU4")
                .call();

        if (res.listEntitlementsResponse().isPresent()) {
            // handle response
        }
    }
}
```

### Parameters

| Parameter                                                                                                                                                                                                                              | Type                                                                                                                                                                                                                                   | Required                                                                                                                                                                                                                               | Description                                                                                                                                                                                                                            | Example                                                                                                                                                                                                                                |
| -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `holdingsGroupId`                                                                                                                                                                                                                      | *String*                                                                                                                                                                                                                               | :heavy_check_mark:                                                                                                                                                                                                                     | The holdingsGroup id.                                                                                                                                                                                                                  | 01HC3MAQ4DR9QN1V8MJ4CN1HMK                                                                                                                                                                                                             |
| `pageSize`                                                                                                                                                                                                                             | *Optional\<Integer>*                                                                                                                                                                                                                   | :heavy_minus_sign:                                                                                                                                                                                                                     | The maximum number of entitlements to return.                                                                                                                                                                                          | 5                                                                                                                                                                                                                                      |
| `pageToken`                                                                                                                                                                                                                            | *Optional\<String>*                                                                                                                                                                                                                    | :heavy_minus_sign:                                                                                                                                                                                                                     | A page token, received from a previous `ListEntitlements` call. Provide this to retrieve the subsequent page.<br/><br/> When paginating, all other parameters provided to `ListEntitlements` must match the call that provided the page token. | 4ZHd3wAaMD1IQ0ZKS2BKV0FSRVdLW4VLWkY1R1B3MU4                                                                                                                                                                                            |

### Response

**[AccountsListEntitlements1Response](../../models/operations/AccountsListEntitlements1Response.md)**

### Errors

| Error Type             | Status Code            | Content Type           |
| ---------------------- | ---------------------- | ---------------------- |
| models/errors/Status   | 400, 403, 404          | application/json       |
| models/errors/Status   | 500, 503               | application/json       |
| models/errors/SDKError | 4XX, 5XX               | \*/\*                  |

## listRestrictions

Gets a list of Restrictions on an Account, including both active and historical restrictions.

### Example Usage

<!-- UsageSnippet language="java" operationID="Accounts_ListRestrictions_1" method="get" path="/accounts/v1/holdingsGroups/{holdingsGroup_id}/restrictions" -->
```java
package hello.world;

import com.apexfintechsolutions.ascendsdk.SDK;
import com.apexfintechsolutions.ascendsdk.models.components.Security;
import com.apexfintechsolutions.ascendsdk.models.components.ServiceAccountCreds;
import com.apexfintechsolutions.ascendsdk.models.errors.Status;
import com.apexfintechsolutions.ascendsdk.models.operations.AccountsListRestrictions1Request;
import com.apexfintechsolutions.ascendsdk.models.operations.AccountsListRestrictions1Response;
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

        AccountsListRestrictions1Request req = AccountsListRestrictions1Request.builder()
                .holdingsGroupId("01HC3MAQ4DR9QN1V8MJ4CN1HMK")
                .pageSize(50)
                .pageToken("4ZHd3wAaMD1IQ0ZKS2BKV0FSRVdLW4VLWkY1R1B3MU4")
                .orderBy("create_time desc")
                .filter("active == true")
                .build();

        AccountsListRestrictions1Response res = sdk.holdingsGroupManagement().listRestrictions()
                .request(req)
                .call();

        if (res.listRestrictionsResponse().isPresent()) {
            // handle response
        }
    }
}
```

### Parameters

| Parameter                                                                                       | Type                                                                                            | Required                                                                                        | Description                                                                                     |
| ----------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------- |
| `request`                                                                                       | [AccountsListRestrictions1Request](../../models/operations/AccountsListRestrictions1Request.md) | :heavy_check_mark:                                                                              | The request object to use for the request.                                                      |

### Response

**[AccountsListRestrictions1Response](../../models/operations/AccountsListRestrictions1Response.md)**

### Errors

| Error Type             | Status Code            | Content Type           |
| ---------------------- | ---------------------- | ---------------------- |
| models/errors/Status   | 400, 403, 404          | application/json       |
| models/errors/Status   | 500, 503               | application/json       |
| models/errors/SDKError | 4XX, 5XX               | \*/\*                  |

## createRestriction

Applies a Restriction to an account that suspends one or more Entitlements.

### Example Usage

<!-- UsageSnippet language="java" operationID="Accounts_CreateRestriction_1" method="post" path="/accounts/v1/holdingsGroups/{holdingsGroup_id}/restrictions" -->
```java
package hello.world;

import com.apexfintechsolutions.ascendsdk.SDK;
import com.apexfintechsolutions.ascendsdk.models.components.*;
import com.apexfintechsolutions.ascendsdk.models.errors.Status;
import com.apexfintechsolutions.ascendsdk.models.operations.AccountsCreateRestriction1Response;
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

        AccountsCreateRestriction1Response res = sdk.holdingsGroupManagement().createRestriction()
                .holdingsGroupId("01HC3MAQ4DR9QN1V8MJ4CN1HMK")
                .restrictionCreate(RestrictionCreate.builder()
                    .createReason("Some reason for creating")
                    .restrictionCode("MARGIN_CALL_VIOLATION_REG_T")
                    .build())
                .call();

        if (res.restriction().isPresent()) {
            // handle response
        }
    }
}
```

### Parameters

| Parameter                                                         | Type                                                              | Required                                                          | Description                                                       | Example                                                           |
| ----------------------------------------------------------------- | ----------------------------------------------------------------- | ----------------------------------------------------------------- | ----------------------------------------------------------------- | ----------------------------------------------------------------- |
| `holdingsGroupId`                                                 | *String*                                                          | :heavy_check_mark:                                                | The holdingsGroup id.                                             | 01HC3MAQ4DR9QN1V8MJ4CN1HMK                                        |
| `restrictionCreate`                                               | [RestrictionCreate](../../models/components/RestrictionCreate.md) | :heavy_check_mark:                                                | N/A                                                               |                                                                   |

### Response

**[AccountsCreateRestriction1Response](../../models/operations/AccountsCreateRestriction1Response.md)**

### Errors

| Error Type             | Status Code            | Content Type           |
| ---------------------- | ---------------------- | ---------------------- |
| models/errors/Status   | 400, 403, 409          | application/json       |
| models/errors/Status   | 500, 503               | application/json       |
| models/errors/SDKError | 4XX, 5XX               | \*/\*                  |

## endRestriction

Ends a Restriction on an Account.

### Example Usage

<!-- UsageSnippet language="java" operationID="Accounts_EndRestriction_1" method="post" path="/accounts/v1/holdingsGroups/{holdingsGroup_id}/restrictions/{restriction_id}:end" -->
```java
package hello.world;

import com.apexfintechsolutions.ascendsdk.SDK;
import com.apexfintechsolutions.ascendsdk.models.components.*;
import com.apexfintechsolutions.ascendsdk.models.errors.Status;
import com.apexfintechsolutions.ascendsdk.models.operations.AccountsEndRestriction1Response;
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

        AccountsEndRestriction1Response res = sdk.holdingsGroupManagement().endRestriction()
                .holdingsGroupId("01HC3MAQ4DR9QN1V8MJ4CN1HMK")
                .restrictionId("FRAUD_SUSPENDED_BY_CORRESPONDENT")
                .endRestrictionRequestCreate(EndRestrictionRequestCreate.builder()
                    .reason("Reason for ending the restriction")
                    .build())
                .call();

        // handle response
    }
}
```

### Parameters

| Parameter                                                                             | Type                                                                                  | Required                                                                              | Description                                                                           | Example                                                                               |
| ------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------- |
| `holdingsGroupId`                                                                     | *String*                                                                              | :heavy_check_mark:                                                                    | The holdingsGroup id.                                                                 | 01HC3MAQ4DR9QN1V8MJ4CN1HMK                                                            |
| `restrictionId`                                                                       | *String*                                                                              | :heavy_check_mark:                                                                    | The restriction id.                                                                   | FRAUD_SUSPENDED_BY_CORRESPONDENT                                                      |
| `endRestrictionRequestCreate`                                                         | [EndRestrictionRequestCreate](../../models/components/EndRestrictionRequestCreate.md) | :heavy_check_mark:                                                                    | N/A                                                                                   |                                                                                       |

### Response

**[AccountsEndRestriction1Response](../../models/operations/AccountsEndRestriction1Response.md)**

### Errors

| Error Type             | Status Code            | Content Type           |
| ---------------------- | ---------------------- | ---------------------- |
| models/errors/Status   | 400, 403, 404          | application/json       |
| models/errors/Status   | 500, 503               | application/json       |
| models/errors/SDKError | 4XX, 5XX               | \*/\*                  |

## closeHoldingsGroup

Closes a Holdings Group.

### Example Usage

<!-- UsageSnippet language="java" operationID="Accounts_CloseHoldingsGroup" method="post" path="/accounts/v1/holdingsGroups/{holdingsGroup_id}:close" -->
```java
package hello.world;

import com.apexfintechsolutions.ascendsdk.SDK;
import com.apexfintechsolutions.ascendsdk.models.components.*;
import com.apexfintechsolutions.ascendsdk.models.errors.Status;
import com.apexfintechsolutions.ascendsdk.models.operations.AccountsCloseHoldingsGroupResponse;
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

        AccountsCloseHoldingsGroupResponse res = sdk.holdingsGroupManagement().closeHoldingsGroup()
                .holdingsGroupId("01HXYZ1234567890ABCDEFGHIJ")
                .closeHoldingsGroupRequestCreate(CloseHoldingsGroupRequestCreate.builder()
                    .name("holdingsGroups/01HXYZ1234567890ABCDEFGHIJ")
                    .build())
                .call();

        if (res.holdingsGroup().isPresent()) {
            // handle response
        }
    }
}
```

### Parameters

| Parameter                                                                                     | Type                                                                                          | Required                                                                                      | Description                                                                                   | Example                                                                                       |
| --------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------- |
| `holdingsGroupId`                                                                             | *String*                                                                                      | :heavy_check_mark:                                                                            | The holdingsGroup id.                                                                         | 01HXYZ1234567890ABCDEFGHIJ                                                                    |
| `closeHoldingsGroupRequestCreate`                                                             | [CloseHoldingsGroupRequestCreate](../../models/components/CloseHoldingsGroupRequestCreate.md) | :heavy_check_mark:                                                                            | N/A                                                                                           |                                                                                               |

### Response

**[AccountsCloseHoldingsGroupResponse](../../models/operations/AccountsCloseHoldingsGroupResponse.md)**

### Errors

| Error Type             | Status Code            | Content Type           |
| ---------------------- | ---------------------- | ---------------------- |
| models/errors/Status   | 400, 403, 404, 409     | application/json       |
| models/errors/Status   | 500, 503               | application/json       |
| models/errors/SDKError | 4XX, 5XX               | \*/\*                  |

## listAvailableEnrollments

Get a list of Enrollments available for an Account.

### Example Usage

<!-- UsageSnippet language="java" operationID="Accounts_ListAvailableEnrollments_2" method="get" path="/accounts/v1/holdingsGroups/{holdingsGroup_id}/availableEnrollments" -->
```java
package hello.world;

import com.apexfintechsolutions.ascendsdk.SDK;
import com.apexfintechsolutions.ascendsdk.models.components.Security;
import com.apexfintechsolutions.ascendsdk.models.components.ServiceAccountCreds;
import com.apexfintechsolutions.ascendsdk.models.errors.Status;
import com.apexfintechsolutions.ascendsdk.models.operations.AccountsListAvailableEnrollments2Response;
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

        AccountsListAvailableEnrollments2Response res = sdk.holdingsGroupManagement().listAvailableEnrollments()
                .holdingsGroupId("01HC3MAQ4DR9QN1V8MJ4CN1HMK")
                .pageSize(25)
                .pageToken("AbTYnwAkMjIyZDNjYTAtZmVjZS00N2Q5LTgyMDctNzI3MDdkMjFiZj3h")
                .filter("enrollment_type == \"REGISTRATION_INDIVIDUAL\"")
                .call();

        if (res.listAvailableEnrollmentsResponse().isPresent()) {
            // handle response
        }
    }
}
```

### Parameters

| Parameter                                                                                                                                                                                                                                              | Type                                                                                                                                                                                                                                                   | Required                                                                                                                                                                                                                                               | Description                                                                                                                                                                                                                                            | Example                                                                                                                                                                                                                                                |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `holdingsGroupId`                                                                                                                                                                                                                                      | *String*                                                                                                                                                                                                                                               | :heavy_check_mark:                                                                                                                                                                                                                                     | The holdingsGroup id.                                                                                                                                                                                                                                  | 01HC3MAQ4DR9QN1V8MJ4CN1HMK                                                                                                                                                                                                                             |
| `pageSize`                                                                                                                                                                                                                                             | *Optional\<Integer>*                                                                                                                                                                                                                                   | :heavy_minus_sign:                                                                                                                                                                                                                                     | The maximum number of available enrollments to return. The service may return fewer than this value. The maximum value is 100; values above 100 will be coerced to 100.                                                                                | 25                                                                                                                                                                                                                                                     |
| `pageToken`                                                                                                                                                                                                                                            | *Optional\<String>*                                                                                                                                                                                                                                    | :heavy_minus_sign:                                                                                                                                                                                                                                     | A page token, received from a previous `ListAvailableEnrollments` call. Provide this to retrieve the subsequent page.<br/><br/> When paginating, all other parameters provided to `ListAvailableEnrollments` must match the call that provided the page token. | AbTYnwAkMjIyZDNjYTAtZmVjZS00N2Q5LTgyMDctNzI3MDdkMjFiZj3h                                                                                                                                                                                               |
| `filter`                                                                                                                                                                                                                                               | *Optional\<String>*                                                                                                                                                                                                                                    | :heavy_minus_sign:                                                                                                                                                                                                                                     | A CEL string to filter results; See the [CEL Search](https://developer.apexclearing.com/apex-fintech-solutions/docs/cel-search) page in Guides for more information; Filter options include:<br/> `enrollment_type`                                    | enrollment_type == "REGISTRATION_INDIVIDUAL"                                                                                                                                                                                                           |

### Response

**[AccountsListAvailableEnrollments2Response](../../models/operations/AccountsListAvailableEnrollments2Response.md)**

### Errors

| Error Type             | Status Code            | Content Type           |
| ---------------------- | ---------------------- | ---------------------- |
| models/errors/Status   | 400, 403, 404          | application/json       |
| models/errors/Status   | 500, 503               | application/json       |
| models/errors/SDKError | 4XX, 5XX               | \*/\*                  |

## listEnrollments

Gets a list of Enrollments for an Account.

### Example Usage

<!-- UsageSnippet language="java" operationID="Accounts_ListEnrollments_1" method="get" path="/accounts/v1/holdingsGroups/{holdingsGroup_id}/enrollments" -->
```java
package hello.world;

import com.apexfintechsolutions.ascendsdk.SDK;
import com.apexfintechsolutions.ascendsdk.models.components.Security;
import com.apexfintechsolutions.ascendsdk.models.components.ServiceAccountCreds;
import com.apexfintechsolutions.ascendsdk.models.errors.Status;
import com.apexfintechsolutions.ascendsdk.models.operations.AccountsListEnrollments1Response;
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

        AccountsListEnrollments1Response res = sdk.holdingsGroupManagement().listEnrollments()
                .holdingsGroupId("01HC3MAQ4DR9QN1V8MJ4CN1HMK")
                .pageSize(5)
                .pageToken("4ZHd3wAaMD1IQ0ZKS2BKV0FSRVdLW4VLWkY1R1B3MU4")
                .call();

        if (res.listEnrollmentsResponse().isPresent()) {
            // handle response
        }
    }
}
```

### Parameters

| Parameter                                                                                                                                                                                                                            | Type                                                                                                                                                                                                                                 | Required                                                                                                                                                                                                                             | Description                                                                                                                                                                                                                          | Example                                                                                                                                                                                                                              |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `holdingsGroupId`                                                                                                                                                                                                                    | *String*                                                                                                                                                                                                                             | :heavy_check_mark:                                                                                                                                                                                                                   | The holdingsGroup id.                                                                                                                                                                                                                | 01HC3MAQ4DR9QN1V8MJ4CN1HMK                                                                                                                                                                                                           |
| `pageSize`                                                                                                                                                                                                                           | *Optional\<Integer>*                                                                                                                                                                                                                 | :heavy_minus_sign:                                                                                                                                                                                                                   | The maximum number of enrollments to return.                                                                                                                                                                                         | 5                                                                                                                                                                                                                                    |
| `pageToken`                                                                                                                                                                                                                          | *Optional\<String>*                                                                                                                                                                                                                  | :heavy_minus_sign:                                                                                                                                                                                                                   | A page token, received from a previous `ListEnrollments` call. Provide this to retrieve the subsequent page.<br/><br/> When paginating, all other parameters provided to `ListEnrollments` must match the call that provided the page token. | 4ZHd3wAaMD1IQ0ZKS2BKV0FSRVdLW4VLWkY1R1B3MU4                                                                                                                                                                                          |

### Response

**[AccountsListEnrollments1Response](../../models/operations/AccountsListEnrollments1Response.md)**

### Errors

| Error Type             | Status Code            | Content Type           |
| ---------------------- | ---------------------- | ---------------------- |
| models/errors/Status   | 400, 403, 404          | application/json       |
| models/errors/Status   | 500, 503               | application/json       |
| models/errors/SDKError | 4XX, 5XX               | \*/\*                  |

## deactivateEnrollment

Deactivates an Account Enrollment.

### Example Usage

<!-- UsageSnippet language="java" operationID="Accounts_DeactivateEnrollment_1" method="post" path="/accounts/v1/holdingsGroups/{holdingsGroup_id}/enrollments:deactivate" -->
```java
package hello.world;

import com.apexfintechsolutions.ascendsdk.SDK;
import com.apexfintechsolutions.ascendsdk.models.components.*;
import com.apexfintechsolutions.ascendsdk.models.errors.Status;
import com.apexfintechsolutions.ascendsdk.models.operations.AccountsDeactivateEnrollment1Response;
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

        AccountsDeactivateEnrollment1Response res = sdk.holdingsGroupManagement().deactivateEnrollment()
                .holdingsGroupId("01HC3MAQ4DR9QN1V8MJ4CN1HMK")
                .deactivateEnrollmentRequestCreate(DeactivateEnrollmentRequestCreate.builder()
                    .build())
                .call();

        if (res.enrollment().isPresent()) {
            // handle response
        }
    }
}
```

### Parameters

| Parameter                                                                                         | Type                                                                                              | Required                                                                                          | Description                                                                                       | Example                                                                                           |
| ------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------- |
| `holdingsGroupId`                                                                                 | *String*                                                                                          | :heavy_check_mark:                                                                                | The holdingsGroup id.                                                                             | 01HC3MAQ4DR9QN1V8MJ4CN1HMK                                                                        |
| `deactivateEnrollmentRequestCreate`                                                               | [DeactivateEnrollmentRequestCreate](../../models/components/DeactivateEnrollmentRequestCreate.md) | :heavy_check_mark:                                                                                | N/A                                                                                               |                                                                                                   |

### Response

**[AccountsDeactivateEnrollment1Response](../../models/operations/AccountsDeactivateEnrollment1Response.md)**

### Errors

| Error Type             | Status Code            | Content Type           |
| ---------------------- | ---------------------- | ---------------------- |
| models/errors/Status   | 400, 403, 404          | application/json       |
| models/errors/Status   | 500, 503               | application/json       |
| models/errors/SDKError | 4XX, 5XX               | \*/\*                  |