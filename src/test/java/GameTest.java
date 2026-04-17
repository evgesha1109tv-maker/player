import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class GameTest {
    @Test
    public void GameTestTheFirstPlayerТotFound() {
        Player Piter = new Player(1, "Piter", 90);
        //Player Walter=new Player(2,"Walter",120);
        Game game = new Game();
        game.registed(Piter);
        //game.registed(Walter);
        Assertions.assertThrows(NotRegisteredException.class, () -> game.round("Piter", "Walter"));
    }

    @Test
    public void GameTestTheSecondPlayerТotFound() {
        //Player Piter =new Player(1,"Piter",90);
        Player Walter = new Player(2, "Walter", 120);
        Game game = new Game();
        game.registed(Walter);
        //game.registed(Walter);
        Assertions.assertThrows(NotRegisteredException.class, () -> game.round("Piter", "Walter"));

    }

    @Test
    public void GameTestTheFirstisPlayerStronger() {
        Player Piter = new Player(1, "Piter", 90);
        Player Walter = new Player(2, "Walter", 120);
        Game game = new Game();
        game.registed(Piter);
        game.registed(Walter);
        int actual = game.round("Walter", "Piter");
        int expected = 1;
        Assertions.assertEquals(actual, expected);

    }

    @Test
    public void GameTestTheSecondPlayerStronger() {
        Player Piter = new Player(1, "Piter", 90);
        Player Walter = new Player(2, "Walter", 120);
        Game game = new Game();
        game.registed(Piter);
        game.registed(Walter);
        int actual = game.round("Piter", "Walter");
        int expected = 2;
        Assertions.assertEquals(actual, expected);

    }

    @Test
    public void GameTestStrongerAreEqual() {
        Player Piter = new Player(1, "Piter", 120);
        Player Walter = new Player(2, "Walter", 120);
        Game game = new Game();
        game.registed(Piter);
        game.registed(Walter);
        int actual = game.round("Piter", "Walter");
        int expected = 0;
        Assertions.assertEquals(actual, expected);

    }


}