package mk.ukim.finki.izborzvanje.model;

public class SpCriteriaDto
{
    public int index;
    public String name;
    public Double points;

    public SpCriteriaDto(int index, String name, Double points) {
        this.index = index;
        this.name = name;
        this.points = points;
    }
}
