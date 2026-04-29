package okio;

import java.util.Arrays;
import kotlin.collections.C35407q;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSegment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Segment.kt\nokio/Segment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,187:1\n1#2:188\n*E\n"})
/* renamed from: okio.c1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38186c1 {

    /* renamed from: h */
    @NotNull
    public static final a f140974h = new a(null);

    /* renamed from: i */
    public static final int f140975i = 8192;

    /* renamed from: j */
    public static final int f140976j = 1024;

    /* renamed from: a */
    @InterfaceC38922g
    @NotNull
    public final byte[] f140977a;

    /* renamed from: b */
    @InterfaceC38922g
    public int f140978b;

    /* renamed from: c */
    @InterfaceC38922g
    public int f140979c;

    /* renamed from: d */
    @InterfaceC38922g
    public boolean f140980d;

    /* renamed from: e */
    @InterfaceC38922g
    public boolean f140981e;

    /* renamed from: f */
    @InterfaceC38922g
    @Nullable
    public C38186c1 f140982f;

    /* renamed from: g */
    @InterfaceC38922g
    @Nullable
    public C38186c1 f140983g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: okio.c1$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C38186c1() {
        this.f140977a = new byte[8192];
        this.f140981e = true;
        this.f140980d = false;
    }

    @NotNull
    /* renamed from: d */
    public final C38186c1 m157268d() {
        this.f140980d = true;
        return new C38186c1(this.f140977a, this.f140978b, this.f140979c, true, false);
    }

    /* renamed from: a */
    public final void m157265a() {
        int i11;
        C38186c1 c38186c1 = this.f140983g;
        if (c38186c1 == this) {
            throw new IllegalStateException("cannot compact");
        }
        C35645f0.m144273m(c38186c1);
        if (c38186c1.f140981e) {
            int i12 = this.f140979c - this.f140978b;
            C38186c1 c38186c12 = this.f140983g;
            C35645f0.m144273m(c38186c12);
            int i13 = 8192 - c38186c12.f140979c;
            C38186c1 c38186c13 = this.f140983g;
            C35645f0.m144273m(c38186c13);
            if (c38186c13.f140980d) {
                i11 = 0;
            } else {
                C38186c1 c38186c14 = this.f140983g;
                C35645f0.m144273m(c38186c14);
                i11 = c38186c14.f140978b;
            }
            if (i12 > i13 + i11) {
                return;
            }
            C38186c1 c38186c15 = this.f140983g;
            C35645f0.m144273m(c38186c15);
            m157271g(c38186c15, i12);
            m157266b();
            C38189d1.m157280d(this);
        }
    }

    @Nullable
    /* renamed from: b */
    public final C38186c1 m157266b() {
        C38186c1 c38186c1 = this.f140982f;
        if (c38186c1 == this) {
            c38186c1 = null;
        }
        C38186c1 c38186c12 = this.f140983g;
        C35645f0.m144273m(c38186c12);
        c38186c12.f140982f = this.f140982f;
        C38186c1 c38186c13 = this.f140982f;
        C35645f0.m144273m(c38186c13);
        c38186c13.f140983g = this.f140983g;
        this.f140982f = null;
        this.f140983g = null;
        return c38186c1;
    }

    @NotNull
    /* renamed from: c */
    public final C38186c1 m157267c(@NotNull C38186c1 segment) {
        C35645f0.m144276p(segment, "segment");
        segment.f140983g = this;
        segment.f140982f = this.f140982f;
        C38186c1 c38186c1 = this.f140982f;
        C35645f0.m144273m(c38186c1);
        c38186c1.f140983g = segment;
        this.f140982f = segment;
        return segment;
    }

    @NotNull
    /* renamed from: e */
    public final C38186c1 m157269e(int i11) {
        C38186c1 c38186c1M157281e;
        if (i11 <= 0 || i11 > this.f140979c - this.f140978b) {
            throw new IllegalArgumentException("byteCount out of range");
        }
        if (i11 >= 1024) {
            c38186c1M157281e = m157268d();
        } else {
            c38186c1M157281e = C38189d1.m157281e();
            byte[] bArr = this.f140977a;
            byte[] bArr2 = c38186c1M157281e.f140977a;
            int i12 = this.f140978b;
            C35407q.m142852E0(bArr, bArr2, 0, i12, i12 + i11, 2, null);
        }
        c38186c1M157281e.f140979c = c38186c1M157281e.f140978b + i11;
        this.f140978b += i11;
        C38186c1 c38186c1 = this.f140983g;
        C35645f0.m144273m(c38186c1);
        c38186c1.m157267c(c38186c1M157281e);
        return c38186c1M157281e;
    }

    @NotNull
    /* renamed from: f */
    public final C38186c1 m157270f() {
        byte[] bArr = this.f140977a;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        C35645f0.m144275o(bArrCopyOf, "copyOf(this, size)");
        return new C38186c1(bArrCopyOf, this.f140978b, this.f140979c, false, true);
    }

    /* renamed from: g */
    public final void m157271g(@NotNull C38186c1 sink, int i11) {
        C35645f0.m144276p(sink, "sink");
        if (!sink.f140981e) {
            throw new IllegalStateException("only owner can write");
        }
        int i12 = sink.f140979c;
        if (i12 + i11 > 8192) {
            if (sink.f140980d) {
                throw new IllegalArgumentException();
            }
            int i13 = sink.f140978b;
            if ((i12 + i11) - i13 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = sink.f140977a;
            C35407q.m142852E0(bArr, bArr, 0, i13, i12, 2, null);
            sink.f140979c -= sink.f140978b;
            sink.f140978b = 0;
        }
        byte[] bArr2 = this.f140977a;
        byte[] bArr3 = sink.f140977a;
        int i14 = sink.f140979c;
        int i15 = this.f140978b;
        C35407q.m143091v0(bArr2, bArr3, i14, i15, i15 + i11);
        sink.f140979c += i11;
        this.f140978b += i11;
    }

    public C38186c1(@NotNull byte[] data, int i11, int i12, boolean z11, boolean z12) {
        C35645f0.m144276p(data, "data");
        this.f140977a = data;
        this.f140978b = i11;
        this.f140979c = i12;
        this.f140980d = z11;
        this.f140981e = z12;
    }
}
