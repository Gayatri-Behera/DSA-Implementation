public class Permutation {
    static String swap(String str, int pos1, int pos2){
        char[] a = str.toCharArray();   //A,B,C
        char b;
        b=a[pos1];
        a[pos1]=a[pos2];
        a[pos2]=b;
        return String.valueOf(a);   //BAC
    }

    static void permutation(String str, int start, int end){
        if(start==end-1){
            System.out.println(str);
        }
        else{
            for(int i=start; i < end; ++i){
                str = swap(str, start, i);
                permutation(str, start+1, end);
                str = swap(str, start, i);
            }
        }
    }

    public static void main(String[] args) {
        String str = "ABCDE";
        int len = str.length();
        System.out.println("Permatuations for following are:");
        permutation(str, 0, len);
    }
}
