package dev.priyanshu.supplierspoc;

import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.StepContribution;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;

@Slf4j
public class SayTasklet implements Tasklet {
  private final String message;

  public SayTasklet(String message) {
    this.message = message;
  }

  @Override
  public RepeatStatus execute(StepContribution contribution, ChunkContext chunkContext)
      throws Exception {
    log.info("SayTasklet said: {}", message);
    return RepeatStatus.FINISHED;
  }
}
