import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        Scanner leitura = new Scanner(System.in);

        ConsultaCEP consultaCEP = new ConsultaCEP();
        System.out.println("digite o CEP a consultar:");
        var cep = leitura.nextLine();

        try {
            Endereco novoEndereco = consultaCEP.BuscaEndereco(cep);
            System.out.println(novoEndereco);
            GeradorDeArquivo gerador = new GeradorDeArquivo();
            gerador.salvaJson(novoEndereco);
        }catch (RuntimeException | IOException e){
            System.out.println(e.getMessage());
            System.out.println("finalizando");
        }


    }
}