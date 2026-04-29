package p593g1;

import p562f1.C32940a;
import p611h1.InterfaceC33502a;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g1.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33205a {

    /* renamed from: h */
    public static final int f127604h = -1;

    /* renamed from: i */
    public static final byte f127605i = 0;

    /* renamed from: j */
    public static final byte f127606j = 1;

    /* renamed from: a */
    public int[] f127607a;

    /* renamed from: b */
    public long[] f127608b;

    /* renamed from: c */
    public boolean f127609c;

    /* renamed from: d */
    public byte[] f127610d;

    /* renamed from: e */
    public int f127611e;

    /* renamed from: f */
    public int f127612f;

    /* renamed from: g */
    public int f127613g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: g1.a$a */
    public class a implements InterfaceC33502a {

        /* renamed from: a */
        public boolean f127614a = true;

        /* renamed from: b */
        public final /* synthetic */ StringBuilder f127615b;

        public a(StringBuilder sb2) {
            this.f127615b = sb2;
        }

        @Override // p611h1.InterfaceC33502a
        /* renamed from: a */
        public boolean mo134903a(long j11, int i11) {
            if (this.f127614a) {
                this.f127614a = false;
            } else {
                this.f127615b.append(", ");
            }
            this.f127615b.append(j11);
            this.f127615b.append("=");
            this.f127615b.append(i11);
            return true;
        }
    }

    public C33205a() {
        this.f127613g = 18;
        this.f127612f = 37;
        this.f127610d = new byte[37];
        this.f127608b = new long[37];
        this.f127607a = new int[37];
    }

    /* renamed from: a */
    public boolean m134897a(InterfaceC33502a interfaceC33502a) {
        byte[] bArr = this.f127610d;
        long[] jArr = this.f127608b;
        int[] iArr = this.f127607a;
        int length = jArr.length;
        while (true) {
            int i11 = length - 1;
            if (length <= 0) {
                return true;
            }
            if (bArr[i11] == 1 && !interfaceC33502a.mo134903a(jArr[i11], iArr[i11])) {
                return false;
            }
            length = i11;
        }
    }

    /* renamed from: b */
    public int m134898b(long j11) {
        byte[] bArr = this.f127610d;
        int i11 = Integer.MAX_VALUE & ((int) ((j11 >>> 32) ^ j11));
        int length = i11 % bArr.length;
        byte b11 = bArr[length];
        if (b11 == 0) {
            return -1;
        }
        if (b11 == 1 && this.f127608b[length] == j11) {
            return this.f127607a[length];
        }
        int length2 = this.f127608b.length;
        int i12 = (i11 % (length2 - 2)) + 1;
        int i13 = length;
        do {
            i13 -= i12;
            if (i13 < 0) {
                i13 += length2;
            }
            if (this.f127610d[i13] == 0) {
                return -1;
            }
            if (j11 == this.f127608b[i13]) {
                return this.f127607a[i13];
            }
        } while (i13 != length);
        return -1;
    }

    /* renamed from: c */
    public int m134899c(long j11) {
        int i11;
        int i12 = Integer.MAX_VALUE & ((int) ((j11 >>> 32) ^ j11));
        byte[] bArr = this.f127610d;
        int length = i12 % bArr.length;
        byte b11 = bArr[length];
        this.f127609c = false;
        if (b11 == 0) {
            this.f127609c = true;
            this.f127608b[length] = j11;
            bArr[length] = 1;
            return length;
        }
        if (b11 != 1 || this.f127608b[length] != j11) {
            int length2 = this.f127608b.length;
            int i13 = (i12 % (length2 - 2)) + 1;
            int i14 = length;
            do {
                i14 -= i13;
                if (i14 < 0) {
                    i14 += length2;
                }
                byte[] bArr2 = this.f127610d;
                byte b12 = bArr2[i14];
                if (b12 == 0) {
                    this.f127609c = true;
                    this.f127608b[i14] = j11;
                    bArr2[i14] = 1;
                    return i14;
                }
                if (b12 == 1 && this.f127608b[i14] == j11) {
                    i11 = -i14;
                }
            } while (i14 != length);
            throw new IllegalStateException("No free or removed slots available. Key set full?!!");
        }
        i11 = -length;
        return i11 - 1;
    }

    /* renamed from: d */
    public void m134900d(long j11, int i11) {
        int i12;
        int i13 = Integer.MAX_VALUE & ((int) ((j11 >>> 32) ^ j11));
        byte[] bArr = this.f127610d;
        int length = i13 % bArr.length;
        byte b11 = bArr[length];
        boolean z11 = false;
        this.f127609c = false;
        if (b11 == 0) {
            this.f127609c = true;
            this.f127608b[length] = j11;
            bArr[length] = 1;
        } else {
            if (b11 == 1 && this.f127608b[length] == j11) {
                i12 = -length;
            } else {
                int length2 = this.f127608b.length;
                int i14 = (i13 % (length2 - 2)) + 1;
                int i15 = length;
                while (true) {
                    i15 -= i14;
                    if (i15 < 0) {
                        i15 += length2;
                    }
                    byte[] bArr2 = this.f127610d;
                    byte b12 = bArr2[i15];
                    if (b12 != 0) {
                        if (b12 == 1 && this.f127608b[i15] == j11) {
                            i12 = -i15;
                            break;
                        } else if (i15 == length) {
                            break;
                        }
                    } else {
                        this.f127609c = true;
                        this.f127608b[i15] = j11;
                        bArr2[i15] = 1;
                        break;
                    }
                }
                length = i15;
            }
            length = i12 - 1;
        }
        if (length < 0) {
            length = (-length) - 1;
        } else {
            z11 = true;
        }
        this.f127607a[length] = i11;
        if (!z11) {
            return;
        }
        if (this.f127609c) {
            this.f127612f--;
        }
        int i16 = this.f127611e + 1;
        this.f127611e = i16;
        int i17 = this.f127613g;
        if (i16 <= i17 && this.f127612f != 0) {
            return;
        }
        int length3 = this.f127610d.length;
        if (i16 > i17) {
            length3 = C32940a.m133973a(length3 << 1);
        }
        long[] jArr = this.f127608b;
        int length4 = jArr.length;
        int[] iArr = this.f127607a;
        byte[] bArr3 = this.f127610d;
        this.f127608b = new long[length3];
        this.f127607a = new int[length3];
        this.f127610d = new byte[length3];
        while (true) {
            int i18 = length4 - 1;
            if (length4 <= 0) {
                int length5 = this.f127610d.length;
                this.f127613g = Math.min(length5 - 1, (int) (length5 * 0.5f));
                this.f127612f = length5 - this.f127611e;
                return;
            } else {
                if (bArr3[i18] == 1) {
                    this.f127607a[m134899c(jArr[i18])] = iArr[i18];
                }
                length4 = i18;
            }
        }
    }

    /* renamed from: e */
    public int m134901e(long j11, int i11) {
        int i12;
        int i13 = Integer.MAX_VALUE & ((int) ((j11 >>> 32) ^ j11));
        byte[] bArr = this.f127610d;
        int length = i13 % bArr.length;
        byte b11 = bArr[length];
        boolean z11 = false;
        this.f127609c = false;
        if (b11 == 0) {
            this.f127609c = true;
            this.f127608b[length] = j11;
            bArr[length] = 1;
        } else {
            if (b11 == 1 && this.f127608b[length] == j11) {
                i12 = -length;
            } else {
                int length2 = this.f127608b.length;
                int i14 = (i13 % (length2 - 2)) + 1;
                int i15 = length;
                while (true) {
                    i15 -= i14;
                    if (i15 < 0) {
                        i15 += length2;
                    }
                    byte[] bArr2 = this.f127610d;
                    byte b12 = bArr2[i15];
                    if (b12 != 0) {
                        if (b12 == 1 && this.f127608b[i15] == j11) {
                            i12 = -i15;
                            break;
                        }
                        if (i15 == length) {
                            break;
                        }
                    } else {
                        this.f127609c = true;
                        this.f127608b[i15] = j11;
                        bArr2[i15] = 1;
                        break;
                    }
                }
                length = i15;
            }
            length = i12 - 1;
        }
        if (length < 0) {
            return this.f127607a[(-length) - 1];
        }
        if (length < 0) {
            length = (-length) - 1;
        } else {
            z11 = true;
        }
        this.f127607a[length] = i11;
        if (z11) {
            if (this.f127609c) {
                this.f127612f--;
            }
            int i16 = this.f127611e + 1;
            this.f127611e = i16;
            int i17 = this.f127613g;
            if (i16 > i17 || this.f127612f == 0) {
                int length3 = this.f127610d.length;
                if (i16 > i17) {
                    length3 = C32940a.m133973a(length3 << 1);
                }
                long[] jArr = this.f127608b;
                int length4 = jArr.length;
                int[] iArr = this.f127607a;
                byte[] bArr3 = this.f127610d;
                this.f127608b = new long[length3];
                this.f127607a = new int[length3];
                this.f127610d = new byte[length3];
                while (true) {
                    int i18 = length4 - 1;
                    if (length4 <= 0) {
                        break;
                    }
                    if (bArr3[i18] == 1) {
                        this.f127607a[m134899c(jArr[i18])] = iArr[i18];
                    }
                    length4 = i18;
                }
                int length5 = this.f127610d.length;
                this.f127613g = Math.min(length5 - 1, (int) (length5 * 0.5f));
                this.f127612f = length5 - this.f127611e;
            }
        }
        return i11;
    }

    /* renamed from: f */
    public int m134902f() {
        return this.f127611e;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("{");
        m134897a(new a(sb2));
        sb2.append(C37850f.f139769d);
        return sb2.toString();
    }

    public C33205a(long j11, int i11) {
        this.f127613g = 18;
        byte[] bArr = new byte[37];
        this.f127610d = bArr;
        long[] jArr = new long[37];
        this.f127608b = jArr;
        int[] iArr = new int[37];
        this.f127607a = iArr;
        int length = (Integer.MAX_VALUE & ((int) ((j11 >>> 32) ^ j11))) % bArr.length;
        this.f127609c = true;
        jArr[length] = j11;
        bArr[length] = 1;
        iArr[length] = i11;
        this.f127612f = 36;
    }
}
