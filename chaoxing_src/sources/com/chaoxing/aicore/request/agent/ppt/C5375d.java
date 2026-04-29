package com.chaoxing.aicore.request.agent.ppt;

import androidx.annotation.WorkerThread;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.request.agent.bean.AgentResponse;
import com.chaoxing.android.log.o;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import p268l6.C6139c;
import p363u5.C7387p;
import retrofit2.C6807e0;
import retrofit2.InterfaceC6804d;
import retrofit2.InterfaceC6808f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.request.agent.ppt.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5375d {

    /* renamed from: f */
    public static final C5375d f15557f = new C5375d();

    /* renamed from: c */
    public Timer f15560c;

    /* renamed from: d */
    public TimerTask f15561d;

    /* renamed from: a */
    public final Map<String, C7387p> f15558a = new ConcurrentHashMap();

    /* renamed from: b */
    public final Map<String, InterfaceC6804d<?>> f15559b = new ConcurrentHashMap();

    /* renamed from: e */
    public final AtomicBoolean f15562e = new AtomicBoolean();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.agent.ppt.d$a */
    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C5375d.this.m16666l();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.agent.ppt.d$b */
    public class b implements InterfaceC6808f<AgentResponse<List<String>>> {

        /* renamed from: a */
        public final /* synthetic */ String f15563a;

        /* renamed from: b */
        public final /* synthetic */ C7387p f15564b;

        public b(final String val$taskId, final C7387p val$pptMessage) {
            this.f15563a = val$taskId;
            this.f15564b = val$pptMessage;
        }

        @Override // retrofit2.InterfaceC6808f
        /* renamed from: a */
        public void mo1968a(InterfaceC6804d<AgentResponse<List<String>>> call, Throwable throwable) {
            C5375d.this.f15559b.remove(this.f15563a);
            C5375d.m16659g().m16668n(this.f15563a);
            C5374c.m16648n(this.f15564b);
        }

        @Override // retrofit2.InterfaceC6808f
        /* renamed from: b */
        public void mo1969b(InterfaceC6804d<AgentResponse<List<String>>> call, C6807e0<AgentResponse<List<String>>> response) throws NoSuchAlgorithmException {
            C5375d.this.f15559b.remove(this.f15563a);
            if (!response.m22286g()) {
                C5374c.m16647m("export result failed", response);
                return;
            }
            if (response.m22282a() != null && response.m22282a().getCode() == 1) {
                C5375d.m16660j(this.f15563a, this.f15564b, response.m22282a());
                return;
            }
            C5375d.m16659g().m16668n(this.f15563a);
            C5374c.m16648n(this.f15564b);
            o oVarU = com.chaoxing.android.log.d.d().u();
            StringBuilder sb = new StringBuilder();
            sb.append("export result failed:");
            sb.append(response.m22282a() != null ? response.m22282a().getMessage() : "");
            oVarU.d(C5374c.f15552a, sb.toString());
        }
    }

    /* renamed from: e */
    public static void m16658e(C7387p message) throws NoSuchAlgorithmException {
        message.m24735E0(0);
        C5374c.m16641g(message);
    }

    /* renamed from: g */
    public static C5375d m16659g() {
        return f15557f;
    }

    /* renamed from: d */
    public void m16661d(String taskId, C7387p message) {
        boolean zIsEmpty = this.f15558a.isEmpty();
        this.f15558a.put(taskId, message);
        if (zIsEmpty) {
            m16669o(5000L, 5000L);
        }
    }

    /* renamed from: f */
    public boolean m16662f(String taskId) {
        return this.f15559b.containsKey(taskId);
    }

    /* renamed from: i */
    public C7387p m16664i(String taskId) {
        return this.f15558a.get(taskId);
    }

    /* renamed from: k */
    public boolean m16665k() {
        return this.f15562e.get();
    }

    @WorkerThread
    /* renamed from: l */
    public final void m16666l() {
        for (String str : this.f15558a.keySet()) {
            C7387p c7387p = this.f15558a.get(str);
            if (c7387p != null) {
                m16663h(str, c7387p);
            }
        }
    }

    /* renamed from: n */
    public C7387p m16668n(String taskId) {
        C7387p c7387pRemove = this.f15558a.remove(taskId);
        if (this.f15558a.isEmpty()) {
            m16670p();
        }
        return c7387pRemove;
    }

    /* renamed from: o */
    public final void m16669o(long delay, long period) {
        if (this.f15560c == null) {
            this.f15560c = new Timer();
            a aVar = new a();
            this.f15561d = aVar;
            this.f15560c.schedule(aVar, delay, period);
        }
        this.f15562e.set(true);
    }

    /* renamed from: p */
    public final void m16670p() {
        TimerTask timerTask = this.f15561d;
        if (timerTask != null) {
            timerTask.cancel();
            this.f15561d = null;
        }
        Timer timer = this.f15560c;
        if (timer != null) {
            timer.cancel();
            this.f15560c = null;
        }
        this.f15562e.set(false);
    }

    /* renamed from: j */
    public static void m16660j(String taskId, C7387p message, AgentResponse<List<String>> response) throws NoSuchAlgorithmException {
        List<String> data = response.getData();
        if (data != null && !data.isEmpty()) {
            m16659g().m16668n(taskId);
            String str = data.get(0);
            message.m24731A0().setDownloadUrl(str);
            message.m24731A0().setCreateState(1);
            if (message.m24739z0()) {
                m16658e(message);
            }
            MessageCenter.m16064q().m16069E(message, new MessageSetting());
            com.chaoxing.android.log.d.d().u().d(C5374c.f15552a, "export result:" + str);
        }
    }

    /* renamed from: h */
    public void m16663h(String taskId, C7387p pptMessage) {
        InterfaceC6804d<AgentResponse<List<String>>> interfaceC6804dM20620b = C6139c.m20620b(pptMessage.m24731A0().getExportTaskKey());
        interfaceC6804dM20620b.mo22261i(new b(taskId, pptMessage));
        this.f15559b.put(taskId, interfaceC6804dM20620b);
    }

    /* renamed from: m */
    public void m16667m() {
        m16670p();
        this.f15558a.clear();
        Iterator<String> it = this.f15559b.keySet().iterator();
        while (it.hasNext()) {
            InterfaceC6804d<?> interfaceC6804dRemove = this.f15559b.remove(it.next());
            if (interfaceC6804dRemove != null) {
                interfaceC6804dRemove.cancel();
            }
        }
    }
}
