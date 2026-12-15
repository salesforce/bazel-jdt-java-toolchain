package example.test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import example.simple1.application.HelloWithSimpleDependency;
import org.junit.jupiter.api.Test;

public class ExampleTest {
  @Test
  public void passes() {}

  // uses classes of other libraries, which bazel coverage instruments
  @Test
  public void greets() {
    assertEquals("Hello World, new here", new HelloWithSimpleDependency().getGreeting());
  }
}
