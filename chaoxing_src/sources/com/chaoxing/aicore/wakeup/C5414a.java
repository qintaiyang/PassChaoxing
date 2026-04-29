package com.chaoxing.aicore.wakeup;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.annotation.NonNull;
import com.baidu.speech.EventListener;
import com.baidu.speech.EventManager;
import com.baidu.speech.EventManagerFactory;
import com.baidu.speech.asr.SpeechConstant;
import com.chaoxing.aicore.config.C5163c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;
import p267l5.C6133a;
import p374v6.C7440b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.wakeup.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5414a {

    /* renamed from: f */
    public static final String f15722f = "a";

    /* renamed from: g */
    public static boolean f15723g;

    /* renamed from: a */
    public EventManager f15724a;

    /* renamed from: b */
    public EventListener f15725b;

    /* renamed from: d */
    public C5163c f15727d;

    /* renamed from: c */
    public boolean f15726c = false;

    /* renamed from: e */
    public final Handler f15728e = new a(Looper.getMainLooper());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aicore.wakeup.a$a */
    public class a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            super.handleMessage(msg);
            int i9 = msg.what;
            if (msg.obj instanceof String) {
                Log.i(C5414a.f15722f, "message：" + msg.what + "__" + msg.obj);
            }
            if (i9 == 7001) {
                C5414a.this.m16960e();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: e */
    public final void m16960e() {
        this.f15726c = true;
        C6133a.m20597f().m20608l();
    }

    /* renamed from: c */
    public Map<String, Object> m16958c() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C5163c c5163c = this.f15727d;
        if (c5163c != null) {
            linkedHashMap.put(SpeechConstant.APP_ID, c5163c.m15766a());
            linkedHashMap.put("key", this.f15727d.m15767b());
            linkedHashMap.put(SpeechConstant.SECRET, this.f15727d.m15768c());
        }
        return linkedHashMap;
    }

    /* renamed from: d */
    public boolean m16959d() {
        return this.f15726c;
    }

    /* renamed from: g */
    public void m16962g(boolean isWakeUp) {
        this.f15726c = isWakeUp;
    }

    /* renamed from: h */
    public void m16963h(Context context, C5163c mediaConfig) {
        if (f15723g) {
            Log.d(f15722f, "还未调用release()，请勿重复创建");
            return;
        }
        f15723g = true;
        this.f15727d = mediaConfig;
        this.f15725b = new C5416c(new C7440b(this.f15728e));
        EventManager eventManagerCreate = EventManagerFactory.create(context, "wp");
        this.f15724a = eventManagerCreate;
        eventManagerCreate.registerListener(this.f15725b);
    }

    /* renamed from: i */
    public void m16964i() {
        if (!f15723g || this.f15724a == null) {
            return;
        }
        Map<String, Object> mapM16958c = m16958c();
        mapM16958c.put(SpeechConstant.WP_WORDS_FILE, "assets:///WakeUp.bin");
        String string = new JSONObject(mapM16958c).toString();
        Log.d(f15722f, "wakeup params(反馈请带上此行日志):" + string);
        this.f15724a.send(SpeechConstant.WAKEUP_START, string, null, 0, 0);
    }

    /* renamed from: j */
    public void m16965j() {
        if (!f15723g || this.f15724a == null) {
            return;
        }
        Log.d(f15722f, "stop wakeup");
        this.f15724a.send(SpeechConstant.WAKEUP_STOP, null, null, 0, 0);
    }

    /* renamed from: f */
    public void m16961f() {
        m16965j();
        EventManager eventManager = this.f15724a;
        if (eventManager != null) {
            eventManager.unregisterListener(this.f15725b);
            this.f15724a = null;
        }
        f15723g = false;
    }
}
