package org.junit.runner;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class FilterFactoryParams {
    private final String args;
    private final Description topLevelDescription;

    public String getArgs() {
        return this.args;
    }

    public Description getTopLevelDescription() {
        return this.topLevelDescription;
    }

    public FilterFactoryParams(Description description, String str) {
        if (str != null && description != null) {
            this.topLevelDescription = description;
            this.args = str;
            return;
        }
        throw null;
    }
}
