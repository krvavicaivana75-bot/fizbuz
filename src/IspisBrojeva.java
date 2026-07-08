/*Napiši program koji ispisuje brojeve od 1 do 100.
Za svaki broj primijeni sljedeća pravila:
Ako je broj djeljiv s 3, umjesto broja ispiši "Fizz".
Ako je broj djeljiv s 5, umjesto broja ispiši "Buzz".
Ako je broj djeljiv i s 3 i s 5, ispiši "FizzBuzz".
U svim ostalim slučajevima ispiši sam broj.*/
public class IspisBrojeva {

    public static void main(String[] args){

        for(int i=1;i<=100;i++){
            if(i%3==0 && i%5==0 ){
                System.out.println(" FizzBuzz");
            } else if (i%3==0) {
                System.out.println("Fizz");

            } else if (i%5==0) {
                System.out.println("Buzz");

            }else{
                System.out.println(i);
            }

        }
    }
}
