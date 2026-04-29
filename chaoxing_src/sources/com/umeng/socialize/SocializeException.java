package com.umeng.socialize;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class SocializeException extends RuntimeException {

    /* renamed from: b */
    private static final long f120505b = 1;

    /* renamed from: a */
    protected int f120506a;

    /* renamed from: c */
    private String f120507c;

    public SocializeException(int i11, String str) {
        super(str);
        this.f120506a = i11;
        this.f120507c = str;
    }

    public int getErrorCode() {
        return this.f120506a;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f120507c;
    }

    public SocializeException(String str, Throwable th2) {
        super(str, th2);
        this.f120506a = 5000;
        this.f120507c = str;
    }

    public SocializeException(String str) {
        super(str);
        this.f120506a = 5000;
        this.f120507c = str;
    }
}
