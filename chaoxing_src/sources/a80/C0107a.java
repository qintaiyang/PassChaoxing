package a80;

import d80.C32447a;
import d80.C32456j;
import d80.C32457k;
import e80.C32741a;
import e80.C32750e0;
import e80.C32752f0;
import e80.C32756h0;
import e80.C32760j0;
import e80.C32762k0;
import java.nio.charset.Charset;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.headers.HeaderSignature;
import net.lingala.zip4j.model.ZipParameters;
import net.lingala.zip4j.model.enums.AesKeyStrength;
import net.lingala.zip4j.model.enums.CompressionLevel;
import net.lingala.zip4j.model.enums.CompressionMethod;
import net.lingala.zip4j.model.enums.EncryptionMethod;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a80.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0107a {
    /* renamed from: b */
    public final byte[] m501b(boolean z11, ZipParameters zipParameters, Charset charset) {
        byte[] bArr = new byte[2];
        bArr[0] = m504e(z11, zipParameters);
        if (charset != null && !C32752f0.f126359w.equals(charset)) {
            return bArr;
        }
        bArr[1] = C32741a.m133141b(bArr[1], 3);
        return bArr;
    }

    /* renamed from: e */
    public final byte m504e(boolean z11, ZipParameters zipParameters) {
        byte bM133141b = z11 ? C32741a.m133141b((byte) 0, 0) : (byte) 0;
        if (CompressionMethod.DEFLATE.equals(zipParameters.m156084d())) {
            if (CompressionLevel.NORMAL.equals(zipParameters.m156083c())) {
                bM133141b = C32741a.m133142c(C32741a.m133142c(bM133141b, 1), 2);
            } else if (CompressionLevel.MAXIMUM.equals(zipParameters.m156083c())) {
                bM133141b = C32741a.m133142c(C32741a.m133141b(bM133141b, 1), 2);
            } else if (CompressionLevel.FAST.equals(zipParameters.m156083c())) {
                bM133141b = C32741a.m133141b(C32741a.m133142c(bM133141b, 1), 2);
            } else if (CompressionLevel.FASTEST.equals(zipParameters.m156083c()) || CompressionLevel.ULTRA.equals(zipParameters.m156083c())) {
                bM133141b = C32741a.m133141b(C32741a.m133141b(bM133141b, 1), 2);
            }
        }
        return zipParameters.m156101u() ? C32741a.m133141b(bM133141b, 3) : bM133141b;
    }

    /* renamed from: c */
    public final C32447a m502c(ZipParameters zipParameters) throws ZipException {
        C32447a c32447a = new C32447a();
        if (zipParameters.m156082b() != null) {
            c32447a.m132105i(zipParameters.m156082b());
        }
        AesKeyStrength aesKeyStrengthM156081a = zipParameters.m156081a();
        AesKeyStrength aesKeyStrength = AesKeyStrength.KEY_STRENGTH_128;
        if (aesKeyStrengthM156081a == aesKeyStrength) {
            c32447a.m132104h(aesKeyStrength);
        } else {
            AesKeyStrength aesKeyStrengthM156081a2 = zipParameters.m156081a();
            AesKeyStrength aesKeyStrength2 = AesKeyStrength.KEY_STRENGTH_192;
            if (aesKeyStrengthM156081a2 == aesKeyStrength2) {
                c32447a.m132104h(aesKeyStrength2);
            } else {
                AesKeyStrength aesKeyStrengthM156081a3 = zipParameters.m156081a();
                AesKeyStrength aesKeyStrength3 = AesKeyStrength.KEY_STRENGTH_256;
                if (aesKeyStrengthM156081a3 != aesKeyStrength3) {
                    throw new ZipException("invalid AES key strength");
                }
                c32447a.m132104h(aesKeyStrength3);
            }
        }
        c32447a.m132106j(zipParameters.m156084d());
        return c32447a;
    }

    /* renamed from: d */
    public C32456j m503d(ZipParameters zipParameters, boolean z11, int i11, Charset charset, C32756h0 c32756h0) throws ZipException {
        C32456j c32456j = new C32456j();
        c32456j.m132250b(HeaderSignature.CENTRAL_DIRECTORY);
        c32456j.m132201b0(C32762k0.m133226a(zipParameters, c32756h0));
        c32456j.m132120L(C32762k0.m133227b(zipParameters).getCode());
        if (zipParameters.m156095o() && zipParameters.m156086f() == EncryptionMethod.AES) {
            c32456j.m132143x(CompressionMethod.AES_INTERNAL_ONLY);
            c32456j.m132141v(m502c(zipParameters));
            c32456j.m132113E(c32456j.m132128i() + 11);
        } else {
            c32456j.m132143x(zipParameters.m156084d());
        }
        if (zipParameters.m156095o()) {
            if (zipParameters.m156086f() == null || zipParameters.m156086f() == EncryptionMethod.NONE) {
                throw new ZipException("Encryption method has to be set when encryptFiles flag is set in zip parameters");
            }
            c32456j.m132110B(true);
            c32456j.m132111C(zipParameters.m156086f());
        }
        String strM506g = m506g(zipParameters.m156091k());
        c32456j.m132114F(strM506g);
        c32456j.m132115G(m500a(strM506g, charset));
        if (!z11) {
            i11 = 0;
        }
        c32456j.m132195V(i11);
        c32456j.m132118J(C32760j0.m133218h(zipParameters.m156092l()));
        boolean zM133151A = C32750e0.m133151A(strM506g);
        c32456j.m132109A(zM133151A);
        c32456j.m132196W(C32750e0.m133165i(zM133151A));
        if (zipParameters.m156101u() && zipParameters.m156088h() == -1) {
            c32456j.m132119K(0L);
        } else {
            c32456j.m132119K(zipParameters.m156088h());
        }
        if (zipParameters.m156095o() && zipParameters.m156086f() == EncryptionMethod.ZIP_STANDARD) {
            c32456j.m132144y(zipParameters.m156087g());
        }
        c32456j.m132117I(m501b(c32456j.m132139t(), zipParameters, charset));
        c32456j.m132145z(zipParameters.m156101u());
        c32456j.m132197X(zipParameters.m156090j());
        return c32456j;
    }

    /* renamed from: f */
    public C32457k m505f(C32456j c32456j) {
        C32457k c32457k = new C32457k();
        c32457k.m132250b(HeaderSignature.LOCAL_FILE_HEADER);
        c32457k.m132120L(c32456j.m132135p());
        c32457k.m132143x(c32456j.m132124e());
        c32457k.m132118J(c32456j.m132132m());
        c32457k.m132119K(c32456j.m132134o());
        c32457k.m132115G(c32456j.m132130k());
        c32457k.m132114F(c32456j.m132129j());
        c32457k.m132110B(c32456j.m132139t());
        c32457k.m132111C(c32456j.m132126g());
        c32457k.m132141v(c32456j.m132122c());
        c32457k.m132144y(c32456j.m132125f());
        c32457k.m132142w(c32456j.m132123d());
        c32457k.m132117I((byte[]) c32456j.m132131l().clone());
        c32457k.m132145z(c32456j.m132137r());
        c32457k.m132113E(c32456j.m132128i());
        return c32457k;
    }

    /* renamed from: a */
    public final int m500a(String str, Charset charset) {
        return C0109c.m532b(str, charset).length;
    }

    /* renamed from: g */
    public final String m506g(String str) throws ZipException {
        if (C32760j0.m133220j(str)) {
            return str;
        }
        throw new ZipException("fileNameInZip is null or empty");
    }
}
