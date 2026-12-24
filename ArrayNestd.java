class ArrayNestd{
public static void main(String[]args){
int[] prices = {3, 5, 7, 9, 11};
int target = 14;
int count = 0;

for(int i = 0; i < prices.length; i++) {

    for(int j = i + 1; j < prices.length; j++) {

        if(prices[i]+prices[j]==target) {

            System.out.println("matching pairs : " +  prices[i] + "+" + prices[j] + "=" + target);
                 
               count++;
        }
    }
}

System.out.println("Total matching pairs: " + count);
}
}