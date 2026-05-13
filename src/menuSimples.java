void main() {
    Scanner sc = new Scanner(System.in);
    int choice;
    boolean sair = true;
    do{
        IO.println("1- Olá :)\n" +
                "2- 67 42\n" +
                "3- Sair :(");
        choice = sc.nextInt();

        if(choice == 1){
            IO.println("Olá seu larpudo :D");
        }else if (choice == 2){
            IO.println("Resenhou seu aurudo :P");
        }else if (choice == 3){
            sair = false;
        }else{
            IO.println("SEU RESENHA, DIGITA CERTO ");
        }
    }while(sair);
}