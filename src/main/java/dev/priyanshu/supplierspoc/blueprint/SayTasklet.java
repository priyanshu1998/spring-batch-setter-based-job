package dev.priyanshu.supplierspoc.blueprint;

import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.batch.core.StepContribution;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;

@Slf4j
public record SayTasklet(String message) implements Tasklet {

  @Override
  public RepeatStatus execute(
      @NonNull StepContribution contribution, @NonNull ChunkContext chunkContext) {
    log.info("SayTasklet said: {}", message);
    return RepeatStatus.FINISHED;
  }
}
