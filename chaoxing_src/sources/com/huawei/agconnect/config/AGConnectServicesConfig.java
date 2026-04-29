package com.huawei.agconnect.config;

import android.content.Context;
import com.huawei.agconnect.AGCRoutePolicy;
import com.huawei.agconnect.AGConnectOptions;
import com.huawei.agconnect.config.impl.C27206c;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AGConnectServicesConfig implements AGConnectOptions {
    private static final Map<String, AGConnectServicesConfig> INSTANCES = new HashMap();
    private static final Object INSTANCES_LOCK = new Object();

    public static AGConnectServicesConfig fromContext(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return fromContext(context, context.getPackageName());
    }

    public abstract void overlayWith(LazyInputStream lazyInputStream);

    public abstract void overlayWith(InputStream inputStream);

    public abstract void setParam(String str, String str2);

    public abstract void setRoutePolicy(AGCRoutePolicy aGCRoutePolicy);

    public static AGConnectServicesConfig fromContext(Context context, String str) {
        AGConnectServicesConfig c27206c;
        synchronized (INSTANCES_LOCK) {
            try {
                Map<String, AGConnectServicesConfig> map = INSTANCES;
                c27206c = map.get(str);
                if (c27206c == null) {
                    c27206c = new C27206c(context, str);
                    map.put(str, c27206c);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c27206c;
    }
}
