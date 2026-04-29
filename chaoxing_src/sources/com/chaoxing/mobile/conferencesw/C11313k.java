package com.chaoxing.mobile.conferencesw;

import io.agora.rtc2.RtcEngine;
import io.agora.rtc2.video.BeautyOptions;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.conferencesw.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11313k {

    /* renamed from: A */
    public static final int f38341A = 5;

    /* renamed from: B */
    public static final int f38342B = 7;

    /* renamed from: C */
    public static final int f38343C = 8;

    /* renamed from: a */
    public static final String f38344a;

    /* renamed from: b */
    public static final String f38345b = "channel";

    /* renamed from: c */
    public static final String f38346c = "uid";

    /* renamed from: d */
    public static final String f38347d = "width";

    /* renamed from: e */
    public static final String f38348e = "height";

    /* renamed from: f */
    public static final String f38349f = "frame_rate";

    /* renamed from: g */
    public static final String f38350g = "bit_rate";

    /* renamed from: h */
    public static final String f38351h = "orientation_mode";

    /* renamed from: i */
    public static final String f38352i = "app_id";

    /* renamed from: j */
    public static final String f38353j = "access_token";

    /* renamed from: k */
    public static final String f38354k = "/assets/qt.mp3";

    /* renamed from: l */
    public static boolean f38355l = false;

    /* renamed from: m */
    public static boolean f38356m = false;

    /* renamed from: n */
    public static boolean f38357n = false;

    /* renamed from: o */
    public static final int f38358o = 1;

    /* renamed from: p */
    public static final float f38359p = 0.7f;

    /* renamed from: q */
    public static final float f38360q = 0.5f;

    /* renamed from: r */
    public static final float f38361r = 0.1f;

    /* renamed from: s */
    public static final float f38362s = 0.3f;

    /* renamed from: t */
    public static final BeautyOptions f38363t;

    /* renamed from: u */
    public static final float f38364u = 1.0f;

    /* renamed from: v */
    public static final float f38365v = 1.0f;

    /* renamed from: w */
    public static final float f38366w = 1.0f;

    /* renamed from: x */
    public static final int f38367x = 1;

    /* renamed from: y */
    public static final int f38368y = 2;

    /* renamed from: z */
    public static final int f38369z = 3;

    static {
        String sdkVersion;
        try {
            sdkVersion = RtcEngine.getSdkVersion();
        } catch (Throwable unused) {
            sdkVersion = "undefined";
        }
        f38344a = sdkVersion;
        f38355l = true;
        f38356m = true;
        f38357n = true;
        f38363t = new BeautyOptions(1, 0.7f, 0.5f, 0.1f, 0.3f);
    }
}
