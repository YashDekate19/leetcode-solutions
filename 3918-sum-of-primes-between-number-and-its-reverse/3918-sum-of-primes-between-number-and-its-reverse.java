class Solution {
    public int sumOfPrimesInRange(int n) {
        int r = 0;
        int temp = n;
        while (temp != 0) {
            r = r * 10 + (temp % 10);
            temp /= 10;
        }

        int sum = 0;
        if (n < r) {
            for (int i = n; i <= r; i++) {
                if (i < 2) continue;
                int x = 0;
                for (int j = 2; j * j <= i; j++) {
                    if (i % j == 0) {
                        x++;
                        break;
                    }
                }
                if (x == 0) {
                    sum += i;
                }
            }
        } else {
            for (int i = r; i <= n; i++) {
                if (i < 2) continue;
                int x = 0;
                for (int j = 2; j * j <= i; j++) {
                    if (i % j == 0) {
                        x++;
                        break;
                    }
                }
                if (x == 0) {
                    sum += i;
                }
            }
        }
        return sum;
    }
}
