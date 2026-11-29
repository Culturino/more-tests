# Edge-case tests

## PearsonEdgeTest

| Test | Actual | Expected |
|------|--------|----------|
| `requiredPerfectLine_pearson` | `1.0` | `1.0` |
| `requiredAllComplete_pearson` | `0.45191786568701` | `0.45191786568701003` |
| `optionalAllYMissing_pearson` | unbound | undefined |
| `optionalMixed_pearson` | unbound | undefined |
| `requiredIncompleteOnly_pearson` | `NaN` | undefined |
| `carsOptionalMissingWeight_pearson` | unbound | undefined |
| `citiesOptionalMissingElevation_pearson` | unbound | undefined |
| `tinyTwo_pearson` | `≈1.0` | `1.0` |
| `tinyEmpty_pearson` | `NaN` | undefined |
| `tinySingle_pearson` | `NaN` | undefined |
| `tinyIdentical_pearson` | `NaN` | undefined |
| `tinyConstantX_pearson` | `NaN` | undefined |
| `richerMultiAggregate_pearson` | corr=`1.0`, cov=`3.333…`, n=`4` | corr=`1.0`, cov=`3.333…`, n=`4` |
| `richerGroupBy_pearson` | A:`1.0`/4 · B:`NaN`/1 · C:`NaN`/2 | A:`1.0` · B: undefined · C: undefined |
| `richerFilterEmpties_pearson` | `NaN` | undefined |
| `dirtyMixedNonNumeric_pearson` | unbound | undefined |

## CovarianceEdgeTest

| Test | Actual | Expected |
|------|--------|----------|
| `requiredPerfectLine_covariance` | `25.833333333333332` | `25.833333333333332` |
| `requiredAllComplete_covariance` | `9.933333333333334` | `9.933333333333337` |
| `optionalAllYMissing_covariance` | unbound | undefined |
| `optionalMixed_covariance` | unbound | undefined |
| `carsRequiredComplete_covariance` | `2.177042117056497E7` | `21770421.170564983` |
| `carsOptionalMissingWeight_covariance` | unbound | undefined |
| `citiesOptionalMissingElevation_covariance` | unbound | undefined |
| `tinyTwo_covariance` | `1.0` | `1.0` |
| `tinyEmpty_covariance` | `0.0` | undefined |
| `tinySingle_covariance` | `0.0` | undefined |
| `tinyIdentical_covariance` | `0.0` | `0.0` |
| `tinyConstantX_covariance` | `0.0` | `0.0` |

## PercentileEdgeTest

| Test | Actual | Expected |
|------|--------|----------|
| `carsOptionalMissingWeight_percentile` | unbound | undefined |
| `carsOptionalMissingWeight_approxMedian` | unbound | undefined |
| `citiesOptionalMissingElevation_percentile` | unbound | undefined |
| `pairsOptionalEnglish_percentile` | unbound | undefined |
| `pairsOptionalEnglish_approxMedian` | unbound | undefined |
| `tinySingle_percentile` | `3.0` | `3.0` |
| `tinyIdentical_percentile` | `5.0` | `5.0` |
| `tinyEmpty_percentile` | unbound | undefined |
| `dirtyDuplicateValues_percentile` | `2.0` | `1.0` |
| `dirtyStringNumber_percentile` | unbound | undefined |
| `dirtyPercentileOutOfRange` | throws | undefined |

## ProbabilityEdgeTest

| Test | Actual | Expected |
|------|--------|----------|
| `carsOptionalMissingWeight_probability` | unbound | undefined |
| `carsOptionalMissingWeight_conditionalProbability` | unbound | undefined |
| `citiesOptionalMissingElevation_probability` | unbound | undefined |
| `pairsOptionalEnglish_probability` | unbound | undefined |
| `tinyEmpty_probability` | `NaN` | undefined |
| `dirtyClean_probability` | `0.666…` | `2/3` |
| `dirtyAllTrue_probability` | `1.0` | `1.0` |
| `dirtyAllFalse_probability` | `0.0` | `0.0` |
| `dirtyRawBooleanFlag_probability` | `1.0` | `1.0` |
| `dirtyEmptyCondition_conditionalProbability` | `NaN` | undefined |

## ChiSquaredEdgeTest

| Test | Actual | Expected |
|------|--------|----------|
| `chiRequiredComplete` | `0.0` | `0.0` |
| `chiOptionalMissing` | `5.25` | `5.25` |
| `chiOnlyIncompletes` | `0.75` | `0.75` |
