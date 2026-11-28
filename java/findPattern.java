


class findPattern {
    public static boolean findPattern(String s){
        int n = s.length();
        int i = 0;

        while ( i< n) {
            if(s.charAt(i) != 'x') {
                return false;
            }
            int countX = 0;
            while (i< n && s.charAt(i)== 'x'){
                countX++;
                i++;
            }
            int countY= 0;

            while( i < n && s.charAt(i) == 'y'){
                countY++;
                i++;
            }

            if( countX != countY){
                return false;
            }
        }
        return true;
    }
    public static void main( String[] args){
        String s = "xyxyxyxy";
        boolean result = findPattern(s);
        System.out.println(result);


    }
}