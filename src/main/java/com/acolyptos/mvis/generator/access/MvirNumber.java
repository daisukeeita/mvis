package com.acolyptos.mvis.generator.access;

import java.time.LocalDate;

public record MvirNumber(String siteCode, LocalDate date, int seq, String value) {
}
