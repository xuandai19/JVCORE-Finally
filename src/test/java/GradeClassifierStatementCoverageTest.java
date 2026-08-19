import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GradeClassifierStatementCoverageTest {
    private final GradeClassifier classifier = new GradeClassifier();

    @Test
    void shouldClassifyInvalidLowScore() {
        assertEquals("INVALID", classifier.classify(-1));
    }

    @Test
    void shouldClassifyInvalidHighScore() {
        assertEquals("INVALID", classifier.classify(101));
    }

    @Test
    void shouldClassifyAllValidGradeStatements() {
        assertEquals("A", classifier.classify(95));
        assertEquals("B", classifier.classify(85));
        assertEquals("C", classifier.classify(75));
        assertEquals("D", classifier.classify(65));
        assertEquals("F", classifier.classify(50));
    }

    @Test
    void shouldExecuteLoopAndPassBranchStatements() {
        assertEquals(4, classifier.countPass(new int[]{95, 85, 75, 65, 50}));
    }

    @Test
    void shouldExecuteEmptyLoop() {
        assertEquals(0, classifier.countPass(new int[]{}));
    }
}
