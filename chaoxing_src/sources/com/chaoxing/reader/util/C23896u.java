package com.chaoxing.reader.util;

import android.content.Context;
import android.content.SharedPreferences;
import com.chaoxing.reader.CReader;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.util.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23896u {

    /* renamed from: a */
    public static final String f89706a = "sp_reader";

    /* renamed from: b */
    public static final String f89707b = "sync_dash_";

    /* renamed from: c */
    public static final String f89708c = "sync_mark_";

    /* renamed from: d */
    public static final String f89709d = "sync_note_";

    /* renamed from: e */
    public static final String f89710e = "user_guide_";

    /* renamed from: f */
    public static final String f89711f = "data_transfer_complete_";

    /* renamed from: g */
    public static final int f89712g = 1;

    /* renamed from: h */
    public static final int f89713h = 0;

    /* renamed from: b */
    public static void m97242b(Context context) {
        SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences(f89706a, 0).edit();
        if (editorEdit != null) {
            editorEdit.putInt(f89710e + CReader.get().getUserPuid(), 1).apply();
        }
    }

    /* renamed from: c */
    public static void m97243c(Context context, int value) {
        SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences(f89706a, 0).edit();
        if (editorEdit != null) {
            editorEdit.putInt(f89710e + CReader.get().getUserPuid(), value).apply();
        }
    }

    /* renamed from: d */
    public static int m97244d(Context context) {
        return context.getApplicationContext().getSharedPreferences(f89706a, 0).getInt(f89710e + CReader.get().getUserPuid(), 0);
    }

    /* renamed from: e */
    public static boolean m97245e(Context context) {
        return context.getApplicationContext().getSharedPreferences(f89706a, 0).getBoolean(f89711f + CReader.get().getUserPuid(), false);
    }

    /* renamed from: f */
    public static long m97246f(Context context, String bookId) {
        return context.getApplicationContext().getSharedPreferences(f89706a, 0).getLong("sync_dash_" + CReader.get().getUserPuid() + "_" + bookId, 0L);
    }

    /* renamed from: g */
    public static long m97247g(Context context, String bookId) {
        return context.getApplicationContext().getSharedPreferences(f89706a, 0).getLong("sync_mark_" + CReader.get().getUserPuid() + "_" + bookId, 0L);
    }

    /* renamed from: h */
    public static long m97248h(Context context, String bookId) {
        return context.getApplicationContext().getSharedPreferences(f89706a, 0).getLong("sync_note_" + CReader.get().getUserPuid() + "_" + bookId, 0L);
    }

    /* renamed from: i */
    public static void m97249i(Context context) {
        SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences(f89706a, 0).edit();
        if (editorEdit != null) {
            editorEdit.putBoolean(f89711f + CReader.get().getUserPuid(), true).apply();
        }
    }

    /* renamed from: j */
    public static void m97250j(Context context, String bookId, long lastValue) {
        SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences(f89706a, 0).edit();
        if (editorEdit != null) {
            editorEdit.putLong("sync_dash_" + CReader.get().getUserPuid() + "_" + bookId, lastValue).apply();
        }
    }

    /* renamed from: k */
    public static void m97251k(Context context, String bookId, long lastValue) {
        SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences(f89706a, 0).edit();
        if (editorEdit != null) {
            editorEdit.putLong("sync_mark_" + CReader.get().getUserPuid() + "_" + bookId, lastValue).apply();
        }
    }

    /* renamed from: l */
    public static void m97252l(Context context, String bookId, long lastValue) {
        SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences(f89706a, 0).edit();
        if (editorEdit != null) {
            editorEdit.putLong("sync_note_" + CReader.get().getUserPuid() + "_" + bookId, lastValue).apply();
        }
    }

    /* renamed from: a */
    public void m97253a(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f89706a, 0);
        if (sharedPreferences.edit() != null) {
            sharedPreferences.edit().clear().apply();
        }
    }
}
