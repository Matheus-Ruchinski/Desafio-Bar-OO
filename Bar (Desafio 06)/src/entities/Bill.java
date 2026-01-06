package entities;

public class Bill {

    private char gender;
    private int beer;
    private int barbecue;
    private int softDrink;

    public Bill(){

    }

    public Bill(char gender, int beer, int barbecue, int softDrink) {
        this.gender = gender;
        this.beer = beer;
        this .barbecue = barbecue;
        this.softDrink = softDrink;
    }

    public double feeding() {
        double valueGross = (double) (beer * 5.00) + (barbecue * 7.00) + (softDrink * 3.00);
        return valueGross;
    }

    public double cover() {
        double valueCouvert = 0.00;
        if (feeding() <= 30.00) {
            valueCouvert = 4.00;
        }
        return valueCouvert;
    }

    public double ticket() {
        double valueTicket = 0.00;
        if (gender == 'F') {
            valueTicket = 8.00;
        } else {
            valueTicket = 10.00;
        }
        return valueTicket;
    }

    public double total() {
        double valueTotal = feeding() + cover() + ticket();
        return valueTotal;
    }

}
