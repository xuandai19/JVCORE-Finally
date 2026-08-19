import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GradeClassifierPathCoverageTest {
    private final GradeClassifier classifier = new GradeClassifier();

    @Test
    void pathInvalidLow() {
        assertEquals("INVALID", classifier.classify(-10));
    }

    @Test
    void pathInvalidHigh() {
        assertEquals("INVALID", classifier.classify(110));
    }

    @Test
    void pathGradeA() {
        assertEquals("A", classifier.classify(90));
    }

    @Test
    void pathGradeB() {
        assertEquals("B", classifier.classify(80));
    }

    @Test
    void pathGradeC() {
        assertEquals("C", classifier.classify(70));
    }

    @Test
    void pathGradeD() {
        assertEquals("D", classifier.classify(60));
    }

    @Test
    void pathGradeF() {
        assertEquals("F", classifier.classify(59));
    }

    @Test
    void pathLoopZeroIterations() {
        assertEquals(0, classifier.countPass(new int[]{}));
    }

    @Test
    void pathLoopOneIterationPass() {
        assertEquals(1, classifier.countPass(new int[]{75}));
    }

    @Test
    void pathLoopOneIterationFail() {
        assertEquals(0, classifier.countPass(new int[]{50}));
    }

    @Test
    void pathLoopMultipleIterationsMixedResults() {
        assertEquals(2, classifier.countPass(new int[]{95, 50, 65}));
    }
}
