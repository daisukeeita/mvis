package com.acolyptos.mvis.generator.internal.repository;

import java.time.LocalDate;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;
import org.springframework.data.repository.query.Param;

import com.acolyptos.mvis.generator.internal.repository.entity.NumberSequence;
import com.acolyptos.mvis.generator.internal.repository.entity.NumberSequenceId;

public interface NumberSequenceRepository extends Repository<NumberSequence, NumberSequenceId> {

  @Query(value = """
        INSERT INTO shared.number_sequence(seq_type, site_code, series, seq_date, last_value)
        VALUES (:type, :site, :series, :date, 1)
        ON CONFLICT (seq_type, site_code, series, seq_date)
        DO UPDATE SET last_value = shared.number_sequence.last_value + 1
        RETURNING last_value
      """, nativeQuery = true)
  int next(
      @Param("type") String type, @Param("site") String site,
      @Param("series") String series, @Param("date") LocalDate date);
}
