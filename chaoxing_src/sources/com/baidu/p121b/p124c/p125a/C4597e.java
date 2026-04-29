package com.baidu.p121b.p124c.p125a;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.SecureRandom;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.ShortBufferException;

/* renamed from: com.baidu.b.c.a.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4597e {

    /* renamed from: a */
    private byte[] f10092a;

    /* renamed from: b */
    private int f10093b;

    /* renamed from: c */
    private int f10094c;

    /* renamed from: f */
    private int f10097f;

    /* renamed from: g */
    private InterfaceC4601i f10098g;

    /* renamed from: h */
    private AbstractC4598f f10099h;

    /* renamed from: d */
    private int f10095d = 0;

    /* renamed from: e */
    private int f10096e = 0;

    /* renamed from: i */
    private int f10100i = 1;

    /* renamed from: j */
    private boolean f10101j = false;

    /* renamed from: a */
    public int m12488a(int i11) {
        int i12 = this.f10095d + i11;
        InterfaceC4601i interfaceC4601i = this.f10098g;
        if (interfaceC4601i == null || this.f10101j) {
            return i12;
        }
        int i13 = this.f10094c;
        int i14 = this.f10093b;
        if (i13 == i14) {
            return i12 + interfaceC4601i.mo12495a(i12);
        }
        int i15 = this.f10097f;
        return i12 < i15 ? i15 : (i12 + i14) - ((i12 - i15) % i14);
    }

    /* renamed from: a */
    public int m12489a(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) throws BadPaddingException, IllegalBlockSizeException, ShortBufferException {
        int iMo12495a;
        byte[] bArr3;
        int i14;
        InterfaceC4601i interfaceC4601i;
        int iM12487a;
        int i15 = this.f10095d + i12;
        int i16 = this.f10094c;
        int i17 = this.f10093b;
        if (i16 != i17) {
            int i18 = this.f10097f;
            iMo12495a = i15 < i18 ? i18 - i15 : i17 - ((i15 - i18) % i17);
        } else {
            InterfaceC4601i interfaceC4601i2 = this.f10098g;
            iMo12495a = interfaceC4601i2 != null ? interfaceC4601i2.mo12495a(i15) : 0;
        }
        if (iMo12495a > 0 && iMo12495a != this.f10093b && this.f10098g != null && this.f10101j) {
            throw new IllegalBlockSizeException("Input length must be multiple of " + this.f10093b + " when decrypting with padded cipher");
        }
        boolean z11 = this.f10101j;
        int i19 = (z11 || this.f10098g == null) ? i15 : i15 + iMo12495a;
        if (bArr2 == null) {
            throw new ShortBufferException("Output buffer is null");
        }
        int length = bArr2.length - i13;
        if (((!z11 || this.f10098g == null) && length < i19) || (z11 && length < i19 - this.f10093b)) {
            throw new ShortBufferException("Output buffer too short: " + length + " bytes given, " + i19 + " bytes needed");
        }
        int i21 = this.f10095d;
        if (i21 == 0 && (z11 || this.f10098g == null)) {
            bArr3 = bArr;
            i14 = i11;
        } else {
            byte[] bArr4 = new byte[i19];
            if (i21 != 0) {
                System.arraycopy(this.f10092a, 0, bArr4, 0, i21);
            }
            if (i12 != 0) {
                System.arraycopy(bArr, i11, bArr4, this.f10095d, i12);
            }
            if (!this.f10101j && (interfaceC4601i = this.f10098g) != null) {
                interfaceC4601i.mo12496a(bArr4, i15, iMo12495a);
            }
            bArr3 = bArr4;
            i14 = 0;
        }
        if (this.f10101j) {
            if (length < i19) {
                this.f10099h.mo12484b();
            }
            byte[] bArr5 = new byte[i15];
            int iM12487a2 = m12487a(bArr3, i14, bArr5, 0, i15);
            InterfaceC4601i interfaceC4601i3 = this.f10098g;
            if (interfaceC4601i3 != null && (iM12487a2 = interfaceC4601i3.mo12497b(bArr5, 0, iM12487a2)) < 0) {
                throw new BadPaddingException("Given final block not properly padded");
            }
            if (bArr2.length - i13 < iM12487a2) {
                this.f10099h.mo12486c();
                throw new ShortBufferException("Output buffer too short: " + (bArr2.length - i13) + " bytes given, " + iM12487a2 + " bytes needed");
            }
            for (int i22 = 0; i22 < iM12487a2; i22++) {
                bArr2[i13 + i22] = bArr5[i22];
            }
            iM12487a = iM12487a2;
        } else {
            iM12487a = m12487a(bArr3, i14, bArr2, i13, i19);
        }
        this.f10095d = 0;
        this.f10097f = this.f10093b;
        if (this.f10100i != 0) {
            this.f10099h.mo12481a();
        }
        return iM12487a;
    }

    public C4597e(C4594b c4594b, int i11) {
        this.f10092a = null;
        this.f10098g = null;
        this.f10099h = null;
        this.f10093b = i11;
        this.f10094c = i11;
        this.f10097f = i11;
        this.f10092a = new byte[i11 * 2];
        this.f10099h = new C4596d(c4594b);
        this.f10098g = new C4600h(this.f10093b);
    }

    /* renamed from: a */
    private int m12487a(byte[] bArr, int i11, byte[] bArr2, int i12, int i13) throws IllegalBlockSizeException {
        if (bArr == null || i13 == 0) {
            return 0;
        }
        int i14 = this.f10100i;
        if (i14 == 2 || i14 == 3 || i13 % this.f10094c == 0 || i14 == 6) {
            if (this.f10101j) {
                this.f10099h.m12493d(bArr, i11, i13, bArr2, i12);
                return i13;
            }
            this.f10099h.m12492c(bArr, i11, i13, bArr2, i12);
            return i13;
        }
        if (this.f10098g != null) {
            throw new IllegalBlockSizeException("Input length (with padding) not multiple of " + this.f10094c + " bytes");
        }
        throw new IllegalBlockSizeException("Input length not multiple of " + this.f10094c + " bytes");
    }

    /* renamed from: a */
    public void m12490a(int i11, byte[] bArr, byte[] bArr2, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        boolean z11 = i11 == 2 || i11 == 4;
        this.f10101j = z11;
        if (this.f10100i == 0) {
            if (bArr2 != null) {
                throw new InvalidAlgorithmParameterException("ECB mode cannot use IV");
            }
        } else if (bArr2 == null) {
            if (z11) {
                throw new InvalidAlgorithmParameterException("Parameters missing");
            }
            if (secureRandom == null) {
                secureRandom = C4595c.f10087a;
            }
            bArr2 = new byte[this.f10093b];
            secureRandom.nextBytes(bArr2);
        }
        this.f10095d = 0;
        this.f10097f = this.f10093b;
        this.f10099h.mo12482a(this.f10101j, "", bArr, bArr2);
    }

    /* renamed from: a */
    public byte[] m12491a(byte[] bArr, int i11, int i12) throws BadPaddingException, IllegalBlockSizeException {
        try {
            int iM12488a = m12488a(i12);
            byte[] bArr2 = new byte[iM12488a];
            int iM12489a = m12489a(bArr, i11, i12, bArr2, 0);
            if (iM12489a >= iM12488a) {
                return bArr2;
            }
            byte[] bArr3 = new byte[iM12489a];
            if (iM12489a != 0) {
                try {
                    System.arraycopy(bArr2, 0, bArr3, 0, iM12489a);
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
