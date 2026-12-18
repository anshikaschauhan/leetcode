class Solution {

    void ff(int[][] img, int i, int j, int nw, int od, int n, int m){
        if(i == -1 || i == n || j == -1 || j == m) return;
        if(img[i][j] != od) return;
        img[i][j] = nw;
         ff(img, i - 1, j, nw, od, n, m);
        ff(img, i, j - 1, nw, od, n, m);
        ff(img, i + 1, j, nw, od, n, m);
        ff(img, i, j + 1, nw, od, n, m);
    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int n = image.length;
        int m = image[0].length;
        if(image[sr][sc] != color){
            ff(image, sr,sc,color, image[sr][sc], n, m);
        }
        return image;
    }
}