package skola.podminky_a_cykly;
import cz.gyarab.util.light.Matrix;
import cz.gyarab.util.Utils;
import cz.gyarab.util.light.LightColor;

public class Pole {
    public static void main(String[] args) {
        Matrix m = Matrix.createHorizontal(6);
        m.showWindow();
        int n = 0;
        while (n < 10) {
            for (int i = 0; i < m.getWidth(); i++) {
                m.setOn(i);
                Utils.sleep(250);
            }
            m.setOff(0);
            m.setOff(1);
            m.setOff(2);
            m.setOff(3);
            m.setOff(4);
            m.setOff(5);
            n++;
        }
        m.setColor(LightColor.RED);
        m.setOn(0);
        m.setOn(1);
        m.setOn(2);
        m.setOn(3);
        m.setOn(4);
        m.setOn(5);
    }
}
