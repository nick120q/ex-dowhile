void main() {
    Scanner sc = new Scanner(System.in);
    int n, ns = 0;
    do{
        IO.println("Digite um número: (Digite 0 para parar)");
        n = sc.nextInt();
        ns += n;
    }while(n != 0);
    IO.println("A soma desses números é: " + ns);
}