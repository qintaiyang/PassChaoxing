package com.fanzhou.util;

import bw.C3030c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p047bk.C2986a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.util.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26095a0 {

    /* renamed from: a */
    public static List<String> f100194a;

    static {
        ArrayList arrayList = new ArrayList();
        f100194a = arrayList;
        arrayList.add(C2986a.f3178d + "apis/activity/getNewestNote2?");
    }

    /* renamed from: a */
    public static String m106564a(String url) {
        return C3030c.m4706o(m106568e(m106568e(url, "_time"), "inf_enc"));
    }

    /* renamed from: d */
    public static boolean m106567d(String url) {
        Iterator<String> it = f100194a.iterator();
        while (it.hasNext()) {
            if (url.startsWith(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public static String m106568e(String url, String parm) {
        int iIndexOf = url.indexOf(parm + "=");
        if (iIndexOf < 0) {
            return url;
        }
        int iIndexOf2 = url.indexOf("&", iIndexOf);
        return url.substring(0, iIndexOf) + (iIndexOf2 > 0 ? url.substring(iIndexOf2 + 1) : "");
    }

    /* renamed from: b */
    public static String m106565b(String filePath) {
        try {
            return C26099e.m106611i(filePath);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: c */
    public static String m106566c(String url) {
        if (!m106567d(url)) {
            return null;
        }
        return m106565b(m106564a(url));
    }

    /* renamed from: f */
    public static void m106569f(String filePath, String result) {
        try {
            C26099e.m106613k(filePath, result);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: g */
    public static void m106570g(String url, String result) {
        if (!C26117w.m106867s(result) && m106567d(url)) {
            m106569f(m106564a(url), result);
        }
    }
}
