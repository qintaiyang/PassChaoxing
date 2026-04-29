package p1103xy;

import androidx.annotation.NonNull;
import com.liulishuo.okdownload.C28854g;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xy.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C41496a {

    /* renamed from: a */
    @NonNull
    public final AtomicInteger f150826a = new AtomicInteger(0);

    /* renamed from: b */
    public final int f150827b;

    /* renamed from: a */
    public boolean m167908a() {
        return this.f150826a.get() < this.f150827b;
    }

    /* renamed from: b */
    public void m167909b(@NonNull C28854g c28854g) {
        if (this.f150826a.incrementAndGet() > this.f150827b) {
            throw new RuntimeException("retry has exceeded limit");
        }
        c28854g.m115295p(c28854g.m115304z());
    }

    /* renamed from: c */
    public int m167910c() {
        return this.f150826a.get();
    }

    public C41496a(int i11) {
        this.f150827b = i11;
    }
}
