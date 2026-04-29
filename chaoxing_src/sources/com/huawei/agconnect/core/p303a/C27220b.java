package com.huawei.agconnect.core.p303a;

import android.content.Context;
import android.util.Log;
import com.huawei.agconnect.AGCRoutePolicy;
import com.huawei.agconnect.AGConnectInstance;
import com.huawei.agconnect.AGConnectOptions;
import com.huawei.agconnect.AGConnectOptionsBuilder;
import com.huawei.agconnect.CustomAuthProvider;
import com.huawei.agconnect.CustomCredentialsProvider;
import com.huawei.agconnect.JsonProcessingFactory;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.agconnect.config.impl.C27205b;
import com.huawei.agconnect.config.impl.Utils;
import com.huawei.agconnect.core.Service;
import com.huawei.agconnect.core.service.auth.AuthProvider;
import com.huawei.agconnect.core.service.auth.CredentialsProvider;
import com.huawei.agconnect.core.service.auth.OnTokenListener;
import com.huawei.agconnect.core.service.auth.Token;
import com.huawei.hmf.tasks.Task;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.huawei.agconnect.core.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27220b extends AGConnectInstance {

    /* renamed from: a */
    private static List<Service> f102446a;

    /* renamed from: b */
    private static final Map<String, AGConnectInstance> f102447b = new HashMap();

    /* renamed from: c */
    private static String f102448c;

    /* renamed from: d */
    private final AGConnectOptions f102449d;

    /* renamed from: e */
    private final C27222d f102450e;

    /* renamed from: f */
    private final C27222d f102451f;

    /* renamed from: a */
    public static AGConnectInstance m109356a() {
        String str = f102448c;
        return str == null ? m109359a(Utils.DEFAULT_NAME) : m109359a(str);
    }

    /* renamed from: b */
    private static void m109363b() {
        JsonProcessingFactory.registerProcessor("/agcgw/url", new JsonProcessingFactory.JsonProcessor() { // from class: com.huawei.agconnect.core.a.b.1
            @Override // com.huawei.agconnect.JsonProcessingFactory.JsonProcessor
            public String processOption(AGConnectOptions aGConnectOptions) {
                String str;
                if (aGConnectOptions.getRoutePolicy().equals(AGCRoutePolicy.CHINA)) {
                    str = "/agcgw_all/CN";
                } else if (aGConnectOptions.getRoutePolicy().equals(AGCRoutePolicy.RUSSIA)) {
                    str = "/agcgw_all/RU";
                } else if (aGConnectOptions.getRoutePolicy().equals(AGCRoutePolicy.GERMANY)) {
                    str = "/agcgw_all/DE";
                } else if (aGConnectOptions.getRoutePolicy().equals(AGCRoutePolicy.SINGAPORE)) {
                    str = "/agcgw_all/SG";
                } else {
                    return null;
                }
                return aGConnectOptions.getString(str);
            }
        });
        JsonProcessingFactory.registerProcessor("/agcgw/backurl", new JsonProcessingFactory.JsonProcessor() { // from class: com.huawei.agconnect.core.a.b.2
            @Override // com.huawei.agconnect.JsonProcessingFactory.JsonProcessor
            public String processOption(AGConnectOptions aGConnectOptions) {
                String str;
                if (aGConnectOptions.getRoutePolicy().equals(AGCRoutePolicy.CHINA)) {
                    str = "/agcgw_all/CN_back";
                } else if (aGConnectOptions.getRoutePolicy().equals(AGCRoutePolicy.RUSSIA)) {
                    str = "/agcgw_all/RU_back";
                } else if (aGConnectOptions.getRoutePolicy().equals(AGCRoutePolicy.GERMANY)) {
                    str = "/agcgw_all/DE_back";
                } else if (aGConnectOptions.getRoutePolicy().equals(AGCRoutePolicy.SINGAPORE)) {
                    str = "/agcgw_all/SG_back";
                } else {
                    return null;
                }
                return aGConnectOptions.getString(str);
            }
        });
    }

    /* renamed from: a */
    public static AGConnectInstance m109357a(AGConnectOptions aGConnectOptions) {
        return m109358a(aGConnectOptions, false);
    }

    /* renamed from: b */
    private static void m109364b(Context context, AGConnectOptionsBuilder aGConnectOptionsBuilder) throws IOException {
        AGConnectServicesConfig aGConnectServicesConfigFromContext = AGConnectServicesConfig.fromContext(context);
        if (aGConnectOptionsBuilder.getInputStream() != null) {
            try {
                String string = Utils.toString(aGConnectOptionsBuilder.getInputStream(), "UTF-8");
                aGConnectOptionsBuilder.getInputStream().reset();
                aGConnectServicesConfigFromContext.overlayWith(new ByteArrayInputStream(string.getBytes(Charset.forName("UTF-8"))));
            } catch (IOException unused) {
                Log.e("AGC_Instance", "input stream set to AGConnectServicesConfig fail");
            }
        }
        for (Map.Entry<String, String> entry : aGConnectOptionsBuilder.getCustomConfigMap().entrySet()) {
            aGConnectServicesConfigFromContext.setParam(entry.getKey(), entry.getValue());
        }
        if (aGConnectOptionsBuilder.getRoutePolicy() != AGCRoutePolicy.UNKNOWN) {
            aGConnectServicesConfigFromContext.setRoutePolicy(aGConnectOptionsBuilder.getRoutePolicy());
        }
    }

    @Override // com.huawei.agconnect.AGConnectInstance
    public Context getContext() {
        return this.f102449d.getContext();
    }

    @Override // com.huawei.agconnect.AGConnectInstance
    public String getIdentifier() {
        return this.f102449d.getIdentifier();
    }

    @Override // com.huawei.agconnect.AGConnectInstance
    public AGConnectOptions getOptions() {
        return this.f102449d;
    }

    @Override // com.huawei.agconnect.AGConnectInstance
    public <T> T getService(Class<? super T> cls) {
        T t11 = (T) this.f102451f.m109375a(this, cls);
        return t11 != null ? t11 : (T) this.f102450e.m109375a(this, cls);
    }

    public C27220b(AGConnectOptions aGConnectOptions) {
        Log.d("AGC_Instance", "AGConnectInstanceImpl init");
        this.f102449d = aGConnectOptions;
        if (f102446a == null) {
            Log.e("AGC_Instance", "please call `initialize()` first");
        }
        this.f102450e = new C27222d(f102446a, aGConnectOptions.getContext());
        C27222d c27222d = new C27222d(null, aGConnectOptions.getContext());
        this.f102451f = c27222d;
        if (aGConnectOptions instanceof C27205b) {
            c27222d.m109376a(((C27205b) aGConnectOptions).m109320a(), aGConnectOptions.getContext());
        }
        Log.d("AGC_Instance", "AGConnectInstanceImpl init end");
    }

    /* renamed from: a */
    private static synchronized AGConnectInstance m109358a(AGConnectOptions aGConnectOptions, boolean z11) {
        AGConnectInstance c27220b;
        Map<String, AGConnectInstance> map = f102447b;
        c27220b = map.get(aGConnectOptions.getIdentifier());
        if (c27220b == null || z11) {
            c27220b = new C27220b(aGConnectOptions);
            map.put(aGConnectOptions.getIdentifier(), c27220b);
        }
        return c27220b;
    }

    /* renamed from: a */
    public static synchronized AGConnectInstance m109359a(String str) {
        AGConnectInstance aGConnectInstance;
        try {
            aGConnectInstance = f102447b.get(str);
            if (aGConnectInstance == null) {
                if (Utils.DEFAULT_NAME.equals(str)) {
                    Log.w("AGC_Instance", "please call `initialize()` first");
                } else {
                    Log.w("AGC_Instance", "not find instance for : " + str);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return aGConnectInstance;
    }

    /* renamed from: a */
    public static synchronized void m109360a(Context context) {
        Log.w("AGC_Instance", "agc sdk initialize");
        if (f102447b.size() > 0) {
            Log.w("AGC_Instance", "Repeated invoking initialize");
        } else {
            m109361a(context, AGConnectServicesConfig.fromContext(context));
        }
    }

    /* renamed from: a */
    private static synchronized void m109361a(Context context, AGConnectOptions aGConnectOptions) {
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext == null) {
                Log.w("AGC_Instance", "context.getApplicationContext null");
            } else {
                context = applicationContext;
            }
            m109363b();
            if (f102446a == null) {
                f102446a = new C27221c(context).m109370a();
            }
            m109358a(aGConnectOptions, true);
            f102448c = aGConnectOptions.getIdentifier();
            Log.i("AGC_Instance", "initFinish callback start");
            C27219a.m109355a();
            Log.i("AGC_Instance", "AGC SDK initialize end");
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    public static synchronized void m109362a(Context context, AGConnectOptionsBuilder aGConnectOptionsBuilder) {
        m109364b(context, aGConnectOptionsBuilder);
        m109361a(context, aGConnectOptionsBuilder.build(context));
    }

    /* renamed from: a */
    public void m109365a(final CustomAuthProvider customAuthProvider) {
        this.f102451f.m109376a(Collections.singletonList(Service.builder((Class<?>) AuthProvider.class, new AuthProvider() { // from class: com.huawei.agconnect.core.a.b.4
            @Override // com.huawei.agconnect.core.service.auth.AuthProvider
            public Task<Token> getTokens() {
                return customAuthProvider.getTokens(false);
            }

            @Override // com.huawei.agconnect.core.service.auth.AuthProvider
            public Task<Token> getTokens(boolean z11) {
                return customAuthProvider.getTokens(z11);
            }

            @Override // com.huawei.agconnect.core.service.auth.AuthProvider
            public String getUid() {
                return "";
            }

            @Override // com.huawei.agconnect.core.service.auth.AuthProvider
            public void addTokenListener(OnTokenListener onTokenListener) {
            }

            @Override // com.huawei.agconnect.core.service.auth.AuthProvider
            public void removeTokenListener(OnTokenListener onTokenListener) {
            }
        }).build()), this.f102449d.getContext());
    }

    /* renamed from: a */
    public void m109366a(final CustomCredentialsProvider customCredentialsProvider) {
        this.f102451f.m109376a(Collections.singletonList(Service.builder((Class<?>) CredentialsProvider.class, new CredentialsProvider() { // from class: com.huawei.agconnect.core.a.b.3
            @Override // com.huawei.agconnect.core.service.auth.CredentialsProvider
            public Task<Token> getTokens() {
                return customCredentialsProvider.getTokens(false);
            }

            @Override // com.huawei.agconnect.core.service.auth.CredentialsProvider
            public Task<Token> getTokens(boolean z11) {
                return customCredentialsProvider.getTokens(z11);
            }
        }).build()), this.f102449d.getContext());
    }
}
