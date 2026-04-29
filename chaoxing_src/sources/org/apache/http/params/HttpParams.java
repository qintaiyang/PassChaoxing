package org.apache.http.params;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface HttpParams {
    HttpParams copy();

    boolean getBooleanParameter(String str, boolean z11);

    double getDoubleParameter(String str, double d11);

    int getIntParameter(String str, int i11);

    long getLongParameter(String str, long j11);

    Object getParameter(String str);

    boolean isParameterFalse(String str);

    boolean isParameterTrue(String str);

    boolean removeParameter(String str);

    HttpParams setBooleanParameter(String str, boolean z11);

    HttpParams setDoubleParameter(String str, double d11);

    HttpParams setIntParameter(String str, int i11);

    HttpParams setLongParameter(String str, long j11);

    HttpParams setParameter(String str, Object obj);
}
