package com.chaoxing.reader.util;

import android.content.Context;
import android.content.SharedPreferences;
import com.chaoxing.reader.CReader;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: com.chaoxing.reader.util.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23898w {

    /* renamed from: a */
    public static final String f89746a = "creader_sync_";

    /* renamed from: b */
    public static final String f89747b = "sync_dash_";

    /* renamed from: c */
    public static final String f89748c = "sync_mark_";

    /* renamed from: d */
    public static final String f89749d = "sync_note_";

    /* renamed from: e */
    public static final String f89750e = "creader_user_guide_";

    /* renamed from: f */
    public static final String f89751f = "creader_guide_";

    /* renamed from: g */
    public static final int f89752g = 0;

    /* renamed from: a */
    public static void m97265a(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f89746a + CReader.get().getUserPuid(), 0);
        if (sharedPreferences.edit() != null) {
            sharedPreferences.edit().clear().apply();
        }
        SharedPreferences sharedPreferences2 = context.getApplicationContext().getSharedPreferences(f89750e + CReader.get().getUserPuid(), 0);
        if (sharedPreferences2.edit() != null) {
            sharedPreferences2.edit().clear().apply();
        }
    }

    /* renamed from: b */
    public static void m97266b(Context context, String bookId) {
        if (C23896u.m97245e(context)) {
            return;
        }
        C23896u.m97243c(context, m97267c(context));
        C23896u.m97250j(context, bookId, m97268d(context, bookId));
        C23896u.m97251k(context, bookId, m97269e(context, bookId));
        C23896u.m97252l(context, bookId, m97270f(context, bookId));
        C23896u.m97249i(context);
        m97265a(context);
    }

    /* renamed from: c */
    public static int m97267c(Context context) {
        return context.getApplicationContext().getSharedPreferences(f89750e + CReader.get().getUserPuid(), 0).getInt(f89751f + CReader.get().getUserPuid(), 0);
    }

    /* renamed from: d */
    public static long m97268d(Context context, String bookId) {
        return context.getApplicationContext().getSharedPreferences(f89746a + CReader.get().getUserPuid(), 0).getLong("sync_dash_" + CReader.get().getUserPuid() + "_" + bookId, 0L);
    }

    /* renamed from: e */
    public static long m97269e(Context context, String bookId) {
        return context.getApplicationContext().getSharedPreferences(f89746a + CReader.get().getUserPuid(), 0).getLong("sync_mark_" + CReader.get().getUserPuid() + "_" + bookId, 0L);
    }

    /* renamed from: f */
    public static long m97270f(Context context, String bookId) {
        return context.getApplicationContext().getSharedPreferences(f89746a + CReader.get().getUserPuid(), 0).getLong("sync_note_" + CReader.get().getUserPuid() + "_" + bookId, 0L);
    }
}
