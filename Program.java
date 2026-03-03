Character count
class CharCount{
    public static void main(String[] args){
        String s="hello"; char ch='l';
        int count=0;
        for(char c:s.toCharArray())
            if(c==ch) count++;
        System.out.println(count);
    }
}
2.Reverse String
class ReverseStr{
    public static void main(String[] args){
        String s="java", r="";
        for(int i=s.length()-1;i>=0;i--) r+=s.charAt(i);
        System.out.println(r);
    }
}
3.Compare arrays
class CompareArrays{
    public static void main(String[] args){
        int a[]={1,2}, b[]={1,2};
        boolean same=true;
        for(int i=0;i<a.length;i++)
            if(a[i]!=b[i]) same=false;
        System.out.println(same);
    }
}
4.Merge Arrays
class MergeArray{
    public static void main(String[] args){
        int a[]={1,2}, b[]={3,4};
        int c[]=new int[a.length+b.length];
        System.arraycopy(a,0,c,0,a.length);
        System.arraycopy(b,0,c,a.length,b.length);
        for(int i:c) System.out.print(i+" ");
    }
}