package SegmentTree;

public class STCreation {
    static int[] st;

    public static void init(int[] arr) {
        int n = arr.length;
        st = new int[n * 4];
    }

    public static void build(int[] arr, int i, int start, int end) {
        if (start == end) {
            st[i] = arr[start];
            return;
        }
        int mid = start + (end - start) / 2;
        build(arr, 2* i +1, start, mid);
        build(arr, 2* i +2, mid+1, end);
        st[i] = st[2*i+1] + st[2*i+2];
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8};
        init(arr);
        build(arr, 0, 0, arr.length-1);
        for(int i : st){
            System.out.print(i+ ", ");
        }
    }
}
