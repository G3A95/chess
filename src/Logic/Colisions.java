package Logic;

public class Colisions {

    // ==========================================
    // MOVIMENTOS NA HORIZONTAL E VERTICAL (TORRE)
    // ==========================================

    // RIGHT (Direita): O X aumenta, o Y fica igual
    public static int rightcolision(Board Tabuleiro, int x, int y) {
        for (int i = x + 1; i <= 7; i++) {
            if (Tabuleiro.board[i][y] != null) {
                if (Tabuleiro.getBoardColor(i, y) == Tabuleiro.getBoardColor(x, y)) {
                    return i - 1; // Aliado: recua 1 casa
                } else {
                    return i;     // Inimigo: fica na casa (come)
                }
            }
        }
        return 7; // Se o caminho estiver livre, vai até ao limite (7)
    }

    // LEFT (Esquerda): O X diminui, o Y fica igual
    public static int leftcolision(Board Tabuleiro, int x, int y) {
        for (int i = x - 1; i >= 0; i--) {
            if (Tabuleiro.board[i][y] != null) {
                if (Tabuleiro.getBoardColor(i, y) == Tabuleiro.getBoardColor(x, y)) {
                    return i + 1; // Aliado: recua 1 casa para a direita
                } else {
                    return i;
                }
            }
        }
        return 0; // Limite esquerdo
    }

    // UP (Cima): O X fica igual, o Y diminui
    public static int upcolision(Board Tabuleiro, int x, int y) {
        for (int i = y - 1; i >= 0; i--) {
            if (Tabuleiro.board[x][i] != null) {
                if (Tabuleiro.getBoardColor(x, i) == Tabuleiro.getBoardColor(x, y)) {
                    return i + 1; 
                } else {
                    return i;
                }
            }
        }
        return 0; // Limite superior
    }

    // DOWN (Baixo): O X fica igual, o Y aumenta
    public static int downcolision(Board Tabuleiro, int x, int y) {
        for (int i = y + 1; i <= 7; i++) {
            if (Tabuleiro.board[x][i] != null) {
                if (Tabuleiro.getBoardColor(x, i) == Tabuleiro.getBoardColor(x, y)) {
                    return i - 1;
                } else {
                    return i;
                }
            }
        }
        return 7; // Limite inferior
    }


    // ==========================================
    // MOVIMENTOS NA DIAGONAL (BISPO / RAINHA)
    // ==========================================

    // LEFT-UP (Esquerda-Cima): X diminui, Y diminui
    public static int[] leftupcolision(Board Tabuleiro, int x, int y) {
        int currentX = x - 1;
        int currentY = y - 1;

        while (currentX >= 0 && currentY >= 0) {
            if (Tabuleiro.board[currentX][currentY] != null) {
                if (Tabuleiro.getBoardColor(currentX, currentY) == Tabuleiro.getBoardColor(x, y)) {
                    return new int[]{currentX + 1, currentY + 1}; // Recua
                } else {
                    return new int[]{currentX, currentY}; // Come
                }
            }
            currentX--;
            currentY--;
        }
        // Repare como o "+1" corrige perfeitamente a posição do limite do tabuleiro
        return new int[]{currentX + 1, currentY + 1}; 
    }

    // LEFT-DOWN (Esquerda-Baixo): X diminui, Y aumenta
    public static int[] leftdowncolision(Board Tabuleiro, int x, int y) {
        int currentX = x - 1;
        int currentY = y + 1;

        while (currentX >= 0 && currentY <= 7) {
            if (Tabuleiro.board[currentX][currentY] != null) {
                if (Tabuleiro.getBoardColor(currentX, currentY) == Tabuleiro.getBoardColor(x, y)) {
                    return new int[]{currentX + 1, currentY - 1};
                } else {
                    return new int[]{currentX, currentY};
                }
            }
            currentX--;
            currentY++;
        }
        return new int[]{currentX + 1, currentY - 1};
    }

    // RIGHT-UP (Direita-Cima): X aumenta, Y diminui
    public static int[] rightupcolision(Board Tabuleiro, int x, int y) {
        int currentX = x + 1;
        int currentY = y - 1;

        while (currentX <= 7 && currentY >= 0) {
            if (Tabuleiro.board[currentX][currentY] != null) {
                if (Tabuleiro.getBoardColor(currentX, currentY) == Tabuleiro.getBoardColor(x, y)) {
                    return new int[]{currentX - 1, currentY + 1};
                } else {
                    return new int[]{currentX, currentY};
                }
            }
            currentX++;
            currentY--;
        }
        return new int[]{currentX - 1, currentY + 1};
    }

    // RIGHT-DOWN (Direita-Baixo): X aumenta, Y aumenta
    public static int[] rightdowncolision(Board Tabuleiro, int x, int y) {
        int currentX = x + 1;
        int currentY = y + 1;

        while (currentX <= 7 && currentY <= 7) {
            if (Tabuleiro.board[currentX][currentY] != null) {
                if (Tabuleiro.getBoardColor(currentX, currentY) == Tabuleiro.getBoardColor(x, y)) {
                    return new int[]{currentX - 1, currentY - 1};
                } else {
                    return new int[]{currentX, currentY};
                }
            }
            currentX++;
            currentY++;
        }
        return new int[]{currentX - 1, currentY - 1};
    }
}