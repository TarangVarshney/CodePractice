package practice;

public class Test {
    // input = aaabbcaadddeeee
    // output = a3b2c1a2d3e4
    public static void main(String[] args) {
        String s = "aaabbcaadddeeee";
        int index=0;
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<s.length();){
            index = i;
            char curr = s.charAt(index);
            int counter=0;
            while(i< s.length() && s.charAt(i) == curr) {
                counter++;
                i++;
            }
            sb.append(curr);
            sb.append(counter);
        }
        System.out.println(sb.toString());
    }
}
