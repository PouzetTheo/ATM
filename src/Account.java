public class Account {
    Integer card_number;
    String last_name;
    String first_name;
    String iban;
    Integer pin;
    Integer money;

    Account(Integer card_number, String last_name, String first_name, String iban, Integer pin, Integer money) {
        this.card_number = card_number;
        this.last_name = last_name;
        this.first_name = first_name;
        this.iban = iban;
        this.pin = pin;
        this.money = money;
    }
}
