package com.bumptech.glide.load.resource.bitmap;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5444b;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import p058c4.C3114l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class DefaultImageHeaderParser implements ImageHeaderParser {

    /* renamed from: A */
    public static final int f16141A = 1635150182;

    /* renamed from: B */
    public static final int f16142B = 1635150195;

    /* renamed from: b */
    public static final String f16143b = "DfltImageHeaderParser";

    /* renamed from: c */
    public static final int f16144c = 4671814;

    /* renamed from: d */
    public static final int f16145d = -1991225785;

    /* renamed from: e */
    public static final int f16146e = 65496;

    /* renamed from: f */
    public static final int f16147f = 19789;

    /* renamed from: g */
    public static final int f16148g = 18761;

    /* renamed from: j */
    public static final int f16151j = 218;

    /* renamed from: k */
    public static final int f16152k = 217;

    /* renamed from: l */
    public static final int f16153l = 255;

    /* renamed from: m */
    public static final int f16154m = 225;

    /* renamed from: n */
    public static final int f16155n = 274;

    /* renamed from: p */
    public static final int f16157p = 1380533830;

    /* renamed from: q */
    public static final int f16158q = 1464156752;

    /* renamed from: r */
    public static final int f16159r = 1448097792;

    /* renamed from: s */
    public static final int f16160s = -256;

    /* renamed from: t */
    public static final int f16161t = 255;

    /* renamed from: u */
    public static final int f16162u = 88;

    /* renamed from: v */
    public static final int f16163v = 76;

    /* renamed from: w */
    public static final int f16164w = 2;

    /* renamed from: x */
    public static final int f16165x = 16;

    /* renamed from: y */
    public static final int f16166y = 8;

    /* renamed from: z */
    public static final int f16167z = 1718909296;

    /* renamed from: h */
    public static final String f16149h = "Exif\u0000\u0000";

    /* renamed from: i */
    public static final byte[] f16150i = f16149h.getBytes(Charset.forName("UTF-8"));

    /* renamed from: o */
    public static final int[] f16156o = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface Reader {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class EndOfFileException extends IOException {
            private static final long serialVersionUID = 1;

            public EndOfFileException() {
                super("Unexpectedly reached end of a file");
            }
        }

        /* renamed from: a */
        int mo17931a() throws IOException;

        /* renamed from: b */
        short mo17932b() throws IOException;

        int read(byte[] bArr, int i11) throws IOException;

        long skip(long j11) throws IOException;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser$a */
    public static final class C5487a implements Reader {

        /* renamed from: a */
        public final ByteBuffer f16168a;

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: b */
        public short mo17932b() throws Reader.EndOfFileException {
            if (this.f16168a.remaining() >= 1) {
                return (short) (this.f16168a.get() & 255);
            }
            throw new Reader.EndOfFileException();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public int read(byte[] bArr, int i11) {
            int iMin = Math.min(i11, this.f16168a.remaining());
            if (iMin == 0) {
                return -1;
            }
            this.f16168a.get(bArr, 0, iMin);
            return iMin;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public long skip(long j11) {
            int iMin = (int) Math.min(this.f16168a.remaining(), j11);
            ByteBuffer byteBuffer = this.f16168a;
            byteBuffer.position(byteBuffer.position() + iMin);
            return iMin;
        }

        public C5487a(ByteBuffer byteBuffer) {
            this.f16168a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: a */
        public int mo17931a() throws Reader.EndOfFileException {
            return (mo17932b() << 8) | mo17932b();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser$b */
    public static final class C5488b {

        /* renamed from: a */
        public final ByteBuffer f16169a;

        /* renamed from: a */
        public short m17933a(int i11) {
            if (m17935c(i11, 2)) {
                return this.f16169a.getShort(i11);
            }
            return (short) -1;
        }

        /* renamed from: b */
        public int m17934b(int i11) {
            if (m17935c(i11, 4)) {
                return this.f16169a.getInt(i11);
            }
            return -1;
        }

        /* renamed from: c */
        public final boolean m17935c(int i11, int i12) {
            return this.f16169a.remaining() - i11 >= i12;
        }

        /* renamed from: d */
        public int m17936d() {
            return this.f16169a.remaining();
        }

        /* renamed from: e */
        public void m17937e(ByteOrder byteOrder) {
            this.f16169a.order(byteOrder);
        }

        public C5488b(byte[] bArr, int i11) {
            this.f16169a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser$c */
    public static final class C5489c implements Reader {

        /* renamed from: a */
        public final InputStream f16170a;

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public int read(byte[] bArr, int i11) throws IOException {
            int i12 = 0;
            int i13 = 0;
            while (i12 < i11 && (i13 = this.f16170a.read(bArr, i12, i11 - i12)) != -1) {
                i12 += i13;
            }
            if (i12 == 0 && i13 == -1) {
                throw new Reader.EndOfFileException();
            }
            return i12;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: b */
        public short mo17932b() throws IOException {
            int i11 = this.f16170a.read();
            if (i11 != -1) {
                return (short) i11;
            }
            throw new Reader.EndOfFileException();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public long skip(long j11) throws IOException {
            if (j11 < 0) {
                return 0L;
            }
            long j12 = j11;
            while (j12 > 0) {
                long jSkip = this.f16170a.skip(j12);
                if (jSkip <= 0) {
                    if (this.f16170a.read() == -1) {
                        break;
                    }
                    jSkip = 1;
                }
                j12 -= jSkip;
            }
            return j11 - j12;
        }

        public C5489c(InputStream inputStream) {
            this.f16170a = inputStream;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: a */
        public int mo17931a() throws IOException {
            return (mo17932b() << 8) | mo17932b();
        }
    }

    /* renamed from: k */
    public static int m17924k(C5488b c5488b) {
        ByteOrder byteOrder;
        short sM17933a = c5488b.m17933a(6);
        if (sM17933a != 18761) {
            if (sM17933a != 19789 && Log.isLoggable(f16143b, 3)) {
                Log.d(f16143b, "Unknown endianness = " + ((int) sM17933a));
            }
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        c5488b.m17937e(byteOrder);
        int iM17934b = c5488b.m17934b(10) + 6;
        short sM17933a2 = c5488b.m17933a(iM17934b);
        for (int i11 = 0; i11 < sM17933a2; i11++) {
            int iM17922e = m17922e(iM17934b, i11);
            short sM17933a3 = c5488b.m17933a(iM17922e);
            if (sM17933a3 == 274) {
                short sM17933a4 = c5488b.m17933a(iM17922e + 2);
                if (sM17933a4 >= 1 && sM17933a4 <= 12) {
                    int iM17934b2 = c5488b.m17934b(iM17922e + 4);
                    if (iM17934b2 >= 0) {
                        if (Log.isLoggable(f16143b, 3)) {
                            Log.d(f16143b, "Got tagIndex=" + i11 + " tagType=" + ((int) sM17933a3) + " formatCode=" + ((int) sM17933a4) + " componentCount=" + iM17934b2);
                        }
                        int i12 = iM17934b2 + f16156o[sM17933a4];
                        if (i12 <= 4) {
                            int i13 = iM17922e + 8;
                            if (i13 >= 0 && i13 <= c5488b.m17936d()) {
                                if (i12 >= 0 && i12 + i13 <= c5488b.m17936d()) {
                                    return c5488b.m17933a(i13);
                                }
                                if (Log.isLoggable(f16143b, 3)) {
                                    Log.d(f16143b, "Illegal number of bytes for TI tag data tagType=" + ((int) sM17933a3));
                                }
                            } else if (Log.isLoggable(f16143b, 3)) {
                                Log.d(f16143b, "Illegal tagValueOffset=" + i13 + " tagType=" + ((int) sM17933a3));
                            }
                        } else if (Log.isLoggable(f16143b, 3)) {
                            Log.d(f16143b, "Got byte count > 4, not orientation, continuing, formatCode=" + ((int) sM17933a4));
                        }
                    } else if (Log.isLoggable(f16143b, 3)) {
                        Log.d(f16143b, "Negative tiff component count");
                    }
                } else if (Log.isLoggable(f16143b, 3)) {
                    Log.d(f16143b, "Got invalid format code = " + ((int) sM17933a4));
                }
            }
        }
        return -1;
    }

    /* renamed from: f */
    public final int m17925f(Reader reader, InterfaceC5444b interfaceC5444b) throws IOException {
        try {
            int iMo17931a = reader.mo17931a();
            if (!m17923h(iMo17931a)) {
                if (Log.isLoggable(f16143b, 3)) {
                    Log.d(f16143b, "Parser doesn't handle magic number: " + iMo17931a);
                }
                return -1;
            }
            int iM17928j = m17928j(reader);
            if (iM17928j == -1) {
                if (Log.isLoggable(f16143b, 3)) {
                    Log.d(f16143b, "Failed to parse exif segment length, or exif segment not found");
                }
                return -1;
            }
            byte[] bArr = (byte[]) interfaceC5444b.mo17695c(iM17928j, byte[].class);
            try {
                return m17929l(reader, bArr, iM17928j);
            } finally {
                interfaceC5444b.put(bArr);
            }
        } catch (Reader.EndOfFileException unused) {
            return -1;
        }
    }

    /* renamed from: i */
    public final boolean m17927i(byte[] bArr, int i11) {
        boolean z11 = bArr != null && i11 > f16150i.length;
        if (z11) {
            int i12 = 0;
            while (true) {
                byte[] bArr2 = f16150i;
                if (i12 >= bArr2.length) {
                    break;
                }
                if (bArr[i12] != bArr2[i12]) {
                    return false;
                }
                i12++;
            }
        }
        return z11;
    }

    /* renamed from: e */
    public static int m17922e(int i11, int i12) {
        return i11 + 2 + (i12 * 12);
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: a */
    public int mo17607a(@NonNull ByteBuffer byteBuffer, @NonNull InterfaceC5444b interfaceC5444b) throws IOException {
        return m17925f(new C5487a((ByteBuffer) C3114l.m5082d(byteBuffer)), (InterfaceC5444b) C3114l.m5082d(interfaceC5444b));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    @NonNull
    /* renamed from: b */
    public ImageHeaderParser.ImageType mo17608b(@NonNull InputStream inputStream) throws IOException {
        return m17926g(new C5489c((InputStream) C3114l.m5082d(inputStream)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: c */
    public int mo17609c(@NonNull InputStream inputStream, @NonNull InterfaceC5444b interfaceC5444b) throws IOException {
        return m17925f(new C5489c((InputStream) C3114l.m5082d(inputStream)), (InterfaceC5444b) C3114l.m5082d(interfaceC5444b));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    @NonNull
    /* renamed from: d */
    public ImageHeaderParser.ImageType mo17610d(@NonNull ByteBuffer byteBuffer) throws IOException {
        return m17926g(new C5487a((ByteBuffer) C3114l.m5082d(byteBuffer)));
    }

    /* renamed from: h */
    public static boolean m17923h(int i11) {
        if ((i11 & f16146e) != 65496 && i11 != 19789 && i11 != 18761) {
            return false;
        }
        return true;
    }

    @NonNull
    /* renamed from: g */
    public final ImageHeaderParser.ImageType m17926g(Reader reader) throws IOException {
        try {
            int iMo17931a = reader.mo17931a();
            if (iMo17931a == 65496) {
                return ImageHeaderParser.ImageType.JPEG;
            }
            int iMo17932b = (iMo17931a << 8) | reader.mo17932b();
            if (iMo17932b == 4671814) {
                return ImageHeaderParser.ImageType.GIF;
            }
            int iMo17932b2 = (iMo17932b << 8) | reader.mo17932b();
            if (iMo17932b2 == -1991225785) {
                reader.skip(21L);
                try {
                    if (reader.mo17932b() >= 3) {
                        return ImageHeaderParser.ImageType.PNG_A;
                    }
                    return ImageHeaderParser.ImageType.PNG;
                } catch (Reader.EndOfFileException unused) {
                    return ImageHeaderParser.ImageType.PNG;
                }
            }
            if (iMo17932b2 != 1380533830) {
                if (m17930m(reader, iMo17932b2)) {
                    return ImageHeaderParser.ImageType.AVIF;
                }
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            reader.skip(4L);
            if (((reader.mo17931a() << 16) | reader.mo17931a()) != 1464156752) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int iMo17931a2 = (reader.mo17931a() << 16) | reader.mo17931a();
            if ((iMo17931a2 & (-256)) != 1448097792) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int i11 = iMo17931a2 & 255;
            if (i11 == 88) {
                reader.skip(4L);
                short sMo17932b = reader.mo17932b();
                if ((sMo17932b & 2) != 0) {
                    return ImageHeaderParser.ImageType.ANIMATED_WEBP;
                }
                if ((sMo17932b & 16) != 0) {
                    return ImageHeaderParser.ImageType.WEBP_A;
                }
                return ImageHeaderParser.ImageType.WEBP;
            }
            if (i11 == 76) {
                reader.skip(4L);
                if ((reader.mo17932b() & 8) != 0) {
                    return ImageHeaderParser.ImageType.WEBP_A;
                }
                return ImageHeaderParser.ImageType.WEBP;
            }
            return ImageHeaderParser.ImageType.WEBP;
        } catch (Reader.EndOfFileException unused2) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
    }

    /* renamed from: j */
    public final int m17928j(Reader reader) throws IOException {
        short sMo17932b;
        int iMo17931a;
        long j11;
        long jSkip;
        do {
            short sMo17932b2 = reader.mo17932b();
            if (sMo17932b2 != 255) {
                if (Log.isLoggable(f16143b, 3)) {
                    Log.d(f16143b, "Unknown segmentId=" + ((int) sMo17932b2));
                }
                return -1;
            }
            sMo17932b = reader.mo17932b();
            if (sMo17932b == 218) {
                return -1;
            }
            if (sMo17932b == 217) {
                if (Log.isLoggable(f16143b, 3)) {
                    Log.d(f16143b, "Found MARKER_EOI in exif segment");
                }
                return -1;
            }
            iMo17931a = reader.mo17931a() - 2;
            if (sMo17932b != 225) {
                j11 = iMo17931a;
                jSkip = reader.skip(j11);
            } else {
                return iMo17931a;
            }
        } while (jSkip == j11);
        if (Log.isLoggable(f16143b, 3)) {
            Log.d(f16143b, "Unable to skip enough data, type: " + ((int) sMo17932b) + ", wanted to skip: " + iMo17931a + ", but actually skipped: " + jSkip);
        }
        return -1;
    }

    /* renamed from: l */
    public final int m17929l(Reader reader, byte[] bArr, int i11) throws IOException {
        int i12 = reader.read(bArr, i11);
        if (i12 != i11) {
            if (Log.isLoggable(f16143b, 3)) {
                Log.d(f16143b, "Unable to read exif segment data, length: " + i11 + ", actually read: " + i12);
            }
            return -1;
        }
        if (m17927i(bArr, i11)) {
            return m17924k(new C5488b(bArr, i11));
        }
        if (Log.isLoggable(f16143b, 3)) {
            Log.d(f16143b, "Missing jpeg exif preamble");
        }
        return -1;
    }

    /* renamed from: m */
    public final boolean m17930m(Reader reader, int i11) throws IOException {
        if (((reader.mo17931a() << 16) | reader.mo17931a()) != 1718909296) {
            return false;
        }
        int iMo17931a = (reader.mo17931a() << 16) | reader.mo17931a();
        if (iMo17931a == 1635150182 || iMo17931a == 1635150195) {
            return true;
        }
        reader.skip(4L);
        int i12 = i11 - 16;
        if (i12 % 4 != 0) {
            return false;
        }
        int i13 = 0;
        while (i13 < 5 && i12 > 0) {
            int iMo17931a2 = (reader.mo17931a() << 16) | reader.mo17931a();
            if (iMo17931a2 == 1635150182 || iMo17931a2 == 1635150195) {
                return true;
            }
            i13++;
            i12 -= 4;
        }
        return false;
    }
}
