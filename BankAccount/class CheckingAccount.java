class  CheckingAccount extends Account{

    
    CheckingAccount(String owner, double rate){
        super(owner, rate); //가장 먼저 나와야함 
    }

    @Override
    String generateAcctNum(){
        return BankUtil.generateAcctNum(101, 201, 10000, 50000); 
    }
}