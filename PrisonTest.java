public class PrisonTest {

    public static void main(String[] args) {
   Prisoner twitch = new Prisoner();
   twitch.name ="Twicht";
   twitch.height = 1.73; 
   twitch.setence =3;

   Prisoner bubba = new Prisoner();
   bubba.name = "Bubba";
   bubba.height =2.08; 
   bubba.setence = 4;

   System.out.println("twitch ->" + twitch.summary());
   System.out.println("bubba ->" + bubba.summary());
   twitch.think();
   bubba.think();

   System.out.println("bubba == twitch ? " + (bubba == twitch)); 

   twitch.name = "Bubba";
   twitch.height = 2.08;
   twitch.setence= 4;

   System.out.println("twitch -> " + twitch.summary());
   System.out.println("bubba  -> " + bubba.summary());
   System.out.println("bubba == twitch ? " + (bubba == twitch));

   System.out.println("Ref bubba :" + bubba);
   System.out.println(" Ref Twitch : " + twitch);
   System.out.println("bubba == twitch ?" + (bubba == twitch));

   camera remote1 = new camera();
   camera remote2 = new camera();
   remote1.play();
   remote2.play();




        
    }
}

    