/*MESS MENU RATING*/

import java.util.Scanner;
public class SRM{
    int[][] ratingone;
    int[] ratingall;
    String[] list;
    int n1; //total no.of students to rate single food
    int n2; //total no.of food items to rate
    double avg;
    int max,min;
    Scanner input=new Scanner(System.in);

    public void getinput1(){

        //One student rating for each food item he/she ate (To find which food item have highest & lowest rating)
        System.out.println("CASE 1");
        System.out.println("Enter the total number of food items to rate: ");
        n2=input.nextInt();
        ratingall=new int[n2];
        list=new String[n2];

        System.out.println("Enter the list of food items: ");
            for(int i=0;i<n2;i++){
                list[i]=input.next();
            }
        

        System.out.println("Enter the ratings for each food item: ");
        for(int i=0;i<n2;i++){
            System.out.println("Enter the rating for " +list[i]+ ": ");
            ratingall[i]=input.nextInt();
            System.out.print("\n");
        }
        System.out.println();
    }

    public void getinput2(){
        //Imagining this portal is being shared with multiple students
        //Many students rating single food item they ate (To calculate average and find the feedback)
        System.out.println("CASE 2");
        String[] list2={"Roti", "Jeera_Rice", "Dhal"};
        System.out.println("Enter the total no.of students to rate single food item: ");
        n1=input.nextInt();
        ratingone=new int[3][n1];
        for(int i=0;i<3;i++){
            System.out.println("All the students please enter the rating for speicified food item " +list2[i]+  ": ");
            int sum=0; //resetting sum for each food item
            for(int j=0;j<n1;j++){
                ratingone[i][j]=input.nextInt();
                sum+=ratingone[i][j];
                System.out.print("\n");
            }
            avg=(double)sum/n1;
            System.out.println("Average rating for " + list2[i] + " is: " + avg);
            System.out.println();
        }
    }
    
    public void calculate2(){
        max=ratingall[0];
        min=ratingall[0];
        int max2 = 0;  
        int min2 = 0;
        for(int i=0;i<n2;i++){
            if(ratingall[i]>max){
                max=ratingall[i];
                max2=i;
            }
            if(ratingall[i]<min){
                min=ratingall[i];
                min2=i;
            }
        }
        System.out.println("Maximum rating is: " +max+ " for " +list[max2]);
        System.out.println("Minimum rating is: " +min+ " for " +list[min2]);
    }
    public static void main(String[] args){
        SRM ob=new SRM();
        ob.getinput1();
        ob.calculate2();

        ob.getinput2();
        
    }
}