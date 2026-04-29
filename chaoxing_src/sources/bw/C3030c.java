package bw;

import android.net.Uri;
import com.alibaba.android.arouter.utils.C3734b;
import com.fanzhou.util.C26104j;
import com.fanzhou.util.C26117w;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: bw.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C3030c {

    /* renamed from: a */
    public static C3029b f3322a = C3029b.m4691j();

    /* renamed from: d */
    public static String m4695d(String url) {
        String path;
        int iIndexOf;
        String str = "";
        if (C26117w.m106865q(url)) {
            return null;
        }
        String strM106851c = C26117w.m106851c(url);
        if (C26117w.m106865q(strM106851c)) {
            return null;
        }
        File fileM4686e = f3322a.m4686e("images");
        try {
            path = Uri.parse(strM106851c).getPath();
            iIndexOf = path.indexOf(46);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        String strSubstring = iIndexOf != -1 ? path.substring(iIndexOf + 1) : "";
        if (strSubstring.length() != 0) {
            str = C3734b.f7400h + strSubstring;
        }
        return new File(fileM4686e, C26104j.m106658d(strM106851c) + str).toString();
    }

    /* renamed from: f */
    public static String m4697f(String url) {
        String path;
        int iIndexOf;
        String str = "";
        if (C26117w.m106865q(url)) {
            return null;
        }
        File fileM4686e = f3322a.m4686e("images");
        try {
            path = Uri.parse(url).getPath();
            iIndexOf = path.indexOf(46);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        String strSubstring = iIndexOf != -1 ? path.substring(iIndexOf + 1) : "";
        if (strSubstring.length() != 0) {
            str = C3734b.f7400h + strSubstring;
        }
        return new File(fileM4686e, C26104j.m106658d(url) + str).toString();
    }

    /* renamed from: a */
    public static String m4692a(String url) {
        if (C26117w.m106865q(url)) {
            return null;
        }
        return new File(f3322a.m4686e("files"), "file_" + C26104j.m106658d(url)).toString();
    }

    /* renamed from: b */
    public static String m4693b(String id2) {
        if (C26117w.m106865q(id2)) {
            return null;
        }
        return new File(f3322a.m4686e("icon"), id2).toString();
    }

    /* renamed from: c */
    public static String m4694c(String url) {
        if (C26117w.m106865q(url)) {
            return null;
        }
        return new File(f3322a.m4686e("icon"), C26104j.m106658d(url)).toString();
    }

    /* renamed from: e */
    public static String m4696e(String id2) {
        if (C26117w.m106865q(id2)) {
            return null;
        }
        return new File(f3322a.m4686e("images"), id2).toString();
    }

    /* renamed from: g */
    public static String m4698g(String url, String prefix) {
        if (C26117w.m106865q(url)) {
            return null;
        }
        File fileM4686e = f3322a.m4686e("images");
        if (C26117w.m106865q(prefix)) {
            prefix = "";
        }
        return new File(fileM4686e, prefix + C26104j.m106658d(url)).toString();
    }

    /* renamed from: h */
    public static String m4699h(String ssid) {
        if (C26117w.m106867s(ssid)) {
            return null;
        }
        return new File(f3322a.m4686e(C3029b.f3316k), "cover_" + ssid).toString();
    }

    /* renamed from: i */
    public static String m4700i(String url) {
        if (C26117w.m106865q(url)) {
            return null;
        }
        return new File(f3322a.m4686e("images"), "img_o_" + C26104j.m106658d(url)).toString();
    }

    /* renamed from: j */
    public static String m4701j(String dxid) {
        if (C26117w.m106865q(dxid)) {
            return null;
        }
        return new File(f3322a.m4686e(C3029b.f3317l), "resource_" + dxid).toString();
    }

    /* renamed from: k */
    public static String m4702k(String siteId) {
        if (C26117w.m106865q(siteId)) {
            return null;
        }
        return new File(f3322a.m4686e(C3029b.f3318m), siteId).toString();
    }

    /* renamed from: l */
    public static String m4703l(String url) {
        if (C26117w.m106865q(url)) {
            return null;
        }
        return new File(f3322a.m4686e(C3029b.f3314i), "video_" + C26104j.m106658d(url)).toString();
    }

    /* renamed from: m */
    public static String m4704m(String url) {
        if (C26117w.m106865q(url)) {
            return null;
        }
        return new File(f3322a.m4686e("voice"), "voice_" + C26104j.m106658d(url)).toString();
    }

    /* renamed from: n */
    public static String m4705n(String url) {
        if (C26117w.m106865q(url)) {
            return null;
        }
        return new File(f3322a.m4686e("images"), "img_vr_" + C26104j.m106658d(url)).toString();
    }

    /* renamed from: o */
    public static String m4706o(String url) {
        if (C26117w.m106865q(url)) {
            return null;
        }
        return new File(f3322a.m4686e(C3029b.f3313h), "cache_" + C26104j.m106658d(url)).toString();
    }
}
