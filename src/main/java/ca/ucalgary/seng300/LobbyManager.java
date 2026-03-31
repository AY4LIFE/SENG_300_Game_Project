package ca.ucalgary.seng300;

import java.util.ArrayList;
import java.util.List;

/**
 * LobbyManager.java
 * Manages active lobbies on the server.
 * TODO: implement full lobby creation, lookup, and removal logic.
 */
public class LobbyManager {

    private List<Lobby> activeLobbies = new ArrayList<>();

    public List<Lobby> getAllLobbies() {
        return activeLobbies;
    }
}
