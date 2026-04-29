package p265l3;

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
import p265l3.InterfaceC6122a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: l3.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6127f implements InterfaceC6122a {

    /* renamed from: A */
    public static final String f18990A = "f";

    /* renamed from: B */
    public static final int f18991B = 4096;

    /* renamed from: C */
    public static final int f18992C = -1;

    /* renamed from: D */
    public static final int f18993D = -1;

    /* renamed from: E */
    public static final int f18994E = 4;

    /* renamed from: F */
    public static final int f18995F = 255;

    /* renamed from: G */
    @ColorInt
    public static final int f18996G = 0;

    /* renamed from: f */
    @ColorInt
    public int[] f18997f;

    /* renamed from: g */
    @ColorInt
    public final int[] f18998g;

    /* renamed from: h */
    public final InterfaceC6122a.a f18999h;

    /* renamed from: i */
    public ByteBuffer f19000i;

    /* renamed from: j */
    public byte[] f19001j;

    /* renamed from: k */
    public C6125d f19002k;

    /* renamed from: l */
    public short[] f19003l;

    /* renamed from: m */
    public byte[] f19004m;

    /* renamed from: n */
    public byte[] f19005n;

    /* renamed from: o */
    public byte[] f19006o;

    /* renamed from: p */
    @ColorInt
    public int[] f19007p;

    /* renamed from: q */
    public int f19008q;

    /* renamed from: r */
    public C6124c f19009r;

    /* renamed from: s */
    public Bitmap f19010s;

    /* renamed from: t */
    public boolean f19011t;

    /* renamed from: u */
    public int f19012u;

    /* renamed from: v */
    public int f19013v;

    /* renamed from: w */
    public int f19014w;

    /* renamed from: x */
    public int f19015x;

    /* renamed from: y */
    @Nullable
    public Boolean f19016y;

    /* renamed from: z */
    @NonNull
    public Bitmap.Config f19017z;

    public C6127f(@NonNull InterfaceC6122a.a aVar, C6124c c6124c, ByteBuffer byteBuffer) {
        this(aVar, c6124c, byteBuffer, 1);
    }

    @Override // p265l3.InterfaceC6122a
    /* renamed from: a */
    public synchronized void mo20542a(@NonNull C6124c c6124c, @NonNull ByteBuffer byteBuffer, int i9) {
        try {
            if (i9 <= 0) {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i9);
            }
            int iHighestOneBit = Integer.highestOneBit(i9);
            this.f19012u = 0;
            this.f19009r = c6124c;
            this.f19008q = -1;
            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            this.f19000i = byteBufferAsReadOnlyBuffer;
            byteBufferAsReadOnlyBuffer.position(0);
            this.f19000i.order(ByteOrder.LITTLE_ENDIAN);
            this.f19011t = false;
            Iterator<C6123b> it = c6124c.f18957e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (it.next().f18946g == 3) {
                    this.f19011t = true;
                    break;
                }
            }
            this.f19013v = iHighestOneBit;
            int i10 = c6124c.f18958f;
            this.f19015x = i10 / iHighestOneBit;
            int i11 = c6124c.f18959g;
            this.f19014w = i11 / iHighestOneBit;
            this.f19006o = this.f18999h.mo20556a(i10 * i11);
            this.f19007p = this.f18999h.mo20559d(this.f19015x * this.f19014w);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p265l3.InterfaceC6122a
    /* renamed from: c */
    public synchronized void mo20544c(@NonNull C6124c c6124c, @NonNull byte[] bArr) {
        mo20553l(c6124c, ByteBuffer.wrap(bArr));
    }

    @Override // p265l3.InterfaceC6122a
    public void clear() {
        this.f19009r = null;
        byte[] bArr = this.f19006o;
        if (bArr != null) {
            this.f18999h.mo20560e(bArr);
        }
        int[] iArr = this.f19007p;
        if (iArr != null) {
            this.f18999h.mo20561f(iArr);
        }
        Bitmap bitmap = this.f19010s;
        if (bitmap != null) {
            this.f18999h.mo20558c(bitmap);
        }
        this.f19010s = null;
        this.f19000i = null;
        this.f19016y = null;
        byte[] bArr2 = this.f19001j;
        if (bArr2 != null) {
            this.f18999h.mo20560e(bArr2);
        }
    }

    @Override // p265l3.InterfaceC6122a
    /* renamed from: e */
    public void mo20546e() {
        this.f19008q = -1;
    }

    @Override // p265l3.InterfaceC6122a
    @Nullable
    public synchronized Bitmap getNextFrame() {
        try {
            if (this.f19009r.f18955c <= 0 || this.f19008q < 0) {
                String str = f18990A;
                if (Log.isLoggable(str, 3)) {
                    Log.d(str, "Unable to decode frame, frameCount=" + this.f19009r.f18955c + ", framePointer=" + this.f19008q);
                }
                this.f19012u = 1;
            }
            int i9 = this.f19012u;
            if (i9 != 1 && i9 != 2) {
                this.f19012u = 0;
                if (this.f19001j == null) {
                    this.f19001j = this.f18999h.mo20556a(255);
                }
                C6123b c6123b = this.f19009r.f18957e.get(this.f19008q);
                int i10 = this.f19008q - 1;
                C6123b c6123b2 = i10 >= 0 ? this.f19009r.f18957e.get(i10) : null;
                int[] iArr = c6123b.f18950k;
                if (iArr == null) {
                    iArr = this.f19009r.f18953a;
                }
                this.f18997f = iArr;
                if (iArr == null) {
                    String str2 = f18990A;
                    if (Log.isLoggable(str2, 3)) {
                        Log.d(str2, "No valid color table found for frame #" + this.f19008q);
                    }
                    this.f19012u = 1;
                    return null;
                }
                if (c6123b.f18945f) {
                    System.arraycopy(iArr, 0, this.f18998g, 0, iArr.length);
                    int[] iArr2 = this.f18998g;
                    this.f18997f = iArr2;
                    iArr2[c6123b.f18947h] = 0;
                    if (c6123b.f18946g == 2 && this.f19008q == 0) {
                        this.f19016y = Boolean.TRUE;
                    }
                }
                return m20594w(c6123b, c6123b2);
            }
            String str3 = f18990A;
            if (Log.isLoggable(str3, 3)) {
                Log.d(str3, "Unable to decode frame, status=" + this.f19012u);
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p265l3.InterfaceC6122a
    /* renamed from: l */
    public synchronized void mo20553l(@NonNull C6124c c6124c, @NonNull ByteBuffer byteBuffer) {
        mo20542a(c6124c, byteBuffer, 1);
    }

    @ColorInt
    /* renamed from: o */
    public final int m20586o(int i9, int i10, int i11) {
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        for (int i17 = i9; i17 < this.f19013v + i9; i17++) {
            byte[] bArr = this.f19006o;
            if (i17 >= bArr.length || i17 >= i10) {
                break;
            }
            int i18 = this.f18997f[bArr[i17] & 255];
            if (i18 != 0) {
                i12 += (i18 >> 24) & 255;
                i13 += (i18 >> 16) & 255;
                i14 += (i18 >> 8) & 255;
                i15 += i18 & 255;
                i16++;
            }
        }
        int i19 = i9 + i11;
        for (int i20 = i19; i20 < this.f19013v + i19; i20++) {
            byte[] bArr2 = this.f19006o;
            if (i20 >= bArr2.length || i20 >= i10) {
                break;
            }
            int i21 = this.f18997f[bArr2[i20] & 255];
            if (i21 != 0) {
                i12 += (i21 >> 24) & 255;
                i13 += (i21 >> 16) & 255;
                i14 += (i21 >> 8) & 255;
                i15 += i21 & 255;
                i16++;
            }
        }
        if (i16 == 0) {
            return 0;
        }
        return ((i12 / i16) << 24) | ((i13 / i16) << 16) | ((i14 / i16) << 8) | (i15 / i16);
    }

    @Override // p265l3.InterfaceC6122a
    public synchronized int read(@Nullable byte[] bArr) {
        try {
            C6124c c6124cM20569d = m20590s().m20583r(bArr).m20569d();
            this.f19009r = c6124cM20569d;
            if (bArr != null) {
                mo20544c(c6124cM20569d, bArr);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f19012u;
    }

    public C6127f(@NonNull InterfaceC6122a.a aVar, C6124c c6124c, ByteBuffer byteBuffer, int i9) {
        this(aVar);
        mo20542a(c6124c, byteBuffer, i9);
    }

    @Override // p265l3.InterfaceC6122a
    public void advance() {
        this.f19008q = (this.f19008q + 1) % this.f19009r.f18955c;
    }

    @Override // p265l3.InterfaceC6122a
    /* renamed from: b */
    public void mo20543b(@NonNull Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.f19017z = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
    }

    @Override // p265l3.InterfaceC6122a
    @Deprecated
    /* renamed from: d */
    public int mo20545d() {
        int i9 = this.f19009r.f18965m;
        if (i9 == -1) {
            return 1;
        }
        return i9;
    }

    @Override // p265l3.InterfaceC6122a
    /* renamed from: f */
    public int mo20547f() {
        return this.f19008q;
    }

    @Override // p265l3.InterfaceC6122a
    /* renamed from: g */
    public int mo20548g(@Nullable InputStream inputStream, int i9) throws IOException {
        if (inputStream != null) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i9 > 0 ? i9 + 4096 : 16384);
                byte[] bArr = new byte[16384];
                while (true) {
                    int i10 = inputStream.read(bArr, 0, 16384);
                    if (i10 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i10);
                }
                byteArrayOutputStream.flush();
                read(byteArrayOutputStream.toByteArray());
            } catch (IOException e10) {
                Log.w(f18990A, "Error reading data from stream", e10);
            }
        } else {
            this.f19012u = 2;
        }
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e11) {
                Log.w(f18990A, "Error closing stream", e11);
            }
        }
        return this.f19012u;
    }

    @Override // p265l3.InterfaceC6122a
    @NonNull
    public ByteBuffer getData() {
        return this.f19000i;
    }

    @Override // p265l3.InterfaceC6122a
    public int getHeight() {
        return this.f19009r.f18959g;
    }

    @Override // p265l3.InterfaceC6122a
    public int getStatus() {
        return this.f19012u;
    }

    @Override // p265l3.InterfaceC6122a
    public int getWidth() {
        return this.f19009r.f18958f;
    }

    @Override // p265l3.InterfaceC6122a
    /* renamed from: h */
    public int mo20549h() {
        return this.f19000i.limit() + this.f19006o.length + (this.f19007p.length * 4);
    }

    @Override // p265l3.InterfaceC6122a
    /* renamed from: i */
    public int mo20550i() {
        return this.f19009r.f18955c;
    }

    @Override // p265l3.InterfaceC6122a
    /* renamed from: j */
    public int mo20551j(int i9) {
        if (i9 < 0) {
            return -1;
        }
        C6124c c6124c = this.f19009r;
        if (i9 < c6124c.f18955c) {
            return c6124c.f18957e.get(i9).f18948i;
        }
        return -1;
    }

    @Override // p265l3.InterfaceC6122a
    /* renamed from: k */
    public int mo20552k() {
        int i9 = this.f19009r.f18965m;
        if (i9 == -1) {
            return 1;
        }
        if (i9 == 0) {
            return 0;
        }
        return i9 + 1;
    }

    @Override // p265l3.InterfaceC6122a
    /* renamed from: m */
    public int mo20554m() {
        int i9;
        if (this.f19009r.f18955c <= 0 || (i9 = this.f19008q) < 0) {
            return 0;
        }
        return mo20551j(i9);
    }

    @Override // p265l3.InterfaceC6122a
    /* renamed from: n */
    public int mo20555n() {
        return this.f19009r.f18965m;
    }

    /* renamed from: p */
    public final void m20587p(C6123b c6123b) {
        int i9;
        int i10;
        int i11;
        int i12;
        int[] iArr = this.f19007p;
        int i13 = c6123b.f18943d;
        int i14 = this.f19013v;
        int i15 = i13 / i14;
        int i16 = c6123b.f18941b / i14;
        int i17 = c6123b.f18942c / i14;
        int i18 = c6123b.f18940a / i14;
        boolean z9 = this.f19008q == 0;
        int i19 = this.f19015x;
        int i20 = this.f19014w;
        byte[] bArr = this.f19006o;
        int[] iArr2 = this.f18997f;
        Boolean bool = this.f19016y;
        int i21 = 8;
        int i22 = 0;
        int i23 = 0;
        int i24 = 1;
        while (i23 < i15) {
            int[] iArr3 = iArr;
            if (c6123b.f18944e) {
                if (i22 >= i15) {
                    int i25 = i24 + 1;
                    i9 = i15;
                    if (i25 == 2) {
                        i24 = i25;
                        i22 = 4;
                    } else if (i25 == 3) {
                        i24 = i25;
                        i22 = 2;
                        i21 = 4;
                    } else if (i25 != 4) {
                        i24 = i25;
                    } else {
                        i24 = i25;
                        i22 = 1;
                        i21 = 2;
                    }
                } else {
                    i9 = i15;
                }
                i10 = i22 + i21;
            } else {
                i9 = i15;
                i10 = i22;
                i22 = i23;
            }
            int i26 = i22 + i16;
            boolean z10 = i14 == 1;
            if (i26 < i20) {
                int i27 = i26 * i19;
                int i28 = i27 + i18;
                int i29 = i28 + i17;
                int i30 = i27 + i19;
                if (i30 < i29) {
                    i29 = i30;
                }
                i11 = i10;
                int i31 = i23 * i14 * c6123b.f18942c;
                if (z10) {
                    int i32 = i28;
                    while (i32 < i29) {
                        int i33 = i32;
                        int i34 = iArr2[bArr[i31] & 255];
                        if (i34 != 0) {
                            iArr3[i33] = i34;
                        } else if (z9 && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i31 += i14;
                        i32 = i33 + 1;
                    }
                } else {
                    int i35 = ((i29 - i28) * i14) + i31;
                    i12 = i14;
                    int i36 = i28;
                    while (i36 < i29) {
                        int i37 = i29;
                        int iM20586o = m20586o(i31, i35, c6123b.f18942c);
                        if (iM20586o != 0) {
                            iArr3[i36] = iM20586o;
                        } else if (z9 && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i31 += i12;
                        i36++;
                        i29 = i37;
                    }
                    i23++;
                    i14 = i12;
                    iArr = iArr3;
                    i15 = i9;
                    i22 = i11;
                }
            } else {
                i11 = i10;
            }
            i12 = i14;
            i23++;
            i14 = i12;
            iArr = iArr3;
            i15 = i9;
            i22 = i11;
        }
        if (this.f19016y == null) {
            this.f19016y = Boolean.valueOf(bool == null ? false : bool.booleanValue());
        }
    }

    /* renamed from: q */
    public final void m20588q(C6123b c6123b) {
        C6123b c6123b2 = c6123b;
        int[] iArr = this.f19007p;
        int i9 = c6123b2.f18943d;
        int i10 = c6123b2.f18941b;
        int i11 = c6123b2.f18942c;
        int i12 = c6123b2.f18940a;
        boolean z9 = this.f19008q == 0;
        int i13 = this.f19015x;
        byte[] bArr = this.f19006o;
        int[] iArr2 = this.f18997f;
        int i14 = 0;
        byte b2 = -1;
        while (i14 < i9) {
            int i15 = (i14 + i10) * i13;
            int i16 = i15 + i12;
            int i17 = i16 + i11;
            int i18 = i15 + i13;
            if (i18 < i17) {
                i17 = i18;
            }
            int i19 = c6123b2.f18942c * i14;
            int i20 = i16;
            while (i20 < i17) {
                byte b10 = bArr[i19];
                int[] iArr3 = iArr;
                int i21 = b10 & 255;
                if (i21 != b2) {
                    int i22 = iArr2[i21];
                    if (i22 != 0) {
                        iArr3[i20] = i22;
                    } else {
                        b2 = b10;
                    }
                }
                i19++;
                i20++;
                iArr = iArr3;
            }
            i14++;
            c6123b2 = c6123b;
        }
        Boolean bool = this.f19016y;
        this.f19016y = Boolean.valueOf((bool != null && bool.booleanValue()) || (this.f19016y == null && z9 && b2 != -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v15, types: [short] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* renamed from: r */
    public final void m20589r(C6123b c6123b) {
        int i9;
        int i10;
        byte[] bArr;
        short s9;
        C6127f c6127f = this;
        if (c6123b != null) {
            c6127f.f19000i.position(c6123b.f18949j);
        }
        if (c6123b == null) {
            C6124c c6124c = c6127f.f19009r;
            i9 = c6124c.f18958f;
            i10 = c6124c.f18959g;
        } else {
            i9 = c6123b.f18942c;
            i10 = c6123b.f18943d;
        }
        int i11 = i9 * i10;
        byte[] bArr2 = c6127f.f19006o;
        if (bArr2 == null || bArr2.length < i11) {
            c6127f.f19006o = c6127f.f18999h.mo20556a(i11);
        }
        byte[] bArr3 = c6127f.f19006o;
        if (c6127f.f19003l == null) {
            c6127f.f19003l = new short[4096];
        }
        short[] sArr = c6127f.f19003l;
        if (c6127f.f19004m == null) {
            c6127f.f19004m = new byte[4096];
        }
        byte[] bArr4 = c6127f.f19004m;
        if (c6127f.f19005n == null) {
            c6127f.f19005n = new byte[4097];
        }
        byte[] bArr5 = c6127f.f19005n;
        int iM20593v = c6127f.m20593v();
        int i12 = 1 << iM20593v;
        int i13 = i12 + 1;
        int i14 = i12 + 2;
        int i15 = iM20593v + 1;
        int i16 = (1 << i15) - 1;
        for (int i17 = 0; i17 < i12; i17++) {
            sArr[i17] = 0;
            bArr4[i17] = (byte) i17;
        }
        byte[] bArr6 = c6127f.f19001j;
        int i18 = i15;
        int i19 = i14;
        int i20 = i16;
        int i21 = 0;
        int iM20592u = 0;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        int i26 = -1;
        int i27 = 0;
        int i28 = 0;
        while (true) {
            if (i21 >= i11) {
                break;
            }
            if (iM20592u == 0) {
                iM20592u = c6127f.m20592u();
                if (iM20592u <= 0) {
                    c6127f.f19012u = 3;
                    break;
                }
                i22 = 0;
            }
            i24 += (bArr6[i22] & 255) << i23;
            i22++;
            iM20592u--;
            int i29 = i23 + 8;
            int i30 = i19;
            int i31 = i26;
            int i32 = i18;
            short[] sArr2 = sArr;
            int i33 = i28;
            while (true) {
                bArr = bArr4;
                if (i29 < i32) {
                    i19 = i30;
                    i28 = i33;
                    break;
                }
                int i34 = i24 & i20;
                i24 >>= i32;
                i29 -= i32;
                if (i34 == i12) {
                    i32 = i15;
                    i30 = i14;
                    i20 = i16;
                    bArr4 = bArr;
                    i31 = -1;
                } else {
                    if (i34 == i13) {
                        i28 = i33;
                        i19 = i30;
                        break;
                    }
                    byte[] bArr7 = bArr5;
                    if (i31 == -1) {
                        bArr3[i25] = bArr[i34];
                        i25++;
                        i21++;
                        i31 = i34;
                        i33 = i31;
                        bArr4 = bArr;
                        bArr5 = bArr7;
                    } else {
                        if (i34 >= i30) {
                            bArr7[i27] = (byte) i33;
                            i27++;
                            s9 = i31;
                        } else {
                            s9 = i34;
                        }
                        while (s9 >= i12) {
                            bArr7[i27] = bArr[s9];
                            i27++;
                            s9 = sArr2[s9];
                        }
                        int i35 = bArr[s9] & 255;
                        byte b2 = (byte) i35;
                        bArr3[i25] = b2;
                        while (true) {
                            i25++;
                            i21++;
                            if (i27 <= 0) {
                                break;
                            }
                            i27--;
                            bArr3[i25] = bArr7[i27];
                        }
                        if (i30 < 4096) {
                            sArr2[i30] = (short) i31;
                            bArr[i30] = b2;
                            i30++;
                            if ((i30 & i20) == 0 && i30 < 4096) {
                                i32++;
                                i20 += i30;
                            }
                        }
                        i31 = i34;
                        bArr4 = bArr;
                        bArr5 = bArr7;
                        i33 = i35;
                    }
                }
            }
            i23 = i29;
            sArr = sArr2;
            bArr4 = bArr;
            i26 = i31;
            i18 = i32;
            c6127f = this;
        }
        Arrays.fill(bArr3, i25, i11, (byte) 0);
    }

    @NonNull
    /* renamed from: s */
    public final C6125d m20590s() {
        if (this.f19002k == null) {
            this.f19002k = new C6125d();
        }
        return this.f19002k;
    }

    /* renamed from: t */
    public final Bitmap m20591t() {
        Boolean bool = this.f19016y;
        Bitmap bitmapMo20557b = this.f18999h.mo20557b(this.f19015x, this.f19014w, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.f19017z);
        bitmapMo20557b.setHasAlpha(true);
        return bitmapMo20557b;
    }

    /* renamed from: v */
    public final int m20593v() {
        return this.f19000i.get() & 255;
    }

    /* renamed from: w */
    public final Bitmap m20594w(C6123b c6123b, C6123b c6123b2) {
        int i9;
        int i10;
        Bitmap bitmap;
        int[] iArr = this.f19007p;
        int i11 = 0;
        if (c6123b2 == null) {
            Bitmap bitmap2 = this.f19010s;
            if (bitmap2 != null) {
                this.f18999h.mo20558c(bitmap2);
            }
            this.f19010s = null;
            Arrays.fill(iArr, 0);
        }
        if (c6123b2 != null && c6123b2.f18946g == 3 && this.f19010s == null) {
            Arrays.fill(iArr, 0);
        }
        if (c6123b2 != null && (i10 = c6123b2.f18946g) > 0) {
            if (i10 == 2) {
                if (!c6123b.f18945f) {
                    C6124c c6124c = this.f19009r;
                    int i12 = c6124c.f18964l;
                    if (c6123b.f18950k == null || c6124c.f18962j != c6123b.f18947h) {
                        i11 = i12;
                    }
                }
                int i13 = c6123b2.f18943d;
                int i14 = this.f19013v;
                int i15 = i13 / i14;
                int i16 = c6123b2.f18941b / i14;
                int i17 = c6123b2.f18942c / i14;
                int i18 = c6123b2.f18940a / i14;
                int i19 = this.f19015x;
                int i20 = (i16 * i19) + i18;
                int i21 = (i15 * i19) + i20;
                while (i20 < i21) {
                    int i22 = i20 + i17;
                    for (int i23 = i20; i23 < i22; i23++) {
                        iArr[i23] = i11;
                    }
                    i20 += this.f19015x;
                }
            } else if (i10 == 3 && (bitmap = this.f19010s) != null) {
                int i24 = this.f19015x;
                bitmap.getPixels(iArr, 0, i24, 0, 0, i24, this.f19014w);
            }
        }
        m20589r(c6123b);
        if (c6123b.f18944e || this.f19013v != 1) {
            m20587p(c6123b);
        } else {
            m20588q(c6123b);
        }
        if (this.f19011t && ((i9 = c6123b.f18946g) == 0 || i9 == 1)) {
            if (this.f19010s == null) {
                this.f19010s = m20591t();
            }
            Bitmap bitmap3 = this.f19010s;
            int i25 = this.f19015x;
            bitmap3.setPixels(iArr, 0, i25, 0, 0, i25, this.f19014w);
        }
        Bitmap bitmapM20591t = m20591t();
        int i26 = this.f19015x;
        bitmapM20591t.setPixels(iArr, 0, i26, 0, 0, i26, this.f19014w);
        return bitmapM20591t;
    }

    /* renamed from: u */
    public final int m20592u() {
        int iM20593v = m20593v();
        if (iM20593v <= 0) {
            return iM20593v;
        }
        ByteBuffer byteBuffer = this.f19000i;
        byteBuffer.get(this.f19001j, 0, Math.min(iM20593v, byteBuffer.remaining()));
        return iM20593v;
    }

    public C6127f(@NonNull InterfaceC6122a.a aVar) {
        this.f18998g = new int[256];
        this.f19017z = Bitmap.Config.ARGB_8888;
        this.f18999h = aVar;
        this.f19009r = new C6124c();
    }
}
