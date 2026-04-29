package a80;

import d80.C32456j;
import d80.C32464r;
import e80.C32752f0;
import e80.C32760j0;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import net.lingala.zip4j.exception.ZipException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a80.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0109c {
    /* renamed from: a */
    public static String m531a(byte[] bArr, boolean z11, Charset charset) {
        if (charset != null) {
            return new String(bArr, charset);
        }
        if (z11) {
            return new String(bArr, C32752f0.f126359w);
        }
        try {
            return new String(bArr, C32752f0.f126358v);
        } catch (UnsupportedEncodingException unused) {
            return new String(bArr);
        }
    }

    /* renamed from: b */
    public static byte[] m532b(String str, Charset charset) {
        return charset == null ? str.getBytes(C32752f0.f126360x) : str.getBytes(charset);
    }

    /* renamed from: d */
    public static C32456j m534d(C32464r c32464r, String str) throws ZipException {
        if (c32464r == null) {
            throw new ZipException("zip model is null, cannot determine file header with exact match for fileName: " + str);
        }
        if (!C32760j0.m133220j(str)) {
            throw new ZipException("file name is null, cannot determine file header with exact match for fileName: " + str);
        }
        if (c32464r.m132256b() == null) {
            throw new ZipException("central directory is null, cannot determine file header with exact match for fileName: " + str);
        }
        if (c32464r.m132256b().m132151b() == null) {
            throw new ZipException("file Headers are null, cannot determine file header with exact match for fileName: " + str);
        }
        if (c32464r.m132256b().m132151b().size() == 0) {
            return null;
        }
        for (C32456j c32456j : c32464r.m132256b().m132151b()) {
            String strM132129j = c32456j.m132129j();
            if (C32760j0.m133220j(strM132129j) && str.equals(strM132129j)) {
                return c32456j;
            }
        }
        return null;
    }

    /* renamed from: e */
    public static List<C32456j> m535e(List<C32456j> list, String str) {
        ArrayList arrayList = new ArrayList();
        for (C32456j c32456j : list) {
            if (c32456j.m132129j().startsWith(str)) {
                arrayList.add(c32456j);
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public static C32456j m533c(C32464r c32464r, String str) throws ZipException {
        C32456j c32456jM534d = m534d(c32464r, str);
        if (c32456jM534d == null) {
            String strReplaceAll = str.replaceAll("\\\\", "/");
            C32456j c32456jM534d2 = m534d(c32464r, strReplaceAll);
            if (c32456jM534d2 == null) {
                return m534d(c32464r, strReplaceAll.replaceAll("/", "\\\\"));
            }
            return c32456jM534d2;
        }
        return c32456jM534d;
    }

    /* renamed from: f */
    public static long m536f(C32464r c32464r) {
        if (c32464r.m132268p()) {
            return c32464r.m132264l().m132222f();
        }
        return c32464r.m132259e().m132168g();
    }

    /* renamed from: g */
    public static long m537g(List<C32456j> list) {
        long jM132134o;
        long j11 = 0;
        for (C32456j c32456j : list) {
            if (c32456j.m132136q() != null && c32456j.m132136q().m132243g() > 0) {
                jM132134o = c32456j.m132136q().m132243g();
            } else {
                jM132134o = c32456j.m132134o();
            }
            j11 += jM132134o;
        }
        return j11;
    }
}
