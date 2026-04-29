package okio.internal;

import java.io.EOFException;
import java.io.IOException;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import okio.ByteString;
import okio.C38180a1;
import okio.C38204i1;
import okio.C38223l;
import okio.InterfaceC38192e1;
import okio.InterfaceC38198g1;
import okio.InterfaceC38226m;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nRealBufferedSink.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealBufferedSink.kt\nokio/internal/-RealBufferedSink\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 RealBufferedSink.kt\nokio/RealBufferedSink\n*L\n1#1,219:1\n1#2:220\n51#3:221\n51#3:222\n51#3:223\n51#3:224\n51#3:225\n51#3:226\n51#3:227\n51#3:228\n51#3:229\n51#3:230\n51#3:231\n51#3:232\n51#3:233\n51#3:234\n51#3:235\n51#3:236\n51#3:237\n51#3:238\n51#3:239\n51#3:240\n51#3:241\n51#3:242\n51#3:243\n51#3:244\n51#3:245\n51#3:246\n51#3:247\n*S KotlinDebug\n*F\n+ 1 RealBufferedSink.kt\nokio/internal/-RealBufferedSink\n*L\n35#1:221\n41#1:222\n51#1:223\n57#1:224\n67#1:225\n73#1:226\n79#1:227\n89#1:228\n96#1:229\n107#1:230\n117#1:231\n123#1:232\n129#1:233\n135#1:234\n141#1:235\n147#1:236\n153#1:237\n159#1:238\n165#1:239\n171#1:240\n172#1:241\n178#1:242\n179#1:243\n185#1:244\n186#1:245\n198#1:246\n199#1:247\n*E\n"})
@InterfaceC38925j(name = "-RealBufferedSink")
/* renamed from: okio.internal.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38210d {
    /* renamed from: a */
    public static final void m157514a(@NotNull C38180a1 c38180a1) throws Throwable {
        C35645f0.m144276p(c38180a1, "<this>");
        if (c38180a1.f140961c) {
            return;
        }
        try {
            if (c38180a1.f140960b.size() > 0) {
                InterfaceC38192e1 interfaceC38192e1 = c38180a1.f140959a;
                C38223l c38223l = c38180a1.f140960b;
                interfaceC38192e1.write(c38223l, c38223l.size());
            }
            th = null;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            c38180a1.f140959a.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        c38180a1.f140961c = true;
        if (th != null) {
            throw th;
        }
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC38226m m157515b(@NotNull C38180a1 c38180a1) throws IOException {
        C35645f0.m144276p(c38180a1, "<this>");
        if (c38180a1.f140961c) {
            throw new IllegalStateException("closed");
        }
        long size = c38180a1.f140960b.size();
        if (size > 0) {
            c38180a1.f140959a.write(c38180a1.f140960b, size);
        }
        return c38180a1;
    }

    @NotNull
    /* renamed from: c */
    public static final InterfaceC38226m m157516c(@NotNull C38180a1 c38180a1) throws IOException {
        C35645f0.m144276p(c38180a1, "<this>");
        if (c38180a1.f140961c) {
            throw new IllegalStateException("closed");
        }
        long jM157682q = c38180a1.f140960b.m157682q();
        if (jM157682q > 0) {
            c38180a1.f140959a.write(c38180a1.f140960b, jM157682q);
        }
        return c38180a1;
    }

    /* renamed from: d */
    public static final void m157517d(@NotNull C38180a1 c38180a1) throws IOException {
        C35645f0.m144276p(c38180a1, "<this>");
        if (c38180a1.f140961c) {
            throw new IllegalStateException("closed");
        }
        if (c38180a1.f140960b.size() > 0) {
            InterfaceC38192e1 interfaceC38192e1 = c38180a1.f140959a;
            C38223l c38223l = c38180a1.f140960b;
            interfaceC38192e1.write(c38223l, c38223l.size());
        }
        c38180a1.f140959a.flush();
    }

    @NotNull
    /* renamed from: e */
    public static final C38204i1 m157518e(@NotNull C38180a1 c38180a1) {
        C35645f0.m144276p(c38180a1, "<this>");
        return c38180a1.f140959a.timeout();
    }

    @NotNull
    /* renamed from: f */
    public static final String m157519f(@NotNull C38180a1 c38180a1) {
        C35645f0.m144276p(c38180a1, "<this>");
        return "buffer(" + c38180a1.f140959a + ')';
    }

    @NotNull
    /* renamed from: g */
    public static final InterfaceC38226m m157520g(@NotNull C38180a1 c38180a1, @NotNull ByteString byteString) {
        C35645f0.m144276p(c38180a1, "<this>");
        C35645f0.m144276p(byteString, "byteString");
        if (c38180a1.f140961c) {
            throw new IllegalStateException("closed");
        }
        c38180a1.f140960b.mo157234M(byteString);
        return c38180a1.mo157237T();
    }

    @NotNull
    /* renamed from: h */
    public static final InterfaceC38226m m157521h(@NotNull C38180a1 c38180a1, @NotNull ByteString byteString, int i11, int i12) {
        C35645f0.m144276p(c38180a1, "<this>");
        C35645f0.m144276p(byteString, "byteString");
        if (c38180a1.f140961c) {
            throw new IllegalStateException("closed");
        }
        c38180a1.f140960b.mo157229A(byteString, i11, i12);
        return c38180a1.mo157237T();
    }

    @NotNull
    /* renamed from: i */
    public static final InterfaceC38226m m157522i(@NotNull C38180a1 c38180a1, @NotNull InterfaceC38198g1 source, long j11) throws IOException {
        C35645f0.m144276p(c38180a1, "<this>");
        C35645f0.m144276p(source, "source");
        while (j11 > 0) {
            long j12 = source.read(c38180a1.f140960b, j11);
            if (j12 == -1) {
                throw new EOFException();
            }
            j11 -= j12;
            c38180a1.mo157237T();
        }
        return c38180a1;
    }

    @NotNull
    /* renamed from: j */
    public static final InterfaceC38226m m157523j(@NotNull C38180a1 c38180a1, @NotNull byte[] source) {
        C35645f0.m144276p(c38180a1, "<this>");
        C35645f0.m144276p(source, "source");
        if (c38180a1.f140961c) {
            throw new IllegalStateException("closed");
        }
        c38180a1.f140960b.write(source);
        return c38180a1.mo157237T();
    }

    @NotNull
    /* renamed from: k */
    public static final InterfaceC38226m m157524k(@NotNull C38180a1 c38180a1, @NotNull byte[] source, int i11, int i12) {
        C35645f0.m144276p(c38180a1, "<this>");
        C35645f0.m144276p(source, "source");
        if (c38180a1.f140961c) {
            throw new IllegalStateException("closed");
        }
        c38180a1.f140960b.write(source, i11, i12);
        return c38180a1.mo157237T();
    }

    /* renamed from: l */
    public static final void m157525l(@NotNull C38180a1 c38180a1, @NotNull C38223l source, long j11) throws IOException {
        C35645f0.m144276p(c38180a1, "<this>");
        C35645f0.m144276p(source, "source");
        if (c38180a1.f140961c) {
            throw new IllegalStateException("closed");
        }
        c38180a1.f140960b.write(source, j11);
        c38180a1.mo157237T();
    }

    /* renamed from: m */
    public static final long m157526m(@NotNull C38180a1 c38180a1, @NotNull InterfaceC38198g1 source) throws IOException {
        C35645f0.m144276p(c38180a1, "<this>");
        C35645f0.m144276p(source, "source");
        long j11 = 0;
        while (true) {
            long j12 = source.read(c38180a1.f140960b, 8192L);
            if (j12 == -1) {
                return j11;
            }
            j11 += j12;
            c38180a1.mo157237T();
        }
    }

    @NotNull
    /* renamed from: n */
    public static final InterfaceC38226m m157527n(@NotNull C38180a1 c38180a1, int i11) {
        C35645f0.m144276p(c38180a1, "<this>");
        if (c38180a1.f140961c) {
            throw new IllegalStateException("closed");
        }
        c38180a1.f140960b.writeByte(i11);
        return c38180a1.mo157237T();
    }

    @NotNull
    /* renamed from: o */
    public static final InterfaceC38226m m157528o(@NotNull C38180a1 c38180a1, long j11) {
        C35645f0.m144276p(c38180a1, "<this>");
        if (c38180a1.f140961c) {
            throw new IllegalStateException("closed");
        }
        c38180a1.f140960b.mo157246w(j11);
        return c38180a1.mo157237T();
    }

    @NotNull
    /* renamed from: p */
    public static final InterfaceC38226m m157529p(@NotNull C38180a1 c38180a1, long j11) {
        C35645f0.m144276p(c38180a1, "<this>");
        if (c38180a1.f140961c) {
            throw new IllegalStateException("closed");
        }
        c38180a1.f140960b.mo157232H(j11);
        return c38180a1.mo157237T();
    }

    @NotNull
    /* renamed from: q */
    public static final InterfaceC38226m m157530q(@NotNull C38180a1 c38180a1, int i11) {
        C35645f0.m144276p(c38180a1, "<this>");
        if (c38180a1.f140961c) {
            throw new IllegalStateException("closed");
        }
        c38180a1.f140960b.writeInt(i11);
        return c38180a1.mo157237T();
    }

    @NotNull
    /* renamed from: r */
    public static final InterfaceC38226m m157531r(@NotNull C38180a1 c38180a1, int i11) {
        C35645f0.m144276p(c38180a1, "<this>");
        if (c38180a1.f140961c) {
            throw new IllegalStateException("closed");
        }
        c38180a1.f140960b.mo157230C(i11);
        return c38180a1.mo157237T();
    }

    @NotNull
    /* renamed from: s */
    public static final InterfaceC38226m m157532s(@NotNull C38180a1 c38180a1, long j11) {
        C35645f0.m144276p(c38180a1, "<this>");
        if (c38180a1.f140961c) {
            throw new IllegalStateException("closed");
        }
        c38180a1.f140960b.writeLong(j11);
        return c38180a1.mo157237T();
    }

    @NotNull
    /* renamed from: t */
    public static final InterfaceC38226m m157533t(@NotNull C38180a1 c38180a1, long j11) {
        C35645f0.m144276p(c38180a1, "<this>");
        if (c38180a1.f140961c) {
            throw new IllegalStateException("closed");
        }
        c38180a1.f140960b.mo157243l(j11);
        return c38180a1.mo157237T();
    }

    @NotNull
    /* renamed from: u */
    public static final InterfaceC38226m m157534u(@NotNull C38180a1 c38180a1, int i11) {
        C35645f0.m144276p(c38180a1, "<this>");
        if (c38180a1.f140961c) {
            throw new IllegalStateException("closed");
        }
        c38180a1.f140960b.writeShort(i11);
        return c38180a1.mo157237T();
    }

    @NotNull
    /* renamed from: v */
    public static final InterfaceC38226m m157535v(@NotNull C38180a1 c38180a1, int i11) {
        C35645f0.m144276p(c38180a1, "<this>");
        if (c38180a1.f140961c) {
            throw new IllegalStateException("closed");
        }
        c38180a1.f140960b.mo157231E(i11);
        return c38180a1.mo157237T();
    }

    @NotNull
    /* renamed from: w */
    public static final InterfaceC38226m m157536w(@NotNull C38180a1 c38180a1, @NotNull String string) {
        C35645f0.m144276p(c38180a1, "<this>");
        C35645f0.m144276p(string, "string");
        if (c38180a1.f140961c) {
            throw new IllegalStateException("closed");
        }
        c38180a1.f140960b.mo157238V(string);
        return c38180a1.mo157237T();
    }

    @NotNull
    /* renamed from: x */
    public static final InterfaceC38226m m157537x(@NotNull C38180a1 c38180a1, @NotNull String string, int i11, int i12) {
        C35645f0.m144276p(c38180a1, "<this>");
        C35645f0.m144276p(string, "string");
        if (c38180a1.f140961c) {
            throw new IllegalStateException("closed");
        }
        c38180a1.f140960b.mo157244o(string, i11, i12);
        return c38180a1.mo157237T();
    }

    @NotNull
    /* renamed from: y */
    public static final InterfaceC38226m m157538y(@NotNull C38180a1 c38180a1, int i11) {
        C35645f0.m144276p(c38180a1, "<this>");
        if (c38180a1.f140961c) {
            throw new IllegalStateException("closed");
        }
        c38180a1.f140960b.mo157236Q(i11);
        return c38180a1.mo157237T();
    }
}
