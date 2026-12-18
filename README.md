# Лаб 15 — Git workflow, PR review ба CI

Оюутан: М.Мөнхгэрэлт — B232270012.

PR #3-ын локал баталгаажуулалтын орчны гаралтын гол мөрүүдийг [хувилбарын бүртгэлээс](results/versions.txt) авав.

```text
openjdk version "17.0.21.1" 2026-11-17
Apache Maven 3.9.14 (996c630dbc656c76214ce58821dcc58be960875b)
```

## Starter төслийн шалгалт

`a294c03` коммитын найман файл бүгд `lab15-review-ci/` starter-тэй байт бүрээрээ таарсан. [Анхны CI ажиллуулалтад](https://github.com/Munkhgerelt/lab15-sqat/actions/runs/50207763439/job/154844412823) Checkstyle-ийн зөрчил 0, дөрвөн тест амжилттай, хамралтын босго хангагдсан. [Starter-ийн хадгалсан гаралт](results/mvn-verify-start.txt) нь энэ CI ажиллуулалтын Maven мөрүүд юм. Тухайн үеийн локал гаралтын файлд зөвхөн орчны мэдээлэл хадгалагдсан байв.

## Main хамгаалалт

[`main` салбарын дүрэм](https://github.com/Munkhgerelt/lab15-sqat/rules/29867975) нь өөрчлөлтийг PR-аар оруулах, PR салбарыг `main`-ийн хамгийн сүүлийн төлөвтэй нийцүүлэх, `build` шалгалтыг давахыг шаарддаг. Force push хаалттай, дүрмийг алгасах эрхтэй хэрэглэгчийн жагсаалт хоосон. Ганцаарчилсан ажилд зөвшөөрөх review-ийн тоо 0. Шууд push хийхэд GitHub `GH013: Repository rule violations` гэж татгалзсан [гаралт](results/direct-push-rejected.txt) бий.

## PR #1 — multiply, divide

[PR #1](https://github.com/Munkhgerelt/lab15-sqat/pull/1) ногоон CI-тай merged. Multiply-ийн эерэг/тэг/сөрөг үр дүн, Java int overflow; divide-ийн энгийн, таслагдах, тэгээр хуваах exception тесттэй. Өөрийн inline review олдворууд ба шийдвэр:

| Олдвор | Checklist чиглэл | Хариу |
|---|---|---|
| Overflow boundary тестгүй | Тестийн бүрэн байдал | `MAX_VALUE * 2 == -2` Java int behavior тест нэмсэн |
| Эерэг үлдэгдэлтэй division тестгүй | BVA | `7 / 2 == 3` тест нэмсэн |

Хоёр inline сэтгэгдэлд хариулж, нэмэлт тестүүдийг `4498dc8` коммитоор оруулсан. [Эхний CI](https://github.com/Munkhgerelt/lab15-sqat/actions/runs/50208000954/job/154845191353) 10, [merge хийхийн өмнөх CI](https://github.com/Munkhgerelt/lab15-sqat/actions/runs/50208277326/job/154846108897) 12 тестээр амжилттай болсон. Эцсийн 12 тесттэй [локал гаралт](results/mvn-verify-pr1.txt) мөн хадгалагдсан. PR нээснээс эхний inline review хүртэл 66 секунд өнгөрсөн тул ганцаарчилсан review-ийн нэг цагийн завсарлагын шаардлага хангагдаагүй.

## PR #2 — CI gate дараалал

[PR #2](https://github.com/Munkhgerelt/lab15-sqat/pull/2) ногоон CI-тай merged; PR history Checkstyle улаан → JaCoCo улаан → ногоон гэсэн 3 feature commit харуулна.

- `7bc6bbe` дээр Checkstyle `You have 6 Checkstyle violations` гэж мэдээлээд `validate` шатанд зогссон. [Локал гаралт](results/pr2-1-checkstyle.txt) · [CI](https://github.com/Munkhgerelt/lab15-sqat/actions/runs/50208610567/job/154847218909)
- `5b2d57a` дээр 12 тест амжилттай болсон ч JaCoCo `lines covered ratio is 0.70, but expected minimum is 0.80` гэж мэдээлсэн. [CI гаралт](results/pr2-2-coverage.txt) · [CI](https://github.com/Munkhgerelt/lab15-sqat/actions/runs/50208683621/job/154847469581)
- `aa02fce` дээр `percentOf`-ийн хэвийн болон тэг хуваагчтай хоёр тест нэмэгдэж, нийт 14 тест болон хамралтын шалгалт амжилттай болсон. [Локал гаралт](results/pr2-3-green.txt) · [CI](https://github.com/Munkhgerelt/lab15-sqat/actions/runs/50208793420/job/154847842240)

Maven lifecycle validate үе шатанд Checkstyle-ийг ажиллуулдаг тул түүнээс хойших test/verify үе шатанд хүрээгүй. Checkstyle засахад л JaCoCo ажиллаж coverage дутагдлыг илрүүлсэн.

PR #2-ын CI түүх бүрэн хадгалагдсан. Merge хийхээс өмнөх review хийгдсэнийг батлах GitHub бүртгэл алга.

## Дүгнэлт

Review-ийн inline олдворууд integer overflow ба non-exact division-ийн утгыг тестээр тодорхой болгосон. CI Checkstyle-ийн форматын алдааг хурдан барьсан. Checkstyle эхний gate учир JaCoCo тэр run-д ажиллаагүй. Хэв маягийг засахад 70%-ийн coverage gate ил болсон. Хоёр percentOf тест нэмэхэд build ногоон болсон. Жижиг PR-ууд аль засвар ямар gate-д нөлөөлснийг ялгахад тусалсан. Энэ процессийг курсын төслүүдэд хэрэглэх нь зөв.

## JDK 17 verification follow-up

[PR #3](https://github.com/Munkhgerelt/lab15-sqat/pull/3)-аар JDK 17 дээрх хувилбарын мэдээлэл болон 14 тест амжилттай болсон [локал гаралтыг](results/mvn-verify-jdk17.txt) хадгалсан.

## AI review (solo workflow)

[AI review-ийн бүртгэлд](review-ai.md) анхны гаралт, шалгалтын шийдвэрүүд болон өөрийн review-тэй хийсэн харьцуулалт бий. PR #1 дээр хоёр тестийн олдворыг мөрөнд тэмдэглэж, тест нэмж шийдсэн. Java `int`-ийн overflow болон бүхэл хуваалтын утгыг дараагийн засварт Javadoc-т тодруулсан.
