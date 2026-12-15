import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
public class SessionRulesBr03Test {
	
	@Test
	void totalOf301Minutes_isRejected() {
	    SessionRules rules = new SessionRules();
	    RuleViolationException error = assertThrows(RuleViolationException.class,
	            () -> rules.checkWeeklyLimit(181, 120));
	    assertEquals("WEEKLY_LIMIT_EXCEEDED", error.getCode());
	}
	@Test
	void totalOfExactly300Minutes_isAccepted() {
    	SessionRules rules = new SessionRules();
    	assertDoesNotThrow(() -> rules.checkWeeklyLimit(180,120));
    }
    @Test
    void firrtBookingOf120Minutes_isAccepted() {
    	SessionRules rules = new SessionRules();
    	assertDoesNotThrow(() -> rules.checkWeeklyLimit(0,120));
    }
    @Test
    void negativeMinutes_ThrowIllegalArgument() {
    	SessionRules rules = new SessionRules();
    	assertThrows(IllegalArgumentException.class,() -> rules.checkWeeklyLimit(-1,120));
    }
}
