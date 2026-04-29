package p309p2;

import com.alipay.sdk.widget.C3979e;
import java.util.Iterator;
import java.util.Stack;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p2.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6585c {

    /* renamed from: a */
    public Stack<C3979e> f19880a = new Stack<>();

    /* renamed from: b */
    public void m21642b(C3979e c3979e) {
        this.f19880a.push(c3979e);
    }

    /* renamed from: c */
    public boolean m21643c() {
        return this.f19880a.isEmpty();
    }

    /* renamed from: d */
    public C3979e m21644d() {
        return this.f19880a.pop();
    }

    /* renamed from: a */
    public void m21641a() {
        if (m21643c()) {
            return;
        }
        Iterator<C3979e> it = this.f19880a.iterator();
        while (it.hasNext()) {
            it.next().m8790c();
        }
        this.f19880a.clear();
    }
}
