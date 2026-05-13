void main() {
    Scanner sc = new Scanner(System.in);
    int n1, n2, n3, choice;
    boolean sair = true;
    do{
        IO.println("ULTIMATE MEGA CALCULATOR 6.7.0\n");
        IO.println("DIGITA UM NUMERO AI: ");
        n1 = sc.nextInt();
        IO.println("DIGITA OUTRO: ");
        n2 = sc.nextInt();
        IO.println("O QUE VOCÊ  VAI QUERER FAZER COM ESSES NUMEROS??????\n" +
                "1- SOMAR\n" +
                "2- SUBTRAIR\n" +
                "3- MULTIPLICAR\n" +
                "4- DIVIDIR\n" +
                "5- SAIR DÃÃÃÃÃÃÃÃÃ");
        choice = sc.nextInt();
        if (choice == 1){
            n3 = n1 + n2;
            IO.println("A SOMA É IGUAL A: " + n3);
        }else if (choice == 2){
            n3 = n1 - n2;
            IO.println("A SUBTRACAO É IGUAL A: " + n3);
        }else if (choice == 3){
            n3 = n1 * n2;
            IO.println("A MULTIPLICACAO É IGUAL A: " + n3);
        }else if (choice == 4){
            n3 = n1 / n2;
            IO.println("A DIVISAO É IGUAL A: " + n3);
        }else if (choice == 5){
            sair = false;
        }
    }while(sair);
}