package p548ek;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.chaoxing.mobile.group.DynamicDataInfo;
import com.chaoxing.mobile.group.DynamicRecommend;
import com.chaoxing.mobile.group.TDynamicRecommendData;
import com.chaoxing.mobile.note.NoteGroup;
import com.chaoxing.mobile.note.bean.TDataDynamicList;
import com.chaoxing.mobile.note.dao.C17336h;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TMsg;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import fk.InterfaceC33095a;
import p047bk.C2986a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ek.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C32820a {

    /* renamed from: a */
    public static C32820a f126495a = new C32820a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ek.a$a */
    public class a implements InterfaceC40499d<NoteGroup> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f126496a;

        public a(final MediatorLiveData val$noteGroupLiveData) {
            this.f126496a = val$noteGroupLiveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(NoteGroup noteGroup) {
            MediatorLiveData mediatorLiveData = this.f126496a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(noteGroup);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ek.a$b */
    public class b implements InterfaceC40498c<NoteGroup> {

        /* renamed from: a */
        public final /* synthetic */ Context f126498a;

        /* renamed from: b */
        public final /* synthetic */ String f126499b;

        public b(final Context val$context, final String val$puid) {
            this.f126498a = val$context;
            this.f126499b = val$puid;
        }

        /* renamed from: a */
        public NoteGroup m133526a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteGroup noteGroupM67281i = C17336h.m67278h(this.f126498a).m67281i(this.f126499b);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteGroupM67281i;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ NoteGroup doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteGroup noteGroupM133526a = m133526a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteGroupM133526a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ek.a$c */
    public class c implements InterfaceC40499d<NoteGroup> {
        public c() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(NoteGroup noteGroup) {
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ek.a$d */
    public class d implements InterfaceC40498c<NoteGroup> {

        /* renamed from: a */
        public final /* synthetic */ Context f126502a;

        /* renamed from: b */
        public final /* synthetic */ NoteGroup f126503b;

        public d(final Context val$context, final NoteGroup val$noteGroup) {
            this.f126502a = val$context;
            this.f126503b = val$noteGroup;
        }

        /* renamed from: a */
        public NoteGroup m133528a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C17336h.m67278h(this.f126502a).m67283l(this.f126503b);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ NoteGroup doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteGroup noteGroupM133528a = m133528a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteGroupM133528a;
        }
    }

    /* renamed from: c */
    public static C32820a m133510c() {
        return f126495a;
    }

    /* renamed from: a */
    public LiveData<C32518b<TMsg<String>>> m133511a(String circleId, String uid, int attention) {
        return ((InterfaceC33095a) C32535s.m132434f(C2986a.f3178d).m160426g(InterfaceC33095a.class)).m134418P(circleId, uid, attention);
    }

    /* renamed from: b */
    public LiveData<C32518b<TDataDynamicList<DynamicDataInfo>>> m133512b(String url) {
        return ((InterfaceC33095a) C32535s.m132434f(C2986a.f3178d).m160426g(InterfaceC33095a.class)).m134448j0(url);
    }

    /* renamed from: d */
    public LiveData<NoteGroup> m133513d(Context context, String puid) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new b(context, puid)).mo31205b(new a(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: e */
    public LiveData<C32518b<TDataDynamicList<DynamicDataInfo>>> m133514e(String puid, int pageSize, String kw2, int maxW, String index_updateTime, String index_Id) {
        return ((InterfaceC33095a) C32535s.m132434f(C2986a.f3178d).m160426g(InterfaceC33095a.class)).m134403A(puid, pageSize, kw2, maxW, index_updateTime, index_Id);
    }

    /* renamed from: f */
    public LiveData<C32518b<TDataDynamicList<DynamicDataInfo>>> m133515f(String puid, int pageSize, String kw2, int maxW, String index_updateTime, String index_Id, int queryPrivate, int unitPrivate) {
        return ((InterfaceC33095a) C32535s.m132434f(C2986a.f3178d).m160426g(InterfaceC33095a.class)).m134451l(puid, pageSize, kw2, maxW, index_updateTime, index_Id, queryPrivate, unitPrivate);
    }

    /* renamed from: g */
    public LiveData<C32518b<TDataDynamicList<DynamicDataInfo>>> m133516g(String puid, String friendsGroupId, int pageSize, String kw2, int maxW, String index_updateTime, String index_Id) {
        return ((InterfaceC33095a) C32535s.m132434f(C2986a.f3178d).m160426g(InterfaceC33095a.class)).m134425W(puid, friendsGroupId, pageSize, kw2, maxW, index_updateTime, index_Id);
    }

    /* renamed from: h */
    public LiveData<C32518b<TDataDynamicList<DynamicDataInfo>>> m133517h(String puid, int pageSize, String kw2, int maxW, String index_updateTime, String index_Id) {
        return ((InterfaceC33095a) C32535s.m132434f(C2986a.f3178d).m160426g(InterfaceC33095a.class)).m134440f0(puid, pageSize, kw2, maxW, index_updateTime, index_Id);
    }

    /* renamed from: i */
    public LiveData<C32518b<TDataDynamicList<DynamicDataInfo>>> m133518i(String puid, int pageSize, String kw2, int maxW, String index_updateTime, String index_Id) {
        return ((InterfaceC33095a) C32535s.m132434f(C2986a.f3178d).m160426g(InterfaceC33095a.class)).m134440f0(puid, pageSize, kw2, maxW, index_updateTime, index_Id);
    }

    /* renamed from: j */
    public LiveData<C32518b<TDataDynamicList<DynamicDataInfo>>> m133519j(String puid, String fid, int pageSize, String kw2, int maxW, String index_updateTime, String index_Id) {
        return ((InterfaceC33095a) C32535s.m132434f(C2986a.f3178d).m160426g(InterfaceC33095a.class)).m134446i0(puid, fid, pageSize, kw2, maxW, index_updateTime, index_Id);
    }

    /* renamed from: k */
    public LiveData<C32518b<TDataDynamicList<DynamicDataInfo>>> m133520k(String puid, String cpuid, int pageSize, int page, String kw2, int maxW, String type, String index_updateTime, String index_Id) {
        return ((InterfaceC33095a) C32535s.m132434f(InterfaceC33095a.f127309a).m160426g(InterfaceC33095a.class)).m134419Q(puid, cpuid, pageSize, page, kw2, maxW, type, index_updateTime, index_Id);
    }

    /* renamed from: l */
    public LiveData<C32518b<TDynamicRecommendData<DynamicRecommend>>> m133521l(String puid, String cpuid, int pageSize, int page, String kw2, int maxW, String type, String index_updateTime, String index_Id) {
        return ((InterfaceC33095a) C32535s.m132434f(InterfaceC33095a.f127309a).m160426g(InterfaceC33095a.class)).m134407E(puid, cpuid, pageSize, page, kw2, maxW, type, index_updateTime, index_Id);
    }

    /* renamed from: m */
    public LiveData<C32518b<TDataDynamicList<DynamicDataInfo>>> m133522m(String type, String duration, String number, String tags, String tagnumber, int client, int maxW) {
        return ((InterfaceC33095a) C32535s.m132434f(InterfaceC33095a.f127309a).m160426g(InterfaceC33095a.class)).m134406D(type, duration, number, tags, tagnumber, client, maxW, AccountManager.m97946E().m97969F().getUnitConfigInfo() == null ? 0 : AccountManager.m97946E().m97969F().getUnitConfigInfo().getUnitPrivate());
    }

    /* renamed from: n */
    public LiveData<C32518b<TMsg<String>>> m133523n(String puid, String uid, String followedPuid, String followedUid, int topSign) {
        return ((InterfaceC33095a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC33095a.class)).m134431b(puid, uid, followedPuid, followedUid, topSign);
    }

    /* renamed from: o */
    public void m133524o(Context context, NoteGroup noteGroup) {
        if (noteGroup == null) {
            return;
        }
        C40496a.m164886b().mo31222a(new d(context, noteGroup)).mo31205b(new c());
    }
}
