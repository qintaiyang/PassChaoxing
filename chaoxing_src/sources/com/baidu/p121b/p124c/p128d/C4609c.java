package com.baidu.p121b.p124c.p128d;

import androidx.activity.C0264s;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.MGF1ParameterSpec;
import java.util.Locale;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;

/* renamed from: com.baidu.b.c.d.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4609c {

    /* renamed from: a */
    private static final byte[] f10119a = new byte[0];

    /* renamed from: b */
    private int f10120b;

    /* renamed from: d */
    private C4612f f10122d;

    /* renamed from: f */
    private byte[] f10124f;

    /* renamed from: g */
    private int f10125g;

    /* renamed from: h */
    private int f10126h;

    /* renamed from: i */
    private InterfaceC4610d f10127i;

    /* renamed from: e */
    private OAEPParameterSpec f10123e = null;

    /* renamed from: j */
    private String f10128j = "SHA-1";

    /* renamed from: c */
    private String f10121c = "PKCS1Padding";

    /* renamed from: a */
    public void m12529a(int i11, InterfaceC4610d interfaceC4610d, SecureRandom secureRandom) throws InvalidKeyException {
        try {
            m12526a(i11, interfaceC4610d, secureRandom, null);
        } catch (InvalidAlgorithmParameterException e11) {
            InvalidKeyException invalidKeyException = new InvalidKeyException("Wrong parameters");
            invalidKeyException.initCause(e11);
            throw invalidKeyException;
        }
    }

    /* renamed from: a */
    private void m12526a(int i11, InterfaceC4610d interfaceC4610d, SecureRandom secureRandom, AlgorithmParameterSpec algorithmParameterSpec) throws InvalidKeyException, InvalidAlgorithmParameterException {
        boolean z11;
        OAEPParameterSpec oAEPParameterSpec;
        if (i11 == 1) {
            z11 = true;
        } else {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        throw new InvalidKeyException("Unknown mode: " + i11);
                    }
                }
                z11 = true;
            }
            z11 = false;
        }
        if (!C0264s.m968a(interfaceC4610d)) {
            throw new InvalidKeyException("only support helios key");
        }
        this.f10120b = z11 ? 1 : 4;
        this.f10127i = interfaceC4610d;
        int iM12520a = C4608b.m12520a(interfaceC4610d.mo12532a());
        this.f10126h = iM12520a;
        this.f10125g = 0;
        String str = this.f10121c;
        if (str == "NoPadding") {
            if (algorithmParameterSpec != null) {
                throw new InvalidAlgorithmParameterException("Parameters not supported");
            }
            this.f10122d = C4612f.m12534a(3, iM12520a, secureRandom);
            this.f10124f = new byte[iM12520a];
            return;
        }
        if (str == "PKCS1Padding") {
            if (algorithmParameterSpec != null) {
                throw new InvalidAlgorithmParameterException("Parameters not supported");
            }
            C4612f c4612fM12534a = C4612f.m12534a(this.f10120b > 2 ? 1 : 2, iM12520a, secureRandom);
            this.f10122d = c4612fM12534a;
            if (z11) {
                this.f10124f = new byte[c4612fM12534a.m12542a()];
                return;
            } else {
                this.f10124f = new byte[iM12520a];
                return;
            }
        }
        int i12 = this.f10120b;
        if (i12 == 3 || i12 == 4) {
            throw new InvalidKeyException("OAEP cannot be used to sign or verify signatures");
        }
        if (algorithmParameterSpec == null) {
            oAEPParameterSpec = new OAEPParameterSpec(this.f10128j, "MGF1", MGF1ParameterSpec.SHA1, PSource.PSpecified.DEFAULT);
        } else {
            if (!(algorithmParameterSpec instanceof OAEPParameterSpec)) {
                throw new InvalidAlgorithmParameterException("Wrong Parameters for OAEP Padding");
            }
            oAEPParameterSpec = (OAEPParameterSpec) algorithmParameterSpec;
        }
        C4612f c4612fM12535a = C4612f.m12535a(4, iM12520a, secureRandom, oAEPParameterSpec);
        this.f10122d = c4612fM12535a;
        if (z11) {
            this.f10124f = new byte[c4612fM12535a.m12542a()];
        } else {
            this.f10124f = new byte[iM12520a];
        }
    }

    /* renamed from: b */
    private void m12528b(byte[] bArr, int i11, int i12) {
        int length;
        if (i12 == 0 || bArr == null) {
            return;
        }
        int i13 = this.f10125g;
        int i14 = i13 + i12;
        byte[] bArr2 = this.f10124f;
        if (i14 > bArr2.length) {
            length = bArr2.length + 1;
        } else {
            System.arraycopy(bArr, i11, bArr2, i13, i12);
            length = this.f10125g + i12;
        }
        this.f10125g = length;
    }

    /* renamed from: a */
    public void m12530a(String str) throws NoSuchPaddingException {
        if (str.equalsIgnoreCase("NoPadding")) {
            this.f10121c = "NoPadding";
            return;
        }
        if (str.equalsIgnoreCase("PKCS1Padding")) {
            this.f10121c = "PKCS1Padding";
            return;
        }
        String lowerCase = str.toLowerCase(Locale.ENGLISH);
        if (lowerCase.equals("oaeppadding")) {
            this.f10121c = "OAEP";
            return;
        }
        if (!lowerCase.startsWith("oaepwith") || !lowerCase.endsWith("andmgf1padding")) {
            throw new NoSuchPaddingException("Padding " + str + " not supported");
        }
        this.f10121c = "OAEP";
        this.f10128j = str.substring(8, str.length() - 14);
        throw new NoSuchPaddingException("MessageDigest not available for " + str);
    }

    /* renamed from: a */
    private byte[] m12527a() throws BadPaddingException, IllegalBlockSizeException {
        int i11 = this.f10125g;
        byte[] bArr = this.f10124f;
        if (i11 > bArr.length) {
            throw new IllegalBlockSizeException("Data must not be longer than " + this.f10124f.length + " bytes");
        }
        try {
            int i12 = this.f10120b;
            if (i12 == 1) {
                return C4608b.m12524a(this.f10122d.m12544a(bArr, 0, i11), this.f10127i);
            }
            if (i12 == 2) {
                throw new UnsupportedOperationException("only verify supported");
            }
            if (i12 == 3) {
                throw new UnsupportedOperationException("only verify supported");
            }
            if (i12 != 4) {
                throw new AssertionError("Internal error");
            }
            return this.f10122d.m12545b(C4608b.m12524a(C4608b.m12523a(bArr, 0, i11), this.f10127i));
        } finally {
            this.f10125g = 0;
        }
    }

    /* renamed from: a */
    public byte[] m12531a(byte[] bArr, int i11, int i12) throws BadPaddingException, IllegalBlockSizeException {
        m12528b(bArr, i11, i12);
        return m12527a();
    }
}
