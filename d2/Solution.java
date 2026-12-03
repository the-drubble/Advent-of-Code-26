package d2;

public class Solution {
    // TODO: change input to read file
    public static char[] pathSection = "roygbv".toCharArray();
    public static char[] key = "robvbvoovbrbrrgbovgbgorgobobgogobbbrrboovrrorrrrrbgrgorbrvororbroobbbooovogrbogbrbbgrborovvooooboorbbbrbbbrbvbvobbbbbbrroogrobvvrbbbrogrbvrborrvvrobbbgbgbororrrvorrvbbbobbrvvogboroobborroogrbbbogoborborbrvrbovboovbvoobobgvbvgrobbrrborrvooovgbrrvobbbooobrrovovvbrovovrrboooroobrrbboboogogvroorborvbrorovrboooroborvrvrobbboobvooovbborvrovbooobbvoobbrobrvvovrbgrobrbrobobrbvorvrogbgvovbbgvroogbogbvrobvooggbooooooororggrbrbbrovvobvogobgoororogbrobboobrgrgoobrrorrorogbrrrvrbrbrrrrrvrrbvorborgrrrrorbvbbrbogovboooooggbooorbogrorobrgvrroogororororgggrbovoggoogbbobbgvrbobgrbvorgbrvogggrorrogrrvogorvrovogoobvobvbvvbbvgbogoobbbobgbrrobrbvboboobbvvbrgrgboorggbroovvgbbbrobovbgboobgrbrbrovrbgoobrbbgooborgbobrrvbrgvboobrorgooroovrobbrbobbobbvoobobbobgbvoobobborogrbgoooobbbbbgobborggrvboorrvvvoobovgrobvbrbobvvgobbvobvrvbbrrgboogvboobbobvbogvrobobogrgborobbbbrobrbbboogrbrgobrorbgbvvgobrrorbobbgbvogoborbvgvvbbbvorgrrorborobboborbbboorvoovvbrbgbrobrrobrogvvoorroboobrrbrrgrgvvrrvbvroroobbrorboogrrgorvboobrvgbobbvbgvvbrvoooboovr".toCharArray();

    public static void main(String[] args) {
        part1();
    }

    public static void part1() {
        int d = 0;
        int i = 0;
        int j = 0;
        boolean firstCheck = true;

        while (true) {
            System.out.println("pathSection[i%pathSection.length]: " + pathSection[i%pathSection.length]);
            System.out.println("key[j]: " + key[j]);
            if (pathSection[i%pathSection.length] != key[j] || firstCheck) {
                System.out.println(d +"<-d, ");
                d+=1;
                i+=1;
                firstCheck = false;
            }
            else {
                System.out.println(j +"<-j, ");
                j+=1;
                firstCheck = true;
                if (j == key.length) break;
            }
        }

        System.out.println(d);

    }

    public static void part2() {
        

    }
}
