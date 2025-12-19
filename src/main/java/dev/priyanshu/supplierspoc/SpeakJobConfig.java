package dev.priyanshu.supplierspoc;

import dev.priyanshu.supplierspoc.blueprint.SayTasklet;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Slf4j
@Configuration
@RequiredArgsConstructor
class StepConfiguration {
  private final JobRepository jobRepository;
  private final PlatformTransactionManager transactionManager;

  @Bean
  Step sayHello() {
    var greetHelloTasklet = new SayTasklet("Hello");
    return new StepBuilder(SpeakJobConfig.Steps.sayHello, jobRepository)
        .tasklet(greetHelloTasklet, transactionManager)
        .build();
  }

  @Bean
  Step sayBye() {
    var seeOfTasklet = new SayTasklet("Bye");
    return new StepBuilder(SpeakJobConfig.Steps.sayBye, jobRepository)
        .tasklet(seeOfTasklet, transactionManager)
        .build();
  }
}

@Configuration
@RequiredArgsConstructor
@FieldNameConstants(innerTypeName = "Steps")
@Setter(onMethod_ = {@Autowired})
public class SpeakJobConfig {
  @FieldNameConstants.Exclude private final JobRepository jobRepository;

  private Step sayHello;
  private Step sayBye;

  @Bean
  Job speakJob() {
    return new JobBuilder("speakJob", jobRepository).start(sayHello).next(sayBye).build();
  }
}
