package com.ksyun.media.player.p328c;

import android.util.Log;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.ksyun.media.player.c.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28258a {

    /* renamed from: a */
    public static final boolean f106541a = true;

    /* renamed from: b */
    public static final boolean f106542b = true;

    /* renamed from: c */
    public static final boolean f106543c = true;

    /* renamed from: d */
    public static final boolean f106544d = true;

    /* renamed from: e */
    public static final boolean f106545e = true;

    /* renamed from: a */
    public static void m113614a(String str, String str2) {
        Log.e(str, str2);
    }

    /* renamed from: b */
    public static void m113618b(String str, String str2) {
        Log.i(str, str2);
    }

    /* renamed from: c */
    public static void m113622c(String str, String str2) {
        Log.w(str, str2);
    }

    /* renamed from: d */
    public static void m113625d(String str, String str2) {
        Log.d(str, str2);
    }

    /* renamed from: e */
    public static void m113628e(String str, String str2) {
        Log.v(str, str2);
    }

    /* renamed from: a */
    public static void m113615a(String str, String str2, Throwable th2) {
        Log.e(str, str2, th2);
    }

    /* renamed from: b */
    public static void m113619b(String str, String str2, Throwable th2) {
        Log.i(str, str2, th2);
    }

    /* renamed from: c */
    public static void m113623c(String str, String str2, Throwable th2) {
        Log.w(str, str2, th2);
    }

    /* renamed from: d */
    public static void m113626d(String str, String str2, Throwable th2) {
        Log.d(str, str2, th2);
    }

    /* renamed from: e */
    public static void m113629e(String str, String str2, Throwable th2) {
        Log.v(str, str2, th2);
    }

    /* renamed from: a */
    public static void m113616a(String str, String str2, Object... objArr) {
        Log.e(str, String.format(Locale.US, str2, objArr));
    }

    /* renamed from: b */
    public static void m113620b(String str, String str2, Object... objArr) {
        Log.i(str, String.format(Locale.US, str2, objArr));
    }

    /* renamed from: c */
    public static void m113624c(String str, String str2, Object... objArr) {
        Log.w(str, String.format(Locale.US, str2, objArr));
    }

    /* renamed from: d */
    public static void m113627d(String str, String str2, Object... objArr) {
        Log.d(str, String.format(Locale.US, str2, objArr));
    }

    /* renamed from: e */
    public static void m113630e(String str, String str2, Object... objArr) {
        Log.v(str, String.format(Locale.US, str2, objArr));
    }

    /* renamed from: a */
    public static void m113617a(Throwable th2) {
        th2.printStackTrace();
    }

    /* renamed from: b */
    public static void m113621b(Throwable th2) {
        Throwable cause = th2.getCause();
        if (cause != null) {
            th2 = cause;
        }
        m113617a(th2);
    }
}
