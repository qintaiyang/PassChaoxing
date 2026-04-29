package com.networkbench.agent.impl.session;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class SessionMetrics {
    public static SessionMetrics sessionMetrics = new SessionMetrics();
    private Map<String, ISpan> metrics = new ConcurrentHashMap();

    public void addMetric(ISpan iSpan) {
        this.metrics.put(iSpan.getSpanId(), iSpan);
    }

    public void removeMetric(String str) {
        this.metrics.remove(str);
    }

    public ISpan retriveSpan(String str) {
        return !this.metrics.containsKey(str) ? new NullSpan() : this.metrics.get(str);
    }
}
