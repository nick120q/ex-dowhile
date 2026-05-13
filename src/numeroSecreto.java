void main() {
    Scanner sc = new Scanner(System.in);
    IO.println("numero secreto");
    int choice, ns = 7;
    do{
        IO.println("Tente acertar o numero secreto:");
        choice = sc.nextInt();
    }while (choice != ns);
    IO.println("Parabéns! Você acertou!");
}