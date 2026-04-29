package okio;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.SecureStorageProvider;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.text.C36661c;
import kotlin.text.C36700v0;
import okio.internal.C38207a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nRealBufferedSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealBufferedSource.kt\nokio/RealBufferedSource\n+ 2 RealBufferedSource.kt\nokio/internal/-RealBufferedSource\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,185:1\n62#1:191\n62#1:201\n62#1:208\n62#1:214\n62#1:216\n62#1:220\n62#1:225\n62#1:240\n62#1:244\n62#1:251\n62#1:264\n62#1:272\n62#1:273\n62#1:274\n62#1:280\n62#1:288\n62#1:301\n62#1:305\n62#1:306\n62#1:307\n62#1:308\n62#1:313\n62#1:325\n62#1:341\n62#1:351\n62#1:354\n62#1:357\n62#1:360\n62#1:363\n62#1:366\n62#1:372\n62#1:389\n62#1:409\n62#1:424\n62#1:441\n62#1:454\n62#1:475\n62#1:482\n38#2:186\n39#2,3:188\n42#2,6:192\n51#2:198\n52#2:200\n56#2,2:202\n60#2:204\n61#2,2:206\n63#2,3:209\n69#2,2:212\n74#2:215\n75#2:217\n79#2,2:218\n84#2:221\n86#2,2:223\n88#2,13:226\n107#2:239\n108#2:241\n112#2,2:242\n117#2,6:245\n123#2,9:252\n134#2,3:261\n137#2,5:265\n142#2:271\n146#2,5:275\n151#2,5:281\n158#2,2:286\n160#2,11:289\n174#2:300\n175#2:302\n179#2,2:303\n184#2,4:309\n188#2,6:314\n198#2:320\n199#2,3:322\n202#2,8:326\n210#2,3:335\n217#2,3:338\n220#2,7:342\n230#2,2:349\n235#2,2:352\n240#2,2:355\n245#2,2:358\n250#2,2:361\n255#2,2:364\n260#2,5:367\n265#2,11:373\n279#2,5:384\n284#2,14:390\n301#2,2:404\n303#2,2:407\n305#2,7:410\n314#2,2:417\n316#2,4:420\n320#2,11:425\n334#2,2:436\n337#2,2:439\n339#2,7:442\n350#2,2:449\n353#2,2:452\n355#2,7:455\n371#2:462\n373#2,11:464\n385#2:476\n389#2:477\n393#2,4:478\n397#2:483\n399#2:484\n401#2:485\n1#3:187\n1#3:199\n1#3:205\n1#3:222\n1#3:321\n1#3:406\n1#3:419\n1#3:438\n1#3:451\n1#3:463\n89#4:270\n89#4:334\n*S KotlinDebug\n*F\n+ 1 RealBufferedSource.kt\nokio/RealBufferedSource\n*L\n66#1:191\n67#1:201\n69#1:208\n70#1:214\n71#1:216\n72#1:220\n73#1:225\n74#1:240\n75#1:244\n77#1:251\n79#1:264\n82#1:272\n83#1:273\n87#1:274\n90#1:280\n91#1:288\n92#1:301\n93#1:305\n96#1:306\n97#1:307\n102#1:308\n105#1:313\n107#1:325\n108#1:341\n109#1:351\n110#1:354\n111#1:357\n112#1:360\n113#1:363\n114#1:366\n115#1:372\n116#1:389\n117#1:409\n121#1:424\n124#1:441\n127#1:454\n141#1:475\n181#1:482\n66#1:186\n66#1:188,3\n66#1:192,6\n67#1:198\n67#1:200\n68#1:202,2\n69#1:204\n69#1:206,2\n69#1:209,3\n70#1:212,2\n71#1:215\n71#1:217\n72#1:218,2\n73#1:221\n73#1:223,2\n73#1:226,13\n74#1:239\n74#1:241\n75#1:242,2\n77#1:245,6\n77#1:252,9\n79#1:261,3\n79#1:265,5\n79#1:271\n90#1:275,5\n90#1:281,5\n91#1:286,2\n91#1:289,11\n92#1:300\n92#1:302\n93#1:303,2\n105#1:309,4\n105#1:314,6\n107#1:320\n107#1:322,3\n107#1:326,8\n107#1:335,3\n108#1:338,3\n108#1:342,7\n109#1:349,2\n110#1:352,2\n111#1:355,2\n112#1:358,2\n113#1:361,2\n114#1:364,2\n115#1:367,5\n115#1:373,11\n116#1:384,5\n116#1:390,14\n117#1:404,2\n117#1:407,2\n117#1:410,7\n121#1:417,2\n121#1:420,4\n121#1:425,11\n124#1:436,2\n124#1:439,2\n124#1:442,7\n127#1:449,2\n127#1:452,2\n127#1:455,7\n141#1:462\n141#1:464,11\n141#1:476\n143#1:477\n181#1:478,4\n181#1:483\n182#1:484\n183#1:485\n66#1:187\n67#1:199\n69#1:205\n73#1:222\n107#1:321\n117#1:406\n121#1:419\n124#1:438\n127#1:451\n141#1:463\n79#1:270\n107#1:334\n*E\n"})
/* renamed from: okio.b1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38183b1 implements BufferedSource {

    /* renamed from: a */
    @InterfaceC38922g
    @NotNull
    public final InterfaceC38198g1 f140967a;

    /* renamed from: b */
    @InterfaceC38922g
    @NotNull
    public final C38223l f140968b;

    /* renamed from: c */
    @InterfaceC38922g
    public boolean f140969c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nRealBufferedSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealBufferedSource.kt\nokio/RealBufferedSource$inputStream$1\n+ 2 RealBufferedSource.kt\nokio/RealBufferedSource\n+ 3 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,185:1\n62#2:186\n62#2:187\n62#2:188\n62#2:190\n62#2:191\n62#2:192\n62#2:193\n74#3:189\n86#3:194\n*S KotlinDebug\n*F\n+ 1 RealBufferedSource.kt\nokio/RealBufferedSource$inputStream$1\n*L\n149#1:186\n150#1:187\n153#1:188\n160#1:190\n161#1:191\n165#1:192\n170#1:193\n153#1:189\n170#1:194\n*E\n"})
    /* renamed from: okio.b1$a */
    public static final class a extends InputStream {
        @Override // java.io.InputStream
        public int read() throws IOException {
            C38183b1 c38183b1 = C38183b1.this;
            if (c38183b1.f140969c) {
                throw new IOException("closed");
            }
            if (c38183b1.f140968b.size() == 0) {
                C38183b1 c38183b12 = C38183b1.this;
                if (c38183b12.f140967a.read(c38183b12.f140968b, 8192L) == -1) {
                    return -1;
                }
            }
            return C38183b1.this.f140968b.readByte() & 255;
        }

        public a() {
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            C38183b1 c38183b1 = C38183b1.this;
            if (c38183b1.f140969c) {
                throw new IOException("closed");
            }
            return (int) Math.min(c38183b1.f140968b.size(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            C38183b1.this.close();
        }

        @NotNull
        public String toString() {
            return C38183b1.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(@NotNull byte[] data, int i11, int i12) throws IOException {
            C35645f0.m144276p(data, "data");
            if (!C38183b1.this.f140969c) {
                C38202i.m157313e(data.length, i11, i12);
                if (C38183b1.this.f140968b.size() == 0) {
                    C38183b1 c38183b1 = C38183b1.this;
                    if (c38183b1.f140967a.read(c38183b1.f140968b, 8192L) == -1) {
                        return -1;
                    }
                }
                return C38183b1.this.f140968b.read(data, i11, i12);
            }
            throw new IOException("closed");
        }
    }

    @Override // okio.BufferedSource
    public int read(@NotNull byte[] sink) {
        C35645f0.m144276p(sink, "sink");
        return read(sink, 0, sink.length);
    }

    public C38183b1(@NotNull InterfaceC38198g1 source) {
        C35645f0.m144276p(source, "source");
        this.f140967a = source;
        this.f140968b = new C38223l();
    }

    @Override // okio.BufferedSource
    @NotNull
    /* renamed from: B */
    public byte[] mo157136B() throws IOException {
        this.f140968b.mo157239X(this.f140967a);
        return this.f140968b.mo157136B();
    }

    @Override // okio.BufferedSource
    @NotNull
    /* renamed from: F */
    public String mo157137F(@NotNull Charset charset) throws IOException {
        C35645f0.m144276p(charset, "charset");
        this.f140968b.mo157239X(this.f140967a);
        return this.f140968b.mo157137F(charset);
    }

    @Override // okio.BufferedSource
    /* renamed from: G */
    public int mo157138G() throws EOFException {
        mo157150b0(1L);
        byte bM157685s0 = this.f140968b.m157685s0(0L);
        if ((bM157685s0 & SecureStorageProvider.INS_CREATE_SS_ENTRY) == 192) {
            mo157150b0(2L);
        } else if ((bM157685s0 & InterfaceC3877j.a.f7822b0) == 224) {
            mo157150b0(3L);
        } else if ((bM157685s0 & 248) == 240) {
            mo157150b0(4L);
        }
        return this.f140968b.mo157138G();
    }

    @Override // okio.BufferedSource
    @NotNull
    /* renamed from: I */
    public ByteString mo157139I() throws IOException {
        this.f140968b.mo157239X(this.f140967a);
        return this.f140968b.mo157139I();
    }

    @Override // okio.BufferedSource
    @NotNull
    /* renamed from: K */
    public String mo157140K() throws IOException {
        this.f140968b.mo157239X(this.f140967a);
        return this.f140968b.mo157140K();
    }

    @Override // okio.BufferedSource
    @NotNull
    /* renamed from: L */
    public String mo157141L(long j11, @NotNull Charset charset) throws EOFException {
        C35645f0.m144276p(charset, "charset");
        mo157150b0(j11);
        return this.f140968b.mo157141L(j11, charset);
    }

    @Override // okio.BufferedSource
    /* renamed from: N */
    public long mo157142N(@NotNull InterfaceC38192e1 sink) throws IOException {
        C35645f0.m144276p(sink, "sink");
        long j11 = 0;
        while (this.f140967a.read(this.f140968b, 8192L) != -1) {
            long jM157682q = this.f140968b.m157682q();
            if (jM157682q > 0) {
                j11 += jM157682q;
                sink.write(this.f140968b, jM157682q);
            }
        }
        if (this.f140968b.size() <= 0) {
            return j11;
        }
        long size = j11 + this.f140968b.size();
        C38223l c38223l = this.f140968b;
        sink.write(c38223l, c38223l.size());
        return size;
    }

    @Override // okio.BufferedSource
    /* renamed from: O */
    public long mo157143O() throws EOFException {
        byte bM157685s0;
        mo157150b0(1L);
        int i11 = 0;
        while (true) {
            int i12 = i11 + 1;
            if (!request(i12)) {
                break;
            }
            bM157685s0 = this.f140968b.m157685s0(i11);
            if ((bM157685s0 < 48 || bM157685s0 > 57) && ((bM157685s0 < 97 || bM157685s0 > 102) && (bM157685s0 < 65 || bM157685s0 > 70))) {
                break;
            }
            i11 = i12;
        }
        if (i11 == 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Expected leading [0-9a-fA-F] character but was 0x");
            String string = Integer.toString(bM157685s0, C36661c.m149711a(C36661c.m149711a(16)));
            C35645f0.m144275o(string, "toString(this, checkRadix(radix))");
            sb2.append(string);
            throw new NumberFormatException(sb2.toString());
        }
        return this.f140968b.mo157143O();
    }

    @Override // okio.BufferedSource
    /* renamed from: R */
    public void mo157144R(@NotNull C38223l sink, long j11) throws IOException {
        C35645f0.m144276p(sink, "sink");
        try {
            mo157150b0(j11);
            this.f140968b.mo157144R(sink, j11);
        } catch (EOFException e11) {
            sink.mo157239X(this.f140968b);
            throw e11;
        }
    }

    @Override // okio.BufferedSource
    /* renamed from: S */
    public long mo157145S(byte b11, long j11, long j12) {
        if (this.f140969c) {
            throw new IllegalStateException("closed");
        }
        if (0 > j11 || j11 > j12) {
            throw new IllegalArgumentException(("fromIndex=" + j11 + " toIndex=" + j12).toString());
        }
        long jMax = j11;
        while (jMax < j12) {
            byte b12 = b11;
            long j13 = j12;
            long jMo157145S = this.f140968b.mo157145S(b12, jMax, j13);
            if (jMo157145S != -1) {
                return jMo157145S;
            }
            long size = this.f140968b.size();
            if (size >= j13 || this.f140967a.read(this.f140968b, 8192L) == -1) {
                break;
            }
            jMax = Math.max(jMax, size);
            b11 = b12;
            j12 = j13;
        }
        return -1L;
    }

    @Override // okio.BufferedSource
    @NotNull
    /* renamed from: U */
    public String mo157146U(long j11) throws EOFException {
        if (j11 < 0) {
            throw new IllegalArgumentException(("limit < 0: " + j11).toString());
        }
        long j12 = j11 == Long.MAX_VALUE ? Long.MAX_VALUE : j11 + 1;
        long jMo157145S = mo157145S((byte) 10, 0L, j12);
        if (jMo157145S != -1) {
            return C38207a.m157414j0(this.f140968b, jMo157145S);
        }
        if (j12 < Long.MAX_VALUE && request(j12) && this.f140968b.m157685s0(j12 - 1) == 13 && request(1 + j12) && this.f140968b.m157685s0(j12) == 10) {
            return C38207a.m157414j0(this.f140968b, j12);
        }
        C38223l c38223l = new C38223l();
        C38223l c38223l2 = this.f140968b;
        c38223l2.m157679l0(c38223l, 0L, Math.min(32, c38223l2.size()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f140968b.size(), j11) + " content=" + c38223l.mo157139I().hex() + C36700v0.f136546F);
    }

    @Override // okio.BufferedSource
    /* renamed from: Z */
    public boolean mo157148Z(long j11, @NotNull ByteString bytes, int i11, int i12) {
        C35645f0.m144276p(bytes, "bytes");
        if (this.f140969c) {
            throw new IllegalStateException("closed");
        }
        if (j11 < 0 || i11 < 0 || i12 < 0 || bytes.size() - i11 < i12) {
            return false;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            long j12 = i13 + j11;
            if (!request(1 + j12) || this.f140968b.m157685s0(j12) != bytes.getByte(i11 + i13)) {
                return false;
            }
        }
        return true;
    }

    @Override // okio.BufferedSource
    /* renamed from: c */
    public long mo157151c(@NotNull ByteString bytes, long j11) throws IOException {
        C35645f0.m144276p(bytes, "bytes");
        if (this.f140969c) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long jMo157151c = this.f140968b.mo157151c(bytes, j11);
            if (jMo157151c != -1) {
                return jMo157151c;
            }
            long size = this.f140968b.size();
            if (this.f140967a.read(this.f140968b, 8192L) == -1) {
                return -1L;
            }
            j11 = Math.max(j11, (size - bytes.size()) + 1);
        }
    }

    @Override // okio.InterfaceC38198g1, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f140969c) {
            return;
        }
        this.f140969c = true;
        this.f140967a.close();
        this.f140968b.clear();
    }

    @Override // okio.BufferedSource
    /* renamed from: d */
    public long mo157152d(@NotNull ByteString bytes) {
        C35645f0.m144276p(bytes, "bytes");
        return mo157151c(bytes, 0L);
    }

    @Override // okio.BufferedSource
    /* renamed from: d0 */
    public boolean mo157153d0() {
        if (this.f140969c) {
            throw new IllegalStateException("closed");
        }
        return this.f140968b.mo157153d0() && this.f140967a.read(this.f140968b, 8192L) == -1;
    }

    @Override // okio.BufferedSource
    /* renamed from: e0 */
    public long mo157155e0() throws EOFException {
        byte bM157685s0;
        mo157150b0(1L);
        long j11 = 0;
        while (true) {
            long j12 = j11 + 1;
            if (!request(j12)) {
                break;
            }
            bM157685s0 = this.f140968b.m157685s0(j11);
            if ((bM157685s0 < 48 || bM157685s0 > 57) && !(j11 == 0 && bM157685s0 == 45)) {
                break;
            }
            j11 = j12;
        }
        if (j11 == 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Expected a digit or '-' but was 0x");
            String string = Integer.toString(bM157685s0, C36661c.m149711a(C36661c.m149711a(16)));
            C35645f0.m144275o(string, "toString(this, checkRadix(radix))");
            sb2.append(string);
            throw new NumberFormatException(sb2.toString());
        }
        return this.f140968b.mo157155e0();
    }

    @Override // okio.BufferedSource
    /* renamed from: f */
    public long mo157156f(@NotNull ByteString targetBytes) {
        C35645f0.m144276p(targetBytes, "targetBytes");
        return mo157164u(targetBytes, 0L);
    }

    @Override // okio.BufferedSource
    @NotNull
    public C38223l getBuffer() {
        return this.f140968b;
    }

    @Override // okio.BufferedSource
    /* renamed from: h0 */
    public int mo157157h0() throws EOFException {
        mo157150b0(4L);
        return this.f140968b.mo157157h0();
    }

    @Override // okio.BufferedSource
    @NotNull
    public InputStream inputStream() {
        return new a();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f140969c;
    }

    @Override // okio.BufferedSource
    @NotNull
    /* renamed from: k */
    public C38223l mo157158k() {
        return this.f140968b;
    }

    @Override // okio.BufferedSource
    /* renamed from: k0 */
    public int mo157159k0(@NotNull C38245v0 options) throws EOFException {
        C35645f0.m144276p(options, "options");
        if (this.f140969c) {
            throw new IllegalStateException("closed");
        }
        do {
            int iM157418l0 = C38207a.m157418l0(this.f140968b, options, true);
            if (iM157418l0 != -2) {
                if (iM157418l0 == -1) {
                    return -1;
                }
                this.f140968b.skip(options.m157844i()[iM157418l0].size());
                return iM157418l0;
            }
        } while (this.f140967a.read(this.f140968b, 8192L) != -1);
        return -1;
    }

    @Override // okio.BufferedSource
    @Nullable
    /* renamed from: m */
    public String mo157160m() {
        long jMo157165x = mo157165x((byte) 10);
        if (jMo157165x != -1) {
            return C38207a.m157414j0(this.f140968b, jMo157165x);
        }
        if (this.f140968b.size() != 0) {
            return mo157166y(this.f140968b.size());
        }
        return null;
    }

    @Override // okio.BufferedSource
    /* renamed from: n */
    public boolean mo157161n(long j11, @NotNull ByteString bytes) {
        C35645f0.m144276p(bytes, "bytes");
        return mo157148Z(j11, bytes, 0, bytes.size());
    }

    @Override // okio.BufferedSource
    @NotNull
    public BufferedSource peek() {
        return C38239s0.m157770e(new C38251y0(this));
    }

    @Override // okio.BufferedSource
    /* renamed from: r */
    public short mo157162r() throws EOFException {
        mo157150b0(2L);
        return this.f140968b.mo157162r();
    }

    @Override // okio.InterfaceC38198g1
    public long read(@NotNull C38223l sink, long j11) {
        C35645f0.m144276p(sink, "sink");
        if (j11 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j11).toString());
        }
        if (this.f140969c) {
            throw new IllegalStateException("closed");
        }
        if (this.f140968b.size() == 0 && this.f140967a.read(this.f140968b, 8192L) == -1) {
            return -1L;
        }
        return this.f140968b.read(sink, Math.min(j11, this.f140968b.size()));
    }

    @Override // okio.BufferedSource
    public byte readByte() throws EOFException {
        mo157150b0(1L);
        return this.f140968b.readByte();
    }

    @Override // okio.BufferedSource
    public void readFully(@NotNull byte[] sink) throws EOFException {
        C35645f0.m144276p(sink, "sink");
        try {
            mo157150b0(sink.length);
            this.f140968b.readFully(sink);
        } catch (EOFException e11) {
            int i11 = 0;
            while (this.f140968b.size() > 0) {
                C38223l c38223l = this.f140968b;
                int i12 = c38223l.read(sink, i11, (int) c38223l.size());
                if (i12 == -1) {
                    throw new AssertionError();
                }
                i11 += i12;
            }
            throw e11;
        }
    }

    @Override // okio.BufferedSource
    public int readInt() throws EOFException {
        mo157150b0(4L);
        return this.f140968b.readInt();
    }

    @Override // okio.BufferedSource
    public long readLong() throws EOFException {
        mo157150b0(8L);
        return this.f140968b.readLong();
    }

    @Override // okio.BufferedSource
    public short readShort() throws EOFException {
        mo157150b0(2L);
        return this.f140968b.readShort();
    }

    @Override // okio.BufferedSource
    public boolean request(long j11) {
        if (j11 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j11).toString());
        }
        if (this.f140969c) {
            throw new IllegalStateException("closed");
        }
        while (this.f140968b.size() < j11) {
            if (this.f140967a.read(this.f140968b, 8192L) == -1) {
                return false;
            }
        }
        return true;
    }

    @Override // okio.BufferedSource
    /* renamed from: s */
    public long mo157163s() throws EOFException {
        mo157150b0(8L);
        return this.f140968b.mo157163s();
    }

    @Override // okio.BufferedSource
    public void skip(long j11) throws IOException {
        if (this.f140969c) {
            throw new IllegalStateException("closed");
        }
        while (j11 > 0) {
            if (this.f140968b.size() == 0 && this.f140967a.read(this.f140968b, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j11, this.f140968b.size());
            this.f140968b.skip(jMin);
            j11 -= jMin;
        }
    }

    @Override // okio.InterfaceC38198g1
    @NotNull
    public C38204i1 timeout() {
        return this.f140967a.timeout();
    }

    @NotNull
    public String toString() {
        return "buffer(" + this.f140967a + ')';
    }

    @Override // okio.BufferedSource
    /* renamed from: u */
    public long mo157164u(@NotNull ByteString targetBytes, long j11) {
        C35645f0.m144276p(targetBytes, "targetBytes");
        if (this.f140969c) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long jMo157164u = this.f140968b.mo157164u(targetBytes, j11);
            if (jMo157164u != -1) {
                return jMo157164u;
            }
            long size = this.f140968b.size();
            if (this.f140967a.read(this.f140968b, 8192L) == -1) {
                return -1L;
            }
            j11 = Math.max(j11, size);
        }
    }

    @Override // okio.BufferedSource
    /* renamed from: x */
    public long mo157165x(byte b11) {
        return mo157145S(b11, 0L, Long.MAX_VALUE);
    }

    @Override // okio.BufferedSource
    @NotNull
    /* renamed from: a0 */
    public byte[] mo157149a0(long j11) throws EOFException {
        mo157150b0(j11);
        return this.f140968b.mo157149a0(j11);
    }

    @Override // okio.BufferedSource
    /* renamed from: b0 */
    public void mo157150b0(long j11) throws EOFException {
        if (request(j11)) {
        } else {
            throw new EOFException();
        }
    }

    @Override // okio.BufferedSource
    @NotNull
    /* renamed from: y */
    public String mo157166y(long j11) throws EOFException {
        mo157150b0(j11);
        return this.f140968b.mo157166y(j11);
    }

    @Override // okio.BufferedSource
    @NotNull
    /* renamed from: z */
    public ByteString mo157167z(long j11) throws EOFException {
        mo157150b0(j11);
        return this.f140968b.mo157167z(j11);
    }

    @Override // okio.BufferedSource
    @NotNull
    /* renamed from: Y */
    public String mo157147Y() {
        return mo157146U(Long.MAX_VALUE);
    }

    @Override // okio.BufferedSource
    /* renamed from: e */
    public long mo157154e(byte b11, long j11) {
        return mo157145S(b11, j11, Long.MAX_VALUE);
    }

    @Override // okio.BufferedSource
    public int read(@NotNull byte[] sink, int i11, int i12) {
        C35645f0.m144276p(sink, "sink");
        long j11 = i12;
        C38202i.m157313e(sink.length, i11, j11);
        if (this.f140968b.size() == 0 && this.f140967a.read(this.f140968b, 8192L) == -1) {
            return -1;
        }
        return this.f140968b.read(sink, i11, (int) Math.min(j11, this.f140968b.size()));
    }

    /* renamed from: g */
    public static /* synthetic */ void m157252g() {
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(@NotNull ByteBuffer sink) {
        C35645f0.m144276p(sink, "sink");
        if (this.f140968b.size() == 0 && this.f140967a.read(this.f140968b, 8192L) == -1) {
            return -1;
        }
        return this.f140968b.read(sink);
    }
}
