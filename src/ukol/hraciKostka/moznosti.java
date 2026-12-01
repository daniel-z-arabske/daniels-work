package ukol.hraciKostka;

import java.util.List;

public enum moznosti {
    JEDNA(List.of(
        new Bod(2,2)
    )), 
    DVA(List.of(
        new Bod(1,1),
        new Bod(3,3)
    )),
    TRI(List.of(
        new Bod(1,1),
        new Bod(2,2),
        new Bod(3,3)
    )),
    CTYRI(List.of(
        new Bod(1,1),
        new Bod(1,3),
        new Bod(3,1),
        new Bod(3,3)
    )),
    PET(List.of(
        new Bod(1,1),
        new Bod(1,3),
        new Bod(2,2),
        new Bod(3,1),
        new Bod(3,3)
    )),
    SEST(List.of(
        new Bod(1,1),
        new Bod(1,2),
        new Bod(1,3),
        new Bod(3,1),
        new Bod(3,2),
        new Bod(3,3)
    ));


    public record Bod(int col, int row) {}

    private final List<Bod> body;

    moznosti(List<Bod> body) {
        this.body = body;
    }

    public List<Bod> getBody() {
        return body;
    }
}