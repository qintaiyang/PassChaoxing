package p637hx;

import com.google.zxing.FormatException;
import com.google.zxing.common.CharacterSetECI;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: hx.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33709i {

    /* renamed from: a */
    public StringBuilder f129033a;

    /* renamed from: b */
    public StringBuilder f129034b;

    /* renamed from: c */
    public Charset f129035c;

    public C33709i() {
        this.f129035c = StandardCharsets.ISO_8859_1;
        this.f129033a = new StringBuilder();
    }

    /* renamed from: a */
    public void m136519a(byte b11) {
        this.f129033a.append((char) (b11 & 255));
    }

    /* renamed from: b */
    public void m136520b(char c11) {
        this.f129033a.append((char) (c11 & 255));
    }

    /* renamed from: d */
    public void m136522d(String str) {
        this.f129033a.append(str);
    }

    /* renamed from: g */
    public final void m136525g() {
        Charset charset = this.f129035c;
        Charset charset2 = StandardCharsets.ISO_8859_1;
        if (charset.equals(charset2)) {
            if (this.f129033a.length() > 0) {
                StringBuilder sb2 = this.f129034b;
                if (sb2 == null) {
                    this.f129034b = this.f129033a;
                    this.f129033a = new StringBuilder();
                    return;
                } else {
                    sb2.append((CharSequence) this.f129033a);
                    this.f129033a = new StringBuilder();
                    return;
                }
            }
            return;
        }
        if (this.f129033a.length() > 0) {
            byte[] bytes = this.f129033a.toString().getBytes(charset2);
            this.f129033a = new StringBuilder();
            StringBuilder sb3 = this.f129034b;
            if (sb3 == null) {
                this.f129034b = new StringBuilder(new String(bytes, this.f129035c));
            } else {
                sb3.append(new String(bytes, this.f129035c));
            }
        }
    }

    /* renamed from: h */
    public boolean m136526h() {
        if (this.f129033a.length() != 0) {
            return false;
        }
        StringBuilder sb2 = this.f129034b;
        return sb2 == null || sb2.length() == 0;
    }

    /* renamed from: c */
    public void m136521c(int i11) {
        m136522d(String.valueOf(i11));
    }

    /* renamed from: e */
    public void m136523e(StringBuilder sb2) {
        m136525g();
        this.f129034b.append((CharSequence) sb2);
    }

    /* renamed from: f */
    public void m136524f(int i11) throws FormatException {
        m136525g();
        CharacterSetECI characterSetECIByValue = CharacterSetECI.getCharacterSetECIByValue(i11);
        if (characterSetECIByValue != null) {
            this.f129035c = characterSetECIByValue.getCharset();
            return;
        }
        throw FormatException.getFormatInstance();
    }

    /* renamed from: i */
    public int m136527i() {
        return toString().length();
    }

    public String toString() {
        m136525g();
        StringBuilder sb2 = this.f129034b;
        if (sb2 == null) {
            return "";
        }
        return sb2.toString();
    }

    public C33709i(int i11) {
        this.f129035c = StandardCharsets.ISO_8859_1;
        this.f129033a = new StringBuilder(i11);
    }
}
