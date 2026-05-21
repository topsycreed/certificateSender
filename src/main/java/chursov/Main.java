package chursov;

import java.util.List;

public class Main {
    public static void main(String[] args) {
//        List<Person> basicPeople = CsvReader.readCsv("src/main/resources/csv/basic_old.csv");
//        List<Person> fullPeople = CsvReader.readCsv("src/main/resources/csv/full.csv");
//        for (Person person : basicPeople) {
//            CertificateSender.processBasicPerson(person);
//        }
//        for (Person person : fullPeople) {
//            CertificateSender.processFullPerson(person);
//        }
//        List<Person> workshop = CsvReader.readCsv("src/main/resources/csv/rest.csv");
//        for (Person person : workshop) {
//            CertificateSender.processWorkshopPerson(person);
//        }
        List<Person> meetupPartipants = CsvReader.readCsv("src/main/resources/csv/meetup_part.csv");
        for (Person person : meetupPartipants) {
            CertificateSender.processMeetupParticipantsPerson(person);
        }
        System.out.println("All certificates processed!");
    }
}