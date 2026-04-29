package ai;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicBody;
import com.chaoxing.mobile.group.branch.TopicParseList;
import com.chaoxing.mobile.group.branch.TopicRecycleList;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import de.C32518b;
import de.C32535s;
import p047bk.C2989d;
import p1157zh.InterfaceC41941b;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ai.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0152e {

    /* renamed from: a */
    public static C0152e f603a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.e$a */
    public class a implements InterfaceC39534f<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f604a;

        public a(final MediatorLiveData val$moveTopicListResponse) {
            this.f604a = val$moveTopicListResponse;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<String>> call, C39533e0<TData<String>> response) {
            if (response.m160417g()) {
                this.f604a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<String>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.e$b */
    public class b implements InterfaceC39534f<TData<TopicParseList<Topic>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f606a;

        public b(final MediatorLiveData val$topicList) {
            this.f606a = val$topicList;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<TopicParseList<Topic>>> call, C39533e0<TData<TopicParseList<Topic>>> response) {
            if (response.m160417g()) {
                this.f606a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<TopicParseList<Topic>>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.e$c */
    public class c implements InterfaceC39534f<TData<TopicParseList<Topic>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f608a;

        public c(final MediatorLiveData val$topicList) {
            this.f608a = val$topicList;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<TopicParseList<Topic>>> call, C39533e0<TData<TopicParseList<Topic>>> response) {
            if (response.m160417g()) {
                this.f608a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<TopicParseList<Topic>>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.e$d */
    public class d implements InterfaceC39534f<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f610a;

        public d(final MediatorLiveData val$moveTopicListResponse) {
            this.f610a = val$moveTopicListResponse;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<String>> call, C39533e0<TData<String>> response) {
            if (response.m160417g()) {
                this.f610a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<String>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.e$e */
    public class e implements InterfaceC39534f<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f612a;

        public e(final MediatorLiveData val$moveTopicListResponse) {
            this.f612a = val$moveTopicListResponse;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<String>> call, C39533e0<TData<String>> response) {
            if (response.m160417g()) {
                this.f612a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<String>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.e$f */
    public class f implements InterfaceC39534f<TData<TopicParseList<Topic>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f614a;

        public f(final MediatorLiveData val$topicList) {
            this.f614a = val$topicList;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<TopicParseList<Topic>>> call, C39533e0<TData<TopicParseList<Topic>>> response) {
            if (response.m160417g()) {
                this.f614a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<TopicParseList<Topic>>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.e$g */
    public class g implements InterfaceC39534f<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f616a;

        public g(final MediatorLiveData val$deleteResponse) {
            this.f616a = val$deleteResponse;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<String>> call, C39533e0<TData<String>> response) {
            if (response.m160417g()) {
                this.f616a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<String>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.e$h */
    public class h implements InterfaceC39534f<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f618a;

        public h(final MediatorLiveData val$liveData) {
            this.f618a = val$liveData;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<String>> call, C39533e0<TData<String>> response) {
            if (response.m160417g()) {
                this.f618a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<String>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.e$i */
    public class i implements InterfaceC39534f<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f620a;

        public i(final MediatorLiveData val$mediatorLiveData) {
            this.f620a = val$mediatorLiveData;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<String>> call, C39533e0<TData<String>> response) {
            if (response.m160417g()) {
                this.f620a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<String>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.e$j */
    public class j implements InterfaceC39534f<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f622a;

        public j(final MediatorLiveData val$moveTopicListResponse) {
            this.f622a = val$moveTopicListResponse;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<String>> call, C39533e0<TData<String>> response) {
            if (response.m160417g()) {
                this.f622a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<String>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.e$k */
    public class k implements InterfaceC39534f<TData<TopicBody>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f624a;

        public k(final MediatorLiveData val$moveTopicListResponse) {
            this.f624a = val$moveTopicListResponse;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<TopicBody>> call, Throwable t11) {
            C6335d.m22919d().m23008u().mo22905d("TopicRecycleRepository", t11.toString());
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<TopicBody>> call, C39533e0<TData<TopicBody>> response) {
            if (response.m160417g()) {
                this.f624a.postValue(response.m160413a());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.e$l */
    public class l implements InterfaceC39534f<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f626a;

        public l(final MediatorLiveData val$moveTopicListResponse) {
            this.f626a = val$moveTopicListResponse;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<String>> call, C39533e0<TData<String>> response) {
            if (response.m160417g()) {
                this.f626a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<String>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.e$m */
    public class m implements InterfaceC39534f<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f628a;

        public m(final MediatorLiveData val$moveTopicListResponse) {
            this.f628a = val$moveTopicListResponse;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<String>> call, C39533e0<TData<String>> response) {
            if (response.m160417g()) {
                this.f628a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<String>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.e$n */
    public class n implements InterfaceC39534f<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f630a;

        public n(final MediatorLiveData val$moveTopicListResponse) {
            this.f630a = val$moveTopicListResponse;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<String>> call, C39533e0<TData<String>> response) {
            if (response.m160417g()) {
                this.f630a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<String>> call, Throwable t11) {
        }
    }

    /* renamed from: i */
    public static C0152e m850i() {
        if (f603a == null) {
            synchronized (C0152e.class) {
                try {
                    if (f603a == null) {
                        f603a = new C0152e();
                    }
                } finally {
                }
            }
        }
        return f603a;
    }

    /* renamed from: a */
    public LiveData<TData<String>> m851a(String bbsid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169743D0(puid, bbsid).mo160392i(new h(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: b */
    public LiveData<TData<String>> m852b(String bbsid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169763S(puid, bbsid).mo160392i(new g(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: c */
    public LiveData<TData<String>> m853c(String bbsid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169758N(puid, bbsid).mo160392i(new i(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: d */
    public LiveData<TData<String>> m854d(String bbsid, String resourceIds) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169739B0(puid, resourceIds).mo160392i(new d(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: e */
    public LiveData<TData<String>> m855e(String bbsid, String resourceIds) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169817x(puid, resourceIds).mo160392i(new e(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: f */
    public LiveData<TData<String>> m856f(String bbsid, String resourceIds) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169782f0(puid, bbsid, resourceIds).mo160392i(new a(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: g */
    public LiveData<TData<String>> m857g(String bbsid, String resourceIds) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169801p(puid, bbsid, resourceIds).mo160392i(new j(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: h */
    public LiveData<C32518b<TData<TopicRecycleList>>> m858h(String bbsid, String lastValue) {
        return ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169785h(AccountManager.m97946E().m97969F().getPuid(), bbsid, lastValue);
    }

    /* renamed from: j */
    public LiveData<TData<TopicParseList<Topic>>> m859j(String bbsid, String lastValue) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169779e(puid, bbsid, lastValue).mo160392i(new b(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: k */
    public LiveData<TData<TopicParseList<Topic>>> m860k(String bbsid, String lastValue) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169783g(puid, bbsid, lastValue).mo160392i(new c(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: l */
    public LiveData<TData<TopicBody>> m861l(String resourceId, String bbsid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169738B(puid, resourceId).mo160392i(new k(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: m */
    public LiveData<C32518b<TData<TopicRecycleList>>> m862m(String bbsid, String lastValue) {
        return ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169776c0(AccountManager.m97946E().m97969F().getPuid(), bbsid, lastValue);
    }

    /* renamed from: n */
    public LiveData<C32518b<TData<TopicRecycleList>>> m863n(String bbsid, String lastValue) {
        return ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169784g0(AccountManager.m97946E().m97969F().getPuid(), bbsid, lastValue);
    }

    /* renamed from: o */
    public LiveData<TData<TopicParseList<Topic>>> m864o(String bbsid, String lastValue) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169822z0(puid, bbsid, lastValue).mo160392i(new f(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: p */
    public LiveData<TData<String>> m865p(String bbsid, String resourceIds) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169790j0(bbsid, puid, resourceIds).mo160392i(new m(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: q */
    public LiveData<TData<String>> m866q(String bbsid, String resourceIds) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169765U(bbsid, puid, resourceIds).mo160392i(new l(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: r */
    public LiveData<TData<String>> m867r(String bbsid, String resourceIds) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169795m(bbsid, puid, resourceIds).mo160392i(new n(mediatorLiveData));
        return mediatorLiveData;
    }
}
