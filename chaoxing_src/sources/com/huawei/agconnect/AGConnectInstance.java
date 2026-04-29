package com.huawei.agconnect;

import android.content.Context;
import android.util.Log;
import com.huawei.agconnect.core.p303a.C27220b;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AGConnectInstance {
    public static AGConnectInstance getInstance() {
        return C27220b.m109356a();
    }

    public static void initialize(Context context) {
        Log.i("AGConnectInstance", "AGConnectInstance#initialize");
        C27220b.m109360a(context);
    }

    public abstract Context getContext();

    public abstract String getIdentifier();

    public abstract AGConnectOptions getOptions();

    public abstract <T> T getService(Class<? super T> cls);

    public static AGConnectInstance getInstance(String str) {
        return C27220b.m109359a(str);
    }

    public static void initialize(Context context, AGConnectOptionsBuilder aGConnectOptionsBuilder) {
        Log.i("AGConnectInstance", "AGConnectInstance#initialize with options");
        C27220b.m109362a(context, aGConnectOptionsBuilder);
    }

    public static AGConnectInstance buildInstance(AGConnectOptions aGConnectOptions) {
        return C27220b.m109357a(aGConnectOptions);
    }
}
