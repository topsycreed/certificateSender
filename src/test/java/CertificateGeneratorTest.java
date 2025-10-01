import chursov.CertificateGenerator;
import chursov.Person;
import org.junit.jupiter.api.Test;

import java.io.File;

import static org.junit.jupiter.api.Assertions.assertTrue;

class CertificateGeneratorTest {
    @Test
    void testGenerateBasicBasicRuCertificate() throws Exception {
        Person person = new Person("Гена Чурсов", null, null);
        String path = CertificateGenerator.generateBasicRu(person);
        File file = new File(path);
        assertTrue(file.exists(), "Сертификат не сгенерирован");
    }

    @Test
    void testGenerateBasicFullRuCertificate() throws Exception {
        Person person = new Person("Гена Чурсов", null, null);
        String path = CertificateGenerator.generateFullRu(person);
        File file = new File(path);
        assertTrue(file.exists(), "Сертификат не сгенерирован");
    }

    @Test
    void testGenerateBasicBasicEnCertificate() throws Exception {
        Person person = new Person(null, "Gena Chursov", null);
        String path = CertificateGenerator.generateBasicEn(person);
        File file = new File(path);
        assertTrue(file.exists(), "Сертификат не сгенерирован");
    }

    @Test
    void testGenerateBasicFullEnCertificate() throws Exception {
        Person person = new Person(null, "Gena Chursov", null);
        String path = CertificateGenerator.generateFullEn(person);
        File file = new File(path);
        assertTrue(file.exists(), "Сертификат не сгенерирован");
    }
}
