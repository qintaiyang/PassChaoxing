package p064cb;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: cb.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C3170a {

    /* renamed from: a */
    public static final int f3816a = 1;

    /* renamed from: b */
    public static final int f3817b = 2;

    /* renamed from: c */
    public static final int f3818c = 3;

    /* renamed from: d */
    public static int f3819d = 1;

    /* renamed from: e */
    public static List<String> f3820e = new ArrayList();

    /* renamed from: f */
    public static C3170a f3821f = new C3170a();

    /* renamed from: c */
    public static C3170a m5386c() {
        return f3821f;
    }

    /* renamed from: b */
    public void m5388b(String id2) {
        f3820e.remove(id2);
    }

    /* renamed from: d */
    public boolean m5389d(String item) {
        return f3820e.contains(item);
    }

    /* renamed from: a */
    public void m5387a(String id2) {
        if (!m5389d(id2)) {
            f3820e.add(id2);
        }
    }
}
