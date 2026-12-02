package com.kari3600.me.statistics_rdf4j;

import org.junit.jupiter.api.Test;

import static com.kari3600.me.statistics_rdf4j.TestUtil.assertUnboundAggregate;
import static com.kari3600.me.statistics_rdf4j.TestUtil.query1Group1Var;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Edge cases for {@code stat:approx_percentile} and {@code stat:approx_median}.
 * Fixtures: custom-data/pairs, tiny, dirty; cars/cities.
 * Expected values follow external reference (numpy/scipy); undefined → unbound.
 */
public class PercentileEdgeTest {

    private static final String PREFIX = """
            PREFIX ex: <http://example.org/edge#>
            """;

    private static final String DBPEDIA = """
            PREFIX dbo: <http://dbpedia.org/ontology/>
            PREFIX dbp: <http://dbpedia.org/property/>
            """;

    // --- OPTIONAL on natural + handmade ---

    @Test
    public void carsOptionalMissingWeight_percentile() {
        assertUnboundAggregate("cars.ttl", DBPEDIA + """
                SELECT (stat:approx_percentile(?weight, 0.5) AS ?p)
                WHERE {
                    ?car a dbo:Automobile .
                    OPTIONAL { ?car dbp:weight ?weight }
                }
                """, "p");
    }

    @Test
    public void carsOptionalMissingWeight_approxMedian() {
        assertUnboundAggregate("cars.ttl", DBPEDIA + """
                SELECT (stat:approx_median(?weight) AS ?med)
                WHERE {
                    ?car a dbo:Automobile .
                    OPTIONAL { ?car dbp:weight ?weight }
                }
                """, "med");
    }

    @Test
    public void citiesOptionalMissingElevation_percentile() {
        assertUnboundAggregate("cities.ttl", DBPEDIA + """
                SELECT (stat:approx_percentile(?elevation, 0.5) AS ?p)
                WHERE {
                    ?city a dbo:City .
                    OPTIONAL { ?city dbo:elevation ?elevation }
                }
                """, "p");
    }

    @Test
    public void pairsOptionalEnglish_percentile() {
        assertUnboundAggregate("custom-data/pairs.ttl", PREFIX + """
                SELECT (stat:approx_percentile(?english, 0.5) AS ?p)
                WHERE {
                    ?student a ex:Student .
                    OPTIONAL { ?student ex:english ?english }
                }
                """, "p");
    }

    @Test
    public void pairsOptionalEnglish_approxMedian() {
        assertUnboundAggregate("custom-data/pairs.ttl", PREFIX + """
                SELECT (stat:approx_median(?english) AS ?med)
                WHERE {
                    ?student a ex:Student .
                    OPTIONAL { ?student ex:english ?english }
                }
                """, "med");
    }

    // --- tiny: healthy controls then edge ---

    @Test
    public void tinySingle_percentile() {
        assertEquals(3.0, query1Group1Var("custom-data/tiny.ttl", PREFIX + """
                SELECT (stat:approx_percentile(?x, 0.5) AS ?p)
                WHERE {
                    ?s ex:case "single" ; ex:x ?x .
                }
                """, "p").doubleValue(), 1e-9);
    }

    @Test
    public void tinyIdentical_percentile() {
        assertEquals(5.0, query1Group1Var("custom-data/tiny.ttl", PREFIX + """
                SELECT (stat:approx_percentile(?x, 0.5) AS ?p)
                WHERE {
                    ?s ex:case "identical" ; ex:x ?x .
                }
                """, "p").doubleValue(), 1e-6);
    }

    @Test
    public void tinyEmpty_percentile() {
        // Kari 81550f1: empty input leaves percentile unset → unbound (was NPE)
        assertUnboundAggregate("custom-data/tiny.ttl", PREFIX + """
                SELECT (stat:approx_percentile(?x, 0.5) AS ?p)
                WHERE {
                    VALUES ?s { ex:empty2 ex:empty3 }
                    ?s ex:x ?x .
                }
                """, "p");
    }

    // --- dirty: healthy control then edges ---

    @Test
    public void dirtyDuplicateValues_percentile() {
        // External (numpy median of [1,1,2]): 1.0
        assertEquals(1.0, query1Group1Var("custom-data/dirty.ttl", PREFIX + """
                SELECT (stat:approx_percentile(?val, 0.5) AS ?p)
                WHERE {
                    ?s ex:case "dup" ; ex:val ?val .
                }
                """, "p").doubleValue(), 1e-6);
    }

    @Test
    public void dirtyStringNumber_percentile() {
        assertUnboundAggregate("custom-data/dirty.ttl", PREFIX + """
                SELECT (stat:approx_percentile(?val, 0.5) AS ?p)
                WHERE {
                    ?s ex:case "stringNum" ; ex:val ?val .
                }
                """, "p");
    }

    @Test
    public void dirtyPercentileOutOfRange() {
        // External: undefined for percentile outside [0,1]
        assertUnboundAggregate("custom-data/dirty.ttl", PREFIX + """
                SELECT (stat:approx_percentile(?val, 1.5) AS ?p)
                WHERE {
                    ?s ex:case "clean" ; ex:val ?val .
                }
                """, "p");
    }
}
