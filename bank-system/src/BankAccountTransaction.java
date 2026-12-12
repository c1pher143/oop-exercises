public class BankAccountTransaction implements Transaction {

    @Override
    public void deposit(Account account, double amount) throws BankTransactionException {
        // TODO:
        // 1. Check that account is a BankAccount
        // 2. Check that bank account type is DEBIT
        // 3. Add amount to balance
        if (!(account instanceof BankAccount)) {
            throw new BankTransactionException("Account must be a BankAccount");
        }
        BankAccount bankAccount = (BankAccount) account;
        if (bankAccount.getBankAccountType() != BankAccountType.DEBIT) {
            throw new BankTransactionException("Deposit is only allowed for DEBIT accounts");
        }
        bankAccount.setBalance(bankAccount.getBalance() + amount);
    }

    @Override
    public void withdraw(Account account, double amount)
            throws BankTransactionException, InsufficientFundsException {
        // TODO:
        // 1. Check that account is a BankAccount
        // 2. Check that bank account type is CREDIT
        // 3. Check that balance is enough
        // 4. Subtract amount from balance
        if (!(account instanceof BankAccount)) {
            throw new BankTransactionException("Account must be a BankAccount");
        }
        BankAccount bankAccount = (BankAccount) account;
        if (bankAccount.getBankAccountType() != BankAccountType.CREDIT) {
            throw new BankTransactionException("Withdraw is only allowed for CREDIT accounts");
        }
        if (bankAccount.getBalance() < amount) {
            throw new InsufficientFundsException("Insufficient funds");
        }
        bankAccount.setBalance(bankAccount.getBalance() - amount);
    }

    @Override
    public void transfer(Account fromAccount, Account toAccount, double amount)
            throws BankTransactionException, InsufficientFundsException {
        // TODO:
        // 1. Check that both accounts are BankAccount objects
        // 2. Check that money goes from DEBIT account to CREDIT account
        // 3. Check that source account balance is enough
        // 4. Move money from source account to target account
        if (!(fromAccount instanceof BankAccount) || !(toAccount instanceof BankAccount)) {
            throw new BankTransactionException("Both accounts must be BankAccount objects");
        }
        BankAccount from = (BankAccount) fromAccount;
        BankAccount to = (BankAccount) toAccount;
        if (from.getBankAccountType() != BankAccountType.DEBIT || to.getBankAccountType() != BankAccountType.CREDIT) {
            throw new BankTransactionException("Transfer is only allowed from DEBIT to CREDIT account");
        }
        if (from.getBalance() < amount) {
            throw new InsufficientFundsException("Insufficient funds");
        }
        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);
    }

    @Override
    public double checkBalance(Account account) throws BankTransactionException {
        // TODO:
        // 1. Check that account is a BankAccount
        // 2. Return the bank account balance
        if (!(account instanceof BankAccount)) {
            throw new BankTransactionException("Account must be a BankAccount");
        }
        return account.getBalance();
    }
}
