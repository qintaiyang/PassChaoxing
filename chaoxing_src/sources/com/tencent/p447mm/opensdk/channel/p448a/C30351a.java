package com.tencent.p447mm.opensdk.channel.p448a;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.p447mm.opensdk.constants.Build;
import com.tencent.p447mm.opensdk.constants.ConstantsAPI;
import com.tencent.p447mm.opensdk.utils.C30373d;
import com.tencent.p447mm.opensdk.utils.Log;

/* renamed from: com.tencent.mm.opensdk.channel.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30351a {

    /* renamed from: com.tencent.mm.opensdk.channel.a.a$a */
    public static class a {

        /* renamed from: a */
        public String f115565a;
        public String action;

        /* renamed from: b */
        public long f115566b;
        public Bundle bundle;
        public String content;
    }

    /* renamed from: a */
    public static boolean m122963a(Context context, a aVar) {
        String str;
        String str2;
        if (context == null) {
            str2 = "send fail, invalid argument";
        } else {
            if (!C30373d.m122991b(aVar.action)) {
                if (C30373d.m122991b(aVar.f115565a)) {
                    str = null;
                } else {
                    str = aVar.f115565a + ".permission.MM_MESSAGE";
                }
                Intent intent = new Intent(aVar.action);
                Bundle bundle = aVar.bundle;
                if (bundle != null) {
                    intent.putExtras(bundle);
                }
                String packageName = context.getPackageName();
                intent.putExtra(ConstantsAPI.SDK_VERSION, Build.SDK_INT);
                intent.putExtra(ConstantsAPI.APP_PACKAGE, packageName);
                intent.putExtra(ConstantsAPI.CONTENT, aVar.content);
                intent.putExtra(ConstantsAPI.APP_SUPORT_CONTENT_TYPE, aVar.f115566b);
                intent.putExtra(ConstantsAPI.CHECK_SUM, C30352b.m122964a(aVar.content, Build.SDK_INT, packageName));
                context.sendBroadcast(intent, str);
                Log.m122978d("MicroMsg.SDK.MMessage", "send mm message, intent=" + intent + ", perm=" + str);
                return true;
            }
            str2 = "send fail, action is null";
        }
        Log.m122979e("MicroMsg.SDK.MMessage", str2);
        return false;
    }
}
