package okio.internal;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.SecureStorageProvider;
import java.io.EOFException;
import java.io.IOException;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.text.C36661c;
import kotlin.text.C36700v0;
import okio.BufferedSource;
import okio.ByteString;
import okio.C38183b1;
import okio.C38202i;
import okio.C38204i1;
import okio.C38223l;
import okio.C38239s0;
import okio.C38245v0;
import okio.C38251y0;
import okio.InterfaceC38192e1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nRealBufferedSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealBufferedSource.kt\nokio/internal/-RealBufferedSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 RealBufferedSource.kt\nokio/RealBufferedSource\n+ 4 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,402:1\n1#2:403\n62#3:404\n62#3:405\n62#3:406\n62#3:407\n62#3:408\n62#3:409\n62#3:410\n62#3:411\n62#3:412\n62#3:413\n62#3:414\n62#3:415\n62#3:416\n62#3:417\n62#3:418\n62#3:419\n62#3:420\n62#3:421\n62#3:422\n62#3:423\n62#3:424\n62#3:425\n62#3:426\n62#3:428\n62#3:429\n62#3:430\n62#3:431\n62#3:432\n62#3:433\n62#3:434\n62#3:435\n62#3:436\n62#3:437\n62#3:438\n62#3:439\n62#3:440\n62#3:441\n62#3:442\n62#3:443\n62#3:444\n62#3:445\n62#3:446\n62#3:447\n62#3:449\n62#3:450\n62#3:451\n62#3:452\n62#3:453\n62#3:454\n62#3:455\n62#3:456\n62#3:457\n62#3:458\n62#3:459\n62#3:460\n62#3:461\n62#3:462\n62#3:463\n62#3:464\n62#3:465\n62#3:466\n62#3:467\n62#3:468\n62#3:469\n62#3:470\n62#3:471\n62#3:472\n62#3:473\n62#3:474\n62#3:475\n89#4:427\n89#4:448\n*S KotlinDebug\n*F\n+ 1 RealBufferedSource.kt\nokio/internal/-RealBufferedSource\n*L\n41#1:404\n42#1:405\n46#1:406\n47#1:407\n52#1:408\n62#1:409\n63#1:410\n70#1:411\n74#1:412\n75#1:413\n80#1:414\n87#1:415\n94#1:416\n99#1:417\n107#1:418\n108#1:419\n113#1:420\n122#1:421\n123#1:422\n130#1:423\n136#1:424\n137#1:425\n141#1:426\n142#1:428\n150#1:429\n154#1:430\n159#1:431\n160#1:432\n163#1:433\n166#1:434\n167#1:435\n168#1:436\n174#1:437\n175#1:438\n180#1:439\n187#1:440\n188#1:441\n193#1:442\n201#1:443\n203#1:444\n204#1:445\n206#1:446\n209#1:447\n211#1:449\n219#1:450\n226#1:451\n231#1:452\n236#1:453\n241#1:454\n246#1:455\n251#1:456\n256#1:457\n264#1:458\n275#1:459\n283#1:460\n297#1:461\n304#1:462\n307#1:463\n308#1:464\n319#1:465\n324#1:466\n325#1:467\n338#1:468\n341#1:469\n342#1:470\n354#1:471\n357#1:472\n358#1:473\n383#1:474\n396#1:475\n141#1:427\n209#1:448\n*E\n"})
@InterfaceC38925j(name = "-RealBufferedSource")
/* renamed from: okio.internal.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38211e {
    @NotNull
    /* renamed from: A */
    public static final String m157539A(@NotNull C38183b1 c38183b1, long j11) throws EOFException {
        C35645f0.m144276p(c38183b1, "<this>");
        c38183b1.mo157150b0(j11);
        return c38183b1.f140968b.mo157166y(j11);
    }

    /* renamed from: B */
    public static final int m157540B(@NotNull C38183b1 c38183b1) throws EOFException {
        C35645f0.m144276p(c38183b1, "<this>");
        c38183b1.mo157150b0(1L);
        byte bM157685s0 = c38183b1.f140968b.m157685s0(0L);
        if ((bM157685s0 & SecureStorageProvider.INS_CREATE_SS_ENTRY) == 192) {
            c38183b1.mo157150b0(2L);
        } else if ((bM157685s0 & InterfaceC3877j.a.f7822b0) == 224) {
            c38183b1.mo157150b0(3L);
        } else if ((bM157685s0 & 248) == 240) {
            c38183b1.mo157150b0(4L);
        }
        return c38183b1.f140968b.mo157138G();
    }

    @Nullable
    /* renamed from: C */
    public static final String m157541C(@NotNull C38183b1 c38183b1) {
        C35645f0.m144276p(c38183b1, "<this>");
        long jMo157165x = c38183b1.mo157165x((byte) 10);
        if (jMo157165x != -1) {
            return C38207a.m157414j0(c38183b1.f140968b, jMo157165x);
        }
        if (c38183b1.f140968b.size() != 0) {
            return c38183b1.mo157166y(c38183b1.f140968b.size());
        }
        return null;
    }

    @NotNull
    /* renamed from: D */
    public static final String m157542D(@NotNull C38183b1 c38183b1, long j11) throws EOFException {
        C35645f0.m144276p(c38183b1, "<this>");
        if (j11 < 0) {
            throw new IllegalArgumentException(("limit < 0: " + j11).toString());
        }
        long j12 = j11 == Long.MAX_VALUE ? Long.MAX_VALUE : j11 + 1;
        long jMo157145S = c38183b1.mo157145S((byte) 10, 0L, j12);
        if (jMo157145S != -1) {
            return C38207a.m157414j0(c38183b1.f140968b, jMo157145S);
        }
        if (j12 < Long.MAX_VALUE && c38183b1.request(j12) && c38183b1.f140968b.m157685s0(j12 - 1) == 13 && c38183b1.request(1 + j12) && c38183b1.f140968b.m157685s0(j12) == 10) {
            return C38207a.m157414j0(c38183b1.f140968b, j12);
        }
        C38223l c38223l = new C38223l();
        C38223l c38223l2 = c38183b1.f140968b;
        c38223l2.m157679l0(c38223l, 0L, Math.min(32, c38223l2.size()));
        throw new EOFException("\\n not found: limit=" + Math.min(c38183b1.f140968b.size(), j11) + " content=" + c38223l.mo157139I().hex() + C36700v0.f136546F);
    }

    /* renamed from: E */
    public static final boolean m157543E(@NotNull C38183b1 c38183b1, long j11) {
        C35645f0.m144276p(c38183b1, "<this>");
        if (j11 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j11).toString());
        }
        if (c38183b1.f140969c) {
            throw new IllegalStateException("closed");
        }
        while (c38183b1.f140968b.size() < j11) {
            if (c38183b1.f140967a.read(c38183b1.f140968b, 8192L) == -1) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: F */
    public static final void m157544F(@NotNull C38183b1 c38183b1, long j11) throws EOFException {
        C35645f0.m144276p(c38183b1, "<this>");
        if (!c38183b1.request(j11)) {
            throw new EOFException();
        }
    }

    /* renamed from: G */
    public static final int m157545G(@NotNull C38183b1 c38183b1, @NotNull C38245v0 options) throws EOFException {
        C35645f0.m144276p(c38183b1, "<this>");
        C35645f0.m144276p(options, "options");
        if (c38183b1.f140969c) {
            throw new IllegalStateException("closed");
        }
        do {
            int iM157418l0 = C38207a.m157418l0(c38183b1.f140968b, options, true);
            if (iM157418l0 != -2) {
                if (iM157418l0 == -1) {
                    return -1;
                }
                c38183b1.f140968b.skip(options.m157844i()[iM157418l0].size());
                return iM157418l0;
            }
        } while (c38183b1.f140967a.read(c38183b1.f140968b, 8192L) != -1);
        return -1;
    }

    /* renamed from: H */
    public static final void m157546H(@NotNull C38183b1 c38183b1, long j11) throws EOFException {
        C35645f0.m144276p(c38183b1, "<this>");
        if (c38183b1.f140969c) {
            throw new IllegalStateException("closed");
        }
        while (j11 > 0) {
            if (c38183b1.f140968b.size() == 0 && c38183b1.f140967a.read(c38183b1.f140968b, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j11, c38183b1.f140968b.size());
            c38183b1.f140968b.skip(jMin);
            j11 -= jMin;
        }
    }

    @NotNull
    /* renamed from: I */
    public static final C38204i1 m157547I(@NotNull C38183b1 c38183b1) {
        C35645f0.m144276p(c38183b1, "<this>");
        return c38183b1.f140967a.timeout();
    }

    @NotNull
    /* renamed from: J */
    public static final String m157548J(@NotNull C38183b1 c38183b1) {
        C35645f0.m144276p(c38183b1, "<this>");
        return "buffer(" + c38183b1.f140967a + ')';
    }

    /* renamed from: a */
    public static final void m157549a(@NotNull C38183b1 c38183b1) throws IOException {
        C35645f0.m144276p(c38183b1, "<this>");
        if (c38183b1.f140969c) {
            return;
        }
        c38183b1.f140969c = true;
        c38183b1.f140967a.close();
        c38183b1.f140968b.clear();
    }

    /* renamed from: b */
    public static final boolean m157550b(@NotNull C38183b1 c38183b1) {
        C35645f0.m144276p(c38183b1, "<this>");
        if (c38183b1.f140969c) {
            throw new IllegalStateException("closed");
        }
        return c38183b1.f140968b.mo157153d0() && c38183b1.f140967a.read(c38183b1.f140968b, 8192L) == -1;
    }

    /* renamed from: c */
    public static final long m157551c(@NotNull C38183b1 c38183b1, byte b11, long j11, long j12) {
        C35645f0.m144276p(c38183b1, "<this>");
        if (c38183b1.f140969c) {
            throw new IllegalStateException("closed");
        }
        if (0 > j11 || j11 > j12) {
            throw new IllegalArgumentException(("fromIndex=" + j11 + " toIndex=" + j12).toString());
        }
        long jMax = j11;
        while (jMax < j12) {
            byte b12 = b11;
            long j13 = j12;
            long jMo157145S = c38183b1.f140968b.mo157145S(b12, jMax, j13);
            if (jMo157145S != -1) {
                return jMo157145S;
            }
            long size = c38183b1.f140968b.size();
            if (size >= j13 || c38183b1.f140967a.read(c38183b1.f140968b, 8192L) == -1) {
                break;
            }
            jMax = Math.max(jMax, size);
            b11 = b12;
            j12 = j13;
        }
        return -1L;
    }

    /* renamed from: d */
    public static final long m157552d(@NotNull C38183b1 c38183b1, @NotNull ByteString bytes, long j11) throws IOException {
        C35645f0.m144276p(c38183b1, "<this>");
        C35645f0.m144276p(bytes, "bytes");
        if (c38183b1.f140969c) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long jMo157151c = c38183b1.f140968b.mo157151c(bytes, j11);
            if (jMo157151c != -1) {
                return jMo157151c;
            }
            long size = c38183b1.f140968b.size();
            if (c38183b1.f140967a.read(c38183b1.f140968b, 8192L) == -1) {
                return -1L;
            }
            j11 = Math.max(j11, (size - bytes.size()) + 1);
        }
    }

    /* renamed from: e */
    public static final long m157553e(@NotNull C38183b1 c38183b1, @NotNull ByteString targetBytes, long j11) {
        C35645f0.m144276p(c38183b1, "<this>");
        C35645f0.m144276p(targetBytes, "targetBytes");
        if (c38183b1.f140969c) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long jMo157164u = c38183b1.f140968b.mo157164u(targetBytes, j11);
            if (jMo157164u != -1) {
                return jMo157164u;
            }
            long size = c38183b1.f140968b.size();
            if (c38183b1.f140967a.read(c38183b1.f140968b, 8192L) == -1) {
                return -1L;
            }
            j11 = Math.max(j11, size);
        }
    }

    @NotNull
    /* renamed from: f */
    public static final BufferedSource m157554f(@NotNull C38183b1 c38183b1) {
        C35645f0.m144276p(c38183b1, "<this>");
        return C38239s0.m157770e(new C38251y0(c38183b1));
    }

    /* renamed from: g */
    public static final boolean m157555g(@NotNull C38183b1 c38183b1, long j11, @NotNull ByteString bytes, int i11, int i12) {
        C35645f0.m144276p(c38183b1, "<this>");
        C35645f0.m144276p(bytes, "bytes");
        if (c38183b1.f140969c) {
            throw new IllegalStateException("closed");
        }
        if (j11 < 0 || i11 < 0 || i12 < 0 || bytes.size() - i11 < i12) {
            return false;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            long j12 = i13 + j11;
            if (!c38183b1.request(1 + j12) || c38183b1.f140968b.m157685s0(j12) != bytes.getByte(i11 + i13)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: h */
    public static final int m157556h(@NotNull C38183b1 c38183b1, @NotNull byte[] sink, int i11, int i12) {
        C35645f0.m144276p(c38183b1, "<this>");
        C35645f0.m144276p(sink, "sink");
        long j11 = i12;
        C38202i.m157313e(sink.length, i11, j11);
        if (c38183b1.f140968b.size() == 0 && c38183b1.f140967a.read(c38183b1.f140968b, 8192L) == -1) {
            return -1;
        }
        return c38183b1.f140968b.read(sink, i11, (int) Math.min(j11, c38183b1.f140968b.size()));
    }

    /* renamed from: i */
    public static final long m157557i(@NotNull C38183b1 c38183b1, @NotNull C38223l sink, long j11) {
        C35645f0.m144276p(c38183b1, "<this>");
        C35645f0.m144276p(sink, "sink");
        if (j11 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j11).toString());
        }
        if (c38183b1.f140969c) {
            throw new IllegalStateException("closed");
        }
        if (c38183b1.f140968b.size() == 0 && c38183b1.f140967a.read(c38183b1.f140968b, 8192L) == -1) {
            return -1L;
        }
        return c38183b1.f140968b.read(sink, Math.min(j11, c38183b1.f140968b.size()));
    }

    /* renamed from: j */
    public static final long m157558j(@NotNull C38183b1 c38183b1, @NotNull InterfaceC38192e1 sink) throws IOException {
        C35645f0.m144276p(c38183b1, "<this>");
        C35645f0.m144276p(sink, "sink");
        long j11 = 0;
        while (c38183b1.f140967a.read(c38183b1.f140968b, 8192L) != -1) {
            long jM157682q = c38183b1.f140968b.m157682q();
            if (jM157682q > 0) {
                j11 += jM157682q;
                sink.write(c38183b1.f140968b, jM157682q);
            }
        }
        if (c38183b1.f140968b.size() <= 0) {
            return j11;
        }
        long size = j11 + c38183b1.f140968b.size();
        C38223l c38223l = c38183b1.f140968b;
        sink.write(c38223l, c38223l.size());
        return size;
    }

    /* renamed from: k */
    public static final byte m157559k(@NotNull C38183b1 c38183b1) throws EOFException {
        C35645f0.m144276p(c38183b1, "<this>");
        c38183b1.mo157150b0(1L);
        return c38183b1.f140968b.readByte();
    }

    @NotNull
    /* renamed from: l */
    public static final byte[] m157560l(@NotNull C38183b1 c38183b1) throws IOException {
        C35645f0.m144276p(c38183b1, "<this>");
        c38183b1.f140968b.mo157239X(c38183b1.f140967a);
        return c38183b1.f140968b.mo157136B();
    }

    @NotNull
    /* renamed from: m */
    public static final byte[] m157561m(@NotNull C38183b1 c38183b1, long j11) throws EOFException {
        C35645f0.m144276p(c38183b1, "<this>");
        c38183b1.mo157150b0(j11);
        return c38183b1.f140968b.mo157149a0(j11);
    }

    @NotNull
    /* renamed from: n */
    public static final ByteString m157562n(@NotNull C38183b1 c38183b1) throws IOException {
        C35645f0.m144276p(c38183b1, "<this>");
        c38183b1.f140968b.mo157239X(c38183b1.f140967a);
        return c38183b1.f140968b.mo157139I();
    }

    @NotNull
    /* renamed from: o */
    public static final ByteString m157563o(@NotNull C38183b1 c38183b1, long j11) throws EOFException {
        C35645f0.m144276p(c38183b1, "<this>");
        c38183b1.mo157150b0(j11);
        return c38183b1.f140968b.mo157167z(j11);
    }

    /* renamed from: p */
    public static final long m157564p(@NotNull C38183b1 c38183b1) throws EOFException {
        byte bM157685s0;
        C35645f0.m144276p(c38183b1, "<this>");
        c38183b1.mo157150b0(1L);
        long j11 = 0;
        while (true) {
            long j12 = j11 + 1;
            if (!c38183b1.request(j12)) {
                break;
            }
            bM157685s0 = c38183b1.f140968b.m157685s0(j11);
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
        return c38183b1.f140968b.mo157155e0();
    }

    /* renamed from: q */
    public static final void m157565q(@NotNull C38183b1 c38183b1, @NotNull C38223l sink, long j11) throws IOException {
        C35645f0.m144276p(c38183b1, "<this>");
        C35645f0.m144276p(sink, "sink");
        try {
            c38183b1.mo157150b0(j11);
            c38183b1.f140968b.mo157144R(sink, j11);
        } catch (EOFException e11) {
            sink.mo157239X(c38183b1.f140968b);
            throw e11;
        }
    }

    /* renamed from: r */
    public static final void m157566r(@NotNull C38183b1 c38183b1, @NotNull byte[] sink) throws EOFException {
        C35645f0.m144276p(c38183b1, "<this>");
        C35645f0.m144276p(sink, "sink");
        try {
            c38183b1.mo157150b0(sink.length);
            c38183b1.f140968b.readFully(sink);
        } catch (EOFException e11) {
            int i11 = 0;
            while (c38183b1.f140968b.size() > 0) {
                C38223l c38223l = c38183b1.f140968b;
                int i12 = c38223l.read(sink, i11, (int) c38223l.size());
                if (i12 == -1) {
                    throw new AssertionError();
                }
                i11 += i12;
            }
            throw e11;
        }
    }

    /* renamed from: s */
    public static final long m157567s(@NotNull C38183b1 c38183b1) throws EOFException {
        byte bM157685s0;
        C35645f0.m144276p(c38183b1, "<this>");
        c38183b1.mo157150b0(1L);
        int i11 = 0;
        while (true) {
            int i12 = i11 + 1;
            if (!c38183b1.request(i12)) {
                break;
            }
            bM157685s0 = c38183b1.f140968b.m157685s0(i11);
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
        return c38183b1.f140968b.mo157143O();
    }

    /* renamed from: t */
    public static final int m157568t(@NotNull C38183b1 c38183b1) throws EOFException {
        C35645f0.m144276p(c38183b1, "<this>");
        c38183b1.mo157150b0(4L);
        return c38183b1.f140968b.readInt();
    }

    /* renamed from: u */
    public static final int m157569u(@NotNull C38183b1 c38183b1) throws EOFException {
        C35645f0.m144276p(c38183b1, "<this>");
        c38183b1.mo157150b0(4L);
        return c38183b1.f140968b.mo157157h0();
    }

    /* renamed from: v */
    public static final long m157570v(@NotNull C38183b1 c38183b1) throws EOFException {
        C35645f0.m144276p(c38183b1, "<this>");
        c38183b1.mo157150b0(8L);
        return c38183b1.f140968b.readLong();
    }

    /* renamed from: w */
    public static final long m157571w(@NotNull C38183b1 c38183b1) throws EOFException {
        C35645f0.m144276p(c38183b1, "<this>");
        c38183b1.mo157150b0(8L);
        return c38183b1.f140968b.mo157163s();
    }

    /* renamed from: x */
    public static final short m157572x(@NotNull C38183b1 c38183b1) throws EOFException {
        C35645f0.m144276p(c38183b1, "<this>");
        c38183b1.mo157150b0(2L);
        return c38183b1.f140968b.readShort();
    }

    /* renamed from: y */
    public static final short m157573y(@NotNull C38183b1 c38183b1) throws EOFException {
        C35645f0.m144276p(c38183b1, "<this>");
        c38183b1.mo157150b0(2L);
        return c38183b1.f140968b.mo157162r();
    }

    @NotNull
    /* renamed from: z */
    public static final String m157574z(@NotNull C38183b1 c38183b1) throws IOException {
        C35645f0.m144276p(c38183b1, "<this>");
        c38183b1.f140968b.mo157239X(c38183b1.f140967a);
        return c38183b1.f140968b.mo157140K();
    }
}
