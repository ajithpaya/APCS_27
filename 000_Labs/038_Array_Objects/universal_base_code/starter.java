/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
    	Warrior[] warr=new Warrior[100];
        Wizard[] wiz=new Wizard[100];
      	  for (int i=0; i<100; i=i+1)
        {
        warr[i]=new Warrior();
        wiz[i]=new Wizard();
        }
        int a=0;
        int b=0;
        while (a<100 && b<100)
        {
       	 wiz[b].attack(warr[a]);
        	if (warr[a].isDead())
        {
        a++;
        }else{
        	warr[a].attack(wiz[b]);
        	if (wiz[b].isDead())
        {
        b=b+1;
        }
        }
        }
    }
}