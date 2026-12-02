public class Main {
    static public String szyfKwadratowy(String tekst){
        int dlugoscBoku = 1;
        String tekstDoKwadratu = tekst;
        String tekstZaszyfrowany = "";

        while (dlugoscBoku * dlugoscBoku < tekst.length()){
            dlugoscBoku++;
        }

        while (tekstDoKwadratu.length() < (dlugoscBoku * dlugoscBoku)){
            tekstDoKwadratu = tekstDoKwadratu + "_";
        }

        for(int i = 0; i < dlugoscBoku;i++){
            for(int j = i; j < tekstDoKwadratu.length(); j = j + dlugoscBoku){
                tekstZaszyfrowany = tekstZaszyfrowany + tekstDoKwadratu.charAt(j);
            }
        }

        return tekstZaszyfrowany;
    }
    public static void main(String[] args) {
        System.out.println( szyfKwadratowy("informatyka") );

    }
}