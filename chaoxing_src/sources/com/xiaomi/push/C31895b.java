package com.xiaomi.push;

import java.io.InputStream;
import java.util.Vector;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31895b {

    /* renamed from: a */
    private int f122016a;

    /* renamed from: a */
    private final InputStream f122017a;

    /* renamed from: a */
    private final byte[] f122018a;

    /* renamed from: b */
    private int f122019b;

    /* renamed from: c */
    private int f122020c;

    /* renamed from: d */
    private int f122021d;

    /* renamed from: e */
    private int f122022e;

    /* renamed from: f */
    private int f122023f;

    /* renamed from: g */
    private int f122024g;

    /* renamed from: h */
    private int f122025h;

    /* renamed from: i */
    private int f122026i;

    private C31895b(byte[] bArr, int i11, int i12) {
        this.f122023f = Integer.MAX_VALUE;
        this.f122025h = 64;
        this.f122026i = 67108864;
        this.f122018a = bArr;
        this.f122016a = i12 + i11;
        this.f122020c = i11;
        this.f122017a = null;
    }

    /* renamed from: a */
    public static C31895b m128729a(InputStream inputStream) {
        return new C31895b(inputStream);
    }

    /* renamed from: b */
    public long m128746b() {
        return m128750c();
    }

    /* renamed from: c */
    public int m128749c() {
        return m128752d();
    }

    /* renamed from: d */
    public int m128752d() throws C31949d {
        int i11;
        byte bM128733a = m128733a();
        if (bM128733a >= 0) {
            return bM128733a;
        }
        int i12 = bM128733a & Byte.MAX_VALUE;
        byte bM128733a2 = m128733a();
        if (bM128733a2 >= 0) {
            i11 = bM128733a2 << 7;
        } else {
            i12 |= (bM128733a2 & Byte.MAX_VALUE) << 7;
            byte bM128733a3 = m128733a();
            if (bM128733a3 >= 0) {
                i11 = bM128733a3 << 14;
            } else {
                i12 |= (bM128733a3 & Byte.MAX_VALUE) << 14;
                byte bM128733a4 = m128733a();
                if (bM128733a4 < 0) {
                    int i13 = i12 | ((bM128733a4 & Byte.MAX_VALUE) << 21);
                    byte bM128733a5 = m128733a();
                    int i14 = i13 | (bM128733a5 << 28);
                    if (bM128733a5 < 0) {
                        for (int i15 = 0; i15 < 5; i15++) {
                            if (m128733a() < 0) {
                            }
                        }
                        throw C31949d.m129129c();
                    }
                    return i14;
                }
                i11 = bM128733a4 << 21;
            }
        }
        return i12 | i11;
    }

    /* renamed from: a */
    public static C31895b m128730a(byte[] bArr, int i11, int i12) {
        return new C31895b(bArr, i11, i12);
    }

    /* renamed from: b */
    public int m128745b() {
        return m128752d();
    }

    /* renamed from: c */
    public long m128750c() throws C31949d {
        long j11 = 0;
        for (int i11 = 0; i11 < 64; i11 += 7) {
            j11 |= (r3 & Byte.MAX_VALUE) << i11;
            if ((m128733a() & 128) == 0) {
                return j11;
            }
        }
        throw C31949d.m129129c();
    }

    /* renamed from: b */
    private void m128732b() {
        int i11 = this.f122016a + this.f122019b;
        this.f122016a = i11;
        int i12 = this.f122022e + i11;
        int i13 = this.f122023f;
        if (i12 > i13) {
            int i14 = i12 - i13;
            this.f122019b = i14;
            this.f122016a = i11 - i14;
            return;
        }
        this.f122019b = 0;
    }

    /* renamed from: a */
    public int m128734a() throws C31949d {
        if (m128748b()) {
            this.f122021d = 0;
            return 0;
        }
        int iM128752d = m128752d();
        this.f122021d = iM128752d;
        if (iM128752d != 0) {
            return iM128752d;
        }
        throw C31949d.m129130d();
    }

    /* renamed from: e */
    public int m128754e() throws C31949d {
        return (m128733a() & 255) | ((m128733a() & 255) << 8) | ((m128733a() & 255) << 16) | ((m128733a() & 255) << 24);
    }

    /* renamed from: c */
    public void m128751c(int i11) throws C31949d {
        if (i11 >= 0) {
            int i12 = this.f122022e;
            int i13 = this.f122020c;
            int i14 = i12 + i13 + i11;
            int i15 = this.f122023f;
            if (i14 <= i15) {
                int i16 = this.f122016a;
                if (i11 <= i16 - i13) {
                    this.f122020c = i13 + i11;
                    return;
                }
                int i17 = i16 - i13;
                this.f122022e = i12 + i16;
                this.f122020c = 0;
                this.f122016a = 0;
                while (i17 < i11) {
                    InputStream inputStream = this.f122017a;
                    int iSkip = inputStream == null ? -1 : (int) inputStream.skip(i11 - i17);
                    if (iSkip > 0) {
                        i17 += iSkip;
                        this.f122022e += iSkip;
                    } else {
                        throw C31949d.m129127a();
                    }
                }
                return;
            }
            m128751c((i15 - i12) - i13);
            throw C31949d.m129127a();
        }
        throw C31949d.m129128b();
    }

    /* renamed from: a */
    public void m128740a(int i11) throws C31949d {
        if (this.f122021d != i11) {
            throw C31949d.m129131e();
        }
    }

    /* renamed from: d */
    public long m128753d() throws C31949d {
        return ((m128733a() & 255) << 8) | (m128733a() & 255) | ((m128733a() & 255) << 16) | ((m128733a() & 255) << 24) | ((m128733a() & 255) << 32) | ((m128733a() & 255) << 40) | ((m128733a() & 255) << 48) | ((m128733a() & 255) << 56);
    }

    private C31895b(InputStream inputStream) {
        this.f122023f = Integer.MAX_VALUE;
        this.f122025h = 64;
        this.f122026i = 67108864;
        this.f122018a = new byte[4096];
        this.f122016a = 0;
        this.f122020c = 0;
        this.f122017a = inputStream;
    }

    /* renamed from: a */
    public boolean m128743a(int i11) throws C31949d {
        int iM129635a = C32003f.m129635a(i11);
        if (iM129635a == 0) {
            m128745b();
            return true;
        }
        if (iM129635a == 1) {
            m128753d();
            return true;
        }
        if (iM129635a == 2) {
            m128751c(m128752d());
            return true;
        }
        if (iM129635a == 3) {
            m128739a();
            m128740a(C32003f.m129636a(C32003f.m129637b(i11), 4));
            return true;
        }
        if (iM129635a == 4) {
            return false;
        }
        if (iM129635a == 5) {
            m128754e();
            return true;
        }
        throw C31949d.m129132f();
    }

    /* renamed from: b */
    public void m128747b(int i11) {
        this.f122023f = i11;
        m128732b();
    }

    /* renamed from: b */
    public boolean m128748b() {
        return this.f122020c == this.f122016a && !m128731a(false);
    }

    /* renamed from: a */
    public void m128739a() throws C31949d {
        int iM128734a;
        do {
            iM128734a = m128734a();
            if (iM128734a == 0) {
                return;
            }
        } while (m128743a(iM128734a));
    }

    /* renamed from: a */
    public long m128736a() {
        return m128750c();
    }

    /* renamed from: a */
    public boolean m128742a() {
        return m128752d() != 0;
    }

    /* renamed from: a */
    public String m128738a() throws C31949d {
        int iM128752d = m128752d();
        int i11 = this.f122016a;
        int i12 = this.f122020c;
        if (iM128752d <= i11 - i12 && iM128752d > 0) {
            String str = new String(this.f122018a, i12, iM128752d, "UTF-8");
            this.f122020c += iM128752d;
            return str;
        }
        return new String(m128744a(iM128752d), "UTF-8");
    }

    /* renamed from: a */
    public void m128741a(AbstractC31976e abstractC31976e) throws C31949d {
        int iM128752d = m128752d();
        if (this.f122024g < this.f122025h) {
            int iM128735a = m128735a(iM128752d);
            this.f122024g++;
            abstractC31976e.mo129197a(this);
            m128740a(0);
            this.f122024g--;
            m128747b(iM128735a);
            return;
        }
        throw C31949d.m129133g();
    }

    /* renamed from: a */
    public C31867a m128737a() throws C31949d {
        int iM128752d = m128752d();
        int i11 = this.f122016a;
        int i12 = this.f122020c;
        if (iM128752d <= i11 - i12 && iM128752d > 0) {
            C31867a c31867aM128568a = C31867a.m128568a(this.f122018a, i12, iM128752d);
            this.f122020c += iM128752d;
            return c31867aM128568a;
        }
        return C31867a.m128567a(m128744a(iM128752d));
    }

    /* renamed from: a */
    public int m128735a(int i11) throws C31949d {
        if (i11 >= 0) {
            int i12 = i11 + this.f122022e + this.f122020c;
            int i13 = this.f122023f;
            if (i12 <= i13) {
                this.f122023f = i12;
                m128732b();
                return i13;
            }
            throw C31949d.m129127a();
        }
        throw C31949d.m129128b();
    }

    /* renamed from: a */
    private boolean m128731a(boolean z11) throws C31949d {
        int i11 = this.f122020c;
        int i12 = this.f122016a;
        if (i11 >= i12) {
            int i13 = this.f122022e;
            if (i13 + i12 == this.f122023f) {
                if (z11) {
                    throw C31949d.m129127a();
                }
                return false;
            }
            this.f122022e = i13 + i12;
            this.f122020c = 0;
            InputStream inputStream = this.f122017a;
            int i14 = inputStream == null ? -1 : inputStream.read(this.f122018a);
            this.f122016a = i14;
            if (i14 == 0 || i14 < -1) {
                throw new IllegalStateException("InputStream#read(byte[]) returned invalid result: " + this.f122016a + "\nThe InputStream implementation is buggy.");
            }
            if (i14 == -1) {
                this.f122016a = 0;
                if (z11) {
                    throw C31949d.m129127a();
                }
                return false;
            }
            m128732b();
            int i15 = this.f122022e + this.f122016a + this.f122019b;
            if (i15 > this.f122026i || i15 < 0) {
                throw C31949d.m129134h();
            }
            return true;
        }
        throw new IllegalStateException("refillBuffer() called when buffer wasn't empty.");
    }

    /* renamed from: a */
    public byte m128733a() throws C31949d {
        if (this.f122020c == this.f122016a) {
            m128731a(true);
        }
        byte[] bArr = this.f122018a;
        int i11 = this.f122020c;
        this.f122020c = i11 + 1;
        return bArr[i11];
    }

    /* renamed from: a */
    public byte[] m128744a(int i11) throws C31949d {
        if (i11 >= 0) {
            int i12 = this.f122022e;
            int i13 = this.f122020c;
            int i14 = i12 + i13 + i11;
            int i15 = this.f122023f;
            if (i14 <= i15) {
                int i16 = this.f122016a;
                if (i11 <= i16 - i13) {
                    byte[] bArr = new byte[i11];
                    System.arraycopy(this.f122018a, i13, bArr, 0, i11);
                    this.f122020c += i11;
                    return bArr;
                }
                if (i11 < 4096) {
                    byte[] bArr2 = new byte[i11];
                    int i17 = i16 - i13;
                    System.arraycopy(this.f122018a, i13, bArr2, 0, i17);
                    this.f122020c = this.f122016a;
                    m128731a(true);
                    while (true) {
                        int i18 = i11 - i17;
                        int i19 = this.f122016a;
                        if (i18 > i19) {
                            System.arraycopy(this.f122018a, 0, bArr2, i17, i19);
                            int i21 = this.f122016a;
                            i17 += i21;
                            this.f122020c = i21;
                            m128731a(true);
                        } else {
                            System.arraycopy(this.f122018a, 0, bArr2, i17, i18);
                            this.f122020c = i18;
                            return bArr2;
                        }
                    }
                } else {
                    this.f122022e = i12 + i16;
                    this.f122020c = 0;
                    this.f122016a = 0;
                    int length = i16 - i13;
                    int i22 = i11 - length;
                    Vector vector = new Vector();
                    while (i22 > 0) {
                        int iMin = Math.min(i22, 4096);
                        byte[] bArr3 = new byte[iMin];
                        int i23 = 0;
                        while (i23 < iMin) {
                            InputStream inputStream = this.f122017a;
                            int i24 = inputStream == null ? -1 : inputStream.read(bArr3, i23, iMin - i23);
                            if (i24 == -1) {
                                throw C31949d.m129127a();
                            }
                            this.f122022e += i24;
                            i23 += i24;
                        }
                        i22 -= iMin;
                        vector.addElement(bArr3);
                    }
                    byte[] bArr4 = new byte[i11];
                    System.arraycopy(this.f122018a, i13, bArr4, 0, length);
                    for (int i25 = 0; i25 < vector.size(); i25++) {
                        byte[] bArr5 = (byte[]) vector.elementAt(i25);
                        System.arraycopy(bArr5, 0, bArr4, length, bArr5.length);
                        length += bArr5.length;
                    }
                    return bArr4;
                }
            } else {
                m128751c((i15 - i12) - i13);
                throw C31949d.m129127a();
            }
        } else {
            throw C31949d.m129128b();
        }
    }
}
