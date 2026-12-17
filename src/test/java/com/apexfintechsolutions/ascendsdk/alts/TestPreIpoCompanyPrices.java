package com.apexfintechsolutions.ascendsdk;

import com.apexfintechsolutions.ascendsdk.models.components.PreIpoCompanyPrice;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class TestPreIpoCompanyPrices {
  /** The pre-IPO company that the generated PreIpoCompanies tests also use. */
  private static final String PRE_IPO_COMPANY_ID = "74c41a5b-b5e0-4509-964f-ca2de584c052";

  private SDK sdk;

  @BeforeAll
  public void setup() {
    Assumptions.assumeTrue(System.getenv("BASE_URL") != null, "BASE_URL is not set");
    sdk = SdkUtil.getSdk();
  }

  private List<PreIpoCompanyPrice> listPrices() throws Exception {
    var res =
        sdk.preIPOPrices()
            .listPreIpoCompanyPrices(
                PRE_IPO_COMPANY_ID,
                Optional.of(25),
                Optional.empty(),
                Optional.empty(),
                Optional.empty());
    Assertions.assertEquals(200, res.statusCode());
    return res.listPreIpoCompanyPricesResponse().get().preIpoCompanyPrices().orElse(List.of());
  }

  @Test
  public void test_pre_ipo_prices_list_pre_ipo_company_prices() throws Exception {
    Assertions.assertNotNull(listPrices());
  }

  @Test
  public void test_pre_ipo_prices_get_pre_ipo_company_price() throws Exception {
    var prices = listPrices();
    Assumptions.assumeFalse(
        prices.isEmpty(), "no prices in UAT for pre-IPO company " + PRE_IPO_COMPANY_ID);
    String priceId = prices.get(0).priceId().get();

    var res = sdk.preIPOPrices().getPreIpoCompanyPrice(PRE_IPO_COMPANY_ID, priceId);
    Assertions.assertEquals(200, res.statusCode());
    Assertions.assertEquals(priceId, res.preIpoCompanyPrice().get().priceId().get());
  }
}
