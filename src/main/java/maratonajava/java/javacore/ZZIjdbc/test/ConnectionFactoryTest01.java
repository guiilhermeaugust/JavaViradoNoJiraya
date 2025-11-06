package maratonajava.java.javacore.ZZIjdbc.test;


import lombok.extern.log4j.Log4j2;
import maratonajava.java.javacore.ZZIjdbc.conn.ConnectionFactory;
import maratonajava.java.javacore.ZZIjdbc.domain.Producer;
import maratonajava.java.javacore.ZZIjdbc.repository.ProducerRepository;
import maratonajava.java.javacore.ZZIjdbc.service.ProducerService;

import java.util.List;

@Log4j2
public class ConnectionFactoryTest01 {
    public static void main(String[] args) {
        Producer producer = Producer.builder().name("Studio Deen").build();
        Producer producerUpdate = Producer.builder().id(1).name("MADHOUSE").build();
//        ProducerService.save(producer);
//        ProducerService.delete(9);
//        ProducerService.update(producerUpdate);

//        List<Producer> producers = ProducerService.findALl();
//        List<Producer> producers = ProducerService.findByName("Mad");
//        log.info("Producers found '{}'", producers);

//        ProducerService.showProducerMetaData();
//        ProducerService.showDriverMetaData();
//        ProducerService.showTypeScrollWorking();
//        List<Producer> producers = ProducerService.findByNameAndUpdateToUpperCase("Hann");
//        List<Producer> producers = ProducerService.findByNameAndInsertWhenNotFound("Bones");
//        log.info("Producers found '{}'", producers);
//        ProducerService.findByNameAndDelete("Bones");

//        List<Producer> producers = ProducerService.findByNamePreparedStatement("Bo");
//        log.info("Producers found '{}'", producers);

//        ProducerService.updatePreparedStatement(producerUpdate);

        List<Producer> producers = ProducerService.findByNameCallableStatement("Bo");
        log.info("Producers found '{}'", producers);


    }

}
