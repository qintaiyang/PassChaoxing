package com.chaoxing.xingyun.apm.instrumentation;

import okhttp3.OkHttpClient;
import su.C40094c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class XingYunOkHttp3Instrumentation {
    public static OkHttpClient builderBuild(OkHttpClient.Builder builder) {
        return C40094c.m162992a(builder);
    }

    public static OkHttpClient newOkHttp3(OkHttpClient client) {
        return C40094c.m162996e(client);
    }
}
