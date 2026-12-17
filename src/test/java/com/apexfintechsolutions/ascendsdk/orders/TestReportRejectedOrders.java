package com.apexfintechsolutions.ascendsdk;

import com.apexfintechsolutions.ascendsdk.models.components.*;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.*;

/**
 * ReportRejectedOrder and ReportRejectedOptionOrder file a CAT report for an order that was
 * rejected before Apex assigned it an order ID. Each call records a report, so these tests run only
 * when SDK_TEST_REPORT_REJECTED_ORDERS is "true".
 */
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class TestReportRejectedOrders {
  private SDK sdk;
  private String accountId;

  @BeforeAll
  public void setup() {
    Assumptions.assumeTrue(System.getenv("BASE_URL") != null, "BASE_URL is not set");
    Assumptions.assumeTrue(
        "true".equalsIgnoreCase(System.getenv("SDK_TEST_REPORT_REJECTED_ORDERS")),
        "SDK_TEST_REPORT_REJECTED_ORDERS is not true");
    sdk = SdkUtil.getSdk();
    accountId = SdkUtil.getWithdrawalAccountId();
  }

  private static DateCreate today() {
    LocalDate today = LocalDate.now(ZoneOffset.UTC);
    return DateCreate.builder()
        .year(today.getYear())
        .month(today.getMonthValue())
        .day(today.getDayOfMonth())
        .build();
  }

  @Test
  public void test_orders_report_rejected_order() throws Exception {
    // client_received_time < client_sent_time < cancel_confirmed_time, all within the last 7 days.
    OffsetDateTime now = OffsetDateTime.now(ZoneOffset.UTC);
    var order =
        OrderCreate.builder()
            .clientOrderId(UUID.randomUUID().toString())
            .orderDate(today())
            .quantity(DecimalCreate.builder().value("1").build())
            .assetType(AssetType.EQUITY)
            .identifier("SBUX")
            .identifierType(OrderCreateIdentifierType.SYMBOL)
            .side(Side.BUY)
            .orderType(OrderType.MARKET)
            .timeInForce(TimeInForce.DAY)
            .clientReceivedTime(now.minusMinutes(3))
            .clientSentTime(now.minusMinutes(2))
            .build();
    var request =
        ReportRejectedOrderRequestCreate.builder()
            .parent("accounts/" + accountId)
            .order(order)
            .cancelConfirmedTime(now.minusMinutes(1))
            .rejectInitiator(RejectInitiator.FIRM)
            .rejectReason("SDK test: rejected before reaching Apex")
            .build();
    var res = sdk.orders().reportRejectedOrder(accountId, request);
    Assertions.assertEquals(200, res.statusCode());
  }

  @Test
  public void test_option_orders_report_rejected_option_order() throws Exception {
    OffsetDateTime now = OffsetDateTime.now(ZoneOffset.UTC);
    var optionOrder =
        OptionOrderCreate.builder()
            .clientOrderId(UUID.randomUUID().toString())
            .currencyCode("USD")
            .orderType(OptionOrderCreateOrderType.LIMIT)
            .limitPrice(DecimalCreate.builder().value("0.01").build())
            .priceDirection(PriceDirection.DEBIT)
            .quantity(DecimalCreate.builder().value("1").build())
            .orderDate(today())
            .brokerCapacity(OptionOrderCreateBrokerCapacity.AGENCY)
            .timeInForce(OptionOrderCreateTimeInForce.DAY)
            .legs(
                List.of(
                    OptionOrderLegCreate.builder()
                        .assetType(OptionOrderLegCreateAssetType.OPTION)
                        .identifierType(OptionOrderLegCreateIdentifierType.OSI)
                        .identifier("SBUX271217C00100000")
                        .side(OptionOrderLegCreateSide.BUY)
                        .sideModifier(SideModifier.OPEN)
                        .ratioQuantity(1)
                        .build()))
            .clientReceivedTime(now.minusMinutes(3))
            .clientSentTime(now.minusMinutes(2))
            .build();
    var request =
        ReportRejectedOptionOrderRequestCreate.builder()
            .parent("accounts/" + accountId)
            .optionOrder(optionOrder)
            .cancelConfirmedTime(now.minusMinutes(1))
            .rejectInitiator(ReportRejectedOptionOrderRequestCreateRejectInitiator.FIRM)
            .rejectReason("SDK test: rejected before reaching Apex")
            .build();
    var res = sdk.optionOrders().reportRejectedOptionOrder(accountId, request);
    Assertions.assertEquals(200, res.statusCode());
  }
}
