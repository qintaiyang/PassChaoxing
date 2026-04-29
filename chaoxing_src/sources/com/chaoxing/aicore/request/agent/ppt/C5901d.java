package com.chaoxing.aicore.request.agent.ppt;

import androidx.annotation.WorkerThread;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.request.agent.bean.AgentResponse;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import p735l6.C37335c;
import p978u5.C40457p;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.request.agent.ppt.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5901d {

    /* renamed from: f */
    public static final C5901d f17284f = new C5901d();

    /* renamed from: c */
    public Timer f17287c;

    /* renamed from: d */
    public TimerTask f17288d;

    /* renamed from: a */
    public final Map<String, C40457p> f17285a = new ConcurrentHashMap();

    /* renamed from: b */
    public final Map<String, InterfaceC39530d<?>> f17286b = new ConcurrentHashMap();

    /* renamed from: e */
    public final AtomicBoolean f17289e = new AtomicBoolean();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.agent.ppt.d$a */
    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C5901d.this.m19925l();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.agent.ppt.d$b */
    public class b implements InterfaceC39534f<AgentResponse<List<String>>> {

        /* renamed from: a */
        public final /* synthetic */ String f17290a;

        /* renamed from: b */
        public final /* synthetic */ C40457p f17291b;

        public b(final String val$taskId, final C40457p val$pptMessage) {
            this.f17290a = val$taskId;
            this.f17291b = val$pptMessage;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<AgentResponse<List<String>>> call, Throwable throwable) {
            C5901d.this.f17286b.remove(this.f17290a);
            C5901d.m19918g().m19927n(this.f17290a);
            C5900c.m19907n(this.f17291b);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<AgentResponse<List<String>>> call, C39533e0<AgentResponse<List<String>>> response) throws NoSuchAlgorithmException {
            C5901d.this.f17286b.remove(this.f17290a);
            if (!response.m160417g()) {
                C5900c.m19906m("export result failed", response);
                return;
            }
            if (response.m160413a() != null && response.m160413a().getCode() == 1) {
                C5901d.m19919j(this.f17290a, this.f17291b, response.m160413a());
                return;
            }
            C5901d.m19918g().m19927n(this.f17290a);
            C5900c.m19907n(this.f17291b);
            AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("export result failed:");
            sb2.append(response.m160413a() != null ? response.m160413a().getMessage() : "");
            abstractC6346oM23008u.mo22905d(C5900c.f17279a, sb2.toString());
        }
    }

    /* renamed from: e */
    public static void m19917e(C40457p message) throws NoSuchAlgorithmException {
        message.m164513E0(0);
        C5900c.m19900g(message);
    }

    /* renamed from: g */
    public static C5901d m19918g() {
        return f17284f;
    }

    /* renamed from: d */
    public void m19920d(String taskId, C40457p message) {
        boolean zIsEmpty = this.f17285a.isEmpty();
        this.f17285a.put(taskId, message);
        if (zIsEmpty) {
            m19928o(5000L, 5000L);
        }
    }

    /* renamed from: f */
    public boolean m19921f(String taskId) {
        return this.f17286b.containsKey(taskId);
    }

    /* renamed from: i */
    public C40457p m19923i(String taskId) {
        return this.f17285a.get(taskId);
    }

    /* renamed from: k */
    public boolean m19924k() {
        return this.f17289e.get();
    }

    @WorkerThread
    /* renamed from: l */
    public final void m19925l() {
        for (String str : this.f17285a.keySet()) {
            C40457p c40457p = this.f17285a.get(str);
            if (c40457p != null) {
                m19922h(str, c40457p);
            }
        }
    }

    /* renamed from: n */
    public C40457p m19927n(String taskId) {
        C40457p c40457pRemove = this.f17285a.remove(taskId);
        if (this.f17285a.isEmpty()) {
            m19929p();
        }
        return c40457pRemove;
    }

    /* renamed from: o */
    public final void m19928o(long delay, long period) {
        if (this.f17287c == null) {
            this.f17287c = new Timer();
            a aVar = new a();
            this.f17288d = aVar;
            this.f17287c.schedule(aVar, delay, period);
        }
        this.f17289e.set(true);
    }

    /* renamed from: p */
    public final void m19929p() {
        TimerTask timerTask = this.f17288d;
        if (timerTask != null) {
            timerTask.cancel();
            this.f17288d = null;
        }
        Timer timer = this.f17287c;
        if (timer != null) {
            timer.cancel();
            this.f17287c = null;
        }
        this.f17289e.set(false);
    }

    /* renamed from: j */
    public static void m19919j(String taskId, C40457p message, AgentResponse<List<String>> response) throws NoSuchAlgorithmException {
        List<String> data = response.getData();
        if (data != null && !data.isEmpty()) {
            m19918g().m19927n(taskId);
            String str = data.get(0);
            message.m164509A0().setDownloadUrl(str);
            message.m164509A0().setCreateState(1);
            if (message.m164517z0()) {
                m19917e(message);
            }
            MessageCenter.m19324q().m19329E(message, new MessageSetting());
            C6335d.m22919d().m23008u().mo22905d(C5900c.f17279a, "export result:" + str);
        }
    }

    /* renamed from: h */
    public void m19922h(String taskId, C40457p pptMessage) {
        InterfaceC39530d<AgentResponse<List<String>>> interfaceC39530dM153599b = C37335c.m153599b(pptMessage.m164509A0().getExportTaskKey());
        interfaceC39530dM153599b.mo160392i(new b(taskId, pptMessage));
        this.f17286b.put(taskId, interfaceC39530dM153599b);
    }

    /* renamed from: m */
    public void m19926m() {
        m19929p();
        this.f17285a.clear();
        Iterator<String> it = this.f17286b.keySet().iterator();
        while (it.hasNext()) {
            InterfaceC39530d<?> interfaceC39530dRemove = this.f17286b.remove(it.next());
            if (interfaceC39530dRemove != null) {
                interfaceC39530dRemove.cancel();
            }
        }
    }
}
