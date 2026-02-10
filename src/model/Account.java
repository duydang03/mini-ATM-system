package model;

public class Account {
    private String Accountnumber;
    private String Ownername;
    private double Balance;

    public Account(String Accountnumber, String Ownername, Double Balance ){
        this.Accountnumber=Accountnumber;
        this.Ownername=Ownername;
        this.Balance=Balance;
    }

    public String getAccountnumber() {return Accountnumber;}
    public double getBalance() {return Balance;}
    public void setBalance(double Balance){this.Balance=Balance; }
}

