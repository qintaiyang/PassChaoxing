package com.chaoxing.mobile.settings;

import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.settings.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C22007t {

    /* renamed from: a */
    public static int f81273a = 0;

    /* renamed from: b */
    public static int f81274b = 6;

    /* renamed from: c */
    public static final int f81275c = 0;

    /* renamed from: d */
    public static final int f81276d = 1;

    /* renamed from: e */
    public static final int f81277e = 2;

    /* renamed from: f */
    public static final int f81278f = 3;

    /* renamed from: g */
    public static final int f81279g = 4;

    /* renamed from: h */
    public static final int f81280h = 5;

    /* renamed from: i */
    public static final int f81281i = 6;

    /* renamed from: j */
    public static final int[] f81282j = {0, 1, 2, 3, 4, 5, 6};

    /* renamed from: k */
    public static final int[] f81283k = {C8207R.color.blue_style, C8207R.color.green_style, C8207R.color.yellow_style, C8207R.color.red_style, C8207R.color.purple_style, C8207R.color.pink_style, C25727R.color.gray_style};

    /* renamed from: l */
    public static final String f81284l = C22007t.class.getSimpleName();

    /* renamed from: a */
    public static int m87811a() {
        int i11 = f81273a;
        int[] iArr = f81283k;
        if (i11 < iArr.length && i11 >= 0) {
            return iArr[i11];
        }
        C6335d.m22919d().mo22907e(f81284l, "MY_STYLE out of index! current style is:" + f81273a);
        return iArr[f81274b];
    }

    /* renamed from: b */
    public static int m87812b(int style) {
        return f81283k[style];
    }

    /* renamed from: c */
    public static int m87813c() {
        return f81282j.length;
    }
}
