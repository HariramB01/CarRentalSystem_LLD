package enums;

public enum PaymentType {
    CASH("cash"),
    GOOGLE_PAY("google_pay"),
    PHONE_PAY("phone_pay"),
    PAYPAL("paypal"),
    CREDIT_CARD("credit_card"),
    DEBIT_CARD("debit_card");

    private String paymentType;

    PaymentType(String paymentType) {
        this.paymentType = paymentType;
    }

    public String getPaymentType() {
        return paymentType;
    }
}
