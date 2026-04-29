package com.chaoxing.mobile.mobileoa.schedule;

import ae.C0133a;
import android.content.Context;
import android.os.Handler;
import ax.C2815a;
import com.chaoxing.mobile.util.C22766f;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.google.gson.Gson;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32535s;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONObject;
import p746lm.InterfaceC37479e;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.mobileoa.schedule.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17265q {

    /* renamed from: a */
    public static final int f61764a = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.q$a */
    public class a implements InterfaceC39534f<ScheduleServerResult> {

        /* renamed from: a */
        public final /* synthetic */ Context f61765a;

        /* renamed from: b */
        public final /* synthetic */ ScheduleInfo f61766b;

        public a(final Context val$context, final ScheduleInfo val$scheduleInfo) {
            this.f61765a = val$context;
            this.f61766b = val$scheduleInfo;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<ScheduleServerResult> call, C39533e0<ScheduleServerResult> response) {
            ScheduleServerResult scheduleServerResultM160413a;
            if (response.m160417g() && (scheduleServerResultM160413a = response.m160413a()) != null && scheduleServerResultM160413a.getResult() == 1) {
                C17255g.m66790i(this.f61765a).m66816Z(this.f61766b.getCid(), C26115u.m106807G(scheduleServerResultM160413a.getData()));
                C17255g.m66790i(this.f61765a).m66818a0(this.f61766b.getCid(), 0);
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<ScheduleServerResult> call, Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.q$b */
    public class b implements InterfaceC39534f<ScheduleServerResult> {

        /* renamed from: a */
        public final /* synthetic */ Context f61767a;

        /* renamed from: b */
        public final /* synthetic */ ScheduleInfo f61768b;

        public b(final Context val$context, final ScheduleInfo val$scheduleInfo) {
            this.f61767a = val$context;
            this.f61768b = val$scheduleInfo;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<ScheduleServerResult> call, C39533e0<ScheduleServerResult> response) {
            ScheduleServerResult scheduleServerResultM160413a;
            if (response.m160417g() && (scheduleServerResultM160413a = response.m160413a()) != null && scheduleServerResultM160413a.result == 1) {
                C17255g.m66790i(this.f61767a).m66824e(this.f61768b.getCid());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<ScheduleServerResult> call, Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.q$c */
    public class c implements InterfaceC39534f<ScheduleServerResult> {

        /* renamed from: a */
        public final /* synthetic */ Context f61769a;

        /* renamed from: b */
        public final /* synthetic */ ScheduleInfo f61770b;

        public c(final Context val$context, final ScheduleInfo val$scheduleInfo) {
            this.f61769a = val$context;
            this.f61770b = val$scheduleInfo;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<ScheduleServerResult> call, C39533e0<ScheduleServerResult> response) {
            boolean z11;
            if (response.m160417g()) {
                ScheduleServerResult scheduleServerResultM160413a = response.m160413a();
                boolean z12 = true;
                if (scheduleServerResultM160413a != null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (scheduleServerResultM160413a.result != 1) {
                    z12 = false;
                }
                if (z11 & z12) {
                    C17255g.m66790i(this.f61769a).m66818a0(this.f61770b.getCid(), 0);
                }
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<ScheduleServerResult> call, Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.q$d */
    public class d implements InterfaceC39534f<ScheduleServerResult> {

        /* renamed from: a */
        public final /* synthetic */ Context f61771a;

        /* renamed from: b */
        public final /* synthetic */ ScheduleLabelInfo f61772b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC17251c f61773c;

        public d(final Context val$context, final ScheduleLabelInfo val$labelInfo, final InterfaceC17251c val$newLabelServerListener) {
            this.f61771a = val$context;
            this.f61772b = val$labelInfo;
            this.f61773c = val$newLabelServerListener;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<ScheduleServerResult> call, C39533e0<ScheduleServerResult> response) {
            ScheduleServerResult scheduleServerResultM160413a;
            if (response.m160417g() && (scheduleServerResultM160413a = response.m160413a()) != null && scheduleServerResultM160413a.result == 1) {
                ServerLabelData serverLabelData = (ServerLabelData) C0133a.m637b(scheduleServerResultM160413a.data, ServerLabelData.class);
                C17255g.m66790i(this.f61771a).m66807Q(this.f61772b.getCid(), serverLabelData.getId());
                C17255g.m66790i(this.f61771a).m66809S(this.f61772b.getCid(), 0);
                this.f61773c.mo66780b(serverLabelData.getId());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<ScheduleServerResult> call, Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.q$e */
    public class e implements InterfaceC39534f<ScheduleServerResult> {

        /* renamed from: a */
        public final /* synthetic */ Context f61774a;

        /* renamed from: b */
        public final /* synthetic */ ScheduleLabelInfo f61775b;

        /* renamed from: c */
        public final /* synthetic */ List f61776c;

        public e(final Context val$context, final ScheduleLabelInfo val$labelInfo, final List val$infos) {
            this.f61774a = val$context;
            this.f61775b = val$labelInfo;
            this.f61776c = val$infos;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<ScheduleServerResult> call, Throwable throwable) {
            if (C22766f.m91330a(this.f61776c)) {
                return;
            }
            for (int i11 = 0; i11 < this.f61776c.size(); i11++) {
                if (C17255g.m66790i(this.f61774a).m66840v(((ScheduleInfo) this.f61776c.get(i11)).getCid()) == 0) {
                    C17255g.m66790i(this.f61774a).m66818a0(((ScheduleInfo) this.f61776c.get(i11)).getCid(), 2);
                }
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<ScheduleServerResult> call, C39533e0<ScheduleServerResult> response) {
            if (response.m160417g()) {
                ScheduleServerResult scheduleServerResultM160413a = response.m160413a();
                if (scheduleServerResultM160413a != null && scheduleServerResultM160413a.result == 1) {
                    C17255g.m66790i(this.f61774a).m66821c(this.f61775b.getCid());
                    if (!C22766f.m91330a(this.f61776c)) {
                        for (int i11 = 0; i11 < this.f61776c.size(); i11++) {
                            if (C17255g.m66790i(this.f61774a).m66840v(((ScheduleInfo) this.f61776c.get(i11)).getCid()) == 0) {
                                C17255g.m66790i(this.f61774a).m66818a0(((ScheduleInfo) this.f61776c.get(i11)).getCid(), 0);
                            }
                        }
                        return;
                    }
                    return;
                }
                if (scheduleServerResultM160413a != null && scheduleServerResultM160413a.result == 0 && !C22766f.m91330a(this.f61776c)) {
                    for (int i12 = 0; i12 < this.f61776c.size(); i12++) {
                        if (C17255g.m66790i(this.f61774a).m66840v(((ScheduleInfo) this.f61776c.get(i12)).getCid()) == 0) {
                            C17255g.m66790i(this.f61774a).m66818a0(((ScheduleInfo) this.f61776c.get(i12)).getCid(), 2);
                        }
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.q$f */
    public class f implements InterfaceC39534f<ScheduleServerResult> {

        /* renamed from: a */
        public final /* synthetic */ Context f61777a;

        /* renamed from: b */
        public final /* synthetic */ String f61778b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.mobileoa.schedule.q$f$a */
        public class a extends C2815a<List<ServerScheduleData>> {
            public a() {
            }
        }

        public f(final Context val$context, final String val$currentAccount) {
            this.f61777a = val$context;
            this.f61778b = val$currentAccount;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<ScheduleServerResult> call, C39533e0<ScheduleServerResult> response) {
            ScheduleServerResult scheduleServerResultM160413a;
            if (response.m160417g() && (scheduleServerResultM160413a = response.m160413a()) != null && scheduleServerResultM160413a.getResult() == 1) {
                for (ServerScheduleData serverScheduleData : (List) C0133a.m638c(scheduleServerResultM160413a.getData(), new a().m2969g())) {
                    C17255g.m66790i(this.f61777a).m66816Z(serverScheduleData.getcId(), serverScheduleData.getId());
                    C17255g.m66790i(this.f61777a).m66818a0(serverScheduleData.getcId(), 0);
                }
                C17255g.m66790i(this.f61777a).m66804N(this.f61778b);
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<ScheduleServerResult> call, Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.q$g */
    public class g implements InterfaceC39534f<ScheduleServerResult> {

        /* renamed from: a */
        public final /* synthetic */ Context f61780a;

        /* renamed from: b */
        public final /* synthetic */ String f61781b;

        /* renamed from: c */
        public final /* synthetic */ Handler f61782c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC17269u f61783d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.mobileoa.schedule.q$g$a */
        public class a extends C2815a<List<ServerLabelData>> {
            public a() {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.mobileoa.schedule.q$g$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                g.this.f61783d.mo66753b();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public g(final Context val$context, final String val$currentAccount, final Handler val$mainHandler, final InterfaceC17269u val$loaderListener) {
            this.f61780a = val$context;
            this.f61781b = val$currentAccount;
            this.f61782c = val$mainHandler;
            this.f61783d = val$loaderListener;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<ScheduleServerResult> call, C39533e0<ScheduleServerResult> response) {
            ScheduleServerResult scheduleServerResultM160413a;
            if (response.m160417g() && (scheduleServerResultM160413a = response.m160413a()) != null && scheduleServerResultM160413a.getResult() == 1) {
                for (ServerLabelData serverLabelData : (List) C0133a.m638c(scheduleServerResultM160413a.getData(), new a().m2969g())) {
                    C17255g.m66790i(this.f61780a).m66808R(serverLabelData.getLabelName(), this.f61781b, serverLabelData.getId());
                    C17255g.m66790i(this.f61780a).m66810T(serverLabelData.getLabelName(), this.f61781b, 0);
                    C17255g.m66790i(this.f61780a).m66822c0(serverLabelData.getLabelName(), serverLabelData.getId(), this.f61781b);
                }
                C17255g.m66790i(this.f61780a).m66803M(this.f61781b);
                this.f61782c.post(new b());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<ScheduleServerResult> call, Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.q$h */
    public class h implements InterfaceC39534f<ScheduleServerResult> {

        /* renamed from: a */
        public final /* synthetic */ Context f61785a;

        /* renamed from: b */
        public final /* synthetic */ String f61786b;

        /* renamed from: c */
        public final /* synthetic */ Handler f61787c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC17269u f61788d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.mobileoa.schedule.q$h$a */
        public class a extends C2815a<List<ServerScheduleData>> {
            public a() {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.mobileoa.schedule.q$h$b */
        public class b extends C2815a<List<ServerLabelData>> {
            public b() {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.mobileoa.schedule.q$h$c */
        public class c implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                h.this.f61788d.mo66753b();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.mobileoa.schedule.q$h$d */
        public class d implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public d() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                h.this.f61788d.mo66752a();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.mobileoa.schedule.q$h$e */
        public class e implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public e() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                h.this.f61788d.mo66752a();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public h(final Context val$context, final String val$uid, final Handler val$mainHandler, final InterfaceC17269u val$loaderListener) {
            this.f61785a = val$context;
            this.f61786b = val$uid;
            this.f61787c = val$mainHandler;
            this.f61788d = val$loaderListener;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<ScheduleServerResult> call, Throwable throwable) {
            this.f61787c.post(new e());
        }

        /* JADX WARN: Removed duplicated region for block: B:32:0x0098  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x0153  */
        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo849b(InterfaceC39530d<ScheduleServerResult> call, C39533e0<ScheduleServerResult> response) throws Throwable {
            String string;
            String string2;
            String str = "";
            if (response.m160417g()) {
                ScheduleServerResult scheduleServerResultM160413a = response.m160413a();
                if (scheduleServerResultM160413a == null || scheduleServerResultM160413a.getResult() != 1) {
                    if (scheduleServerResultM160413a == null || scheduleServerResultM160413a.getResult() != 0) {
                        return;
                    }
                    this.f61787c.post(new d());
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(scheduleServerResultM160413a.getData());
                    string2 = jSONObject.has("todos") ? jSONObject.getString("todos") : "";
                    try {
                        string = jSONObject.has("labels") ? jSONObject.getString("labels") : "";
                        try {
                            long j11 = jSONObject.has("pullTime") ? jSONObject.getLong("pullTime") : 0L;
                            C22775j0.m91371j(this.f61785a, this.f61786b + "-SchedulePullFlag", j11 + "");
                        } catch (Exception unused) {
                            str = string2;
                            string2 = str;
                            while (r8.hasNext()) {
                            }
                            while (r8.hasNext()) {
                            }
                            this.f61787c.post(new c());
                        }
                    } catch (Exception unused2) {
                        string = "";
                    }
                } catch (Exception unused3) {
                    string = "";
                }
                for (ServerScheduleData serverScheduleData : (List) C0133a.m638c(string2, new a().m2969g())) {
                    try {
                        if (!C26117w.m106865q(serverScheduleData.getContent())) {
                            new ScheduleInfo();
                            ScheduleInfo scheduleInfo = (ScheduleInfo) C0133a.m637b(serverScheduleData.getContent(), ScheduleInfo.class);
                            scheduleInfo.setSid(serverScheduleData.getId());
                            boolean zM66839u = C17255g.m66790i(this.f61785a).m66839u(serverScheduleData.getId());
                            ScheduleInfo scheduleInfoM66835q = C17255g.m66790i(this.f61785a).m66835q(serverScheduleData.getId());
                            if (!zM66839u && serverScheduleData.getIsDeleted() == 0) {
                                C17255g.m66790i(this.f61785a).m66818a0(C17266r.m66897e(this.f61785a).m66904h(this.f61785a, scheduleInfo).getCid(), 0);
                            } else if (zM66839u && serverScheduleData.getIsDeleted() == 1) {
                                C17266r.m66897e(this.f61785a).m66901d(scheduleInfoM66835q);
                            } else if (zM66839u && serverScheduleData.getIsDeleted() == 0 && scheduleInfoM66835q.getDoType() == 0 && serverScheduleData.getDoType() == 2) {
                                scheduleInfo.setCid(scheduleInfoM66835q.getCid());
                                C17266r.m66897e(this.f61785a).m66906j(scheduleInfo);
                            }
                        }
                    } catch (Exception unused4) {
                    }
                }
                for (ServerLabelData serverLabelData : (List) C0133a.m638c(string, new b().m2969g())) {
                    try {
                        if (!C26117w.m106865q(serverLabelData.getContent())) {
                            new ScheduleLabelInfo();
                            ScheduleLabelInfo scheduleLabelInfo = (ScheduleLabelInfo) C0133a.m637b(serverLabelData.getContent(), ScheduleLabelInfo.class);
                            scheduleLabelInfo.setSid(serverLabelData.getId());
                            boolean zM66829k = C17255g.m66790i(this.f61785a).m66829k(this.f61786b, serverLabelData.getLabelName());
                            ScheduleLabelInfo scheduleLabelInfoM66837s = C17255g.m66790i(this.f61785a).m66837s(serverLabelData.getLabelName(), this.f61786b);
                            if (!zM66829k && serverLabelData.getIsDeleted() == 0) {
                                C17255g.m66790i(this.f61785a).m66809S(C17255g.m66790i(this.f61785a).m66802L(scheduleLabelInfo), 0);
                            } else if (zM66829k && serverLabelData.getIsDeleted() == 1 && scheduleLabelInfoM66837s.getDoType() != 1) {
                                C17255g.m66790i(this.f61785a).m66826g(scheduleLabelInfoM66837s, this.f61786b);
                            } else if (zM66829k && serverLabelData.getIsDeleted() == 0) {
                                C17255g.m66790i(this.f61785a).m66808R(serverLabelData.getLabelName(), this.f61786b, serverLabelData.getId());
                                C17255g.m66790i(this.f61785a).m66822c0(serverLabelData.getLabelName(), serverLabelData.getId(), this.f61786b);
                            }
                        }
                    } catch (Exception unused5) {
                    }
                }
                this.f61787c.post(new c());
            }
        }
    }

    /* renamed from: a */
    public static void m66889a(Context context, ScheduleLabelInfo labelInfo, InterfaceC17251c newLabelServerListener) {
        if (labelInfo == null) {
            return;
        }
        String str = System.currentTimeMillis() + "";
        String account = labelInfo.getAccount();
        String strM66935a = C17271w.m66935a(str, account);
        String puid = AccountManager.m97946E().m97969F().getPuid();
        ((InterfaceC37479e) C32535s.m132434f("https://todo.chaoxing.com/").m160426g(InterfaceC37479e.class)).m154204b(labelInfo.getCid() + "", new Gson().m107913D(labelInfo), labelInfo.getLabelname(), labelInfo.getAccount(), "0", strM66935a, str, account, puid).mo160392i(new d(context, labelInfo, newLabelServerListener));
    }

    /* renamed from: b */
    public static void m66890b(Context context, ScheduleInfo scheduleInfo) {
        String str = System.currentTimeMillis() + "";
        String account = scheduleInfo.getAccount();
        String strM66935a = C17271w.m66935a(str, account);
        ((InterfaceC37479e) C32535s.m132434f("https://todo.chaoxing.com/").m160426g(InterfaceC37479e.class)).m154206d(scheduleInfo.getCid() + "", new Gson().m107913D(scheduleInfo), "0", scheduleInfo.getAccount(), "0", strM66935a, str, account, AccountManager.m97946E().m97969F().getPuid()).mo160392i(new a(context, scheduleInfo));
    }

    /* renamed from: d */
    public static void m66892d(Context context, ScheduleInfo scheduleInfo) {
        if (scheduleInfo == null) {
            return;
        }
        if (scheduleInfo.getSid() == 0) {
            C17255g.m66790i(context).m66824e(scheduleInfo.getCid());
            return;
        }
        ScheduleActionParm scheduleActionParm = new ScheduleActionParm();
        scheduleActionParm.setAccount(scheduleInfo.getAccount());
        scheduleActionParm.setPuid(AccountManager.m97946E().m97969F().getPuid());
        scheduleActionParm.setClientSource(0);
        ArrayList arrayList = new ArrayList();
        ServerScheduleData serverScheduleData = new ServerScheduleData();
        serverScheduleData.setId(scheduleInfo.getSid());
        serverScheduleData.setContent(new Gson().m107913D(scheduleInfo));
        serverScheduleData.setIsFinished(scheduleInfo.getDonestate());
        arrayList.add(serverScheduleData);
        scheduleActionParm.setTodos(arrayList);
        String str = System.currentTimeMillis() + "";
        String account = scheduleInfo.getAccount();
        ((InterfaceC37479e) C32535s.m132434f("https://todo.chaoxing.com/").m160426g(InterfaceC37479e.class)).m154205c(RequestBody.create(MediaType.parse("text/json; charset=utf-8"), new Gson().m107913D(scheduleActionParm)), C17271w.m66935a(str, account), str, account).mo160392i(new b(context, scheduleInfo));
    }

    /* renamed from: e */
    public static void m66893e(Context context, String uid, InterfaceC17269u loaderListener) {
        String strM91367f = C22775j0.m91367f(context, uid + "-SchedulePullFlag", "0");
        Handler handler = new Handler(context.getMainLooper());
        String str = System.currentTimeMillis() + "";
        ((InterfaceC37479e) C32535s.m132434f("https://todo.chaoxing.com/").m160426g(InterfaceC37479e.class)).m154203a("https://todo.chaoxing.com/interface/synchrodata/pulldata?modifyTime=" + strM91367f + "&account=" + uid + "&todo_enc=" + C17271w.m66935a(str, uid) + "&todo_time=" + str + "&todo_acount=" + uid + "&puid=" + AccountManager.m97946E().m97969F().getPuid()).mo160392i(new h(context, uid, handler, loaderListener));
    }

    /* renamed from: f */
    public static void m66894f(Context context, String currentAccount, InterfaceC17269u loaderListener) {
        Handler handler = new Handler(context.getMainLooper());
        List<ScheduleLabelInfo> listM66797G = C17255g.m66790i(context).m66797G(currentAccount);
        if (C22766f.m91330a(listM66797G)) {
            loaderListener.mo66753b();
            return;
        }
        PushLabelActionParm pushLabelActionParm = new PushLabelActionParm();
        pushLabelActionParm.setAccount(currentAccount);
        pushLabelActionParm.setPuid(AccountManager.m97946E().m97969F().getPuid());
        pushLabelActionParm.setClientSource(0);
        if (!C22766f.m91330a(listM66797G)) {
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < listM66797G.size(); i11++) {
                ServerLabelData serverLabelData = new ServerLabelData();
                serverLabelData.setDoType(listM66797G.get(i11).getDoType());
                serverLabelData.setcId(listM66797G.get(i11).getCid());
                serverLabelData.setId(listM66797G.get(i11).getDoType() == 1 ? 0 : listM66797G.get(i11).getSid());
                serverLabelData.setContent(new Gson().m107913D(listM66797G.get(i11)));
                serverLabelData.setLabelName(listM66797G.get(i11).getLabelname());
                arrayList.add(serverLabelData);
            }
            pushLabelActionParm.setLabels(arrayList);
        }
        String str = System.currentTimeMillis() + "";
        ((InterfaceC37479e) C32535s.m132434f("https://todo.chaoxing.com/").m160426g(InterfaceC37479e.class)).m154208f(RequestBody.create(MediaType.parse("text/json; charset=utf-8"), new Gson().m107913D(pushLabelActionParm)), C17271w.m66935a(str, currentAccount), str, currentAccount).mo160392i(new g(context, currentAccount, handler, loaderListener));
    }

    /* renamed from: h */
    public static void m66896h(Context context, ScheduleInfo scheduleInfo) {
        ScheduleActionParm scheduleActionParm = new ScheduleActionParm();
        scheduleActionParm.setAccount(scheduleInfo.getAccount());
        scheduleActionParm.setPuid(AccountManager.m97946E().m97969F().getPuid());
        scheduleActionParm.setClientSource(0);
        ArrayList arrayList = new ArrayList();
        ServerScheduleData serverScheduleData = new ServerScheduleData();
        serverScheduleData.setId(scheduleInfo.getSid());
        serverScheduleData.setContent(new Gson().m107913D(scheduleInfo));
        serverScheduleData.setIsFinished(scheduleInfo.getDonestate());
        arrayList.add(serverScheduleData);
        scheduleActionParm.setTodos(arrayList);
        String str = System.currentTimeMillis() + "";
        String account = scheduleInfo.getAccount();
        ((InterfaceC37479e) C32535s.m132434f("https://todo.chaoxing.com/").m160426g(InterfaceC37479e.class)).m154207e(RequestBody.create(MediaType.parse("text/json; charset=utf-8"), new Gson().m107913D(scheduleActionParm)), C17271w.m66935a(str, account), str, account).mo160392i(new c(context, scheduleInfo));
    }

    /* renamed from: c */
    public static boolean m66891c(Context context, ScheduleLabelInfo labelInfo) throws Throwable {
        List<ScheduleInfo> listM66791A = C17255g.m66790i(context).m66791A(labelInfo.getLabelname(), labelInfo.getAccount());
        if (!C22766f.m91330a(listM66791A)) {
            for (int i11 = 0; i11 < listM66791A.size(); i11++) {
                C17255g.m66790i(context).m66813W(listM66791A.get(i11).getCid(), 0, "");
            }
        }
        int iM66832n = C17255g.m66790i(context).m66832n(labelInfo.getCid());
        if (iM66832n == 1 && labelInfo.getSid() == 0) {
            C17255g.m66790i(context).m66821c(labelInfo.getCid());
            return true;
        }
        if (iM66832n != 1 && labelInfo.getSid() != 0) {
            C17255g.m66790i(context).m66809S(labelInfo.getCid(), 3);
        }
        if (!C33960f.m137136l(context)) {
            if (!C22766f.m91330a(listM66791A)) {
                for (int i12 = 0; i12 < listM66791A.size(); i12++) {
                    if (C17255g.m66790i(context).m66840v(listM66791A.get(i12).getCid()) == 0) {
                        C17255g.m66790i(context).m66818a0(listM66791A.get(i12).getCid(), 2);
                    }
                }
            }
            return true;
        }
        LabelActionParm labelActionParm = new LabelActionParm();
        labelActionParm.setId(labelInfo.getSid());
        labelActionParm.setAccount(labelInfo.getAccount());
        labelActionParm.setPuid(AccountManager.m97946E().m97969F().getPuid());
        labelActionParm.setClientSource(0);
        ArrayList arrayList = new ArrayList();
        if (!C22766f.m91330a(listM66791A)) {
            for (int i13 = 0; i13 < listM66791A.size(); i13++) {
                if (C17255g.m66790i(context).m66840v(listM66791A.get(i13).getCid()) == 0) {
                    ServerScheduleData serverScheduleData = new ServerScheduleData();
                    serverScheduleData.setId(listM66791A.get(i13).getSid());
                    listM66791A.get(i13).setLableId(0);
                    listM66791A.get(i13).setLable("");
                    serverScheduleData.setContent(new Gson().m107913D(listM66791A.get(i13)));
                    serverScheduleData.setClientSource(0);
                    serverScheduleData.setIsFinished(listM66791A.get(i13).getDonestate());
                    arrayList.add(serverScheduleData);
                }
            }
        }
        labelActionParm.setTodos(arrayList);
        String str = System.currentTimeMillis() + "";
        String account = labelInfo.getAccount();
        ((InterfaceC37479e) C32535s.m132434f("https://todo.chaoxing.com/").m160426g(InterfaceC37479e.class)).m154210h(RequestBody.create(MediaType.parse("text/json; charset=utf-8"), new Gson().m107913D(labelActionParm)), C17271w.m66935a(str, account), str, account).mo160392i(new e(context, labelInfo, listM66791A));
        return false;
    }

    /* renamed from: g */
    public static void m66895g(Context context, String currentAccount, InterfaceC17269u loaderListener) {
        int sid;
        List<ScheduleInfo> listM66798H = C17255g.m66790i(context).m66798H(currentAccount);
        if (C22766f.m91330a(listM66798H)) {
            return;
        }
        ScheduleActionParm scheduleActionParm = new ScheduleActionParm();
        scheduleActionParm.setAccount(currentAccount);
        scheduleActionParm.setPuid(AccountManager.m97946E().m97969F().getPuid());
        scheduleActionParm.setClientSource(0);
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < listM66798H.size(); i11++) {
            ServerScheduleData serverScheduleData = new ServerScheduleData();
            serverScheduleData.setDoType(listM66798H.get(i11).getDoType());
            serverScheduleData.setContent(new Gson().m107913D(listM66798H.get(i11)));
            serverScheduleData.setcId(listM66798H.get(i11).getCid());
            if (listM66798H.get(i11).getDoType() == 1) {
                sid = 0;
            } else {
                sid = listM66798H.get(i11).getSid();
            }
            serverScheduleData.setId(sid);
            serverScheduleData.setIsFinished(listM66798H.get(i11).getDonestate());
            arrayList.add(serverScheduleData);
        }
        scheduleActionParm.setTodos(arrayList);
        String str = System.currentTimeMillis() + "";
        ((InterfaceC37479e) C32535s.m132434f("https://todo.chaoxing.com/").m160426g(InterfaceC37479e.class)).m154209g(RequestBody.create(MediaType.parse("text/json; charset=utf-8"), new Gson().m107913D(scheduleActionParm)), C17271w.m66935a(str, currentAccount), str, currentAccount).mo160392i(new f(context, currentAccount));
    }
}
