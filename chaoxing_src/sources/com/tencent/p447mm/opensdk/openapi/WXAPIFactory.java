package com.tencent.p447mm.opensdk.openapi;

import android.content.Context;
import com.tencent.p447mm.opensdk.utils.Log;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class WXAPIFactory {
    private static final String TAG = "MicroMsg.PaySdk.WXFactory";

    public static IWXAPI createWXAPI(Context context, String str) {
        return createWXAPI(context, str, true);
    }

    public static IWXAPI createWXAPI(Context context, String str, boolean z11) {
        Log.m122978d(TAG, "createWXAPI, appId = " + str + ", checkSignature = " + z11);
        return createWXAPI(context, str, z11, 2);
    }

    private WXAPIFactory() {
        throw new RuntimeException(getClass().getSimpleName() + " should not be instantiated");
    }

    public static IWXAPI createWXAPI(Context context, String str, boolean z11, int i11) {
        Log.m122978d(TAG, "createWXAPI, appId = " + str + ", checkSignature = " + z11 + ", launchMode = " + i11);
        return new WXApiImplV10(context, str, z11, i11);
    }
}
