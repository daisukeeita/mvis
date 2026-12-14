package com.acolyptos.mvis.generator.internal.repository.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(schema = "shared", name = "number_sequence")
public class NumberSequence {

  @EmbeddedId
  private NumberSequenceId id;

  @Column(name = "last_value")
  private int lastValue;

  protected NumberSequence() {
  }

  public NumberSequence(String seqType, String siteCode, String series, LocalDate date, int lastValue) {
    this.id = new NumberSequenceId(seqType, siteCode, series, date);
    this.lastValue = lastValue;
  }

  public void assignNumberSequenceId(String seqType, String siteCode, String series, LocalDate date) {
    this.id = new NumberSequenceId(seqType, siteCode, series, date);
  }

  public NumberSequenceId getId() {
    return id;
  }

  public int getLastValue() {
    return lastValue;
  }

  public void updateId(NumberSequenceId id) {
    this.id = id;
  }

  public void updateLastValue(int lastValue) {
    this.lastValue = lastValue;
  }
}
