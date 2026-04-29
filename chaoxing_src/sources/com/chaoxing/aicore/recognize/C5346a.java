package com.chaoxing.aicore.recognize;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.baidu.speech.EventListener;
import com.baidu.speech.EventManager;
import com.baidu.speech.EventManagerFactory;
import com.baidu.speech.asr.SpeechConstant;
import com.chaoxing.aicommon.utils.C5138i;
import com.chaoxing.aicore.config.C5163c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;
import p228h6.C5987b;
import p267l5.C6133a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.recognize.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5346a {

    /* renamed from: h */
    public static final String f15439h = "a";

    /* renamed from: i */
    public static boolean f15440i;

    /* renamed from: a */
    public EventManager f15441a;

    /* renamed from: b */
    public EventListener f15442b;

    /* renamed from: e */
    public C5163c f15445e;

    /* renamed from: c */
    public boolean f15443c = false;

    /* renamed from: d */
    public boolean f15444d = false;

    /* renamed from: f */
    public final Handler f15446f = new a(Looper.getMainLooper());

    /* renamed from: g */
    public int f15447g = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aicore.recognize.a$a */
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
                Log.i(C5346a.f15439h, "message：" + msg.what + "__" + msg.obj);
            }
            if (i9 == 2) {
                C5346a.this.f15443c = false;
                C5346a.this.f15444d = false;
            } else if (i9 == 3) {
                C5346a.this.f15447g = 0;
            } else {
                if (i9 == 4) {
                    C5346a.this.f15443c = true;
                } else if (i9 != 5 && i9 != 6) {
                    if (i9 != 11) {
                        if (i9 == 6001) {
                            C5346a.this.f15443c = false;
                            C5138i.m15597k(a5.b.f().g(), "当前网络状态不佳，请更换网络或使用手动输入功能").m15614s();
                            C6133a.m20597f().m20604h();
                        } else if (i9 == 6002 && !C5346a.this.f15444d) {
                            C6133a.m20597f().m20604h();
                            C5346a.this.f15444d = false;
                        }
                    } else {
                        int i10 = msg.arg1;
                        if (C5346a.this.m16428i(i10, ((Integer) msg.obj).intValue())) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        C6133a.m20597f().m20607k(i10);
                    }
                }
                Object obj = msg.obj;
                if (obj instanceof C5348c) {
                    C5346a.this.m16431l((C5348c) obj);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: h */
    public void m16427h() {
        String str = f15439h;
        Log.i(str, "取消识别");
        if (!f15440i) {
            Log.e(str, "no init");
            return;
        }
        EventManager eventManager = this.f15441a;
        if (eventManager != null) {
            eventManager.send("asr.cancel", "", null, 0, 0);
        }
    }

    /* renamed from: i */
    public final boolean m16428i(int volumePercent, int volume) {
        if (volumePercent < 15 || volume < 500) {
            this.f15447g++;
        } else {
            this.f15447g = 0;
        }
        if (this.f15447g <= 25) {
            return false;
        }
        this.f15447g = 0;
        C6133a.m20597f().m20604h();
        return true;
    }

    /* renamed from: j */
    public Map<String, Object> m16429j() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C5163c c5163c = this.f15445e;
        if (c5163c != null) {
            linkedHashMap.put(SpeechConstant.APP_ID, c5163c.m15766a());
            linkedHashMap.put("key", this.f15445e.m15767b());
            linkedHashMap.put(SpeechConstant.SECRET, this.f15445e.m15768c());
        }
        return linkedHashMap;
    }

    /* renamed from: k */
    public boolean m16430k() {
        return this.f15443c;
    }

    /* renamed from: m */
    public void m16432m() {
        if (this.f15441a == null) {
            return;
        }
        m16427h();
        this.f15441a.unregisterListener(this.f15442b);
        this.f15441a = null;
        f15440i = false;
    }

    /* renamed from: n */
    public void m16433n(Context context, C5163c mediaConfig) {
        if (f15440i) {
            Log.d(f15439h, "还未调用release()，请勿重复创建");
            return;
        }
        f15440i = true;
        this.f15445e = mediaConfig;
        this.f15442b = new C5347b(new C5987b(this.f15446f));
        EventManager eventManagerCreate = EventManagerFactory.create(context, "asr");
        this.f15441a = eventManagerCreate;
        if (eventManagerCreate != null) {
            eventManagerCreate.registerListener(this.f15442b);
        }
    }

    /* renamed from: o */
    public void m16434o() {
        if (!f15440i || this.f15441a == null) {
            return;
        }
        Map<String, Object> mapM16429j = m16429j();
        mapM16429j.put(SpeechConstant.ACCEPT_AUDIO_VOLUME, Boolean.TRUE);
        mapM16429j.put(SpeechConstant.BDS_ASR_ENABLE_LONG_SPEECH, Boolean.FALSE);
        mapM16429j.put("pid", 1537);
        mapM16429j.put(SpeechConstant.AUDIO_MILLS, 0);
        m16427h();
        if (!f15440i) {
            Log.e(f15439h, "no init");
            return;
        }
        if (this.f15441a != null) {
            String string = new JSONObject(mapM16429j).toString();
            Log.i(f15439h + ".Debug", "识别参数（反馈请带上此行日志）" + string);
            this.f15441a.send(SpeechConstant.ASR_START, string, null, 0, 0);
        }
    }

    /* renamed from: p */
    public void m16435p() {
        String str = f15439h;
        Log.i(str, "停止录音");
        if (!f15440i || this.f15441a == null) {
            return;
        }
        Log.i(str, "stop recognize");
        this.f15441a.send(SpeechConstant.ASR_STOP, "", null, 0, 0);
    }

    /* renamed from: l */
    public final void m16431l(C5348c result) {
        if (result.m16445c() == 0) {
            this.f15444d = true;
            String strM16443a = result.m16443a();
            String str = f15439h;
            Log.d(str, "reg::" + strM16443a);
            String strReplaceAll = strM16443a.replaceAll("[\\p{Punct}]$", "").replaceAll("小心小心", "小星小星");
            if ((result.m16455m() || result.m16453k()) && !TextUtils.isEmpty(strReplaceAll)) {
                C6133a.m20597f().m20606j(strReplaceAll, false);
            }
            if (result.m16453k()) {
                Log.d(str, System.currentTimeMillis() + "final::");
                if (strReplaceAll.length() == 4 && C6133a.m20597f().m20603g()) {
                    this.f15443c = false;
                    C6133a.m20597f().m20608l();
                } else {
                    C6133a.m20597f().m20606j(strReplaceAll, true);
                }
            }
        }
    }
}
