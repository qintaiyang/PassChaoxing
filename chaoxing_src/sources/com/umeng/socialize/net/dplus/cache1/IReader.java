package com.umeng.socialize.net.dplus.cache1;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class IReader<T> {

    /* renamed from: a */
    private String f120827a;
    public T result;

    public static double formatSize(long j11) {
        return (j11 / 1024.0d) / 1024.0d;
    }

    public abstract void create(String str);

    public String getLogFileName() {
        return this.f120827a;
    }

    public IReader(String str) {
        this.f120827a = str;
    }
}
