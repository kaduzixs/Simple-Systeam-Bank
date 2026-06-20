import java.util.Scanner;
public class bank{

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        bank conta = new bank("Nothing is Real", 5000);

        int opcoes;
         
        do{
            System.out.println("\n --------Bank-------");
            System.out.println("1 - Consultar o saldo");
            System.out.println("2 - Deposit");
            System.out.println("3 - withdrawal");
            System.out.println("0 - Exit");
            System.out.println("your choice: ");

            opcoes = scanner.nextInt();

            if(opcoes == 1)
                conta.ConsultaSaldo();
            if(opcoes == 2){
                System.out.println("Value of deposit: ");
                double deposit = scanner.nextDouble();
                conta.deposito(deposit);
            }
            if(opcoes == 3){
                System.out.println("Value of saque: ");
                double saque = scanner.nextDouble();
                conta.saque(saque);
            }
            if(opcoes == 0)
                System.out.println("Finaly");
            if(opcoes < 0 || opcoes > 3)
                System.out.println("Invalid");


        }
        while(opcoes != 0);

        scanner.close();


    }

    private String titular;
    private double saldo;

    public bank(String titular, double saldoInicial){
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public void deposito(double valor){
        saldo +=valor;
        System.out.println("Deposito foi realizado com sucesso!!");
    }

    public void saque(double valor){
        if(valor<= saldo){
            saldo -= valor;
            System.out.println("Saque realizado!!");
        }
        else 
            System.out.println("Não tem dinheiro o suficiente para este saque!!");

    }

    public void ConsultaSaldo(){
        System.out.println("Saldo: R$"+saldo);
    }

    public String getTitular(){
        return titular;
    }
    
}