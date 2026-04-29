package p849p3;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.Queue;
import p058c4.C3111i;
import p058c4.C3116n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p3.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C38889m<A, B> {

    /* renamed from: b */
    public static final int f141834b = 250;

    /* renamed from: a */
    public final C3111i<b<A>, B> f141835a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.m$a */
    public class a extends C3111i<b<A>, B> {
        public a(long j11) {
            super(j11);
        }

        @Override // p058c4.C3111i
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public void mo5071m(@NonNull b<A> bVar, @Nullable B b11) {
            bVar.m158807c();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: p3.m$b */
    public static final class b<A> {

        /* renamed from: d */
        public static final Queue<b<?>> f141837d = C3116n.m5089f(0);

        /* renamed from: a */
        public int f141838a;

        /* renamed from: b */
        public int f141839b;

        /* renamed from: c */
        public A f141840c;

        /* renamed from: a */
        public static <A> b<A> m158805a(A a11, int i11, int i12) {
            b<A> bVar;
            Queue<b<?>> queue = f141837d;
            synchronized (queue) {
                bVar = (b) queue.poll();
            }
            if (bVar == null) {
                bVar = new b<>();
            }
            bVar.m158806b(a11, i11, i12);
            return bVar;
        }

        /* renamed from: b */
        public final void m158806b(A a11, int i11, int i12) {
            this.f141840c = a11;
            this.f141839b = i11;
            this.f141838a = i12;
        }

        /* renamed from: c */
        public void m158807c() {
            Queue<b<?>> queue = f141837d;
            synchronized (queue) {
                queue.offer(this);
            }
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f141839b == bVar.f141839b && this.f141838a == bVar.f141838a && this.f141840c.equals(bVar.f141840c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((this.f141838a * 31) + this.f141839b) * 31) + this.f141840c.hashCode();
        }
    }

    public C38889m() {
        this(250L);
    }

    public C38889m(long j11) {
        this.f141835a = new a(j11);
    }

    /* renamed from: a */
    public void m158801a() {
        this.f141835a.m5063b();
    }

    @Nullable
    /* renamed from: b */
    public B m158802b(A a11, int i11, int i12) {
        b<A> bVarM158805a = b.m158805a(a11, i11, i12);
        B bM5068j = this.f141835a.m5068j(bVarM158805a);
        bVarM158805a.m158807c();
        return bM5068j;
    }

    /* renamed from: c */
    public void m158803c(A a11, int i11, int i12, B b11) {
        this.f141835a.m5072n(b.m158805a(a11, i11, i12), b11);
    }
}
