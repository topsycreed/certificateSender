package chursov;

public class CertificateSender {
    public static void processBasicPerson(Person person) {
        try {
            System.out.printf("Processing: %s %s (%s)%n", person.ru(), person.eng(), person.email());
            String certPathRu = CertificateGenerator.generateBasicRu(person);
            String certPathEn = CertificateGenerator.generateBasicEn(person);
            EmailService.send(person, certPathRu, certPathEn);
        } catch (Exception e) {
            System.err.printf("Error for %s: %s%n", person.ru(), e.getMessage());
        }
    }

    public static void processFullPerson(Person person) {
        try {
            System.out.printf("Processing: %s %s (%s)%n", person.ru(), person.eng(), person.email());
            String certPathRu = CertificateGenerator.generateFullRu(person);
            String certPathEn = CertificateGenerator.generateFullEn(person);
            EmailService.send(person, certPathRu, certPathEn);
        } catch (Exception e) {
            System.err.printf("Error for %s: %s%n", person.ru(), e.getMessage());
        }
    }

    public static void processWorkshopPerson(Person person) {
        try {
            System.out.printf("Processing: %s (%s)%n", person.eng(), person.email());
            String certPathEn = CertificateGenerator.generateRestWorkshopEn(person);
            EmailService.send(person, certPathEn);
        } catch (Exception e) {
            System.err.printf("Error for %s: %s%n", person.eng(), e.getMessage());
        }
    }

    public static void processMeetupParticipantsPerson(Person person) {
        try {
            System.out.printf("Processing: %s (%s)%n", person.eng(), person.email());
            String certPathEn = CertificateGenerator.generateMeetupParticipantsEn(person);
            EmailService.sendMeetupPart(person, certPathEn);
        } catch (Exception e) {
            System.err.printf("Error for %s: %s%n", person.eng(), e.getMessage());
        }
    }
}
