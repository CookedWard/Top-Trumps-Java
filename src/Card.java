import java.util.Arrays;

public record Card(String name, int[] stats) {

    public int getStat(int index) {
        return stats[index];
    }

    @Override
    public String toString() {
        return name + " : " + Arrays.toString(stats);
    }
}
