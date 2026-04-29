package p667iz;

import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import java.util.concurrent.atomic.AtomicLong;
import p559ez.C32918c;
import p667iz.C34996e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: iz.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C34992a implements InterfaceC34995d, C34996e.b<b> {

    /* renamed from: a */
    public final C34996e<b> f132408a;

    /* renamed from: b */
    public a f132409b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: iz.a$a */
    public interface a {
        /* renamed from: a */
        void mo85607a(@NonNull C28854g c28854g, @NonNull EndCause endCause, @Nullable Exception exc, @NonNull b bVar);

        /* renamed from: b */
        void mo85608b(@NonNull C28854g c28854g, @IntRange(from = 0) int i11, @IntRange(from = 0) long j11, @IntRange(from = 0) long j12);

        /* renamed from: c */
        void mo85609c(@NonNull C28854g c28854g, @NonNull ResumeFailedCause resumeFailedCause);

        /* renamed from: e */
        void mo85610e(@NonNull C28854g c28854g, @NonNull b bVar);

        /* renamed from: f */
        void mo85611f(@NonNull C28854g c28854g, @IntRange(from = 0) long j11, @IntRange(from = 0) long j12);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: iz.a$b */
    public static class b implements C34996e.a {

        /* renamed from: a */
        public final int f132410a;

        /* renamed from: b */
        public Boolean f132411b;

        /* renamed from: c */
        public Boolean f132412c;

        /* renamed from: d */
        public volatile Boolean f132413d;

        /* renamed from: e */
        public int f132414e;

        /* renamed from: f */
        public long f132415f;

        /* renamed from: g */
        public final AtomicLong f132416g = new AtomicLong();

        /* renamed from: b */
        public long m138965b() {
            return this.f132415f;
        }

        @Override // p667iz.C34996e.a
        public int getId() {
            return this.f132410a;
        }

        public b(int i11) {
            this.f132410a = i11;
        }

        @Override // p667iz.C34996e.a
        /* renamed from: a */
        public void mo138964a(@NonNull C32918c c32918c) {
            boolean z11;
            this.f132414e = c32918c.m133876f();
            this.f132415f = c32918c.m133882l();
            this.f132416g.set(c32918c.m133883m());
            if (this.f132411b == null) {
                this.f132411b = Boolean.FALSE;
            }
            if (this.f132412c == null) {
                if (this.f132416g.get() > 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                this.f132412c = Boolean.valueOf(z11);
            }
            if (this.f132413d == null) {
                this.f132413d = Boolean.TRUE;
            }
        }
    }

    public C34992a() {
        this.f132408a = new C34996e<>(this);
    }

    /* renamed from: a */
    public void m138956a(C28854g c28854g) {
        b bVar = (b) this.f132408a.m138987b(c28854g, c28854g.m115302x());
        if (bVar == null) {
            return;
        }
        if (bVar.f132412c.booleanValue() && bVar.f132413d.booleanValue()) {
            bVar.f132413d = Boolean.FALSE;
        }
        a aVar = this.f132409b;
        if (aVar != null) {
            aVar.mo85608b(c28854g, bVar.f132414e, bVar.f132416g.get(), bVar.f132415f);
        }
    }

    @Override // p667iz.C34996e.b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public b mo136598c(int i11) {
        return new b(i11);
    }

    @Override // p667iz.InterfaceC34995d
    /* renamed from: d */
    public void mo136588d(boolean z11) {
        this.f132408a.mo136588d(z11);
    }

    /* renamed from: e */
    public void m138958e(C28854g c28854g, @NonNull C32918c c32918c, ResumeFailedCause resumeFailedCause) {
        a aVar;
        b bVar = (b) this.f132408a.m138987b(c28854g, c32918c);
        if (bVar == null) {
            return;
        }
        bVar.mo138964a(c32918c);
        if (bVar.f132411b.booleanValue() && (aVar = this.f132409b) != null) {
            aVar.mo85609c(c28854g, resumeFailedCause);
        }
        Boolean bool = Boolean.TRUE;
        bVar.f132411b = bool;
        bVar.f132412c = Boolean.FALSE;
        bVar.f132413d = bool;
    }

    /* renamed from: f */
    public void m138959f(C28854g c28854g, @NonNull C32918c c32918c) {
        b bVar = (b) this.f132408a.m138987b(c28854g, c32918c);
        if (bVar == null) {
            return;
        }
        bVar.mo138964a(c32918c);
        Boolean bool = Boolean.TRUE;
        bVar.f132411b = bool;
        bVar.f132412c = bool;
        bVar.f132413d = bool;
    }

    /* renamed from: g */
    public void m138960g(C28854g c28854g, long j11) {
        b bVar = (b) this.f132408a.m138987b(c28854g, c28854g.m115302x());
        if (bVar == null) {
            return;
        }
        bVar.f132416g.addAndGet(j11);
        a aVar = this.f132409b;
        if (aVar != null) {
            aVar.mo85611f(c28854g, bVar.f132416g.get(), bVar.f132415f);
        }
    }

    /* renamed from: h */
    public void m138961h(@NonNull a aVar) {
        this.f132409b = aVar;
    }

    /* renamed from: i */
    public void m138962i(C28854g c28854g, EndCause endCause, @Nullable Exception exc) {
        b bVar = (b) this.f132408a.m138988c(c28854g, c28854g.m115302x());
        a aVar = this.f132409b;
        if (aVar != null) {
            aVar.mo85607a(c28854g, endCause, exc, bVar);
        }
    }

    /* renamed from: j */
    public void m138963j(C28854g c28854g) {
        b bVar = (b) this.f132408a.m138986a(c28854g, null);
        a aVar = this.f132409b;
        if (aVar != null) {
            aVar.mo85610e(c28854g, bVar);
        }
    }

    @Override // p667iz.InterfaceC34995d
    /* renamed from: k */
    public boolean mo136589k() {
        return this.f132408a.mo136589k();
    }

    @Override // p667iz.InterfaceC34995d
    /* renamed from: m */
    public void mo136590m(boolean z11) {
        this.f132408a.mo136590m(z11);
    }

    public C34992a(C34996e<b> c34996e) {
        this.f132408a = c34996e;
    }
}
