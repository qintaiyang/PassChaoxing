package com.networkbench.agent.impl.okhttp3;

import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSTransactionState;
import com.networkbench.agent.impl.instrumentation.NetworkLibInit;
import com.networkbench.agent.impl.okhttp3.tcp.NBSHttpTcpFactory;
import com.networkbench.agent.impl.okhttp3.tcp.NBSHttpTcpListener;
import com.networkbench.agent.impl.util.C29705p;
import java.lang.reflect.Field;
import java.util.ArrayList;
import okhttp3.EventListener;
import okhttp3.OkHttpClient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.okhttp3.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29544d {

    /* renamed from: a */
    public static ThreadLocal<NBSTransactionState> f111526a = new ThreadLocal<>();

    /* renamed from: b */
    public static boolean f111527b = true;

    /* renamed from: c */
    public static ArrayList<String> f111528c;

    /* renamed from: a */
    public static OkHttpClient m118843a() {
        NBSOkHttp3Interceptor_ nBSOkHttp3Interceptor_ = new NBSOkHttp3Interceptor_();
        C29705p.m119822v().f112304d = m118850b();
        return m118844a(nBSOkHttp3Interceptor_);
    }

    /* renamed from: b */
    public static OkHttpClient m118849b(OkHttpClient.Builder builder) {
        NBSOkHttp3Interceptor_ nBSOkHttp3Interceptor_ = new NBSOkHttp3Interceptor_();
        OkHttpClient okHttpClientBuild = builder.addInterceptor(nBSOkHttp3Interceptor_).build();
        nBSOkHttp3Interceptor_.setClient(okHttpClientBuild);
        return okHttpClientBuild;
    }

    static {
        ArrayList<String> arrayList = new ArrayList<>();
        f111528c = arrayList;
        arrayList.add("com.RNFetchBlob.Response.RNFetchBlobFileResp");
        f111528c.add("com.facebook.react.modules.network.ProgressResponseBody");
        f111528c.add("com.ReactNativeBlobUtil.Response.ReactNativeBlobUtilFileResp");
    }

    /* renamed from: a */
    public static OkHttpClient m118845a(OkHttpClient.Builder builder) {
        try {
            C29705p.m119822v().f112304d = m118850b();
            if (C29705p.m119822v().f112304d) {
                try {
                    NBSHttpTcpFactory nBSHttpTcpFactory = new NBSHttpTcpFactory();
                    NBSOkHttp3Interceptor_ nBSOkHttp3Interceptor_ = new NBSOkHttp3Interceptor_();
                    if (f111527b && m118847a(builder, nBSHttpTcpFactory)) {
                        OkHttpClient okHttpClientBuild = builder.addInterceptor(nBSOkHttp3Interceptor_).eventListenerFactory(nBSHttpTcpFactory).build();
                        nBSOkHttp3Interceptor_.setClient(okHttpClientBuild);
                        return okHttpClientBuild;
                    }
                    return m118849b(builder);
                } catch (NullPointerException unused) {
                    return m118849b(builder);
                }
            }
            return m118849b(builder);
        } catch (Throwable unused2) {
            return m118849b(builder);
        }
    }

    /* renamed from: b */
    private static boolean m118850b() {
        return NetworkLibInit.checkOkhttpVersionForTcp();
    }

    /* renamed from: b */
    private static OkHttpClient m118848b(NBSOkHttp3Interceptor_ nBSOkHttp3Interceptor_) {
        try {
            OkHttpClient okHttpClientBuild = new OkHttpClient.Builder().addInterceptor(nBSOkHttp3Interceptor_).build();
            nBSOkHttp3Interceptor_.setClient(okHttpClientBuild);
            return okHttpClientBuild;
        } catch (Throwable unused) {
            return new OkHttpClient();
        }
    }

    /* renamed from: a */
    private static boolean m118847a(OkHttpClient.Builder builder, NBSHttpTcpFactory nBSHttpTcpFactory) throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = builder.getClass().getDeclaredField("eventListenerFactory");
            declaredField.setAccessible(true);
            nBSHttpTcpFactory.setFactory((EventListener.Factory) declaredField.get(builder));
            return true;
        } catch (IllegalAccessException | NoSuchFieldException unused) {
            return false;
        }
    }

    /* renamed from: a */
    private static OkHttpClient m118844a(NBSOkHttp3Interceptor_ nBSOkHttp3Interceptor_) {
        if (f111527b && m118850b()) {
            try {
                OkHttpClient okHttpClientBuild = new OkHttpClient.Builder().addInterceptor(nBSOkHttp3Interceptor_).eventListenerFactory(NBSHttpTcpListener.FACTORY).build();
                nBSOkHttp3Interceptor_.setClient(okHttpClientBuild);
                return okHttpClientBuild;
            } catch (NullPointerException unused) {
                return m118848b(nBSOkHttp3Interceptor_);
            }
        }
        return m118848b(nBSOkHttp3Interceptor_);
    }

    /* renamed from: a */
    private static boolean m118846a(NBSHttpTcpFactory nBSHttpTcpFactory) {
        return C0264s.m968a(nBSHttpTcpFactory);
    }
}
