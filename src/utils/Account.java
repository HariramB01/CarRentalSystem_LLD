package utils;

import java.time.LocalDateTime;

public class Account {

    private Integer id;
    private String accountNumber;
    private String accountName;
    private String aadharNumber;
    private String bankName;
    private double totalBalance;
    private LocalDateTime createdDateTime;
    private LocalDateTime updatedDateTime;

    public Account() {
    }

    public Account(String accountNumber, String accountName, String aadharNumber, String bankName, double totalBalance) {
        this.accountNumber = accountNumber;
        this.accountName = accountName;
        this.aadharNumber = aadharNumber;
        this.bankName = bankName;
        this.totalBalance = totalBalance;
        this.createdDateTime = LocalDateTime.now();;
        this.updatedDateTime = LocalDateTime.now();;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public String getAadharNumber() {
        return aadharNumber;
    }

    public void setAadharNumber(String aadharNumber) {
        this.aadharNumber = aadharNumber;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public double getTotalBalance() {
        return totalBalance;
    }

    public void setTotalBalance(double totalBalance) {
        this.totalBalance = totalBalance;
    }

    public LocalDateTime getCreatedDateTime() {
        return createdDateTime;
    }

    public void setCreatedDateTime(LocalDateTime createdDateTime) {
        this.createdDateTime = createdDateTime;
    }

    public LocalDateTime getUpdatedDateTime() {
        return updatedDateTime;
    }

    public void setUpdatedDateTime(LocalDateTime updatedDateTime) {
        this.updatedDateTime = updatedDateTime;
    }

    @Override
    public String toString() {
        return "Account{" +
                "id=" + id +
                ", accountName='" + accountName + '\'' +
                ", aadharNumber='" + aadharNumber + '\'' +
                ", bankName='" + bankName + '\'' +
                ", totalBalance=" + totalBalance +
                ", createdDateTime=" + createdDateTime +
                ", updatedDateTime=" + updatedDateTime +
                '}';
    }
}
