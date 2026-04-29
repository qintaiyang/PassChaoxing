package com.ksyun.media.player.p329d;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import com.ksy.statlibrary.log.LogClient;
import com.ksy.statlibrary.log.LogParams;
import com.ksyun.media.player.KSYMediaPlayer;
import com.ksyun.media.player.util.C28289c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.ksyun.media.player.d.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class RunnableC28261a implements Runnable {

    /* renamed from: a */
    private Handler f106547a;

    /* renamed from: b */
    private Context f106548b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC28261a(Handler handler, Context context) {
        this.f106548b = context;
        this.f106547a = handler;
    }

    /* renamed from: a */
    private String m113632a(String str) {
        if (str == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        String[] strArrSplit = str.split("\\.");
        stringBuffer.append("ksyplayer_android_");
        for (String str2 : strArrSplit) {
            stringBuffer.append(str2);
        }
        return stringBuffer.toString();
    }

    @Override // java.lang.Runnable
    public void run() throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        NBSRunnableInstrumentation.preRunMethod(this);
        JSONObject jSONObject = new JSONObject();
        LogClient.getInstance(this.f106548b).addReportParam(new LogParams(jSONObject, "D8uDWZ88ZKUCPu0KRJkR", "2tueIxI3wqxo6IvVU9/Wn+h8RKNNBrxzk/vdmWSD", m113632a(KSYMediaPlayer.getVersion())));
        LogClient.getInstance().setTIMER_INTERVAL(120000L);
        LogClient.getInstance().start();
        try {
            jSONObject.put("sdk_type", C28264d.f106598an);
            jSONObject.put("sdk_ver", KSYMediaPlayer.getVersion());
            jSONObject.put("platform", "android");
            jSONObject.put("os_ver", Build.VERSION.RELEASE);
            Context context = this.f106548b;
            if (context != null) {
                jSONObject.put("pkg", context.getPackageName());
            } else {
                jSONObject.put("pkg", "UNKNOWN");
            }
            jSONObject.put("dev_model", Build.MODEL);
            String strM113720a = C28289c.m113720a(this.f106548b);
            if (strM113720a != null) {
                jSONObject.put("dev_id", strM113720a);
            } else {
                jSONObject.put("dev_id", "UNKNOWN");
            }
            String strM113725c = C28289c.m113725c(this.f106548b);
            if (!TextUtils.isEmpty(strM113725c)) {
                jSONObject.put("mac", strM113725c);
            }
            String strM113723b = C28289c.m113723b(this.f106548b);
            if (!TextUtils.isEmpty(strM113723b)) {
                jSONObject.put("imei", strM113723b);
            }
            jSONObject.put("log_ver", LogClient.getInstance().getBuildVersion());
            jSONObject.put("log_vn", LogClient.getInstance().getBuildVersionNumber());
            Handler handler = this.f106547a;
            if (handler != null) {
                handler.obtainMessage(501, 6, 0, jSONObject.toString()).sendToTarget();
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
