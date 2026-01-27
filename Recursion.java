public class Recursion {

////FACTORIAL
//     static int fact (int n){
//         if(n<=0) return -1;
//         if(n==1) return 1;
//         return n*fact(n-1);
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter the number: ");
//         int num = sc.nextInt();
//         int result = fact(num);
//         System.out.println("Factorial: "+result);
//     }



// //SUM OF N NUMBERS
// static int sumOfnum(int n){
//     if(n<=0) return -1;
//     if(n==1) return 1;
//     return n+sumOfnum(n-1);
// }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter the number: ");
//         int num = sc.nextInt();
//         int result = sumOfnum(num);
//         System.out.println("Sum: "+result);
//     }



// //POWER OF N
// static int powerOfn(int num1, int num2){
//     if(num1 <= 0) return -1;
//     if(num2 == 0) return 1;
//     if(num2==1) return num1;
//     return num1*powerOfn(num1, num2-1);
// }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter the number: ");
//         int num1 = sc.nextInt();
//         System.out.print("Enter the power: ");
//         int num2 = sc.nextInt();
//         int result = powerOfn(num1, num2);
//         System.out.println("Result: "+result);
//     }



// //PRINT N NUMBERS
// static void printNums(int n){
//     if(n<0) return -1;
//     if(n==0) return 0;
//     return printNums(n-1);
// }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter the range: ");
//         int num = sc.nextInt();
//         for(int i=0;i<n;i++){
//         System.out.println(printNums(num));}
//     }



// //REVERSE THE NUMBER
// static int reverseNum(int num, int digit){
//     if(num<=0) return digit;
//     return reverseNum(num/10, digit*10 + (num%10));
// }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter the number: ");
//         int num = sc.nextInt();
//         int result = reverseNum(num, 0);
//         System.out.println("Reversed: "+result);
//     }



// //COUNT DIGITS
// static int countDigit(int num, int count){
//     if(num<=0) return count;
//     count++;
//     return countDigit(num/10, count);
// }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter the number: ");
//         int num = sc.nextInt();
//         int result = countDigit(num, 0);
//         System.out.println(result);
//     }




// //FIBONACCI NUMBERS
// static int fib(int num){
//     if(num==0 || num==1) return num;
//     return fib(num-1) + fib(num-2);
// }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter the number: ");
//         int num = sc.nextInt();
//         for(int i=0;i<num;i++){
//             if(i==100){ System.out.print(fib(i)+" ");}
//         }
//     }




// //PRINT THE NUMBER IN SPIRAL MATRIX AND THEN TRANSPOSE
// public static void main(String[] args) {
//     Scanner sc = new Scanner(System.in);
//     System.out.print("Enter the number of rows: ");
//     int m = sc.nextInt();
//     System.out.print("Enter the number of columns: ");
//     int n = sc.nextInt();
//     int[][] arr =new int[m][n];
//     for(int i=0;i<m;i++){
//         for(int j=0;j<n;j++){
//             arr[i][j] = sc.nextInt(); 
//         }
//     }
// }



// //PERMUTATION OF NUMBERS
// static int fact(int num){
//     if(num<=0) return -1;
//         if(num==1) return 1;
//         return num*fact(num-1);
// }
// static int perm(int n, int r){
//     return fact(n)/fact(n-r);
// }
// public static void main(String[] args) {
//     Scanner sc = new Scanner(System.in);
//     System.out.print("Enter the n: ");
//     int n = sc.nextInt();
//     System.out.print("Enter the r: ");
//     int r = sc.nextInt();
//     int result = perm(n, r);
//     System.out.println("Permutation: " +result);
// }



// //PERMUTATION OF ABC USING RECURSION
// static void perm(String str, String ans){
//     if (str.length() == 0) {
//             System.out.println(ans);
//             return ;
//         }
//         for (int i = 0; i < str.length(); i++) {
//             char ch = str.charAt(i);
//             String left = str.substring(0, i);
//             String right = str.substring(i + 1);
//             String remaining = left + right;
//             perm(remaining, ans + ch);
//         }
// }
// public static void main(String[] args) {
//     String str = "abc";
//     perm(str, "");
// }



// //PERMUTATION OF STRING
// public static void main(String[] args) {
//     String str = "abc";
//     for(int i=0;i<str.length();i++){
//         for(int j=0;j<str.length();j++){
//             for(int k=0;k<str.length();k++){
//                 if(i!=j && j!=k && k!=i){
//                     System.out.println(""+str.charAt(i)+str.charAt(j)+str.charAt(k)); 
//                 }
//             }
//         }
//     }
// }



// //SUBSEQUENCE ABC
// static void subseq(String str, String ans){ 
//     if(str.length()==0){
//         System.out.println(ans);
//          return ;
//         }
//     char ch = str.charAt(0);
//     String rest = str.substring(1);
//     subseq(rest, ans+ch); //include
//     subseq(rest, ans); //exclude
// }
// public static void main(String[] args) {
//     String str = "abc";
//     subseq(str, "");
// } 



// // COINTOSS
// static void coin(int n, String ans){
//     if(n==0){
//          System.out.println(ans);
//          return;}
//     coin(n-1, ans+'H');
//     coin(n-1, ans+'T');
// }
// public static void main(String[] args) {
//     coin(2 , ""); 
// } 


//BOARD PROBLEM





} 
