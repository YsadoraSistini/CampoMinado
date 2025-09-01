import java.util.Random;
import java.util.Scanner;

public class CampoMinado {

    //Criação de constantes
    private static final int MAX_COL = 8;
    private static final int MAX_LIN = 3;

    private String[][] bombas;
    private String[][] campo;
    private String resultado;
    private Integer linha;
    private Integer coluna;
    private Random random;
    private Scanner scanner;

    public CampoMinado(){
        this.campo = new String[MAX_LIN][MAX_COL];
        this.bombas = new String[MAX_LIN][MAX_COL];
        this.random = new Random();
        this.scanner = new Scanner(System.in);
    }

    public void inicializaCampo() { 
    int variavel; 
    for (int i = 0; i < MAX_LIN; i++) { 
        for (int j = 0; j < MAX_COL; j++) { 
            campo[i][j] = " "; 
            bombas[i][j] = " "; 
            variavel = random.nextInt(3) + 1; 
            if (variavel > 2) {
                bombas[i][j] = "X"; 
            }
        }
    }
}

    public void imprimirCampo(){
        System.out.print("\033[H\033[2J");
        System.out.flush();

        for(int i = 0; i < MAX_LIN; i++){
            imprimirBorda(false);
            for(int j = 0; j < MAX_COL; j++){
                System.out.print(" " + campo[i][j] + " |");
            }
            System.out.println(i + 1);
        }
        imprimirBorda(true);
    }


    public void imprimirBorda(boolean ultimo) {
        System.out.print("+");
        for (int j = 0; j < MAX_COL; j++) {
            System.out.print("---+");
        }
        System.out.println();
    }

    public String validaResultado() {
    String resultado = "Ganhou";  

    for (int linha = 0; linha < MAX_LIN; linha++) {
        for (int coluna = 0; coluna < MAX_COL; coluna++) {
            if (campo[linha][coluna].equals(" ") && 
                bombas[linha][coluna].equals(" ")) {
                resultado = "Jogando"; 
                break;  
            }
        }
        if (resultado.equals("Jogando")) {
            break;  
        }
    }
    return resultado;
}

    public void jogar() {
    inicializaCampo();
    resultado = "Jogando";
    
    while(resultado.equals("Jogando")) {
        imprimirCampo();
        System.out.println("Onde vai jogar?");
        
        linha = 0;
        while(linha < 1 || linha > MAX_LIN) {
            System.out.print("Informe a linha: ");
            linha = scanner.nextInt();
            if(linha < 1 || linha > MAX_LIN) {
                System.out.println("Linha Inválida");
            }
        }
        
        coluna = 0;
        while(coluna < 1 || coluna > MAX_COL) {
            System.out.print("Informe a coluna: ");
            coluna = scanner.nextInt();
            if(coluna < 1 || coluna > MAX_COL) {
                System.out.println("Coluna Inválida");
            }
        }
        
        int linhaIdx = linha - 1;
        int colunaIdx = coluna - 1;
        
        if(bombas[linhaIdx][colunaIdx].equals("X")) {
            campo[linhaIdx][colunaIdx] = "B";
            resultado = "Perde, acertou uma mina";
        } else {
            campo[linhaIdx][colunaIdx] = "X";
            resultado = validaResultado();
        }
    }
    
    imprimirCampo();
    System.out.println(resultado);
}

public static void main(String[] args) {
        CampoMinado jogo = new CampoMinado();
        jogo.jogar();
    }
}

