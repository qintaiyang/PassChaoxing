package p310p3;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.Queue;
import p028c4.C2666i;
import p028c4.C2671n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p3.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6598m<A, B> {

    /* renamed from: b */
    public static final int f19934b = 250;

    /* renamed from: a */
    public final C2666i<b<A>, B> f19935a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.m$a */
    public class a extends C2666i<b<A>, B> {
        public a(long j9) {
            super(j9);
        }

        @Override // p028c4.C2666i
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public void mo2140m(@NonNull b<A> bVar, @Nullable B b2) {
            bVar.m21701c();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: p3.m$b */
    public static final class b<A> {

        /* renamed from: d */
        public static final Queue<b<?>> f19937d = C2671n.m2158f(0);

        /* renamed from: a */
        public int f19938a;

        /* renamed from: b */
        public int f19939b;

        /* renamed from: c */
        public A f19940c;

        /* renamed from: a */
        public static <A> b<A> m21699a(A a, int i9, int i10) {
            b<A> bVar;
            Queue<b<?>> queue = f19937d;
            synchronized (queue) {
                bVar = (b) queue.poll();
            }
            if (bVar == null) {
                bVar = new b<>();
            }
            bVar.m21700b(a, i9, i10);
            return bVar;
        }

        /* renamed from: b */
        public final void m21700b(A a, int i9, int i10) {
            this.f19940c = a;
            this.f19939b = i9;
            this.f19938a = i10;
        }

        /* renamed from: c */
        public void m21701c() {
            Queue<b<?>> queue = f19937d;
            synchronized (queue) {
                queue.offer(this);
            }
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f19939b == bVar.f19939b && this.f19938a == bVar.f19938a && this.f19940c.equals(bVar.f19940c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((this.f19938a * 31) + this.f19939b) * 31) + this.f19940c.hashCode();
        }
    }

    public C6598m() {
        this(250L);
    }

    public C6598m(long j9) {
        this.f19935a = new a(j9);
    }

    /* renamed from: a */
    public void m21695a() {
        this.f19935a.m2132b();
    }

    @Nullable
    /* renamed from: b */
    public B m21696b(A a2, int i9, int i10) {
        b<A> bVarM21699a = b.m21699a(a2, i9, i10);
        B bM2137j = this.f19935a.m2137j(bVarM21699a);
        bVarM21699a.m21701c();
        return bM2137j;
    }

    /* renamed from: c */
    public void m21697c(A a2, int i9, int i10, B b2) {
        this.f19935a.m2141n(b.m21699a(a2, i9, i10), b2);
    }
}
