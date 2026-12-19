package com.footballheads;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import entities.Team;
import org.junit.jupiter.api.Test;

class GamePanelTest {

  @Test
  void removingThePanelStopsTheGameLoop() {
    // No GameFrame: the test must run headless, and the frame is only used by menu actions.
    GamePanel panel = new GamePanel(null, Team.getAllTeams()[0], Team.getAllTeams()[1]);
    assertTrue(panel.isGameLoopRunning());

    panel.removeNotify();

    assertFalse(panel.isGameLoopRunning());
  }
}
