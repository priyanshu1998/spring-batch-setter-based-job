package dev.priyanshu.supplierspoc.speakjob.configuration;

import dev.priyanshu.supplierspoc.adapter.ZenQuotesAdapter;
import dev.priyanshu.supplierspoc.core.DelegateCommandRunner;
import dev.priyanshu.supplierspoc.tasklet.SayTasklet;
import java.util.concurrent.TimeUnit;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.core.step.tasklet.CommandRunner;
import org.springframework.batch.core.step.tasklet.JvmCommandRunner;
import org.springframework.batch.core.step.tasklet.MethodInvokingTaskletAdapter;
import org.springframework.batch.core.step.tasklet.SystemCommandTasklet;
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
    var sayTasklet = new SayTasklet("Hello");
    return new StepBuilder(SpeakJobConfiguration.Steps.sayHello, jobRepository)
        .tasklet(sayTasklet, transactionManager)
        .build();
  }

  private CommandRunner commandRunner() {
    return new DelegateCommandRunner(new JvmCommandRunner());
  }

  @Bean
  Step sayWhoAmI() {
    var commandTasklet = new SystemCommandTasklet();
    commandTasklet.setCommand("whoami");
    commandTasklet.setCommandRunner(commandRunner());
    commandTasklet.setWorkingDirectory(".");
    commandTasklet.setTimeout(TimeUnit.MINUTES.toSeconds(1)); // 1 minute

    return new StepBuilder(SpeakJobConfiguration.Steps.sayWhoAmI, jobRepository)
        .tasklet(commandTasklet, transactionManager)
        .build();
  }

  @Bean
  Step sayQuote(ZenQuotesAdapter quoteAdapter) {
    var taskletAdapter = new MethodInvokingTaskletAdapter();
    taskletAdapter.setTargetObject(quoteAdapter);
    taskletAdapter.setTargetMethod("getQuoteOfTheDay");

    return new StepBuilder(SpeakJobConfiguration.Steps.sayQuote, jobRepository)
        .tasklet(taskletAdapter, transactionManager)
        .build();
  }

  @Bean
  Step sayBye() {
    var sayTasklet = new SayTasklet("Bye");
    return new StepBuilder(SpeakJobConfiguration.Steps.sayBye, jobRepository)
        .tasklet(sayTasklet, transactionManager)
        .build();
  }
}
