package dev.priyanshu.supplierspoc;

import lombok.RequiredArgsConstructor;
import lombok.Setter;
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
@Setter(onMethod_ = {@Autowired})
@RequiredArgsConstructor
class StepConfiguration {
  private final JobRepository jobRepository;
  private final PlatformTransactionManager transactionManager;

  @Bean
  Step sayHello() {
    var greetHelloTasklet = new SayTasklet("Hello");
    return new StepBuilder("say-hello", jobRepository)
        .tasklet(greetHelloTasklet, transactionManager)
        .build();
  }

  @Bean
  Step sayBye() {
    var seeOfTasklet = new SayTasklet("Bye");
    return new StepBuilder("say-bye", jobRepository)
        .tasklet(seeOfTasklet, transactionManager)
        .build();
  }
}

@Configuration
@RequiredArgsConstructor
@Setter(onMethod_ = {@Autowired})
public class SpeakJobConfig {
  private final JobRepository jobRepository;
  private Step sayHello;
  private Step sayBye;

  @Bean
  Job speakJob() {
    return new JobBuilder("speak-job", jobRepository).start(sayHello).next(sayBye).build();
  }
}
