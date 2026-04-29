package com.tencent.p447mm.opensdk.diffdev;

import com.tencent.p447mm.opensdk.diffdev.p449a.C30354a;
import com.tencent.p447mm.opensdk.utils.Log;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class DiffDevOAuthFactory {
    public static final int MAX_SUPPORTED_VERSION = 1;
    private static final String TAG = "MicroMsg.SDK.DiffDevOAuthFactory";
    public static final int VERSION_1 = 1;
    private static IDiffDevOAuth v1Instance;

    public static IDiffDevOAuth getDiffDevOAuth() {
        return getDiffDevOAuth(1);
    }

    public static IDiffDevOAuth getDiffDevOAuth(int i11) {
        Log.m122981v(TAG, "getDiffDevOAuth, version = ".concat(String.valueOf(i11)));
        if (i11 > 1) {
            Log.m122979e(TAG, "getDiffDevOAuth fail, unsupported version = ".concat(String.valueOf(i11)));
            return null;
        }
        if (i11 != 1) {
            return null;
        }
        if (v1Instance == null) {
            v1Instance = new C30354a();
        }
        return v1Instance;
    }

    private DiffDevOAuthFactory() {
    }
}
