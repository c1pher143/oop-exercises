public class CardTransaction implements Transaction {

    @Override
    public void deposit(Account account, double amount) throws BankTransactionException {
        // TODO:
        // 1. Check that account is a CardAccount
        // 2. Check that the card is not BLOCKED
        // 3. Add amount to card balance
        if (!(account instanceof CardAccount)) {
            throw new BankTransactionException("Account must be a CardAccount");
        }
        CardAccount cardAccount = (CardAccount) account;
        if (cardAccount.getCardStatus() == CardStatus.BLOCKED) {
            throw new BankTransactionException("Card is blocked");
        }
        cardAccount.setBalance(cardAccount.getBalance() + amount);
    }

    @Override
    public void withdraw(Account account, double amount)
            throws BankTransactionException, InsufficientFundsException {
        // TODO:
        // 1. Check that account is a CardAccount
        // 2. Check that the card is not BLOCKED
        // 3. Check that balance is enough
        // 4. Subtract amount from card balance
        if (!(account instanceof CardAccount)) {
            throw new BankTransactionException("Account must be a CardAccount");
        }
        CardAccount cardAccount = (CardAccount) account;
        if (cardAccount.getCardStatus() == CardStatus.BLOCKED) {
            throw new BankTransactionException("Card is blocked");
        }
        if (cardAccount.getBalance() < amount) {
            throw new InsufficientFundsException("Insufficient funds");
        }
        cardAccount.setBalance(cardAccount.getBalance() - amount);
    }

    @Override
    public void transfer(Account fromAccount, Account toAccount, double amount)
            throws BankTransactionException, InsufficientFundsException {
        // TODO:
        // 1. Check that both accounts are CardAccount objects
        // 2. Check that the source card is not BLOCKED
        // 3. Check that the target card is not BLOCKED
        // 4. Check that source card balance is enough
        // 5. Move money from source card to target card
        if (!(fromAccount instanceof CardAccount) || !(toAccount instanceof CardAccount)) {
            throw new BankTransactionException("Both accounts must be CardAccount objects");
        }
        CardAccount from = (CardAccount) fromAccount;
        CardAccount to = (CardAccount) toAccount;
        if (from.getCardStatus() == CardStatus.BLOCKED) {
            throw new BankTransactionException("Source card is blocked");
        }
        if (to.getCardStatus() == CardStatus.BLOCKED) {
            throw new BankTransactionException("Target card is blocked");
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
        // 1. Check that account is a CardAccount
        // 2. Return the card balance
        if (!(account instanceof CardAccount)) {
            throw new BankTransactionException("Account ust be a CardAccount");
        }
        return account.getBalance();
    }

    public void blockCard(CardAccount cardAccount) {
        // TODO:
        // Change card status to BLOCKED.
        cardAccount.setCardStatus(CardStatus.BLOCKED);
    }
}
