package com.huawei.agconnect.config.impl;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.agconnect.AGConnectApp;
import com.huawei.agconnect.AGConnectInstance;
import com.huawei.agconnect.CustomAuthProvider;
import com.huawei.agconnect.CustomCredentialsProvider;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.agconnect.core.p303a.C27220b;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.huawei.agconnect.config.impl.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27204a extends AGConnectApp {

    /* renamed from: a */
    private static final Map<String, AGConnectApp> f102388a = new HashMap();

    /* renamed from: b */
    private static final Object f102389b = new Object();

    /* renamed from: c */
    private static String f102390c;

    /* renamed from: d */
    private AGConnectServicesConfig f102391d;

    /* renamed from: a */
    public static AGConnectApp m109314a() {
        return m109317a(f102390c);
    }

    /* renamed from: a */
    public static AGConnectApp m109315a(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        String packageName = context.getPackageName();
        f102390c = packageName;
        return m109316a(context, packageName);
    }

    @Override // com.huawei.agconnect.AGConnectApp
    public void setApiKey(String str) {
        this.f102391d.setParam("/client/api_key", str);
    }

    @Override // com.huawei.agconnect.AGConnectApp
    public void setAppId(String str) {
        this.f102391d.setParam("/client/app_id", str);
    }

    @Override // com.huawei.agconnect.AGConnectApp
    public void setClientId(String str) {
        this.f102391d.setParam("/client/client_id", str);
    }

    @Override // com.huawei.agconnect.AGConnectApp
    public void setClientSecret(String str) {
        this.f102391d.setParam("/client/client_secret", str);
    }

    @Override // com.huawei.agconnect.AGConnectApp
    public void setCpId(String str) {
        this.f102391d.setParam("/client/cp_id", str);
    }

    @Override // com.huawei.agconnect.AGConnectApp
    public void setProductId(String str) {
        this.f102391d.setParam("/client/product_id", str);
    }

    private C27204a(Context context, String str) {
        this.f102391d = AGConnectServicesConfig.fromContext(context, str);
    }

    /* renamed from: a */
    public static AGConnectApp m109316a(Context context, String str) {
        AGConnectApp aGConnectApp;
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("packageName can not be empty");
        }
        synchronized (f102389b) {
            try {
                Map<String, AGConnectApp> map = f102388a;
                aGConnectApp = map.get(str);
                if (aGConnectApp == null) {
                    map.put(str, new C27204a(context, str));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return aGConnectApp;
    }

    @Override // com.huawei.agconnect.AGConnectApp
    public void setCustomAuthProvider(CustomAuthProvider customAuthProvider) {
        ((C27220b) AGConnectInstance.getInstance()).m109365a(customAuthProvider);
    }

    @Override // com.huawei.agconnect.AGConnectApp
    public void setCustomCredentialsProvider(CustomCredentialsProvider customCredentialsProvider) {
        ((C27220b) AGConnectInstance.getInstance()).m109366a(customCredentialsProvider);
    }

    @Override // com.huawei.agconnect.AGConnectApp
    public void setParam(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            this.f102391d.setParam(str, str2);
            return;
        }
        throw new IllegalArgumentException("path can not be empty");
    }

    /* renamed from: a */
    public static AGConnectApp m109317a(String str) {
        AGConnectApp aGConnectApp;
        synchronized (f102389b) {
            try {
                aGConnectApp = f102388a.get(str);
                if (aGConnectApp == null) {
                    throw new IllegalStateException("you should call AGConnectApp.initialize first");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return aGConnectApp;
    }
}
