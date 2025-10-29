import java.util.Scanner;

public class WhileLoop {
    public static  void main(String[] args){
        Scanner leitura = new Scanner(System.in);
        double mediaAvalicaoDoFilme = 0;
        double nota = 0;
        int totalDeNotas = 0;


        while (nota != -1) {
            System.out.println("Diga a sua avalição para o filme ou -1 para encerrar");
            nota = leitura.nextDouble();

            if(nota != -1) {
                mediaAvalicaoDoFilme += nota;
                totalDeNotas++;
            }
        }

        System.out.println("Média de avaliações " + mediaAvalicaoDoFilme /3);


    }
}
