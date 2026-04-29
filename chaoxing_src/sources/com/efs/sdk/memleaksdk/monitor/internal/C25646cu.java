package com.efs.sdk.memleaksdk.monitor.internal;

import java.util.Arrays;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cu */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25646cu {

    /* renamed from: a */
    final int f98088a;

    /* renamed from: b */
    byte[] f98089b;

    /* renamed from: c */
    int f98090c;

    /* renamed from: d */
    int f98091d;

    /* renamed from: e */
    final boolean f98092e;

    /* renamed from: f */
    private final a f98093f;

    /* renamed from: g */
    private int f98094g;

    /* renamed from: h */
    private final int f98095h;

    /* renamed from: i */
    private final int f98096i;

    /* renamed from: j */
    private final double f98097j;

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cu$a */
    public final class a {
        /* renamed from: a */
        public final void m104871a(byte b11) {
            C25646cu c25646cu = C25646cu.this;
            int i11 = c25646cu.f98090c;
            c25646cu.f98090c = i11 + 1;
            int i12 = c25646cu.f98088a;
            if (i11 >= 0 && i12 >= i11) {
                int i13 = ((c25646cu.f98091d - 1) * i12) + i11;
                byte[] bArr = c25646cu.f98089b;
                C35645f0.m144273m(bArr);
                bArr[i13] = b11;
                return;
            }
            throw new IllegalArgumentException(("Index " + i11 + " should be between 0 and " + C25646cu.this.f98088a).toString());
        }

        public a() {
        }

        /* renamed from: b */
        public final void m104875b(long j11) {
            C25646cu c25646cu = C25646cu.this;
            int i11 = c25646cu.f98090c;
            c25646cu.f98090c = i11 + 8;
            if (i11 >= 0) {
                int i12 = c25646cu.f98088a;
                if (i11 <= i12 - 8) {
                    int i13 = ((c25646cu.f98091d - 1) * i12) + i11;
                    byte[] bArr = c25646cu.f98089b;
                    C35645f0.m144273m(bArr);
                    bArr[i13] = (byte) ((j11 >>> 56) & 255);
                    bArr[i13 + 1] = (byte) ((j11 >>> 48) & 255);
                    bArr[i13 + 2] = (byte) ((j11 >>> 40) & 255);
                    bArr[i13 + 3] = (byte) ((j11 >>> 32) & 255);
                    bArr[i13 + 4] = (byte) ((j11 >>> 24) & 255);
                    bArr[i13 + 5] = (byte) ((j11 >>> 16) & 255);
                    bArr[i13 + 6] = (byte) ((j11 >>> 8) & 255);
                    bArr[i13 + 7] = (byte) (j11 & 255);
                    return;
                }
            }
            throw new IllegalArgumentException(("Index " + i11 + " should be between 0 and " + (C25646cu.this.f98088a - 8)).toString());
        }

        /* renamed from: a */
        public final void m104873a(long j11) {
            if (C25646cu.this.f98092e) {
                m104875b(j11);
            } else {
                m104872a((int) j11);
            }
        }

        /* renamed from: a */
        public final void m104872a(int i11) {
            C25646cu c25646cu = C25646cu.this;
            int i12 = c25646cu.f98090c;
            c25646cu.f98090c = i12 + 4;
            if (i12 >= 0) {
                int i13 = c25646cu.f98088a;
                if (i12 <= i13 - 4) {
                    int i14 = ((c25646cu.f98091d - 1) * i13) + i12;
                    byte[] bArr = c25646cu.f98089b;
                    C35645f0.m144273m(bArr);
                    bArr[i14] = (byte) ((i11 >>> 24) & 255);
                    bArr[i14 + 1] = (byte) ((i11 >>> 16) & 255);
                    bArr[i14 + 2] = (byte) ((i11 >>> 8) & 255);
                    bArr[i14 + 3] = (byte) (i11 & 255);
                    return;
                }
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Index ");
            sb2.append(i12);
            sb2.append(" should be between 0 and ");
            sb2.append(C25646cu.this.f98088a - 4);
            throw new IllegalArgumentException(sb2.toString().toString());
        }

        /* renamed from: a */
        public final void m104874a(long j11, int i11) {
            C25646cu c25646cu = C25646cu.this;
            int i12 = c25646cu.f98090c;
            c25646cu.f98090c = i12 + i11;
            if (i12 >= 0) {
                int i13 = c25646cu.f98088a;
                if (i12 <= i13 - i11) {
                    int i14 = ((c25646cu.f98091d - 1) * i13) + i12;
                    byte[] bArr = c25646cu.f98089b;
                    C35645f0.m144273m(bArr);
                    int i15 = (i11 - 1) * 8;
                    while (i15 >= 8) {
                        bArr[i14] = (byte) (255 & (j11 >>> i15));
                        i15 -= 8;
                        i14++;
                    }
                    bArr[i14] = (byte) (j11 & 255);
                    return;
                }
            }
            throw new IllegalArgumentException(("Index " + i12 + " should be between 0 and " + (C25646cu.this.f98088a - i11)).toString());
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cu$b */
    public static final class b implements InterfaceC25647cv {
        public b() {
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25647cv
        /* renamed from: a */
        public int mo104876a(int i11, @NotNull byte[] o1Array, int i12, @NotNull byte[] o2Array, int i13) {
            C35645f0.m144276p(o1Array, "o1Array");
            C35645f0.m144276p(o2Array, "o2Array");
            C25646cu c25646cu = C25646cu.this;
            return c25646cu.f98092e ? (c25646cu.m104870b(o1Array, i12 * i11) > C25646cu.this.m104870b(o2Array, i13 * i11) ? 1 : (c25646cu.m104870b(o1Array, i12 * i11) == C25646cu.this.m104870b(o2Array, i13 * i11) ? 0 : -1)) : C35645f0.m144280t(c25646cu.m104867a(o1Array, i12 * i11), C25646cu.this.m104867a(o2Array, i13 * i11));
        }
    }

    public C25646cu(int i11, boolean z11, int i12, double d11) {
        this.f98095h = i11;
        this.f98092e = z11;
        this.f98096i = i12;
        this.f98097j = d11;
        this.f98088a = i11 + (z11 ? 8 : 4);
        this.f98093f = new a();
    }

    @NotNull
    /* renamed from: a */
    public final a m104869a(long j11) {
        if (this.f98089b == null) {
            int i11 = this.f98096i;
            this.f98094g = i11;
            this.f98089b = new byte[i11 * this.f98088a];
        } else {
            int i12 = this.f98094g;
            if (i12 == this.f98091d) {
                int i13 = (int) (i12 * this.f98097j);
                m104866a(i13);
                this.f98094g = i13;
            }
        }
        this.f98091d++;
        this.f98090c = 0;
        this.f98093f.m104873a(j11);
        return this.f98093f;
    }

    /* renamed from: b */
    public final long m104870b(byte[] bArr, int i11) {
        return (bArr[i11 + 7] & 255) | ((bArr[i11] & 255) << 56) | ((bArr[i11 + 1] & 255) << 48) | ((bArr[i11 + 2] & 255) << 40) | ((bArr[i11 + 3] & 255) << 32) | ((bArr[i11 + 4] & 255) << 24) | ((bArr[i11 + 5] & 255) << 16) | ((bArr[i11 + 6] & 255) << 8);
    }

    public /* synthetic */ C25646cu(int i11, boolean z11, int i12, double d11, int i13) {
        this(i11, z11, (i13 & 4) != 0 ? 4 : i12, (i13 & 8) != 0 ? 2.0d : d11);
    }

    @NotNull
    /* renamed from: a */
    public final C25644cs m104868a() {
        if (this.f98091d == 0) {
            return new C25644cs(this.f98092e, this.f98095h, new byte[0]);
        }
        byte[] bArrCopyOf = this.f98089b;
        C35645f0.m144273m(bArrCopyOf);
        C25648cw.f98100a.m104899a(bArrCopyOf, 0, this.f98091d, this.f98088a, new b());
        int length = bArrCopyOf.length;
        int i11 = this.f98091d;
        int i12 = this.f98088a;
        if (length > i11 * i12) {
            bArrCopyOf = Arrays.copyOf(bArrCopyOf, i11 * i12);
            C35645f0.m144275o(bArrCopyOf, "java.util.Arrays.copyOf(this, newSize)");
        }
        this.f98089b = null;
        this.f98091d = 0;
        return new C25644cs(this.f98092e, this.f98095h, bArrCopyOf);
    }

    /* renamed from: a */
    public final int m104867a(byte[] bArr, int i11) {
        int i12 = ((bArr[i11 + 1] & 255) << 16) | ((bArr[i11] & 255) << 24);
        return (bArr[i11 + 3] & 255) | i12 | ((bArr[i11 + 2] & 255) << 8);
    }

    /* renamed from: a */
    private final void m104866a(int i11) {
        int i12 = this.f98088a;
        byte[] bArr = new byte[i11 * i12];
        System.arraycopy(this.f98089b, 0, bArr, 0, this.f98091d * i12);
        this.f98089b = bArr;
    }
}
