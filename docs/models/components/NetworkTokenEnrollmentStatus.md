# NetworkTokenEnrollmentStatus

## Example Usage

```java
import com.gr4vy.sdk.models.components.NetworkTokenEnrollmentStatus;

NetworkTokenEnrollmentStatus value = NetworkTokenEnrollmentStatus.PENDING;

// Open enum: use .of() to create instances from custom string values
NetworkTokenEnrollmentStatus custom = NetworkTokenEnrollmentStatus.of("custom_value");
```


## Values

| Name         | Value        |
| ------------ | ------------ |
| `PENDING`    | pending      |
| `PROCESSING` | processing   |
| `SUCCEEDED`  | succeeded    |
| `FAILED`     | failed       |