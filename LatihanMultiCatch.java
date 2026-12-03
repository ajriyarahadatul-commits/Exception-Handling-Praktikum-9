public class LatihanMultiCatch {
    public static void main(String[] args) {
        String[] data = {"10", null, "abc", "20"};

        for (String s : data) {
            try {
                int nilai = Integer.parseInt(s);
                System.out.println("Parsed: " + nilai);
            } catch (NullPointerException | NumberFormatException e) {
                System.out.println("Input tidak valid [" + s + "]: " + e.getClass().getSimpleName());
            }
        }
    }
}