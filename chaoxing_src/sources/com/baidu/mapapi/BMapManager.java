package com.baidu.mapapi;

import android.content.Context;
import com.baidu.mapsdkplatform.comapi.BMapManagerInternal;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BMapManager {
    public static void destroy() {
        BMapManagerInternal.getInstance().m14787c();
    }

    public static Context getContext() {
        try {
            return BMapManagerInternal.getInstance().m14788d();
        } catch (IllegalStateException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public static void init() {
        try {
            BMapManagerInternal.getInstance().m14789e();
        } catch (IllegalStateException e11) {
            e11.printStackTrace();
        }
    }
}
