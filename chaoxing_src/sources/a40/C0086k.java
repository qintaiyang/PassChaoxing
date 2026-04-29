package a40;

import a40.AbstractC0083h;
import a40.InterfaceC0081f;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.noties.markwon.InterfaceC34313m;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a40.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0086k extends AbstractC0085j {

    /* renamed from: a */
    public final boolean f277a;

    /* renamed from: b */
    public final Map<String, AbstractC0088m> f278b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: a40.k$a */
    public class a implements AbstractC0083h.a<InterfaceC0081f.b> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC34313m f279a;

        public a(InterfaceC34313m interfaceC34313m) {
            this.f279a = interfaceC34313m;
        }

        @Override // a40.AbstractC0083h.a
        /* renamed from: a */
        public void mo315a(@NonNull List<InterfaceC0081f.b> list) {
            AbstractC0088m abstractC0088mMo335b;
            for (InterfaceC0081f.b bVar : list) {
                if (bVar.isClosed() && (abstractC0088mMo335b = C0086k.this.mo335b(bVar.name())) != null) {
                    abstractC0088mMo335b.mo345a(this.f279a, C0086k.this, bVar);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: a40.k$b */
    public class b implements AbstractC0083h.a<InterfaceC0081f.a> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC34313m f281a;

        public b(InterfaceC34313m interfaceC34313m) {
            this.f281a = interfaceC34313m;
        }

        @Override // a40.AbstractC0083h.a
        /* renamed from: a */
        public void mo315a(@NonNull List<InterfaceC0081f.a> list) {
            for (InterfaceC0081f.a aVar : list) {
                if (aVar.isClosed()) {
                    AbstractC0088m abstractC0088mMo335b = C0086k.this.mo335b(aVar.name());
                    if (abstractC0088mMo335b != null) {
                        abstractC0088mMo335b.mo345a(this.f281a, C0086k.this, aVar);
                    } else {
                        mo315a(aVar.mo305b());
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: a40.k$c */
    public static class c {

        /* renamed from: a */
        public final Map<String, AbstractC0088m> f283a = new HashMap(2);

        /* renamed from: b */
        public boolean f284b;

        /* renamed from: c */
        public boolean f285c;

        /* renamed from: d */
        public boolean f286d;

        /* renamed from: e */
        public final void m340e() {
            if (this.f286d) {
                throw new IllegalStateException("Builder has been already built");
            }
        }

        /* renamed from: g */
        public boolean m342g() {
            return this.f285c;
        }

        /* renamed from: a */
        public void m336a(@NonNull AbstractC0088m abstractC0088m) {
            for (String str : abstractC0088m.mo346b()) {
                if (!this.f283a.containsKey(str)) {
                    this.f283a.put(str, abstractC0088m);
                }
            }
        }

        /* renamed from: b */
        public void m337b(@NonNull AbstractC0088m abstractC0088m) {
            m340e();
            Iterator<String> it = abstractC0088m.mo346b().iterator();
            while (it.hasNext()) {
                this.f283a.put(it.next(), abstractC0088m);
            }
        }

        /* renamed from: c */
        public void m338c(boolean z11) {
            m340e();
            this.f284b = z11;
        }

        @NonNull
        /* renamed from: d */
        public AbstractC0085j m339d() {
            m340e();
            this.f286d = true;
            if (this.f283a.size() > 0) {
                return new C0086k(this.f284b, Collections.unmodifiableMap(this.f283a));
            }
            return new C0087l();
        }

        /* renamed from: f */
        public void m341f(boolean z11) {
            m340e();
            this.f285c = z11;
        }

        @Nullable
        /* renamed from: h */
        public AbstractC0088m m343h(@NonNull String str) {
            m340e();
            return this.f283a.get(str);
        }
    }

    @Override // a40.AbstractC0085j
    /* renamed from: a */
    public void mo334a(@NonNull InterfaceC34313m interfaceC34313m, @NonNull AbstractC0083h abstractC0083h) {
        int length = !this.f277a ? -1 : interfaceC34313m.length();
        abstractC0083h.mo312b(length, new a(interfaceC34313m));
        abstractC0083h.mo311a(length, new b(interfaceC34313m));
        abstractC0083h.mo314d();
    }

    @Override // a40.AbstractC0085j
    @Nullable
    /* renamed from: b */
    public AbstractC0088m mo335b(@NonNull String str) {
        return this.f278b.get(str);
    }

    public C0086k(boolean z11, @NonNull Map<String, AbstractC0088m> map) {
        this.f277a = z11;
        this.f278b = map;
    }
}
