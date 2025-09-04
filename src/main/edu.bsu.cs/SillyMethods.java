public class SillyMethods {

    public boolean didGuess42(int i) {
        return i == 42;
    }

    public String countTo(int n) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i <= n; i++) {
            stringBuilder.append(i);
            if (i < n) {
                stringBuilder.append(" ");
            }
        }
        return stringBuilder.toString();
    }
}
