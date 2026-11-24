package skola.get_a_set;
public class App {
    private int promenna;

    public int getPromenna() {  // příklad getter funkce
        return promenna;
    }

    public void setPromenna(int promenna) {  // příklad setter funkce
        this.promenna = promenna;
    }

    public void posunO(double x){
        this.promenna += x;
    }
}