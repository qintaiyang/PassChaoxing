package com.chaoxing.mobile.chat.manager;

import android.content.Context;
import android.text.TextUtils;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.chat.ChatLiveList;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.live.InterfaceC16603a3;
import com.chaoxing.mobile.live.LiveId;
import com.chaoxing.mobile.live.LiveParams;
import com.chaoxing.mobile.live.LiveStatus;
import com.chaoxing.mobile.live.LiveStatusResult;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.util.C26119y;
import com.google.gson.JsonSyntaxException;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32535s;
import ie.C33960f;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.Executor;
import p1063wv.C41243d;
import p624he.C33627c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import retrofit2.C39533e0;
import ye.InterfaceC41629a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.t2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8784t2 {

    /* renamed from: d */
    public static Executor f29370d = C10881c.m41487g();

    /* renamed from: e */
    public static C8784t2 f29371e = null;

    /* renamed from: f */
    public static final int f29372f = 10000;

    /* renamed from: a */
    public List<f> f29373a = new ArrayList();

    /* renamed from: b */
    public Timer f29374b;

    /* renamed from: c */
    public Context f29375c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.t2$a */
    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C8784t2.this.m34128h();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.t2$b */
    public class b implements InterfaceC40499d<Void> {
        public b() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void aVoid) {
            C8784t2.this.m34136p();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.t2$c */
    public class c implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ List f29377a;

        public c(final List val$liveIds) {
            this.f29377a = val$liveIds;
        }

        /* renamed from: a */
        public Void m34138a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8784t2.this.m34131k(this.f29377a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM34138a = m34138a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM34138a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.t2$d */
    public class d implements InterfaceC40499d<ChatLiveList> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC26057a f29379a;

        public d(final InterfaceC26057a val$listener) {
            this.f29379a = val$listener;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(ChatLiveList chatLiveList) {
            InterfaceC26057a interfaceC26057a = this.f29379a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(chatLiveList);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            InterfaceC26057a interfaceC26057a = this.f29379a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.t2$e */
    public class e implements InterfaceC40498c<ChatLiveList> {

        /* renamed from: a */
        public final /* synthetic */ String f29381a;

        public e(final String val$chatid) {
            this.f29381a = val$chatid;
        }

        /* renamed from: a */
        public ChatLiveList m34140a() {
            C39533e0<String> c39533e0Execute;
            NBSRunnableInstrumentation.preRunMethod(this);
            ChatLiveList chatLiveList = null;
            try {
                c39533e0Execute = ((InterfaceC41629a) C32535s.m132431c("https://live.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168545H(this.f29381a).execute();
            } catch (JsonSyntaxException | IOException e11) {
                e11.printStackTrace();
            }
            if (c39533e0Execute != null && !TextUtils.isEmpty(c39533e0Execute.m160413a())) {
                chatLiveList = (ChatLiveList) C41243d.m166798a().m107935r(c39533e0Execute.m160413a(), ChatLiveList.class);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return chatLiveList;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ ChatLiveList doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChatLiveList chatLiveListM34140a = m34140a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return chatLiveListM34140a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.t2$f */
    public static class f {

        /* renamed from: a */
        public LiveId f29383a;

        /* renamed from: b */
        public long f29384b;

        /* renamed from: d */
        public LiveStatus f29386d;

        /* renamed from: e */
        public InterfaceC16603a3 f29387e;

        /* renamed from: c */
        public int f29385c = 0;

        /* renamed from: f */
        public long f29388f = 0;

        /* renamed from: a */
        public long m34141a() {
            return this.f29388f;
        }

        /* renamed from: b */
        public LiveId m34142b() {
            return this.f29383a;
        }

        /* renamed from: c */
        public LiveStatus m34143c() {
            return this.f29386d;
        }

        /* renamed from: d */
        public InterfaceC16603a3 m34144d() {
            return this.f29387e;
        }

        /* renamed from: e */
        public int m34145e() {
            return this.f29385c;
        }

        /* renamed from: f */
        public long m34146f() {
            return this.f29384b;
        }

        /* renamed from: g */
        public void m34147g(long lastGetTime) {
            this.f29388f = lastGetTime;
        }

        /* renamed from: h */
        public void m34148h(LiveId liveId) {
            this.f29383a = liveId;
        }

        /* renamed from: i */
        public void m34149i(LiveStatus liveStatus) {
            this.f29386d = liveStatus;
        }

        /* renamed from: j */
        public void m34150j(InterfaceC16603a3 liveStatusChangedLisenter) {
            this.f29387e = liveStatusChangedLisenter;
        }

        /* renamed from: k */
        public void m34151k(int loadStatus) {
            this.f29385c = loadStatus;
        }

        /* renamed from: l */
        public void m34152l(long updateTime) {
            this.f29384b = updateTime;
        }
    }

    /* renamed from: e */
    public f m34126e(LiveId liveId) {
        if (liveId == null) {
            return null;
        }
        for (f fVar : this.f29373a) {
            LiveId liveIdM34142b = fVar.m34142b();
            if (TextUtils.isEmpty(liveId.getLiveId())) {
                if (m34125c(liveId.getVdoid(), liveIdM34142b.getVdoid()) && m34125c(liveId.getStreamName(), liveIdM34142b.getStreamName())) {
                    return fVar;
                }
            } else if (TextUtils.equals(liveId.getLiveId(), liveIdM34142b.getLiveId())) {
                return fVar;
            }
        }
        return null;
    }

    /* renamed from: d */
    public static C8784t2 m34122d(Context context) {
        if (f29371e == null) {
            f29371e = new C8784t2(context.getApplicationContext());
        }
        return f29371e;
    }

    /* renamed from: b */
    public void m34124b(boolean immediately) {
        Timer timer = this.f29374b;
        if (timer != null) {
            timer.cancel();
            this.f29374b = null;
        }
        this.f29374b = new Timer();
        this.f29374b.schedule(new a(), immediately ? 1L : C23470c.f86893b, 3000L);
    }

    /* renamed from: g */
    public LiveStatus m34127g(LiveParams liveParams) {
        LiveId liveId = new LiveId();
        liveId.setStreamName(liveParams.getStreamName());
        liveId.setVdoid(liveParams.getVdoid());
        liveId.setLiveId(liveParams.getLiveId());
        f fVarM34126e = m34126e(liveId);
        if (fVarM34126e != null) {
            return fVarM34126e.m34143c();
        }
        return null;
    }

    /* renamed from: h */
    public void m34128h() {
        ArrayList arrayList = new ArrayList();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i11 = 0;
        while (i11 < this.f29373a.size()) {
            f fVar = this.f29373a.get(i11);
            LiveStatus liveStatusM34143c = fVar.m34143c();
            if (fVar.m34144d() != null && fVar.m34145e() == 0 && ((liveStatusM34143c == null || (liveStatusM34143c.getLivestatus() != 4 && liveStatusM34143c.getIsDelete() != 1)) && jCurrentTimeMillis - fVar.m34146f() > 10000 && fVar.m34144d() != null)) {
                fVar.m34151k(1);
                arrayList.add(fVar.m34142b());
            } else if (jCurrentTimeMillis - fVar.m34141a() > 90000) {
                this.f29373a.remove(i11);
                i11--;
            }
            i11++;
        }
        if (arrayList.isEmpty()) {
            return;
        }
        C40496a.m164887c().m31224b(new c(arrayList), f29370d).mo31205b(new b());
    }

    /* renamed from: j */
    public void m34130j(LiveParams liveParams, InterfaceC16603a3 lisenter) {
        if (liveParams == null) {
            return;
        }
        if (TextUtils.isEmpty(liveParams.getStreamName()) && TextUtils.isEmpty(liveParams.getVdoid())) {
            return;
        }
        LiveId liveId = new LiveId();
        liveId.setStreamName(liveParams.getStreamName());
        liveId.setVdoid(liveParams.getVdoid());
        liveId.setLiveId(liveParams.getLiveId());
        f fVarM34126e = m34126e(liveId);
        if (fVarM34126e == null) {
            m34135o(lisenter);
            f fVar = new f();
            fVar.m34148h(liveId);
            fVar.m34150j(lisenter);
            this.f29373a.add(fVar);
            return;
        }
        if (fVarM34126e.m34144d() != lisenter) {
            m34135o(lisenter);
        }
        fVarM34126e.m34150j(lisenter);
        if (fVarM34126e.m34143c() == null || fVarM34126e.m34143c().getLivestatus() == -1) {
            return;
        }
        fVarM34126e.m34147g(System.currentTimeMillis());
        lisenter.mo29278f(fVarM34126e.m34143c());
    }

    /* renamed from: n */
    public void m34134n() {
        this.f29373a.clear();
    }

    /* renamed from: o */
    public void m34135o(InterfaceC16603a3 lisenter) {
        if (lisenter == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f29373a.size(); i11++) {
            f fVar = this.f29373a.get(i11);
            if (lisenter == fVar.m34144d()) {
                fVar.m34150j(null);
                return;
            }
        }
    }

    /* renamed from: p */
    public void m34136p() {
        if (C26119y.m106919e0(this.f29375c)) {
            return;
        }
        for (f fVar : this.f29373a) {
            InterfaceC16603a3 interfaceC16603a3M34144d = fVar.m34144d();
            if (interfaceC16603a3M34144d != null) {
                fVar.m34147g(System.currentTimeMillis());
                interfaceC16603a3M34144d.mo29278f(fVar.m34143c());
            }
        }
    }

    public C8784t2(Context context) {
        this.f29375c = context;
        m34124b(true);
    }

    /* renamed from: f */
    public static LiveParams m34123f(String params) {
        return (LiveParams) C41243d.m166798a().m107935r(params, LiveParams.class);
    }

    /* renamed from: c */
    public final boolean m34125c(String str1, String str2) {
        if (TextUtils.isEmpty(str1) && TextUtils.isEmpty(str2)) {
            return true;
        }
        return TextUtils.equals(str1, str2);
    }

    /* renamed from: i */
    public void m34129i(final String chatid, final InterfaceC26057a listener) {
        C40496a.m164887c().m31224b(new e(chatid), f29370d).mo31205b(new d(listener));
    }

    /* renamed from: k */
    public final void m34131k(List<LiveId> liveIds) {
        LiveStatusResult liveStatusResult;
        String strM87011ca = C21883s.m87011ca();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            HashMap map = new HashMap();
            map.put("data", C41243d.m166798a().m107913D(liveIds));
            String strM135960h = C33627c.m135960h(strM87011ca, map);
            if (!C33960f.m137127c(strM135960h)) {
                liveStatusResult = (LiveStatusResult) C41243d.m166798a().m107935r(strM135960h, LiveStatusResult.class);
            } else {
                liveStatusResult = null;
            }
            if (liveStatusResult != null && liveStatusResult.getResult() == 1 && liveStatusResult.getData() != null) {
                for (LiveStatus liveStatus : liveStatusResult.getData()) {
                    if (liveStatus != null) {
                        LiveId liveId = new LiveId();
                        liveId.setStreamName(liveStatus.getStreamName());
                        liveId.setVdoid(liveStatus.getVdoid());
                        liveId.setLiveId(liveStatus.getLiveId());
                        f fVarM34126e = m34126e(liveId);
                        if (fVarM34126e != null) {
                            fVarM34126e.m34149i(liveStatus);
                        }
                    }
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        Iterator<LiveId> it = liveIds.iterator();
        while (it.hasNext()) {
            f fVarM34126e2 = m34126e(it.next());
            if (fVarM34126e2 != null) {
                fVarM34126e2.m34151k(0);
                fVarM34126e2.m34152l(jCurrentTimeMillis);
            }
        }
    }

    /* renamed from: l */
    public void m34132l() {
    }

    /* renamed from: m */
    public void m34133m() {
    }
}
