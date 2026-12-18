# Лаб 15 — Git workflow, PR review ба CI

Оюутан: М.Мөнхгэрэлт — B232270012.

```text
openjdk version "21.0.10" 2025-10-21 LTS
Java Temurin 17.0.21; Apache Maven 3.9.14
Java version: 21.0.10, vendor: Eclipse Adoptium
```

## Main хамгаалалт

`main` дээр идэвхтэй ruleset нь PR merge, `build` status check, force-push блокийг шаарддаг. Reviewer approval 0 (ганцаарчилсан лабораторийн заавар). `results/direct-push-rejected.txt`-д бодит татгалзсан гаралт байна: “Changes must be made through a pull request” болон “Required status check \"build\" is expected.”

## PR #1 — multiply, divide

[PR #1](https://github.com/Munkhgerelt/lab15-sqat/pull/1) нь ногоон CI-тай merge хийгдсэн. Нэмсэн multiply/divide тестүүд эерэг, тэг, сөрөг үр дүн, таслагдах хуваалт, тэгээр хуваах exception-ийг шалгана. Self-review-ийн inline олдворууд:

| Олдвор | Checklist-ийн чиглэл | Хариу |
|---|---|---|
| Үржүүлэх overflow-ын хил тодорхой тестгүй | Тестийн бүрэн байдал | Java `int` wraparound болох `MAX_VALUE * 2 == -2` тест нэмсэн |
| Эерэг тоон дээр үлдэгдэлтэй division шалгаагүй | Boundary/value coverage | `7 / 2 == 3` тест нэмсэн |

Хоёр олдворт inline reply хийж, засварыг тусдаа commit-оор push хийсэн.

## PR #2 — CI-ийн хоёр улаан gate

[PR #2](https://github.com/Munkhgerelt/lab15-sqat/pull/2) нь нээлттэй, эцсийн `build` ногоон. Түүхэнд 3 дараалсан commit бий: Checkstyle улаан → JaCoCo улаан → ногоон.

- `results/pr2-1-checkstyle.txt`: “You have 6 Checkstyle violations”. Validate үе шатанд зогссон тул JaCoCo ажиллаагүй.
- `results/pr2-2-coverage.txt`: Checkstyle зассаны дараа “lines covered ratio is 0.70, but expected minimum is 0.80”. Нэмсэн 3 мөр код тестгүй байв.
- `results/pr2-3-green.txt`: percentOf-ийн энгийн болон тэг хуваарийн тестийн дараа `BUILD SUCCESS`, coverage gate ногоон.

## Дүгнэлт

Review-ийн хоёр inline олдвор CI өөрөө шаардлага хангаж байгаа эсэхийг хэмждэг ч ямар утгыг зааг гэж сонгохыг хэлж өгдөггүйг харуулсан. CI Checkstyle-ийн хэв маягийн зөрчлийг хурдан барьсан. Checkstyle унасан үед Maven lifecycle дараагийн JaCoCo gate-д хүрээгүй. Хэв маягийг засахад тусдаа coverage дутагдал ил гарсан. Гурав дахь commit тест нэмээд хоёр gate-ийг ногоон болгосон. Жижиг PR-ууд асуудлыг аль өөрчлөлт үүсгэснийг ялгахад тусалсан. Энэ workflow-г курсын төслүүдэд ашиглахад тохиромжтой.

