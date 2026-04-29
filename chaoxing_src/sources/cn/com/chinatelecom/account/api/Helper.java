package cn.com.chinatelecom.account.api;

import android.content.Context;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class Helper {
    public static native String cepahsul(boolean z11);

    public static native String dnepah(Context context, String str, String str2, String str3, long j11, boolean z11, boolean z12, String str4);

    public static native byte[] dnepmret(byte[] bArr, String str);

    public static native byte[] dneulret(byte[] bArr);

    public static native String dnprecobjs(Context context, long j11, String str);

    public static native String dnprecohdjs();

    public static native String eneulret(String str);

    public static native String gscret(Context context, String str);

    public static native String guulam(Context context, String str);

    public static native String sgwret(String str);

    public static native String testEncrypt(String str, String str2);

    static {
        System.loadLibrary("CtaApiLib");
    }
}
