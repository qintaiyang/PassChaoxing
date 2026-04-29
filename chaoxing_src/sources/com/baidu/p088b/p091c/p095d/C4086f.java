package com.baidu.p088b.p091c.p095d;

import java.security.DigestException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.MGF1ParameterSpec;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.BadPaddingException;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;

/* renamed from: com.baidu.b.c.d.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4086f {

    /* renamed from: a */
    private static final Map f8404a = Collections.synchronizedMap(new HashMap());

    /* renamed from: b */
    private final int f8405b;

    /* renamed from: c */
    private final int f8406c;

    /* renamed from: d */
    private SecureRandom f8407d;

    /* renamed from: e */
    private final int f8408e;

    /* renamed from: f */
    private MessageDigest f8409f;

    /* renamed from: g */
    private MessageDigest f8410g;

    /* renamed from: h */
    private byte[] f8411h;

    /* renamed from: d */
    private byte[] m9258d(byte[] bArr) throws BadPaddingException {
        if (bArr[0] != 0) {
            throw new BadPaddingException("Data must start with zero");
        }
        if (bArr[1] != this.f8405b) {
            throw new BadPaddingException("Blocktype mismatch: " + ((int) bArr[1]));
        }
        int i9 = 2;
        while (true) {
            int i10 = i9 + 1;
            int i11 = bArr[i9] & 255;
            if (i11 == 0) {
                int length = bArr.length - i10;
                if (length > this.f8408e) {
                    throw new BadPaddingException("Padding string too short");
                }
                byte[] bArr2 = new byte[length];
                System.arraycopy(bArr, bArr.length - length, bArr2, 0, length);
                return bArr2;
            }
            if (i10 == bArr.length) {
                throw new BadPaddingException("Padding string not terminated");
            }
            if (this.f8405b == 1 && i11 != 255) {
                throw new BadPaddingException("Padding byte not 0xff: " + i11);
            }
            i9 = i10;
        }
    }

    /* renamed from: a */
    public int m9261a() {
        return this.f8408e;
    }

    /* renamed from: b */
    public byte[] m9264b(byte[] bArr) throws BadPaddingException {
        if (bArr.length != this.f8406c) {
            throw new BadPaddingException("Padded length must be " + this.f8406c);
        }
        int i9 = this.f8405b;
        if (i9 == 1 || i9 == 2) {
            return m9258d(bArr);
        }
        if (i9 == 3) {
            return bArr;
        }
        if (i9 == 4) {
            return m9260f(bArr);
        }
        throw new AssertionError();
    }

    /* renamed from: a */
    public static C4086f m9253a(int i9, int i10, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        return new C4086f(i9, i10, secureRandom, null);
    }

    /* renamed from: c */
    private byte[] m9257c(byte[] bArr) throws BadPaddingException {
        int i9;
        int i10;
        int i11 = this.f8406c;
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, 0, bArr2, i11 - bArr.length, bArr.length);
        int length = (this.f8406c - 3) - bArr.length;
        bArr2[0] = 0;
        int i12 = this.f8405b;
        bArr2[1] = (byte) i12;
        int i13 = -1;
        int i14 = 2;
        if (i12 != 1) {
            if (this.f8407d == null) {
                this.f8407d = C4082b.f8391a;
            }
            byte[] bArr3 = new byte[64];
            while (true) {
                int i15 = length - 1;
                if (length <= 0) {
                    break;
                }
                while (true) {
                    if (i13 < 0) {
                        this.f8407d.nextBytes(bArr3);
                        i13 = 63;
                    }
                    i9 = i13 - 1;
                    i10 = bArr3[i13] & 255;
                    if (i10 != 0) {
                        break;
                    }
                    i13 = i9;
                }
                bArr2[i14] = (byte) i10;
                i13 = i9;
                length = i15;
                i14++;
            }
        } else {
            while (true) {
                int i16 = length - 1;
                if (length <= 0) {
                    break;
                }
                bArr2[i14] = -1;
                i14++;
                length = i16;
            }
        }
        return bArr2;
    }

    /* renamed from: e */
    private byte[] m9259e(byte[] bArr) throws BadPaddingException, DigestException {
        if (this.f8407d == null) {
            this.f8407d = C4082b.f8391a;
        }
        int length = this.f8411h.length;
        byte[] bArr2 = new byte[length];
        this.f8407d.nextBytes(bArr2);
        int i9 = this.f8406c;
        byte[] bArr3 = new byte[i9];
        System.arraycopy(bArr2, 0, bArr3, 1, length);
        int i10 = length + 1;
        int i11 = i9 - i10;
        int length2 = this.f8406c - bArr.length;
        System.arraycopy(this.f8411h, 0, bArr3, i10, length);
        bArr3[length2 - 1] = 1;
        System.arraycopy(bArr, 0, bArr3, length2, bArr.length);
        m9255a(bArr3, 1, length, bArr3, i10, i11);
        m9255a(bArr3, i10, i11, bArr3, 1, length);
        return bArr3;
    }

    /* renamed from: f */
    private byte[] m9260f(byte[] bArr) throws BadPaddingException, DigestException {
        int length = this.f8411h.length;
        if (bArr[0] != 0) {
            throw new BadPaddingException("Data must start with zero");
        }
        int i9 = length + 1;
        int length2 = bArr.length - i9;
        m9255a(bArr, i9, length2, bArr, 1, length);
        m9255a(bArr, 1, length, bArr, i9, length2);
        for (int i10 = 0; i10 < length; i10++) {
            if (this.f8411h[i10] != bArr[i9 + i10]) {
                throw new BadPaddingException("lHash mismatch");
            }
        }
        int i11 = i9 + length;
        do {
            byte b2 = bArr[i11];
            if (b2 != 0) {
                int i12 = i11 + 1;
                if (b2 != 1) {
                    throw new BadPaddingException("Padding string not terminated by 0x01 byte");
                }
                int length3 = bArr.length - i12;
                byte[] bArr2 = new byte[length3];
                System.arraycopy(bArr, i12, bArr2, 0, length3);
                return bArr2;
            }
            i11++;
        } while (i11 < bArr.length);
        throw new BadPaddingException("Padding string not terminated");
    }

    private C4086f(int i9, int i10, SecureRandom secureRandom, OAEPParameterSpec oAEPParameterSpec) throws InvalidKeyException, InvalidAlgorithmParameterException {
        String str;
        byte[] bArr;
        this.f8405b = i9;
        this.f8406c = i10;
        this.f8407d = secureRandom;
        if (i10 >= 64) {
            if (i9 != 1 && i9 != 2) {
                if (i9 != 3) {
                    if (i9 == 4) {
                        String str2 = "SHA-1";
                        if (oAEPParameterSpec != null) {
                            try {
                                String digestAlgorithm = oAEPParameterSpec.getDigestAlgorithm();
                                String mGFAlgorithm = oAEPParameterSpec.getMGFAlgorithm();
                                if (mGFAlgorithm.equalsIgnoreCase("MGF1")) {
                                    String digestAlgorithm2 = ((MGF1ParameterSpec) oAEPParameterSpec.getMGFParameters()).getDigestAlgorithm();
                                    PSource pSource = oAEPParameterSpec.getPSource();
                                    String algorithm = pSource.getAlgorithm();
                                    if (algorithm.equalsIgnoreCase("PSpecified")) {
                                        byte[] value = ((PSource.PSpecified) pSource).getValue();
                                        str = digestAlgorithm;
                                        str2 = digestAlgorithm2;
                                        bArr = value;
                                    } else {
                                        throw new InvalidAlgorithmParameterException("Unsupported pSource algo: " + algorithm);
                                    }
                                } else {
                                    throw new InvalidAlgorithmParameterException("Unsupported MGF algo: " + mGFAlgorithm);
                                }
                            } catch (NoSuchAlgorithmException e10) {
                                e = e10;
                                throw new InvalidKeyException("Digest " + str2 + " not available", e);
                            }
                        } else {
                            bArr = null;
                            str = "SHA-1";
                        }
                        try {
                            this.f8409f = MessageDigest.getInstance(str);
                            this.f8410g = MessageDigest.getInstance(str2);
                            byte[] bArrM9256a = m9256a(this.f8409f, bArr);
                            this.f8411h = bArrM9256a;
                            int length = (i10 - 2) - (bArrM9256a.length * 2);
                            this.f8408e = length;
                            if (length > 0) {
                                return;
                            }
                            throw new InvalidKeyException("Key is too short for encryption using OAEPPadding with " + str + " and MGF1" + str2);
                        } catch (NoSuchAlgorithmException e11) {
                            e = e11;
                            str2 = str;
                            throw new InvalidKeyException("Digest " + str2 + " not available", e);
                        }
                    }
                    throw new InvalidKeyException("Invalid padding: " + i9);
                }
                this.f8408e = i10;
                return;
            }
            this.f8408e = i10 - 11;
            return;
        }
        throw new InvalidKeyException("Padded size must be at least 64");
    }

    /* renamed from: a */
    public static C4086f m9254a(int i9, int i10, SecureRandom secureRandom, OAEPParameterSpec oAEPParameterSpec) throws InvalidKeyException, InvalidAlgorithmParameterException {
        return new C4086f(i9, i10, secureRandom, oAEPParameterSpec);
    }

    /* renamed from: a */
    private void m9255a(byte[] bArr, int i9, int i10, byte[] bArr2, int i11, int i12) throws BadPaddingException, DigestException {
        byte[] bArr3 = new byte[4];
        byte[] bArr4 = new byte[20];
        while (i12 > 0) {
            this.f8410g.update(bArr, i9, i10);
            this.f8410g.update(bArr3);
            try {
                this.f8410g.digest(bArr4, 0, 20);
                for (int i13 = 0; i13 < 20 && i12 > 0; i13++) {
                    bArr2[i11] = (byte) (bArr4[i13] ^ bArr2[i11]);
                    i12--;
                    i11++;
                }
                if (i12 > 0) {
                    int i14 = 3;
                    while (true) {
                        byte b2 = (byte) (bArr3[i14] + 1);
                        bArr3[i14] = b2;
                        if (b2 != 0 || i14 <= 0) {
                            break;
                        } else {
                            i14--;
                        }
                    }
                }
            } catch (DigestException e10) {
                throw new BadPaddingException(e10.toString());
            }
        }
    }

    /* renamed from: a */
    private static byte[] m9256a(MessageDigest messageDigest, byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            return messageDigest.digest(bArr);
        }
        String algorithm = messageDigest.getAlgorithm();
        Map map = f8404a;
        byte[] bArr2 = (byte[]) map.get(algorithm);
        if (bArr2 != null) {
            return bArr2;
        }
        byte[] bArrDigest = messageDigest.digest();
        map.put(algorithm, bArrDigest);
        return bArrDigest;
    }

    /* renamed from: a */
    public byte[] m9262a(byte[] bArr) throws BadPaddingException {
        if (bArr.length > this.f8408e) {
            throw new BadPaddingException("Data must be shorter than " + (this.f8408e + 1) + " bytes");
        }
        int i9 = this.f8405b;
        if (i9 == 1 || i9 == 2) {
            return m9257c(bArr);
        }
        if (i9 == 3) {
            return bArr;
        }
        if (i9 == 4) {
            return m9259e(bArr);
        }
        throw new AssertionError();
    }

    /* renamed from: a */
    public byte[] m9263a(byte[] bArr, int i9, int i10) throws BadPaddingException {
        return m9262a(C4082b.m9242a(bArr, i9, i10));
    }
}
