import java.util.List;

public class Week11 {

    /**
     * this is insertion sort hi hi hi.
     */
    public static <T extends Comparable<T>> List<T> sortGeneric(List<T> list) {
        for (int i = 0; i < list.size(); i++) {
            for (int j = i; j > 0; j--) {
                if (list.get(j - 1).compareTo(list.get(j)) <= 0) {
                    break;
                }   else {
                    T tmp = list.get(j - 1);
                    list.set(j - 1, list.get(j));
                    list.set(j, tmp);
                }
            }
        }
        return list;
    }
}
