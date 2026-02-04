class SwitchTester {
 public static void main(String args[]) { 
   for (int a = 1; a<6; a++){
   switchExperiment(a, a * a);
   }
   

}
public static void switchExperiment(int a, int b) {
   switch (a) {
     case 1:
       b -= 4;
       break;
     case 2:
       b += 4;
       break;
     case 3:
       b /= 4;
       break;
     case 4:
       b *= 4;
       break;
     default:
       b = 0;
       break;
   }
 System.out.println("b is " + b);
 }
}
