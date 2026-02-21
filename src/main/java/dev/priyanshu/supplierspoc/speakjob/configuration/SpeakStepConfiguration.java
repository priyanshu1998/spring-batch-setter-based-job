package dev.priyanshu.supplierspoc.speakjob.configuration;

import dev.priyanshu.supplierspoc.blueprint.SayTasklet;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Slf4j
@Configuration
@RequiredArgsConstructor
public class SpeakStepConfiguration {
  private final JobRepository jobRepository;
  private final PlatformTransactionManager transactionManager;

  @Bean
  Step sayHello() {
    var greetHelloTasklet = new SayTasklet("Hello");
    return new StepBuilder(SpeakJobConfiguration.Steps.sayHello, jobRepository)
        .tasklet(greetHelloTasklet, transactionManager)
        .build();
  }

  @Bean
  Step sayBye() {
    var seeOfTasklet = new SayTasklet("Bye");
    return new StepBuilder(SpeakJobConfiguration.Steps.sayBye, jobRepository)
        .tasklet(seeOfTasklet, transactionManager)
        .build();
  }
}
