package com.fanzhou.task;

import android.content.Context;
import android.os.AsyncTask;
import com.chaoxing.core.util.C6782k;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Map;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.fanzhou.task.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AsyncTaskC26061e<T> extends AsyncTask<String, Void, TMsg<T>> {
    private Class mClazz;
    private Context mContext;
    private InterfaceC26057a mListener;
    private Map<String, String> mNameValuePairs;
    private boolean mParaUnEncodeUTF_8;
    private boolean mSaveCookies;
    private String mUrl;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.task.e$a */
    public class a implements ParameterizedType {

        /* renamed from: a */
        public final /* synthetic */ Type[] f100088a;

        /* renamed from: b */
        public final /* synthetic */ Class f100089b;

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return null;
        }

        public a(final Type[] val$args, final Class val$raw) {
            this.f100088a = val$args;
            this.f100089b = val$raw;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return this.f100088a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f100089b;
        }
    }

    public AsyncTaskC26061e(Context context, String url, Class clazz) {
        this(context, url, clazz, null);
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ Object doInBackground(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        TMsg<T> tMsgDoInBackground2 = doInBackground2(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return tMsgDoInBackground2;
    }

    public AsyncTaskC26061e(Context context, String url, Class clazz, InterfaceC26057a listener) {
        this(context, url, null, clazz, listener);
    }

    private TMsg<T> generateErrorResult(Context context, Exception e11, String errorMsg) {
        TMsg<T> tMsg = new TMsg<>();
        tMsg.setResult(0);
        if (e11 != null) {
            tMsg.setErrorMsg(C26119y.m106894K(context, e11));
            return tMsg;
        }
        tMsg.setErrorMsg(errorMsg);
        return tMsg;
    }

    public static ParameterizedType type(final Class raw, final Type... args) {
        return new a(args, raw);
    }

    /* renamed from: doInBackground, reason: avoid collision after fix types in other method */
    public TMsg<T> doInBackground2(String... strArr) {
        TMsg<T> tMsgGenerateErrorResult;
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
        } catch (Exception e11) {
            e11.printStackTrace();
            tMsgGenerateErrorResult = generateErrorResult(this.mContext, e11, null);
        }
        if (C6782k.m24737l(this.mUrl)) {
            Context context = this.mContext;
            TMsg<T> tMsgGenerateErrorResult2 = generateErrorResult(context, null, context.getString(C25727R.string.exception_url_is_empty));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tMsgGenerateErrorResult2;
        }
        Map<String, String> map = this.mNameValuePairs;
        String strM106677j = map == null ? C26107m.m106677j(this.mUrl) : C26107m.m106678k(this.mUrl, map);
        if (C6782k.m24737l(strM106677j)) {
            Context context2 = this.mContext;
            TMsg<T> tMsgGenerateErrorResult3 = generateErrorResult(context2, null, context2.getString(C25727R.string.exception_data_is_empty));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tMsgGenerateErrorResult3;
        }
        tMsgGenerateErrorResult = (TMsg) C41243d.m166798a().m107936s(strM106677j, type(TMsg.class, this.mClazz));
        if (this.mClazz == JSONObject.class) {
            tMsgGenerateErrorResult.setMsg(new JSONObject(strM106677j).optJSONObject("msg"));
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
        return tMsgGenerateErrorResult;
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(TMsg<T> ttMsg) {
        InterfaceC26057a interfaceC26057a = this.mListener;
        if (interfaceC26057a == null || this.mContext == null) {
            return;
        }
        interfaceC26057a.onPostExecute(ttMsg);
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

    public AsyncTaskC26061e(Context context, String url, Map<String, String> nameValuePairs, Class clazz, InterfaceC26057a listener) {
        this(context, url, nameValuePairs, clazz, false, listener);
    }

    public AsyncTaskC26061e(Context context, String url, Map<String, String> nameValuePairs, Class clazz, boolean saveCookies, InterfaceC26057a listener) {
        this(context, url, nameValuePairs, clazz, saveCookies, false, listener);
    }

    public AsyncTaskC26061e(Context context, String url, Map<String, String> nameValuePairs, Class clazz, boolean saveCookies, boolean paraUnEncodeUTF_8, InterfaceC26057a listener) {
        this.mContext = context;
        this.mUrl = url;
        this.mNameValuePairs = nameValuePairs;
        this.mClazz = clazz;
        this.mSaveCookies = saveCookies;
        this.mParaUnEncodeUTF_8 = paraUnEncodeUTF_8;
        this.mListener = listener;
    }
}
