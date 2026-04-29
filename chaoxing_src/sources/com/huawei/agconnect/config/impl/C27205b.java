package com.huawei.agconnect.config.impl;

import android.content.Context;
import com.huawei.agconnect.AGCRoutePolicy;
import com.huawei.agconnect.AGConnectOptions;
import com.huawei.agconnect.JsonProcessingFactory;
import com.huawei.agconnect.config.ConfigReader;
import com.huawei.agconnect.core.Service;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.huawei.agconnect.config.impl.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27205b implements AGConnectOptions {

    /* renamed from: a */
    private final String f102392a;

    /* renamed from: b */
    private final Context f102393b;

    /* renamed from: c */
    private final String f102394c;

    /* renamed from: d */
    private final AGCRoutePolicy f102395d;

    /* renamed from: e */
    private final ConfigReader f102396e;

    /* renamed from: f */
    private final C27208e f102397f;

    /* renamed from: g */
    private final Map<String, String> f102398g;

    /* renamed from: h */
    private final List<Service> f102399h;

    /* renamed from: i */
    private final Map<String, String> f102400i = new HashMap();

    /* renamed from: a */
    private String m109318a(String str) {
        Map<String, JsonProcessingFactory.JsonProcessor> processors = JsonProcessingFactory.getProcessors();
        if (!processors.containsKey(str)) {
            return null;
        }
        if (this.f102400i.containsKey(str)) {
            return this.f102400i.get(str);
        }
        JsonProcessingFactory.JsonProcessor jsonProcessor = processors.get(str);
        if (jsonProcessor == null) {
            return null;
        }
        String strProcessOption = jsonProcessor.processOption(this);
        this.f102400i.put(str, strProcessOption);
        return strProcessOption;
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

    /* renamed from: b */
    private String m109319b() {
        return String.valueOf(("{packageName='" + this.f102394c + "', routePolicy=" + this.f102395d + ", reader=" + this.f102396e.toString().hashCode() + ", customConfigMap=" + new JSONObject((Map) this.f102398g).toString().hashCode() + '}').hashCode());
    }

    /* renamed from: a */
    public List<Service> m109320a() {
        return this.f102399h;
    }

    @Override // com.huawei.agconnect.AGConnectOptions
    public boolean getBoolean(String str, boolean z11) {
        return Boolean.parseBoolean(getString(str, String.valueOf(z11)));
    }

    @Override // com.huawei.agconnect.AGConnectOptions
    public Context getContext() {
        return this.f102393b;
    }

    @Override // com.huawei.agconnect.AGConnectOptions
    public String getIdentifier() {
        return this.f102392a;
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
        return this.f102394c;
    }

    @Override // com.huawei.agconnect.AGConnectOptions
    public AGCRoutePolicy getRoutePolicy() {
        AGCRoutePolicy aGCRoutePolicy = this.f102395d;
        return aGCRoutePolicy == null ? AGCRoutePolicy.UNKNOWN : aGCRoutePolicy;
    }

    @Override // com.huawei.agconnect.AGConnectOptions
    public String getString(String str, String str2) {
        if (str == null) {
            return str2;
        }
        String strFixPath = Utils.fixPath(str);
        String str3 = this.f102398g.get(strFixPath);
        if (str3 != null) {
            return str3;
        }
        String strM109318a = m109318a(strFixPath);
        if (strM109318a != null) {
            return strM109318a;
        }
        String string = this.f102396e.getString(strFixPath, str2);
        return C27208e.m109335a(string) ? this.f102397f.decrypt(string, str2) : string;
    }

    public C27205b(Context context, String str, AGCRoutePolicy aGCRoutePolicy, InputStream inputStream, Map<String, String> map, List<Service> list, String str2) throws IOException {
        context = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.f102393b = context;
        str = str == null ? context.getPackageName() : str;
        this.f102394c = str;
        if (inputStream != null) {
            this.f102396e = new C27212i(inputStream, str);
            Utils.closeQuietly(inputStream);
        } else {
            this.f102396e = new C27216m(context, str);
        }
        this.f102397f = new C27208e(this.f102396e);
        AGCRoutePolicy aGCRoutePolicy2 = AGCRoutePolicy.UNKNOWN;
        if (aGCRoutePolicy != aGCRoutePolicy2 && "1.0".equals(this.f102396e.getString("/configuration_version", null))) {
            throw new RuntimeException("The file version does not match,please download the latest agconnect-services.json from the AGC website.");
        }
        this.f102395d = (aGCRoutePolicy == null || aGCRoutePolicy == aGCRoutePolicy2) ? Utils.getRoutePolicyFromJson(this.f102396e.getString("/region", null), this.f102396e.getString("/agcgw/url", null)) : aGCRoutePolicy;
        this.f102398g = Utils.fixKeyPathMap(map);
        this.f102399h = list;
        this.f102392a = str2 == null ? m109319b() : str2;
    }
}
