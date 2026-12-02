
import mypackage club.app;

import club.model.*;

public class Main {
    public static void main(String[] args) {

        Membership[] members = {

            new BasicMembership("Asha", 3),
            new BasicMembership("Ravi"),
            new PremiumMembership("Meera", 6),
            new PremiumMembership("Karan", 12)
        };
        
for (Membership m : members)
 System.out.println("Created: " + m.receipt());

        try {
           
            new BasicMembership("yashvi", 0);

        } 
        catch (InvalidDurationException e) 
        
        {
            System.out.println("Rejected: " + e.getMessage());
        }

        String[] names = {"Meera", "Meera", "Karan", "Asha"};
        int[] days = {20, 15, 30, 10};

        for (int i = 0; i < names.length; i++) 
            
            {

            for (Membership m : members) 
    
            {
                if (m.getName().equals(names[i])) 
                    
                {

                    if (m instanceof Freezable)
                        
                    {
                        try 
                        
                    {
                            ((Freezable) m).freeze(days[i]);
                            System.out.println(names[i] + ": frozen " + days[i] + " days");
                    } 
                        
                        catch (FreezeLimitException e) 
                        
                        {
                            System.out.println(names[i] + ": " + e.getMessage());
                        }
                    }
                    
                    else 
                        
                    {
                
                        System.out.println(names[i] + ": freezing not available");
                    }

                    break;
                }
            }
        }

        double total = 0;
        for (Membership m : members)
            total += m.totalFee();

        System.out.println("Memberships created: " + Membership.getCreated());
        System.out.println("Total fees: Rs. " + String.format("%.2f", total));
    }
}
