# Лаб 15 — Git workflow, PR review ба CI

Оюутан: М.Мөнхгэрэлт — B232270012.

Temurin 17.0.21.1, Apache Maven 3.9.14 (`results/versions.txt`). Локал `mvn -B verify` ногоон (`results/mvn-verify-pr1.txt`).

## Main хамгаалалт

`main` дээр active ruleset PR merge, `build` status check-ийг шаарддаг бөгөөд force-push блоклосон. Ганцаарчилсан ажил тул required approval 0. Шууд push хийх оролдлого `results/direct-push-rejected.txt`-д GH013 rules violation-аар татгалзсан.

## PR #1 — multiply, divide

[PR #1](https://github.com/Munkhgerelt/lab15-sqat/pull/1) ногоон CI-тай merged. Multiply-ийн эерэг/тэг/сөрөг үр дүн, Java int overflow; divide-ийн энгийн, таслагдах, тэгээр хуваах exception тесттэй. Өөрийн inline review олдворууд ба шийдвэр:

| Олдвор | Checklist чиглэл | Хариу |
|---|---|---|
| Overflow boundary тестгүй | Тестийн бүрэн байдал | `MAX_VALUE * 2 == -2` Java int behavior тест нэмсэн |
| Эерэг үлдэгдэлтэй division тестгүй | BVA | `7 / 2 == 3` тест нэмсэн |

Хоёр inline comment-д reply хийж засварын commit push хийсэн.

## PR #2 — CI gate дараалал

[PR #2](https://github.com/Munkhgerelt/lab15-sqat/pull/2) ногоон CI-тай merged; PR history Checkstyle улаан → JaCoCo улаан → ногоон гэсэн 3 feature commit харуулна.

- `results/pr2-1-checkstyle.txt`: “You have 6 Checkstyle violations”. Maven validate дээр зогссон учир JaCoCo log байхгүй.
- `results/pr2-2-coverage.txt`: Checkstyle-ийг зассаны дараа “lines covered ratio is 0.70, but expected minimum is 0.80”.
- `results/pr2-3-green.txt`: хоёр percentOf тест нэмсний дараа BUILD SUCCESS, coverage gate passed.

Maven lifecycle validate үе шатанд Checkstyle-ийг ажиллуулдаг тул түүнээс хойших test/verify үе шатанд хүрээгүй. Checkstyle засахад л JaCoCo ажиллаж coverage дутагдлыг илрүүлсэн.

## Дүгнэлт

Review-ийн inline олдворууд integer overflow ба non-exact division-ийн утгыг тестээр тодорхой болгосон. CI Checkstyle-ийн форматын алдааг хурдан барьсан. Checkstyle эхний gate учир JaCoCo тэр run-д ажиллаагүй. Хэв маягийг засахад 70%-ийн coverage gate ил болсон. Хоёр percentOf тест нэмэхэд build ногоон болсон. Жижиг PR-ууд аль засвар ямар gate-д нөлөөлснийг ялгахад тусалсан. Энэ процессийг курсын төслүүдэд хэрэглэх нь зөв.

## JDK 17 verification follow-up

[PR #3](https://github.com/Munkhgerelt/lab15-sqat/pull/3) JDK 17 дээрх хувилбарын болон локал verification логийг шинэчилж merged болсон.

## AI review (solo workflow)

`review-ai.md` stores the AI review output across the six checklist directions, its disposition and a comparison with the self-review. The two concrete test findings were raised inline and fixed on PR #1; the overflow question was resolved by documenting Java int wraparound behavior.
