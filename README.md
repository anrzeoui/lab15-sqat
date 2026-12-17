# Лаборатори №15 — Git workflow, PR review ба CI

**Хичээл:** F.CSA313 — Программ хангамжийн чанарын баталгаа ба тест (2026)  
**Оюутан:** Ө. Анар  
**Оюутны код:** B242270129  
**Хэлбэр:** ганцаараа (Required approvals = 0)

`results/versions.txt`:

```text
openjdk version "21.0.12.1" 2026-08-18
OpenJDK Runtime Environment (build 21.0.12.1+1-1-deb13u1-Debian)
OpenJDK 64-Bit Server VM (build 21.0.12.1+1-1-deb13u1-Debian, mixed mode, sharing)
Apache Maven 3.9.9
Maven home: /usr/share/maven
Java version: 21.0.12.1, vendor: Debian, runtime: /usr/lib/jvm/java-21-openjdk-amd64
Default locale: en_US, platform encoding: UTF-8
OS name: "linux", version: "6.12.113+deb13-amd64", arch: "amd64", family: "unix"
```

Локал орчин JDK 21, CI нь Temurin JDK 17 ашигладаг. `maven.compiler.release` = 17 тул хоёуланд нь Java 17-д зориулж хөрвүүлнэ.

## CI-ийн гурван хаалга (`mvn -B verify`)

1. **Checkstyle** (`validate`): кодын хэв маяг, зөрчил байвал улаан.
2. **Surefire** (`test`): нэгжийн тест, нэг ч тест унавал улаан.
3. **JaCoCo** (`verify`): мөрийн хамралт 80%-иас доош бол улаан.

## Хэсэг 1 — Хамгаалагдсан main

Ruleset `protect-main` (Active, target: `main`):

- Require a pull request before merging, Required approvals: 0
- Require status checks to pass: `build` (GitHub Actions)
- Require branches to be up to date before merging
- Block force pushes
- Bypass list: хоосон

main руу шууд push хийхэд татгалзсан гаралт (`results/direct-push-rejected.txt`):

```text
remote: error: GH013: Repository rule violations found for refs/heads/main.
remote: - Changes must be made through a pull request.
remote: - Required status check "build" is expected.
 ! [remote rejected] main -> main (push declined due to repository rule violations)
```

## Хэсэг 2-3 — PR #1: multiply, divide

**PR:** https://github.com/anrzeoui/lab15-sqat/pull/1 (squash merge, CI ногоон, 15 тест; `results/mvn-verify-pr1.txt`)

### Өөрийн review

PR нээснээс 1 цаг гаруйн дараа `review-checklist.md`-ийн дагуу хийсэн.

