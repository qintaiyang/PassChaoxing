package p848p2;

import com.alipay.sdk.widget.C4505e;
import java.util.Iterator;
import java.util.Stack;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p2.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C38873c {

    /* renamed from: a */
    public Stack<C4505e> f141752a = new Stack<>();

    /* renamed from: b */
    public void m158717b(C4505e c4505e) {
        this.f141752a.push(c4505e);
    }

    /* renamed from: c */
    public boolean m158718c() {
        return this.f141752a.isEmpty();
    }

    /* renamed from: d */
    public C4505e m158719d() {
        return this.f141752a.pop();
    }

    /* renamed from: a */
    public void m158716a() {
        if (m158718c()) {
            return;
        }
        Iterator<C4505e> it = this.f141752a.iterator();
        while (it.hasNext()) {
            it.next().m12071c();
        }
        this.f141752a.clear();
    }
}
