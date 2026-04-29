package com.chaoxing.mobile.downloadcenter.download;

import android.content.Context;
import com.chaoxing.android.file.FileDirectory;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.downloadcenter.download.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12046d {
    /* renamed from: c */
    public static FileDirectory m46428c(Context context) {
        return C39258a.m159705g(context, C39258a.f142641e, new String[0]).createDirectory("subscript");
    }

    /* renamed from: d */
    public static FileDirectory m46429d(Context context) {
        return C39258a.m159707i(context, "subscript", new String[0]);
    }

    /* renamed from: a */
    public static FileDirectory m46426a(Context context) {
        return m46428c(context).createDirectory("chapter");
    }

    /* renamed from: b */
    public static FileDirectory m46427b(Context context) {
        return m46429d(context).createDirectory("chapter");
    }
}
