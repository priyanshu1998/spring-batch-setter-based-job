package dev.priyanshu.supplierspoc.core;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.step.tasklet.CommandRunner;
import org.springframework.lang.NonNull;
import org.springframework.lang.Nullable;

@Slf4j
public class DelegateCommandRunner implements CommandRunner {

  CommandRunner delegate;

  public DelegateCommandRunner(CommandRunner commandRunner) {
    this.delegate = commandRunner;
  }

  @Override
  @NonNull public Process exec(@NonNull String[] command, @Nullable String[] envp, @Nullable File dir)
      throws IOException {
    return doExec(command, envp, dir);
  }

  private Process doExec(String[] command, String[] envp, File dir) throws IOException {
    var process = delegate.exec(command, envp, dir);
    try (var inputStream = process.getInputStream()) {
      var output = new String(inputStream.readAllBytes());
      log.info("Output of command {}: {}", Arrays.toString(command), output.trim());
    }
    return process;
  }
}
