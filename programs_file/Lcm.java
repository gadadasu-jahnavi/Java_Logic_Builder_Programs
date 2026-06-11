class Lcm {
    public static void main(String[] args) {
        int a=9;
        int b=12;
        int max=(a>b)?a:b;
        while(true) {
            if(max%a==0 && max%b==0) {
                System.out.println(max);
                break;
            }
            max++;
        }
    }
}