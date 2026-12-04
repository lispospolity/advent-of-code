package day_1;

public class Count {
    private final Integer number;
    public Integer getNumber() {
        return number;
    }

    private Integer count;
    public Integer getCount() {
        return count;
    }
    public void addOne() {
        this.count++;
    }

    public Count(Integer number, Integer count) {
        this.number = number;
        this.count = count;
    }

    public boolean isBiggerThan(Count other) {
        return this.count > other.count;
    }

    @Override
    public String toString() {
        return "Count{" +
                "number=" + number +
                ", count=" + count +
                '}';
    }
}