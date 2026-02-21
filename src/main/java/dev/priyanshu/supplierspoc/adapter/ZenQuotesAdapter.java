package dev.priyanshu.supplierspoc.adapter;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.json.BasicJsonParser;
import org.springframework.boot.json.JsonParser;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class ZenQuotesAdapter implements QuotesAPI {
  JsonParser jsonParser = new BasicJsonParser();

  @Override
  public String getQuoteOfTheDay() {
    var uri = URI.create("https://zenquotes.io/api/today");

    try (var client = HttpClient.newHttpClient()) {
      var request = HttpRequest.newBuilder(uri).GET().header("Accept", "application/json").build();

      var quotesJson = client.send(request, HttpResponse.BodyHandlers.ofString()).body();
      var quoteList = jsonParser.parseList(quotesJson);

      log.info("Quote of the day: {}", parseQuote(quoteList.getFirst()));
    } catch (InterruptedException | IOException e) {
      throw new RuntimeException(e);
    }
    return null;
  }

  private String parseQuote(Object ob) {
    var jsonMap = (Map<?, ?>) ob;
    return (String) jsonMap.get("q");
  }
}
