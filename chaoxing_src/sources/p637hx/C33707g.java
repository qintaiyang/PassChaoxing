package p637hx;

import com.google.zxing.common.CharacterSetECI;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: hx.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33707g {

    /* renamed from: c */
    public static final List<CharsetEncoder> f129029c = new ArrayList();

    /* renamed from: d */
    public static final /* synthetic */ boolean f129030d = false;

    /* renamed from: a */
    public final CharsetEncoder[] f129031a;

    /* renamed from: b */
    public final int f129032b;

    static {
        String[] strArr = {"IBM437", "ISO-8859-2", "ISO-8859-3", "ISO-8859-4", "ISO-8859-5", "ISO-8859-6", "ISO-8859-7", "ISO-8859-8", "ISO-8859-9", "ISO-8859-10", "ISO-8859-11", "ISO-8859-13", "ISO-8859-14", "ISO-8859-15", "ISO-8859-16", "windows-1250", "windows-1251", "windows-1252", "windows-1256", "Shift_JIS"};
        for (int i11 = 0; i11 < 20; i11++) {
            String str = strArr[i11];
            if (CharacterSetECI.getCharacterSetECIByName(str) != null) {
                try {
                    f129029c.add(Charset.forName(str).newEncoder());
                } catch (UnsupportedCharsetException unused) {
                }
            }
        }
    }

    /* renamed from: a */
    public boolean m136508a(char c11, int i11) {
        return this.f129031a[i11].canEncode("" + c11);
    }

    /* renamed from: b */
    public byte[] m136509b(char c11, int i11) {
        return ("" + c11).getBytes(this.f129031a[i11].charset());
    }

    /* renamed from: c */
    public byte[] m136510c(String str, int i11) {
        return str.getBytes(this.f129031a[i11].charset());
    }

    /* renamed from: d */
    public Charset m136511d(int i11) {
        return this.f129031a[i11].charset();
    }

    /* renamed from: e */
    public String m136512e(int i11) {
        return this.f129031a[i11].charset().name();
    }

    /* renamed from: f */
    public int m136513f(int i11) {
        return CharacterSetECI.getCharacterSetECI(this.f129031a[i11].charset()).getValue();
    }

    /* renamed from: g */
    public int m136514g() {
        return this.f129032b;
    }

    /* renamed from: h */
    public int m136515h() {
        return this.f129031a.length;
    }

    public C33707g(String str, Charset charset, int i11) {
        boolean z11;
        boolean z12;
        ArrayList<CharsetEncoder> arrayList = new ArrayList();
        arrayList.add(StandardCharsets.ISO_8859_1.newEncoder());
        int i12 = 0;
        if (charset != null && charset.name().startsWith("UTF")) {
            z11 = true;
        } else {
            z11 = false;
        }
        for (int i13 = 0; i13 < str.length(); i13++) {
            for (CharsetEncoder charsetEncoder : arrayList) {
                char cCharAt = str.charAt(i13);
                if (cCharAt == i11 || charsetEncoder.canEncode(cCharAt)) {
                    z12 = true;
                    break;
                }
            }
            z12 = false;
            if (!z12) {
                Iterator<CharsetEncoder> it = f129029c.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    CharsetEncoder next = it.next();
                    if (next.canEncode(str.charAt(i13))) {
                        arrayList.add(next);
                        z12 = true;
                        break;
                    }
                }
            }
            if (!z12) {
                z11 = true;
            }
        }
        if (arrayList.size() == 1 && !z11) {
            this.f129031a = new CharsetEncoder[]{(CharsetEncoder) arrayList.get(0)};
        } else {
            this.f129031a = new CharsetEncoder[arrayList.size() + 2];
            Iterator it2 = arrayList.iterator();
            int i14 = 0;
            while (it2.hasNext()) {
                this.f129031a[i14] = (CharsetEncoder) it2.next();
                i14++;
            }
            this.f129031a[i14] = StandardCharsets.UTF_8.newEncoder();
            this.f129031a[i14 + 1] = StandardCharsets.UTF_16BE.newEncoder();
        }
        if (charset != null) {
            while (true) {
                CharsetEncoder[] charsetEncoderArr = this.f129031a;
                if (i12 >= charsetEncoderArr.length) {
                    break;
                }
                if (charsetEncoderArr[i12] != null && charset.name().equals(this.f129031a[i12].charset().name())) {
                    break;
                } else {
                    i12++;
                }
            }
        } else {
            i12 = -1;
        }
        this.f129032b = i12;
    }
}