| Олдвор | Checklist-ийн чиглэл | Авторын хариу |
|---|---|---|
| [Мессеж `a`-гийн утгыг хэлэхгүй байна](https://github.com/anrzeoui/lab15-sqat/pull/1#discussion_r4961573224) | Зөв байдал | **Зассан** (`68765fe`): мессеж `0-д хуваах боломжгүй: a = 1` хэлбэртэй болсон |
| [`multiply`-ийн int-ээс хэтрэх тохиолдол Javadoc-д байгаа ч тестгүй](https://github.com/anrzeoui/lab15-sqat/pull/1#discussion_r4963276696) | Тестүүд | **Зассан** (`be7e531`): `multiplyOverflowWrapsAround` тест нэмсэн |
| [Зөвхөн `5 * 0`-ийг шалгасан, `0 * 5` алга](https://github.com/anrzeoui/lab15-sqat/pull/1#discussion_r4963281442) | Тестүүд | **Зассан** (`be7e531`): `multiplyByZero`-д нэмсэн |

### AI review

Бүрэн гаралт ба үндэслэл: [`review-ai.md`](review-ai.md).

| Олдвор | Checklist-ийн чиглэл | Авторын хариу |
|---|---|---|
| [A1](https://github.com/anrzeoui/lab15-sqat/pull/1#discussion_r4961335448): `multiply` int-ээс хэтрэхэд чимээгүй буруу утга буцаана | Зөв байдал | **Зассан** (`ab22cd2`): Javadoc-д тэмдэглэсэн; `add`, `subtract`-тай ижил зан төлөвтэй үлдээв |
| [A2](https://github.com/anrzeoui/lab15-sqat/pull/1#discussion_r4961335695): `MIN_VALUE / -1` тестгүй | Зөв байдал | **Зассан** (`ab22cd2`): тест ба Javadoc нэмсэн |
| [A3](https://github.com/anrzeoui/lab15-sqat/pull/1#discussion_r4961335939): exception-ы мессежийг шалгаагүй | Тестүүд | **Зассан** (`ab22cd2`): мессежийг шалгадаг болгосон |
| [A4](https://github.com/anrzeoui/lab15-sqat/pull/1#discussion_r4961336163): нэг тестэд хоёр тохиолдол | Тестүүд | **Няцаасан**: 1 ба -1 нь "0-ийн хөрш" гэсэн нэг BVA санаа |
| [A5](https://github.com/anrzeoui/lab15-sqat/pull/1#discussion_r4961336429): класын Javadoc хуучирсан | Уншигдах байдал | **Зассан** (`ab22cd2`): шинэчилсэн |

## Хэсэг 4 — PR #2: улаан CI-ийг зориуд үзэх

**PR:** https://github.com/anrzeoui/lab15-sqat/pull/2 (squash merge, эцсийн CI ногоон, 20 тест)

| Commit | Өөрчлөлт | CI | Нотолгоо |
|---|---|---|---|
| `d889f8e` | `Percent_Of`: муу нэршил, `{}`-гүй `if`, зайгүй оператор, тестгүй | Улаан (Checkstyle) | `results/pr2-1-checkstyle.txt` |
| `fa62443` | Зөвхөн хэв маягийг зассан | Улаан (JaCoCo) | `results/pr2-2-coverage.txt` |
| `4e5b9d6` | `percentOf`-д 3 тест нэмсэн | Ногоон | `results/pr2-3-green.txt` |
| `5da686a` | Review-ийн дараа 2 тест нэмсэн (нийт 20) | Ногоон | PR-ын Checks |

Эхний хоёр commit дээр GitHub merge-ийг түгжсэн (`BLOCKED`), 3-р commit ногоон болоход түгжээ тайлагдсан.

**PR #2-ын AI review** ([`review-ai.md`](review-ai.md)):

| Олдвор | Checklist-ийн чиглэл | Авторын хариу |
|---|---|---|
| [B1](https://github.com/anrzeoui/lab15-sqat/pull/2#discussion_r4965138104): `b == 0` үед `divide` exception шиддэг, `percentOf` 0 буцаадаг | Зөв байдал | **Няцаасан**: 0 буцаахыг удирдамжийн код заасан, Javadoc ба тесттэй |
| [B2](https://github.com/anrzeoui/lab15-sqat/pull/2#discussion_r4965138451): сөрөг ба 100%-иас их хувийн тест алга | Тестүүд | **Зассан** (`5da686a`): 2 тест нэмсэн |

**1-р commit, Checkstyle:**

```text
Calculator.java:[44,19] (naming) MethodName: Name 'Percent_Of' must match pattern '^[a-z][a-zA-Z0-9]*$'.
Calculator.java:[45,9] (blocks) NeedBraces: 'if' construct must use '{}'s.
Calculator.java:[46,17] (whitespace) WhitespaceAround: '*' is not followed by whitespace.
Calculator.java:[46,17] (whitespace) WhitespaceAround: '*' is not preceded with whitespace.
Calculator.java:[46,23] (whitespace) WhitespaceAround: '/' is not followed by whitespace.
Calculator.java:[46,23] (whitespace) WhitespaceAround: '/' is not preceded with whitespace.
You have 6 Checkstyle violations.
```

**2-р commit, JaCoCo:**

```text
You have 0 Checkstyle violations.
Tests run: 15, Failures: 0, Errors: 0, Skipped: 0
Rule violated for bundle lab15-review-ci: lines covered ratio is 0.70, but expected minimum is 0.80
```

**3-р commit, ногоон:**

```text
You have 0 Checkstyle violations.
Tests run: 18, Failures: 0, Errors: 0, Skipped: 0
All coverage checks have been met.
```

**Яагаад эхний логт JaCoCo байхгүй вэ?** Maven lifecycle-ийн үе шатууд `validate → compile → test → package → verify`
дарааллаар ажиллана. Checkstyle нь хамгийн эхний `validate`-д холбогдсон тул тэнд унахад Maven build-ийг шууд зогсооно.
Иймд код хөрвүүлэгдэхгүй, тест ажиллахгүй, `verify` дахь JaCoCo-гийн шалгалт эхлэхгүй. Хэв маягийг зассаны дараа л
build `verify` хүрч, хамралт 7/10 = 0.70 байгааг илрүүлсэн.

## Дүгнэлт

Review нь CI-ийн барьж чадаагүй зүйлсийг олов: 0-д хуваах алдааны мессеж `a`-гийн утгыг хэлэхгүй, `multiply`-ийн
int-ээс хэтрэх тохиолдол Javadoc-д бичигдсэн ч тестгүй байв. Эдгээр олдворын үед CI ногоон байсан, учир нь CI зөвхөн
бичигдсэн дүрэм, бичигдсэн тест, хамралтын хувийг шалгадаг бөгөөд аль тест дутууг мэдэхгүй. Харин CI нь хүний нүд
алгасаж болох 6 хэв маягийн зөрчил ба 0.70 хамралтыг commit бүр дээр ижил нарийвчлалтай барьж, merge-ийг түгжсэн.
Review-ийн олдвор бүр зөв байдаггүй: A4, B1-ийг үндэслэлтэй няцаасан тул олдвор бүрийг шалгаж шийдэх хэрэгтэй.
PR-ууд жижиг байсан тул засвар бүрийн CI хариу 30 секундээс бага хугацаанд ирж, алдааны шалтгааныг нэг commit дотроос
олох боломжтой байсан нь "жижиг PR, түргэн эргэлт" зарчмыг баталлаа. Гэхдээ PR #1 нээгдсэнээс merge хүртэл 3.5 цаг
орчим болсон нь CI биш, хүний review хамгийн удаан шат болохыг харуулав. Иймд курсын багийн төслүүдэд хамгаалагдсан
main, CI-ийн хаалга, дор хаяж нэг хүний approval гэсэн энэ процессыг хэрэглэх нь зүйтэй.

## AI-ийн ашиглалт

Claude (Anthropic, Claude Opus 5.5, Claude Code CLI)-ийг ашигласан:

- **AI хийсэн:** код, тест, commit ба PR-ын бэлтгэл, A1–A5 ба B1–B2 review, PR #2-ын review-ийн шийдвэр, энэ тайлан ба дүгнэлтийн эх.
- **Оюутан хийсэн:** PR #1-ийн өөрийн review-ийн inline сэтгэгдлүүд (анхаарах мөр, асуултуудыг AI санал болгосон), A1–A5-ын шийдвэрийг AI-ийн саналаар баталсан.
