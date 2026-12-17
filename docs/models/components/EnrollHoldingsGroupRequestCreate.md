# EnrollHoldingsGroupRequestCreate

The request for enrolling a holdings group.


## Fields

| Field                                                                             | Type                                                                              | Required                                                                          | Description                                                                       | Example                                                                           |
| --------------------------------------------------------------------------------- | --------------------------------------------------------------------------------- | --------------------------------------------------------------------------------- | --------------------------------------------------------------------------------- | --------------------------------------------------------------------------------- |
| `enrollment`                                                                      | [EnrollmentCreate](../../models/components/EnrollmentCreate.md)                   | :heavy_check_mark:                                                                | An Enrollment represents programs the account may enroll in.                      |                                                                                   |
| `name`                                                                            | *String*                                                                          | :heavy_check_mark:                                                                | The name of the holdings group to enroll. Format: holdingsGroups/{holdings_group} | holdingsGroups/01HXYZ1234567890ABCDEFGHIJ                                         |