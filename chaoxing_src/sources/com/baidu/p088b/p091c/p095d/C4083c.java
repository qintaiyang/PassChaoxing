package com.baidu.p088b.p091c.p095d;

import androidx.activity.C0069s;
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
public final class C4083c {

    /* renamed from: a */
    private static final byte[] f8392a = new byte[0];

    /* renamed from: b */
    private int f8393b;

    /* renamed from: d */
    private C4086f f8395d;

    /* renamed from: f */
    private byte[] f8397f;

    /* renamed from: g */
    private int f8398g;

    /* renamed from: h */
    private int f8399h;

    /* renamed from: i */
    private InterfaceC4084d f8400i;

    /* renamed from: e */
    private OAEPParameterSpec f8396e = null;

    /* renamed from: j */
    private String f8401j = "SHA-1";

    /* renamed from: c */
    private String f8394c = "PKCS1Padding";

    /* renamed from: a */
    public void m9248a(int i9, InterfaceC4084d interfaceC4084d, SecureRandom secureRandom) throws InvalidKeyException {
        try {
            m9245a(i9, interfaceC4084d, secureRandom, null);
        } catch (InvalidAlgorithmParameterException e10) {
            InvalidKeyException invalidKeyException = new InvalidKeyException("Wrong parameters");
            invalidKeyException.initCause(e10);
            throw invalidKeyException;
        }
    }

    /* renamed from: a */
    private void m9245a(int i9, InterfaceC4084d interfaceC4084d, SecureRandom secureRandom, AlgorithmParameterSpec algorithmParameterSpec) throws InvalidKeyException, InvalidAlgorithmParameterException {
        boolean z9;
        OAEPParameterSpec oAEPParameterSpec;
        if (i9 == 1) {
            z9 = true;
        } else {
            if (i9 != 2) {
                if (i9 != 3) {
                    if (i9 != 4) {
                        throw new InvalidKeyException("Unknown mode: " + i9);
                    }
                }
                z9 = true;
            }
            z9 = false;
        }
        if (!C0069s.m32a(interfaceC4084d)) {
            throw new InvalidKeyException("only support helios key");
        }
        this.f8393b = z9 ? 1 : 4;
        this.f8400i = interfaceC4084d;
        int iM9239a = C4082b.m9239a(interfaceC4084d.mo9251a());
        this.f8399h = iM9239a;
        this.f8398g = 0;
        String str = this.f8394c;
        if (str == "NoPadding") {
            if (algorithmParameterSpec != null) {
                throw new InvalidAlgorithmParameterException("Parameters not supported");
            }
            this.f8395d = C4086f.m9253a(3, iM9239a, secureRandom);
            this.f8397f = new byte[iM9239a];
            return;
        }
        if (str == "PKCS1Padding") {
            if (algorithmParameterSpec != null) {
                throw new InvalidAlgorithmParameterException("Parameters not supported");
            }
            C4086f c4086fM9253a = C4086f.m9253a(this.f8393b > 2 ? 1 : 2, iM9239a, secureRandom);
            this.f8395d = c4086fM9253a;
            if (z9) {
                this.f8397f = new byte[c4086fM9253a.m9261a()];
                return;
            } else {
                this.f8397f = new byte[iM9239a];
                return;
            }
        }
        int i10 = this.f8393b;
        if (i10 == 3 || i10 == 4) {
            throw new InvalidKeyException("OAEP cannot be used to sign or verify signatures");
        }
        if (algorithmParameterSpec == null) {
            oAEPParameterSpec = new OAEPParameterSpec(this.f8401j, "MGF1", MGF1ParameterSpec.SHA1, PSource.PSpecified.DEFAULT);
        } else {
            if (!(algorithmParameterSpec instanceof OAEPParameterSpec)) {
                throw new InvalidAlgorithmParameterException("Wrong Parameters for OAEP Padding");
            }
            oAEPParameterSpec = (OAEPParameterSpec) algorithmParameterSpec;
        }
        C4086f c4086fM9254a = C4086f.m9254a(4, iM9239a, secureRandom, oAEPParameterSpec);
        this.f8395d = c4086fM9254a;
        if (z9) {
            this.f8397f = new byte[c4086fM9254a.m9261a()];
        } else {
            this.f8397f = new byte[iM9239a];
        }
    }

    /* renamed from: b */
    private void m9247b(byte[] bArr, int i9, int i10) {
        int length;
        if (i10 == 0 || bArr == null) {
            return;
        }
        int i11 = this.f8398g;
        int i12 = i11 + i10;
        byte[] bArr2 = this.f8397f;
        if (i12 > bArr2.length) {
            length = bArr2.length + 1;
        } else {
            System.arraycopy(bArr, i9, bArr2, i11, i10);
            length = this.f8398g + i10;
        }
        this.f8398g = length;
    }

    /* renamed from: a */
    public void m9249a(String str) throws NoSuchPaddingException {
        if (str.equalsIgnoreCase("NoPadding")) {
            this.f8394c = "NoPadding";
            return;
        }
        if (str.equalsIgnoreCase("PKCS1Padding")) {
            this.f8394c = "PKCS1Padding";
            return;
        }
        String lowerCase = str.toLowerCase(Locale.ENGLISH);
        if (lowerCase.equals("oaeppadding")) {
            this.f8394c = "OAEP";
            return;
        }
        if (!lowerCase.startsWith("oaepwith") || !lowerCase.endsWith("andmgf1padding")) {
            throw new NoSuchPaddingException("Padding " + str + " not supported");
        }
        this.f8394c = "OAEP";
        this.f8401j = str.substring(8, str.length() - 14);
        throw new NoSuchPaddingException("MessageDigest not available for " + str);
    }

    /* renamed from: a */
    private byte[] m9246a() throws BadPaddingException, IllegalBlockSizeException {
        int i9 = this.f8398g;
        byte[] bArr = this.f8397f;
        if (i9 > bArr.length) {
            throw new IllegalBlockSizeException("Data must not be longer than " + this.f8397f.length + " bytes");
        }
        try {
            int i10 = this.f8393b;
            if (i10 == 1) {
                return C4082b.m9243a(this.f8395d.m9263a(bArr, 0, i9), this.f8400i);
            }
            if (i10 == 2) {
                throw new UnsupportedOperationException("only verify supported");
            }
            if (i10 == 3) {
                throw new UnsupportedOperationException("only verify supported");
            }
            if (i10 != 4) {
                throw new AssertionError("Internal error");
            }
            return this.f8395d.m9264b(C4082b.m9243a(C4082b.m9242a(bArr, 0, i9), this.f8400i));
        } finally {
            this.f8398g = 0;
        }
    }

    /* renamed from: a */
    public byte[] m9250a(byte[] bArr, int i9, int i10) throws BadPaddingException, IllegalBlockSizeException {
        m9247b(bArr, i9, i10);
        return m9246a();
    }
}
