
package finalproject;
import java.util.Scanner;

public class Finalproject {

    
    public static void main(String[] args) {
       Scanner s = new Scanner (System.in);
       String [] productname = new String [100];
       int [] productprice = new int [100];
       int [] productquant = new int [100]; 
       int [] cartquant = new int [100] ; 
       productname[0] = "Hoodies";
       productprice[0] = 70 ;
       productquant[0] = 10 ;
       
       productname[1] = "T-shirt";
       productprice[1] = 30 ; 
       productquant[1] = 13;
       
       productname[2] = "Jeans" ; 
       productprice[2] = 80;
       productquant[2] = 3 ; 
       
       productname[3] = "Dress" ; 
       productprice[3] = 120;
       productquant[3] =  4;
       
       productname[4] = "Jacket" ; 
       productprice[4] = 100;
       productquant[4] = 9 ; 
       
       productname[5] = "Skirt" ; 
       productprice[5] = 50;
       productquant[5] = 3 ; 
       
       productname[6] = "Short" ; 
       productprice[6] = 20;
       productquant[6] = 0;
       
       productname[7] = "Scoks" ; 
       productprice[7] = 5;
       productquant[7] = 30 ; 
       
       productname[8] = "Sweater" ; 
       productprice[8] = 90;
       productquant[8] = 20;
       
       productname[9] = "Transhcot" ; 
       productprice[9] = 130;
       productquant[9] = 11 ; 
       
       int userchoice ;
       System.out.println(" <-------Welcome to oue clothing online store------>"); 
       
       
       while(true){
           
           System.out.println("      1-Browes all product       ");
           System.out.println("      2-Add product to cart      ");
           System.out.println("      3-Viem my cart             ");
           System.out.println("      4-logout                   ");
           System.out.print("Enter your choice from the menu : ");
           userchoice = s.nextInt();
           if (userchoice == 1 ){
               System.out.println("*****Our product list*****");
               for(int i = 0 ; i < 10 ; i++){
                   System.out.println((i+1) + " - " + productname[i]);
                   System.out.println ("     price : " + productprice[i]);
                       if(productquant[i]==0){
                           System.out.println("    Quantity sold out ");
                       }else{
                           System.out.println ("    Quantity :" + productquant[i]);
                       }
                   }
               }
           else if (userchoice == 2 ){
               System.out.println("Enter a product number : ");
               int productno = s.nextInt();
               if(productno <1 || productno >10){
                   System.out.println(" Error !!, Invalid product .");
               }else{
                   int index = productno -1 ;
                   if(productquant[index] == 0){
                       System.out.println("**Sorry !!, the quantity from this product is sold out**");
                   }else{
                       System.out.println("Enter a Quantity : ");
                       int quant = s.nextInt();
                       if(quant<=0){
                           System.out.println("Invalid Quantity !! ");
                       }else if (quant > productquant[index] ){
                           System.out.println("Sorry !! , not enaugh Quantity");
                       }else{
                           cartquant[index] += quant;
                           productquant[index] -=quant;
                           System.out.println("**---product has been added successfully---**");
                       }
                   }
               }
           }
           else if (userchoice == 3){
              boolean isempty = true ; 
              int total = 0 ; 
              System.out.println("*****My Cart*****");
              for(int i =0; i<10 ; i++){
                  if(cartquant[i] > 0){
                      isempty = false ;
                      int totaly = cartquant[i]*productprice[i];
                      total += totaly;
                      System.out.println(   productname[i] );
                      System.out.println("    Quantity : " + cartquant[i]);
                      System.out.println("    Totaly : " + totaly );
                  }
              }
              if(isempty){
                  System.out.println("!!---Your cart is empty---!!");
              }else{
                  System.out.println("your total price = " + total);
              }
             System.out.println("    1-Remove a product ");
             System.out.println("    2-update Quantity ");
             System.out.println("    3-cheakout ");
             System.out.print("Enter your choice :");
             int editchoice = s.nextInt();
             if (editchoice == 1 ){
                 System.out.print("Enter a product number you want to remove :");
                 int removed = s.nextInt();
                 if (removed >= 1 && removed <=10){
                     int removind = removed - 1 ;
                     if (cartquant[removind] > 0){
                         productquant[removind] += cartquant[removind];
                         cartquant[removind] = 0 ; 
                         System.out.println("*---product removed successfully---*");
                     }else{
                         System.out.println("*!product not in cart!*");
                     }
                 }else{
                     System.out.println("Error !!, Invalid Number .");
                     
                 }
             }
             else if(editchoice == 2) {
                 System.out.print("Enter a product number");
                 int updated = s.nextInt();
                 if(updated >= 1 && updated <= 10 ){
                     int updatedind = updated - 1 ;
                     if (cartquant[updatedind] > 0){
                         System.out.print("Enter a new quantity : ");
                         int newquant = s.nextInt();
                         if(newquant <= 0){
                             System.out.println("sorry !! , Invalid Quantity .");
                         }else{
                             int differ = newquant - cartquant[updatedind];
                             if(differ > productquant[updatedind]){
                                 System.out.println("sorry !!  , not enough Quantity.");
                             }else{
                                 productquant[updatedind] -= differ ;
                                 cartquant[updatedind] += newquant;
                                 System.out.println("*---Quantity updated successfully---*");
                             }
                         }
                     }else{
                         System.out.println("*!product is not in cart!*");
                     }
                 }else{
                    System.out.println("Error!! , Invalid number .");
                 }
             }
             else if (editchoice == 3){
                 System.out.println("*---purchase process has been complete successfully---*");
                 break;
             }
           }
           else if (userchoice == 4){
               System.out.println("*---Thx you for shopping with us ! Good Bye---*");
               break;
           }
           else{
               System.out.println("Sorry !!, Invalid choice Try again");
           }
       }
          System.out.println("<<<<< log out >>>>>");
    }
    
}
