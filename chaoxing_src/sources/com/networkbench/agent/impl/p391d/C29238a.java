package com.networkbench.agent.impl.p391d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.d.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29238a {

    /* renamed from: a */
    public static C29238a f110302a = new C29238a(null);

    /* renamed from: b */
    private String f110303b;

    /* renamed from: c */
    private Throwable f110304c;

    /* renamed from: d */
    private Object[] f110305d;

    public C29238a(String str) {
        this(str, null, null);
    }

    /* renamed from: a */
    public static Object[] m117426a(Object[] objArr) {
        if (objArr == null || objArr.length == 0) {
            throw new IllegalStateException("non-sensical empty or null argument array");
        }
        int length = objArr.length - 1;
        Object[] objArr2 = new Object[length];
        System.arraycopy(objArr, 0, objArr2, 0, length);
        return objArr2;
    }

    public C29238a(String str, Object[] objArr, Throwable th2) {
        this.f110303b = str;
        this.f110304c = th2;
        if (th2 == null) {
            this.f110305d = objArr;
        } else {
            this.f110305d = m117426a(objArr);
        }
    }

    /* renamed from: b */
    public Object[] m117428b() {
        return this.f110305d;
    }

    /* renamed from: c */
    public Throwable m117429c() {
        return this.f110304c;
    }

    /* renamed from: a */
    public String m117427a() {
        return this.f110303b;
    }
}
