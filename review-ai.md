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

The two actionable test findings were discussed in the original [overflow thread](https://github.com/Munkhgerelt/lab15-sqat/pull/1#discussion_r4972023043) and [division thread](https://github.com/Munkhgerelt/lab15-sqat/pull/1#discussion_r4972023234). The table records the disposition of the numbered items as checked during the later rubric audit.

| Item | Decision and evidence |
|---|---|
| 1. Overflow contract | Accepted as clarification. The API keeps Java `int` arithmetic, and `484f56b` documents its wraparound behavior. |
| 2. Near-overflow case | Accepted. `4498dc8` added `multiplyOverflowWraps`, which expects `Integer.MAX_VALUE * 2` to return `-2`. |
| 3. Positive truncated quotient | Accepted. `4498dc8` added `dividePositiveTruncatesTowardZero`, which expects `divide(7, 2)` to return `3`. |
| 4. Zero divisor | Confirmed. `divideByZeroThrows` checks `IllegalArgumentException`. |
| 5. Method structure | Confirmed. The two methods implement the arithmetic directly in `Calculator`. |
| 6. Javadoc | Accepted. `484f56b` records truncation toward zero and documents overflow. |
| 7. PR and CI | The original PR body listed what, why, and how it was tested, but had four sentences and literal `\n` escapes. Its description was corrected during the rubric audit. The final historical check passed 12 tests. |

PR #1 opened at 02:16:09 UTC. The first inline review was at 02:17:15 UTC, 66 seconds later. The lab handout required a one-hour break for solo review. Two test items were discussed in public review threads before merge. The other decisions are recorded here after the original merge.

## AI vs self-review (5 sentences)

Both reviews found the missing overflow and positive non-exact division cases. The self-review focused on test boundaries; the AI review also checked documentation and process. The overflow concern is partly a specification question, not a demonstrated defect, so it was documented as Java wraparound behavior. The divide boundary was a concrete missing test and was added. No AI issue was discarded as a false alarm.
