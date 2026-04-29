package p732l3;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;
import p732l3.InterfaceC37310a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: l3.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C37315f implements InterfaceC37310a {

    /* renamed from: A */
    public static final String f137863A = "f";

    /* renamed from: B */
    public static final int f137864B = 4096;

    /* renamed from: C */
    public static final int f137865C = -1;

    /* renamed from: D */
    public static final int f137866D = -1;

    /* renamed from: E */
    public static final int f137867E = 4;

    /* renamed from: F */
    public static final int f137868F = 255;

    /* renamed from: G */
    @ColorInt
    public static final int f137869G = 0;

    /* renamed from: f */
    @ColorInt
    public int[] f137870f;

    /* renamed from: g */
    @ColorInt
    public final int[] f137871g;

    /* renamed from: h */
    public final InterfaceC37310a.a f137872h;

    /* renamed from: i */
    public ByteBuffer f137873i;

    /* renamed from: j */
    public byte[] f137874j;

    /* renamed from: k */
    public C37313d f137875k;

    /* renamed from: l */
    public short[] f137876l;

    /* renamed from: m */
    public byte[] f137877m;

    /* renamed from: n */
    public byte[] f137878n;

    /* renamed from: o */
    public byte[] f137879o;

    /* renamed from: p */
    @ColorInt
    public int[] f137880p;

    /* renamed from: q */
    public int f137881q;

    /* renamed from: r */
    public C37312c f137882r;

    /* renamed from: s */
    public Bitmap f137883s;

    /* renamed from: t */
    public boolean f137884t;

    /* renamed from: u */
    public int f137885u;

    /* renamed from: v */
    public int f137886v;

    /* renamed from: w */
    public int f137887w;

    /* renamed from: x */
    public int f137888x;

    /* renamed from: y */
    @Nullable
    public Boolean f137889y;

    /* renamed from: z */
    @NonNull
    public Bitmap.Config f137890z;

    public C37315f(@NonNull InterfaceC37310a.a aVar, C37312c c37312c, ByteBuffer byteBuffer) {
        this(aVar, c37312c, byteBuffer, 1);
    }

    @Override // p732l3.InterfaceC37310a
    /* renamed from: a */
    public synchronized void mo153511a(@NonNull C37312c c37312c, @NonNull ByteBuffer byteBuffer, int i11) {
        try {
            if (i11 <= 0) {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i11);
            }
            int iHighestOneBit = Integer.highestOneBit(i11);
            this.f137885u = 0;
            this.f137882r = c37312c;
            this.f137881q = -1;
            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            this.f137873i = byteBufferAsReadOnlyBuffer;
            byteBufferAsReadOnlyBuffer.position(0);
            this.f137873i.order(ByteOrder.LITTLE_ENDIAN);
            this.f137884t = false;
            Iterator<C37311b> it = c37312c.f137830e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (it.next().f137819g == 3) {
                    this.f137884t = true;
                    break;
                }
            }
            this.f137886v = iHighestOneBit;
            int i12 = c37312c.f137831f;
            this.f137888x = i12 / iHighestOneBit;
            int i13 = c37312c.f137832g;
            this.f137887w = i13 / iHighestOneBit;
            this.f137879o = this.f137872h.mo153525a(i12 * i13);
            this.f137880p = this.f137872h.mo153528d(this.f137888x * this.f137887w);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // p732l3.InterfaceC37310a
    /* renamed from: c */
    public synchronized void mo153513c(@NonNull C37312c c37312c, @NonNull byte[] bArr) {
        mo153522l(c37312c, ByteBuffer.wrap(bArr));
    }

    @Override // p732l3.InterfaceC37310a
    public void clear() {
        this.f137882r = null;
        byte[] bArr = this.f137879o;
        if (bArr != null) {
            this.f137872h.mo153529e(bArr);
        }
        int[] iArr = this.f137880p;
        if (iArr != null) {
            this.f137872h.mo153530f(iArr);
        }
        Bitmap bitmap = this.f137883s;
        if (bitmap != null) {
            this.f137872h.mo153527c(bitmap);
        }
        this.f137883s = null;
        this.f137873i = null;
        this.f137889y = null;
        byte[] bArr2 = this.f137874j;
        if (bArr2 != null) {
            this.f137872h.mo153529e(bArr2);
        }
    }

    @Override // p732l3.InterfaceC37310a
    /* renamed from: e */
    public void mo153515e() {
        this.f137881q = -1;
    }

    @Override // p732l3.InterfaceC37310a
    @Nullable
    public synchronized Bitmap getNextFrame() {
        try {
            if (this.f137882r.f137828c <= 0 || this.f137881q < 0) {
                String str = f137863A;
                if (Log.isLoggable(str, 3)) {
                    Log.d(str, "Unable to decode frame, frameCount=" + this.f137882r.f137828c + ", framePointer=" + this.f137881q);
                }
                this.f137885u = 1;
            }
            int i11 = this.f137885u;
            if (i11 != 1 && i11 != 2) {
                this.f137885u = 0;
                if (this.f137874j == null) {
                    this.f137874j = this.f137872h.mo153525a(255);
                }
                C37311b c37311b = this.f137882r.f137830e.get(this.f137881q);
                int i12 = this.f137881q - 1;
                C37311b c37311b2 = i12 >= 0 ? this.f137882r.f137830e.get(i12) : null;
                int[] iArr = c37311b.f137823k;
                if (iArr == null) {
                    iArr = this.f137882r.f137826a;
                }
                this.f137870f = iArr;
                if (iArr == null) {
                    String str2 = f137863A;
                    if (Log.isLoggable(str2, 3)) {
                        Log.d(str2, "No valid color table found for frame #" + this.f137881q);
                    }
                    this.f137885u = 1;
                    return null;
                }
                if (c37311b.f137818f) {
                    System.arraycopy(iArr, 0, this.f137871g, 0, iArr.length);
                    int[] iArr2 = this.f137871g;
                    this.f137870f = iArr2;
                    iArr2[c37311b.f137820h] = 0;
                    if (c37311b.f137819g == 2 && this.f137881q == 0) {
                        this.f137889y = Boolean.TRUE;
                    }
                }
                return m153563w(c37311b, c37311b2);
            }
            String str3 = f137863A;
            if (Log.isLoggable(str3, 3)) {
                Log.d(str3, "Unable to decode frame, status=" + this.f137885u);
            }
            return null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // p732l3.InterfaceC37310a
    /* renamed from: l */
    public synchronized void mo153522l(@NonNull C37312c c37312c, @NonNull ByteBuffer byteBuffer) {
        mo153511a(c37312c, byteBuffer, 1);
    }

    @ColorInt
    /* renamed from: o */
    public final int m153555o(int i11, int i12, int i13) {
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        for (int i19 = i11; i19 < this.f137886v + i11; i19++) {
            byte[] bArr = this.f137879o;
            if (i19 >= bArr.length || i19 >= i12) {
                break;
            }
            int i21 = this.f137870f[bArr[i19] & 255];
            if (i21 != 0) {
                i14 += (i21 >> 24) & 255;
                i15 += (i21 >> 16) & 255;
                i16 += (i21 >> 8) & 255;
                i17 += i21 & 255;
                i18++;
            }
        }
        int i22 = i11 + i13;
        for (int i23 = i22; i23 < this.f137886v + i22; i23++) {
            byte[] bArr2 = this.f137879o;
            if (i23 >= bArr2.length || i23 >= i12) {
                break;
            }
            int i24 = this.f137870f[bArr2[i23] & 255];
            if (i24 != 0) {
                i14 += (i24 >> 24) & 255;
                i15 += (i24 >> 16) & 255;
                i16 += (i24 >> 8) & 255;
                i17 += i24 & 255;
                i18++;
            }
        }
        if (i18 == 0) {
            return 0;
        }
        return ((i14 / i18) << 24) | ((i15 / i18) << 16) | ((i16 / i18) << 8) | (i17 / i18);
    }

    @Override // p732l3.InterfaceC37310a
    public synchronized int read(@Nullable byte[] bArr) {
        try {
            C37312c c37312cM153538d = m153559s().m153552r(bArr).m153538d();
            this.f137882r = c37312cM153538d;
            if (bArr != null) {
                mo153513c(c37312cM153538d, bArr);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f137885u;
    }

    public C37315f(@NonNull InterfaceC37310a.a aVar, C37312c c37312c, ByteBuffer byteBuffer, int i11) {
        this(aVar);
        mo153511a(c37312c, byteBuffer, i11);
    }

    @Override // p732l3.InterfaceC37310a
    public void advance() {
        this.f137881q = (this.f137881q + 1) % this.f137882r.f137828c;
    }

    @Override // p732l3.InterfaceC37310a
    /* renamed from: b */
    public void mo153512b(@NonNull Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.f137890z = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
    }

    @Override // p732l3.InterfaceC37310a
    @Deprecated
    /* renamed from: d */
    public int mo153514d() {
        int i11 = this.f137882r.f137838m;
        if (i11 == -1) {
            return 1;
        }
        return i11;
    }

    @Override // p732l3.InterfaceC37310a
    /* renamed from: f */
    public int mo153516f() {
        return this.f137881q;
    }

    @Override // p732l3.InterfaceC37310a
    /* renamed from: g */
    public int mo153517g(@Nullable InputStream inputStream, int i11) throws IOException {
        if (inputStream != null) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i11 > 0 ? i11 + 4096 : 16384);
                byte[] bArr = new byte[16384];
                while (true) {
                    int i12 = inputStream.read(bArr, 0, 16384);
                    if (i12 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i12);
                }
                byteArrayOutputStream.flush();
                read(byteArrayOutputStream.toByteArray());
            } catch (IOException e11) {
                Log.w(f137863A, "Error reading data from stream", e11);
            }
        } else {
            this.f137885u = 2;
        }
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e12) {
                Log.w(f137863A, "Error closing stream", e12);
            }
        }
        return this.f137885u;
    }

    @Override // p732l3.InterfaceC37310a
    @NonNull
    public ByteBuffer getData() {
        return this.f137873i;
    }

    @Override // p732l3.InterfaceC37310a
    public int getHeight() {
        return this.f137882r.f137832g;
    }

    @Override // p732l3.InterfaceC37310a
    public int getStatus() {
        return this.f137885u;
    }

    @Override // p732l3.InterfaceC37310a
    public int getWidth() {
        return this.f137882r.f137831f;
    }

    @Override // p732l3.InterfaceC37310a
    /* renamed from: h */
    public int mo153518h() {
        return this.f137873i.limit() + this.f137879o.length + (this.f137880p.length * 4);
    }

    @Override // p732l3.InterfaceC37310a
    /* renamed from: i */
    public int mo153519i() {
        return this.f137882r.f137828c;
    }

    @Override // p732l3.InterfaceC37310a
    /* renamed from: j */
    public int mo153520j(int i11) {
        if (i11 < 0) {
            return -1;
        }
        C37312c c37312c = this.f137882r;
        if (i11 < c37312c.f137828c) {
            return c37312c.f137830e.get(i11).f137821i;
        }
        return -1;
    }

    @Override // p732l3.InterfaceC37310a
    /* renamed from: k */
    public int mo153521k() {
        int i11 = this.f137882r.f137838m;
        if (i11 == -1) {
            return 1;
        }
        if (i11 == 0) {
            return 0;
        }
        return i11 + 1;
    }

    @Override // p732l3.InterfaceC37310a
    /* renamed from: m */
    public int mo153523m() {
        int i11;
        if (this.f137882r.f137828c <= 0 || (i11 = this.f137881q) < 0) {
            return 0;
        }
        return mo153520j(i11);
    }

    @Override // p732l3.InterfaceC37310a
    /* renamed from: n */
    public int mo153524n() {
        return this.f137882r.f137838m;
    }

    /* renamed from: p */
    public final void m153556p(C37311b c37311b) {
        int i11;
        int i12;
        int i13;
        int i14;
        int[] iArr = this.f137880p;
        int i15 = c37311b.f137816d;
        int i16 = this.f137886v;
        int i17 = i15 / i16;
        int i18 = c37311b.f137814b / i16;
        int i19 = c37311b.f137815c / i16;
        int i21 = c37311b.f137813a / i16;
        boolean z11 = this.f137881q == 0;
        int i22 = this.f137888x;
        int i23 = this.f137887w;
        byte[] bArr = this.f137879o;
        int[] iArr2 = this.f137870f;
        Boolean bool = this.f137889y;
        int i24 = 8;
        int i25 = 0;
        int i26 = 0;
        int i27 = 1;
        while (i26 < i17) {
            int[] iArr3 = iArr;
            if (c37311b.f137817e) {
                if (i25 >= i17) {
                    int i28 = i27 + 1;
                    i11 = i17;
                    if (i28 == 2) {
                        i27 = i28;
                        i25 = 4;
                    } else if (i28 == 3) {
                        i27 = i28;
                        i25 = 2;
                        i24 = 4;
                    } else if (i28 != 4) {
                        i27 = i28;
                    } else {
                        i27 = i28;
                        i25 = 1;
                        i24 = 2;
                    }
                } else {
                    i11 = i17;
                }
                i12 = i25 + i24;
            } else {
                i11 = i17;
                i12 = i25;
                i25 = i26;
            }
            int i29 = i25 + i18;
            boolean z12 = i16 == 1;
            if (i29 < i23) {
                int i31 = i29 * i22;
                int i32 = i31 + i21;
                int i33 = i32 + i19;
                int i34 = i31 + i22;
                if (i34 < i33) {
                    i33 = i34;
                }
                i13 = i12;
                int i35 = i26 * i16 * c37311b.f137815c;
                if (z12) {
                    int i36 = i32;
                    while (i36 < i33) {
                        int i37 = i36;
                        int i38 = iArr2[bArr[i35] & 255];
                        if (i38 != 0) {
                            iArr3[i37] = i38;
                        } else if (z11 && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i35 += i16;
                        i36 = i37 + 1;
                    }
                } else {
                    int i39 = ((i33 - i32) * i16) + i35;
                    i14 = i16;
                    int i41 = i32;
                    while (i41 < i33) {
                        int i42 = i33;
                        int iM153555o = m153555o(i35, i39, c37311b.f137815c);
                        if (iM153555o != 0) {
                            iArr3[i41] = iM153555o;
                        } else if (z11 && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i35 += i14;
                        i41++;
                        i33 = i42;
                    }
                    i26++;
                    i16 = i14;
                    iArr = iArr3;
                    i17 = i11;
                    i25 = i13;
                }
            } else {
                i13 = i12;
            }
            i14 = i16;
            i26++;
            i16 = i14;
            iArr = iArr3;
            i17 = i11;
            i25 = i13;
        }
        if (this.f137889y == null) {
            this.f137889y = Boolean.valueOf(bool == null ? false : bool.booleanValue());
        }
    }

    /* renamed from: q */
    public final void m153557q(C37311b c37311b) {
        C37311b c37311b2 = c37311b;
        int[] iArr = this.f137880p;
        int i11 = c37311b2.f137816d;
        int i12 = c37311b2.f137814b;
        int i13 = c37311b2.f137815c;
        int i14 = c37311b2.f137813a;
        boolean z11 = this.f137881q == 0;
        int i15 = this.f137888x;
        byte[] bArr = this.f137879o;
        int[] iArr2 = this.f137870f;
        int i16 = 0;
        byte b11 = -1;
        while (i16 < i11) {
            int i17 = (i16 + i12) * i15;
            int i18 = i17 + i14;
            int i19 = i18 + i13;
            int i21 = i17 + i15;
            if (i21 < i19) {
                i19 = i21;
            }
            int i22 = c37311b2.f137815c * i16;
            int i23 = i18;
            while (i23 < i19) {
                byte b12 = bArr[i22];
                int[] iArr3 = iArr;
                int i24 = b12 & 255;
                if (i24 != b11) {
                    int i25 = iArr2[i24];
                    if (i25 != 0) {
                        iArr3[i23] = i25;
                    } else {
                        b11 = b12;
                    }
                }
                i22++;
                i23++;
                iArr = iArr3;
            }
            i16++;
            c37311b2 = c37311b;
        }
        Boolean bool = this.f137889y;
        this.f137889y = Boolean.valueOf((bool != null && bool.booleanValue()) || (this.f137889y == null && z11 && b11 != -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v15, types: [short] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* renamed from: r */
    public final void m153558r(C37311b c37311b) {
        int i11;
        int i12;
        byte[] bArr;
        short s11;
        C37315f c37315f = this;
        if (c37311b != null) {
            c37315f.f137873i.position(c37311b.f137822j);
        }
        if (c37311b == null) {
            C37312c c37312c = c37315f.f137882r;
            i11 = c37312c.f137831f;
            i12 = c37312c.f137832g;
        } else {
            i11 = c37311b.f137815c;
            i12 = c37311b.f137816d;
        }
        int i13 = i11 * i12;
        byte[] bArr2 = c37315f.f137879o;
        if (bArr2 == null || bArr2.length < i13) {
            c37315f.f137879o = c37315f.f137872h.mo153525a(i13);
        }
        byte[] bArr3 = c37315f.f137879o;
        if (c37315f.f137876l == null) {
            c37315f.f137876l = new short[4096];
        }
        short[] sArr = c37315f.f137876l;
        if (c37315f.f137877m == null) {
            c37315f.f137877m = new byte[4096];
        }
        byte[] bArr4 = c37315f.f137877m;
        if (c37315f.f137878n == null) {
            c37315f.f137878n = new byte[4097];
        }
        byte[] bArr5 = c37315f.f137878n;
        int iM153562v = c37315f.m153562v();
        int i14 = 1 << iM153562v;
        int i15 = i14 + 1;
        int i16 = i14 + 2;
        int i17 = iM153562v + 1;
        int i18 = (1 << i17) - 1;
        for (int i19 = 0; i19 < i14; i19++) {
            sArr[i19] = 0;
            bArr4[i19] = (byte) i19;
        }
        byte[] bArr6 = c37315f.f137874j;
        int i21 = i17;
        int i22 = i16;
        int i23 = i18;
        int i24 = 0;
        int iM153561u = 0;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        int i28 = 0;
        int i29 = -1;
        int i31 = 0;
        int i32 = 0;
        while (true) {
            if (i24 >= i13) {
                break;
            }
            if (iM153561u == 0) {
                iM153561u = c37315f.m153561u();
                if (iM153561u <= 0) {
                    c37315f.f137885u = 3;
                    break;
                }
                i25 = 0;
            }
            i27 += (bArr6[i25] & 255) << i26;
            i25++;
            iM153561u--;
            int i33 = i26 + 8;
            int i34 = i22;
            int i35 = i29;
            int i36 = i21;
            short[] sArr2 = sArr;
            int i37 = i32;
            while (true) {
                bArr = bArr4;
                if (i33 < i36) {
                    i22 = i34;
                    i32 = i37;
                    break;
                }
                int i38 = i27 & i23;
                i27 >>= i36;
                i33 -= i36;
                if (i38 == i14) {
                    i36 = i17;
                    i34 = i16;
                    i23 = i18;
                    bArr4 = bArr;
                    i35 = -1;
                } else {
                    if (i38 == i15) {
                        i32 = i37;
                        i22 = i34;
                        break;
                    }
                    byte[] bArr7 = bArr5;
                    if (i35 == -1) {
                        bArr3[i28] = bArr[i38];
                        i28++;
                        i24++;
                        i35 = i38;
                        i37 = i35;
                        bArr4 = bArr;
                        bArr5 = bArr7;
                    } else {
                        if (i38 >= i34) {
                            bArr7[i31] = (byte) i37;
                            i31++;
                            s11 = i35;
                        } else {
                            s11 = i38;
                        }
                        while (s11 >= i14) {
                            bArr7[i31] = bArr[s11];
                            i31++;
                            s11 = sArr2[s11];
                        }
                        int i39 = bArr[s11] & 255;
                        byte b11 = (byte) i39;
                        bArr3[i28] = b11;
                        while (true) {
                            i28++;
                            i24++;
                            if (i31 <= 0) {
                                break;
                            }
                            i31--;
                            bArr3[i28] = bArr7[i31];
                        }
                        if (i34 < 4096) {
                            sArr2[i34] = (short) i35;
                            bArr[i34] = b11;
                            i34++;
                            if ((i34 & i23) == 0 && i34 < 4096) {
                                i36++;
                                i23 += i34;
                            }
                        }
                        i35 = i38;
                        bArr4 = bArr;
                        bArr5 = bArr7;
                        i37 = i39;
                    }
                }
            }
            i26 = i33;
            sArr = sArr2;
            bArr4 = bArr;
            i29 = i35;
            i21 = i36;
            c37315f = this;
        }
        Arrays.fill(bArr3, i28, i13, (byte) 0);
    }

    @NonNull
    /* renamed from: s */
    public final C37313d m153559s() {
        if (this.f137875k == null) {
            this.f137875k = new C37313d();
        }
        return this.f137875k;
    }

    /* renamed from: t */
    public final Bitmap m153560t() {
        Boolean bool = this.f137889y;
        Bitmap bitmapMo153526b = this.f137872h.mo153526b(this.f137888x, this.f137887w, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.f137890z);
        bitmapMo153526b.setHasAlpha(true);
        return bitmapMo153526b;
    }

    /* renamed from: v */
    public final int m153562v() {
        return this.f137873i.get() & 255;
    }

    /* renamed from: w */
    public final Bitmap m153563w(C37311b c37311b, C37311b c37311b2) {
        int i11;
        int i12;
        Bitmap bitmap;
        int[] iArr = this.f137880p;
        int i13 = 0;
        if (c37311b2 == null) {
            Bitmap bitmap2 = this.f137883s;
            if (bitmap2 != null) {
                this.f137872h.mo153527c(bitmap2);
            }
            this.f137883s = null;
            Arrays.fill(iArr, 0);
        }
        if (c37311b2 != null && c37311b2.f137819g == 3 && this.f137883s == null) {
            Arrays.fill(iArr, 0);
        }
        if (c37311b2 != null && (i12 = c37311b2.f137819g) > 0) {
            if (i12 == 2) {
                if (!c37311b.f137818f) {
                    C37312c c37312c = this.f137882r;
                    int i14 = c37312c.f137837l;
                    if (c37311b.f137823k == null || c37312c.f137835j != c37311b.f137820h) {
                        i13 = i14;
                    }
                }
                int i15 = c37311b2.f137816d;
                int i16 = this.f137886v;
                int i17 = i15 / i16;
                int i18 = c37311b2.f137814b / i16;
                int i19 = c37311b2.f137815c / i16;
                int i21 = c37311b2.f137813a / i16;
                int i22 = this.f137888x;
                int i23 = (i18 * i22) + i21;
                int i24 = (i17 * i22) + i23;
                while (i23 < i24) {
                    int i25 = i23 + i19;
                    for (int i26 = i23; i26 < i25; i26++) {
                        iArr[i26] = i13;
                    }
                    i23 += this.f137888x;
                }
            } else if (i12 == 3 && (bitmap = this.f137883s) != null) {
                int i27 = this.f137888x;
                bitmap.getPixels(iArr, 0, i27, 0, 0, i27, this.f137887w);
            }
        }
        m153558r(c37311b);
        if (c37311b.f137817e || this.f137886v != 1) {
            m153556p(c37311b);
        } else {
            m153557q(c37311b);
        }
        if (this.f137884t && ((i11 = c37311b.f137819g) == 0 || i11 == 1)) {
            if (this.f137883s == null) {
                this.f137883s = m153560t();
            }
            Bitmap bitmap3 = this.f137883s;
            int i28 = this.f137888x;
            bitmap3.setPixels(iArr, 0, i28, 0, 0, i28, this.f137887w);
        }
        Bitmap bitmapM153560t = m153560t();
        int i29 = this.f137888x;
        bitmapM153560t.setPixels(iArr, 0, i29, 0, 0, i29, this.f137887w);
        return bitmapM153560t;
    }

    /* renamed from: u */
    public final int m153561u() {
        int iM153562v = m153562v();
        if (iM153562v <= 0) {
            return iM153562v;
        }
        ByteBuffer byteBuffer = this.f137873i;
        byteBuffer.get(this.f137874j, 0, Math.min(iM153562v, byteBuffer.remaining()));
        return iM153562v;
    }

    public C37315f(@NonNull InterfaceC37310a.a aVar) {
        this.f137871g = new int[256];
        this.f137890z = Bitmap.Config.ARGB_8888;
        this.f137872h = aVar;
        this.f137882r = new C37312c();
    }
}
