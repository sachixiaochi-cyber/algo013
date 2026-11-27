import java.util.Scanner;
import java.util.Arrays;

class algo013 {
    public static void main(String[] args){

        //初期処理
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); //N種類の商品
        int m = sc.nextInt(); //M人のお客さん

        //商品の値段
        int[] price = new int[n];
        for (int i = 0; i < n; i++){
            price[i] = sc.nextInt();
        }

        //商品の値段をソート
        Arrays.sort(price);

        //お客さんの予算
        int[] budget = new int[m];
        for (int j = 0; j < m; j++){
            budget[j] = sc.nextInt();
        }

        //予算に近い商品を買う
        //予算以下の商品がない場合、買わない
        //それ以外の人は高い商品からチェックする
        long sum = 0; //売上合計

        for (int j = 0; j < m; j++){
            for (int i = n-1 ; i >= 0; i--){
                if (price[i] <= budget[j]){
                    sum += price[i];
                    break;
                }
            }
        }

        //出力結果
        System.out.println(sum);

    }
}