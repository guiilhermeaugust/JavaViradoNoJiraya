package maratonajava.java.javacore.ZZKjunit.test;

import lombok.extern.log4j.Log4j2;
import maratonajava.java.javacore.ZZKjunit.dominio.Person;
import maratonajava.java.javacore.ZZKjunit.service.PersonService;

@Log4j2
public class PersonServiceTest01 {
    public static void main(String[] args) {
        Person person = new Person(15);
        PersonService personService = new PersonService();
        System.out.println(personService.isAdult(person));
        log.info("Is Adult? '{}'", personService.isAdult(person));
    }
}
