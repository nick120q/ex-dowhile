void main() {
    Scanner sc = new Scanner(System.in);
    int senha;
    int senhaTuff = 6742;
    do {
        IO.println("Digite a senha:");
        senha = sc.nextInt();
        if (senha != senhaTuff){
            IO.println("Senha incorreta. Tente novamente.");
        }
    }while (senha != senhaTuff);
    IO.println("Senha correta! Celular desbloqueado.");
}