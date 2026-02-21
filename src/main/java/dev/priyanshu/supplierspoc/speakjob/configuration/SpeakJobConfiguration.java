package dev.priyanshu.supplierspoc.speakjob.configuration;

import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
@FieldNameConstants(innerTypeName = "Steps")
@Setter(onMethod_ = {@Autowired})
public class SpeakJobConfiguration {
  @FieldNameConstants.Exclude private final JobRepository jobRepository;

  private Step sayHello;
  private Step sayQuote;
  private Step sayWhoAmI;
  private Step sayBye;

  @Bean
  Job speakJob() {
    return new JobBuilder("speakJob", jobRepository)
        .start(sayHello)
        .next(sayWhoAmI)
        .next(sayQuote)
        .next(sayBye)
        .build();
  }
}
