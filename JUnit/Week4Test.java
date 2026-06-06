import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Week4Test {

    @Test
    public void testMax2Int1() {
        assertEquals(5, Week4.max2Int(5, 3));
    }

    @Test
    public void testMax2Int2() {
        assertEquals(9, Week4.max2Int(4, 9));
    }

    @Test
    public void testMax2Int3() {
        assertEquals(100, Week4.max2Int(42, 100));
    }

    @Test
    public void testMax2Int4() {
        assertEquals(200, Week4.max2Int(200, 100));
    }

    @Test
    public void testMax2Int5() {
        assertEquals(1000, Week4.max2Int(555, 1000));
    }

    @Test
    public void testMinArray1() {
        int[] arr = {3, 2, 4, 1, 5};
        assertEquals(1, Week4.minArray(arr));
    }

    @Test
    public void testMinArray2() {
        int[] arr = {10, 7, 22, 13};
        assertEquals(7, Week4.minArray(arr));
    }

    @Test
    public void testMinArray3() {
        int[] arr = {88, 76, 45, 53, 62, 100, 92, 107};
        assertEquals(45, Week4.minArray(arr));
    }

    @Test
    public void testMinArray4() {
        int[] arr = {543, 345, 666, 990, 1000, 342, 890, 777, 1010};
        assertEquals(342, Week4.minArray(arr));
    }

    @Test
    public void testMinArray5() {
        int[] arr = {1023, 2345, 1111, 2222, 3456, 1001, 1990, 1777};
        assertEquals(1001, Week4.minArray(arr));
    }

    @Test
    public void testCalculateBMI1() {
        assertEquals("Bình thường", Week4.calculateBMI(61, 1.70));
    }

    @Test
    public void testCalculateBMI2() { 
        assertEquals("Bình thường", Week4.calculateBMI(60, 1.70));
    }

    @Test
    public void testCalculateBMI3() {
        assertEquals("Thừa cân", Week4.calculateBMI(70, 1.70));
    }

    @Test
    public void testCalculateBMI4() {
        assertEquals("Béo phì", Week4.calculateBMI(90, 1.70));
    }

    @Test
    public void testCalculateBMI5() {
        assertEquals("Bình thường", Week4.calculateBMI(62, 1.70));
    }
}
