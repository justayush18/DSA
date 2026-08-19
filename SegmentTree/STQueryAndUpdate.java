package SegmentTree;

public class STQueryAndUpdate {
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
        build(arr, 2 * i + 1, start, mid);
        build(arr, 2 * i + 2, mid + 1, end);
        st[i] = st[2 * i + 1] + st[2 * i + 2];
    }

    public static int utilForQuery(int i, int qi, int qj, int si, int sj) {
        // case 1 - non - overlapping
        if (sj < qi || qj < si) {
            return 0;
        }
        //case 2 - complete overlapping
        else if (si >= qi && sj <= qj) {
            return st[i];
        }
        // case 3 - partial overlapping
        else {
            int mid = si + (sj - si) / 2;
            int left = utilForQuery(2 * i + 1, qi, qj, si, mid);
            int right = utilForQuery(2 * i + 2, qi, qj, mid + 1, sj);
            return left + right;
        }
    }

    public static int subarraySum(int[] arr, int qi, int qj) {
        return utilForQuery(0, 2, 5, 0, arr.length-1);
    }
    public static void utilUpdate(int i , int si, int sj, int diff, int idx){
        if (idx > sj || idx < si){
            return;
        }
        st[i] = st[i] + diff;
        if (si != sj){
            int mid = si + (sj - si) /2;
            utilUpdate(2*i+1, si, mid, diff, idx);
            utilUpdate(2*i+2, mid+1, sj, diff, idx);
        }
    }
    public static void update(int[] arr, int idx, int newVal){
        int diff = newVal - arr[idx];
        arr[idx] = newVal;
        utilUpdate(0, 0, arr.length-1, diff, idx);
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8};
        init(arr);
        build(arr, 0, 0, arr.length-1);
        update(arr, 0, 1580);
        //update(arr, 1, 932);
        update(arr, 2, 23);
        update(arr, 3, 966);
        update(arr, 4, 77);
       // update(arr, 5, 34);
        update(arr, 6, 835);
        update(arr, 7, 279);
        for (int i : arr) System.out.print(i+ ", ");
        System.out.println(subarraySum(arr, 2, 5));
    }
}
