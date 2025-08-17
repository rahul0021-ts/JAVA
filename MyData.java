import java.util.Comparator;

public class MyData implements Comparable<MyData> {
    private String name;
    private int score;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public static void main(String[] args) {

    }

    @Override
    public int compareTo(MyData o) {
        return this.score-o.score;
    }
    @Override
    public String toString() {
        return "MyData{" +
                "name='" + name + '\'' +
                ", score=" + score +
                '}';

    }
}


