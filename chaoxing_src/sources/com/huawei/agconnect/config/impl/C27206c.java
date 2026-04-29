package com.huawei.agconnect.config.impl;

import android.content.Context;
import android.util.Log;
import com.huawei.agconnect.AGCRoutePolicy;
import com.huawei.agconnect.JsonProcessingFactory;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.agconnect.config.ConfigReader;
import com.huawei.agconnect.config.LazyInputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.huawei.agconnect.config.impl.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27206c extends AGConnectServicesConfig {

    /* renamed from: a */
    private final Context f102401a;

    /* renamed from: b */
    private final String f102402b;

    /* renamed from: c */
    private LazyInputStream f102403c;

    /* renamed from: d */
    private volatile ConfigReader f102404d;

    /* renamed from: e */
    private final Object f102405e = new Object();

    /* renamed from: f */
    private AGCRoutePolicy f102406f = AGCRoutePolicy.UNKNOWN;

    /* renamed from: g */
    private final Map<String, String> f102407g = new HashMap();

    /* renamed from: h */
    private volatile C27208e f102408h;

    /* renamed from: a */
    private static LazyInputStream m109321a(Context context, final InputStream inputStream) {
        return new LazyInputStream(context) { // from class: com.huawei.agconnect.config.impl.c.1
            @Override // com.huawei.agconnect.config.LazyInputStream
            public InputStream get(Context context2) {
                return inputStream;
            }
        };
    }

    /* renamed from: b */
    private String m109324b(String str) {
        JsonProcessingFactory.JsonProcessor jsonProcessor;
        Map<String, JsonProcessingFactory.JsonProcessor> processors = JsonProcessingFactory.getProcessors();
        if (processors.containsKey(str) && (jsonProcessor = processors.get(str)) != null) {
            return jsonProcessor.processOption(this);
        }
        return null;
    }

    @Override // com.huawei.agconnect.AGConnectOptions
    public boolean getBoolean(String str) {
        return getBoolean(str, false);
    }

    @Override // com.huawei.agconnect.AGConnectOptions
    public int getInt(String str) {
        return getInt(str, 0);
    }

    @Override // com.huawei.agconnect.AGConnectOptions
    public String getString(String str) {
        return getString(str, null);
    }

    @Override // com.huawei.agconnect.config.AGConnectServicesConfig
    public void overlayWith(LazyInputStream lazyInputStream) {
        this.f102403c = lazyInputStream;
    }

    /* renamed from: a */
    private static String m109322a(String str) {
        int i11 = 0;
        if (str.length() > 0) {
            while (str.charAt(i11) == '/') {
                i11++;
            }
        }
        return '/' + str.substring(i11);
    }

    /* renamed from: b */
    private void m109325b() {
        if (this.f102406f == AGCRoutePolicy.UNKNOWN) {
            if (this.f102404d != null) {
                this.f102406f = Utils.getRoutePolicyFromJson(this.f102404d.getString("/region", null), this.f102404d.getString("/agcgw/url", null));
            } else {
                Log.w("AGConnectServiceConfig", "get route fail , config not ready");
            }
        }
    }

    @Override // com.huawei.agconnect.AGConnectOptions
    public boolean getBoolean(String str, boolean z11) {
        return Boolean.parseBoolean(getString(str, String.valueOf(z11)));
    }

    @Override // com.huawei.agconnect.AGConnectOptions
    public Context getContext() {
        return this.f102401a;
    }

    @Override // com.huawei.agconnect.AGConnectOptions
    public String getIdentifier() {
        return Utils.DEFAULT_NAME;
    }

    @Override // com.huawei.agconnect.AGConnectOptions
    public int getInt(String str, int i11) {
        try {
            return Integer.parseInt(getString(str, String.valueOf(i11)));
        } catch (NumberFormatException unused) {
            return i11;
        }
    }

    @Override // com.huawei.agconnect.AGConnectOptions
    public String getPackageName() {
        return this.f102402b;
    }

    @Override // com.huawei.agconnect.AGConnectOptions
    public AGCRoutePolicy getRoutePolicy() {
        Log.d("AGC_ConfigImpl", "getRoutePolicy");
        if (this.f102406f == null) {
            this.f102406f = AGCRoutePolicy.UNKNOWN;
        }
        AGCRoutePolicy aGCRoutePolicy = this.f102406f;
        AGCRoutePolicy aGCRoutePolicy2 = AGCRoutePolicy.UNKNOWN;
        if (aGCRoutePolicy == aGCRoutePolicy2 && this.f102404d == null) {
            m109323a();
        }
        AGCRoutePolicy aGCRoutePolicy3 = this.f102406f;
        return aGCRoutePolicy3 == null ? aGCRoutePolicy2 : aGCRoutePolicy3;
    }

    @Override // com.huawei.agconnect.AGConnectOptions
    public String getString(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("path must not be null.");
        }
        if (this.f102404d == null) {
            m109323a();
        }
        String strM109322a = m109322a(str);
        String str3 = this.f102407g.get(strM109322a);
        if (str3 != null) {
            return str3;
        }
        String strM109324b = m109324b(strM109322a);
        if (strM109324b != null) {
            return strM109324b;
        }
        String string = this.f102404d.getString(strM109322a, str2);
        return C27208e.m109335a(string) ? this.f102408h.decrypt(string, str2) : string;
    }

    @Override // com.huawei.agconnect.config.AGConnectServicesConfig
    public void overlayWith(InputStream inputStream) {
        overlayWith(m109321a(this.f102401a, inputStream));
    }

    @Override // com.huawei.agconnect.config.AGConnectServicesConfig
    public void setParam(String str, String str2) {
        this.f102407g.put(Utils.fixPath(str), str2);
    }

    @Override // com.huawei.agconnect.config.AGConnectServicesConfig
    public void setRoutePolicy(AGCRoutePolicy aGCRoutePolicy) {
        this.f102406f = aGCRoutePolicy;
    }

    public C27206c(Context context, String str) {
        this.f102401a = context;
        this.f102402b = str;
    }

    /* renamed from: a */
    private void m109323a() {
        Log.d("AGC_ConfigImpl", "initConfigReader");
        if (this.f102404d == null) {
            synchronized (this.f102405e) {
                try {
                    if (this.f102404d == null) {
                        LazyInputStream lazyInputStream = this.f102403c;
                        if (lazyInputStream != null) {
                            this.f102404d = new C27212i(lazyInputStream.loadInputStream(), "UTF-8");
                            this.f102403c.close();
                            this.f102403c = null;
                        } else {
                            this.f102404d = new C27216m(this.f102401a, this.f102402b);
                        }
                        this.f102408h = new C27208e(this.f102404d);
                    }
                    m109325b();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
