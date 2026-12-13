import java.util.Scanner;
public class main {
   public static void main(String[] args) {
       Scanner kb = new Scanner(System.in);
       String text = kb.next();
       String rank = "";
       char suit;
       if (text.length() == 3) {
           rank = "10";
           suit = text.charAt(2);
       } else {
           rank = String.valueOf(text.charAt(0));
           suit = text.charAt(1);
       }
       switch (rank) {
           case "A": rank = "Ace"; break;
           case "J": rank = "Jack"; break;
           case "Q": rank = "Queen"; break;
           case "K": rank = "King"; break;
       }
       String suitName = "";
       switch (suit) {
           case 'D': suitName = "Diamonds"; break;
           case 'H': suitName = "Hearts"; break;
           case 'S': suitName = "Spades"; break;
           case 'C': suitName = "Clubs"; break;
       }
       System.out.println(rank + " of " + suitName);
   }
}
