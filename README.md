https://github.com/burritosrule/game/compare/43b5f0fa61d8f08828f99f8070e6dd1a48d54bb3...b290668170437aff9d239847f18fdb0080bb0a23
![Java CI with Maven](https://github.com/BurritosRule/game/actions/workflows/maven.yml/badge.svg)

## Testing

With JDK 25 and Maven installed, run the JUnit tests with:

```sh
mvn test
```

Run PIT mutation testing separately with:

```sh
mvn test-compile org.pitest:pitest-maven:mutationCoverage
```

Open `target/pit-reports/index.html` to view the mutation report. Untested code
will appear as uncovered; no mutation score threshold is enforced yet.
