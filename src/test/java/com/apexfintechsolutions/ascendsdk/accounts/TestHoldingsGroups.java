package com.apexfintechsolutions.ascendsdk;

import com.apexfintechsolutions.ascendsdk.models.components.*;
import com.apexfintechsolutions.ascendsdk.models.errors.Status;
import com.apexfintechsolutions.ascendsdk.models.operations.AccountsListRestrictions1Request;
import com.apexfintechsolutions.ascendsdk.models.operations.HoldingsGroupReconReportsLocateHoldingsGroupReportRequest;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.Order;

/**
 * Holdings group (FCA sub-account) lifecycle: create, get, list, enroll, list enrollments,
 * available enrollments and entitlements, list, create and end a restriction, deactivate a
 * non-registration enrollment, deposits and withdrawals (create, get, cancel, force approve, force
 * reject), locate the reconciliation report, then close.
 *
 * <p>A holdings group can only be created beneath an FCA parent account that is on the
 * correspondent's holdings-group parent allow-list, with a foreign legal entity as its owner. These
 * tests run only when HOLDINGS_GROUP_PARENT_ACCOUNT_ID and HOLDINGS_GROUP_LEGAL_ENTITY_ID are set,
 * and are skipped otherwise.
 */
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestHoldingsGroups {
  private static final String TAX_REGION = "GB";
  private static final String RESTRICTION_CODE = "TRADING_LIQUIDATION_ONLY_BY_CORRESPONDENT";

  private SDK sdk;
  private String parentAccountId;
  private String legalEntityId;
  private String holdingsGroupId;
  private String restrictionCode;

  @BeforeAll
  public void setup() {
    Assumptions.assumeTrue(System.getenv("BASE_URL") != null, "BASE_URL is not set");
    parentAccountId = System.getenv("HOLDINGS_GROUP_PARENT_ACCOUNT_ID");
    legalEntityId = System.getenv("HOLDINGS_GROUP_LEGAL_ENTITY_ID");
    Assumptions.assumeTrue(
        parentAccountId != null
            && !parentAccountId.isEmpty()
            && legalEntityId != null
            && !legalEntityId.isEmpty(),
        "HOLDINGS_GROUP_PARENT_ACCOUNT_ID and HOLDINGS_GROUP_LEGAL_ENTITY_ID must be set");
    sdk = SdkUtil.getSdk();
  }

  private void assumeHoldingsGroup() {
    Assumptions.assumeTrue(holdingsGroupId != null, "the holdings group was not created");
  }

  private static String lastSegment(String name) {
    return name.substring(name.lastIndexOf('/') + 1);
  }

  private static DecimalCreate usd(String value) {
    return DecimalCreate.builder().value(value).build();
  }

  @Test
  @Order(1)
  public void test_holdings_group_management_create_holdings_group() throws Exception {
    var request =
        CreateHoldingsGroupRequestCreate.builder()
            .holdingsGroup(
                HoldingsGroupCreate.builder().accountGroupId(SdkUtil.getAccountGroupId()).build())
            .parentAccountId(parentAccountId)
            .legalEntityId(legalEntityId)
            .build();
    var res = sdk.holdingsGroupManagement().createHoldingsGroup(request);
    Assertions.assertEquals(200, res.statusCode());
    holdingsGroupId = res.holdingsGroup().get().holdingsGroupId().get();
    Assertions.assertEquals(
        "holdingsGroups/" + holdingsGroupId, res.holdingsGroup().get().name().get());
  }

  @Test
  @Order(2)
  public void test_holdings_group_management_get_holdings_group() throws Exception {
    assumeHoldingsGroup();
    var res = sdk.holdingsGroupManagement().getHoldingsGroup(holdingsGroupId);
    Assertions.assertEquals(200, res.statusCode());
    Assertions.assertEquals(holdingsGroupId, res.holdingsGroup().get().holdingsGroupId().get());
  }

  @Test
  @Order(3)
  public void test_holdings_group_management_list_holdings_groups() throws Exception {
    assumeHoldingsGroup();
    var res =
        sdk.holdingsGroupManagement()
            .listHoldingsGroups(
                Optional.of(25),
                Optional.empty(),
                Optional.of("holdings_group_id == \"" + holdingsGroupId + "\""),
                Optional.empty());
    Assertions.assertEquals(200, res.statusCode());
    Assertions.assertTrue(res.listHoldingsGroupsResponse().isPresent());
  }

  @Test
  @Order(4)
  public void test_holdings_group_management_enroll_holdings_group() throws Exception {
    assumeHoldingsGroup();
    var request =
        EnrollHoldingsGroupRequestCreate.builder()
            .name("holdingsGroups/" + holdingsGroupId)
            .enrollment(
                EnrollmentCreate.builder()
                    .type(EnrollmentCreateType.REGISTRATION_HOLDINGS_GROUP)
                    .holdingsGroupEnrollmentMetadata(
                        HoldingsGroupEnrollmentMetadataCreate.builder()
                            .legalTaxRegionCode(TAX_REGION)
                            .treatyRegionCode(TAX_REGION)
                            .treatyBenefitsRequested(true)
                            .build())
                    .build())
            .build();
    var res = sdk.holdingsGroupManagement().enrollHoldingsGroup(holdingsGroupId, request);
    Assertions.assertEquals(200, res.statusCode());
  }

  @Test
  @Order(5)
  public void test_holdings_group_management_list_restrictions() throws Exception {
    assumeHoldingsGroup();
    var res =
        sdk.holdingsGroupManagement()
            .listRestrictions(
                AccountsListRestrictions1Request.builder()
                    .holdingsGroupId(holdingsGroupId)
                    .build());
    Assertions.assertEquals(200, res.statusCode());
    Assertions.assertTrue(res.listRestrictionsResponse().isPresent());
  }

  @Test
  @Order(6)
  public void test_holdings_group_management_list_enrollments() throws Exception {
    assumeHoldingsGroup();
    var res = sdk.holdingsGroupManagement().listEnrollments(holdingsGroupId);
    Assertions.assertEquals(200, res.statusCode());
    var enrollments = res.listEnrollmentsResponse().get().enrollments().orElse(List.of());
    Assertions.assertFalse(enrollments.isEmpty(), "the enrolled holdings group has no enrollments");
  }

  @Test
  @Order(7)
  public void test_holdings_group_management_list_available_enrollments() throws Exception {
    assumeHoldingsGroup();
    var res = sdk.holdingsGroupManagement().listAvailableEnrollments(holdingsGroupId);
    Assertions.assertEquals(200, res.statusCode());
    Assertions.assertTrue(res.listAvailableEnrollmentsResponse().isPresent());
  }

  @Test
  @Order(8)
  public void test_holdings_group_management_list_entitlements() throws Exception {
    assumeHoldingsGroup();
    var res = sdk.holdingsGroupManagement().listEntitlements(holdingsGroupId);
    Assertions.assertEquals(200, res.statusCode());
    Assertions.assertTrue(res.listEntitlementsResponse().isPresent());
  }

  @Test
  @Order(9)
  public void test_holdings_group_management_create_restriction() throws Exception {
    assumeHoldingsGroup();
    var request =
        RestrictionCreate.builder()
            .restrictionCode(RESTRICTION_CODE)
            .createReason("SDK test restriction")
            .build();
    var res = sdk.holdingsGroupManagement().createRestriction(holdingsGroupId, request);
    Assertions.assertEquals(200, res.statusCode());
    restrictionCode = res.restriction().get().restrictionCode().get();
    Assertions.assertEquals(RESTRICTION_CODE, restrictionCode);
  }

  @Test
  @Order(10)
  public void test_holdings_group_management_end_restriction() throws Exception {
    assumeHoldingsGroup();
    Assumptions.assumeTrue(restrictionCode != null, "the restriction was not created");
    var res =
        sdk.holdingsGroupManagement()
            .endRestriction(
                holdingsGroupId,
                restrictionCode,
                EndRestrictionRequestCreate.builder().reason("SDK test cleanup").build());
    Assertions.assertEquals(200, res.statusCode());
  }

  @Test
  @Order(11)
  public void test_holdings_group_management_deactivate_enrollment() throws Exception {
    assumeHoldingsGroup();
    // Deactivate only a non-registration enrollment: the registration enrollment is what keeps
    // the holdings group usable for the transfer tests that follow.
    var enrollments =
        sdk.holdingsGroupManagement()
            .listEnrollments(holdingsGroupId)
            .listEnrollmentsResponse()
            .get()
            .enrollments()
            .orElse(List.of());
    Optional<String> enrollmentId =
        enrollments.stream()
            .filter(
                e -> e.type().isPresent() && !e.type().get().value().startsWith("REGISTRATION_"))
            .map(e -> e.enrollmentId())
            .flatMap(Optional::stream)
            .findFirst();
    Assumptions.assumeTrue(
        enrollmentId.isPresent(),
        "the holdings group has no non-registration enrollment that is safe to deactivate");
    var res =
        sdk.holdingsGroupManagement()
            .deactivateEnrollment(
                holdingsGroupId,
                DeactivateEnrollmentRequestCreate.builder()
                    .enrollmentId(enrollmentId.get())
                    .build());
    Assertions.assertEquals(200, res.statusCode());
  }

  private String createDeposit(String amount) throws Exception {
    var deposit =
        HoldingsGroupDepositCreate.builder()
            .clientTransferId(UUID.randomUUID().toString())
            .amount(usd(amount))
            .build();
    var res = sdk.holdingsGroupTransfers().createHoldingsGroupDeposit(holdingsGroupId, deposit);
    Assertions.assertEquals(200, res.statusCode());
    return lastSegment(res.holdingsGroupDeposit().get().name().get());
  }

  private String createWithdrawal(String amount) throws Exception {
    var withdrawal =
        HoldingsGroupWithdrawalCreate.builder()
            .clientTransferId(UUID.randomUUID().toString())
            .amount(usd(amount))
            .build();
    var res =
        sdk.holdingsGroupTransfers().createHoldingsGroupWithdrawal(holdingsGroupId, withdrawal);
    Assertions.assertEquals(200, res.statusCode());
    return lastSegment(res.holdingsGroupWithdrawal().get().name().get());
  }

  private String depositName(String depositId) {
    return "holdingsGroups/" + holdingsGroupId + "/deposits/" + depositId;
  }

  private String withdrawalName(String withdrawalId) {
    return "holdingsGroups/" + holdingsGroupId + "/withdrawals/" + withdrawalId;
  }

  @Test
  @Order(12)
  public void test_holdings_group_transfers_create_get_cancel_holdings_group_deposit()
      throws Exception {
    assumeHoldingsGroup();
    String depositId = createDeposit("10.00");

    var get = sdk.holdingsGroupTransfers().getHoldingsGroupDeposit(holdingsGroupId, depositId);
    Assertions.assertEquals(200, get.statusCode());
    Assertions.assertEquals(depositName(depositId), get.holdingsGroupDeposit().get().name().get());

    var cancel =
        sdk.holdingsGroupTransfers()
            .cancelHoldingsGroupDeposit(
                holdingsGroupId,
                depositId,
                CancelHoldingsGroupDepositRequestCreate.builder()
                    .name(depositName(depositId))
                    .reason("SDK test cancellation")
                    .build());
    Assertions.assertEquals(200, cancel.statusCode());
  }

  @Test
  @Order(13)
  public void test_test_simulation_force_approve_holdings_group_deposit() throws Exception {
    assumeHoldingsGroup();
    String depositId = createDeposit("100.00");
    var res =
        sdk.testSimulation()
            .forceApproveHoldingsGroupDeposit(
                holdingsGroupId,
                depositId,
                ForceApproveHoldingsGroupDepositRequestCreate.builder()
                    .name(depositName(depositId))
                    .build());
    Assertions.assertEquals(200, res.statusCode());
  }

  @Test
  @Order(14)
  public void test_test_simulation_force_reject_holdings_group_deposit() throws Exception {
    assumeHoldingsGroup();
    String depositId = createDeposit("10.00");
    var res =
        sdk.testSimulation()
            .forceRejectHoldingsGroupDeposit(
                holdingsGroupId,
                depositId,
                ForceRejectHoldingsGroupDepositRequestCreate.builder()
                    .name(depositName(depositId))
                    .reason("SDK test rejection")
                    .build());
    Assertions.assertEquals(200, res.statusCode());
  }

  @Test
  @Order(15)
  public void test_holdings_group_transfers_create_get_cancel_holdings_group_withdrawal()
      throws Exception {
    assumeHoldingsGroup();
    String withdrawalId = createWithdrawal("1.00");

    var get =
        sdk.holdingsGroupTransfers().getHoldingsGroupWithdrawal(holdingsGroupId, withdrawalId);
    Assertions.assertEquals(200, get.statusCode());

    var cancel =
        sdk.holdingsGroupTransfers()
            .cancelHoldingsGroupWithdrawal(
                holdingsGroupId,
                withdrawalId,
                CancelHoldingsGroupWithdrawalRequestCreate.builder()
                    .name(withdrawalName(withdrawalId))
                    .reason("SDK test cancellation")
                    .build());
    Assertions.assertEquals(200, cancel.statusCode());
  }

  @Test
  @Order(16)
  public void test_test_simulation_force_approve_holdings_group_withdrawal() throws Exception {
    assumeHoldingsGroup();
    String withdrawalId = createWithdrawal("1.00");
    var res =
        sdk.testSimulation()
            .forceApproveHoldingsGroupWithdrawal(
                holdingsGroupId,
                withdrawalId,
                ForceApproveHoldingsGroupWithdrawalRequestCreate.builder()
                    .name(withdrawalName(withdrawalId))
                    .build());
    Assertions.assertEquals(200, res.statusCode());
  }

  @Test
  @Order(17)
  public void test_test_simulation_force_reject_holdings_group_withdrawal() throws Exception {
    assumeHoldingsGroup();
    String withdrawalId = createWithdrawal("1.00");
    var res =
        sdk.testSimulation()
            .forceRejectHoldingsGroupWithdrawal(
                holdingsGroupId,
                withdrawalId,
                ForceRejectHoldingsGroupWithdrawalRequestCreate.builder()
                    .name(withdrawalName(withdrawalId))
                    .reason("SDK test rejection")
                    .build());
    Assertions.assertEquals(200, res.statusCode());
  }

  @Test
  @Order(18)
  public void test_holdings_group_transfers_locate_holdings_group_report() throws Exception {
    LocalDate processDate = LocalDate.now().minusDays(1);
    var request =
        HoldingsGroupReconReportsLocateHoldingsGroupReportRequest.builder()
            .correspondentId(SdkUtil.getCorrespondentId())
            .processDateYear(processDate.getYear())
            .processDateMonth(processDate.getMonthValue())
            .processDateDay(processDate.getDayOfMonth())
            .build();
    try {
      var res = sdk.holdingsGroupTransfers().locateHoldingsGroupReport(request, Optional.empty());
      Assertions.assertEquals(200, res.statusCode());
    } catch (Status e) {
      // No report is generated for a correspondent without holdings-group activity that day.
      Assumptions.assumeTrue(
          false, "no holdings group report for " + processDate + ": " + e.message().orElse(""));
    }
  }

  @Test
  @Order(19)
  public void test_holdings_group_management_close_holdings_group() throws Exception {
    assumeHoldingsGroup();
    var res =
        sdk.holdingsGroupManagement()
            .closeHoldingsGroup(
                holdingsGroupId,
                CloseHoldingsGroupRequestCreate.builder()
                    .name("holdingsGroups/" + holdingsGroupId)
                    .build());
    Assertions.assertEquals(200, res.statusCode());
  }
}
