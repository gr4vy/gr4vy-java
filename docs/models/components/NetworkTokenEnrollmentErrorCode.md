# NetworkTokenEnrollmentErrorCode

## Example Usage

```java
import com.gr4vy.sdk.models.components.NetworkTokenEnrollmentErrorCode;

NetworkTokenEnrollmentErrorCode value = NetworkTokenEnrollmentErrorCode.ALREADY_CONFIGURED;

// Open enum: use .of() to create instances from custom string values
NetworkTokenEnrollmentErrorCode custom = NetworkTokenEnrollmentErrorCode.of("custom_value");
```


## Values

| Name                 | Value                |
| -------------------- | -------------------- |
| `ALREADY_CONFIGURED` | already_configured   |
| `ALREADY_REGISTERED` | already_registered   |
| `PROVIDER_ERROR`     | provider_error       |
| `REJECTED`           | rejected             |
| `TIMEOUT`            | timeout              |