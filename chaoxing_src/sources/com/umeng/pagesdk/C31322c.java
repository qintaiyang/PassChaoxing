package com.umeng.pagesdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import android.view.Choreographer;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.protocol.record.EfsJSONLog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.pagesdk.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31322c {

    /* renamed from: a */
    float f120431a;

    /* renamed from: b */
    long f120432b;

    /* renamed from: c */
    int f120433c;

    /* renamed from: d */
    int f120434d;

    /* renamed from: e */
    int f120435e;

    /* renamed from: g */
    boolean f120437g;

    /* renamed from: h */
    long f120438h;

    /* renamed from: i */
    long f120439i;

    /* renamed from: j */
    String f120440j;

    /* renamed from: k */
    private Context f120441k;

    /* renamed from: f */
    Map<String, Double> f120436f = new HashMap();

    /* renamed from: l */
    private Choreographer.FrameCallback f120442l = new Choreographer.FrameCallback() { // from class: com.umeng.pagesdk.c.1
        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j11) {
            boolean z11 = PageManger.isDebug;
            C31322c c31322c = C31322c.this;
            if (c31322c.f120437g) {
                if (c31322c.f120438h == 0) {
                    c31322c.f120438h = System.currentTimeMillis();
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                C31322c c31322c2 = C31322c.this;
                if (jCurrentTimeMillis - c31322c2.f120438h > c31322c2.f120439i) {
                    c31322c2.m126936b();
                    return;
                }
                if (c31322c2.f120432b == 0) {
                    c31322c2.f120432b = j11;
                }
                float f11 = (j11 - c31322c2.f120432b) / 1000000.0f;
                if (f11 > c31322c2.f120431a) {
                    double d11 = (c31322c2.f120433c * 1000) / f11;
                    c31322c2.f120433c = 0;
                    c31322c2.f120432b = 0L;
                    if (PageManger.isDebug) {
                        Log.i("PageManger-PageFPSImpl", "doFrame: " + d11 + ", map size is " + C31322c.this.f120436f.size() + ", page is " + C31322c.this.f120440j);
                    }
                    Map<String, Double> map = C31322c.this.f120436f;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(System.currentTimeMillis());
                    map.put(sb2.toString(), Double.valueOf(d11));
                    C31322c c31322c3 = C31322c.this;
                    int i11 = c31322c3.f120434d + 1;
                    c31322c3.f120434d = i11;
                    if (i11 >= c31322c3.f120435e) {
                        c31322c3.m126934c();
                        C31322c c31322c4 = C31322c.this;
                        c31322c4.f120434d = 0;
                        Map<String, Double> map2 = c31322c4.f120436f;
                        if (map2 != null) {
                            map2.clear();
                        }
                    }
                } else {
                    c31322c2.f120433c++;
                }
                Choreographer.getInstance().postFrameCallback(this);
            }
        }
    };

    /* renamed from: a */
    public final void m126935a() {
        if (this.f120437g) {
            if (PageManger.isDebug) {
                Log.i("PageManger-PageFPSImpl", "state is start!");
                return;
            }
            return;
        }
        this.f120437g = true;
        if (PageManger.isDebug) {
            Log.i("PageManger-PageFPSImpl", "start, page is " + this.f120440j);
        }
        Choreographer.getInstance().removeFrameCallback(this.f120442l);
        Choreographer.getInstance().postFrameCallback(this.f120442l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m126934c() {
        C31320a c31320aM126929a;
        Iterator<Map.Entry<String, Double>> it = this.f120436f.entrySet().iterator();
        if (it != null) {
            JSONArray jSONArray = null;
            boolean z11 = false;
            while (it.hasNext()) {
                Map.Entry<String, Double> next = it.next();
                if (next != null) {
                    if (jSONArray == null) {
                        jSONArray = new JSONArray();
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        if (PageManger.getRefreshRate() > 0.0f && next.getValue().doubleValue() < PageManger.getRefreshRate() * 1.1d) {
                            jSONObject.put(next.getKey(), next.getValue());
                            if (next.getValue().doubleValue() < 40.0d) {
                                z11 = true;
                            }
                        }
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                    jSONArray.put(jSONObject);
                }
            }
            if (jSONArray != null) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("pN", this.f120440j);
                    jSONObject2.put("pF", jSONArray);
                    if (z11 && (c31320aM126929a = C31321b.m126926a(this.f120441k).m126929a()) != null) {
                        jSONObject2.put("te", c31320aM126929a.f120421c);
                        jSONObject2.put("le", c31320aM126929a.f120419a);
                    }
                    EfsJSONLog efsJSONLog = new EfsJSONLog("fpsperf");
                    efsJSONLog.put("fps", jSONObject2);
                    EfsReporter reporter = PageManger.getReporter();
                    if (reporter != null) {
                        reporter.send(efsJSONLog);
                    }
                } catch (JSONException e12) {
                    e12.printStackTrace();
                }
            }
        }
    }

    /* renamed from: b */
    public final void m126936b() {
        if (PageManger.isDebug) {
            Log.i("PageManger-PageFPSImpl", "stop, page is " + this.f120440j);
        }
        m126934c();
        this.f120437g = false;
        this.f120438h = 0L;
        this.f120432b = 0L;
        this.f120433c = 0;
        Map<String, Double> map = this.f120436f;
        if (map != null) {
            map.clear();
        }
        this.f120434d = 0;
    }

    public C31322c(Context context) {
        SharedPreferences sharedPreferences;
        this.f120431a = 1000.0f;
        this.f120435e = 6;
        this.f120439i = 300000L;
        this.f120441k = context;
        if (context != null && (sharedPreferences = context.getSharedPreferences("efs_page", 0)) != null) {
            this.f120431a = sharedPreferences.getFloat(PageConfigManger.APM_FPSPERF_COLLECT_INTERVAL, 1000.0f);
            this.f120435e = sharedPreferences.getInt(PageConfigManger.APM_FPSPERF_COLLECT_INTERVAL_TOGETHER, 6);
            this.f120439i = sharedPreferences.getLong(PageConfigManger.APM_FPSPERF_COLLECT_MAX_PERIOD_SEC, 300000L);
            if (PageManger.isDebug) {
                Log.i("PageManger-PageFPSImpl", "init fps. diff is " + this.f120431a + ", count diff is " + this.f120435e + ", dlealt time is " + this.f120439i);
            }
        }
    }
}
