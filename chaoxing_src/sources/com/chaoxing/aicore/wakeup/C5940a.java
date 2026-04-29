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
import com.chaoxing.aicore.config.C5689c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;
import p1010v6.C40662b;
import p734l5.C37324a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.wakeup.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5940a {

    /* renamed from: f */
    public static final String f17449f = "a";

    /* renamed from: g */
    public static boolean f17450g;

    /* renamed from: a */
    public EventManager f17451a;

    /* renamed from: b */
    public EventListener f17452b;

    /* renamed from: d */
    public C5689c f17454d;

    /* renamed from: c */
    public boolean f17453c = false;

    /* renamed from: e */
    public final Handler f17455e = new a(Looper.getMainLooper());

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
            int i11 = msg.what;
            if (msg.obj instanceof String) {
                Log.i(C5940a.f17449f, "message：" + msg.what + "__" + msg.obj);
            }
            if (i11 == 7001) {
                C5940a.this.m20219e();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: e */
    public final void m20219e() {
        this.f17453c = true;
        C37324a.m153572f().m153583l();
    }

    /* renamed from: c */
    public Map<String, Object> m20217c() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C5689c c5689c = this.f17454d;
        if (c5689c != null) {
            linkedHashMap.put("appid", c5689c.m19026a());
            linkedHashMap.put("key", this.f17454d.m19027b());
            linkedHashMap.put("secret", this.f17454d.m19028c());
        }
        return linkedHashMap;
    }

    /* renamed from: d */
    public boolean m20218d() {
        return this.f17453c;
    }

    /* renamed from: g */
    public void m20221g(boolean isWakeUp) {
        this.f17453c = isWakeUp;
    }

    /* renamed from: h */
    public void m20222h(Context context, C5689c mediaConfig) {
        if (f17450g) {
            Log.d(f17449f, "还未调用release()，请勿重复创建");
            return;
        }
        f17450g = true;
        this.f17454d = mediaConfig;
        this.f17452b = new C5942c(new C40662b(this.f17455e));
        EventManager eventManagerCreate = EventManagerFactory.create(context, "wp");
        this.f17451a = eventManagerCreate;
        eventManagerCreate.registerListener(this.f17452b);
    }

    /* renamed from: i */
    public void m20223i() {
        if (!f17450g || this.f17451a == null) {
            return;
        }
        Map<String, Object> mapM20217c = m20217c();
        mapM20217c.put(SpeechConstant.WP_WORDS_FILE, "assets:///WakeUp.bin");
        String string = new JSONObject((Map) mapM20217c).toString();
        Log.d(f17449f, "wakeup params(反馈请带上此行日志):" + string);
        this.f17451a.send(SpeechConstant.WAKEUP_START, string, null, 0, 0);
    }

    /* renamed from: j */
    public void m20224j() {
        if (!f17450g || this.f17451a == null) {
            return;
        }
        Log.d(f17449f, "stop wakeup");
        this.f17451a.send(SpeechConstant.WAKEUP_STOP, null, null, 0, 0);
    }

    /* renamed from: f */
    public void m20220f() {
        m20224j();
        EventManager eventManager = this.f17451a;
        if (eventManager != null) {
            eventManager.unregisterListener(this.f17452b);
            this.f17451a = null;
        }
        f17450g = false;
    }
}
