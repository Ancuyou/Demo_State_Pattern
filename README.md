# Vending Machine State Pattern Demo

Demo Java theo class diagram `VendingMachine` + `MachineState`.

## Cac class chinh

- `VendingMachine`
- `ProductSlot`
- `Product`
- `MachineState`
- `ReadyState`
- `OutOfStockState`
- `ProcessingPaymentState`
- `DispensingState`

## Chay demo

```powershell
mvn -q -DskipTests compile
java -cp target/classes com.company.ems.DemoApp
```

## Chay test

```powershell
mvn test
```

