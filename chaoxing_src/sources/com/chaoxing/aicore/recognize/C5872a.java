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
import com.chaoxing.aicommon.utils.C5664i;
import com.chaoxing.aicore.config.C5689c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;
import p006a5.C0092b;
import p616h6.C33556b;
import p734l5.C37324a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.recognize.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5872a {

    /* renamed from: h */
    public static final String f17166h = "a";

    /* renamed from: i */
    public static boolean f17167i;

    /* renamed from: a */
    public EventManager f17168a;

    /* renamed from: b */
    public EventListener f17169b;

    /* renamed from: e */
    public C5689c f17172e;

    /* renamed from: c */
    public boolean f17170c = false;

    /* renamed from: d */
    public boolean f17171d = false;

    /* renamed from: f */
    public final Handler f17173f = new a(Looper.getMainLooper());

    /* renamed from: g */
    public int f17174g = 0;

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
            int i11 = msg.what;
            if (msg.obj instanceof String) {
                Log.i(C5872a.f17166h, "message：" + msg.what + "__" + msg.obj);
            }
            if (i11 == 2) {
                C5872a.this.f17170c = false;
                C5872a.this.f17171d = false;
            } else if (i11 == 3) {
                C5872a.this.f17174g = 0;
            } else {
                if (i11 == 4) {
                    C5872a.this.f17170c = true;
                } else if (i11 != 5 && i11 != 6) {
                    if (i11 != 11) {
                        if (i11 == 6001) {
                            C5872a.this.f17170c = false;
                            C5664i.m18857k(C0092b.m378f().m385g(), "当前网络状态不佳，请更换网络或使用手动输入功能").m18874s();
                            C37324a.m153572f().m153579h();
                        } else if (i11 == 6002 && !C5872a.this.f17171d) {
                            C37324a.m153572f().m153579h();
                            C5872a.this.f17171d = false;
                        }
                    } else {
                        int i12 = msg.arg1;
                        if (C5872a.this.m19688i(i12, ((Integer) msg.obj).intValue())) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        C37324a.m153572f().m153582k(i12);
                    }
                }
                Object obj = msg.obj;
                if (obj instanceof C5874c) {
                    C5872a.this.m19691l((C5874c) obj);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: h */
    public void m19687h() {
        String str = f17166h;
        Log.i(str, "取消识别");
        if (!f17167i) {
            Log.e(str, "no init");
            return;
        }
        EventManager eventManager = this.f17168a;
        if (eventManager != null) {
            eventManager.send("asr.cancel", "", null, 0, 0);
        }
    }

    /* renamed from: i */
    public final boolean m19688i(int volumePercent, int volume) {
        if (volumePercent < 15 || volume < 500) {
            this.f17174g++;
        } else {
            this.f17174g = 0;
        }
        if (this.f17174g <= 25) {
            return false;
        }
        this.f17174g = 0;
        C37324a.m153572f().m153579h();
        return true;
    }

    /* renamed from: j */
    public Map<String, Object> m19689j() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C5689c c5689c = this.f17172e;
        if (c5689c != null) {
            linkedHashMap.put("appid", c5689c.m19026a());
            linkedHashMap.put("key", this.f17172e.m19027b());
            linkedHashMap.put("secret", this.f17172e.m19028c());
        }
        return linkedHashMap;
    }

    /* renamed from: k */
    public boolean m19690k() {
        return this.f17170c;
    }

    /* renamed from: m */
    public void m19692m() {
        if (this.f17168a == null) {
            return;
        }
        m19687h();
        this.f17168a.unregisterListener(this.f17169b);
        this.f17168a = null;
        f17167i = false;
    }

    /* renamed from: n */
    public void m19693n(Context context, C5689c mediaConfig) {
        if (f17167i) {
            Log.d(f17166h, "还未调用release()，请勿重复创建");
            return;
        }
        f17167i = true;
        this.f17172e = mediaConfig;
        this.f17169b = new C5873b(new C33556b(this.f17173f));
        EventManager eventManagerCreate = EventManagerFactory.create(context, "asr");
        this.f17168a = eventManagerCreate;
        if (eventManagerCreate != null) {
            eventManagerCreate.registerListener(this.f17169b);
        }
    }

    /* renamed from: o */
    public void m19694o() {
        if (!f17167i || this.f17168a == null) {
            return;
        }
        Map<String, Object> mapM19689j = m19689j();
        mapM19689j.put(SpeechConstant.ACCEPT_AUDIO_VOLUME, Boolean.TRUE);
        mapM19689j.put(SpeechConstant.BDS_ASR_ENABLE_LONG_SPEECH, Boolean.FALSE);
        mapM19689j.put("pid", 1537);
        mapM19689j.put(SpeechConstant.AUDIO_MILLS, 0);
        m19687h();
        if (!f17167i) {
            Log.e(f17166h, "no init");
            return;
        }
        if (this.f17168a != null) {
            String string = new JSONObject((Map) mapM19689j).toString();
            Log.i(f17166h + ".Debug", "识别参数（反馈请带上此行日志）" + string);
            this.f17168a.send(SpeechConstant.ASR_START, string, null, 0, 0);
        }
    }

    /* renamed from: p */
    public void m19695p() {
        String str = f17166h;
        Log.i(str, "停止录音");
        if (!f17167i || this.f17168a == null) {
            return;
        }
        Log.i(str, "stop recognize");
        this.f17168a.send(SpeechConstant.ASR_STOP, "", null, 0, 0);
    }

    /* renamed from: l */
    public final void m19691l(C5874c result) {
        if (result.m19705c() == 0) {
            this.f17171d = true;
            String strM19703a = result.m19703a();
            String str = f17166h;
            Log.d(str, "reg::" + strM19703a);
            String strReplaceAll = strM19703a.replaceAll("[\\p{Punct}]$", "").replaceAll("小心小心", "小星小星");
            if ((result.m19715m() || result.m19713k()) && !TextUtils.isEmpty(strReplaceAll)) {
                C37324a.m153572f().m153581j(strReplaceAll, false);
            }
            if (result.m19713k()) {
                Log.d(str, System.currentTimeMillis() + "final::");
                if (strReplaceAll.length() == 4 && C37324a.m153572f().m153578g()) {
                    this.f17170c = false;
                    C37324a.m153572f().m153583l();
                } else {
                    C37324a.m153572f().m153581j(strReplaceAll, true);
                }
            }
        }
    }
}
