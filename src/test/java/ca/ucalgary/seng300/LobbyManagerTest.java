package ca.ucalgary.seng300;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;


public class LobbyManagerTest {
    private Lobby lobby1;
    private Lobby lobby2;

    @BeforeEach
    void setUp(){
        lobbyManager = new LobbyManager();
        lobby1 = lobbyManager.createPrivateLobby("Room1", "Lee", 5);
        lobby2 = lobbyManager.createPrivateLobby("Room2", "Alize", 5);
    }

    /**
     * Tests that createPrivateLobby actually creates lobby
     */
    @Test
    void test1(){

    }

    /**
     * Tests that createPrivateLobby actually saves the previously created lobby
     */
    @Test
    void test2(){

    }

    /**
     * Tests that createPrivateLobby increases the ids when lobbies are created
     */
    @Test
    void test3(){

    }

    /**
     * Tests that createPrivateLobby saves the correct host name
     */
    @Test
    void test4(){

    }

    /**
     * Tests createPrivateLobby to see what happens when lobby name is null
     */
    @Test
    void test5(){

    }

    /**
     * Tests createPrivateLobby to see what happens when hostname is null
     */
    @Test
    void test7(){

    }

    /**
     * Tests createPrivateLobby to see what happens when there are 0 max players
     * How does it handle that case
     */
    @Test
    void test8(){

    }


    /**
     * Tests createPrivateLobby adds the first player which is a host
     */
    @Test
    void test6(){

    }

    /**
     * Tests deleteLobby, actually removes an existing lobby
     */
    @Test
    void test9(){

    }

    /**
     * Tests deleteLobby to see how it handles deleting a lobby that does not exist
     */
    @Test
    void test10(){

    }

    /**
     * Tests getLobby to see if it returns the correct lobby when given a valid ID
     */
    @Test
    void test11(){

    }

    /**
     * Tests getLobby to see if it returns null for an invalid ID
     */
    @Test
    void test14(){

    }


    /**
     * Tests getLobbyByID to see if it returns the correct lobby for a valid ID
     */
    @Test
    void test12(){

    }

    /**
     * Tests getLobbyByID to see if it returns null for a missing lobby ID
     */
    @Test
    void test13(){

    }

    /**
     * Tests getallLobbyList to see if it correctly returns a list containing lobby1 & lobby2
     */
    @Test
    void test15(){

    }

    /**
     * Tests removePlayerFromLobby to see if removing a player from a lobby that does not exist
     * returns false
     */
    @Test
    void test16(){

    }

    /**
     * Tests removePlayerFromLobby to see if removing a player from a real lobby
     * returns true
     */
    @Test
    void test17(){

    }

    /**
     * Tests that the lobby is deleted when the last player is removed
     * method: removePlayerFromLobby
     */
    @Test
    void test18(){

    }

    /**
     * Tests kickPlayerFromLobby to see that kicking a player from a lobby
     * that does not exist returns false
     */
    @Test
    void test19(){

    }

    /**
     * Tests kickPlayerFromLobby to see if non host players can kick player
     */
    @Test
    void test20(){

    }

    /**
     * Tests kickPlayerFromLobby to see if only the host can kick player
     */
    @Test
    void test21(){

    }

    /**
     * Tests kickPlayerFromLobby to see if a kicked player is actually removed
     * from the lobby
     */
    @Test
    void test22(){

    }


    /**
     * Tests removePlayerFromAllLobbies to see if a player is really
     * removed from every lobby that they are in
     */
    @Test
    void test23(){

    }

    /**
     * Tests removePlayerFromAllLobbies to see if lobbies are deleted if
     * removing players makes them empty
     */
    @Test
    void test24(){

    }

    /**
     * Tests removePlayerFromAllLobbies to see what happens if the username is null
     */
    @Test
    void test25(){

    }


}
