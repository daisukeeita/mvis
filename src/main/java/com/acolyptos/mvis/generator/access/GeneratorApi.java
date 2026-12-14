package com.acolyptos.mvis.generator.access;

public interface GeneratorApi {

  MvirNumber nextMvir(String siteCode);

  QueueNumber nextQueue(String siteCode, String prefix);
}
