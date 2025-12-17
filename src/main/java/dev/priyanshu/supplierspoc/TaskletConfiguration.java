package dev.priyanshu.supplierspoc;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Slf4j
@Configuration
@RequiredArgsConstructor
public class TaskletConfiguration {

  private final PlatformTransactionManager transactionManager;

  @Bean
  public Tasklet tasklet() {
    return ((contribution, chunkContext) -> {
      log.info("Say Hello");
      return RepeatStatus.FINISHED;
    });
  }
}
