package org.example.data.models;

import java.util.Set;

public enum Network {
    MTN(Set.of("0803","0806","0703","0706","0813","0816","0810","0814","0903","0906")),

    GLO(Set.of("0805","0807","0705","0811","0815","0905")),

    AIRTEL(Set.of("0802","0808","0701","0708","0812","0901","0902","0904","0907")),

    ETISALAT(Set.of("0809","0817","0818","0908","0909"));

    private final Set<String> prefixes;

    Network(Set<String> prefixes) {
        this.prefixes = prefixes;
    }
    public Set<String> getPrefixes() {
        return prefixes;
    }

}
