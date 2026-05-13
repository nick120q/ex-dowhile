void main() {
    Scanner sc = new Scanner(System.in);
    String nome;
    int cadastros = 0;
    do{
        IO.println("Cadastre um nome: (digite sair para finalizar)");
        nome = sc.next();
        if(!nome.equalsIgnoreCase("sair")){
            cadastros++;
        }
    }while(!nome.equalsIgnoreCase("sair"));
    IO.println("Numero de pessoas cadastradas: " + cadastros);
}