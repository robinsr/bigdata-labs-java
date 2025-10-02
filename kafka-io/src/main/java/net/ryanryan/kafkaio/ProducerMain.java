package net.ryanryan.kafkaio;

import java.io.*;
import java.util.Properties;
import org.apache.kafka.clients.producer.*;

public class ProducerMain {
  static void main(String[] args) {
    System.out.println("net.ryanryan.kafkaio.ProducerMain Running");

    String rootPath = Thread.currentThread().getContextClassLoader().getResource("").getPath();
    System.out.printf("rootPath is %s", rootPath);

    String propsFile = "producer.properties";
    Properties props = new Properties();

    try (InputStream in = ProducerMain.class.getClassLoader().getResourceAsStream(propsFile)) {
      props.load(in);
    } catch (IOException e) {
      throw new RuntimeException(e);
    }

    System.out.printf("props is now %s", props.toString());

    String topicName = "my-topic";
    KafkaProducer<String, String> producer = new KafkaProducer<>(props);

    for (int i = 0; i < 100; i++)
      producer.send(
          new ProducerRecord<String, String>(topicName, Integer.toString(i), Integer.toString(i)));

    producer.close();
  }
}
