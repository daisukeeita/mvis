package com.acolyptos.mvis.generator.internal.repository.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public record NumberSequenceId(
    @Column(name = "seq_type") String seqType,
    @Column(name = "site_code") String siteCode,
    @Column(name = "series") String series,
    @Column(name = "seq_date") LocalDate seqDate

) {
}
