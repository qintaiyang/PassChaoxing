package okio;

import java.io.IOException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.ShortBufferException;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nCipherSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CipherSource.kt\nokio/CipherSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,120:1\n1#2:121\n*E\n"})
/* renamed from: okio.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38230o implements InterfaceC38198g1 {

    /* renamed from: a */
    @NotNull
    public final BufferedSource f141090a;

    /* renamed from: b */
    @NotNull
    public final Cipher f141091b;

    /* renamed from: c */
    public final int f141092c;

    /* renamed from: d */
    @NotNull
    public final C38223l f141093d;

    /* renamed from: e */
    public boolean f141094e;

    /* renamed from: f */
    public boolean f141095f;

    @Override // okio.InterfaceC38198g1, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f141095f = true;
        this.f141090a.close();
    }

    public C38230o(@NotNull BufferedSource source, @NotNull Cipher cipher) {
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(cipher, "cipher");
        this.f141090a = source;
        this.f141091b = cipher;
        int blockSize = cipher.getBlockSize();
        this.f141092c = blockSize;
        this.f141093d = new C38223l();
        if (blockSize > 0) {
            return;
        }
        throw new IllegalArgumentException(("Block cipher required " + cipher).toString());
    }

    /* renamed from: g */
    public final void m157711g() throws BadPaddingException, IllegalBlockSizeException, ShortBufferException {
        int outputSize = this.f141091b.getOutputSize(0);
        if (outputSize == 0) {
            return;
        }
        C38186c1 c38186c1M157652N0 = this.f141093d.m157652N0(outputSize);
        int iDoFinal = this.f141091b.doFinal(c38186c1M157652N0.f140977a, c38186c1M157652N0.f140978b);
        c38186c1M157652N0.f140979c += iDoFinal;
        C38223l c38223l = this.f141093d;
        c38223l.m157646H0(c38223l.size() + iDoFinal);
        if (c38186c1M157652N0.f140978b == c38186c1M157652N0.f140979c) {
            this.f141093d.f141074a = c38186c1M157652N0.m157266b();
            C38189d1.m157280d(c38186c1M157652N0);
        }
    }

    @NotNull
    /* renamed from: h */
    public final Cipher m157712h() {
        return this.f141091b;
    }

    /* renamed from: i */
    public final void m157713i() throws BadPaddingException, IllegalBlockSizeException, IOException, ShortBufferException {
        while (this.f141093d.size() == 0 && !this.f141094e) {
            if (this.f141090a.mo157153d0()) {
                this.f141094e = true;
                m157711g();
                return;
            }
            m157714j();
        }
    }

    /* renamed from: j */
    public final void m157714j() throws BadPaddingException, IllegalBlockSizeException, IOException, ShortBufferException {
        C38186c1 c38186c1 = this.f141090a.getBuffer().f141074a;
        C35645f0.m144273m(c38186c1);
        int i11 = c38186c1.f140979c - c38186c1.f140978b;
        int outputSize = this.f141091b.getOutputSize(i11);
        int i12 = i11;
        while (outputSize > 8192) {
            int i13 = this.f141092c;
            if (i12 <= i13) {
                this.f141094e = true;
                C38223l c38223l = this.f141093d;
                byte[] bArrDoFinal = this.f141091b.doFinal(this.f141090a.mo157136B());
                C35645f0.m144275o(bArrDoFinal, "doFinal(...)");
                c38223l.write(bArrDoFinal);
                return;
            }
            i12 -= i13;
            outputSize = this.f141091b.getOutputSize(i12);
        }
        C38186c1 c38186c1M157652N0 = this.f141093d.m157652N0(outputSize);
        int iUpdate = this.f141091b.update(c38186c1.f140977a, c38186c1.f140978b, i12, c38186c1M157652N0.f140977a, c38186c1M157652N0.f140978b);
        this.f141090a.skip(i12);
        c38186c1M157652N0.f140979c += iUpdate;
        C38223l c38223l2 = this.f141093d;
        c38223l2.m157646H0(c38223l2.size() + iUpdate);
        if (c38186c1M157652N0.f140978b == c38186c1M157652N0.f140979c) {
            this.f141093d.f141074a = c38186c1M157652N0.m157266b();
            C38189d1.m157280d(c38186c1M157652N0);
        }
    }

    @Override // okio.InterfaceC38198g1
    public long read(@NotNull C38223l sink, long j11) throws BadPaddingException, IllegalBlockSizeException, IOException, ShortBufferException {
        C35645f0.m144276p(sink, "sink");
        if (j11 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j11).toString());
        }
        if (this.f141095f) {
            throw new IllegalStateException("closed");
        }
        if (j11 == 0) {
            return 0L;
        }
        m157713i();
        return this.f141093d.read(sink, j11);
    }

    @Override // okio.InterfaceC38198g1
    @NotNull
    public C38204i1 timeout() {
        return this.f141090a.timeout();
    }
}
