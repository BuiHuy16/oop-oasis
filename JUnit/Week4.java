public class Week4 {

    /**
     * ham tim so lon nhat trong 2 so.
     */
    public static int max2Int(int a, int b) {
        if (a >= b) {
            return a;
        }   else {
            return b;
        }
    }

    /**
     * ham tim min.
     */
    public static int minArray(int[] array) {
        int res =  array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] < res) {
                res = array[i];
            }
        }
        return res;
    }

    /**
     * ham danh gia thong qua bmi.
     */
    public static String calculateBMI(double weight, double height){
        double bmi = weight / (height * height);
        bmi = Math.round(bmi * 10.0) / 10.0;
        String res;
        if (bmi < 18.5) {
            res = "Thiếu cân";
        }   else if (bmi >= 18.5 && bmi <= 22.9) {
            res = "Bình thường";
        }   else if (bmi >= 23  && bmi <= 24.9) {
            res = "Thừa cân";
        }   else {
            res = "Béo phì";
        }
        return res;
    }
}