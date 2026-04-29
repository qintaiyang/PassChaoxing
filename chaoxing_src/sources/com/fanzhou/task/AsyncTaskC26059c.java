package com.fanzhou.task;

import android.content.Context;
import android.os.AsyncTask;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.library.network.ApiDataEmptyException;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.util.C26107m;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Map;
import p1063wv.C41243d;
import p1119yd.C41628a;
import p624he.C33627c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.fanzhou.task.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AsyncTaskC26059c<T> extends AsyncTask<String, Void, TDataList<T>> {
    private Class mClazz;
    private Context mContext;
    private InterfaceC26057a mListener;
    private Map<String, String> mNameValuePairs;
    private boolean mParaUnEncodeUTF_8;
    private boolean mSaveCookies;
    private String mUrl;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.task.c$a */
    public class a implements ParameterizedType {

        /* renamed from: a */
        public final /* synthetic */ Type[] f100077a;

        /* renamed from: b */
        public final /* synthetic */ Class f100078b;

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return null;
        }

        public a(final Type[] val$args, final Class val$raw) {
            this.f100077a = val$args;
            this.f100078b = val$raw;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return this.f100077a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f100078b;
        }
    }

    public AsyncTaskC26059c(Context context, String url, Class clazz) {
        this(context, url, clazz, null);
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ Object doInBackground(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        TDataList<T> tDataListDoInBackground2 = doInBackground2(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return tDataListDoInBackground2;
    }

    public AsyncTaskC26059c(Context context, String url, Class<T> clazz, InterfaceC26057a listener) {
        this(context, url, null, clazz, listener);
    }

    public static <T> TDataList<T> generateErrorResult(Context context, Exception e11, String errorMsg) {
        TDataList<T> tDataList = new TDataList<>();
        tDataList.setResult(0);
        if (e11 != null) {
            tDataList.setErrorMsg(C41628a.m168537a(e11));
            return tDataList;
        }
        tDataList.setErrorMsg(errorMsg);
        return tDataList;
    }

    public static ParameterizedType type(final Class raw, final Type... args) {
        return new a(args, raw);
    }

    /* renamed from: doInBackground, reason: avoid collision after fix types in other method */
    public TDataList<T> doInBackground2(String... params) {
        TDataList<T> tDataListGenerateErrorResult;
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
        } catch (Exception e11) {
            e11.printStackTrace();
            tDataListGenerateErrorResult = generateErrorResult(this.mContext, e11, null);
        }
        if (C6782k.m24737l(this.mUrl)) {
            Context context = this.mContext;
            TDataList<T> tDataListGenerateErrorResult2 = generateErrorResult(context, null, context.getString(C25727R.string.exception_url_is_empty));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataListGenerateErrorResult2;
        }
        Map<String, String> map = this.mNameValuePairs;
        String strM135959g = map == null ? C33627c.m135959g(this.mUrl) : C26107m.m106678k(this.mUrl, map);
        if (C6782k.m24737l(strM135959g)) {
            TDataList<T> tDataListGenerateErrorResult3 = generateErrorResult(this.mContext, new ApiDataEmptyException(), null);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataListGenerateErrorResult3;
        }
        tDataListGenerateErrorResult = (TDataList) C41243d.m166798a().m107936s(strM135959g, type(TDataList.class, this.mClazz));
        tDataListGenerateErrorResult.setJsonData(strM135959g);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return tDataListGenerateErrorResult;
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(TDataList<T> ttMsg) {
        InterfaceC26057a interfaceC26057a = this.mListener;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(ttMsg);
        }
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() {
        InterfaceC26057a interfaceC26057a = this.mListener;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    @Override // android.os.AsyncTask
    public void onProgressUpdate(Void... values) {
        InterfaceC26057a interfaceC26057a = this.mListener;
        if (interfaceC26057a != null) {
            interfaceC26057a.onUpdateProgress(values);
        }
    }

    public AsyncTaskC26059c(Context context, String url, Map<String, String> nameValuePairs, Class clazz, InterfaceC26057a listener) {
        this(context, url, nameValuePairs, clazz, false, listener);
    }

    public AsyncTaskC26059c(Context context, String url, Map<String, String> nameValuePairs, Class clazz, boolean saveCookies, InterfaceC26057a listener) {
        this(context, url, nameValuePairs, clazz, saveCookies, false, listener);
    }

    public AsyncTaskC26059c(Context context, String url, Map<String, String> nameValuePairs, Class clazz, boolean saveCookies, boolean paraUnEncodeUTF_8, InterfaceC26057a listener) {
        this.mContext = context.getApplicationContext();
        this.mUrl = url;
        this.mNameValuePairs = nameValuePairs;
        this.mClazz = clazz;
        this.mSaveCookies = saveCookies;
        this.mParaUnEncodeUTF_8 = paraUnEncodeUTF_8;
        this.mListener = listener;
    }
}
