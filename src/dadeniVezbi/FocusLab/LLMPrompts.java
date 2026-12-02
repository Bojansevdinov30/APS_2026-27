package dadeniVezbi.FocusLab;

import java.util.HashMap;
import java.util.Scanner;

/*Платформа споредува одговори генерирани од големи јазични модели (LLMs). Секое поставено прашање има единствен идентификатор promptID. За исто прашање можат да пристигнат повеќе одговори, од ист или од различни модели. Секој одговор добива оценка, при што повисоката оценка означува подобар одговор.

Даден е позитивен цел број N, кој го означува бројот на оценети одговори. Одговорите се зададени по редоследот на пристигнување, во обликот promptID modelName score. Вредностите promptIDи modelNameсе низи од знаци без празни места, а оценката scoreе ненегативен цел број. За секое прашање треба да се зачуваат името на моделот и оценката на најдобриот одговор. Ако повеќе одговори за исто прашање имаат иста највисока оценка, се избира оној што пристигнал прв.

По обработката на сите одговори е даден позитивен цел број Q, кој го означува бројот на барања за споредба. Секое барање е од обликот promptID1 promptID2 K, каде што Kе позитивен цел број. Се споредуваат оценките на најдобрите одговори за двете прашања. Прагот Kја означува најмалата разлика што се смета за значајна.

Ако за барем едно од прашањата нема одговор, да се испечати NO RESPONSE. Во спротивно, пресметајте ја апсолутната разлика меѓу двете зачувани оценки. Ако разликата е помала од прагот K, да се испечати TOO CLOSE. Ако разликата е поголема или еднаква на K, да се испечати promptID modelName difference, со идентификаторот на прашањето со повисока оценка, името на моделот што го дал избраниот одговор за тоа прашање и пресметаната разлика. Одговорите на барањата се печатат по зададениот редослед, секој во нов ред. Барањата не ги менуваат зачуваните одговори. Секое барање треба да се обработува со просечна сложеност O(1).

Избор на најдобар одговор:Одговорите се споредуваат само ако се однесуваат на истото прашање promptID. Нов одговор го заменува избраниот само ако има строго повисока оценка. При еднаква оценка се задржува претходно избраниот одговор.

Влез на тест случајот даден како пример:

7
summary nova 78
translate atlas 88
summary atlas 91
code nova 85
translate orion 88
code orion 82
summary orion 89
4
summary code 6
translate code 4
code summary 5
reasoning summary 1
Излез на тест случајот даден како пример:

summary atlas 6
TOO CLOSE
summary atlas 6
NO RESPONSE
Објаснување на тест случајот даден како пример:За summaryсе зачувува одговорот од atlasсо оценка 91, а за codeодговорот од novaсо оценка 85. Во првото барање разликата е 91 − 85 = 6, што е еднакво на прагот K = 6, па се печати summary atlas 6. За translateсе зачувува atlasсо оценка 88, бидејќи неговиот одговор пристигнал пред оној од orionсо истата оценка. Во второто барање разликата е 3, помала од прагот K = 4, па се печати TOO CLOSE. Третото барање аналогно ја избира summary, иако е наведено второ. Во последното барање за reasoningнема одговор, па се печати NO RESPONSE.

Идеја за решавање:Користете хеш-табела во која клуч е идентификаторот на прашањето promptID, а вредноста ги содржи името на моделот и оценката на досега најдобриот одговор. За секој нов одговор проверете дали за тоа прашање веќе постои запис и дали новата оценка е повисока. За секое барање, пронајдете ги двата зачувани одговора, пресметајте ја апсолутната разлика меѓу нивните оценки и споредете ја со прагот K. Потребни се само две пребарувања во табелата и една споредба на оценките, па обработката е со просечна сложеност O(1).

Чекори за решавање:

Подгответе празна хеш-табела за најдобрите одговори по прашање.
Прочитајте го бројот на одговори Nи обработувајте ги одговорите еден по еден, по зададениот редослед.
Ако за прочитаниот promptIDнема запис, зачувајте ги името на моделот modelNameи оценката score.
Ако запис веќе постои, споредете ја новата оценка со зачуваната. Заменете го записот само ако новата оценка е строго повисока. Во спротивно, задржете го постојниот запис.
По сите одговори, прочитајте го бројот на барања Q. За секое барање прочитајте ги promptID1, promptID2и прагот K, па побарајте ги двата записа во хеш-табелата.
Ако недостасува барем еден запис, испечатете NO RESPONSE. Инаку, пресметајте ја апсолутната разлика меѓу оценките. Ако таа е помала од K, испечатете TOO CLOSE. Во спротивно, испечатете ги идентификаторот на прашањето со повисока оценка, зачуваното име на моделот за тоа прашање и разликата.
Влез:Во првиот ред е даден бројот на оценети одговори N. Во следните N редови е даден по еден одговор од обликот promptID modelName score. Потоа е даден бројот на барања Q, по кој следуваат Q редови од обликот promptID1 promptID2 K.

Излез:За секое барање да се испечати NO RESPONSEако недостасува одговор за барем едно прашање, TOO CLOSEако разликата меѓу оценките е помала од прагот K, или promptID modelName differenceза прашањето со повисока оценка во спротивно. Секој резултат се печати во посебен ред.*/
public class LLMPrompts {

    public static class LLM{
        String modelName;
        int score;

        public LLM(String modelName, int score) {
            this.modelName = modelName;
            this.score = score;
        }

        public String getModelName() {
            return modelName;
        }

        public void setModelName(String modelName) {
            this.modelName = modelName;
        }

        public int getScore() {
            return score;
        }

        public void setScore(int score) {
            this.score = score;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();

        HashMap<String, LLM> map = new HashMap<String, LLM>();

        for (int i = 0; i < n; i++) {
            String line =  sc.nextLine();
            String[] tokens = line.split(" ");
            String promptID = tokens[0];
            String modelName =  tokens[1];
            int score = Integer.parseInt(tokens[2]);
            if(!map.containsKey(promptID)){
                map.put(promptID, new LLM(modelName, score));
            }else{
                if(map.get(promptID).getScore() < score){
                    map.put(promptID, new LLM(modelName, score));
                }
            }
        }

        int q = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < q; i++) {
            String line = sc.nextLine();
            String[] tokens = line.split(" ");
            String promptID1 = tokens[0];
            String promptID2 = tokens[1];
            int k =  Integer.parseInt(tokens[2]);
            if(!map.containsKey(promptID1) || !map.containsKey(promptID2)){
                System.out.println("NO RESPONSE");
                continue;
            }

            if(Math.abs(map.get(promptID1).getScore() - map.get(promptID2).getScore()) < k){
                System.out.println("TOO CLOSE");
            }else{
                if(map.get(promptID1).getScore() > map.get(promptID2).getScore()){
                    System.out.println(promptID1 + " " + map.get(promptID1).getModelName() + " " + (map.get(promptID1).getScore() - map.get(promptID2).getScore()));
                }else{
                    System.out.println(promptID2 + " " + map.get(promptID2).getModelName() + " " + (map.get(promptID2).getScore() - map.get(promptID1).getScore()));
                }
            }

        }



    }
}
