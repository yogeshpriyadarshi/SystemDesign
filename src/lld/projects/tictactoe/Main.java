package lld.projects.tictactoe;

class Game  {
    private final char[] board=".........".toCharArray();
    private char turn='X';
    private boolean ended;
    void play(int i) {
        if(ended||i<0||i>=9||board[i]!='.')throw new IllegalArgumentException();
        board[i]=turn;
        int[][] lines= {
            {
                0,1,2
            }
            , {
                3,4,5
            }
            , {
                6,7,8
            }
            , {
                0,3,6
            }
            , {
                1,4,7
            }
            , {
                2,5,8
            }
            , {
                0,4,8
            }
            , {
                2,4,6
            }
        }
        ;
        for(int[] l:lines)if(board[l[0]]==turn&&board[l[1]]==turn&&board[l[2]]==turn) {
            ended=true;
            System.out.println(turn+" wins");
            return;
        }
        if(new String(board).indexOf('.')<0) {
            ended=true;
            System.out.println("Draw");
        }
        turn=turn=='X'?'O':'X';
    }
}
public class Main  {
    public static void main(String[] a) {
        Game g=new Game();
        for(int i:new int[] {
            0,3,1,4,2
        }
        )g.play(i);
    }
}
