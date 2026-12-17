class Solution {
    public String intToRoman(int num) {
        int[] vals = {1000,900,500,400,100,90,50,40,10,9,5,4,1};
        String[] symb = {"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};
        StringBuilder sb = new StringBuilder();
        for(int i = 0;i<vals.length;i++){
            if(num==0) break;
            while(num>=vals[i]){
                num-=vals[i];
                sb.append(symb[i]);
            }
        }
        return sb.toString();
    }
}