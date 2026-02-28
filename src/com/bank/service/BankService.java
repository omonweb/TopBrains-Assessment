package com.bank.service;

import com.bank.model.Account;
import com.bank.exception.*;

public class BankService {

    public void withdraw(Account account, double amount)
            throws InvalidAmountException,
            LimitExceededException,
            AccountInactiveException,
            InsufficientBalanceException {

        validateAmount(amount);
        validateAccountStatus(account);
        validateBalance(account, amount);

        account.deduct(amount);
        System.out.println("Withdrawal successful! Remaining Balance: ₹" + account.getBalance());
    }

    private void validateAmount(double amount)
            throws InvalidAmountException, LimitExceededException {

        if (amount <= 0) {
            throw new InvalidAmountException("Amount must be greater than zero.");
        }

        if (amount > 50000) {
            throw new LimitExceededException("Amount exceeds ₹50,000 withdrawal limit.");
        }
    }

    private void validateAccountStatus(Account account)
            throws AccountInactiveException {

        if (!account.isActive()) {
            throw new AccountInactiveException("Account is inactive.");
        }
    }

    private void validateBalance(Account account, double amount)
            throws InsufficientBalanceException {

        if (account.getBalance() < amount) {
            throw new InsufficientBalanceException("Insufficient balance.");
        }
    }
}