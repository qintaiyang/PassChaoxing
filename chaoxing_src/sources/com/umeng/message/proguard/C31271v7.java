package com.umeng.message.proguard;

import com.umeng.ccg.ConfigUpdateListener;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.v7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31271v7 implements ConfigUpdateListener {
    @Override // com.umeng.ccg.ConfigUpdateListener
    public final void onConfigUpdate(JSONObject jSONObject) {
        C31087f c31087f = C31087f.f119887e;
        c31087f.getClass();
        AbstractC31173m8.m126781b(new RunnableC31076e(c31087f, jSONObject, "update"));
    }
}
