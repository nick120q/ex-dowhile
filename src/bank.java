void main() {
    Scanner sc = new Scanner(System.in);
    int choice;
    double sac, dep, money = 1000;
    boolean sair = true;
    do{
        IO.println("OMEGA BANK TUFF\n\n");
        IO.println("1- Ver saldo\n" +
                "2- Depositar\n" +
                "3- Sacar\n" +
                "4- Sair");
        choice = sc.nextInt();
        if (choice == 1){
            IO.println("Seu saldo é R$" + money);
        }else if (choice == 2){
            IO.println("Quanto você quer depositar???");
            dep = sc.nextDouble();
            money += dep;
            IO.println("Saldo atualizado!!");
        }else if (choice == 3){
            IO.println("Quanto você quer sacar????");
            sac = sc.nextDouble();
            money -= sac;
        }else{
            sair = false;
        }
    }while(sair);
}