import java.util.Scanner;

public class oxX {
    public static void main(String[] args) {
        char[][] board = {{' ',' ',' '},{' ',' ',' '},{' ',' ',' '}};
        char player = 'X';
        Scanner sc = new Scanner(System.in);
        int moves = 0;

        while (true) {
            for (int i=0;i<3;i++){
                System.out.println(" " + board[i][0] + " | " + board[i][1] + " | " + board[i][2]);
                if (i<2) System.out.println("---+---+---");
            }

            System.out.println("Гравець " + player + ", введи рядок і стовпець (1-3):");
            int r = sc.nextInt() - 1;
            int c = sc.nextInt() - 1;

            if (r<0||r>2||c<0||c>2||board[r][c] != ' ') {
                System.out.println("Невірний хід! Спробуй ще раз.");
                continue;
            }

            board[r][c] = player;
            moves++;

            if (checkWin(board, player)) {
                System.out.println("Гравець " + player + " переміг!");
                break;
            }
            if (moves == 9) {
                System.out.println("Нічия!");
                break;
            }
            player = (player == 'X') ? 'O' : 'X';
        }

        sc.close();
    }

    public static boolean checkWin(char[][] b, char p) {
        for (int i=0;i<3;i++){
            if (b[i][0]==p && b[i][1]==p && b[i][2]==p) return true;
            if (b[0][i]==p && b[1][i]==p && b[2][i]==p) return true;
        }
        if (b[0][0]==p && b[1][1]==p && b[2][2]==p) return true;
        if (b[0][2]==p && b[1][1]==p && b[2][0]==p) return true;
        return false;
    }
}
