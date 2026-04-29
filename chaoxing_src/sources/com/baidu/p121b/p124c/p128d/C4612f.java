package com.baidu.p121b.p124c.p128d;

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
public final class C4612f {

    /* renamed from: a */
    private static final Map f10131a = Collections.synchronizedMap(new HashMap());

    /* renamed from: b */
    private final int f10132b;

    /* renamed from: c */
    private final int f10133c;

    /* renamed from: d */
    private SecureRandom f10134d;

    /* renamed from: e */
    private final int f10135e;

    /* renamed from: f */
    private MessageDigest f10136f;

    /* renamed from: g */
    private MessageDigest f10137g;

    /* renamed from: h */
    private byte[] f10138h;

    /* renamed from: d */
    private byte[] m12539d(byte[] bArr) throws BadPaddingException {
        if (bArr[0] != 0) {
            throw new BadPaddingException("Data must start with zero");
        }
        if (bArr[1] != this.f10132b) {
            throw new BadPaddingException("Blocktype mismatch: " + ((int) bArr[1]));
        }
        int i11 = 2;
        while (true) {
            int i12 = i11 + 1;
            int i13 = bArr[i11] & 255;
            if (i13 == 0) {
                int length = bArr.length - i12;
                if (length > this.f10135e) {
                    throw new BadPaddingException("Padding string too short");
                }
                byte[] bArr2 = new byte[length];
                System.arraycopy(bArr, bArr.length - length, bArr2, 0, length);
                return bArr2;
            }
            if (i12 == bArr.length) {
                throw new BadPaddingException("Padding string not terminated");
            }
            if (this.f10132b == 1 && i13 != 255) {
                throw new BadPaddingException("Padding byte not 0xff: " + i13);
            }
            i11 = i12;
        }
    }

    /* renamed from: a */
    public int m12542a() {
        return this.f10135e;
    }

    /* renamed from: b */
    public byte[] m12545b(byte[] bArr) throws BadPaddingException {
        if (bArr.length != this.f10133c) {
            throw new BadPaddingException("Padded length must be " + this.f10133c);
        }
        int i11 = this.f10132b;
        if (i11 == 1 || i11 == 2) {
            return m12539d(bArr);
        }
        if (i11 == 3) {
            return bArr;
        }
        if (i11 == 4) {
            return m12541f(bArr);
        }
        throw new AssertionError();
    }

    /* renamed from: a */
    public static C4612f m12534a(int i11, int i12, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        return new C4612f(i11, i12, secureRandom, null);
    }

    /* renamed from: c */
    private byte[] m12538c(byte[] bArr) throws BadPaddingException {
        int i11;
        int i12;
        int i13 = this.f10133c;
        byte[] bArr2 = new byte[i13];
        System.arraycopy(bArr, 0, bArr2, i13 - bArr.length, bArr.length);
        int length = (this.f10133c - 3) - bArr.length;
        bArr2[0] = 0;
        int i14 = this.f10132b;
        bArr2[1] = (byte) i14;
        int i15 = -1;
        int i16 = 2;
        if (i14 != 1) {
            if (this.f10134d == null) {
                this.f10134d = C4608b.f10118a;
            }
            byte[] bArr3 = new byte[64];
            while (true) {
                int i17 = length - 1;
                if (length <= 0) {
                    break;
                }
                while (true) {
                    if (i15 < 0) {
                        this.f10134d.nextBytes(bArr3);
                        i15 = 63;
                    }
                    i11 = i15 - 1;
                    i12 = bArr3[i15] & 255;
                    if (i12 != 0) {
                        break;
                    }
                    i15 = i11;
                }
                bArr2[i16] = (byte) i12;
                i15 = i11;
                length = i17;
                i16++;
            }
        } else {
            while (true) {
                int i18 = length - 1;
                if (length <= 0) {
                    break;
                }
                bArr2[i16] = -1;
                i16++;
                length = i18;
            }
        }
        return bArr2;
    }

    /* renamed from: e */
    private byte[] m12540e(byte[] bArr) throws BadPaddingException, DigestException {
        if (this.f10134d == null) {
            this.f10134d = C4608b.f10118a;
        }
        int length = this.f10138h.length;
        byte[] bArr2 = new byte[length];
        this.f10134d.nextBytes(bArr2);
        int i11 = this.f10133c;
        byte[] bArr3 = new byte[i11];
        System.arraycopy(bArr2, 0, bArr3, 1, length);
        int i12 = length + 1;
        int i13 = i11 - i12;
        int length2 = this.f10133c - bArr.length;
        System.arraycopy(this.f10138h, 0, bArr3, i12, length);
        bArr3[length2 - 1] = 1;
        System.arraycopy(bArr, 0, bArr3, length2, bArr.length);
        m12536a(bArr3, 1, length, bArr3, i12, i13);
        m12536a(bArr3, i12, i13, bArr3, 1, length);
        return bArr3;
    }

