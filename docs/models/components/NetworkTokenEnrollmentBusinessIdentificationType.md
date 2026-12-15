# NetworkTokenEnrollmentBusinessIdentificationType

Visa's business identification types, without the personal IDs (`SSN`,
`SIN`) and `BID`, which requires contacting Visa first.

## Example Usage

```java
import com.gr4vy.sdk.models.components.NetworkTokenEnrollmentBusinessIdentificationType;

NetworkTokenEnrollmentBusinessIdentificationType value = NetworkTokenEnrollmentBusinessIdentificationType.ABN;

// Open enum: use .of() to create instances from custom string values
NetworkTokenEnrollmentBusinessIdentificationType custom = NetworkTokenEnrollmentBusinessIdentificationType.of("custom_value");
```


## Values

| Name               | Value              |
| ------------------ | ------------------ |
| `ABN`              | ABN                |
| `ACN`              | ACN                |
| `BIN`              | BIN                |
| `BIR`              | BIR                |
| `BN`               | BN                 |
| `BRN`              | BRN                |
| `BRNO`             | BRNO               |
| `CL`               | CL                 |
| `CLN`              | CLN                |
| `CNPJ`             | CNPJ               |
| `CORPORATE_NUMBER` | CORPORATE_NUMBER   |
| `CR`               | CR                 |
| `CUIT`             | CUIT               |
| `EDRPOU`           | EDRPOU             |
| `EIN`              | EIN                |
| `HKBR`             | HKBR               |
| `INI`              | INI                |
| `NATIONAL_ID`      | NATIONAL_ID        |
| `NIB`              | NIB                |
| `NID`              | NID                |
| `NZBN`             | NZBN               |
| `PAN`              | PAN                |
| `RFC`              | RFC                |
| `RNC`              | RNC                |
| `RUC`              | RUC                |
| `RUT`              | RUT                |
| `TC`               | TC                 |
| `UEN`              | UEN                |
| `USCI`             | USCI               |
| `VAT`              | VAT                |