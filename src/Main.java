import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

void main() {

    try {
        ArrayList<Zak> students = new ArrayList<>();

        File inputFile = new File("skola.xml");
        DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
        DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
        Document doc = dBuilder.parse(inputFile);

        NodeList nList = doc.getElementsByTagName("trida");

        for (int i = 0; i < nList.getLength(); i++) {

            Element trida = (Element) nList.item(i);

            String nazevTridy = trida.getAttribute("nazev");

            System.out.println(nazevTridy);

            NodeList zaci = trida.getElementsByTagName("zak");

            for (int j = 0; j < zaci.getLength(); j++) {
                Element zak = (Element) zaci.item(j);

                NodeList a = zak.getElementsByTagName("jmeno");

                String jmeno = a.item(0).getTextContent();

                System.out.println(jmeno);

                NodeList skibidi =  zak.getElementsByTagName("predmety");

                Element predmet = (Element) skibidi.item(0);

                NodeList predmety = predmet.getElementsByTagName("predmet");

                ArrayList<Predmet> subjects =  new ArrayList<>();

                for (int k = 0; k < predmety.getLength(); k++) {
                    Element subject = (Element) predmety.item(k);

                    NodeList p = subject.getElementsByTagName("nazev");

                    String nazevPredmetu = p.item(0).getTextContent();

                    System.out.println(nazevPredmetu);

                    NodeList s = subject.getElementsByTagName("znamka");

                    int znamka =  Integer.parseInt(s.item(0).getTextContent());

                    System.out.println(znamka);

                    subjects.add(new Predmet(nazevPredmetu, znamka));

                }

                students.add(new Zak(jmeno,nazevTridy,subjects));
            }
        }


        //--------------------------------------------------------------------------------------------------------------

        double best = 5.0;

        for (Zak zak : students) {
            int i = 0;
            double suma = 0;
            for (Predmet p : zak.getSubjects()){
                i++;
                suma += p.getGrade();
            }

            suma /= i;

            if  (suma < best) {
                best = suma;
            }

            System.out.println("[" + zak.getClassName() + "] " + zak.getName() + " - prumer: " + suma);
        }

        for (Zak zak : students) {
            int i = 0;
            double suma = 0;
            for (Predmet p : zak.getSubjects()){
                i++;
                suma += p.getGrade();
            }

            suma /= i;

            if (suma == best) {
                System.out.println("Nejlepší žák:");

                System.out.println("[" + zak.getClassName() + "] " + zak.getName() + " - prumer: " + suma);
            }
        }

    }
    catch (Exception e) {
        e.printStackTrace();
    }
}
