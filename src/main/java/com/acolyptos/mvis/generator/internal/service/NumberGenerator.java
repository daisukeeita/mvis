package com.acolyptos.mvis.generator.internal.service;

import java.time.Clock;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.acolyptos.mvis.generator.access.GeneratorApi;
import com.acolyptos.mvis.generator.access.MvirNumber;
import com.acolyptos.mvis.generator.access.QueueNumber;
import com.acolyptos.mvis.generator.internal.repository.NumberSequenceAdapter;

@Component
public class NumberGenerator implements GeneratorApi {

  private static final Logger LOGGER = LoggerFactory.getLogger(NumberGenerator.class);
  private static final ZoneId MANILA = ZoneId.of("Asia/Manila");
  private static final DateTimeFormatter DATE = DateTimeFormatter.BASIC_ISO_DATE;
  private static final int MAX_MVIR_SEQ = 99_999;

  private final Clock clock;
  private final NumberSequenceAdapter sequences;

  public NumberGenerator(
      NumberSequenceAdapter sequences,
      Clock clock) {
    this.sequences = sequences;
    this.clock = clock;
  }

  private LocalDate businessDate() {
    return LocalDate.ofInstant(clock.instant(), MANILA);
  }

  @Transactional(propagation = Propagation.MANDATORY)
  public MvirNumber nextMvir(String siteCode) {
    LOGGER.info("Generating MVIR Number.");

    LocalDate date = businessDate();
    int sequence = sequences.nextSequence("MVIR", siteCode, "-", date);
    if (sequence > MAX_MVIR_SEQ) {
      throw new IllegalStateException("MVIR daily sequence exhausted for " + siteCode);
    }

    MvirNumber mvirNumber = new MvirNumber(siteCode, date, sequence,
        "%s-%s-%05d".formatted(siteCode, DATE.format(date), sequence));

    LOGGER.info("MVIR Number Generated: {}", mvirNumber.value());

    return mvirNumber;
  }

  @Transactional(propagation = Propagation.MANDATORY)
  public QueueNumber nextQueue(String siteCode, String prefix) {
    LOGGER.info("Generating Queue Number.");

    LocalDate date = businessDate();
    int sequence = sequences.nextSequence("QUEUE", siteCode, prefix, date);

    QueueNumber queueNumber = new QueueNumber(siteCode, prefix, date, sequence,
        "ORD-%s-%s-%s%04d".formatted(siteCode, DATE.format(date), prefix, sequence),
        "%s-%d".formatted(prefix, sequence));

    LOGGER.info("Queue Number Generated: {}", queueNumber.key());

    return queueNumber;
  }
}
