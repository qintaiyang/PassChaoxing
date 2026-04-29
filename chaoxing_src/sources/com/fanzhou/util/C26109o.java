package com.fanzhou.util;

import android.util.SparseIntArray;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.util.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26109o {

    /* renamed from: a */
    public static final Pattern f100236a = Pattern.compile("((https?|ftp)(:\\/\\/[-_.!~*\\'()a-zA-Z0-9;\\/?:\\@&=+\\$,%#]+))", 2);

    /* renamed from: b */
    public static final Pattern f100237b = Pattern.compile("\\w+:\\/\\/\\w*<:\\/\\/>{0}");

    /* renamed from: a */
    public static boolean m106681a(String email) {
        if (email == null) {
            return false;
        }
        return Pattern.matches("[A-Z0-9a-z._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,4}", email);
    }

    /* renamed from: d */
    public static boolean m106684d(String phone) {
        if (phone == null) {
            return false;
        }
        return Pattern.matches("^(1)\\d{10}$", phone);
    }

    /* renamed from: e */
    public static boolean m106685e(String uriStr) {
        return uriStr != null && f100237b.matcher(uriStr).find();
    }

    /* renamed from: g */
    public static SparseIntArray m106687g(CharSequence str) {
        if (str == null) {
            return null;
        }
        SparseIntArray sparseIntArray = new SparseIntArray();
        Matcher matcher = Pattern.compile("@+[\\w·]+[\\s+,，]*").matcher(str);
        while (matcher.find()) {
            sparseIntArray.put(matcher.start(), matcher.end());
        }
        return sparseIntArray;
    }

    /* renamed from: b */
    public static boolean m106682b(String isbn) {
        if (C26117w.m106867s(isbn)) {
            return false;
        }
        return Pattern.matches("^\\d{1,5}-\\d{1,7}-\\d{1,6}-[\\dXx]$|^\\d{9}[\\dXx]$|^\\d{3}-\\d{1,5}-\\d{1,7}-\\d{1,6}-\\d{1}$|^\\d{13}$", isbn);
    }

    /* renamed from: c */
    public static boolean m106683c(String url) {
        if (C26117w.m106867s(url)) {
            return false;
        }
        return Pattern.compile(".*?(gif|jpeg|png|jpg|bmp|webp)").matcher(url).find();
    }

    /* renamed from: f */
    public static boolean m106686f(String url) {
        if (C26117w.m106867s(url)) {
            return false;
        }
        return f100236a.matcher(url).find();
    }

    /* renamed from: h */
    public static SparseIntArray m106688h(String str) {
        if (C26117w.m106867s(str)) {
            return null;
        }
        SparseIntArray sparseIntArray = new SparseIntArray();
        Matcher matcher = Pattern.compile("@+[\\w·]+[\\s+,，]*").matcher(str);
        while (matcher.find()) {
            sparseIntArray.put(matcher.start(), matcher.end());
        }
        return sparseIntArray;
    }

    /* renamed from: i */
    public static String m106689i(String url) {
        if (C26117w.m106867s(url)) {
            return null;
        }
        Matcher matcher = f100236a.matcher(url);
        if (!matcher.find()) {
            return null;
        }
        return matcher.group();
    }
}
