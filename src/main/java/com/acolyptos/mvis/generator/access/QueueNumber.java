package com.acolyptos.mvis.generator.access;

import java.time.LocalDate;

public record QueueNumber(
    String siteCode, String prefix, LocalDate date, int seq, String key, String display) {
}
