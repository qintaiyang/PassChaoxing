package p213g1;

import p202f1.C5832a;
import p223h1.InterfaceC5977a;
import p284n2.C6273f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g1.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5890a {

    /* renamed from: h */
    public static final int f18506h = -1;

    /* renamed from: i */
    public static final byte f18507i = 0;

    /* renamed from: j */
    public static final byte f18508j = 1;

    /* renamed from: a */
    public int[] f18509a;

    /* renamed from: b */
    public long[] f18510b;

    /* renamed from: c */
    public boolean f18511c;

    /* renamed from: d */
    public byte[] f18512d;

    /* renamed from: e */
    public int f18513e;

    /* renamed from: f */
    public int f18514f;

    /* renamed from: g */
    public int f18515g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: g1.a$a */
    public class a implements InterfaceC5977a {

        /* renamed from: a */
        public boolean f18516a = true;

        /* renamed from: b */
        public final /* synthetic */ StringBuilder f18517b;

        public a(StringBuilder sb) {
            this.f18517b = sb;
        }

        @Override // p223h1.InterfaceC5977a
        /* renamed from: a */
        public boolean mo19895a(long j9, int i9) {
            if (this.f18516a) {
                this.f18516a = false;
            } else {
                this.f18517b.append(", ");
            }
            this.f18517b.append(j9);
            this.f18517b.append("=");
            this.f18517b.append(i9);
            return true;
        }
    }

    public C5890a() {
        this.f18515g = 18;
        this.f18514f = 37;
        this.f18512d = new byte[37];
        this.f18510b = new long[37];
        this.f18509a = new int[37];
    }

    /* renamed from: a */
    public boolean m19889a(InterfaceC5977a interfaceC5977a) {
        byte[] bArr = this.f18512d;
        long[] jArr = this.f18510b;
        int[] iArr = this.f18509a;
        int length = jArr.length;
        while (true) {
            int i9 = length - 1;
            if (length <= 0) {
                return true;
            }
            if (bArr[i9] == 1 && !interfaceC5977a.mo19895a(jArr[i9], iArr[i9])) {
                return false;
            }
            length = i9;
        }
    }

    /* renamed from: b */
    public int m19890b(long j9) {
        byte[] bArr = this.f18512d;
        int i9 = Integer.MAX_VALUE & ((int) ((j9 >>> 32) ^ j9));
        int length = i9 % bArr.length;
        byte b2 = bArr[length];
        if (b2 == 0) {
            return -1;
        }
        if (b2 == 1 && this.f18510b[length] == j9) {
            return this.f18509a[length];
        }
        int length2 = this.f18510b.length;
        int i10 = (i9 % (length2 - 2)) + 1;
        int i11 = length;
        do {
            i11 -= i10;
            if (i11 < 0) {
                i11 += length2;
            }
            if (this.f18512d[i11] == 0) {
                return -1;
            }
            if (j9 == this.f18510b[i11]) {
                return this.f18509a[i11];
            }
        } while (i11 != length);
        return -1;
    }

    /* renamed from: c */
    public int m19891c(long j9) {
        int i9;
        int i10 = Integer.MAX_VALUE & ((int) ((j9 >>> 32) ^ j9));
        byte[] bArr = this.f18512d;
        int length = i10 % bArr.length;
        byte b2 = bArr[length];
        this.f18511c = false;
        if (b2 == 0) {
            this.f18511c = true;
            this.f18510b[length] = j9;
            bArr[length] = 1;
            return length;
        }
        if (b2 != 1 || this.f18510b[length] != j9) {
            int length2 = this.f18510b.length;
            int i11 = (i10 % (length2 - 2)) + 1;
            int i12 = length;
            do {
                i12 -= i11;
                if (i12 < 0) {
                    i12 += length2;
                }
                byte[] bArr2 = this.f18512d;
                byte b10 = bArr2[i12];
                if (b10 == 0) {
                    this.f18511c = true;
                    this.f18510b[i12] = j9;
                    bArr2[i12] = 1;
                    return i12;
                }
                if (b10 == 1 && this.f18510b[i12] == j9) {
                    i9 = -i12;
                }
            } while (i12 != length);
            throw new IllegalStateException("No free or removed slots available. Key set full?!!");
        }
        i9 = -length;
        return i9 - 1;
    }

    /* renamed from: d */
    public void m19892d(long j9, int i9) {
        int i10;
        int i11 = Integer.MAX_VALUE & ((int) ((j9 >>> 32) ^ j9));
        byte[] bArr = this.f18512d;
        int length = i11 % bArr.length;
        byte b2 = bArr[length];
        boolean z9 = false;
        this.f18511c = false;
        if (b2 == 0) {
            this.f18511c = true;
            this.f18510b[length] = j9;
            bArr[length] = 1;
        } else {
            if (b2 == 1 && this.f18510b[length] == j9) {
                i10 = -length;
            } else {
                int length2 = this.f18510b.length;
                int i12 = (i11 % (length2 - 2)) + 1;
                int i13 = length;
                while (true) {
                    i13 -= i12;
                    if (i13 < 0) {
                        i13 += length2;
                    }
                    byte[] bArr2 = this.f18512d;
                    byte b10 = bArr2[i13];
                    if (b10 != 0) {
                        if (b10 == 1 && this.f18510b[i13] == j9) {
                            i10 = -i13;
                            break;
                        } else if (i13 == length) {
                            break;
                        }
                    } else {
                        this.f18511c = true;
                        this.f18510b[i13] = j9;
                        bArr2[i13] = 1;
                        break;
                    }
                }
                length = i13;
            }
            length = i10 - 1;
        }
        if (length < 0) {
            length = (-length) - 1;
        } else {
            z9 = true;
        }
        this.f18509a[length] = i9;
        if (!z9) {
            return;
        }
        if (this.f18511c) {
            this.f18514f--;
        }
        int i14 = this.f18513e + 1;
        this.f18513e = i14;
        int i15 = this.f18515g;
        if (i14 <= i15 && this.f18514f != 0) {
            return;
        }
        int length3 = this.f18512d.length;
        if (i14 > i15) {
            length3 = C5832a.m19662a(length3 << 1);
        }
        long[] jArr = this.f18510b;
        int length4 = jArr.length;
        int[] iArr = this.f18509a;
        byte[] bArr3 = this.f18512d;
        this.f18510b = new long[length3];
        this.f18509a = new int[length3];
        this.f18512d = new byte[length3];
        while (true) {
            int i16 = length4 - 1;
            if (length4 <= 0) {
                int length5 = this.f18512d.length;
                this.f18515g = Math.min(length5 - 1, (int) (length5 * 0.5f));
                this.f18514f = length5 - this.f18513e;
                return;
            } else {
                if (bArr3[i16] == 1) {
                    this.f18509a[m19891c(jArr[i16])] = iArr[i16];
                }
                length4 = i16;
            }
        }
    }

    /* renamed from: e */
    public int m19893e(long j9, int i9) {
        int i10;
        int i11 = Integer.MAX_VALUE & ((int) ((j9 >>> 32) ^ j9));
        byte[] bArr = this.f18512d;
        int length = i11 % bArr.length;
        byte b2 = bArr[length];
        boolean z9 = false;
        this.f18511c = false;
        if (b2 == 0) {
            this.f18511c = true;
            this.f18510b[length] = j9;
            bArr[length] = 1;
        } else {
            if (b2 == 1 && this.f18510b[length] == j9) {
                i10 = -length;
            } else {
                int length2 = this.f18510b.length;
                int i12 = (i11 % (length2 - 2)) + 1;
                int i13 = length;
                while (true) {
                    i13 -= i12;
                    if (i13 < 0) {
                        i13 += length2;
                    }
                    byte[] bArr2 = this.f18512d;
                    byte b10 = bArr2[i13];
                    if (b10 != 0) {
                        if (b10 == 1 && this.f18510b[i13] == j9) {
                            i10 = -i13;
                            break;
                        }
                        if (i13 == length) {
                            break;
                        }
                    } else {
                        this.f18511c = true;
                        this.f18510b[i13] = j9;
                        bArr2[i13] = 1;
                        break;
                    }
                }
                length = i13;
            }
            length = i10 - 1;
        }
        if (length < 0) {
            return this.f18509a[(-length) - 1];
        }
        if (length < 0) {
            length = (-length) - 1;
        } else {
            z9 = true;
        }
        this.f18509a[length] = i9;
        if (z9) {
            if (this.f18511c) {
                this.f18514f--;
            }
            int i14 = this.f18513e + 1;
            this.f18513e = i14;
            int i15 = this.f18515g;
            if (i14 > i15 || this.f18514f == 0) {
                int length3 = this.f18512d.length;
                if (i14 > i15) {
                    length3 = C5832a.m19662a(length3 << 1);
                }
                long[] jArr = this.f18510b;
                int length4 = jArr.length;
                int[] iArr = this.f18509a;
                byte[] bArr3 = this.f18512d;
                this.f18510b = new long[length3];
                this.f18509a = new int[length3];
                this.f18512d = new byte[length3];
                while (true) {
                    int i16 = length4 - 1;
                    if (length4 <= 0) {
                        break;
                    }
                    if (bArr3[i16] == 1) {
                        this.f18509a[m19891c(jArr[i16])] = iArr[i16];
                    }
                    length4 = i16;
                }
                int length5 = this.f18512d.length;
                this.f18515g = Math.min(length5 - 1, (int) (length5 * 0.5f));
                this.f18514f = length5 - this.f18513e;
            }
        }
        return i9;
    }

    /* renamed from: f */
    public int m19894f() {
        return this.f18513e;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("{");
        m19889a(new a(sb));
        sb.append(C6273f.f19310d);
        return sb.toString();
    }

    public C5890a(long j9, int i9) {
        this.f18515g = 18;
        byte[] bArr = new byte[37];
        this.f18512d = bArr;
        long[] jArr = new long[37];
        this.f18510b = jArr;
        int[] iArr = new int[37];
        this.f18509a = iArr;
        int length = (Integer.MAX_VALUE & ((int) ((j9 >>> 32) ^ j9))) % bArr.length;
        this.f18511c = true;
        jArr[length] = j9;
        bArr[length] = 1;
        iArr[length] = i9;
        this.f18514f = 36;
    }
}
