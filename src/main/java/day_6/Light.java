package day_6;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Light {
    private final int id;
    public int getId() {
        return id;
    }

    private final List<Integer> relationships;
    public boolean addToRelationships(int id) {
        return relationships.add(id);
    }

    public void addListToRelationships(List<Integer> ids) {
        relationships.addAll(ids);
    }

    public List<Integer> getRelationships() {
        return List.copyOf(relationships);
    }

    public int getAmountOfRelationships() {
        return relationships.size();
    }

    private Point coords = null;
    public void setCoords(Point coords) {
        this.coords = coords;
    }
    public Point getCoords() {
        return coords;
    }
    public boolean isMapped() {
        return coords != null;
    }

    public Light(int id, List<Integer> relationships) {
        this.id = id;

        this.relationships = relationships;
    }

    public Light(int id, int relationship) {
        this.id = id;

        this.relationships = new ArrayList<>();
        relationships.add(relationship);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Light light)) return false;
        return id == light.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Light{" +
                "id=" + id +
                ", relationships=" + relationships +
                '}';
    }
}
