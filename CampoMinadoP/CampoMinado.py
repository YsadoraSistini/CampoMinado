import random
import os

class CampoMinado:
    # constantes
    MAX_COL = 8
    MAX_LIN = 3

    def __init__(self):
        self.campo = [[" " for _ in range(self.MAX_COL)] for _ in range(self.MAX_LIN)]
        self.bombas = [[" " for _ in range(self.MAX_COL)] for _ in range(self.MAX_LIN)]
        self.resultado = ""
        self.linha = 0
        self.coluna = 0

    def inicializa_campo(self):
        for i in range(self.MAX_LIN):
            for j in range(self.MAX_COL):
                self.campo[i][j] = " "
                self.bombas[i][j] = " "
                variavel = random.randint(1, 3)
                if variavel > 2:
                    self.bombas[i][j] = "X"

    def imprimir_borda(self, ultimo):
        print("+", end="")
        for j in range(self.MAX_COL):
            print("---+", end="")
        print()

    def imprimir_campo(self):
        #(Parecido com a clrscr de limpeza de tela)
        os.system('cls' if os.name == 'nt' else 'clear')
        
        for i in range(self.MAX_LIN):
            self.imprimir_borda(False)
            for j in range(self.MAX_COL):
                print(f" {self.campo[i][j]} |", end="")
            print(f" {i + 1}")
        self.imprimir_borda(True)

    def valida_resultado(self):
        resultado = "Ganhou"
        
        for linha in range(self.MAX_LIN):
            for coluna in range(self.MAX_COL):
                if self.campo[linha][coluna] == " " and self.bombas[linha][coluna] == " ":
                    resultado = "Jogando"
                    break
            if resultado == "Jogando":
                break
                
        return resultado

    def jogar(self):
        self.inicializa_campo()
        self.resultado = "Jogando"
        
        while self.resultado == "Jogando":
            self.imprimir_campo()
            print("Onde vai jogar?")
            
            self.linha = 0
            while self.linha < 1 or self.linha > self.MAX_LIN:
                try:
                    self.linha = int(input("Informe a linha: "))
                    if self.linha < 1 or self.linha > self.MAX_LIN:
                        print("Linha Inválida")
                except ValueError:
                    print("Por favor, digite um número válido.")
                    self.linha = 0
            
            self.coluna = 0
            while self.coluna < 1 or self.coluna > self.MAX_COL:
                try:
                    self.coluna = int(input("Informe a coluna: "))
                    if self.coluna < 1 or self.coluna > self.MAX_COL:
                        print("Coluna Inválida")
                except ValueError:
                    print("Por favor, digite um número válido.")
                    self.coluna = 0
            
            linha_idx = self.linha - 1
            coluna_idx = self.coluna - 1
            
            if self.bombas[linha_idx][coluna_idx] == "X":
                self.campo[linha_idx][coluna_idx] = "B"
                self.resultado = "Perde, acertou uma mina"
            else:
                self.campo[linha_idx][coluna_idx] = "X"
                self.resultado = self.valida_resultado()
        
        self.imprimir_campo()
        print(self.resultado)

if __name__ == "__main__":
    jogo = CampoMinado()
    jogo.jogar()