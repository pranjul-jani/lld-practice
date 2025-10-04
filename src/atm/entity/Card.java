package atm.entity;

public class Card {

    private final String cardId;
    private final String accountId;

    public Card(String cardId, String accountId) {
        this.cardId = cardId;
        this.accountId = accountId;
    }

    public String getCardId() {
        return cardId;
    }

    public String getAccountId() {
        return accountId;
    }
}
