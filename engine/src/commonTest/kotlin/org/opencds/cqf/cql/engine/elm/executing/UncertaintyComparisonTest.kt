package org.opencds.cqf.cql.engine.elm.executing

import kotlin.test.Test
import kotlin.test.assertEquals
import org.opencds.cqf.cql.engine.runtime.Interval
import org.opencds.cqf.cql.engine.runtime.toCqlBoolean
import org.opencds.cqf.cql.engine.runtime.toCqlInteger

/**
 * Relative comparison of an uncertainty with an Integer, as defined in the "Uncertainty" section of
 * the CQL specification: `A < B` is true when `A.high < B.low`, false when `A.low >= B.high`, and
 * null otherwise; `A <= B` is true when `A.high <= B.low`, false when `A.low > B.high`, and null
 * otherwise.
 */
class UncertaintyComparisonTest {
    private val uncertainty = Interval(1.toCqlInteger(), true, 2.toCqlInteger(), true, true)

    private fun assertResult(expected: Boolean?, actual: Any?) {
        assertEquals(expected?.toCqlBoolean(), actual)
    }

    @Test
    fun less() {
        assertResult(true, LessEvaluator.less(uncertainty, 3.toCqlInteger(), null))
        assertResult(null, LessEvaluator.less(uncertainty, 2.toCqlInteger(), null))
        assertResult(false, LessEvaluator.less(uncertainty, 1.toCqlInteger(), null))
        assertResult(true, LessEvaluator.less(0.toCqlInteger(), uncertainty, null))
        assertResult(null, LessEvaluator.less(1.toCqlInteger(), uncertainty, null))
        assertResult(false, LessEvaluator.less(2.toCqlInteger(), uncertainty, null))
    }

    @Test
    fun lessOrEqual() {
        assertResult(true, LessOrEqualEvaluator.lessOrEqual(uncertainty, 2.toCqlInteger(), null))
        assertResult(null, LessOrEqualEvaluator.lessOrEqual(uncertainty, 1.toCqlInteger(), null))
        assertResult(false, LessOrEqualEvaluator.lessOrEqual(uncertainty, 0.toCqlInteger(), null))
        assertResult(true, LessOrEqualEvaluator.lessOrEqual(1.toCqlInteger(), uncertainty, null))
        assertResult(null, LessOrEqualEvaluator.lessOrEqual(2.toCqlInteger(), uncertainty, null))
        assertResult(false, LessOrEqualEvaluator.lessOrEqual(3.toCqlInteger(), uncertainty, null))
    }

    @Test
    fun greater() {
        assertResult(true, GreaterEvaluator.greater(uncertainty, 0.toCqlInteger(), null))
        assertResult(null, GreaterEvaluator.greater(uncertainty, 1.toCqlInteger(), null))
        assertResult(false, GreaterEvaluator.greater(uncertainty, 2.toCqlInteger(), null))
        assertResult(true, GreaterEvaluator.greater(3.toCqlInteger(), uncertainty, null))
        assertResult(null, GreaterEvaluator.greater(2.toCqlInteger(), uncertainty, null))
        assertResult(false, GreaterEvaluator.greater(1.toCqlInteger(), uncertainty, null))
    }

    @Test
    fun greaterOrEqual() {
        assertResult(
            true,
            GreaterOrEqualEvaluator.greaterOrEqual(uncertainty, 1.toCqlInteger(), null),
        )
        assertResult(
            null,
            GreaterOrEqualEvaluator.greaterOrEqual(uncertainty, 2.toCqlInteger(), null),
        )
        assertResult(
            false,
            GreaterOrEqualEvaluator.greaterOrEqual(uncertainty, 3.toCqlInteger(), null),
        )
        assertResult(
            true,
            GreaterOrEqualEvaluator.greaterOrEqual(2.toCqlInteger(), uncertainty, null),
        )
        assertResult(
            null,
            GreaterOrEqualEvaluator.greaterOrEqual(1.toCqlInteger(), uncertainty, null),
        )
        assertResult(
            false,
            GreaterOrEqualEvaluator.greaterOrEqual(0.toCqlInteger(), uncertainty, null),
        )
    }
}
