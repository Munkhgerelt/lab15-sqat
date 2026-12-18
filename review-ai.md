# Lab 15 PR #1 — AI review record

Tool/model/date: ChatGPT Codex / GPT-6 / 2026-12-18.
Prompt: “Review PR #1 diff against review-checklist.md's six directions. List concrete inline findings separately from questions and false positives.”

## Raw AI review output

1. **Correctness:** `multiply(int,int)` follows Java's defined 32-bit wraparound, but the API does not document overflow. The assignment does not specify checked arithmetic; document/test the chosen behavior.
2. **Tests:** positive, zero, and negative multiplication are covered. Add a near-overflow case to make int behavior explicit.
3. **Tests / boundary:** `divide(-7,2)` checks truncation toward zero, but a positive non-exact quotient is not covered. Add `divide(7,2)==3`.
4. **Exception behavior:** `divide(1,0)` expects `IllegalArgumentException`, matching the starter requirement.
5. **Maintainability:** operations are small and direct; no unnecessary abstraction was added.
6. **Documentation:** Javadoc should state integer division truncates toward zero and whether multiplication wraps or rejects overflow.
7. **Process:** PR description has what/why/how-tested, and the latest build check is green.

## Disposition

The two actionable test findings were posted inline on PR #1 and addressed with `multiplyOverflowWraps` and `dividePositiveTruncatesTowardZero`. The overflow wording was treated as a clarification question because the course specification does not define overflow handling; implementation follows Java `int` behavior. The exception handling, method simplicity, PR description and CI findings were accepted as satisfactory. No AI finding was rejected as a false positive.

## AI vs self-review (5 sentences)

Both reviews found the missing overflow and positive non-exact division cases. The self-review focused on test boundaries; the AI review also checked documentation and process. The overflow concern is partly a specification question, not a demonstrated defect, so it was documented as Java wraparound behavior. The divide boundary was a concrete missing test and was added. No AI issue was discarded as a false alarm.
