package mt;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import p678j9.C35095f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: mt.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37814d {
    /* renamed from: a */
    public static String m155564a(InputStream is2) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(is2));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            try {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        sb2.append(line);
                    }
                } catch (IOException e11) {
                    e11.printStackTrace();
                }
                try {
                    break;
                } catch (IOException e12) {
                }
            } finally {
                try {
                    is2.close();
                } catch (IOException e122) {
                    e122.printStackTrace();
                }
            }
        }
        return sb2.toString();
    }

    /* renamed from: c */
    public static String m155566c(String url) {
        int i11;
        int iIndexOf;
        if (url.startsWith("http://")) {
            i11 = 7;
            iIndexOf = url.indexOf("/", 7);
        } else if (url.startsWith("https://")) {
            i11 = 8;
            iIndexOf = url.indexOf("/", 8);
        } else if (url.startsWith("ftp://")) {
            i11 = 6;
            iIndexOf = url.indexOf("/", 6);
        } else {
            i11 = 0;
            iIndexOf = -1;
        }
        return iIndexOf == -1 ? url.substring(i11) : url.substring(i11, iIndexOf);
    }

    /* renamed from: d */
    public static String m155567d(String url) {
        int iIndexOf = url.startsWith("http://") ? url.indexOf("/", 7) : url.startsWith("https://") ? url.indexOf("/", 8) : url.startsWith("ftp://") ? url.indexOf("/", 6) : -1;
        return iIndexOf == -1 ? url : url.substring(0, iIndexOf);
    }

    /* renamed from: b */
    public static byte[] m155565b(String urlPath) {
        try {
            return C35095f.m139230l(urlPath).m139277n().m139174d();
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: e */
    public static InputStream m155568e(String url) {
        try {
            return C35095f.m139230l(url).m139277n().m139172b();
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: f */
    public static String m155569f(String url) {
        try {
            return C35095f.m139230l(url).m139277n().m139179k();
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }
}
