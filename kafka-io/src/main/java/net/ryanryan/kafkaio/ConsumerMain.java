package net.ryanryan.kafkaio;

import java.io.*;
import java.time.Duration;
import java.util.Arrays;
import java.util.Properties;
import org.apache.kafka.clients.consumer.*;

public class ConsumerMain {
  static void main(String[] args) {
    System.out.println("net.ryanryan.kafkaio.ConsumerMain Running");

    String propsFile = "consumer.properties";
    Properties props = new Properties();

    try (InputStream in = ProducerMain.class.getClassLoader().getResourceAsStream(propsFile)) {
      props.load(in);
    } catch (IOException e) {
      throw new RuntimeException(e);
    }

    System.out.printf("props is now %s", props.toString());

    String topicName = "my-topic";
    KafkaConsumer<String, String> consumer = new KafkaConsumer<>(props);
    consumer.subscribe(Arrays.asList(topicName));

    while (true) {
      ConsumerRecords<String, String> records = consumer.poll(Duration.ofMillis(100));

      for (ConsumerRecord<String, String> record : records) {
        System.out.printf(
            "offset = %d, key = %s, value = %s%n", record.offset(), record.key(), record.value());
      }
    }
  }
}
