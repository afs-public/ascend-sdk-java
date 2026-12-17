package com.apexfintechsolutions.ascendsdk;

import com.apexfintechsolutions.ascendsdk.models.components.*;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.Order;

/**
 * Prospective offerings (list, get) and indications of interest on one of them (create, get, list,
 * update, delete) for the alternative-investments test account.
 */
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestAlternativeProspectiveOfferings {
  private SDK sdk;
  private AlternativeProspectiveOffering offering;
  private String indicationOfInterestId;

  @BeforeAll
  public void setup() throws Exception {
    Assumptions.assumeTrue(System.getenv("BASE_URL") != null, "BASE_URL is not set");
    sdk = SdkUtil.getSdk();
  }

  @Test
  @Order(1)
  public void test_alternative_prospective_offerings_list_alternative_prospective_offerings()
      throws Exception {
    var res =
        sdk.alternativeProspectiveOfferings()
            .listAlternativeProspectiveOfferings(
                Optional.of(25), Optional.empty(), Optional.empty());
    Assertions.assertEquals(200, res.statusCode());
    List<AlternativeProspectiveOffering> offerings =
        res.listAlternativeProspectiveOfferingsResponse()
            .get()
            .alternativeProspectiveOfferings()
            .orElse(List.of());
    if (!offerings.isEmpty()) {
      offering = offerings.get(0);
    }
  }

  private void assumeOffering() {
    Assumptions.assumeTrue(offering != null, "no prospective offerings in UAT");
  }

  @Test
  @Order(2)
  public void test_alternative_prospective_offerings_get_alternative_prospective_offering()
      throws Exception {
    assumeOffering();
    String offeringId = offering.alternativeProspectiveOfferingId().get();
    var res = sdk.alternativeProspectiveOfferings().getAlternativeProspectiveOffering(offeringId);
    Assertions.assertEquals(200, res.statusCode());
    Assertions.assertEquals(
        offeringId,
        res.alternativeProspectiveOffering().get().alternativeProspectiveOfferingId().get());
  }

  @Test
  @Order(3)
  public void test_indication_of_interests_create_indication_of_interest() throws Exception {
    assumeOffering();
    Assumptions.assumeTrue(
        offering.preIpoCompanyId().isPresent(), "the prospective offering has no pre-IPO company");
    var request =
        IndicationOfInterestCreate.builder()
            .companyId(offering.preIpoCompanyId().get())
            .amount(DecimalCreate.builder().value("1000").build())
            .offeringType(OfferingType.PROSPECTIVE_OFFERING)
            .build();
    var res =
        sdk.indicationOfInterests().createIndicationOfInterest(AltsUtil.ALTS_ACCOUNT_ID, request);
    Assertions.assertEquals(200, res.statusCode());
    indicationOfInterestId = res.indicationOfInterest().get().indicationOfInterestId().get();
  }

  private void assumeIndicationOfInterest() {
    Assumptions.assumeTrue(
        indicationOfInterestId != null, "the indication of interest was not created");
  }

  @Test
  @Order(4)
  public void test_indication_of_interests_get_indication_of_interest() throws Exception {
    assumeIndicationOfInterest();
    var res =
        sdk.indicationOfInterests()
            .getIndicationOfInterest(AltsUtil.ALTS_ACCOUNT_ID, indicationOfInterestId);
    Assertions.assertEquals(200, res.statusCode());
    Assertions.assertEquals(
        indicationOfInterestId, res.indicationOfInterest().get().indicationOfInterestId().get());
  }

  @Test
  @Order(5)
  public void test_indication_of_interests_list_indication_of_interests() throws Exception {
    assumeIndicationOfInterest();
    var res = sdk.indicationOfInterests().listIndicationOfInterests(AltsUtil.ALTS_ACCOUNT_ID);
    Assertions.assertEquals(200, res.statusCode());
    Assertions.assertTrue(res.listIndicationOfInterestsResponse().isPresent());
  }

  @Test
  @Order(6)
  public void test_indication_of_interests_update_indication_of_interest() throws Exception {
    assumeIndicationOfInterest();
    var update =
        IndicationOfInterestUpdate.builder()
            .amount(DecimalUpdate.builder().value("2000").build())
            .build();
    var res =
        sdk.indicationOfInterests()
            .updateIndicationOfInterest(
                AltsUtil.ALTS_ACCOUNT_ID,
                indicationOfInterestId,
                Optional.of("amount"),
                update,
                Optional.empty());
    Assertions.assertEquals(200, res.statusCode());
  }

  @Test
  @Order(7)
  public void test_indication_of_interests_delete_indication_of_interest() throws Exception {
    assumeIndicationOfInterest();
    var res =
        sdk.indicationOfInterests()
            .deleteIndicationOfInterest(AltsUtil.ALTS_ACCOUNT_ID, indicationOfInterestId);
    Assertions.assertEquals(200, res.statusCode());
  }
}
