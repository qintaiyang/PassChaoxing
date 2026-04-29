package p667iz;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.C28860m;
import com.liulishuo.okdownload.core.cause.EndCause;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import p559ez.C32916a;
import p559ez.C32918c;
import p667iz.C34993b;
import p667iz.C34996e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressFBWarnings({"BC"})
/* renamed from: iz.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C34994c implements C34993b.a, C34996e.b<b> {

    /* renamed from: a */
    public a f132424a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: iz.c$a */
    public interface a {
        /* renamed from: c */
        void mo39748c(@NonNull C28854g c28854g, @NonNull EndCause endCause, @Nullable Exception exc, @NonNull C28860m c28860m);

        /* renamed from: f */
        void mo39749f(@NonNull C28854g c28854g, @NonNull C32918c c32918c, boolean z11, @NonNull b bVar);

        /* renamed from: g */
        void mo39750g(@NonNull C28854g c28854g, long j11, @NonNull C28860m c28860m);

        /* renamed from: j */
        void mo39751j(@NonNull C28854g c28854g, int i11, C32916a c32916a, @NonNull C28860m c28860m);

        /* renamed from: l */
        void mo39752l(@NonNull C28854g c28854g, int i11, long j11, @NonNull C28860m c28860m);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: iz.c$b */
    public static class b extends C34993b.c {

        /* renamed from: e */
        public C28860m f132425e;

        /* renamed from: f */
        public SparseArray<C28860m> f132426f;

        /* renamed from: g */
        public C28860m m138984g(int i11) {
            return this.f132426f.get(i11);
        }

        /* renamed from: h */
        public C28860m m138985h() {
            return this.f132425e;
        }

        public b(int i11) {
            super(i11);
        }

        @Override // p667iz.C34993b.c, p667iz.C34996e.a
        /* renamed from: a */
        public void mo138964a(@NonNull C32918c c32918c) {
            super.mo138964a(c32918c);
            this.f132425e = new C28860m();
            this.f132426f = new SparseArray<>();
            int iM133876f = c32918c.m133876f();
            for (int i11 = 0; i11 < iM133876f; i11++) {
                this.f132426f.put(i11, new C28860m());
            }
        }
    }

    @Override // p667iz.C34993b.a
    /* renamed from: d */
    public boolean mo138975d(@NonNull C28854g c28854g, int i11, long j11, @NonNull C34993b.c cVar) {
        b bVar = (b) cVar;
        bVar.f132426f.get(i11).m115350b(j11);
        bVar.f132425e.m115350b(j11);
        a aVar = this.f132424a;
        if (aVar == null) {
            return true;
        }
        aVar.mo39752l(c28854g, i11, cVar.f132423d.get(i11).longValue(), bVar.m138984g(i11));
        this.f132424a.mo39750g(c28854g, cVar.f132422c, bVar.f132425e);
        return true;
    }

    @Override // p667iz.C34993b.a
    /* renamed from: e */
    public boolean mo138976e(C28854g c28854g, int i11, C34993b.c cVar) {
        b bVar = (b) cVar;
        bVar.f132426f.get(i11).m115351c();
        a aVar = this.f132424a;
        if (aVar == null) {
            return true;
        }
        aVar.mo39751j(c28854g, i11, cVar.f132421b.m133875e(i11), bVar.m138984g(i11));
        return true;
    }

    @Override // p667iz.C34993b.a
    /* renamed from: a */
    public boolean mo138973a(C28854g c28854g, @NonNull C32918c c32918c, boolean z11, @NonNull C34993b.c cVar) {
        a aVar = this.f132424a;
        if (aVar == null) {
            return true;
        }
        aVar.mo39749f(c28854g, c32918c, z11, (b) cVar);
        return true;
    }

    @Override // p667iz.C34993b.a
    /* renamed from: b */
    public boolean mo138974b(C28854g c28854g, EndCause endCause, @Nullable Exception exc, @NonNull C34993b.c cVar) {
        C28860m c28860m = ((b) cVar).f132425e;
        if (c28860m != null) {
            c28860m.m115351c();
        } else {
            c28860m = new C28860m();
        }
        a aVar = this.f132424a;
        if (aVar == null) {
            return true;
        }
        aVar.mo39748c(c28854g, endCause, exc, c28860m);
        return true;
    }

    @Override // p667iz.C34996e.b
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public b mo136598c(int i11) {
        return new b(i11);
    }

    /* renamed from: g */
    public void m138983g(a aVar) {
        this.f132424a = aVar;
    }
}
