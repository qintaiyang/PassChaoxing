package com.baidu.p088b.p091c.p092a;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.SecureRandom;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.ShortBufferException;

/* renamed from: com.baidu.b.c.a.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4071e {

    /* renamed from: a */
    private byte[] f8365a;

    /* renamed from: b */
    private int f8366b;

    /* renamed from: c */
    private int f8367c;

    /* renamed from: f */
    private int f8370f;

    /* renamed from: g */
    private InterfaceC4075i f8371g;

    /* renamed from: h */
    private AbstractC4072f f8372h;

    /* renamed from: d */
    private int f8368d = 0;

    /* renamed from: e */
    private int f8369e = 0;

    /* renamed from: i */
    private int f8373i = 1;

    /* renamed from: j */
    private boolean f8374j = false;

    /* renamed from: a */
    public int m9207a(int i9) {
        int i10 = this.f8368d + i9;
        InterfaceC4075i interfaceC4075i = this.f8371g;
        if (interfaceC4075i == null || this.f8374j) {
            return i10;
        }
        int i11 = this.f8367c;
        int i12 = this.f8366b;
        if (i11 == i12) {
            return i10 + interfaceC4075i.mo9214a(i10);
        }
        int i13 = this.f8370f;
        return i10 < i13 ? i13 : (i10 + i12) - ((i10 - i13) % i12);
    }

    /* renamed from: a */
    public int m9208a(byte[] bArr, int i9, int i10, byte[] bArr2, int i11) throws BadPaddingException, IllegalBlockSizeException, ShortBufferException {
        int iMo9214a;
        byte[] bArr3;
        int i12;
        InterfaceC4075i interfaceC4075i;
        int iM9206a;
        int i13 = this.f8368d + i10;
        int i14 = this.f8367c;
        int i15 = this.f8366b;
        if (i14 != i15) {
            int i16 = this.f8370f;
            iMo9214a = i13 < i16 ? i16 - i13 : i15 - ((i13 - i16) % i15);
        } else {
            InterfaceC4075i interfaceC4075i2 = this.f8371g;
            iMo9214a = interfaceC4075i2 != null ? interfaceC4075i2.mo9214a(i13) : 0;
        }
        if (iMo9214a > 0 && iMo9214a != this.f8366b && this.f8371g != null && this.f8374j) {
            throw new IllegalBlockSizeException("Input length must be multiple of " + this.f8366b + " when decrypting with padded cipher");
        }
        boolean z9 = this.f8374j;
        int i17 = (z9 || this.f8371g == null) ? i13 : i13 + iMo9214a;
        if (bArr2 == null) {
            throw new ShortBufferException("Output buffer is null");
        }
        int length = bArr2.length - i11;
        if (((!z9 || this.f8371g == null) && length < i17) || (z9 && length < i17 - this.f8366b)) {
            throw new ShortBufferException("Output buffer too short: " + length + " bytes given, " + i17 + " bytes needed");
        }
        int i18 = this.f8368d;
        if (i18 == 0 && (z9 || this.f8371g == null)) {
            bArr3 = bArr;
            i12 = i9;
        } else {
            byte[] bArr4 = new byte[i17];
            if (i18 != 0) {
                System.arraycopy(this.f8365a, 0, bArr4, 0, i18);
            }
            if (i10 != 0) {
                System.arraycopy(bArr, i9, bArr4, this.f8368d, i10);
            }
            if (!this.f8374j && (interfaceC4075i = this.f8371g) != null) {
                interfaceC4075i.mo9215a(bArr4, i13, iMo9214a);
            }
            bArr3 = bArr4;
            i12 = 0;
        }
        if (this.f8374j) {
            if (length < i17) {
                this.f8372h.mo9203b();
            }
            byte[] bArr5 = new byte[i13];
            int iM9206a2 = m9206a(bArr3, i12, bArr5, 0, i13);
            InterfaceC4075i interfaceC4075i3 = this.f8371g;
            if (interfaceC4075i3 != null && (iM9206a2 = interfaceC4075i3.mo9216b(bArr5, 0, iM9206a2)) < 0) {
                throw new BadPaddingException("Given final block not properly padded");
            }
            if (bArr2.length - i11 < iM9206a2) {
                this.f8372h.mo9205c();
                throw new ShortBufferException("Output buffer too short: " + (bArr2.length - i11) + " bytes given, " + iM9206a2 + " bytes needed");
            }
            for (int i19 = 0; i19 < iM9206a2; i19++) {
                bArr2[i11 + i19] = bArr5[i19];
            }
            iM9206a = iM9206a2;
        } else {
            iM9206a = m9206a(bArr3, i12, bArr2, i11, i17);
        }
        this.f8368d = 0;
        this.f8370f = this.f8366b;
        if (this.f8373i != 0) {
            this.f8372h.mo9200a();
        }
        return iM9206a;
    }

    public C4071e(C4068b c4068b, int i9) {
        this.f8365a = null;
        this.f8371g = null;
        this.f8372h = null;
        this.f8366b = i9;
        this.f8367c = i9;
        this.f8370f = i9;
        this.f8365a = new byte[i9 * 2];
        this.f8372h = new C4070d(c4068b);
        this.f8371g = new C4074h(this.f8366b);
    }

    /* renamed from: a */
    private int m9206a(byte[] bArr, int i9, byte[] bArr2, int i10, int i11) throws IllegalBlockSizeException {
        if (bArr == null || i11 == 0) {
            return 0;
        }
        int i12 = this.f8373i;
        if (i12 == 2 || i12 == 3 || i11 % this.f8367c == 0 || i12 == 6) {
            if (this.f8374j) {
                this.f8372h.m9212d(bArr, i9, i11, bArr2, i10);
                return i11;
            }
            this.f8372h.m9211c(bArr, i9, i11, bArr2, i10);
            return i11;
        }
        if (this.f8371g != null) {
            throw new IllegalBlockSizeException("Input length (with padding) not multiple of " + this.f8367c + " bytes");
        }
        throw new IllegalBlockSizeException("Input length not multiple of " + this.f8367c + " bytes");
    }

    /* renamed from: a */
    public void m9209a(int i9, byte[] bArr, byte[] bArr2, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        boolean z9 = i9 == 2 || i9 == 4;
        this.f8374j = z9;
        if (this.f8373i == 0) {
            if (bArr2 != null) {
                throw new InvalidAlgorithmParameterException("ECB mode cannot use IV");
            }
        } else if (bArr2 == null) {
            if (z9) {
                throw new InvalidAlgorithmParameterException("Parameters missing");
            }
            if (secureRandom == null) {
                secureRandom = C4069c.f8360a;
            }
            bArr2 = new byte[this.f8366b];
            secureRandom.nextBytes(bArr2);
        }
        this.f8368d = 0;
        this.f8370f = this.f8366b;
        this.f8372h.mo9201a(this.f8374j, "", bArr, bArr2);
    }

    /* renamed from: a */
    public byte[] m9210a(byte[] bArr, int i9, int i10) throws BadPaddingException, IllegalBlockSizeException {
        try {
            int iM9207a = m9207a(i10);
            byte[] bArr2 = new byte[iM9207a];
            int iM9208a = m9208a(bArr, i9, i10, bArr2, 0);
            if (iM9208a >= iM9207a) {
                return bArr2;
            }
            byte[] bArr3 = new byte[iM9208a];
            if (iM9208a != 0) {
                try {
                    System.arraycopy(bArr2, 0, bArr3, 0, iM9208a);
                } catch (ShortBufferException unused) {
                    return bArr3;
                }
            }
            return bArr3;
        } catch (ShortBufferException unused2) {
            return null;
        }
    }
}
