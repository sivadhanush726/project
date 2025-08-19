/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package j46;

/**
 *
 * @author A
 */
class practice implements wednesday,wednes
{
   

    @Override
    public void add() 
    {
          int a=10;
          int b=20;
          int c=a+b;
          System.out.println(c);
    
    
    }

    @Override
    public int pali() 
    {
        int a=153;
        int rev=0;
        int last =0;
        int temp=a;
        
        while(a>0)
        {
            rev =a%10;
            last=rev+(last*10);
            a=a/10;
        }
        if(last==temp)
        {
            System.out.println("is a palindrome");
            
        }
        else
        {
            System.out.println("is not a palindrome");
        }
        
        return last;
        
    }

    @Override
    public void multi() {
        
        int a=10;
        int b=20;
        int c=a*b;
        System.out.println(c);
    
    }

    @Override
    public void print() 
    {
        System.out.println("j46 batch");
                
    
    
    
    }
    
}
