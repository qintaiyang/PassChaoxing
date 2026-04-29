package com.iflytek.cloud.resource;

import android.text.TextUtils;
import java.util.Locale;
import l90.C37417a;
import l90.C37418b;
import l90.C37419c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class Resource {
    public static final int TAG_ERROR_CODE = 0;
    public static final int TAG_ERROR_UNKNOWN = 1;
    public static final int TEXT_AGAIN = 9;
    public static final int TEXT_CANCEL = 4;
    public static final int TEXT_DETAIL = 3;
    public static final int TEXT_HELP_LINK = 1;
    public static final int TEXT_HELP_RECO = 13;
    public static final int TEXT_HELP_SMS = 12;
    public static final int TEXT_KNOW = 2;
    public static final int TEXT_MORE = 7;
    public static final int TEXT_PLAYBACK = 10;
    public static final int TEXT_POWER_LINK = 0;
    public static final int TEXT_RETRIEVE = 11;
    public static final int TEXT_RETRY = 8;
    public static final int TEXT_SET = 6;
    public static final int TEXT_STOP = 5;
    public static final int TITLE_AUDIO_PLAYING = 6;
    public static final int TITLE_AUDIO_REQUEST = 4;
    public static final int TITLE_CONNECTING = 1;
    public static final int TITLE_DATA_UPLOAD = 7;
    public static final int TITLE_ERROR = 5;
    public static final int TITLE_HELP = 0;
    public static final int TITLE_RECOGNIZE_WAITING = 3;
    public static final int TITLE_RECORDING = 2;

    /* renamed from: a */
    private static Locale f106078a = Locale.CHINA;

    public static String getErrorDescription(int i11) {
        String[] strArr = C37418b.f138107c;
        if (f106078a.equals(Locale.US)) {
            strArr = C37417a.f138103c;
        } else if (f106078a.equals(Locale.TRADITIONAL_CHINESE)) {
            strArr = C37419c.f138111c;
        }
        return (i11 <= 0 || i11 >= strArr.length) ? getErrorTag(1) : strArr[i11];
    }

    public static String getErrorTag(int i11) {
        String[] strArr = C37418b.f138108d;
        if (f106078a.equals(Locale.US)) {
            strArr = C37417a.f138104d;
        } else if (f106078a.equals(Locale.TRADITIONAL_CHINESE)) {
            strArr = C37419c.f138112d;
        }
        return (i11 < 0 || i11 >= strArr.length) ? "" : strArr[i11];
    }

    public static String getLanguage() {
        return f106078a.toString();
    }

    public static String getText(int i11) {
        String[] strArr = C37418b.f138105a;
        if (f106078a.equals(Locale.US)) {
            strArr = C37417a.f138101a;
        } else if (f106078a.equals(Locale.TRADITIONAL_CHINESE)) {
            strArr = C37419c.f138109a;
        }
        return (i11 < 0 || i11 >= strArr.length) ? "" : strArr[i11];
    }

    public static String getTitle(int i11) {
        String[] strArr = C37418b.f138106b;
        if (f106078a.equals(Locale.US)) {
            strArr = C37417a.f138102b;
        } else if (f106078a.equals(Locale.TRADITIONAL_CHINESE)) {
            strArr = C37419c.f138110b;
        }
        return (i11 < 0 || i11 >= strArr.length) ? "" : strArr[i11];
    }

    public static boolean matchLanguage(String str) {
        String strTrim = str != null ? str.trim() : "";
        if (f106078a.toString().equalsIgnoreCase(strTrim)) {
            return true;
        }
        return m113311a(strTrim) && m113311a(f106078a.toString());
    }

    public static void setErrorDescription(int i11, String str) {
        String[] strArr = C37418b.f138107c;
        if (f106078a.equals(Locale.US)) {
            strArr = C37417a.f138103c;
        } else if (f106078a.equals(Locale.TRADITIONAL_CHINESE)) {
            strArr = C37419c.f138111c;
        }
        if (i11 <= 0 || i11 >= strArr.length) {
            return;
        }
        strArr[i11] = str;
    }

    public static void setText(int i11, String str) {
        String[] strArr = C37418b.f138105a;
        if (f106078a.equals(Locale.US)) {
            strArr = C37417a.f138101a;
        } else if (f106078a.equals(Locale.TRADITIONAL_CHINESE)) {
            strArr = C37419c.f138109a;
        }
        if (i11 < 0 || i11 >= strArr.length) {
            return;
        }
        strArr[i11] = str;
    }

    public static void setTitle(int i11, String str) {
        String[] strArr = C37418b.f138106b;
        if (f106078a.equals(Locale.US)) {
            strArr = C37417a.f138102b;
        } else if (f106078a.equals(Locale.TRADITIONAL_CHINESE)) {
            strArr = C37419c.f138110b;
        }
        if (i11 < 0 || i11 >= strArr.length) {
            return;
        }
        strArr[i11] = str;
    }

    public static void setUILanguage(Locale locale) {
        if (locale == null) {
            return;
        }
        if (locale.equals(Locale.US) || locale.equals(Locale.CHINA) || locale.equals(Locale.TRADITIONAL_CHINESE)) {
            f106078a = locale;
        }
    }

    private Resource() {
    }

    /* renamed from: a */
    private static boolean m113311a(String str) {
        if (TextUtils.isEmpty(str) || Locale.CHINA.toString().equalsIgnoreCase(str) || Locale.CHINESE.toString().equalsIgnoreCase(str)) {
            return true;
        }
        return false;
    }
}
