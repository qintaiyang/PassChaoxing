package com.bun.miitmdid.provider.xiaodu;

import android.content.Context;
import androidx.annotation.Keep;

@Keep
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class IdentifierManager {
    public static native String getAAID(Context context);

    @Keep
    private static native String getNaAAID(Context context);

    @Keep
    private static native String getNaOAID(Context context);

    @Keep
    private static native String getNaVAID(Context context);

    public static native String getOAID(Context context);

    public static native String getVAID(Context context);

    public static native boolean isLimited(Context context);

    @Keep
    private static native boolean isNaLimited(Context context);

    @Keep
    private static native boolean isNaSupported(Context context);

    public static native boolean isSupported(Context context);

    static {
        try {
            System.loadLibrary("xiaodu-identifier");
        } catch (Throwable unused) {
        }
    }
}
