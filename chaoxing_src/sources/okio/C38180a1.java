package okio;

import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nRealBufferedSink.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealBufferedSink.kt\nokio/RealBufferedSink\n+ 2 RealBufferedSink.kt\nokio/internal/-RealBufferedSink\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,142:1\n51#1:146\n51#1:152\n51#1:157\n51#1:162\n51#1:167\n51#1:172\n51#1:175\n51#1:176\n51#1:180\n51#1:185\n51#1:188\n51#1:192\n51#1:201\n51#1:210\n51#1:215\n51#1:220\n51#1:225\n51#1:230\n51#1:235\n51#1:240\n51#1:245\n51#1:250\n51#1:255\n51#1:261\n51#1:267\n51#1:279\n34#2:143\n35#2:145\n36#2,2:147\n40#2:149\n41#2:151\n42#2:153\n50#2:154\n51#2:156\n52#2:158\n56#2:159\n57#2:161\n58#2:163\n66#2:164\n67#2:166\n68#2:168\n72#2:169\n73#2:171\n74#2:173\n78#2:177\n79#2:179\n80#2:181\n88#2:182\n89#2:184\n90#2:186\n94#2,3:189\n97#2,5:193\n105#2,3:198\n108#2,5:202\n116#2:207\n117#2:209\n118#2:211\n122#2:212\n123#2:214\n124#2:216\n128#2:217\n129#2:219\n130#2:221\n134#2:222\n135#2:224\n136#2:226\n140#2:227\n141#2:229\n142#2:231\n146#2:232\n147#2:234\n148#2:236\n152#2:237\n153#2:239\n154#2:241\n158#2:242\n159#2:244\n160#2:246\n164#2:247\n165#2:249\n166#2:251\n170#2:252\n171#2:254\n172#2,2:256\n177#2:258\n178#2:260\n179#2,2:262\n184#2:264\n185#2:266\n186#2,4:268\n192#2,7:272\n199#2,16:280\n216#2:296\n218#2:297\n1#3:144\n1#3:150\n1#3:155\n1#3:160\n1#3:165\n1#3:170\n1#3:174\n1#3:178\n1#3:183\n1#3:187\n1#3:208\n1#3:213\n1#3:218\n1#3:223\n1#3:228\n1#3:233\n1#3:238\n1#3:243\n1#3:248\n1#3:253\n1#3:259\n1#3:265\n*S KotlinDebug\n*F\n+ 1 RealBufferedSink.kt\nokio/RealBufferedSink\n*L\n55#1:146\n56#1:152\n58#1:157\n59#1:162\n61#1:167\n63#1:172\n67#1:175\n78#1:176\n82#1:180\n84#1:185\n88#1:188\n93#1:192\n94#1:201\n95#1:210\n96#1:215\n97#1:220\n98#1:225\n99#1:230\n100#1:235\n101#1:240\n102#1:245\n103#1:250\n104#1:255\n105#1:261\n134#1:267\n138#1:279\n55#1:143\n55#1:145\n55#1:147,2\n56#1:149\n56#1:151\n56#1:153\n58#1:154\n58#1:156\n58#1:158\n59#1:159\n59#1:161\n59#1:163\n61#1:164\n61#1:166\n61#1:168\n63#1:169\n63#1:171\n63#1:173\n82#1:177\n82#1:179\n82#1:181\n84#1:182\n84#1:184\n84#1:186\n93#1:189,3\n93#1:193,5\n94#1:198,3\n94#1:202,5\n95#1:207\n95#1:209\n95#1:211\n96#1:212\n96#1:214\n96#1:216\n97#1:217\n97#1:219\n97#1:221\n98#1:222\n98#1:224\n98#1:226\n99#1:227\n99#1:229\n99#1:231\n100#1:232\n100#1:234\n100#1:236\n101#1:237\n101#1:239\n101#1:241\n102#1:242\n102#1:244\n102#1:246\n103#1:247\n103#1:249\n103#1:251\n104#1:252\n104#1:254\n104#1:256,2\n105#1:258\n105#1:260\n105#1:262,2\n134#1:264\n134#1:266\n134#1:268,4\n138#1:272,7\n138#1:280,16\n139#1:296\n140#1:297\n55#1:144\n56#1:150\n58#1:155\n59#1:160\n61#1:165\n63#1:170\n82#1:178\n84#1:183\n95#1:208\n96#1:213\n97#1:218\n98#1:223\n99#1:228\n100#1:233\n101#1:238\n102#1:243\n103#1:248\n104#1:253\n105#1:259\n134#1:265\n*E\n"})
/* renamed from: okio.a1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38180a1 implements InterfaceC38226m {

    /* renamed from: a */
    @InterfaceC38922g
    @NotNull
    public final InterfaceC38192e1 f140959a;

    /* renamed from: b */
    @InterfaceC38922g
    @NotNull
    public final C38223l f140960b;

    /* renamed from: c */
    @InterfaceC38922g
    public boolean f140961c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nRealBufferedSink.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealBufferedSink.kt\nokio/RealBufferedSink$outputStream$1\n+ 2 RealBufferedSink.kt\nokio/RealBufferedSink\n*L\n1#1,142:1\n51#2:143\n51#2:144\n*S KotlinDebug\n*F\n+ 1 RealBufferedSink.kt\nokio/RealBufferedSink$outputStream$1\n*L\n111#1:143\n117#1:144\n*E\n"})
    /* renamed from: okio.a1$a */
    public static final class a extends OutputStream {
        @Override // java.io.OutputStream
        public void write(int i11) throws IOException {
            C38180a1 c38180a1 = C38180a1.this;
            if (c38180a1.f140961c) {
                throw new IOException("closed");
            }
            c38180a1.f140960b.writeByte((byte) i11);
            C38180a1.this.mo157237T();
        }

        public a() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws Throwable {
            C38180a1.this.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            C38180a1 c38180a1 = C38180a1.this;
            if (c38180a1.f140961c) {
                return;
            }
            c38180a1.flush();
        }

        @NotNull
        public String toString() {
            return C38180a1.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(@NotNull byte[] data, int i11, int i12) throws IOException {
            C35645f0.m144276p(data, "data");
            C38180a1 c38180a1 = C38180a1.this;
            if (!c38180a1.f140961c) {
                c38180a1.f140960b.write(data, i11, i12);
                C38180a1.this.mo157237T();
                return;
            }
            throw new IOException("closed");
        }
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(@NotNull ByteBuffer source) throws IOException {
        C35645f0.m144276p(source, "source");
        if (this.f140961c) {
            throw new IllegalStateException("closed");
        }
        int iWrite = this.f140960b.write(source);
        mo157237T();
        return iWrite;
    }

    public C38180a1(@NotNull InterfaceC38192e1 sink) {
        C35645f0.m144276p(sink, "sink");
        this.f140959a = sink;
        this.f140960b = new C38223l();
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    /* renamed from: A */
    public InterfaceC38226m mo157229A(@NotNull ByteString byteString, int i11, int i12) {
        C35645f0.m144276p(byteString, "byteString");
        if (this.f140961c) {
            throw new IllegalStateException("closed");
        }
        this.f140960b.mo157229A(byteString, i11, i12);
        return mo157237T();
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    /* renamed from: C */
    public InterfaceC38226m mo157230C(int i11) {
        if (this.f140961c) {
            throw new IllegalStateException("closed");
        }
        this.f140960b.mo157230C(i11);
        return mo157237T();
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    /* renamed from: E */
    public InterfaceC38226m mo157231E(int i11) {
        if (this.f140961c) {
            throw new IllegalStateException("closed");
        }
        this.f140960b.mo157231E(i11);
        return mo157237T();
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    /* renamed from: H */
    public InterfaceC38226m mo157232H(long j11) {
        if (this.f140961c) {
            throw new IllegalStateException("closed");
        }
        this.f140960b.mo157232H(j11);
        return mo157237T();
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    /* renamed from: J */
    public InterfaceC38226m mo157233J(@NotNull InterfaceC38198g1 source, long j11) throws IOException {
        C35645f0.m144276p(source, "source");
        while (j11 > 0) {
            long j12 = source.read(this.f140960b, j11);
            if (j12 == -1) {
                throw new EOFException();
            }
            j11 -= j12;
            mo157237T();
        }
        return this;
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    /* renamed from: M */
    public InterfaceC38226m mo157234M(@NotNull ByteString byteString) {
        C35645f0.m144276p(byteString, "byteString");
        if (this.f140961c) {
            throw new IllegalStateException("closed");
        }
        this.f140960b.mo157234M(byteString);
        return mo157237T();
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    /* renamed from: P */
    public InterfaceC38226m mo157235P() throws IOException {
        if (this.f140961c) {
            throw new IllegalStateException("closed");
        }
        long size = this.f140960b.size();
        if (size > 0) {
            this.f140959a.write(this.f140960b, size);
        }
        return this;
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    /* renamed from: Q */
    public InterfaceC38226m mo157236Q(int i11) {
        if (this.f140961c) {
            throw new IllegalStateException("closed");
        }
        this.f140960b.mo157236Q(i11);
        return mo157237T();
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    /* renamed from: T */
    public InterfaceC38226m mo157237T() throws IOException {
        if (this.f140961c) {
            throw new IllegalStateException("closed");
        }
        long jM157682q = this.f140960b.m157682q();
        if (jM157682q > 0) {
            this.f140959a.write(this.f140960b, jM157682q);
        }
        return this;
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    /* renamed from: V */
    public InterfaceC38226m mo157238V(@NotNull String string) {
        C35645f0.m144276p(string, "string");
        if (this.f140961c) {
            throw new IllegalStateException("closed");
        }
        this.f140960b.mo157238V(string);
        return mo157237T();
    }

    @Override // okio.InterfaceC38226m
    /* renamed from: X */
    public long mo157239X(@NotNull InterfaceC38198g1 source) throws IOException {
        C35645f0.m144276p(source, "source");
        long j11 = 0;
        while (true) {
            long j12 = source.read(this.f140960b, 8192L);
            if (j12 == -1) {
                return j11;
            }
            j11 += j12;
            mo157237T();
        }
    }

    @Override // okio.InterfaceC38192e1, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f140961c) {
            return;
        }
        try {
            if (this.f140960b.size() > 0) {
                InterfaceC38192e1 interfaceC38192e1 = this.f140959a;
                C38223l c38223l = this.f140960b;
                interfaceC38192e1.write(c38223l, c38223l.size());
            }
            th = null;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            this.f140959a.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        this.f140961c = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // okio.InterfaceC38226m, okio.InterfaceC38192e1, java.io.Flushable
    public void flush() throws IOException {
        if (this.f140961c) {
            throw new IllegalStateException("closed");
        }
        if (this.f140960b.size() > 0) {
            InterfaceC38192e1 interfaceC38192e1 = this.f140959a;
            C38223l c38223l = this.f140960b;
            interfaceC38192e1.write(c38223l, c38223l.size());
        }
        this.f140959a.flush();
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    /* renamed from: g0 */
    public InterfaceC38226m mo157240g0(@NotNull String string, @NotNull Charset charset) {
        C35645f0.m144276p(string, "string");
        C35645f0.m144276p(charset, "charset");
        if (this.f140961c) {
            throw new IllegalStateException("closed");
        }
        this.f140960b.mo157240g0(string, charset);
        return mo157237T();
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    public C38223l getBuffer() {
        return this.f140960b;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f140961c;
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    /* renamed from: j0 */
    public OutputStream mo157241j0() {
        return new a();
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    /* renamed from: k */
    public C38223l mo157242k() {
        return this.f140960b;
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    /* renamed from: l */
    public InterfaceC38226m mo157243l(long j11) {
        if (this.f140961c) {
            throw new IllegalStateException("closed");
        }
        this.f140960b.mo157243l(j11);
        return mo157237T();
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    /* renamed from: o */
    public InterfaceC38226m mo157244o(@NotNull String string, int i11, int i12) {
        C35645f0.m144276p(string, "string");
        if (this.f140961c) {
            throw new IllegalStateException("closed");
        }
        this.f140960b.mo157244o(string, i11, i12);
        return mo157237T();
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    /* renamed from: t */
    public InterfaceC38226m mo157245t(@NotNull String string, int i11, int i12, @NotNull Charset charset) {
        C35645f0.m144276p(string, "string");
        C35645f0.m144276p(charset, "charset");
        if (this.f140961c) {
            throw new IllegalStateException("closed");
        }
        this.f140960b.mo157245t(string, i11, i12, charset);
        return mo157237T();
    }

    @Override // okio.InterfaceC38192e1
    @NotNull
    public C38204i1 timeout() {
        return this.f140959a.timeout();
    }

    @NotNull
    public String toString() {
        return "buffer(" + this.f140959a + ')';
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    /* renamed from: w */
    public InterfaceC38226m mo157246w(long j11) {
        if (this.f140961c) {
            throw new IllegalStateException("closed");
        }
        this.f140960b.mo157246w(j11);
        return mo157237T();
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    public InterfaceC38226m writeByte(int i11) {
        if (this.f140961c) {
            throw new IllegalStateException("closed");
        }
        this.f140960b.writeByte(i11);
        return mo157237T();
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    public InterfaceC38226m writeInt(int i11) {
        if (this.f140961c) {
            throw new IllegalStateException("closed");
        }
        this.f140960b.writeInt(i11);
        return mo157237T();
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    public InterfaceC38226m writeLong(long j11) {
        if (this.f140961c) {
            throw new IllegalStateException("closed");
        }
        this.f140960b.writeLong(j11);
        return mo157237T();
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    public InterfaceC38226m writeShort(int i11) {
        if (this.f140961c) {
            throw new IllegalStateException("closed");
        }
        this.f140960b.writeShort(i11);
        return mo157237T();
    }

    @Override // okio.InterfaceC38192e1
    public void write(@NotNull C38223l source, long j11) throws IOException {
        C35645f0.m144276p(source, "source");
        if (!this.f140961c) {
            this.f140960b.write(source, j11);
            mo157237T();
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    public InterfaceC38226m write(@NotNull byte[] source) {
        C35645f0.m144276p(source, "source");
        if (!this.f140961c) {
            this.f140960b.write(source);
            return mo157237T();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    public InterfaceC38226m write(@NotNull byte[] source, int i11, int i12) {
        C35645f0.m144276p(source, "source");
        if (!this.f140961c) {
            this.f140960b.write(source, i11, i12);
            return mo157237T();
        }
        throw new IllegalStateException("closed");
    }

    /* renamed from: g */
    public static /* synthetic */ void m157228g() {
    }
}
