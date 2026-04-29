package com.meizu.p338d0;

import android.content.Context;
import android.content.res.AssetManager;
import com.meizu.cloud.pushinternal.DebugLogger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.d0.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28918d {

    /* renamed from: b */
    private static C28918d f108807b;

    /* renamed from: a */
    private AssetManager f108808a;

    /* renamed from: a */
    public int m115601a(Context context, String str, String str2) {
        DebugLogger.m115485i("ResourceReader", "Get resource type " + str2 + " " + str);
        return context.getResources().getIdentifier(str, str2, context.getApplicationInfo().packageName);
    }

    /* renamed from: a */
    public static C28918d m115599a(Context context) {
        if (f108807b == null) {
            f108807b = new C28918d(context);
        }
        return f108807b;
    }

    private C28918d(Context context) {
        m115600b(context);
    }

    /* renamed from: b */
    private void m115600b(Context context) {
        this.f108808a = context.getAssets();
    }
}
