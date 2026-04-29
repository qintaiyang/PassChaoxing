package com.chaoxing.facedetection.p211rw.util;

import android.content.Context;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.facedetection.rw.util.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6892c {
    /* renamed from: a */
    public static boolean m25358a(int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            return false;
        }
        boolean z11 = true;
        for (int i11 : iArr) {
            z11 = z11 && i11 == 0;
        }
        return z11;
    }

    /* renamed from: b */
    public static boolean m25359b(String[] strArr, String[] strArr2, int[] iArr) {
        if (strArr == null || strArr2 == null || iArr == null || strArr.length != strArr2.length || strArr2.length != iArr.length) {
            return false;
        }
        boolean z11 = true;
        for (int i11 = 0; i11 < strArr.length; i11++) {
            z11 = z11 && Objects.equals(strArr[i11], strArr2[i11]) && iArr[i11] == 0;
        }
        return z11;
    }

    /* renamed from: c */
    public static boolean m25360c(Context context, String... strArr) {
        if (strArr == null || strArr.length <= 0) {
            return false;
        }
        boolean z11 = true;
        for (String str : strArr) {
            z11 = z11 && ContextCompat.checkSelfPermission(context, str) == 0;
        }
        return z11;
    }

    /* renamed from: e */
    public static boolean m25362e(Fragment fragment, String... strArr) {
        if (strArr == null || strArr.length <= 0) {
            return false;
        }
        boolean z11 = false;
        for (String str : strArr) {
            z11 = z11 || fragment.shouldShowRequestPermissionRationale(str);
        }
        return z11;
    }

    /* renamed from: d */
    public static void m25361d(Fragment fragment, int i11, String... strArr) {
        fragment.requestPermissions(strArr, i11);
    }
}
