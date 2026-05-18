import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class VoteTest {

	@Test
	void testCanVote() {
		
		int age = 19;
		
		assertEquals(true, Program4.canVote(age));
	}

}
