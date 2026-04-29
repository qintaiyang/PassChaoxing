package com.efs.sdk.h5pagesdk;

import android.content.Context;
import com.baidu.speech.asr.SpeechConstant;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.integrationtesting.IntegrationTestingUtil;
import com.efs.sdk.base.observer.IConfigCallback;
import com.efs.sdk.base.protocol.record.EfsJSONLog;
import com.efs.sdk.base.samplingwhitelist.SamplingWhiteListUtil;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Map;
import java.util.Random;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class H5ConfigMananger {

    /* renamed from: b */
    private EfsReporter f97303b;
    private Context mContext;
    private final String TAG = "H5ConfigMananger";

    /* renamed from: a */
    private final int f97302a = 0;

    /* renamed from: c */
    private int f97304c = 0;

    /* renamed from: d */
    private boolean f97305d = false;

    public String generateLaunchOptions() {
        if (!this.f97305d && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
            if (!H5Manager.isDebug) {
                return "";
            }
            Log.m104355e("H5ConfigMananger", "采样未命中，并且不处于集成测试模式");
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(SpeechConstant.SAMPLE_RATE, this.f97304c);
            if (this.f97305d) {
                jSONObject.put("sampleResult", "Y");
            } else {
                jSONObject.put("sampleResult", "N");
            }
            Context context = this.mContext;
            if (context != null) {
                jSONObject.put("appName", context.getApplicationInfo().packageName);
            }
            jSONObject.put("bridgeVersion", 1);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    public boolean isH5TracerEnable() {
        return this.f97305d;
    }

    public void sendData(final String str) {
        if (this.f97305d || IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
            C25557a.execute(new Runnable() { // from class: com.efs.sdk.h5pagesdk.H5ConfigMananger.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public final void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (H5ConfigMananger.this.f97303b == null) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    EfsJSONLog efsJSONLog = new EfsJSONLog("nativeh5perf");
                    efsJSONLog.put("wk_native_h5log", str);
                    H5ConfigMananger.this.f97303b.send(efsJSONLog);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
    }

    public H5ConfigMananger(Context context, EfsReporter efsReporter) {
        this.mContext = context;
        this.f97303b = efsReporter;
        efsReporter.getAllSdkConfig(new String[]{"apm_native_h5perf_sampling_rate"}, new IConfigCallback() { // from class: com.efs.sdk.h5pagesdk.H5ConfigMananger.1
            @Override // com.efs.sdk.base.observer.IConfigCallback
            public final void onChange(Map<String, Object> map) {
                try {
                    Object obj = map.get("apm_native_h5perf_sampling_rate");
                    if (obj != null) {
                        H5ConfigMananger.this.f97304c = Integer.parseInt(obj.toString());
                        H5ConfigMananger h5ConfigMananger = H5ConfigMananger.this;
                        h5ConfigMananger.f97305d = H5ConfigMananger.m104417a(h5ConfigMananger.f97304c);
                    }
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        });
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m104417a(int i11) {
        if (SamplingWhiteListUtil.isHitWL()) {
            return true;
        }
        if (i11 != 0) {
            return i11 == 100 || new Random().nextInt(100) <= i11;
        }
        return false;
    }
}
