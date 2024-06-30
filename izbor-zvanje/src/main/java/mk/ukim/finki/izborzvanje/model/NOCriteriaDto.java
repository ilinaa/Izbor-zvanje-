package mk.ukim.finki.izborzvanje.model;

public class NOCriteriaDto {
    public int index;
    public String name;
    public Double points;

    public NOCriteriaDto(int index,String name, Double points) {
        this.index = index;
        this.name = name;
        this.points = points;
    }
}
