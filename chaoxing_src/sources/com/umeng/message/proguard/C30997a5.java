package com.umeng.message.proguard;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.service.security.arf.ASN1;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import com.landicorp.robert.comm.link.CommPackage;
import kotlin.p721io.encoding.Base64;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.a5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30997a5 {

    /* renamed from: h */
    public static final byte[] f119688h = {65, 66, 67, 68, 69, ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR, InterfaceC3877j.a.f7836i0, InterfaceC3877j.a.f7838j0, 73, InterfaceC3877j.a.f7850p0, 75, 76, 77, 78, ASN1.TAG_ApplIdentifier, 80, ASN1.TAG_ApplPath, 82, 83, 84, 85, 86, 87, 88, 89, 90, ASN1.TAG_ApplTemplate, 98, ISO7816.SW1_63, 100, 101, 102, 103, 104, InterfaceC3877j.a.f7856s0, 106, 107, 108, InterfaceC3877j.a.f7858t0, 110, 111, ISO7816.INS_MANAGE_CHANNEL, 113, 114, 115, 116, 117, 118, 119, InterfaceC3877j.a.f7864w0, InterfaceC3877j.a.f7866x0, InterfaceC3877j.a.f7868y0, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, InterfaceC3877j.a.f7824c0};

    /* renamed from: i */
    public static final byte[] f119689i = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, 62, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, Base64.f133528k, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, CommPackage.ETB, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, ISO7816.INS_VERIFY_20, ISO7816.INS_VERIFY_21, ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT, 35, ISO7816.INS_CHANGE_REF_DATA, 37, ISO7816.INS_DISABLE_VERIF_REQ, 39, 40, 41, 42, 43, ISO7816.INS_RESET_RETRY_CTR, 45, 46, InterfaceC3877j.a.f7824c0, 48, 49, 50, 51};

    /* renamed from: a */
    public byte[] f119690a;

    /* renamed from: b */
    public int f119691b;

    /* renamed from: c */
    public int f119692c;

    /* renamed from: d */
    public boolean f119693d;

    /* renamed from: e */
    public int f119694e;

    /* renamed from: f */
    public final int f119695f = 3;

    /* renamed from: g */
    public int f119696g;

    /* renamed from: a */
    public final void m126644a(int i11) {
        byte[] bArr = this.f119690a;
        if (bArr == null || bArr.length < this.f119691b + i11) {
            if (bArr == null) {
                this.f119690a = new byte[8192];
                this.f119691b = 0;
                this.f119692c = 0;
            } else {
                byte[] bArr2 = new byte[bArr.length * 2];
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                this.f119690a = bArr2;
            }
        }
    }

    /* renamed from: b */
    public final void m126646b(byte[] bArr, int i11) {
        if (this.f119693d) {
            return;
        }
        if (i11 >= 0) {
            int i12 = 0;
            int i13 = 0;
            while (i12 < i11) {
                m126644a(4);
                int i14 = (this.f119694e + 1) % 3;
                this.f119694e = i14;
                int i15 = i13 + 1;
                int i16 = bArr[i13];
                if (i16 < 0) {
                    i16 += 256;
                }
                int i17 = (this.f119696g << 8) + i16;
                this.f119696g = i17;
                if (i14 == 0) {
                    byte[] bArr2 = this.f119690a;
                    int i18 = this.f119691b;
                    int i19 = i18 + 1;
                    this.f119691b = i19;
                    byte[] bArr3 = f119688h;
                    bArr2[i18] = bArr3[(i17 >> 18) & 63];
                    int i21 = i18 + 2;
                    this.f119691b = i21;
                    bArr2[i19] = bArr3[(i17 >> 12) & 63];
                    int i22 = i18 + 3;
                    this.f119691b = i22;
                    bArr2[i21] = bArr3[(i17 >> 6) & 63];
                    this.f119691b = i18 + 4;
                    bArr2[i22] = bArr3[i17 & 63];
                }
                i12++;
                i13 = i15;
            }
            return;
        }
        this.f119693d = true;
        if (this.f119694e == 0) {
            return;
        }
        m126644a(4);
        int i23 = this.f119691b;
        int i24 = this.f119694e;
        if (i24 == 1) {
            byte[] bArr4 = this.f119690a;
            int i25 = i23 + 1;
            this.f119691b = i25;
            byte[] bArr5 = f119688h;
            int i26 = this.f119696g;
            bArr4[i23] = bArr5[(i26 >> 2) & 63];
            int i27 = i23 + 2;
            this.f119691b = i27;
            bArr4[i25] = bArr5[(i26 << 4) & 63];
            int i28 = i23 + 3;
            this.f119691b = i28;
            bArr4[i27] = Base64.f133528k;
            this.f119691b = i23 + 4;
            bArr4[i28] = Base64.f133528k;
            return;
        }
        if (i24 != 2) {
            return;
        }
        byte[] bArr6 = this.f119690a;
        int i29 = i23 + 1;
        this.f119691b = i29;
        byte[] bArr7 = f119688h;
        int i31 = this.f119696g;
        bArr6[i23] = bArr7[(i31 >> 10) & 63];
        int i32 = i23 + 2;
        this.f119691b = i32;
        bArr6[i29] = bArr7[(i31 >> 4) & 63];
        int i33 = i23 + 3;
        this.f119691b = i33;
        bArr6[i32] = bArr7[(i31 << 2) & 63];
        this.f119691b = i23 + 4;
        bArr6[i33] = Base64.f133528k;
    }

    /* renamed from: c */
    public final void m126647c(byte[] bArr, int i11) {
        if (this.f119690a != null) {
            int iMin = Math.min(this.f119691b - this.f119692c, i11);
            System.arraycopy(this.f119690a, this.f119692c, bArr, 0, iMin);
            int i12 = this.f119692c + iMin;
            this.f119692c = i12;
            if (i12 >= this.f119691b) {
                this.f119690a = null;
            }
        }
    }

    /* renamed from: a */
    public final void m126645a(byte[] bArr, int i11) {
        byte b11;
        if (this.f119693d) {
            return;
        }
        if (i11 < 0) {
            this.f119693d = true;
        }
        int i12 = 0;
        int i13 = 0;
        while (true) {
            if (i12 >= i11) {
                break;
            }
            m126644a(this.f119695f);
            int i14 = i13 + 1;
            byte b12 = bArr[i13];
            if (b12 == 61) {
                this.f119693d = true;
                break;
            }
            if (b12 >= 0) {
                byte[] bArr2 = f119689i;
                if (b12 < 123 && (b11 = bArr2[b12]) >= 0) {
                    int i15 = (this.f119694e + 1) % 4;
                    this.f119694e = i15;
                    int i16 = (this.f119696g << 6) + b11;
                    this.f119696g = i16;
                    if (i15 == 0) {
                        byte[] bArr3 = this.f119690a;
                        int i17 = this.f119691b;
                        int i18 = i17 + 1;
                        this.f119691b = i18;
                        bArr3[i17] = (byte) ((i16 >> 16) & 255);
                        int i19 = i17 + 2;
                        this.f119691b = i19;
                        bArr3[i18] = (byte) ((i16 >> 8) & 255);
                        this.f119691b = i17 + 3;
                        bArr3[i19] = (byte) (i16 & 255);
                    }
                }
            }
            i12++;
            i13 = i14;
        }
        if (!this.f119693d || this.f119694e == 0) {
            return;
        }
        m126644a(this.f119695f);
        int i21 = this.f119694e;
        if (i21 == 2) {
            int i22 = this.f119696g >> 4;
            this.f119696g = i22;
            byte[] bArr4 = this.f119690a;
            int i23 = this.f119691b;
            this.f119691b = i23 + 1;
            bArr4[i23] = (byte) (i22 & 255);
            return;
        }
        if (i21 != 3) {
            return;
        }
        int i24 = this.f119696g;
        int i25 = i24 >> 2;
        this.f119696g = i25;
        byte[] bArr5 = this.f119690a;
        int i26 = this.f119691b;
        int i27 = i26 + 1;
        this.f119691b = i27;
        bArr5[i26] = (byte) ((i24 >> 10) & 255);
        this.f119691b = i26 + 2;
        bArr5[i27] = (byte) (i25 & 255);
    }

    /* renamed from: a */
    public static byte[] m126643a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        C30997a5 c30997a5 = new C30997a5();
        long length = ((bArr.length + 2) / 3) * 4;
        if (length <= Integer.MAX_VALUE) {
            c30997a5.f119690a = null;
            c30997a5.f119691b = 0;
            c30997a5.f119692c = 0;
            c30997a5.f119694e = 0;
            c30997a5.f119693d = false;
            if (bArr.length == 0) {
                return bArr;
            }
            c30997a5.m126646b(bArr, bArr.length);
            c30997a5.m126646b(bArr, -1);
            int i11 = c30997a5.f119691b - c30997a5.f119692c;
            byte[] bArr2 = new byte[i11];
            c30997a5.m126647c(bArr2, i11);
            return bArr2;
        }
        throw new IllegalArgumentException("Input array too big, the output array would be bigger (" + length + ") than the specified maximum size of 2147483647");
    }

    /* renamed from: a */
    public static byte[] m126642a(String str) {
        C30997a5 c30997a5 = new C30997a5();
        byte[] bytes = str.getBytes();
        c30997a5.f119690a = null;
        c30997a5.f119691b = 0;
        c30997a5.f119692c = 0;
        c30997a5.f119694e = 0;
        c30997a5.f119693d = false;
        if (bytes == null || bytes.length == 0) {
            return bytes;
        }
        c30997a5.m126645a(bytes, bytes.length);
        c30997a5.m126645a(bytes, -1);
        int i11 = c30997a5.f119691b;
        byte[] bArr = new byte[i11];
        c30997a5.m126647c(bArr, i11);
        return bArr;
    }
}
