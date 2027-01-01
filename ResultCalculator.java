
public class ResultCalculator{
    
    // Calculator Toatal redits

   public int calculateTotalCredits(int[] credits)
{
           int  total= 0;

        for ( int i= 0; i<credits.length;i++) {
             total = total + credits[i];
            
        }

        return total;

    }
}
