package com.apexfintechsolutions.ascendsdk;

import com.apexfintechsolutions.ascendsdk.models.operations.AccountsListRestrictionsRequest;
import org.junit.jupiter.api.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class TestAccountRestrictions {
  private SDK sdk;

  @BeforeAll
  public void setup() {
    Assumptions.assumeTrue(System.getenv("BASE_URL") != null, "BASE_URL is not set");
    sdk = SdkUtil.getSdk();
  }

  @Test
  public void test_account_management_list_restrictions() throws Exception {
    var res =
        sdk.accountManagement()
            .listRestrictions(
                AccountsListRestrictionsRequest.builder()
                    .accountId(SdkUtil.getWithdrawalAccountId())
                    .pageSize(25)
                    .build());
    Assertions.assertEquals(200, res.statusCode());
    Assertions.assertTrue(res.listRestrictionsResponse().isPresent());
  }
}
