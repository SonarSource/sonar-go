/*
 * SonarSource Go
 * Copyright (C) SonarSource Sàrl
 * mailto:info AT sonarsource DOT com
 *
 * You can redistribute and/or modify this program under the terms of
 * the Sonar Source-Available License Version 1, as published by SonarSource Sàrl.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.
 * See the Sonar Source-Available License for more details.
 *
 * You should have received a copy of the Sonar Source-Available License
 * along with this program; if not, see https://sonarsource.com/license/ssal/
 */
package org.sonar.go.converter;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import org.awaitility.Awaitility;

/**
 * Deletes the Go executable a test extracted to a {@link org.junit.jupiter.api.io.TempDir}, before JUnit deletes that
 * directory.
 */
public final class GoExecutableFiles {

  private GoExecutableFiles() {
  }

  /**
   * On Windows the image of a process stays locked for a moment after it exits, and
   * {@link org.junit.jupiter.api.io.TempDir} deletes once: without this retry a test that stopped its process exactly
   * as it should still fails, on cleanup.
   */
  public static void deleteWhenUnlocked(Path executable) {
    Awaitility.await("the Go executable to be unlocked")
      .atMost(Duration.ofSeconds(10))
      .pollDelay(Duration.ZERO)
      .pollInterval(Duration.ofMillis(50))
      .ignoreExceptionsInstanceOf(IOException.class)
      .until(() -> {
        Files.deleteIfExists(executable);
        return true;
      });
  }
}
