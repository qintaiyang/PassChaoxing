package com.chaoxing.mobile.forward;

import android.content.Context;
import android.os.Handler;
import com.chaoxing.mobile.C21883s;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import okhttp3.FormBody;
import okhttp3.RequestBody;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.forward.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C13440d {

    /* renamed from: a */
    public Handler f46187a = new Handler();

    /* renamed from: b */
    public c f46188b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.d$a */
    public class a extends Thread {
        final /* synthetic */ Context val$mContext;
        final /* synthetic */ String val$paramJson;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.forward.d$a$a, reason: collision with other inner class name */
        public class RunnableC42097a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Result val$result;

            public RunnableC42097a(final Result val$result) {
                this.val$result = val$result;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C13440d.this.f46188b != null) {
                    C13440d.this.f46188b.mo51426a(this.val$result);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(final String val$paramJson, final Context val$mContext) {
            this.val$paramJson = val$paramJson;
            this.val$mContext = val$mContext;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Result result = new Result();
            try {
                String strM106679l = C26107m.m106679l(C21883s.m87225r(), new FormBody.Builder().add("resinfo", this.val$paramJson).build());
                if (C26117w.m106865q(strM106679l)) {
                    Context context = this.val$mContext;
                    DataParser.processError(context, result, null, context.getString(C25727R.string.exception_data_get_error));
                } else {
                    result.setRawData(strM106679l);
                    JSONObject jSONObject = new JSONObject(strM106679l);
                    int iOptInt = jSONObject.optInt("result");
                    result.setStatus(iOptInt);
                    if (iOptInt == 0) {
                        result.setMessage(jSONObject.optString("errorMsg"));
                    }
                }
            } catch (Exception e11) {
                result.setStatus(0);
                e11.printStackTrace();
            }
            C13440d.this.f46187a.post(new RunnableC42097a(result));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.d$b */
    public class b extends Thread {
        final /* synthetic */ Context val$mContext;
        final /* synthetic */ RequestBody val$requestBody;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.forward.d$b$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Result val$result;

            public a(final Result val$result) {
                this.val$result = val$result;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C13440d.this.f46188b != null) {
                    C13440d.this.f46188b.mo51426a(this.val$result);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public b(final RequestBody val$requestBody, final Context val$mContext) {
            this.val$requestBody = val$requestBody;
            this.val$mContext = val$mContext;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Result result = new Result();
            try {
                String strM106679l = C26107m.m106679l(C21883s.m86985b(), this.val$requestBody);
                if (C26117w.m106865q(strM106679l)) {
                    Context context = this.val$mContext;
                    DataParser.processError(context, result, null, context.getString(C25727R.string.exception_data_get_error));
                } else {
                    result.setRawData(strM106679l);
                    JSONObject jSONObject = new JSONObject(strM106679l);
                    int iOptInt = jSONObject.optInt("result");
                    result.setStatus(iOptInt);
                    if (iOptInt == 0) {
                        result.setMessage(jSONObject.optString("errorMsg"));
                    }
                }
            } catch (Exception e11) {
                result.setStatus(0);
                e11.printStackTrace();
            }
            C13440d.this.f46187a.post(new a(result));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.d$c */
    public interface c {
        /* renamed from: a */
        void mo51426a(Result result);
    }

    /* renamed from: b */
    public void m51780b(final Context mContext, final String paramJson) {
        new a(paramJson, mContext).start();
    }

    /* renamed from: c */
    public void m51781c(final Context mContext, final RequestBody requestBody) {
        if (requestBody == null) {
            return;
        }
        new b(requestBody, mContext).start();
    }

    /* renamed from: d */
    public c m51782d() {
        return this.f46188b;
    }

    /* renamed from: e */
    public void m51783e(c mCallBack) {
        this.f46188b = mCallBack;
    }
}
