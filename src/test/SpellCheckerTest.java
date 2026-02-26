package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SpellCheckerTest {

	@Test
	void test1() {
		SpellChecker checker = new SpellChecker();
		assertEquals(0, checker.getWordCount());
	}

	@Test
	void test2() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("cat");
		assertEquals(1, checker.getWordCount());
	}

	@Test
	void test3() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("cat");
		checker.addWord("cat");
		assertEquals(1, checker.getWordCount());
	}

	@Test
	void test4() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("cat");
		assertTrue(checker.isCorrectlySpelled("cat"));
	}

	@Test
	void test5() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("cat");
		assertFalse(checker.isCorrectlySpelled("dog"));
	}

	@Test
	void test6() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("cat");
		assertTrue(checker.isCorrectlySpelled("CaT"));
		assertTrue(checker.isCorrectlySpelled("caT"));
	}

	@Test
	void test7() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("bank");
		checker.addWord("barn");
		checker.addWord("cat");
		assertEquals("bank", checker.suggestWord("bamk"));
	}

	@Test
	void test8() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("bank");
		assertEquals("bank", checker.suggestWord("bank"));
	}

	// checks the remove word feature, verifies that the word count is updated correctly
	void test9() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("cat");
		checker.addWord("dog");
		checker.removeWord("cat");
		assertEquals(1, checker.getWordCount());
	}

	// checks the prefix feauture, verifies that hasPrefix method correctly identifies valid prefixes
	@Test
	void test10() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("bank");
		checker.addWord("banana");
		assertTrue(checker.hasPrefix("ban"));
	}

}
