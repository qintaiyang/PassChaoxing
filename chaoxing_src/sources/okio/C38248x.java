package okio;

import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Deflater;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nGzipSink.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GzipSink.kt\nokio/GzipSink\n+ 2 RealBufferedSink.kt\nokio/RealBufferedSink\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,153:1\n51#2:154\n1#3:155\n86#4:156\n*S KotlinDebug\n*F\n+ 1 GzipSink.kt\nokio/GzipSink\n*L\n63#1:154\n131#1:156\n*E\n"})
/* renamed from: okio.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38248x implements InterfaceC38192e1 {

    /* renamed from: a */
    @NotNull
    public final C38180a1 f141128a;

    /* renamed from: b */
    @NotNull
    public final Deflater f141129b;

    /* renamed from: c */
    @NotNull
    public final C38232p f141130c;

    /* renamed from: d */
    public boolean f141131d;

    /* renamed from: e */
    @NotNull
    public final CRC32 f141132e;

    public C38248x(@NotNull InterfaceC38192e1 sink) {
        C35645f0.m144276p(sink, "sink");
        C38180a1 c38180a1 = new C38180a1(sink);
        this.f141128a = c38180a1;
        Deflater deflater = new Deflater(-1, true);
        this.f141129b = deflater;
        this.f141130c = new C38232p((InterfaceC38226m) c38180a1, deflater);
        this.f141132e = new CRC32();
        C38223l c38223l = c38180a1.f140960b;
        c38223l.writeShort(8075);
        c38223l.writeByte(8);
        c38223l.writeByte(0);
        c38223l.writeInt(0);
        c38223l.writeByte(0);
        c38223l.writeByte(0);
    }

    @Override // okio.InterfaceC38192e1, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f141131d) {
            return;
        }
        try {
            this.f141130c.m157717g();
            m157858j();
            th = null;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            this.f141129b.end();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        try {
            this.f141128a.close();
        } catch (Throwable th4) {
            if (th == null) {
                th = th4;
            }
        }
        this.f141131d = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // okio.InterfaceC38192e1, java.io.Flushable
    public void flush() throws IOException {
        this.f141130c.flush();
    }

    @InterfaceC38925j(name = "-deprecated_deflater")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "deflater", imports = {}))
    @NotNull
    /* renamed from: g */
    public final Deflater m157855g() {
        return this.f141129b;
    }

    @InterfaceC38925j(name = "deflater")
    @NotNull
    /* renamed from: h */
    public final Deflater m157856h() {
        return this.f141129b;
    }

    /* renamed from: i */
    public final void m157857i(C38223l c38223l, long j11) {
        C38186c1 c38186c1 = c38223l.f141074a;
        C35645f0.m144273m(c38186c1);
        while (j11 > 0) {
            int iMin = (int) Math.min(j11, c38186c1.f140979c - c38186c1.f140978b);
            this.f141132e.update(c38186c1.f140977a, c38186c1.f140978b, iMin);
            j11 -= iMin;
            c38186c1 = c38186c1.f140982f;
            C35645f0.m144273m(c38186c1);
        }
    }

    /* renamed from: j */
    public final void m157858j() {
        this.f141128a.mo157230C((int) this.f141132e.getValue());
        this.f141128a.mo157230C((int) this.f141129b.getBytesRead());
    }

    @Override // okio.InterfaceC38192e1
    @NotNull
    public C38204i1 timeout() {
        return this.f141128a.timeout();
    }

    @Override // okio.InterfaceC38192e1
    public void write(@NotNull C38223l source, long j11) throws IOException {
        C35645f0.m144276p(source, "source");
        if (j11 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j11).toString());
        }
        if (j11 == 0) {
            return;
        }
        m157857i(source, j11);
        this.f141130c.write(source, j11);
    }
}
