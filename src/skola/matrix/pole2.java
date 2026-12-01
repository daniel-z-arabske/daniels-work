package skola.matrix;
import cz.gyarab.util.light.Matrix;
import cz.gyarab.util.Utils;
import cz.gyarab.util.light.LightColor;

public class pole2 {

    private static void lightUp(Matrix what, howToLigthUp how){
        lightUp(what, 0, how);
    }
    private static void lightUp(Matrix what, int delay, howToLigthUp how){
        for (int row = 0; row < what.getHeight(); row++){
            for (int col = 0; col < what.getWidth(); col++){
                switch (how) {
                    case LIGTH_UP -> what.setOn(col, row);
                    case SHUT_DOWN -> what.setOff(col, row);
                    case TOGGLE -> {
                        boolean state = what.isOff(col, row);
                        what.setOnOff(col, row, state);
                    }
                }
                Utils.sleep(delay);
            }
        }
    }
    public static void main(String[] args) {
        Matrix m = Matrix.createMatrix(6, 6);
        m.showWindow();
        lightUp(m, 50, howToLigthUp.LIGTH_UP);
        m.setOff(3, 3);
        lightUp(m, 10, howToLigthUp.TOGGLE);
        m.setColor(LightColor.RED);
        for (int i = 0; i < 6; i++){
            lightUp(m, howToLigthUp.TOGGLE);
            Utils.sleep(250);
        } //nastavit blikikani cele desky
    }
}
