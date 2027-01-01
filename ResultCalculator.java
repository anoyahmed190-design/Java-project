
public class ResultCalculator{
    

   public int calculateTotalCredits(int[] credits)
{
           int  total= 0;

        for ( int i= 0; i<credits.length;i++) {
             total = total + credits[i];
            
        }

        return total;

    }
}


public void checkCreditLimit(int totalCredits) {

    int creditLimit =18;

    if(totalCredits <= creditLimit){
        System.out.println("Credit limit : ok");
    }
    else{
        System.out.println("credit limit: Exceeded");
    }

}
