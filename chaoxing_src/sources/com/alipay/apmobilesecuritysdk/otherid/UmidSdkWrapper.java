package com.alipay.apmobilesecuritysdk.otherid;

import android.content.Context;
import p871q2.C39171a;
import p954t2.C40127d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class UmidSdkWrapper {
    public static final String UMIDTOKEN_FILE_NAME = "xxxwww_v2";
    public static final String UMIDTOKEN_KEY_NAME = "umidtk";
    public static volatile String cachedUmidToken = "";
    public static volatile boolean initUmidFinished;

    public static synchronized String getSecurityToken(Context context) {
        return cachedUmidToken;
    }

    public static String startUmidTaskSync(Context context, int i11) {
        return "";
    }

    public static synchronized void updateLocalUmidToken(Context context, String str) {
        if (C39171a.m159574g(str)) {
            C40127d.m163119a(context, UMIDTOKEN_FILE_NAME, UMIDTOKEN_KEY_NAME, str);
            cachedUmidToken = str;
        }
    }

    public static String compatUmidBug(Context context, String str) {
        if (!C39171a.m159571d(str) && !C39171a.m159572e(str, "000000000000000000000000")) {
            return str;
        }
        String utdid = UtdidWrapper.getUtdid(context);
        if (utdid != null && utdid.contains("?")) {
            utdid = "";
        }
        if (C39171a.m159571d(utdid)) {
            return "";
        }
        return utdid;
    }
}
