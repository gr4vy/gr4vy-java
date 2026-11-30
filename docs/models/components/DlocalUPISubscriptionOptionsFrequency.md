# DlocalUPISubscriptionOptionsFrequency

Indicates the frequency for the subscription. Allowed values are: `WEEKLY`, `MONTHLY`, `SEMI_ANNUAL`, `ANNUAL`.

## Example Usage

```java
import com.gr4vy.sdk.models.components.DlocalUPISubscriptionOptionsFrequency;

DlocalUPISubscriptionOptionsFrequency value = DlocalUPISubscriptionOptionsFrequency.WEEKLY;

// Open enum: use .of() to create instances from custom string values
DlocalUPISubscriptionOptionsFrequency custom = DlocalUPISubscriptionOptionsFrequency.of("custom_value");
```


## Values

| Name          | Value         |
| ------------- | ------------- |
| `WEEKLY`      | WEEKLY        |
| `MONTHLY`     | MONTHLY       |
| `SEMI_ANNUAL` | SEMI_ANNUAL   |
| `ANNUAL`      | ANNUAL        |