package com.github.game.state;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.github.game.world.ChestStateDTO;
import com.github.game.world.ChestStateType;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class JacksonPersistenceServiceTest {
  @TempDir
  Path tempDir;

  @Test
  void savesAndLoadsPolymorphicState() throws IOException {
    JacksonPersistenceService service = new JacksonPersistenceService();
    ChestStateDTO chest = new ChestStateDTO();
    chest.setState(ChestStateType.OPENED);
    String path = tempDir.resolve("save.json").toString();

    service.save(Map.of("chest", chest), path);
    Map<String, PersistableDTO> loaded = service.load(path);

    assertEquals(1, loaded.size());
    ChestStateDTO loadedChest = assertInstanceOf(ChestStateDTO.class, loaded.get("chest"));
    assertEquals(ChestStateType.OPENED, loadedChest.getState());
  }

  @Test
  void returnsEmptyStateForMissingFile() throws IOException {
    JacksonPersistenceService service = new JacksonPersistenceService();

    assertTrue(service.load(tempDir.resolve("missing.json").toString()).isEmpty());
  }
}
