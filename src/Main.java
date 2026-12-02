public class Main {
    static public void szyfKwadratowy(String tekst){
        int dlugoscBoku = 1;
        String tekstDoKwadratu = tekst;

        while (dlugoscBoku * dlugoscBoku < tekst.length()){
            dlugoscBoku++;
        }

        while (tekstDoKwadratu.length() < (dlugoscBoku * dlugoscBoku)){
            tekstDoKwadratu = tekstDoKwadratu + "_";
        }



            System.out.println(tekstDoKwadratu);
    }
    public static void main(String[] args) {
        szyfKwadratowy("informatyka");

    }
}