package ukol.hraciKostka;
import cz.gyarab.util.light.Matrix;
import cz.gyarab.util.Utils;
import cz.gyarab.util.light.LightColor;

public class matrixKostka {
    moznosti cisloNaKostce = moznosti.JEDNA;
    Matrix m;
    

    public matrixKostka(){}

    public moznosti getCisloNaKostce(){
        return cisloNaKostce;
    }

    public static void setCisloNaKostce(Matrix what, moznosti cisloNaKostce){
        switch (cisloNaKostce) {
            case JEDNA -> {for(moznosti.Bod bod : moznosti.JEDNA.getBody()){what.setOn(bod.col(), bod.row());}}
            case DVA -> {for(moznosti.Bod bod : moznosti.DVA.getBody()){what.setOn(bod.col(), bod.row());}}
            case TRI -> {for(moznosti.Bod bod : moznosti.TRI.getBody()){what.setOn(bod.col(), bod.row());}}
            case CTYRI -> {for(moznosti.Bod bod : moznosti.CTYRI.getBody()){what.setOn(bod.col(), bod.row());}}
            case PET -> {for(moznosti.Bod bod : moznosti.PET.getBody()){what.setOn(bod.col(), bod.row());}}
            case SEST -> {for(moznosti.Bod bod : moznosti.SEST.getBody()){what.setOn(bod.col(), bod.row());}}
        } 
            
    }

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

    public static void lightFlash(Matrix what, int delay, int amount){
        for (int i = 0; i < amount; i++){
            lightUp(what, howToLigthUp.LIGTH_UP);
            Utils.sleep(delay);
            lightUp(what, howToLigthUp.SHUT_DOWN);
            Utils.sleep(delay);
        }
    }

    public static void main(String[] args) {
        Matrix m = Matrix.createMatrix(5, 5);
        m.showWindow();
        m.setColor(LightColor.RED);
        lightUp(m, howToLigthUp.SHUT_DOWN);
        lightFlash(m, 500, 3);
        setCisloNaKostce(m, moznosti.SEST);
        Utils.sleep(2000);
        lightFlash(m, 500, 3);
        setCisloNaKostce(m, moznosti.PET);
        Utils.sleep(2000);
        lightUp(m, howToLigthUp.SHUT_DOWN);
    }
}