    /* renamed from: f */
    private byte[] m12541f(byte[] bArr) throws BadPaddingException, DigestException {
        int length = this.f10138h.length;
        if (bArr[0] != 0) {
            throw new BadPaddingException("Data must start with zero");
        }
        int i11 = length + 1;
        int length2 = bArr.length - i11;
        m12536a(bArr, i11, length2, bArr, 1, length);
        m12536a(bArr, 1, length, bArr, i11, length2);
        for (int i12 = 0; i12 < length; i12++) {
            if (this.f10138h[i12] != bArr[i11 + i12]) {
                throw new BadPaddingException("lHash mismatch");
            }
        }
        int i13 = i11 + length;
        do {
            byte b11 = bArr[i13];
            if (b11 != 0) {
                int i14 = i13 + 1;
                if (b11 != 1) {
                    throw new BadPaddingException("Padding string not terminated by 0x01 byte");
                }
                int length3 = bArr.length - i14;
                byte[] bArr2 = new byte[length3];
                System.arraycopy(bArr, i14, bArr2, 0, length3);
                return bArr2;
            }
            i13++;
        } while (i13 < bArr.length);
        throw new BadPaddingException("Padding string not terminated");
    }

    private C4612f(int i11, int i12, SecureRandom secureRandom, OAEPParameterSpec oAEPParameterSpec) throws InvalidKeyException, InvalidAlgorithmParameterException {
        String str;
        byte[] bArr;
        this.f10132b = i11;
        this.f10133c = i12;
        this.f10134d = secureRandom;
        if (i12 >= 64) {
            if (i11 != 1 && i11 != 2) {
                if (i11 != 3) {
                    if (i11 == 4) {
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
                            } catch (NoSuchAlgorithmException e11) {
                                e = e11;
                                throw new InvalidKeyException("Digest " + str2 + " not available", e);
                            }
                        } else {
                            bArr = null;
                            str = "SHA-1";
                        }
                        try {
                            this.f10136f = MessageDigest.getInstance(str);
                            this.f10137g = MessageDigest.getInstance(str2);
                            byte[] bArrM12537a = m12537a(this.f10136f, bArr);
                            this.f10138h = bArrM12537a;
                            int length = (i12 - 2) - (bArrM12537a.length * 2);
                            this.f10135e = length;
                            if (length > 0) {
                                return;
                            }
                            throw new InvalidKeyException("Key is too short for encryption using OAEPPadding with " + str + " and MGF1" + str2);
                        } catch (NoSuchAlgorithmException e12) {
                            e = e12;
                            str2 = str;
                            throw new InvalidKeyException("Digest " + str2 + " not available", e);
                        }
                    }
                    throw new InvalidKeyException("Invalid padding: " + i11);
                }
                this.f10135e = i12;
                return;
            }
            this.f10135e = i12 - 11;
            return;
        }
        throw new InvalidKeyException("Padded size must be at least 64");
    }

    /* renamed from: a */
    public static C4612f m12535a(int i11, int i12, SecureRandom secureRandom, OAEPParameterSpec oAEPParameterSpec) throws InvalidKeyException, InvalidAlgorithmParameterException {
        return new C4612f(i11, i12, secureRandom, oAEPParameterSpec);
    }

    /* renamed from: a */
    private void m12536a(byte[] bArr, int i11, int i12, byte[] bArr2, int i13, int i14) throws BadPaddingException, DigestException {
        byte[] bArr3 = new byte[4];
        byte[] bArr4 = new byte[20];
        while (i14 > 0) {
            this.f10137g.update(bArr, i11, i12);
            this.f10137g.update(bArr3);
            try {
                this.f10137g.digest(bArr4, 0, 20);
                for (int i15 = 0; i15 < 20 && i14 > 0; i15++) {
                    bArr2[i13] = (byte) (bArr4[i15] ^ bArr2[i13]);
                    i14--;
                    i13++;
                }
                if (i14 > 0) {
                    int i16 = 3;
                    while (true) {
                        byte b11 = (byte) (bArr3[i16] + 1);
                        bArr3[i16] = b11;
                        if (b11 != 0 || i16 <= 0) {
                            break;
                        } else {
                            i16--;
                        }
                    }
                }
            } catch (DigestException e11) {
                throw new BadPaddingException(e11.toString());
            }
        }
    }

    /* renamed from: a */
    private static byte[] m12537a(MessageDigest messageDigest, byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            return messageDigest.digest(bArr);
        }
        String algorithm = messageDigest.getAlgorithm();
        Map map = f10131a;
        byte[] bArr2 = (byte[]) map.get(algorithm);
        if (bArr2 != null) {
            return bArr2;
        }
        byte[] bArrDigest = messageDigest.digest();
        map.put(algorithm, bArrDigest);
        return bArrDigest;
    }

    /* renamed from: a */
    public byte[] m12543a(byte[] bArr) throws BadPaddingException {
        if (bArr.length > this.f10135e) {
            throw new BadPaddingException("Data must be shorter than " + (this.f10135e + 1) + " bytes");
        }
        int i11 = this.f10132b;
        if (i11 == 1 || i11 == 2) {
            return m12538c(bArr);
        }
        if (i11 == 3) {
            return bArr;
        }
        if (i11 == 4) {
            return m12540e(bArr);
        }
        throw new AssertionError();
    }

    /* renamed from: a */
    public byte[] m12544a(byte[] bArr, int i11, int i12) throws BadPaddingException {
        return m12543a(C4608b.m12523a(bArr, i11, i12));
    }
}
