package ukol.hraciKostka;
import cz.gyarab.util.light.Matrix;

public class matrixKostka {
    moznosti cisloNaKostce = moznosti.JEDNA;
    Matrix m;
    

    public matrixKostka(){
        Matrix m = Matrix.createMatrix(5, 5);
    }

    public moznosti getCisloNaKostce(){
        return cisloNaKostce;
    }

    public void setCisloNaKostce(moznosti cisloNaKostce){
        this.cisloNaKostce = cisloNaKostce;
        switch (cisloNaKostce) {
            case JEDNA -> {for(moznosti.Bod bod : moznosti.JEDNA.getBody()){m.setOn(bod.col(), bod.row());}}
            case DVA -> {for(moznosti.Bod bod : moznosti.DVA.getBody()){m.setOn(bod.col(), bod.row());}}
            case TRI -> {for(moznosti.Bod bod : moznosti.TRI.getBody()){m.setOn(bod.col(), bod.row());}}
            case CTYRI -> {for(moznosti.Bod bod : moznosti.CTYRI.getBody()){m.setOn(bod.col(), bod.row());}}
            case PET -> {for(moznosti.Bod bod : moznosti.PET.getBody()){m.setOn(bod.col(), bod.row());}}
            case SEST -> {for(moznosti.Bod bod : moznosti.SEST.getBody()){m.setOn(bod.col(), bod.row());}}

        } 
            
    }

    public static void main(String[] args) {
        //likvidace zbytku po předchozím čísle, možná rozdělit na více metod
    }
}
