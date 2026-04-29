package p1172zy;

import bz.C3037c;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.StatusUtil;
import uy.C40588c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: zy.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C41998a {

    /* renamed from: a */
    public byte f152635a = 0;

    /* renamed from: b */
    public C28854g f152636b;

    /* renamed from: a */
    public final synchronized byte m170197a(StatusUtil.Status status) {
        return C3037c.m4799b(status);
    }

    /* renamed from: b */
    public synchronized C28854g m170198b() {
        return this.f152636b;
    }

    /* renamed from: c */
    public synchronized byte m170199c() {
        C28854g c28854g = this.f152636b;
        if (c28854g == null) {
            return this.f152635a;
        }
        byte bM170197a = m170197a(StatusUtil.m114979d(c28854g));
        this.f152635a = bM170197a;
        return bM170197a;
    }

    /* renamed from: d */
    public synchronized boolean m170200d() {
        return C40588c.m165163b(m170199c());
    }

    /* renamed from: e */
    public synchronized boolean m170201e() {
        return m170199c() != 0;
    }

    /* renamed from: f */
    public synchronized void m170202f(C28854g c28854g) {
        this.f152636b = c28854g;
    }
}
