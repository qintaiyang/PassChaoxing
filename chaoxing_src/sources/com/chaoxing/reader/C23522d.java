package com.chaoxing.reader;

import android.content.Context;
import java.io.File;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23522d {
    /* renamed from: a */
    public static final File m94840a(Context context) {
        return new File(C39258a.m159704f(context).getDirectory(), "epub");
    }

    /* renamed from: b */
    public static final File m94841b(Context context) {
        return new File(m94840a(context), "font");
    }

    /* renamed from: c */
    public static final File m94842c(Context context, String bookId) {
        return new File(m94840a(context), "parse" + File.separator + bookId);
    }

    /* renamed from: d */
    public static final File m94843d(Context context) {
        return new File(C39258a.m159704f(context).getDirectory(), "pdzx");
    }

    /* renamed from: e */
    public static final File m94844e(Context context) {
        return new File(m94843d(context), "unzip");
    }
}
