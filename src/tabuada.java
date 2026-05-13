void main() {
    Scanner sc = new Scanner(System.in);
    int tabuada, i = 1;
    IO.println("Qual tabuada você quer MUITO saber?? ;)");
    tabuada = sc.nextInt();
    do {
        IO.println(tabuada + "x" + i + "=" + tabuada * i);
        i++;
    }while(i <= 10);
}