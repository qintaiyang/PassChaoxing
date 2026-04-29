package com.fanzhou.util;

import android.annotation.TargetApi;
import android.content.ClipData;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import com.xiaomi.mipush.sdk.Constants;
import io.noties.markwon.ext.latex.C34207e;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URL;
import java.net.URLEncoder;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p540e9.C32778a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.util.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26117w {
    /* renamed from: x */
    public static int m106872x(String source, int codePointOffset) {
        try {
            return source.offsetByCodePoints(0, codePointOffset);
        } catch (Exception unused) {
            return source.length();
        }
    }

    /* renamed from: y */
    public static int m106873y(String numberText) {
        try {
            if (m106865q(numberText)) {
                return 0;
            }
            return Integer.parseInt(numberText.trim());
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    /* renamed from: B */
    public static String m106846B(String str) {
        if (str == null) {
            return null;
        }
        return str.trim();
    }

    /* renamed from: d */
    public static boolean m106852d(String str0, String str1) {
        return str0 == null ? str0 == str1 : str0.equals(str1);
    }

    /* renamed from: e */
    public static boolean m106853e(String str0, String str1) {
        return str0 == null ? str0 == str1 : str0.equalsIgnoreCase(str1);
    }

    /* renamed from: j */
    public static String m106858j(Context context, Uri uri, String selection, String[] selectionArgs) throws Throwable {
        Throwable th2;
        Cursor cursor = null;
        try {
            Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_data"}, selection, selectionArgs, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                        cursorQuery.close();
                        return string;
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    cursor = cursorQuery;
                    if (cursor == null) {
                        throw th2;
                    }
                    cursor.close();
                    throw th2;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return null;
        } catch (Throwable th4) {
            th2 = th4;
        }
    }

    /* renamed from: q */
    public static boolean m106865q(String str) {
        return str == null || str.trim().length() == 0;
    }

    /* renamed from: r */
    public static boolean m106866r(Uri uri) {
        return "com.android.providers.downloads.documents".equals(uri.getAuthority());
    }

    /* renamed from: s */
    public static boolean m106867s(String str) {
        return str == null || str.length() == 0;
    }

    /* renamed from: t */
    public static boolean m106868t(Uri uri) {
        return "com.android.externalstorage.documents".equals(uri.getAuthority());
    }

    /* renamed from: u */
    public static boolean m106869u(Uri uri) {
        return "com.google.android.apps.photos.content".equals(uri.getAuthority());
    }

    /* renamed from: v */
    public static boolean m106870v(Uri uri) {
        return "com.android.providers.media.documents".equals(uri.getAuthority());
    }

    /* renamed from: A */
    public static String m106845A(String src, String s11) {
        int iLastIndexOf;
        if (m106867s(src) || (iLastIndexOf = src.lastIndexOf(s11)) == -1) {
            return null;
        }
        return src.substring(iLastIndexOf, src.length() - 1);
    }

    /* renamed from: C */
    public static String m106847C(String str) {
        if (!m106867s(str) && str.getBytes().length != str.length()) {
            try {
                return URLEncoder.encode(str, "UTF-8");
            } catch (UnsupportedEncodingException e11) {
                throw new RuntimeException("UnsupportedEncodingException occurred. ", e11);
            }
        }
        return str;
    }

    /* renamed from: D */
    public static String m106848D(String str, String defultReturn) {
        if (!m106867s(str) && str.getBytes().length != str.length()) {
            try {
                return URLEncoder.encode(str, "UTF-8");
            } catch (UnsupportedEncodingException unused) {
                return defultReturn;
            }
        }
        return str;
    }

    /* renamed from: a */
    public static String m106849a(String str) {
        if (m106867s(str)) {
            return str;
        }
        char cCharAt = str.charAt(0);
        if (Character.isLetter(cCharAt) && !Character.isUpperCase(cCharAt)) {
            StringBuilder sb2 = new StringBuilder(str.length());
            sb2.append(Character.toUpperCase(cCharAt));
            sb2.append(str.substring(1));
            return sb2.toString();
        }
        return str;
    }

    /* renamed from: b */
    public static void m106850b(Context context, String text) {
        C32778a.m133243c(context).m133251i(ClipData.newPlainText(null, text));
    }

    /* renamed from: c */
    public static String m106851c(String urlStr) {
        if (m106865q(urlStr)) {
            return null;
        }
        try {
            URL url = new URL(urlStr);
            return new URI(url.getProtocol(), url.getUserInfo(), url.getHost(), url.getPort(), url.getPath(), url.getQuery(), url.getRef()).toURL().toString();
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: f */
    public static boolean m106854f(String str0, String str1) {
        if (m106867s(str0) && m106867s(str1)) {
            return true;
        }
        return m106852d(str0, str1);
    }

    /* renamed from: g */
    public static boolean m106855g(String str0, String str1) {
        if (!m106867s(str0) && !m106867s(str1)) {
            return m106852d(str0, str1);
        }
        return false;
    }

    /* renamed from: h */
    public static void m106856h(String text, String str, List<Integer> indexList) {
        int iIndexOf;
        if (!m106867s(text) && !m106867s(str)) {
            int length = 0;
            while (length < text.length() + str.length() && (iIndexOf = text.indexOf(str, length)) != -1) {
                indexList.add(Integer.valueOf(iIndexOf));
                length = iIndexOf + str.length();
            }
        }
    }

    /* renamed from: i */
    public static String m106857i(String s11) {
        if (m106867s(s11)) {
            return s11;
        }
        char[] charArray = s11.toCharArray();
        for (int i11 = 0; i11 < charArray.length; i11++) {
            char c11 = charArray[i11];
            if (c11 == 12288) {
                charArray[i11] = C34207e.f129636e;
            } else if (c11 >= 65281 && c11 <= 65374) {
                charArray[i11] = (char) (c11 - 65248);
            } else {
                charArray[i11] = c11;
            }
        }
        return new String(charArray);
    }

    /* renamed from: k */
    public static String m106859k(String href) {
        if (m106867s(href)) {
            return "";
        }
        Matcher matcher = Pattern.compile(".*<[\\s]*a[\\s]*.*>(.+?)<[\\s]*/a[\\s]*>.*", 2).matcher(href);
        if (matcher.matches()) {
            return matcher.group(1);
        }
        return href;
    }

    @TargetApi(19)
    /* renamed from: l */
    public static String m106860l(final Context context, final Uri uri) {
        Uri uri2 = null;
        if (DocumentsContract.isDocumentUri(context, uri)) {
            if (m106868t(uri)) {
                String[] strArrSplit = DocumentsContract.getDocumentId(uri).split(Constants.COLON_SEPARATOR);
                if ("primary".equalsIgnoreCase(strArrSplit[0])) {
                    return Environment.getExternalStorageDirectory() + "/" + strArrSplit[1];
                }
            } else {
                if (m106866r(uri)) {
                    return m106858j(context, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(DocumentsContract.getDocumentId(uri)).longValue()), null, null);
                }
                if (m106870v(uri)) {
                    String[] strArrSplit2 = DocumentsContract.getDocumentId(uri).split(Constants.COLON_SEPARATOR);
                    String str = strArrSplit2[0];
                    if ("image".equals(str)) {
                        uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                    } else if ("video".equals(str)) {
                        uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                    } else if ("audio".equals(str)) {
                        uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                    }
                    return m106858j(context, uri2, "_id=?", new String[]{strArrSplit2[1]});
                }
            }
        } else {
            if ("content".equalsIgnoreCase(uri.getScheme())) {
                if (m106869u(uri)) {
                    return uri.getLastPathSegment();
                }
                return m106858j(context, uri, null, null);
            }
            if ("file".equalsIgnoreCase(uri.getScheme())) {
                return uri.getPath();
            }
        }
        return null;
    }

    /* renamed from: m */
    public static String m106861m(String s11) {
        if (m106867s(s11)) {
            return s11;
        }
        char[] charArray = s11.toCharArray();
        for (int i11 = 0; i11 < charArray.length; i11++) {
            char c11 = charArray[i11];
            if (c11 == ' ') {
                charArray[i11] = 12288;
            } else if (c11 >= '!' && c11 <= '~') {
                charArray[i11] = (char) (c11 + 65248);
            } else {
                charArray[i11] = c11;
            }
        }
        return new String(charArray);
    }

    /* renamed from: n */
    public static SpannableString m106862n(SpannableString src, String regex, int foregroundColor) {
        try {
            if (!m106865q(regex)) {
                Matcher matcher = Pattern.compile(regex.trim()).matcher(src);
                while (matcher.find()) {
                    src.setSpan(new ForegroundColorSpan(foregroundColor), matcher.start(), matcher.end(), 33);
                }
            }
            return src;
        } catch (Exception e11) {
            e11.printStackTrace();
            return src;
        }
    }

    /* renamed from: o */
    public static SpannableStringBuilder m106863o(SpannableStringBuilder src, String regex, int foregroundColor) {
        if (!m106865q(regex)) {
            Matcher matcher = Pattern.compile(regex.trim()).matcher(src);
            while (matcher.find()) {
                src.setSpan(new ForegroundColorSpan(foregroundColor), matcher.start(), matcher.end(), 33);
            }
        }
        return src;
    }

    /* renamed from: p */
    public static String m106864p(String source) {
        if (m106867s(source)) {
            return source;
        }
        return source.replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("&amp;", "&").replaceAll("&quot;", "\"");
    }

    /* renamed from: w */
    public static boolean m106871w(String url) {
        if (!m106865q(url)) {
            String lowerCase = url.toLowerCase();
            if (lowerCase.startsWith("http://") || lowerCase.startsWith("https://")) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* renamed from: z */
    public static String m106874z(String source, int start, int end) {
        try {
            return source.substring(m106872x(source, start), m106872x(source, end));
        } catch (Exception unused) {
            return "";
        }
    }
}
