package com.iflytek.cloud.msc.util.log;

import android.util.Log;
import com.iflytek.msc.MSC;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class DebugLog {

    /* renamed from: a */
    private static String f106049a = "MscSpeechLog";

    /* renamed from: b */
    private static z895z f106050b = z895z.normal;

    /* renamed from: c */
    private static boolean f106051c = true;

    /* renamed from: d */
    private static boolean f106052d = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum z895z {
        all,
        detail,
        normal,
        low,
        none
    }

    public static void LogD(String str, String str2) {
        if (m113302a()) {
            Log.d(str, str2);
        }
    }

    public static void LogE(String str) {
        LogE(f106049a, str);
    }

    public static void LogI(String str, String str2) {
        if (m113304c()) {
            Log.i(str, str2);
        }
    }

    public static void LogS(String str) {
        LogS(f106049a, str);
    }

    public static void LogW(String str, String str2) {
        if (m113303b()) {
            Log.w(str, str2);
        }
    }

    public static void LogE(String str, String str2) {
        if (m113303b()) {
            Log.e(str, str2);
        }
    }

    public static void LogS(String str, String str2) {
        if (m113305d()) {
            Log.d(str, str2);
        }
    }

    /* renamed from: d */
    private static boolean m113305d() {
        return f106052d && getShowLog();
    }

    public static z895z getLogLevel() {
        return f106050b;
    }

    public static boolean getShowLog() {
        return f106051c;
    }

    public static void setLogLevel(z895z z895zVar) {
        f106050b = z895zVar;
        updateJniLogStatus();
    }

    public static void setShowLog(boolean z11) {
        f106051c = z11;
        updateJniLogStatus();
    }

    public static void setTag(String str) {
        f106049a = str;
    }

    public static void LogD(String str) {
        LogD(f106049a, str);
    }

    public static void LogI(String str) {
        LogI(f106049a, str);
    }

    public static void LogW(String str) {
        LogW(f106049a, str);
    }

    /* renamed from: a */
    private static boolean m113302a() {
        if (getShowLog() && getLogLevel().ordinal() <= z895z.normal.ordinal()) {
            return true;
        }
        return false;
    }

    /* renamed from: b */
    private static boolean m113303b() {
        if (getShowLog() && z895z.none != getLogLevel()) {
            return true;
        }
        return false;
    }

    /* renamed from: c */
    private static boolean m113304c() {
        if (getShowLog() && getLogLevel().ordinal() <= z895z.detail.ordinal()) {
            return true;
        }
        return false;
    }

    public static void updateJniLogStatus() {
        boolean z11;
        try {
            if (MSC.isLoaded()) {
                if (getShowLog() && m113302a()) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                MSC.DebugLog(z11);
                MSC.SetLogLevel(f106050b.ordinal());
            }
        } catch (Throwable th2) {
            LogD("updateJniLogStatus exception: " + th2.getLocalizedMessage());
        }
    }

    public static void LogE(Throwable th2) {
        if (!m113303b() || th2 == null) {
            return;
        }
        th2.printStackTrace();
    }

    public static void LogS(Throwable th2) {
        if (m113305d()) {
            th2.printStackTrace();
        }
    }
}
