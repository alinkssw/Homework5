class BankAccount {
    private long moneyAmount;

    public long getMoneyAmount() {
        return moneyAmount;
    }

    public void setMoneyAmount(long newMoneyAmount) {
        moneyAmount = newMoneyAmount;
    }
    public void vivodMoneyAmount(long vMoneyAmount) {
        if (vMoneyAmount > 0 && moneyAmount >= vMoneyAmount){
            moneyAmount -= vMoneyAmount;
        }
        else{
            System.out.println("Не получилось снять деньги");
        }

    }

}