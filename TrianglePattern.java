public class TrianglePattern {
    public static void main(String[] args) {
trianglePattern(5);
    }
    public static void trianglePattern(int n){
        for (int i = 0; i < n; i++) {
            for (int j = i; j <n ; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
