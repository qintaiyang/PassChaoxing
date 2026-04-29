package com.networkbench.agent.impl.session;

import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface ISpan {
    void finish();

    void finish(SpanStatus spanStatus);

    Object getData(String str);

    String getDescription();

    Map getMetric(String str);

    String getName();

    String getOperation();

    ISpan getParentSpan();

    String getSpanId();

    SpanStatus getStatus();

    String getTag(String str);

    Throwable getThrowable();

    String getTraceId();

    ISpan getTransaction();

    boolean isFinished();

    void removeData(String str);

    void removeMetric(String str);

    void removeTag(String str);

    void setData(String str, Object obj);

    void setDescription(String str);

    void setDuration(long j11);

    void setMetric(String str, Number number);

    void setMetric(String str, Number number, String str2);

    void setName(String str);

    void setOperation(String str);

    void setStatus(SpanStatus spanStatus);

    void setStatusCode(String str);

    void setTag(String str, String str2);

    void setThrowable(Throwable th2);

    ISpan startChild(String str, String str2);

    ISpan startChild(String str, String str2, String str3);
}
