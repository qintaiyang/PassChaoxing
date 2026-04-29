package org.apache.commons.httpclient.params;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface HttpParams {
    boolean getBooleanParameter(String str, boolean z11);

    HttpParams getDefaults();

    double getDoubleParameter(String str, double d11);

    int getIntParameter(String str, int i11);

    long getLongParameter(String str, long j11);

    Object getParameter(String str);

    boolean isParameterFalse(String str);

    boolean isParameterSet(String str);

    boolean isParameterSetLocally(String str);

    boolean isParameterTrue(String str);

    void setBooleanParameter(String str, boolean z11);

    void setDefaults(HttpParams httpParams);

    void setDoubleParameter(String str, double d11);

    void setIntParameter(String str, int i11);

    void setLongParameter(String str, long j11);

    void setParameter(String str, Object obj);
}
