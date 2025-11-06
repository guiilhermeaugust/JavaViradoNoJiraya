package maratonajava.java.javacore.ZZIjdbc.test;

import lombok.extern.log4j.Log4j2;
import maratonajava.java.javacore.ZZIjdbc.domain.Producer;
import maratonajava.java.javacore.ZZIjdbc.repository.ProducerRepositoryRowSet;
import maratonajava.java.javacore.ZZIjdbc.service.ProducerServiceRowSet;

import java.util.List;

@Log4j2
public class ConnectionFactoryTest02 {
    public static void main(String[] args) {
        Producer producerToUpdate = Producer.builder().id(1).name("MadHouse").build();
        ProducerServiceRowSet.updateCachedRowSet(producerToUpdate);
//        log.info("-----------------");
//        List<Producer> producer = ProducerRepositoryRowSet.findByNameJdbcRowSet("NHK");
//        log.info(producer);
    }
}
