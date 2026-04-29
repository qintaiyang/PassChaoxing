package com.chaoxing.study.screencast.controllerpanel;

import android.os.Handler;
import android.util.Log;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.screencast.controllerpanel.been.ContentBody;
import com.chaoxing.study.screencast.controllerpanel.been.PanelBody;
import com.chaoxing.study.screencast.websocket.message.WSMessage;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import p1026vs.C40803i;
import p1133ys.C41761b;
import p1133ys.C41762c;
import ws.InterfaceC41232b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.screencast.controllerpanel.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24772c {

    /* renamed from: e */
    public static C24772c f94142e = null;

    /* renamed from: f */
    public static final String f94143f = "/topic/teacher/";

    /* renamed from: g */
    public static final String f94144g = "/websocketMessageSender/sendMessage2";

    /* renamed from: h */
    public static final String f94145h = "/topic/teacher/videoScreenPlayProgress_";

    /* renamed from: c */
    public b f94148c;

    /* renamed from: a */
    public Map<String, Object> f94146a = new HashMap();

    /* renamed from: b */
    public int f94147b = 0;

    /* renamed from: d */
    public InterfaceC41232b f94149d = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.controllerpanel.c$a */
    public class a implements InterfaceC41232b {
        public a() {
        }

        @Override // ws.InterfaceC41232b
        /* renamed from: a */
        public void mo101275a(C41762c c41762c) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.controllerpanel.c$b */
    public class b implements InterfaceC41232b {

        /* renamed from: a */
        public Handler f94151a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.study.screencast.controllerpanel.c$b$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ int val$duration;
            final /* synthetic */ int val$time;

            public a(int i11, int i12) {
                this.val$time = i11;
                this.val$duration = i12;
            }

            /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (this.val$time == this.val$duration) {
                    int i11 = C24772c.this.f94147b;
                    int i12 = this.val$time;
                    if (i11 != i12 && this.val$duration != 0) {
                        C24772c.this.f94147b = i12;
                        C24774e.m101290s().m101302x();
                    } else {
                        C24772c.this.f94147b = this.val$time;
                        C24774e.m101290s().m101291A(this.val$time, this.val$duration);
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public b(Handler handler) {
            this.f94151a = handler;
        }

        @Override // ws.InterfaceC41232b
        /* renamed from: a */
        public void mo101275a(C41762c c41762c) {
            if (c41762c == null) {
                return;
            }
            String strM168871a = c41762c.m168871a();
            try {
                if (C33960f.m137127c(strM168871a)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject(strM168871a);
                this.f94151a.post(new a(((int) Math.ceil(jSONObject.optDouble("time"))) * 1000, ((int) Math.ceil(jSONObject.optDouble("duration"))) * 1000));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: c */
    public static C24772c m101263c() {
        if (f94142e == null) {
            f94142e = new C24772c();
        }
        return f94142e;
    }

    /* renamed from: e */
    public void m101265e() {
        m101267g(ContentBody.OptType.CLOSE.ordinal());
    }

    /* renamed from: f */
    public void m101266f(long j11) {
        ContentBody contentBody = new ContentBody(ContentBody.OptType.DRAG.ordinal());
        contentBody.setTime(j11 / 1000);
        m101268h(new PanelBody(contentBody));
    }

    /* renamed from: g */
    public final void m101267g(int i11) {
        m101268h(new PanelBody(new ContentBody(i11)));
    }

    /* renamed from: i */
    public final void m101269i(String str, WSMessage<PanelBody> wSMessage) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C41761b.f151458f, wSMessage.getDestination());
            jSONObject.put(ConfigurationName.PING_PAYLOAD, wSMessage.getPayload().json());
            C40803i.m165725f().m165730h(new C41762c(str, jSONObject.toString()));
        } catch (Exception unused) {
        }
    }

    /* renamed from: j */
    public void m101270j() {
        m101267g(ContentBody.OptType.PLAY_PAUSE.ordinal());
    }

    /* renamed from: k */
    public void m101271k(String str) {
        ContentBody contentBody = new ContentBody(ContentBody.OptType.START.ordinal());
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        contentBody.setUrls(arrayList);
        m101268h(new PanelBody(contentBody));
    }

    /* renamed from: l */
    public void m101272l(Handler handler) {
        if (this.f94148c == null) {
            this.f94148c = new b(handler);
        }
        m101273m(this.f94149d, this.f94148c);
    }

    /* renamed from: n */
    public void m101274n() {
        if (this.f94146a == null) {
            return;
        }
        Log.i("unSubscribe:", "size:" + this.f94146a.size());
        for (String str : this.f94146a.keySet()) {
            C40803i.m165725f().m165733k(str, (InterfaceC41232b) this.f94146a.get(str));
        }
        this.f94146a.clear();
    }

    /* renamed from: d */
    public void m101264d() {
        m101274n();
        f94142e = null;
    }

    /* renamed from: h */
    public final void m101268h(PanelBody panelBody) {
        m101269i(f94144g, WSMessage.create("/topic/teacher/" + AccountManager.m97946E().m97969F().getPuid(), panelBody));
    }

    /* renamed from: m */
    public void m101273m(InterfaceC41232b interfaceC41232b, InterfaceC41232b interfaceC41232b2) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String str = "/topic/teacher/" + puid;
        C40803i.m165725f().m165732j(str, interfaceC41232b);
        if (!this.f94146a.containsKey(str)) {
            this.f94146a.put(str, interfaceC41232b);
        }
        String str2 = f94145h + puid;
        C40803i.m165725f().m165732j(str2, interfaceC41232b2);
        if (!this.f94146a.containsKey(str2)) {
            this.f94146a.put(str2, interfaceC41232b2);
        }
    }
}
