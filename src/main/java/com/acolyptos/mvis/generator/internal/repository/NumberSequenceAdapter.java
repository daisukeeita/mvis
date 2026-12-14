package com.acolyptos.mvis.generator.internal.repository;

import java.time.LocalDate;

import org.springframework.stereotype.Repository;

@Repository
public class NumberSequenceAdapter {

  private NumberSequenceRepository numberSequenceRepository;

  public NumberSequenceAdapter(
      NumberSequenceRepository numberSequenceRepository) {
    this.numberSequenceRepository = numberSequenceRepository;
  }

  public int nextSequence(String type, String site, String series, LocalDate date) {
    return numberSequenceRepository.next(type, site, series, date);
  }
}
