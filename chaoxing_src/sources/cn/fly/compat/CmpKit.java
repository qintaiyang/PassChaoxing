package cn.fly.compat;

import android.content.Context;
import android.content.Intent;
import cn.fly.mcl.FlyMCL;
import cn.fly.mcl.p082b.C3405a;
import cn.fly.mgs.p084a.C3425g;
import cn.fly.tools.proguard.EverythingKeeper;

@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class CmpKit implements EverythingKeeper {
    public static void addELPMessageListener(FlyMCL.ELPMessageListener eLPMessageListener) {
        C3405a.m7042a(eLPMessageListener);
    }

    public static void dealPulledIntent(Context context, Intent intent, boolean z11) {
        C3425g.m7255a(context, intent, z11);
    }

    public static void initMCLink(Context context, String str, String str2) {
        C3405a.m7041a(context, str, str2);
    }
}
