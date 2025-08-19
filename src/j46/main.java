/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package j46;



        
        
        
public class main extends pratice 
{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
      
        
        practice obj=new practice();
        obj.add();
       
        int res =obj.pali();
        System.out.println(res);
        obj.multi();
        obj.print();
        
    }

    @Override
    public void print() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
    
}
