# Self-heal test repository: Java (JDK only)

A small shop library (prices in cents: tax, discounts, order lines, free
shipping) with a lint job and a test job, used to test the self-healing CI
agent on Java (JDK only). It is broken on purpose, one case at a time, and the
agent is expected to repair it.

## Set-up (once)

1. Create an empty GitHub repository, e.g. `selfheal-test-java`, and push these files
   to `main` - but NOT `break_it.py` (it is in `.gitignore`; it is the answer key).
2. Move `ci.yml` and `self-heal.yml` into `.github/workflows/`.
3. Add the secrets `SELF_HEAL_TOKEN` and `GOOGLE_API_KEY` (as for selfheal-test).
4. Check that CI is GREEN on `main` before breaking anything.

## Cases

`python break_it.py --list` shows them: easy, medium, hard (see the project's
test_repos/README.md for what each level tests).

## Run the checks locally

    javac --release 21 -Xlint:all -Werror -d build/lint $(find src/main/java -name '*.java')
    javac --release 21 -d build/classes $(find src -name '*.java') && java -cp build/classes shop.TestRunner

## Layout

    src/main/java/shop/            the code (Pricing, Shop, Orders)
    src/test/java/shop/            tests and a tiny runner (no framework to download)
