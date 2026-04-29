package com.huawei.agconnect;

import android.content.Context;
import com.huawei.agconnect.config.impl.C27204a;

@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AGConnectApp {
    public static AGConnectApp getInstance() {
        return C27204a.m109314a();
    }

    public static AGConnectApp initialize(Context context) {
        return C27204a.m109315a(context);
    }

    public abstract void setApiKey(String str);

    public abstract void setAppId(String str);

    public abstract void setClientId(String str);

    public abstract void setClientSecret(String str);

    public abstract void setCpId(String str);

    public abstract void setCustomAuthProvider(CustomAuthProvider customAuthProvider);

    public abstract void setCustomCredentialsProvider(CustomCredentialsProvider customCredentialsProvider);

    public abstract void setParam(String str, String str2);

    public abstract void setProductId(String str);

    private static AGConnectApp getInstance(String str) {
        return C27204a.m109317a(str);
    }

    private static AGConnectApp initialize(Context context, String str) {
        return C27204a.m109316a(context, str);
    }
}
