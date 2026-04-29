package p004a3;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedList;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a3.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0063f {

    /* renamed from: a */
    public final String f209a;

    /* renamed from: b */
    public final C0063f f210b;

    /* renamed from: c */
    public final String f211c;

    /* renamed from: d */
    public final C0063f[] f212d;

    /* renamed from: e */
    public final C0062e[] f213e;

    public C0063f(Throwable th2) {
        this(th2, Collections.newSetFromMap(new IdentityHashMap()));
    }

    public C0063f(Throwable th2, Set<Throwable> set) {
        set.add(th2);
        this.f209a = th2.getMessage();
        if (th2.getCause() == null || set.contains(th2.getCause())) {
            this.f210b = null;
        } else {
            this.f210b = new C0063f(th2.getCause(), set);
        }
        this.f211c = th2.getClass().getName();
        Throwable[] suppressed = th2.getSuppressed();
        LinkedList linkedList = new LinkedList();
        int length = suppressed.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (!set.contains(suppressed[i11])) {
                linkedList.add(new C0063f(suppressed[i11], set));
            }
        }
        this.f212d = (C0063f[]) linkedList.toArray(new C0063f[0]);
        StackTraceElement[] stackTrace = th2.getStackTrace();
        this.f213e = new C0062e[stackTrace.length];
        int length2 = stackTrace.length;
        for (int i12 = 0; i12 < length2; i12++) {
            this.f213e[i12] = new C0062e(stackTrace[i12]);
        }
    }

    /* renamed from: a */
    public C0063f m241a() {
        return this.f210b;
    }

    /* renamed from: b */
    public String m242b() {
        return this.f211c;
    }

    /* renamed from: c */
    public String m243c() {
        return this.f209a;
    }

    /* renamed from: d */
    public C0062e[] m244d() {
        return this.f213e;
    }

    /* renamed from: e */
    public C0063f[] m245e() {
        return this.f212d;
    }

    public C0063f(String str, C0063f c0063f, String str2, C0063f[] c0063fArr, C0062e[] c0062eArr) {
        this.f209a = str;
        this.f210b = c0063f;
        this.f211c = str2;
        this.f212d = c0063fArr;
        this.f213e = c0062eArr;
    }
}
