package p667iz;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.core.cause.EndCause;
import p559ez.C32916a;
import p559ez.C32918c;
import p667iz.C34993b.c;
import p667iz.C34996e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: iz.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C34993b<T extends c> implements InterfaceC34995d {

    /* renamed from: a */
    public b f132417a;

    /* renamed from: b */
    public a f132418b;

    /* renamed from: c */
    public final C34996e<T> f132419c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: iz.b$a */
    public interface a {
        /* renamed from: a */
        boolean mo138973a(C28854g c28854g, @NonNull C32918c c32918c, boolean z11, @NonNull c cVar);

        /* renamed from: b */
        boolean mo138974b(C28854g c28854g, EndCause endCause, @Nullable Exception exc, @NonNull c cVar);

        /* renamed from: d */
        boolean mo138975d(@NonNull C28854g c28854g, int i11, long j11, @NonNull c cVar);

        /* renamed from: e */
        boolean mo138976e(C28854g c28854g, int i11, c cVar);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: iz.b$b */
    public interface b {
        /* renamed from: a */
        void mo136599a(C28854g c28854g, EndCause endCause, @Nullable Exception exc, @NonNull c cVar);

        /* renamed from: b */
        void mo136600b(C28854g c28854g, @NonNull C32918c c32918c, boolean z11, @NonNull c cVar);

        /* renamed from: e */
        void mo136601e(C28854g c28854g, int i11, C32916a c32916a);

        /* renamed from: h */
        void mo136602h(C28854g c28854g, int i11, long j11);

        /* renamed from: i */
        void mo136603i(C28854g c28854g, long j11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: iz.b$c */
    public static class c implements C34996e.a {

        /* renamed from: a */
        public final int f132420a;

        /* renamed from: b */
        public C32918c f132421b;

        /* renamed from: c */
        public long f132422c;

        /* renamed from: d */
        public SparseArray<Long> f132423d;

        @Override // p667iz.C34996e.a
        /* renamed from: a */
        public void mo138964a(@NonNull C32918c c32918c) {
            this.f132421b = c32918c;
            this.f132422c = c32918c.m133883m();
            SparseArray<Long> sparseArray = new SparseArray<>();
            int iM133876f = c32918c.m133876f();
            for (int i11 = 0; i11 < iM133876f; i11++) {
                sparseArray.put(i11, Long.valueOf(c32918c.m133875e(i11).m133860c()));
            }
            this.f132423d = sparseArray;
        }

        /* renamed from: b */
        public SparseArray<Long> m138977b() {
            return this.f132423d.clone();
        }

        /* renamed from: c */
        public long m138978c(int i11) {
            return this.f132423d.get(i11).longValue();
        }

        /* renamed from: d */
        public SparseArray<Long> m138979d() {
            return this.f132423d;
        }

        /* renamed from: e */
        public long m138980e() {
            return this.f132422c;
        }

        /* renamed from: f */
        public C32918c m138981f() {
            return this.f132421b;
        }

        @Override // p667iz.C34996e.a
        public int getId() {
            return this.f132420a;
        }

        public c(int i11) {
            this.f132420a = i11;
        }
    }

    public C34993b(C34996e<T> c34996e) {
        this.f132419c = c34996e;
    }

    /* renamed from: h */
    public synchronized void m138972h(C28854g c28854g, EndCause endCause, @Nullable Exception exc) {
        c cVar = (c) this.f132419c.m138988c(c28854g, c28854g.m115302x());
        a aVar = this.f132418b;
        if (aVar == null || !aVar.mo138974b(c28854g, endCause, exc, cVar)) {
            b bVar = this.f132417a;
            if (bVar != null) {
                bVar.mo136599a(c28854g, endCause, exc, cVar);
            }
        }
    }

    /* renamed from: a */
    public void m138966a(C28854g c28854g, int i11) {
        b bVar;
        c cVar = (c) this.f132419c.m138987b(c28854g, c28854g.m115302x());
        if (cVar == null) {
            return;
        }
        a aVar = this.f132418b;
        if ((aVar == null || !aVar.mo138976e(c28854g, i11, cVar)) && (bVar = this.f132417a) != null) {
            bVar.mo136601e(c28854g, i11, cVar.f132421b.m133875e(i11));
        }
    }

    /* renamed from: b */
    public void m138967b(C28854g c28854g, int i11, long j11) {
        b bVar;
        c cVar = (c) this.f132419c.m138987b(c28854g, c28854g.m115302x());
        if (cVar == null) {
            return;
        }
        long jLongValue = cVar.f132423d.get(i11).longValue() + j11;
        cVar.f132423d.put(i11, Long.valueOf(jLongValue));
        cVar.f132422c += j11;
        a aVar = this.f132418b;
        if ((aVar == null || !aVar.mo138975d(c28854g, i11, j11, cVar)) && (bVar = this.f132417a) != null) {
            bVar.mo136602h(c28854g, i11, jLongValue);
            this.f132417a.mo136603i(c28854g, cVar.f132422c);
        }
    }

    /* renamed from: c */
    public a m138968c() {
        return this.f132418b;
    }

    @Override // p667iz.InterfaceC34995d
    /* renamed from: d */
    public void mo136588d(boolean z11) {
        this.f132419c.mo136588d(z11);
    }

    /* renamed from: e */
    public void m138969e(C28854g c28854g, C32918c c32918c, boolean z11) {
        b bVar;
        c cVar = (c) this.f132419c.m138986a(c28854g, c32918c);
        a aVar = this.f132418b;
        if ((aVar == null || !aVar.mo138973a(c28854g, c32918c, z11, cVar)) && (bVar = this.f132417a) != null) {
            bVar.mo136600b(c28854g, c32918c, z11, cVar);
        }
    }

    /* renamed from: f */
    public void m138970f(@NonNull a aVar) {
        this.f132418b = aVar;
    }

    /* renamed from: g */
    public void m138971g(@NonNull b bVar) {
        this.f132417a = bVar;
    }

    @Override // p667iz.InterfaceC34995d
    /* renamed from: k */
    public boolean mo136589k() {
        return this.f132419c.mo136589k();
    }

    @Override // p667iz.InterfaceC34995d
    /* renamed from: m */
    public void mo136590m(boolean z11) {
        this.f132419c.mo136590m(z11);
    }

    public C34993b(C34996e.b<T> bVar) {
        this.f132419c = new C34996e<>(bVar);
    }
}
