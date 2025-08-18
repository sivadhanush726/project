/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dsa;

/**
 *
 * @author A
 */
public class practice {

    public static void main(String[] args) {
        
        int ar[]={1,2,3,15};
        int n=15;
        for(int i=0;i<n;i++)
        {
            boolean fon=false;
            for(int j=0;j<ar.length;j++)
            {
                if(ar[j]==i)
                {
                    fon=true;
                    break;
                }
            }
            if(!fon)
            {
                System.out.println(i+",");
            }
        }
        

        /* int a=1;
         for(int i=a;i<=10;i++)
         {
         if(i==6)
         {
         continue;
         }
         else
         {
         System.out.println(i);
         }
         }*/
        /*  String str="java";
         String obj=str.concat("program");
         System.out.println(obj);
        
         StringBuffer obj1=new StringBuffer("kadavule");
         obj1.append("ajith");
         System.out.println(obj1);
         obj1.reverse();
         System.out.println(obj1);*/
     /*   String input = "aabcccddde";
        char[] chars = input.toCharArray();
        boolean[] visited = new boolean[chars.length];
        int dCount = 0;

        for (int i = 0; i < chars.length; i++) {
            if (visited[i]) {
                continue;
            }

            int count = 1;
            for (int j = i + 1; j < chars.length; j++) {
                if (chars[i] == chars[j]) {
                    count++;
                    visited[j] = true;

                }
            }

            if (count > 1) {
                dCount++;
                System.out.println(chars[i] + "=duplicate da ithu : " + count);
            }
        }

        /* String str="aabbccddde";
         String dup="";
         int count=0;
       
         for(int i=0;i<str.length();i++)
         {
         char ch=str.charAt(i);
         for(int j=0;j<str.length();j++)
         {
         if(ch==str.charAt(j))
         {
                    
         count++;
                    
         }
                
         }
            
            
         }
         if(count>1)
         {
         System.out.println(str.chars()+"duplicate tambu"+count);
         }*/
        
        
        int ag=10;
        switch(ag)
        {
            case 1:
            {
                System.out.println("");
            }
            case 10:
            {
                System.out.println("hfbvh");
                return;
            }
            case 112:
            {
                System.out.println("fdbkhfvb");
            }
            default:
                    {
                        System.out.println("rajesh");
                    }
        }
        System.out.println("dhanush");
        int a=10;
        System.out.println(a);
                
        
    }
    
}
