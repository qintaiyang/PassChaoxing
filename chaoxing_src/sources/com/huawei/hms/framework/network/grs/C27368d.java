package com.huawei.hms.framework.network.grs;

import android.content.Context;
import com.huawei.hms.framework.common.Logger;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.framework.network.grs.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27368d {

    /* renamed from: a */
    private static final Map<String, C27367c> f103069a = new ConcurrentHashMap(16);

    /* renamed from: b */
    private static final Object f103070b = new Object();

    /* renamed from: a */
    public static C27367c m109933a(GrsBaseInfo grsBaseInfo, Context context) {
        C27367c c27367c;
        String str;
        synchronized (f103070b) {
            try {
                int iUniqueCode = grsBaseInfo.uniqueCode();
                Map<String, C27367c> map = f103069a;
                c27367c = map.get(context.getPackageName() + iUniqueCode);
                if (c27367c == null) {
                    Logger.m109878i("GrsClientManager", "grsClientImpl == null, and new GrsClientImpl");
                    c27367c = new C27367c(context, grsBaseInfo);
                    str = context.getPackageName() + iUniqueCode;
                } else if (!c27367c.m109931a((Object) new C27367c(grsBaseInfo))) {
                    Logger.m109878i("GrsClientManager", "The app_name, ser_country, reg_country and issue_country is equal, but other not.");
                    c27367c = new C27367c(context, grsBaseInfo);
                    str = context.getPackageName() + iUniqueCode;
                }
                map.put(str, c27367c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c27367c;
    }
}
