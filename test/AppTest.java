import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class AppTest {

    @org.junit.jupiter.api.Test
    void greeting() {
        App app = mock(App.class);

        when(app.greeting()).thenReturn("Hello");
        
        assertEquals("Hello", app.greeting());
    }
}