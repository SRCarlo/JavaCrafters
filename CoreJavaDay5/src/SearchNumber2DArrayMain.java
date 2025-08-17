public class SearchNumber2DArrayMain {
    public static void main(String[] args) {
        int[][] numarr = {
            {100, 200, 900, 400},
            {500, 100, 600, 300},
            {700, 600, 100, 800}
        };

        SearchNumber2DArray sno = new SearchNumber2DArray();
        sno.DisplayArray(numarr);
        System.out.println("--------------------------------------------------------");
        sno.Search(numarr);
    }
}
