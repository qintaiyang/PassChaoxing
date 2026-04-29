package com.huawei.hms.scankit.p319p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27573a extends Exception {

    /* renamed from: a */
    protected static final boolean f103851a;

    /* renamed from: b */
    protected static final StackTraceElement[] f103852b;

    /* renamed from: c */
    private static final C27573a f103853c;

    private C27573a() {
    }

    /* renamed from: a */
    public static C27573a m110993a() {
        return f103851a ? new C27573a() : f103853c;
    }

    static {
        f103851a = System.getProperty("surefire.test.class.path") != null;
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[0];
        f103852b = stackTraceElementArr;
        C27573a c27573a = new C27573a();
        f103853c = c27573a;
        c27573a.setStackTrace(stackTraceElementArr);
    }

    private C27573a(String str) {
        super(str);
    }

    /* renamed from: a */
    public static C27573a m110994a(String str) {
        return new C27573a(str);
    }
}
