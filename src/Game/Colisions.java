package Game;

public class Colisions {

    // ==========================================
    // MOVIMENTOS NA HORIZONTAL E VERTICAL (TORRE)
    // ==========================================

    public static int rightcolision(Board Tabuleiro, int position, int row) {
        int square = 7; // Valor por defeito: vai até ao fim do tabuleiro
        
        // Verifica do quadrado seguinte até à direita (índice aumenta)
        for (int i = position + 1; i <= 7; i++) {
            if (Tabuleiro.board[row][i] != null) {
                square = i; // Encontrou uma peça
                break;
            }
        }

        // Se encontrou uma peça, verifica a cor
        if (Tabuleiro.board[row][square] != null) {
            // Se for aliado, para no quadrado ANTERIOR
            if (Tabuleiro.getColor(row, square) == Tabuleiro.getColor(row, position)) {
                return square - 1;
            } else {
                return square; // Se for inimigo, pode comer (vai para esse quadrado)
            }
        }
        return square;
    }

    public static int leftcolision(Board Tabuleiro, int position, int row) {
        int square = 0; // Valor por defeito: vai até ao início do tabuleiro
        
        // Verifica do quadrado anterior até à esquerda (índice diminui)
        for (int i = position - 1; i >= 0; i--) {
            if (Tabuleiro.board[row][i] != null) {
                square = i;
                break;
            }
        }

        if (Tabuleiro.board[row][square] != null) {
            if (Tabuleiro.getColor(row, square) == Tabuleiro.getColor(row, position)) {
                return square + 1; // Se for aliado, para ANTES (à direita dele)
            } else {
                return square;
            }
        }
        return square;
    }

    public static int upcolision(Board Tabuleiro, int position, int column) {
        int square = 0;
        
        // CIMA: O índice da linha diminui (vai em direção ao 0)
        for (int i = position - 1; i >= 0; i--) {
            if (Tabuleiro.board[i][column] != null) {
                square = i;
                break;
            }
        }

        if (Tabuleiro.board[square][column] != null) {
            if (Tabuleiro.getColor(square, column) == Tabuleiro.getColor(position, column)) {
                return square + 1; // Para no quadrado debaixo do aliado
            } else {
                return square;
            }
        }
        return square;
    }

    public static int downcolision(Board Tabuleiro, int position, int column) {
        int square = 7;
        
        // BAIXO: O índice da linha aumenta (vai em direção ao 7)
        for (int i = position + 1; i <= 7; i++) {
            if (Tabuleiro.board[i][column] != null) {
                square = i;
                break;
            }
        }

        if (Tabuleiro.board[square][column] != null) {
            if (Tabuleiro.getColor(square, column) == Tabuleiro.getColor(position, column)) {
                return square - 1; // Para no quadrado em cima do aliado
            } else {
                return square;
            }
        }
        return square;
    }

    // ==========================================
    // MOVIMENTOS NA DIAGONAL (BISPO / RAINHA)
    // ==========================================

    public static int[] leftupcolision(Board Tabuleiro, int x, int y) {
        int currentX = x - 1;
        int currentY = y - 1;
        int[] square = new int[2];

        // Enquanto estiver dentro do tabuleiro
        while (currentX >= 0 && currentY >= 0) {
            if (Tabuleiro.board[currentX][currentY] != null) { // Encontrou peça
                if (Tabuleiro.getColor(currentX, currentY) == Tabuleiro.getColor(x, y)) {
                    // Aliado: recua um passo na diagonal
                    square[0] = currentX + 1;
                    square[1] = currentY + 1;
                } else {
                    // Inimigo: fica com a casa para comer
                    square[0] = currentX;
                    square[1] = currentY;
                }
                return square;
            }
            // Avança na diagonal
            currentX--;
            currentY--;
        }
        
        // Se chegou ao fim do tabuleiro sem bater em nada, guarda a borda
        square[0] = currentX + 1;
        square[1] = currentY + 1;
        return square;
    }

    public static int[] leftdowncolision(Board Tabuleiro, int x, int y) {
        int currentX = x - 1;
        int currentY = y + 1; // Para baixo o Y aumenta
        int[] square = new int[2];

        while (currentX >= 0 && currentY <= 7) {
            if (Tabuleiro.board[currentX][currentY] != null) {
                if (Tabuleiro.getColor(currentX, currentY) == Tabuleiro.getColor(x, y)) {
                    square[0] = currentX + 1;
                    square[1] = currentY - 1; // Recua na diagonal
                } else {
                    square[0] = currentX;
                    square[1] = currentY;
                }
                return square;
            }
            currentX--;
            currentY++;
        }
        
        square[0] = currentX + 1;
        square[1] = currentY - 1;
        return square;
    }

    public static int[] rightupcolision(Board Tabuleiro, int x, int y) {
        int currentX = x + 1; // Para a direita o X aumenta
        int currentY = y - 1;
        int[] square = new int[2];

        while (currentX <= 7 && currentY >= 0) {
            if (Tabuleiro.board[currentX][currentY] != null) {
                if (Tabuleiro.getColor(currentX, currentY) == Tabuleiro.getColor(x, y)) {
                    square[0] = currentX - 1; // Recua
                    square[1] = currentY + 1; // Recua
                } else {
                    square[0] = currentX;
                    square[1] = currentY;
                }
                return square;
            }
            currentX++;
            currentY--;
        }

        square[0] = currentX - 1;
        square[1] = currentY + 1;
        return square;
    }

    public static int[] rightdowncolision(Board Tabuleiro, int x, int y) {
        int currentX = x + 1;
        int currentY = y + 1;
        int[] square = new int[2];

        while (currentX <= 7 && currentY <= 7) {
            if (Tabuleiro.board[currentX][currentY] != null) {
                if (Tabuleiro.getColor(currentX, currentY) == Tabuleiro.getColor(x, y)) {
                    square[0] = currentX - 1;
                    square[1] = currentY - 1;
                } else {
                    square[0] = currentX;
                    square[1] = currentY;
                }
                return square;
            }
            currentX++;
            currentY++;
        }

        square[0] = currentX - 1;
        square[1] = currentY - 1;
        return square;
    }
}