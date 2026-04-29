package okio;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.SecureStorageProvider;
import e80.C32752f0;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.collections.C35407q;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.text.C36665e;
import kotlin.text.C36700v0;
import okhttp3.internal.connection.RealConnection;
import okio.internal.C38207a;
import org.easydarwin.util.C38398C;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import p50.InterfaceC38925j;
import p50.InterfaceC38926k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Buffer.kt\nokio/Buffer\n+ 2 Util.kt\nokio/-SegmentedByteString\n+ 3 Buffer.kt\nokio/internal/-Buffer\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,641:1\n89#2:642\n86#2:675\n86#2:677\n74#2:737\n74#2:763\n83#2:802\n77#2:813\n89#2:1003\n74#2:1018\n86#2:1122\n89#2:1615\n244#3,32:643\n279#3,10:678\n292#3,18:688\n414#3,2:706\n112#3:708\n416#3:709\n114#3,18:710\n313#3,9:728\n322#3,15:738\n340#3,10:753\n350#3,3:764\n348#3,25:767\n376#3,10:792\n386#3:803\n384#3,9:804\n393#3,7:814\n391#3,20:821\n682#3,60:841\n745#3,56:901\n803#3:957\n806#3:958\n807#3,6:960\n817#3,7:966\n827#3,6:973\n835#3,5:979\n867#3,6:984\n877#3:990\n878#3,11:992\n889#3,5:1004\n898#3,9:1009\n908#3,61:1019\n633#3:1080\n636#3:1081\n637#3,5:1083\n644#3:1088\n647#3,7:1089\n656#3,20:1096\n420#3:1116\n423#3,5:1117\n428#3,10:1123\n439#3,7:1133\n444#3,2:1140\n973#3:1142\n974#3,87:1144\n1064#3,48:1231\n603#3:1279\n610#3,21:1280\n1115#3,7:1301\n1125#3,7:1308\n1135#3,4:1315\n1142#3,8:1319\n1153#3,10:1327\n1166#3,14:1337\n449#3,91:1351\n543#3,40:1442\n586#3:1482\n588#3,13:1484\n1183#3:1497\n1234#3:1498\n1235#3,39:1500\n1276#3,2:1539\n1278#3,4:1542\n1285#3,3:1546\n1289#3,4:1550\n112#3:1554\n1293#3,22:1555\n114#3,18:1577\n1319#3,2:1595\n1321#3,3:1598\n112#3:1601\n1324#3,13:1602\n1337#3,13:1616\n114#3,18:1629\n1354#3,2:1647\n1357#3:1650\n112#3:1651\n1358#3,50:1652\n114#3,18:1702\n1417#3,14:1720\n1434#3,32:1734\n1469#3,12:1766\n1484#3,18:1778\n1506#3:1796\n1507#3:1798\n1512#3,34:1799\n1#4:676\n1#4:959\n1#4:991\n1#4:1082\n1#4:1143\n1#4:1483\n1#4:1499\n1#4:1541\n1#4:1549\n1#4:1597\n1#4:1649\n1#4:1797\n*S KotlinDebug\n*F\n+ 1 Buffer.kt\nokio/Buffer\n*L\n167#1:642\n197#1:675\n235#1:677\n261#1:737\n264#1:763\n267#1:802\n267#1:813\n335#1:1003\n338#1:1018\n374#1:1122\n483#1:1615\n181#1:643,32\n252#1:678,10\n255#1:688,18\n258#1:706,2\n258#1:708\n258#1:709\n258#1:710,18\n261#1:728,9\n261#1:738,15\n264#1:753,10\n264#1:764,3\n264#1:767,25\n267#1:792,10\n267#1:803\n267#1:804,9\n267#1:814,7\n267#1:821,20\n279#1:841,60\n282#1:901,56\n284#1:957\n287#1:958\n287#1:960,6\n289#1:966,7\n292#1:973,6\n295#1:979,5\n329#1:984,6\n335#1:990\n335#1:992,11\n335#1:1004,5\n338#1:1009,9\n338#1:1019,61\n340#1:1080\n343#1:1081\n343#1:1083,5\n345#1:1088\n348#1:1089,7\n351#1:1096,20\n371#1:1116\n374#1:1117,5\n374#1:1123,10\n376#1:1133,7\n379#1:1140,2\n384#1:1142\n384#1:1144,87\n387#1:1231,48\n410#1:1279\n416#1:1280,21\n437#1:1301,7\n441#1:1308,7\n443#1:1315,4\n445#1:1319,8\n449#1:1327,10\n453#1:1337,14\n457#1:1351,91\n460#1:1442,40\n463#1:1482\n463#1:1484,13\n465#1:1497\n465#1:1498\n465#1:1500,39\n467#1:1539,2\n467#1:1542,4\n477#1:1546,3\n477#1:1550,4\n477#1:1554\n477#1:1555,22\n477#1:1577,18\n483#1:1595,2\n483#1:1598,3\n483#1:1601\n483#1:1602,13\n483#1:1616,13\n483#1:1629,18\n488#1:1647,2\n488#1:1650\n488#1:1651\n488#1:1652,50\n488#1:1702,18\n498#1:1720,14\n568#1:1734,32\n570#1:1766,12\n578#1:1778,18\n586#1:1796\n586#1:1798\n588#1:1799,34\n287#1:959\n335#1:991\n343#1:1082\n384#1:1143\n463#1:1483\n465#1:1499\n467#1:1541\n477#1:1549\n483#1:1597\n488#1:1649\n586#1:1797\n*E\n"})
/* renamed from: okio.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38223l implements BufferedSource, InterfaceC38226m, Cloneable, ByteChannel {

    /* renamed from: a */
    @InterfaceC38922g
    @Nullable
    public C38186c1 f141074a;

    /* renamed from: b */
    public long f141075b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Buffer.kt\nokio/Buffer$UnsafeCursor\n+ 2 Buffer.kt\nokio/internal/-Buffer\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,641:1\n1567#2:642\n1568#2:644\n1572#2:645\n1573#2,68:647\n1644#2:715\n1645#2,32:717\n1677#2,18:750\n1698#2:768\n1699#2,18:770\n1721#2:788\n1723#2,7:790\n1#3:643\n1#3:646\n1#3:716\n1#3:769\n1#3:789\n86#4:749\n*S KotlinDebug\n*F\n+ 1 Buffer.kt\nokio/Buffer$UnsafeCursor\n*L\n628#1:642\n628#1:644\n630#1:645\n630#1:647,68\n632#1:715\n632#1:717,32\n632#1:750,18\n634#1:768\n634#1:770,18\n637#1:788\n637#1:790,7\n628#1:643\n630#1:646\n632#1:716\n634#1:769\n637#1:789\n632#1:749\n*E\n"})
    /* renamed from: okio.l$a */
    public static final class a implements Closeable {

        /* renamed from: a */
        @InterfaceC38922g
        @Nullable
        public C38223l f141076a;

        /* renamed from: b */
        @InterfaceC38922g
        public boolean f141077b;

        /* renamed from: c */
        @Nullable
        public C38186c1 f141078c;

        /* renamed from: e */
        @InterfaceC38922g
        @Nullable
        public byte[] f141080e;

        /* renamed from: d */
        @InterfaceC38922g
        public long f141079d = -1;

        /* renamed from: f */
        @InterfaceC38922g
        public int f141081f = -1;

        /* renamed from: g */
        @InterfaceC38922g
        public int f141082g = -1;

        /* renamed from: i */
        public final long m157697i(long j11) {
            C38223l c38223l = this.f141076a;
            if (c38223l == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (!this.f141077b) {
                throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
            }
            long size = c38223l.size();
            if (j11 <= size) {
                if (j11 < 0) {
                    throw new IllegalArgumentException(("newSize < 0: " + j11).toString());
                }
                long j12 = size - j11;
                while (true) {
                    if (j12 <= 0) {
                        break;
                    }
                    C38186c1 c38186c1 = c38223l.f141074a;
                    C35645f0.m144273m(c38186c1);
                    C38186c1 c38186c12 = c38186c1.f140983g;
                    C35645f0.m144273m(c38186c12);
                    int i11 = c38186c12.f140979c;
                    long j13 = i11 - c38186c12.f140978b;
                    if (j13 > j12) {
                        c38186c12.f140979c = i11 - ((int) j12);
                        break;
                    }
                    c38223l.f141074a = c38186c12.m157266b();
                    C38189d1.m157280d(c38186c12);
                    j12 -= j13;
                }
                m157699p(null);
                this.f141079d = j11;
                this.f141080e = null;
                this.f141081f = -1;
                this.f141082g = -1;
            } else if (j11 > size) {
                long j14 = j11 - size;
                boolean z11 = true;
                for (long j15 = 0; j14 > j15; j15 = 0) {
                    C38186c1 c38186c1M157652N0 = c38223l.m157652N0(1);
                    int iMin = (int) Math.min(j14, 8192 - c38186c1M157652N0.f140979c);
                    c38186c1M157652N0.f140979c += iMin;
                    j14 -= iMin;
                    if (z11) {
                        m157699p(c38186c1M157652N0);
                        this.f141079d = size;
                        this.f141080e = c38186c1M157652N0.f140977a;
                        int i12 = c38186c1M157652N0.f140979c;
                        this.f141081f = i12 - iMin;
                        this.f141082g = i12;
                        z11 = false;
                    }
                }
            }
            c38223l.m157646H0(j11);
            return size;
        }

        /* renamed from: a */
        public final long m157694a(int i11) {
            if (i11 <= 0) {
                throw new IllegalArgumentException(("minByteCount <= 0: " + i11).toString());
            }
            if (i11 > 8192) {
                throw new IllegalArgumentException(("minByteCount > Segment.SIZE: " + i11).toString());
            }
            C38223l c38223l = this.f141076a;
            if (c38223l == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (!this.f141077b) {
                throw new IllegalStateException("expandBuffer() only permitted for read/write buffers");
            }
            long size = c38223l.size();
            C38186c1 c38186c1M157652N0 = c38223l.m157652N0(i11);
            int i12 = 8192 - c38186c1M157652N0.f140979c;
            c38186c1M157652N0.f140979c = 8192;
            long j11 = i12;
            c38223l.m157646H0(size + j11);
            m157699p(c38186c1M157652N0);
            this.f141079d = size;
            this.f141080e = c38186c1M157652N0.f140977a;
            this.f141081f = 8192 - i12;
            this.f141082g = 8192;
            return j11;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f141076a == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            this.f141076a = null;
            m157699p(null);
            this.f141079d = -1L;
            this.f141080e = null;
            this.f141081f = -1;
            this.f141082g = -1;
        }

        @Nullable
        /* renamed from: g */
        public final C38186c1 m157695g() {
            return this.f141078c;
        }

        /* renamed from: h */
        public final int m157696h() {
            long j11 = this.f141079d;
            C38223l c38223l = this.f141076a;
            C35645f0.m144273m(c38223l);
            if (j11 == c38223l.size()) {
                throw new IllegalStateException("no more bytes");
            }
            long j12 = this.f141079d;
            return m157698j(j12 == -1 ? 0L : j12 + (this.f141082g - this.f141081f));
        }

        /* renamed from: j */
        public final int m157698j(long j11) {
            C38186c1 c38186c1M157267c;
            C38223l c38223l = this.f141076a;
            if (c38223l == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (j11 < -1 || j11 > c38223l.size()) {
                throw new ArrayIndexOutOfBoundsException("offset=" + j11 + " > size=" + c38223l.size());
            }
            if (j11 == -1 || j11 == c38223l.size()) {
                m157699p(null);
                this.f141079d = j11;
                this.f141080e = null;
                this.f141081f = -1;
                this.f141082g = -1;
                return -1;
            }
            long size = c38223l.size();
            C38186c1 c38186c1M157695g = c38223l.f141074a;
            long j12 = 0;
            if (m157695g() != null) {
                long j13 = this.f141079d;
                int i11 = this.f141081f;
                C35645f0.m144273m(m157695g());
                long j14 = j13 - (i11 - r9.f140978b);
                if (j14 > j11) {
                    c38186c1M157267c = c38186c1M157695g;
                    c38186c1M157695g = m157695g();
                    size = j14;
                } else {
                    c38186c1M157267c = m157695g();
                    j12 = j14;
                }
            } else {
                c38186c1M157267c = c38186c1M157695g;
            }
            if (size - j11 > j11 - j12) {
                while (true) {
                    C35645f0.m144273m(c38186c1M157267c);
                    int i12 = c38186c1M157267c.f140979c;
                    int i13 = c38186c1M157267c.f140978b;
                    if (j11 < (i12 - i13) + j12) {
                        break;
                    }
                    j12 += i12 - i13;
                    c38186c1M157267c = c38186c1M157267c.f140982f;
                }
            } else {
                while (size > j11) {
                    C35645f0.m144273m(c38186c1M157695g);
                    c38186c1M157695g = c38186c1M157695g.f140983g;
                    C35645f0.m144273m(c38186c1M157695g);
                    size -= c38186c1M157695g.f140979c - c38186c1M157695g.f140978b;
                }
                j12 = size;
                c38186c1M157267c = c38186c1M157695g;
            }
            if (this.f141077b) {
                C35645f0.m144273m(c38186c1M157267c);
                if (c38186c1M157267c.f140980d) {
                    C38186c1 c38186c1M157270f = c38186c1M157267c.m157270f();
                    if (c38223l.f141074a == c38186c1M157267c) {
                        c38223l.f141074a = c38186c1M157270f;
                    }
                    c38186c1M157267c = c38186c1M157267c.m157267c(c38186c1M157270f);
                    C38186c1 c38186c1 = c38186c1M157267c.f140983g;
                    C35645f0.m144273m(c38186c1);
                    c38186c1.m157266b();
                }
            }
            m157699p(c38186c1M157267c);
            this.f141079d = j11;
            C35645f0.m144273m(c38186c1M157267c);
            this.f141080e = c38186c1M157267c.f140977a;
            int i14 = c38186c1M157267c.f140978b + ((int) (j11 - j12));
            this.f141081f = i14;
            int i15 = c38186c1M157267c.f140979c;
            this.f141082g = i15;
            return i15 - i14;
        }

        /* renamed from: p */
        public final void m157699p(@Nullable C38186c1 c38186c1) {
            this.f141078c = c38186c1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Buffer.kt\nokio/Buffer$inputStream$1\n+ 2 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,641:1\n74#2:642\n86#2:643\n*S KotlinDebug\n*F\n+ 1 Buffer.kt\nokio/Buffer$inputStream$1\n*L\n126#1:642\n136#1:643\n*E\n"})
    /* renamed from: okio.l$b */
    public static final class b extends InputStream {
        @Override // java.io.InputStream
        public int read() {
            if (C38223l.this.size() > 0) {
                return C38223l.this.readByte() & 255;
            }
            return -1;
        }

        public b() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(C38223l.this.size(), Integer.MAX_VALUE);
        }

        @NotNull
        public String toString() {
            return C38223l.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(@NotNull byte[] sink, int i11, int i12) {
            C35645f0.m144276p(sink, "sink");
            return C38223l.this.read(sink, i11, i12);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: okio.l$c */
    public static final class c extends OutputStream {
        @Override // java.io.OutputStream
        public void write(int i11) {
            C38223l.this.writeByte(i11);
        }

        public c() {
        }

        @NotNull
        public String toString() {
            return C38223l.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(@NotNull byte[] data, int i11, int i12) {
            C35645f0.m144276p(data, "data");
            C38223l.this.write(data, i11, i12);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }
    }

    @InterfaceC38926k
    @NotNull
    /* renamed from: E0 */
    public final a m157644E0() {
        return m157635G0(this, null, 1, null);
    }

    @NotNull
    /* renamed from: N0 */
    public final C38186c1 m157652N0(int i11) {
        if (i11 < 1 || i11 > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        C38186c1 c38186c1 = this.f141074a;
        if (c38186c1 != null) {
            C35645f0.m144273m(c38186c1);
            C38186c1 c38186c12 = c38186c1.f140983g;
            C35645f0.m144273m(c38186c12);
            return (c38186c12.f140979c + i11 > 8192 || !c38186c12.f140981e) ? c38186c12.m157267c(C38189d1.m157281e()) : c38186c12;
        }
        C38186c1 c38186c1M157281e = C38189d1.m157281e();
        this.f141074a = c38186c1M157281e;
        c38186c1M157281e.f140983g = c38186c1M157281e;
        c38186c1M157281e.f140982f = c38186c1M157281e;
        return c38186c1M157281e;
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    /* renamed from: T0, reason: merged with bridge method [inline-methods] */
    public C38223l writeByte(int i11) {
        C38186c1 c38186c1M157652N0 = m157652N0(1);
        byte[] bArr = c38186c1M157652N0.f140977a;
        int i12 = c38186c1M157652N0.f140979c;
        c38186c1M157652N0.f140979c = i12 + 1;
        bArr[i12] = (byte) i11;
        m157646H0(size() + 1);
        return this;
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    /* renamed from: W0, reason: merged with bridge method [inline-methods] */
    public C38223l writeInt(int i11) {
        C38186c1 c38186c1M157652N0 = m157652N0(4);
        byte[] bArr = c38186c1M157652N0.f140977a;
        int i12 = c38186c1M157652N0.f140979c;
        bArr[i12] = (byte) ((i11 >>> 24) & 255);
        bArr[i12 + 1] = (byte) ((i11 >>> 16) & 255);
        bArr[i12 + 2] = (byte) ((i11 >>> 8) & 255);
        bArr[i12 + 3] = (byte) (i11 & 255);
        c38186c1M157652N0.f140979c = i12 + 4;
        m157646H0(size() + 4);
        return this;
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    /* renamed from: a1, reason: merged with bridge method [inline-methods] */
    public C38223l writeShort(int i11) {
        C38186c1 c38186c1M157652N0 = m157652N0(2);
        byte[] bArr = c38186c1M157652N0.f140977a;
        int i12 = c38186c1M157652N0.f140979c;
        bArr[i12] = (byte) ((i11 >>> 8) & 255);
        bArr[i12 + 1] = (byte) (i11 & 255);
        c38186c1M157652N0.f140979c = i12 + 2;
        m157646H0(size() + 2);
        return this;
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    /* renamed from: b1, reason: merged with bridge method [inline-methods] */
    public C38223l mo157231E(int i11) {
        return writeShort(C38202i.m157325q((short) i11));
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(@NotNull ByteBuffer sink) throws IOException {
        C35645f0.m144276p(sink, "sink");
        C38186c1 c38186c1 = this.f141074a;
        if (c38186c1 == null) {
            return -1;
        }
        int iMin = Math.min(sink.remaining(), c38186c1.f140979c - c38186c1.f140978b);
        sink.put(c38186c1.f140977a, c38186c1.f140978b, iMin);
        int i11 = c38186c1.f140978b + iMin;
        c38186c1.f140978b = i11;
        this.f141075b -= iMin;
        if (i11 == c38186c1.f140979c) {
            this.f141074a = c38186c1.m157266b();
            C38189d1.m157280d(c38186c1);
        }
        return iMin;
    }

    @InterfaceC38926k
    @NotNull
    /* renamed from: y0 */
    public final a m157692y0() {
        return m157634A0(this, null, 1, null);
    }

    /* renamed from: A0 */
    public static /* synthetic */ a m157634A0(C38223l c38223l, a aVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            aVar = C38202i.m157315g();
        }
        return c38223l.m157693z0(aVar);
    }

    /* renamed from: G0 */
    public static /* synthetic */ a m157635G0(C38223l c38223l, a aVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            aVar = C38202i.m157315g();
        }
        return c38223l.m157645F0(aVar);
    }

    /* renamed from: g1 */
    public static /* synthetic */ C38223l m157636g1(C38223l c38223l, OutputStream outputStream, long j11, int i11, Object obj) throws IOException {
        if ((i11 & 2) != 0) {
            j11 = c38223l.f141075b;
        }
        return c38223l.m157672f1(outputStream, j11);
    }

    /* renamed from: m0 */
    public static /* synthetic */ C38223l m157637m0(C38223l c38223l, OutputStream outputStream, long j11, long j12, int i11, Object obj) throws IOException {
        if ((i11 & 2) != 0) {
            j11 = 0;
        }
        long j13 = j11;
        if ((i11 & 4) != 0) {
            j12 = c38223l.f141075b - j13;
        }
        return c38223l.m157671f0(outputStream, j13, j12);
    }

    /* renamed from: n0 */
    public static /* synthetic */ C38223l m157638n0(C38223l c38223l, C38223l c38223l2, long j11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            j11 = 0;
        }
        return c38223l.m157675i0(c38223l2, j11);
    }

    /* renamed from: o0 */
    public static /* synthetic */ C38223l m157639o0(C38223l c38223l, C38223l c38223l2, long j11, long j12, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            j11 = 0;
        }
        return c38223l.m157679l0(c38223l2, j11, j12);
    }

    @NotNull
    /* renamed from: B0 */
    public final C38223l m157640B0(@NotNull InputStream input) throws IOException {
        C35645f0.m144276p(input, "input");
        m157643D0(input, Long.MAX_VALUE, true);
        return this;
    }

    @NotNull
    /* renamed from: C0 */
    public final C38223l m157641C0(@NotNull InputStream input, long j11) throws IOException {
        C35645f0.m144276p(input, "input");
        if (j11 >= 0) {
            m157643D0(input, j11, false);
            return this;
        }
        throw new IllegalArgumentException(("byteCount < 0: " + j11).toString());
    }

    @InterfaceC38926k
    @NotNull
    /* renamed from: D */
    public final C38223l m157642D(@NotNull OutputStream out) throws IOException {
        C35645f0.m144276p(out, "out");
        return m157637m0(this, out, 0L, 0L, 6, null);
    }

    /* renamed from: D0 */
    public final void m157643D0(InputStream inputStream, long j11, boolean z11) throws IOException {
        while (true) {
            if (j11 <= 0 && !z11) {
                return;
            }
            C38186c1 c38186c1M157652N0 = m157652N0(1);
            int i11 = inputStream.read(c38186c1M157652N0.f140977a, c38186c1M157652N0.f140979c, (int) Math.min(j11, 8192 - c38186c1M157652N0.f140979c));
            if (i11 == -1) {
                if (c38186c1M157652N0.f140978b == c38186c1M157652N0.f140979c) {
                    this.f141074a = c38186c1M157652N0.m157266b();
                    C38189d1.m157280d(c38186c1M157652N0);
                }
                if (!z11) {
                    throw new EOFException();
                }
                return;
            }
            c38186c1M157652N0.f140979c += i11;
            long j12 = i11;
            this.f141075b += j12;
            j11 -= j12;
        }
    }

    @Override // okio.BufferedSource
    @NotNull
    /* renamed from: F */
    public String mo157137F(@NotNull Charset charset) {
        C35645f0.m144276p(charset, "charset");
        return mo157141L(this.f141075b, charset);
    }

    @InterfaceC38926k
    @NotNull
    /* renamed from: F0 */
    public final a m157645F0(@NotNull a unsafeCursor) {
        C35645f0.m144276p(unsafeCursor, "unsafeCursor");
        return C38207a.m157374F(this, unsafeCursor);
    }

    /* renamed from: H0 */
    public final void m157646H0(long j11) {
        this.f141075b = j11;
    }

    @NotNull
    /* renamed from: I0 */
    public final ByteString m157647I0() {
        return m157681p0("SHA-1");
    }

    @NotNull
    /* renamed from: J0 */
    public final ByteString m157648J0() {
        return m157681p0("SHA-256");
    }

    @Override // okio.BufferedSource
    @NotNull
    /* renamed from: K */
    public String mo157140K() {
        return mo157141L(this.f141075b, C36665e.f136435b);
    }

    @NotNull
    /* renamed from: K0 */
    public final ByteString m157649K0() {
        return m157681p0("SHA-512");
    }

    @Override // okio.BufferedSource
    @NotNull
    /* renamed from: L */
    public String mo157141L(long j11, @NotNull Charset charset) throws EOFException {
        C35645f0.m144276p(charset, "charset");
        if (j11 < 0 || j11 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j11).toString());
        }
        if (this.f141075b < j11) {
            throw new EOFException();
        }
        if (j11 == 0) {
            return "";
        }
        C38186c1 c38186c1 = this.f141074a;
        C35645f0.m144273m(c38186c1);
        int i11 = c38186c1.f140978b;
        if (i11 + j11 > c38186c1.f140979c) {
            return new String(mo157149a0(j11), charset);
        }
        int i12 = (int) j11;
        String str = new String(c38186c1.f140977a, i11, i12, charset);
        int i13 = c38186c1.f140978b + i12;
        c38186c1.f140978b = i13;
        this.f141075b -= j11;
        if (i13 == c38186c1.f140979c) {
            this.f141074a = c38186c1.m157266b();
            C38189d1.m157280d(c38186c1);
        }
        return str;
    }

    @NotNull
    /* renamed from: M0 */
    public final ByteString m157651M0(int i11) {
        if (i11 == 0) {
            return ByteString.EMPTY;
        }
        C38202i.m157313e(size(), 0L, i11);
        C38186c1 c38186c1 = this.f141074a;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (i13 < i11) {
            C35645f0.m144273m(c38186c1);
            int i15 = c38186c1.f140979c;
            int i16 = c38186c1.f140978b;
            if (i15 == i16) {
                throw new AssertionError("s.limit == s.pos");
            }
            i13 += i15 - i16;
            i14++;
            c38186c1 = c38186c1.f140982f;
        }
        byte[][] bArr = new byte[i14][];
        int[] iArr = new int[i14 * 2];
        C38186c1 c38186c12 = this.f141074a;
        int i17 = 0;
        while (i12 < i11) {
            C35645f0.m144273m(c38186c12);
            bArr[i17] = c38186c12.f140977a;
            i12 += c38186c12.f140979c - c38186c12.f140978b;
            iArr[i17] = Math.min(i12, i11);
            iArr[i17 + i14] = c38186c12.f140978b;
            c38186c12.f140980d = true;
            i17++;
            c38186c12 = c38186c12.f140982f;
        }
        return new SegmentedByteString(bArr, iArr);
    }

    @Override // okio.BufferedSource
    /* renamed from: N */
    public long mo157142N(@NotNull InterfaceC38192e1 sink) throws IOException {
        C35645f0.m144276p(sink, "sink");
        long size = size();
        if (size > 0) {
            sink.write(this, size);
        }
        return size;
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    /* renamed from: O0, reason: merged with bridge method [inline-methods] */
    public C38223l mo157234M(@NotNull ByteString byteString) {
        C35645f0.m144276p(byteString, "byteString");
        byteString.write$okio(this, 0, byteString.size());
        return this;
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    /* renamed from: P0, reason: merged with bridge method [inline-methods] */
    public C38223l mo157229A(@NotNull ByteString byteString, int i11, int i12) {
        C35645f0.m144276p(byteString, "byteString");
        byteString.write$okio(this, i11, i12);
        return this;
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    /* renamed from: Q0, reason: merged with bridge method [inline-methods] */
    public C38223l mo157233J(@NotNull InterfaceC38198g1 source, long j11) throws IOException {
        C35645f0.m144276p(source, "source");
        while (j11 > 0) {
            long j12 = source.read(this, j11);
            if (j12 == -1) {
                throw new EOFException();
            }
            j11 -= j12;
        }
        return this;
    }

    @Override // okio.BufferedSource
    /* renamed from: R */
    public void mo157144R(@NotNull C38223l sink, long j11) throws EOFException {
        C35645f0.m144276p(sink, "sink");
        if (size() >= j11) {
            sink.write(this, j11);
        } else {
            sink.write(this, size());
            throw new EOFException();
        }
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    /* renamed from: R0, reason: merged with bridge method [inline-methods] */
    public C38223l write(@NotNull byte[] source) {
        C35645f0.m144276p(source, "source");
        return write(source, 0, source.length);
    }

    @Override // okio.BufferedSource
    /* renamed from: S */
    public long mo157145S(byte b11, long j11, long j12) {
        C38186c1 c38186c1;
        int i11;
        long size = 0;
        if (0 > j11 || j11 > j12) {
            throw new IllegalArgumentException(("size=" + size() + " fromIndex=" + j11 + " toIndex=" + j12).toString());
        }
        if (j12 > size()) {
            j12 = size();
        }
        if (j11 == j12 || (c38186c1 = this.f141074a) == null) {
            return -1L;
        }
        if (size() - j11 < j11) {
            size = size();
            while (size > j11) {
                c38186c1 = c38186c1.f140983g;
                C35645f0.m144273m(c38186c1);
                size -= c38186c1.f140979c - c38186c1.f140978b;
            }
            while (size < j12) {
                byte[] bArr = c38186c1.f140977a;
                int iMin = (int) Math.min(c38186c1.f140979c, (c38186c1.f140978b + j12) - size);
                i11 = (int) ((c38186c1.f140978b + j11) - size);
                while (i11 < iMin) {
                    if (bArr[i11] != b11) {
                        i11++;
                    }
                }
                size += c38186c1.f140979c - c38186c1.f140978b;
                c38186c1 = c38186c1.f140982f;
                C35645f0.m144273m(c38186c1);
                j11 = size;
            }
            return -1L;
        }
        while (true) {
            long j13 = (c38186c1.f140979c - c38186c1.f140978b) + size;
            if (j13 > j11) {
                break;
            }
            c38186c1 = c38186c1.f140982f;
            C35645f0.m144273m(c38186c1);
            size = j13;
        }
        while (size < j12) {
            byte[] bArr2 = c38186c1.f140977a;
            int iMin2 = (int) Math.min(c38186c1.f140979c, (c38186c1.f140978b + j12) - size);
            i11 = (int) ((c38186c1.f140978b + j11) - size);
            while (i11 < iMin2) {
                if (bArr2[i11] != b11) {
                    i11++;
                }
            }
            size += c38186c1.f140979c - c38186c1.f140978b;
            c38186c1 = c38186c1.f140982f;
            C35645f0.m144273m(c38186c1);
            j11 = size;
        }
        return -1L;
        return (i11 - c38186c1.f140978b) + size;
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    /* renamed from: S0, reason: merged with bridge method [inline-methods] */
    public C38223l write(@NotNull byte[] source, int i11, int i12) {
        C35645f0.m144276p(source, "source");
        long j11 = i12;
        C38202i.m157313e(source.length, i11, j11);
        int i13 = i12 + i11;
        while (i11 < i13) {
            C38186c1 c38186c1M157652N0 = m157652N0(1);
            int iMin = Math.min(i13 - i11, 8192 - c38186c1M157652N0.f140979c);
            int i14 = i11 + iMin;
            C35407q.m143091v0(source, c38186c1M157652N0.f140977a, c38186c1M157652N0.f140979c, i11, i14);
            c38186c1M157652N0.f140979c += iMin;
            i11 = i14;
        }
        m157646H0(size() + j11);
        return this;
    }

    @Override // okio.BufferedSource
    @NotNull
    /* renamed from: U */
    public String mo157146U(long j11) throws EOFException {
        if (j11 < 0) {
            throw new IllegalArgumentException(("limit < 0: " + j11).toString());
        }
        long j12 = j11 != Long.MAX_VALUE ? j11 + 1 : Long.MAX_VALUE;
        long jMo157145S = mo157145S((byte) 10, 0L, j12);
        if (jMo157145S != -1) {
            return C38207a.m157414j0(this, jMo157145S);
        }
        if (j12 < size() && m157685s0(j12 - 1) == 13 && m157685s0(j12) == 10) {
            return C38207a.m157414j0(this, j12);
        }
        C38223l c38223l = new C38223l();
        m157679l0(c38223l, 0L, Math.min(32, size()));
        throw new EOFException("\\n not found: limit=" + Math.min(size(), j11) + " content=" + c38223l.mo157139I().hex() + C36700v0.f136546F);
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    /* renamed from: U0, reason: merged with bridge method [inline-methods] */
    public C38223l mo157246w(long j11) {
        boolean z11;
        if (j11 == 0) {
            return writeByte(48);
        }
        int i11 = 1;
        if (j11 < 0) {
            j11 = -j11;
            if (j11 < 0) {
                return mo157238V("-9223372036854775808");
            }
            z11 = true;
        } else {
            z11 = false;
        }
        if (j11 >= 100000000) {
            i11 = j11 < 1000000000000L ? j11 < RealConnection.IDLE_CONNECTION_HEALTHY_NS ? j11 < C38398C.NANOS_PER_SECOND ? 9 : 10 : j11 < 100000000000L ? 11 : 12 : j11 < 1000000000000000L ? j11 < 10000000000000L ? 13 : j11 < 100000000000000L ? 14 : 15 : j11 < 100000000000000000L ? j11 < 10000000000000000L ? 16 : 17 : j11 < 1000000000000000000L ? 18 : 19;
        } else if (j11 >= 10000) {
            i11 = j11 < 1000000 ? j11 < 100000 ? 5 : 6 : j11 < 10000000 ? 7 : 8;
        } else if (j11 >= 100) {
            i11 = j11 < 1000 ? 3 : 4;
        } else if (j11 >= 10) {
            i11 = 2;
        }
        if (z11) {
            i11++;
        }
        C38186c1 c38186c1M157652N0 = m157652N0(i11);
        byte[] bArr = c38186c1M157652N0.f140977a;
        int i12 = c38186c1M157652N0.f140979c + i11;
        while (j11 != 0) {
            long j12 = 10;
            i12--;
            bArr[i12] = C38207a.m157408g0()[(int) (j11 % j12)];
            j11 /= j12;
        }
        if (z11) {
            bArr[i12 - 1] = 45;
        }
        c38186c1M157652N0.f140979c += i11;
        m157646H0(size() + i11);
        return this;
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    /* renamed from: V0, reason: merged with bridge method [inline-methods] */
    public C38223l mo157232H(long j11) {
        if (j11 == 0) {
            return writeByte(48);
        }
        long j12 = (j11 >>> 1) | j11;
        long j13 = j12 | (j12 >>> 2);
        long j14 = j13 | (j13 >>> 4);
        long j15 = j14 | (j14 >>> 8);
        long j16 = j15 | (j15 >>> 16);
        long j17 = j16 | (j16 >>> 32);
        long j18 = j17 - ((j17 >>> 1) & 6148914691236517205L);
        long j19 = ((j18 >>> 2) & 3689348814741910323L) + (j18 & 3689348814741910323L);
        long j21 = ((j19 >>> 4) + j19) & 1085102592571150095L;
        long j22 = j21 + (j21 >>> 8);
        long j23 = j22 + (j22 >>> 16);
        int i11 = (int) ((((j23 & 63) + ((j23 >>> 32) & 63)) + 3) / 4);
        C38186c1 c38186c1M157652N0 = m157652N0(i11);
        byte[] bArr = c38186c1M157652N0.f140977a;
        int i12 = c38186c1M157652N0.f140979c;
        for (int i13 = (i12 + i11) - 1; i13 >= i12; i13--) {
            bArr[i13] = C38207a.m157408g0()[(int) (15 & j11)];
            j11 >>>= 4;
        }
        c38186c1M157652N0.f140979c += i11;
        m157646H0(size() + i11);
        return this;
    }

    @Override // okio.InterfaceC38226m
    /* renamed from: X */
    public long mo157239X(@NotNull InterfaceC38198g1 source) throws IOException {
        C35645f0.m144276p(source, "source");
        long j11 = 0;
        while (true) {
            long j12 = source.read(this, 8192L);
            if (j12 == -1) {
                return j11;
            }
            j11 += j12;
        }
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    /* renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public C38223l writeLong(long j11) {
        C38186c1 c38186c1M157652N0 = m157652N0(8);
        byte[] bArr = c38186c1M157652N0.f140977a;
        int i11 = c38186c1M157652N0.f140979c;
        bArr[i11] = (byte) ((j11 >>> 56) & 255);
        bArr[i11 + 1] = (byte) ((j11 >>> 48) & 255);
        bArr[i11 + 2] = (byte) ((j11 >>> 40) & 255);
        bArr[i11 + 3] = (byte) ((j11 >>> 32) & 255);
        bArr[i11 + 4] = (byte) ((j11 >>> 24) & 255);
        bArr[i11 + 5] = (byte) ((j11 >>> 16) & 255);
        bArr[i11 + 6] = (byte) ((j11 >>> 8) & 255);
        bArr[i11 + 7] = (byte) (j11 & 255);
        c38186c1M157652N0.f140979c = i11 + 8;
        m157646H0(size() + 8);
        return this;
    }

    @Override // okio.BufferedSource
    /* renamed from: Z */
    public boolean mo157148Z(long j11, @NotNull ByteString bytes, int i11, int i12) {
        C35645f0.m144276p(bytes, "bytes");
        if (j11 < 0 || i11 < 0 || i12 < 0 || size() - j11 < i12 || bytes.size() - i11 < i12) {
            return false;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            if (m157685s0(i13 + j11) != bytes.getByte(i11 + i13)) {
                return false;
            }
        }
        return true;
    }

    @Override // okio.BufferedSource
    @NotNull
    /* renamed from: a0 */
    public byte[] mo157149a0(long j11) throws EOFException {
        if (j11 < 0 || j11 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j11).toString());
        }
        if (size() < j11) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j11];
        readFully(bArr);
        return bArr;
    }

    @Override // okio.BufferedSource
    /* renamed from: b0 */
    public void mo157150b0(long j11) throws EOFException {
        if (this.f141075b < j11) {
            throw new EOFException();
        }
    }

    @Override // okio.BufferedSource
    /* renamed from: c */
    public long mo157151c(@NotNull ByteString bytes, long j11) throws IOException {
        int i11;
        long j12 = j11;
        C35645f0.m144276p(bytes, "bytes");
        if (bytes.size() <= 0) {
            throw new IllegalArgumentException("bytes is empty");
        }
        long size = 0;
        if (j12 < 0) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j12).toString());
        }
        C38186c1 c38186c1 = this.f141074a;
        if (c38186c1 == null) {
            return -1L;
        }
        if (size() - j12 < j12) {
            size = size();
            while (size > j12) {
                c38186c1 = c38186c1.f140983g;
                C35645f0.m144273m(c38186c1);
                size -= c38186c1.f140979c - c38186c1.f140978b;
            }
            byte[] bArrInternalArray$okio = bytes.internalArray$okio();
            byte b11 = bArrInternalArray$okio[0];
            int size2 = bytes.size();
            long size3 = (size() - size2) + 1;
            while (size < size3) {
                byte[] bArr = c38186c1.f140977a;
                long j13 = size3;
                int iMin = (int) Math.min(c38186c1.f140979c, (c38186c1.f140978b + size3) - size);
                i11 = (int) ((c38186c1.f140978b + j12) - size);
                while (i11 < iMin) {
                    if (bArr[i11] != b11 || !C38207a.m157412i0(c38186c1, i11 + 1, bArrInternalArray$okio, 1, size2)) {
                        i11++;
                    }
                }
                size += c38186c1.f140979c - c38186c1.f140978b;
                c38186c1 = c38186c1.f140982f;
                C35645f0.m144273m(c38186c1);
                j12 = size;
                size3 = j13;
            }
            return -1L;
        }
        while (true) {
            long j14 = (c38186c1.f140979c - c38186c1.f140978b) + size;
            if (j14 > j12) {
                break;
            }
            c38186c1 = c38186c1.f140982f;
            C35645f0.m144273m(c38186c1);
            size = j14;
        }
        byte[] bArrInternalArray$okio2 = bytes.internalArray$okio();
        byte b12 = bArrInternalArray$okio2[0];
        int size4 = bytes.size();
        long size5 = (size() - size4) + 1;
        while (size < size5) {
            byte[] bArr2 = c38186c1.f140977a;
            int iMin2 = (int) Math.min(c38186c1.f140979c, (c38186c1.f140978b + size5) - size);
            i11 = (int) ((c38186c1.f140978b + j12) - size);
            while (i11 < iMin2) {
                if (bArr2[i11] == b12 && C38207a.m157412i0(c38186c1, i11 + 1, bArrInternalArray$okio2, 1, size4)) {
                }
                i11++;
            }
            size += c38186c1.f140979c - c38186c1.f140978b;
            c38186c1 = c38186c1.f140982f;
            C35645f0.m144273m(c38186c1);
            j12 = size;
        }
        return -1L;
        return (i11 - c38186c1.f140978b) + size;
    }

    @InterfaceC38926k
    @NotNull
    /* renamed from: c0 */
    public final C38223l m157667c0(@NotNull OutputStream out, long j11) throws IOException {
        C35645f0.m144276p(out, "out");
        return m157637m0(this, out, j11, 0L, 4, null);
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    /* renamed from: c1, reason: merged with bridge method [inline-methods] */
    public C38223l mo157245t(@NotNull String string, int i11, int i12, @NotNull Charset charset) {
        C35645f0.m144276p(string, "string");
        C35645f0.m144276p(charset, "charset");
        if (i11 < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i11).toString());
        }
        if (i12 < i11) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i12 + " < " + i11).toString());
        }
        if (i12 > string.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i12 + " > " + string.length()).toString());
        }
        if (C35645f0.m144267g(charset, C36665e.f136435b)) {
            return mo157244o(string, i11, i12);
        }
        String strSubstring = string.substring(i11, i12);
        C35645f0.m144275o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        byte[] bytes = strSubstring.getBytes(charset);
        C35645f0.m144275o(bytes, "this as java.lang.String).getBytes(charset)");
        return write(bytes, 0, bytes.length);
    }

    @Override // okio.BufferedSource
    /* renamed from: d */
    public long mo157152d(@NotNull ByteString bytes) throws IOException {
        C35645f0.m144276p(bytes, "bytes");
        return mo157151c(bytes, 0L);
    }

    @Override // okio.BufferedSource
    /* renamed from: d0 */
    public boolean mo157153d0() {
        return this.f141075b == 0;
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    /* renamed from: d1, reason: merged with bridge method [inline-methods] */
    public C38223l mo157240g0(@NotNull String string, @NotNull Charset charset) {
        C35645f0.m144276p(string, "string");
        C35645f0.m144276p(charset, "charset");
        return mo157245t(string, 0, string.length(), charset);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        r1 = new okio.C38223l().m157659U0(r8).m157658T0(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0055, code lost:
    
        if (r2 != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0057, code lost:
    
        r1.readByte();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0075, code lost:
    
        throw new java.lang.NumberFormatException("Number too large: " + r1.mo157140K());
     */
    @Override // okio.BufferedSource
    /* renamed from: e0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo157155e0() throws EOFException {
        long j11;
        long j12 = 0;
        if (size() == 0) {
            throw new EOFException();
        }
        int i11 = 0;
        long j13 = 0;
        long j14 = -7;
        boolean z11 = false;
        boolean z12 = false;
        loop0: while (true) {
            C38186c1 c38186c1 = this.f141074a;
            C35645f0.m144273m(c38186c1);
            byte[] bArr = c38186c1.f140977a;
            int i12 = c38186c1.f140978b;
            int i13 = c38186c1.f140979c;
            while (i12 < i13) {
                byte b11 = bArr[i12];
                if (b11 < 48 || b11 > 57) {
                    j11 = j12;
                    if (b11 != 45 || i11 != 0) {
                        z12 = true;
                        break;
                    }
                    j14--;
                    z11 = true;
                } else {
                    int i14 = 48 - b11;
                    if (j13 < -922337203685477580L) {
                        break loop0;
                    }
                    if (j13 == -922337203685477580L) {
                        j11 = j12;
                        if (i14 < j14) {
                            break loop0;
                        }
                    } else {
                        j11 = j12;
                    }
                    j13 = (j13 * 10) + i14;
                }
                i12++;
                i11++;
                j12 = j11;
            }
            j11 = j12;
            if (i12 == i13) {
                this.f141074a = c38186c1.m157266b();
                C38189d1.m157280d(c38186c1);
            } else {
                c38186c1.f140978b = i12;
            }
            if (z12 || this.f141074a == null) {
                break;
            }
            j12 = j11;
        }
        m157646H0(size() - i11);
        if (i11 >= (z11 ? 2 : 1)) {
            return z11 ? j13 : -j13;
        }
        if (size() == j11) {
            throw new EOFException();
        }
        throw new NumberFormatException((z11 ? "Expected a digit" : "Expected a digit or '-'") + " but was 0x" + C38202i.m157329u(m157685s0(j11)));
    }

    @InterfaceC38926k
    @NotNull
    /* renamed from: e1 */
    public final C38223l m157670e1(@NotNull OutputStream out) throws IOException {
        C35645f0.m144276p(out, "out");
        return m157636g1(this, out, 0L, 2, null);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C38223l)) {
            return false;
        }
        C38223l c38223l = (C38223l) obj;
        if (size() != c38223l.size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        C38186c1 c38186c1 = this.f141074a;
        C35645f0.m144273m(c38186c1);
        C38186c1 c38186c12 = c38223l.f141074a;
        C35645f0.m144273m(c38186c12);
        int i11 = c38186c1.f140978b;
        int i12 = c38186c12.f140978b;
        long j11 = 0;
        while (j11 < size()) {
            long jMin = Math.min(c38186c1.f140979c - i11, c38186c12.f140979c - i12);
            long j12 = 0;
            while (j12 < jMin) {
                int i13 = i11 + 1;
                int i14 = i12 + 1;
                if (c38186c1.f140977a[i11] != c38186c12.f140977a[i12]) {
                    return false;
                }
                j12++;
                i11 = i13;
                i12 = i14;
            }
            if (i11 == c38186c1.f140979c) {
                c38186c1 = c38186c1.f140982f;
                C35645f0.m144273m(c38186c1);
                i11 = c38186c1.f140978b;
            }
            if (i12 == c38186c12.f140979c) {
                c38186c12 = c38186c12.f140982f;
                C35645f0.m144273m(c38186c12);
                i12 = c38186c12.f140978b;
            }
            j11 += jMin;
        }
        return true;
    }

    @Override // okio.BufferedSource
    /* renamed from: f */
    public long mo157156f(@NotNull ByteString targetBytes) {
        C35645f0.m144276p(targetBytes, "targetBytes");
        return mo157164u(targetBytes, 0L);
    }

    @InterfaceC38926k
    @NotNull
    /* renamed from: f0 */
    public final C38223l m157671f0(@NotNull OutputStream out, long j11, long j12) throws IOException {
        C35645f0.m144276p(out, "out");
        long j13 = j11;
        C38202i.m157313e(this.f141075b, j13, j12);
        if (j12 != 0) {
            C38186c1 c38186c1 = this.f141074a;
            while (true) {
                C35645f0.m144273m(c38186c1);
                int i11 = c38186c1.f140979c;
                int i12 = c38186c1.f140978b;
                if (j13 < i11 - i12) {
                    break;
                }
                j13 -= i11 - i12;
                c38186c1 = c38186c1.f140982f;
            }
            C38186c1 c38186c12 = c38186c1;
            long j14 = j12;
            while (j14 > 0) {
                C35645f0.m144273m(c38186c12);
                int iMin = (int) Math.min(c38186c12.f140979c - r2, j14);
                out.write(c38186c12.f140977a, (int) (c38186c12.f140978b + j13), iMin);
                j14 -= iMin;
                c38186c12 = c38186c12.f140982f;
                j13 = 0;
            }
        }
        return this;
    }

    @InterfaceC38926k
    @NotNull
    /* renamed from: f1 */
    public final C38223l m157672f1(@NotNull OutputStream out, long j11) throws IOException {
        C35645f0.m144276p(out, "out");
        C38202i.m157313e(this.f141075b, 0L, j11);
        C38186c1 c38186c1 = this.f141074a;
        long j12 = j11;
        while (j12 > 0) {
            C35645f0.m144273m(c38186c1);
            int iMin = (int) Math.min(j12, c38186c1.f140979c - c38186c1.f140978b);
            out.write(c38186c1.f140977a, c38186c1.f140978b, iMin);
            int i11 = c38186c1.f140978b + iMin;
            c38186c1.f140978b = i11;
            long j13 = iMin;
            this.f141075b -= j13;
            j12 -= j13;
            if (i11 == c38186c1.f140979c) {
                C38186c1 c38186c1M157266b = c38186c1.m157266b();
                this.f141074a = c38186c1M157266b;
                C38189d1.m157280d(c38186c1);
                c38186c1 = c38186c1M157266b;
            }
        }
        return this;
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    /* renamed from: h1, reason: merged with bridge method [inline-methods] */
    public C38223l mo157238V(@NotNull String string) {
        C35645f0.m144276p(string, "string");
        return mo157244o(string, 0, string.length());
    }

    public int hashCode() {
        C38186c1 c38186c1 = this.f141074a;
        if (c38186c1 == null) {
            return 0;
        }
        int i11 = 1;
        do {
            int i12 = c38186c1.f140979c;
            for (int i13 = c38186c1.f140978b; i13 < i12; i13++) {
                i11 = (i11 * 31) + c38186c1.f140977a[i13];
            }
            c38186c1 = c38186c1.f140982f;
            C35645f0.m144273m(c38186c1);
        } while (c38186c1 != this.f141074a);
        return i11;
    }

    @NotNull
    /* renamed from: i0 */
    public final C38223l m157675i0(@NotNull C38223l out, long j11) {
        C35645f0.m144276p(out, "out");
        return m157679l0(out, j11, this.f141075b - j11);
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    /* renamed from: i1, reason: merged with bridge method [inline-methods] */
    public C38223l mo157244o(@NotNull String string, int i11, int i12) {
        char cCharAt;
        C35645f0.m144276p(string, "string");
        if (i11 < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i11).toString());
        }
        if (i12 < i11) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i12 + " < " + i11).toString());
        }
        if (i12 > string.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i12 + " > " + string.length()).toString());
        }
        while (i11 < i12) {
            char cCharAt2 = string.charAt(i11);
            if (cCharAt2 < 128) {
                C38186c1 c38186c1M157652N0 = m157652N0(1);
                byte[] bArr = c38186c1M157652N0.f140977a;
                int i13 = c38186c1M157652N0.f140979c - i11;
                int iMin = Math.min(i12, 8192 - i13);
                int i14 = i11 + 1;
                bArr[i11 + i13] = (byte) cCharAt2;
                while (true) {
                    i11 = i14;
                    if (i11 >= iMin || (cCharAt = string.charAt(i11)) >= 128) {
                        break;
                    }
                    i14 = i11 + 1;
                    bArr[i11 + i13] = (byte) cCharAt;
                }
                int i15 = c38186c1M157652N0.f140979c;
                int i16 = (i13 + i11) - i15;
                c38186c1M157652N0.f140979c = i15 + i16;
                m157646H0(size() + i16);
            } else {
                if (cCharAt2 < 2048) {
                    C38186c1 c38186c1M157652N02 = m157652N0(2);
                    byte[] bArr2 = c38186c1M157652N02.f140977a;
                    int i17 = c38186c1M157652N02.f140979c;
                    bArr2[i17] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i17 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    c38186c1M157652N02.f140979c = i17 + 2;
                    m157646H0(size() + 2);
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    C38186c1 c38186c1M157652N03 = m157652N0(3);
                    byte[] bArr3 = c38186c1M157652N03.f140977a;
                    int i18 = c38186c1M157652N03.f140979c;
                    bArr3[i18] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i18 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i18 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    c38186c1M157652N03.f140979c = i18 + 3;
                    m157646H0(size() + 3);
                } else {
                    int i19 = i11 + 1;
                    char cCharAt3 = i19 < i12 ? string.charAt(i19) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        writeByte(63);
                        i11 = i19;
                    } else {
                        int i21 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        C38186c1 c38186c1M157652N04 = m157652N0(4);
                        byte[] bArr4 = c38186c1M157652N04.f140977a;
                        int i22 = c38186c1M157652N04.f140979c;
                        bArr4[i22] = (byte) ((i21 >> 18) | 240);
                        bArr4[i22 + 1] = (byte) (((i21 >> 12) & 63) | 128);
                        bArr4[i22 + 2] = (byte) (((i21 >> 6) & 63) | 128);
                        bArr4[i22 + 3] = (byte) ((i21 & 63) | 128);
                        c38186c1M157652N04.f140979c = i22 + 4;
                        m157646H0(size() + 4);
                        i11 += 2;
                    }
                }
                i11++;
            }
        }
        return this;
    }

    @Override // okio.BufferedSource
    @NotNull
    public InputStream inputStream() {
        return new b();
    }

    @InterfaceC38925j(name = "-deprecated_size")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "size", imports = {}))
    /* renamed from: j */
    public final long m157677j() {
        return this.f141075b;
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    /* renamed from: j0 */
    public OutputStream mo157241j0() {
        return new c();
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    /* renamed from: j1, reason: merged with bridge method [inline-methods] */
    public C38223l mo157236Q(int i11) {
        if (i11 < 128) {
            writeByte(i11);
            return this;
        }
        if (i11 < 2048) {
            C38186c1 c38186c1M157652N0 = m157652N0(2);
            byte[] bArr = c38186c1M157652N0.f140977a;
            int i12 = c38186c1M157652N0.f140979c;
            bArr[i12] = (byte) ((i11 >> 6) | 192);
            bArr[i12 + 1] = (byte) ((i11 & 63) | 128);
            c38186c1M157652N0.f140979c = i12 + 2;
            m157646H0(size() + 2);
            return this;
        }
        if (55296 <= i11 && i11 < 57344) {
            writeByte(63);
            return this;
        }
        if (i11 < 65536) {
            C38186c1 c38186c1M157652N02 = m157652N0(3);
            byte[] bArr2 = c38186c1M157652N02.f140977a;
            int i13 = c38186c1M157652N02.f140979c;
            bArr2[i13] = (byte) ((i11 >> 12) | 224);
            bArr2[i13 + 1] = (byte) (((i11 >> 6) & 63) | 128);
            bArr2[i13 + 2] = (byte) ((i11 & 63) | 128);
            c38186c1M157652N02.f140979c = i13 + 3;
            m157646H0(size() + 3);
            return this;
        }
        if (i11 > 1114111) {
            throw new IllegalArgumentException("Unexpected code point: 0x" + C38202i.m157330v(i11));
        }
        C38186c1 c38186c1M157652N03 = m157652N0(4);
        byte[] bArr3 = c38186c1M157652N03.f140977a;
        int i14 = c38186c1M157652N03.f140979c;
        bArr3[i14] = (byte) ((i11 >> 18) | 240);
        bArr3[i14 + 1] = (byte) (((i11 >> 12) & 63) | 128);
        bArr3[i14 + 2] = (byte) (((i11 >> 6) & 63) | 128);
        bArr3[i14 + 3] = (byte) ((i11 & 63) | 128);
        c38186c1M157652N03.f140979c = i14 + 4;
        m157646H0(size() + 4);
        return this;
    }

    @Override // okio.BufferedSource
    /* renamed from: k0 */
    public int mo157159k0(@NotNull C38245v0 options) throws EOFException {
        C35645f0.m144276p(options, "options");
        int iM157420m0 = C38207a.m157420m0(this, options, false, 2, null);
        if (iM157420m0 == -1) {
            return -1;
        }
        skip(options.m157844i()[iM157420m0].size());
        return iM157420m0;
    }

    @NotNull
    /* renamed from: l0 */
    public final C38223l m157679l0(@NotNull C38223l out, long j11, long j12) {
        C35645f0.m144276p(out, "out");
        long j13 = j11;
        C38202i.m157313e(size(), j13, j12);
        if (j12 != 0) {
            out.m157646H0(out.size() + j12);
            C38186c1 c38186c1 = this.f141074a;
            while (true) {
                C35645f0.m144273m(c38186c1);
                int i11 = c38186c1.f140979c;
                int i12 = c38186c1.f140978b;
                if (j13 < i11 - i12) {
                    break;
                }
                j13 -= i11 - i12;
                c38186c1 = c38186c1.f140982f;
            }
            C38186c1 c38186c12 = c38186c1;
            long j14 = j12;
            while (j14 > 0) {
                C35645f0.m144273m(c38186c12);
                C38186c1 c38186c1M157268d = c38186c12.m157268d();
                int i13 = c38186c1M157268d.f140978b + ((int) j13);
                c38186c1M157268d.f140978b = i13;
                c38186c1M157268d.f140979c = Math.min(i13 + ((int) j14), c38186c1M157268d.f140979c);
                C38186c1 c38186c13 = out.f141074a;
                if (c38186c13 == null) {
                    c38186c1M157268d.f140983g = c38186c1M157268d;
                    c38186c1M157268d.f140982f = c38186c1M157268d;
                    out.f141074a = c38186c1M157268d;
                } else {
                    C35645f0.m144273m(c38186c13);
                    C38186c1 c38186c14 = c38186c13.f140983g;
                    C35645f0.m144273m(c38186c14);
                    c38186c14.m157267c(c38186c1M157268d);
                }
                j14 -= c38186c1M157268d.f140979c - c38186c1M157268d.f140978b;
                c38186c12 = c38186c12.f140982f;
                j13 = 0;
            }
        }
        return this;
    }

    @Override // okio.BufferedSource
    @Nullable
    /* renamed from: m */
    public String mo157160m() throws EOFException {
        long jMo157165x = mo157165x((byte) 10);
        if (jMo157165x != -1) {
            return C38207a.m157414j0(this, jMo157165x);
        }
        if (size() != 0) {
            return mo157166y(size());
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
    public void readFully(@NotNull byte[] sink) throws EOFException {
        C35645f0.m144276p(sink, "sink");
        int i11 = 0;
        while (i11 < sink.length) {
            int i12 = read(sink, i11, sink.length - i11);
            if (i12 == -1) {
                throw new EOFException();
            }
            i11 += i12;
        }
    }

    @Override // okio.BufferedSource
    public boolean request(long j11) {
        return this.f141075b >= j11;
    }

    @InterfaceC38925j(name = "size")
    public final long size() {
        return this.f141075b;
    }

    @Override // okio.BufferedSource
    public void skip(long j11) throws EOFException {
        while (j11 > 0) {
            C38186c1 c38186c1 = this.f141074a;
            if (c38186c1 == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j11, c38186c1.f140979c - c38186c1.f140978b);
            long j12 = iMin;
            m157646H0(size() - j12);
            j11 -= j12;
            int i11 = c38186c1.f140978b + iMin;
            c38186c1.f140978b = i11;
            if (i11 == c38186c1.f140979c) {
                this.f141074a = c38186c1.m157266b();
                C38189d1.m157280d(c38186c1);
            }
        }
    }

    @Override // okio.InterfaceC38198g1
    @NotNull
    public C38204i1 timeout() {
        return C38204i1.NONE;
    }

    @Override // okio.BufferedSource
    /* renamed from: u */
    public long mo157164u(@NotNull ByteString targetBytes, long j11) {
        int i11;
        int i12;
        C35645f0.m144276p(targetBytes, "targetBytes");
        long size = 0;
        if (j11 < 0) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j11).toString());
        }
        C38186c1 c38186c1 = this.f141074a;
        if (c38186c1 == null) {
            return -1L;
        }
        if (size() - j11 < j11) {
            size = size();
            while (size > j11) {
                c38186c1 = c38186c1.f140983g;
                C35645f0.m144273m(c38186c1);
                size -= c38186c1.f140979c - c38186c1.f140978b;
            }
            if (targetBytes.size() == 2) {
                byte b11 = targetBytes.getByte(0);
                byte b12 = targetBytes.getByte(1);
                while (size < size()) {
                    byte[] bArr = c38186c1.f140977a;
                    i11 = (int) ((c38186c1.f140978b + j11) - size);
                    int i13 = c38186c1.f140979c;
                    while (i11 < i13) {
                        byte b13 = bArr[i11];
                        if (b13 == b11 || b13 == b12) {
                            i12 = c38186c1.f140978b;
                        } else {
                            i11++;
                        }
                    }
                    size += c38186c1.f140979c - c38186c1.f140978b;
                    c38186c1 = c38186c1.f140982f;
                    C35645f0.m144273m(c38186c1);
                    j11 = size;
                }
            } else {
                byte[] bArrInternalArray$okio = targetBytes.internalArray$okio();
                while (size < size()) {
                    byte[] bArr2 = c38186c1.f140977a;
                    i11 = (int) ((c38186c1.f140978b + j11) - size);
                    int i14 = c38186c1.f140979c;
                    while (i11 < i14) {
                        byte b14 = bArr2[i11];
                        for (byte b15 : bArrInternalArray$okio) {
                            if (b14 == b15) {
                                i12 = c38186c1.f140978b;
                            }
                        }
                        i11++;
                    }
                    size += c38186c1.f140979c - c38186c1.f140978b;
                    c38186c1 = c38186c1.f140982f;
                    C35645f0.m144273m(c38186c1);
                    j11 = size;
                }
            }
            return -1L;
        }
        while (true) {
            long j12 = (c38186c1.f140979c - c38186c1.f140978b) + size;
            if (j12 > j11) {
                break;
            }
            c38186c1 = c38186c1.f140982f;
            C35645f0.m144273m(c38186c1);
            size = j12;
        }
        if (targetBytes.size() == 2) {
            byte b16 = targetBytes.getByte(0);
            byte b17 = targetBytes.getByte(1);
            while (size < size()) {
                byte[] bArr3 = c38186c1.f140977a;
                i11 = (int) ((c38186c1.f140978b + j11) - size);
                int i15 = c38186c1.f140979c;
                while (i11 < i15) {
                    byte b18 = bArr3[i11];
                    if (b18 == b16 || b18 == b17) {
                        i12 = c38186c1.f140978b;
                    } else {
                        i11++;
                    }
                }
                size += c38186c1.f140979c - c38186c1.f140978b;
                c38186c1 = c38186c1.f140982f;
                C35645f0.m144273m(c38186c1);
                j11 = size;
            }
        } else {
            byte[] bArrInternalArray$okio2 = targetBytes.internalArray$okio();
            while (size < size()) {
                byte[] bArr4 = c38186c1.f140977a;
                i11 = (int) ((c38186c1.f140978b + j11) - size);
                int i16 = c38186c1.f140979c;
                while (i11 < i16) {
                    byte b19 = bArr4[i11];
                    for (byte b21 : bArrInternalArray$okio2) {
                        if (b19 == b21) {
                            i12 = c38186c1.f140978b;
                        }
                    }
                    i11++;
                }
                size += c38186c1.f140979c - c38186c1.f140978b;
                c38186c1 = c38186c1.f140982f;
                C35645f0.m144273m(c38186c1);
                j11 = size;
            }
        }
        return -1L;
        return (i11 - i12) + size;
    }

    @NotNull
    /* renamed from: u0 */
    public final ByteString m157687u0(@NotNull ByteString key) {
        C35645f0.m144276p(key, "key");
        return m157686t0(C32752f0.f126343g, key);
    }

    @NotNull
    /* renamed from: v */
    public final C38223l m157688v() {
        C38223l c38223l = new C38223l();
        if (size() == 0) {
            return c38223l;
        }
        C38186c1 c38186c1 = this.f141074a;
        C35645f0.m144273m(c38186c1);
        C38186c1 c38186c1M157268d = c38186c1.m157268d();
        c38223l.f141074a = c38186c1M157268d;
        c38186c1M157268d.f140983g = c38186c1M157268d;
        c38186c1M157268d.f140982f = c38186c1M157268d;
        for (C38186c1 c38186c12 = c38186c1.f140982f; c38186c12 != c38186c1; c38186c12 = c38186c12.f140982f) {
            C38186c1 c38186c13 = c38186c1M157268d.f140983g;
            C35645f0.m144273m(c38186c13);
            C35645f0.m144273m(c38186c12);
            c38186c13.m157267c(c38186c12.m157268d());
        }
        c38223l.m157646H0(size());
        return c38223l;
    }

    @NotNull
    /* renamed from: v0 */
    public final ByteString m157689v0(@NotNull ByteString key) {
        C35645f0.m144276p(key, "key");
        return m157686t0("HmacSHA256", key);
    }

    @NotNull
    /* renamed from: w0 */
    public final ByteString m157690w0(@NotNull ByteString key) {
        C35645f0.m144276p(key, "key");
        return m157686t0("HmacSHA512", key);
    }

    @Override // okio.BufferedSource
    /* renamed from: x */
    public long mo157165x(byte b11) {
        return mo157145S(b11, 0L, Long.MAX_VALUE);
    }

    @NotNull
    /* renamed from: x0 */
    public final ByteString m157691x0() {
        return m157681p0("MD5");
    }

    @Override // okio.BufferedSource
    @NotNull
    /* renamed from: y */
    public String mo157166y(long j11) throws EOFException {
        return mo157141L(j11, C36665e.f136435b);
    }

    @Override // okio.BufferedSource
    @NotNull
    /* renamed from: z */
    public ByteString mo157167z(long j11) throws EOFException {
        if (j11 < 0 || j11 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j11).toString());
        }
        if (size() < j11) {
            throw new EOFException();
        }
        if (j11 < 4096) {
            return new ByteString(mo157149a0(j11));
        }
        ByteString byteStringM157651M0 = m157651M0((int) j11);
        skip(j11);
        return byteStringM157651M0;
    }

    @InterfaceC38926k
    @NotNull
    /* renamed from: z0 */
    public final a m157693z0(@NotNull a unsafeCursor) {
        C35645f0.m144276p(unsafeCursor, "unsafeCursor");
        return C38207a.m157426s(this, unsafeCursor);
    }

    @Override // okio.BufferedSource
    @NotNull
    /* renamed from: B */
    public byte[] mo157136B() {
        return mo157149a0(size());
    }

    @Override // okio.BufferedSource
    /* renamed from: G */
    public int mo157138G() throws EOFException {
        int i11;
        int i12;
        int i13;
        if (size() != 0) {
            byte bM157685s0 = m157685s0(0L);
            if ((bM157685s0 & 128) == 0) {
                i11 = bM157685s0 & Byte.MAX_VALUE;
                i12 = 1;
                i13 = 0;
            } else if ((bM157685s0 & SecureStorageProvider.INS_CREATE_SS_ENTRY) == 192) {
                i11 = bM157685s0 & 31;
                i12 = 2;
                i13 = 128;
            } else if ((bM157685s0 & InterfaceC3877j.a.f7822b0) == 224) {
                i11 = bM157685s0 & 15;
                i12 = 3;
                i13 = 2048;
            } else if ((bM157685s0 & 248) == 240) {
                i11 = bM157685s0 & 7;
                i12 = 4;
                i13 = 65536;
            } else {
                skip(1L);
                return 65533;
            }
            long j11 = i12;
            if (size() >= j11) {
                for (int i14 = 1; i14 < i12; i14++) {
                    long j12 = i14;
                    byte bM157685s02 = m157685s0(j12);
                    if ((bM157685s02 & 192) == 128) {
                        i11 = (i11 << 6) | (bM157685s02 & 63);
                    } else {
                        skip(j12);
                        return 65533;
                    }
                }
                skip(j11);
                if (i11 > 1114111) {
                    return 65533;
                }
                if ((55296 <= i11 && i11 < 57344) || i11 < i13) {
                    return 65533;
                }
                return i11;
            }
            throw new EOFException("size < " + i12 + ": " + size() + " (to read code point prefixed 0x" + C38202i.m157329u(bM157685s0) + ')');
        }
        throw new EOFException();
    }

    @Override // okio.BufferedSource
    @NotNull
    /* renamed from: I */
    public ByteString mo157139I() {
        return mo157167z(size());
    }

    @NotNull
    /* renamed from: L0 */
    public final ByteString m157650L0() {
        if (size() <= 2147483647L) {
            return m157651M0((int) size());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + size()).toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a9 A[EDGE_INSN: B:43:0x00a9->B:37:0x00a9 BREAK  A[LOOP:0: B:5:0x000d->B:45:?], SYNTHETIC] */
    @Override // okio.BufferedSource
    /* renamed from: O */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo157143O() throws EOFException {
        int i11;
        if (size() != 0) {
            int i12 = 0;
            long j11 = 0;
            boolean z11 = false;
            do {
                C38186c1 c38186c1 = this.f141074a;
                C35645f0.m144273m(c38186c1);
                byte[] bArr = c38186c1.f140977a;
                int i13 = c38186c1.f140978b;
                int i14 = c38186c1.f140979c;
                while (i13 < i14) {
                    byte b11 = bArr[i13];
                    if (b11 >= 48 && b11 <= 57) {
                        i11 = b11 - 48;
                    } else if (b11 >= 97 && b11 <= 102) {
                        i11 = b11 + InterfaceC3877j.a.f7845n;
                    } else if (b11 >= 65 && b11 <= 70) {
                        i11 = b11 - 55;
                    } else if (i12 != 0) {
                        z11 = true;
                        if (i13 != i14) {
                            this.f141074a = c38186c1.m157266b();
                            C38189d1.m157280d(c38186c1);
                        } else {
                            c38186c1.f140978b = i13;
                        }
                        if (!z11) {
                            break;
                        }
                    } else {
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + C38202i.m157329u(b11));
                    }
                    if (((-1152921504606846976L) & j11) == 0) {
                        j11 = (j11 << 4) | i11;
                        i13++;
                        i12++;
                    } else {
                        throw new NumberFormatException("Number too large: " + new C38223l().mo157232H(j11).writeByte(b11).mo157140K());
                    }
                }
                if (i13 != i14) {
                }
                if (!z11) {
                }
            } while (this.f141074a != null);
            m157646H0(size() - i12);
            return j11;
        }
        throw new EOFException();
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    /* renamed from: X0, reason: merged with bridge method [inline-methods] */
    public C38223l mo157230C(int i11) {
        return writeInt(C38202i.m157323o(i11));
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    /* renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public C38223l mo157243l(long j11) {
        return writeLong(C38202i.m157324p(j11));
    }

    public final void clear() throws EOFException {
        skip(size());
    }

    @InterfaceC38925j(name = "-deprecated_getByte")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to operator function", replaceWith = @InterfaceC36765z0(expression = "this[index]", imports = {}))
    /* renamed from: g */
    public final byte m157673g(long j11) {
        return m157685s0(j11);
    }

    @Override // okio.BufferedSource
    /* renamed from: h0 */
    public int mo157157h0() throws EOFException {
        return C38202i.m157323o(readInt());
    }

    @NotNull
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public C38223l clone() {
        return m157688v();
    }

    /* renamed from: p0 */
    public final ByteString m157681p0(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        C38186c1 c38186c1 = this.f141074a;
        if (c38186c1 != null) {
            byte[] bArr = c38186c1.f140977a;
            int i11 = c38186c1.f140978b;
            messageDigest.update(bArr, i11, c38186c1.f140979c - i11);
            C38186c1 c38186c12 = c38186c1.f140982f;
            C35645f0.m144273m(c38186c12);
            while (c38186c12 != c38186c1) {
                byte[] bArr2 = c38186c12.f140977a;
                int i12 = c38186c12.f140978b;
                messageDigest.update(bArr2, i12, c38186c12.f140979c - i12);
                c38186c12 = c38186c12.f140982f;
                C35645f0.m144273m(c38186c12);
            }
        }
        byte[] bArrDigest = messageDigest.digest();
        C35645f0.m144275o(bArrDigest, "digest(...)");
        return new ByteString(bArrDigest);
    }

    /* renamed from: q */
    public final long m157682q() {
        long size = size();
        if (size == 0) {
            return 0L;
        }
        C38186c1 c38186c1 = this.f141074a;
        C35645f0.m144273m(c38186c1);
        C38186c1 c38186c12 = c38186c1.f140983g;
        C35645f0.m144273m(c38186c12);
        if (c38186c12.f140979c < 8192 && c38186c12.f140981e) {
            return size - (r3 - c38186c12.f140978b);
        }
        return size;
    }

    @Override // okio.BufferedSource
    /* renamed from: r */
    public short mo157162r() throws EOFException {
        return C38202i.m157325q(readShort());
    }

    @Override // okio.BufferedSource
    public byte readByte() throws EOFException {
        if (size() != 0) {
            C38186c1 c38186c1 = this.f141074a;
            C35645f0.m144273m(c38186c1);
            int i11 = c38186c1.f140978b;
            int i12 = c38186c1.f140979c;
            int i13 = i11 + 1;
            byte b11 = c38186c1.f140977a[i11];
            m157646H0(size() - 1);
            if (i13 == i12) {
                this.f141074a = c38186c1.m157266b();
                C38189d1.m157280d(c38186c1);
                return b11;
            }
            c38186c1.f140978b = i13;
            return b11;
        }
        throw new EOFException();
    }

    @Override // okio.BufferedSource
    public int readInt() throws EOFException {
        if (size() >= 4) {
            C38186c1 c38186c1 = this.f141074a;
            C35645f0.m144273m(c38186c1);
            int i11 = c38186c1.f140978b;
            int i12 = c38186c1.f140979c;
            if (i12 - i11 < 4) {
                return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
            }
            byte[] bArr = c38186c1.f140977a;
            int i13 = i11 + 3;
            int i14 = ((bArr[i11 + 1] & 255) << 16) | ((bArr[i11] & 255) << 24) | ((bArr[i11 + 2] & 255) << 8);
            int i15 = i11 + 4;
            int i16 = (bArr[i13] & 255) | i14;
            m157646H0(size() - 4);
            if (i15 == i12) {
                this.f141074a = c38186c1.m157266b();
                C38189d1.m157280d(c38186c1);
                return i16;
            }
            c38186c1.f140978b = i15;
            return i16;
        }
        throw new EOFException();
    }

    @Override // okio.BufferedSource
    public long readLong() throws EOFException {
        if (size() >= 8) {
            C38186c1 c38186c1 = this.f141074a;
            C35645f0.m144273m(c38186c1);
            int i11 = c38186c1.f140978b;
            int i12 = c38186c1.f140979c;
            if (i12 - i11 < 8) {
                return ((readInt() & 4294967295L) << 32) | (4294967295L & readInt());
            }
            byte[] bArr = c38186c1.f140977a;
            int i13 = i11 + 7;
            long j11 = ((bArr[i11 + 3] & 255) << 32) | ((bArr[i11] & 255) << 56) | ((bArr[i11 + 1] & 255) << 48) | ((bArr[i11 + 2] & 255) << 40) | ((bArr[i11 + 4] & 255) << 24) | ((bArr[i11 + 5] & 255) << 16) | ((bArr[i11 + 6] & 255) << 8);
            int i14 = i11 + 8;
            long j12 = j11 | (bArr[i13] & 255);
            m157646H0(size() - 8);
            if (i14 == i12) {
                this.f141074a = c38186c1.m157266b();
                C38189d1.m157280d(c38186c1);
                return j12;
            }
            c38186c1.f140978b = i14;
            return j12;
        }
        throw new EOFException();
    }

    @Override // okio.BufferedSource
    public short readShort() throws EOFException {
        if (size() >= 2) {
            C38186c1 c38186c1 = this.f141074a;
            C35645f0.m144273m(c38186c1);
            int i11 = c38186c1.f140978b;
            int i12 = c38186c1.f140979c;
            if (i12 - i11 < 2) {
                return (short) (((readByte() & 255) << 8) | (readByte() & 255));
            }
            byte[] bArr = c38186c1.f140977a;
            int i13 = i11 + 1;
            int i14 = (bArr[i11] & 255) << 8;
            int i15 = i11 + 2;
            int i16 = (bArr[i13] & 255) | i14;
            m157646H0(size() - 2);
            if (i15 == i12) {
                this.f141074a = c38186c1.m157266b();
                C38189d1.m157280d(c38186c1);
            } else {
                c38186c1.f140978b = i15;
            }
            return (short) i16;
        }
        throw new EOFException();
    }

    @Override // okio.BufferedSource
    /* renamed from: s */
    public long mo157163s() throws EOFException {
        return C38202i.m157324p(readLong());
    }

    @InterfaceC38925j(name = "getByte")
    /* renamed from: s0 */
    public final byte m157685s0(long j11) {
        C38202i.m157313e(size(), j11, 1L);
        C38186c1 c38186c1 = this.f141074a;
        if (c38186c1 != null) {
            if (size() - j11 < j11) {
                long size = size();
                while (size > j11) {
                    c38186c1 = c38186c1.f140983g;
                    C35645f0.m144273m(c38186c1);
                    size -= c38186c1.f140979c - c38186c1.f140978b;
                }
                C35645f0.m144273m(c38186c1);
                return c38186c1.f140977a[(int) ((c38186c1.f140978b + j11) - size)];
            }
            long j12 = 0;
            while (true) {
                long j13 = (c38186c1.f140979c - c38186c1.f140978b) + j12;
                if (j13 <= j11) {
                    c38186c1 = c38186c1.f140982f;
                    C35645f0.m144273m(c38186c1);
                    j12 = j13;
                } else {
                    C35645f0.m144273m(c38186c1);
                    return c38186c1.f140977a[(int) ((c38186c1.f140978b + j11) - j12)];
                }
            }
        } else {
            C35645f0.m144273m(null);
            throw null;
        }
    }

    /* renamed from: t0 */
    public final ByteString m157686t0(String str, ByteString byteString) throws IllegalStateException, NoSuchAlgorithmException, InvalidKeyException {
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(new SecretKeySpec(byteString.internalArray$okio(), str));
            C38186c1 c38186c1 = this.f141074a;
            if (c38186c1 != null) {
                byte[] bArr = c38186c1.f140977a;
                int i11 = c38186c1.f140978b;
                mac.update(bArr, i11, c38186c1.f140979c - i11);
                C38186c1 c38186c12 = c38186c1.f140982f;
                C35645f0.m144273m(c38186c12);
                while (c38186c12 != c38186c1) {
                    byte[] bArr2 = c38186c12.f140977a;
                    int i12 = c38186c12.f140978b;
                    mac.update(bArr2, i12, c38186c12.f140979c - i12);
                    c38186c12 = c38186c12.f140982f;
                    C35645f0.m144273m(c38186c12);
                }
            }
            byte[] bArrDoFinal = mac.doFinal();
            C35645f0.m144275o(bArrDoFinal, "doFinal(...)");
            return new ByteString(bArrDoFinal);
        } catch (InvalidKeyException e11) {
            throw new IllegalArgumentException(e11);
        }
    }

    @NotNull
    public String toString() {
        return m157650L0().toString();
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(@NotNull ByteBuffer source) throws IOException {
        C35645f0.m144276p(source, "source");
        int iRemaining = source.remaining();
        int i11 = iRemaining;
        while (i11 > 0) {
            C38186c1 c38186c1M157652N0 = m157652N0(1);
            int iMin = Math.min(i11, 8192 - c38186c1M157652N0.f140979c);
            source.get(c38186c1M157652N0.f140977a, c38186c1M157652N0.f140979c, iMin);
            i11 -= iMin;
            c38186c1M157652N0.f140979c += iMin;
        }
        this.f141075b += iRemaining;
        return iRemaining;
    }

    @Override // okio.BufferedSource
    @NotNull
    /* renamed from: Y */
    public String mo157147Y() throws EOFException {
        return mo157146U(Long.MAX_VALUE);
    }

    @Override // okio.BufferedSource
    /* renamed from: e */
    public long mo157154e(byte b11, long j11) {
        return mo157145S(b11, j11, Long.MAX_VALUE);
    }

    @Override // okio.BufferedSource
    public int read(@NotNull byte[] sink) {
        C35645f0.m144276p(sink, "sink");
        return read(sink, 0, sink.length);
    }

    @Override // okio.InterfaceC38192e1
    public void write(@NotNull C38223l source, long j11) {
        C38186c1 c38186c1;
        C35645f0.m144276p(source, "source");
        if (source != this) {
            C38202i.m157313e(source.size(), 0L, j11);
            while (j11 > 0) {
                C38186c1 c38186c12 = source.f141074a;
                C35645f0.m144273m(c38186c12);
                int i11 = c38186c12.f140979c;
                C35645f0.m144273m(source.f141074a);
                if (j11 < i11 - r1.f140978b) {
                    C38186c1 c38186c13 = this.f141074a;
                    if (c38186c13 != null) {
                        C35645f0.m144273m(c38186c13);
                        c38186c1 = c38186c13.f140983g;
                    } else {
                        c38186c1 = null;
                    }
                    if (c38186c1 != null && c38186c1.f140981e) {
                        if ((c38186c1.f140979c + j11) - (c38186c1.f140980d ? 0 : c38186c1.f140978b) <= 8192) {
                            C38186c1 c38186c14 = source.f141074a;
                            C35645f0.m144273m(c38186c14);
                            c38186c14.m157271g(c38186c1, (int) j11);
                            source.m157646H0(source.size() - j11);
                            m157646H0(size() + j11);
                            return;
                        }
                    }
                    C38186c1 c38186c15 = source.f141074a;
                    C35645f0.m144273m(c38186c15);
                    source.f141074a = c38186c15.m157269e((int) j11);
                }
                C38186c1 c38186c16 = source.f141074a;
                C35645f0.m144273m(c38186c16);
                long j12 = c38186c16.f140979c - c38186c16.f140978b;
                source.f141074a = c38186c16.m157266b();
                C38186c1 c38186c17 = this.f141074a;
                if (c38186c17 == null) {
                    this.f141074a = c38186c16;
                    c38186c16.f140983g = c38186c16;
                    c38186c16.f140982f = c38186c16;
                } else {
                    C35645f0.m144273m(c38186c17);
                    C38186c1 c38186c18 = c38186c17.f140983g;
                    C35645f0.m144273m(c38186c18);
                    c38186c18.m157267c(c38186c16).m157265a();
                }
                source.m157646H0(source.size() - j12);
                m157646H0(size() + j12);
                j11 -= j12;
            }
            return;
        }
        throw new IllegalArgumentException("source == this");
    }

    @Override // okio.BufferedSource
    public int read(@NotNull byte[] sink, int i11, int i12) {
        C35645f0.m144276p(sink, "sink");
        C38202i.m157313e(sink.length, i11, i12);
        C38186c1 c38186c1 = this.f141074a;
        if (c38186c1 == null) {
            return -1;
        }
        int iMin = Math.min(i12, c38186c1.f140979c - c38186c1.f140978b);
        byte[] bArr = c38186c1.f140977a;
        int i13 = c38186c1.f140978b;
        C35407q.m143091v0(bArr, sink, i11, i13, i13 + iMin);
        c38186c1.f140978b += iMin;
        m157646H0(size() - iMin);
        if (c38186c1.f140978b == c38186c1.f140979c) {
            this.f141074a = c38186c1.m157266b();
            C38189d1.m157280d(c38186c1);
        }
        return iMin;
    }

    @Override // okio.InterfaceC38198g1, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // okio.InterfaceC38226m, okio.InterfaceC38192e1, java.io.Flushable
    public void flush() {
    }

    @Override // okio.BufferedSource
    @NotNull
    public C38223l getBuffer() {
        return this;
    }

    @Override // okio.BufferedSource
    @NotNull
    /* renamed from: k */
    public C38223l mo157158k() {
        return this;
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    /* renamed from: q0, reason: merged with bridge method [inline-methods] */
    public C38223l mo157235P() {
        return this;
    }

    @Override // okio.InterfaceC38226m
    @NotNull
    /* renamed from: r0, reason: merged with bridge method [inline-methods] */
    public C38223l mo157237T() {
        return this;
    }

    @Override // okio.InterfaceC38198g1
    public long read(@NotNull C38223l sink, long j11) {
        C35645f0.m144276p(sink, "sink");
        if (j11 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j11).toString());
        }
        if (size() == 0) {
            return -1L;
        }
        if (j11 > size()) {
            j11 = size();
        }
        sink.write(this, j11);
        return j11;
    }
}
