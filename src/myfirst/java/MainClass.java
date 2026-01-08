package myfirst.java;

import java.util.*;

public class MainClass {

	public static void main(String[] args) {
	Random rand=new Random();
	//A   65	
    //B   66
	
	
	//a   97
	//b   98  
	
	//0   48
	//1   49
	
	//    32
	
	int x=rand.nextInt(26)+65;  //0   25
	System.out.println((char)x);
	
	
	
	
//		randomInt
//		Random rand = new Random();
//		
//        int x= rand.nextInt(21);//(n-1)---->5   5-1=4(0-4)
//        System.out.println(x);
//        
//        // 100   200 (random.nextInt(max - min + 1) + min)
//        int y=rand.nextInt(101)+100;
//        System.out.println(y);
//        
//        int min=20,max=70;
//        int z=rand.nextInt((max - min) + 1) + min;
//        System.out.println("Z:"+ z);
	}

}
