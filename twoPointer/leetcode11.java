
public class leetcode11 {

    public int maxArea(int[] height) {
        int n = height.length;

        int i = 0, j = n - 1;
        int max = 0;

        while (i < j) {

            int h = Math.min(height[i], height[j]);

            max = Math.max(max, h * (j - i));

            if (height[i] < height[j]) {
                i++;
            } else {
                j--;
            }
        }

        return max;
    }

    public static void main(String[] args) {

        int[] height = {1,8,6,2,5,4,8,3,7};

        leetcode11 obj = new leetcode11();

        int ans = obj.maxArea(height);

        System.out.println(ans);
    }
}

