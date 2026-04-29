import java.util.Scanner;

class Test {
    public static void main(String[] args) {
        
        String first_team ;
        String second_team ;
        String game_state = null ; 
        String stadium ;
        String cup = null ;
        String referee ;

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a hexadecimal number: ");
        int Drink = scanner.nextInt(16);
        
        String bits = String.format("%16s", Integer.toBinaryString(Drink)).replace(' ', '0');

        String[] binaryArray = bits.split("");

        if (binaryArray[0].equals("1")) {
            referee ="local referee";
        } else {
            referee = "external referee";
        }

        switch (bits.substring(1,3)) {
            case "00" -> cup = ("Prince cup");
            case "01" -> cup = ("king cup");
            case "10" -> cup = ("supercup");
            case "11" -> cup = ("saudi league");
        }

        if (binaryArray[3].equals("0")){
            stadium = "stadium of the first team";
        } else {
            stadium = "stadium of the second team";
        }

        switch (bits.substring(4,6)) {
            case "00" -> game_state = "The winner is the first team!!";
            case "01" -> game_state = "The winner is the second team!!";
            case "10" -> game_state = "Draw";
            case "11" -> game_state = "Winner not determined";
        }

        switch (bits.substring(6,11)) {
            case "00000" -> first_team = "Al-Nassr";
            case "00001" -> first_team = "Al-Hilal";
            case "00010" -> first_team = "Al-Ittihad";
            case "00011" -> first_team = "Al-Ahli";
            case "00100" -> first_team = "Al-Shabab";
            case "00101" -> first_team = "Al-Qadsiah";
            case "00110" -> first_team = "Al-Taawoun";
            case "00111" -> first_team = "Al-Ettifaq";
            case "01000" -> first_team = "Al-Najma";
            case "01001" -> first_team = "Al-Fateh";
            case "01010" -> first_team = "Al-Khaleej";
            case "01011" -> first_team = "Al-Fayha";
            case "01100" -> first_team = "Damac";
            case "01101" -> first_team = "Al-Riyadh";
            case "01110" -> first_team = "Al-Okhdood";
            case "01111" -> first_team = "Al-Kholood";
            case "10000" -> first_team = "Al-Hazem";
            case "10001" -> first_team = "Neom SC";
            default -> first_team = "Team does not exist";
        }

        switch (bits.substring(11,16)) {
            case "00000" -> second_team = "Al-Nassr";
            case "00001" -> second_team = "Al-Hilal";
            case "00010" -> second_team = "Al-Ittihad";
            case "00011" -> second_team = "Al-Ahli";
            case "00100" -> second_team = "Al-Shabab";
            case "00101" -> second_team = "Al-Qadsiah";
            case "00110" -> second_team = "Al-Taawoun";
            case "00111" -> second_team = "Al-Ettifaq";
            case "01000" -> second_team = "Al-Najma";
            case "01001" -> second_team = "Al-Fateh";
            case "01010" -> second_team = "Al-Khaleej";
            case "01011" -> second_team = "Al-Fayha";
            case "01100" -> second_team = "Damac";
            case "01101" -> second_team = "Al-Riyadh";
            case "01110" -> second_team = "Al-Okhdood";
            case "01111" -> second_team = "Al-Kholood";
            case "10000" -> second_team = "Al-Hazem";
            case "10001" -> second_team = "Neom SC";
            default -> second_team = "Team does not exist";
        }

        System.out.println("First team: " + first_team);
        System.out.println("Second team: " + second_team);
        System.out.println("Game state: " + game_state);
        System.out.println("Stadium: " + stadium);
        System.out.println("Cup: " + cup);
        System.out.println("Referee: " + referee);
        


    }
}
