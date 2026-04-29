package ai;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.chaoxing.mobile.group.CommModuleSetupBean;
import com.chaoxing.mobile.group.GroupManagerList;
import com.chaoxing.mobile.group.PraiseResult;
import com.chaoxing.mobile.group.PraiseUser;
import com.chaoxing.mobile.group.RemindListBean;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicBody;
import com.chaoxing.mobile.group.TopicEditResult;
import com.chaoxing.mobile.group.TopicReply;
import com.chaoxing.mobile.group.TopicTagsInfo;
import com.chaoxing.mobile.group.bean.GroupAdMapBean;
import com.chaoxing.mobile.group.bean.GroupAdMapList;
import com.chaoxing.mobile.group.bean.GroupAuthorityBean;
import com.chaoxing.mobile.group.bean.ScoreItem;
import com.chaoxing.mobile.group.bean.TGroupAuthority;
import com.chaoxing.mobile.group.bean.TPageOffTopicList;
import com.chaoxing.mobile.group.branch.TopicParseList;
import com.chaoxing.mobile.group.branch.TopicVideoTagList;
import com.chaoxing.mobile.group.zhi.bean.ReplyInfoBean;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24207u;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TDataListNew;
import com.fanzhou.p294to.TMsg;
import de.C32518b;
import de.C32535s;
import java.util.List;
import java.util.Map;
import p047bk.C2989d;
import p1119yd.C41628a;
import p1157zh.InterfaceC41941b;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ai.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0151d {

    /* renamed from: a */
    public static C0151d f512a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$a */
    public class a implements InterfaceC39534f<TData<PraiseResult>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f513a;

        public a(final MediatorLiveData val$praiseTopic) {
            this.f513a = val$praiseTopic;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<PraiseResult>> call, C39533e0<TData<PraiseResult>> response) {
            if (response.m160417g()) {
                this.f513a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<PraiseResult>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$a0 */
    public class a0 implements InterfaceC39534f<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f515a;

        public a0(final MediatorLiveData val$replylist) {
            this.f515a = val$replylist;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<String>> call, C39533e0<TData<String>> response) {
            if (response.m160417g()) {
                this.f515a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<String>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$b */
    public class b implements InterfaceC39534f<TData<PraiseResult>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f517a;

        public b(final MediatorLiveData val$canclePraiseTopic) {
            this.f517a = val$canclePraiseTopic;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<PraiseResult>> call, C39533e0<TData<PraiseResult>> response) {
            if (response.m160417g()) {
                this.f517a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<PraiseResult>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$b0 */
    public class b0 implements InterfaceC39534f<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f519a;

        public b0(final MediatorLiveData val$replylist) {
            this.f519a = val$replylist;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<String>> call, C39533e0<TData<String>> response) {
            if (response.m160417g()) {
                this.f519a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<String>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$c */
    public class c implements InterfaceC39534f<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f521a;

        public c(final MediatorLiveData val$deleteReply) {
            this.f521a = val$deleteReply;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<String>> call, C39533e0<TData<String>> response) {
            if (response.m160417g()) {
                this.f521a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<String>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$c0 */
    public class c0 implements InterfaceC39534f<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f523a;

        public c0(final MediatorLiveData val$replylist) {
            this.f523a = val$replylist;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<String>> call, C39533e0<TData<String>> response) {
            if (response.m160417g()) {
                this.f523a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<String>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$d */
    public class d implements InterfaceC39534f<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f525a;

        public d(final MediatorLiveData val$deleteReply) {
            this.f525a = val$deleteReply;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<String>> call, C39533e0<TData<String>> response) {
            if (response.m160417g()) {
                this.f525a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<String>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$d0 */
    public class d0 implements InterfaceC39534f<TData<TopicParseList<CommModuleSetupBean>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f527a;

        public d0(final MediatorLiveData val$deleteReply) {
            this.f527a = val$deleteReply;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<TopicParseList<CommModuleSetupBean>>> call, C39533e0<TData<TopicParseList<CommModuleSetupBean>>> response) {
            if (response.m160417g()) {
                this.f527a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<TopicParseList<CommModuleSetupBean>>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$e */
    public class e implements InterfaceC39534f<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f529a;

        public e(final MediatorLiveData val$deleteReply) {
            this.f529a = val$deleteReply;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<String>> call, C39533e0<TData<String>> response) {
            if (response.m160417g()) {
                this.f529a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<String>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$e0 */
    public class e0 implements InterfaceC39534f<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f531a;

        public e0(final MediatorLiveData val$replylist) {
            this.f531a = val$replylist;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<String>> call, C39533e0<TData<String>> response) {
            if (response.m160417g()) {
                this.f531a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<String>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$f */
    public class f implements InterfaceC39534f<TData<TopicVideoTagList>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f533a;

        public f(final MediatorLiveData val$deleteReply) {
            this.f533a = val$deleteReply;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<TopicVideoTagList>> call, C39533e0<TData<TopicVideoTagList>> response) {
            if (response.m160417g()) {
                this.f533a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<TopicVideoTagList>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$f0 */
    public class f0 implements InterfaceC39534f<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f535a;

        public f0(final MediatorLiveData val$replylist) {
            this.f535a = val$replylist;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<String>> call, C39533e0<TData<String>> response) {
            if (response.m160417g()) {
                this.f535a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<String>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$g */
    public class g implements InterfaceC39534f<TDataListNew<TopicTagsInfo>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f537a;

        public g(final MediatorLiveData val$deleteReply) {
            this.f537a = val$deleteReply;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TDataListNew<TopicTagsInfo>> call, C39533e0<TDataListNew<TopicTagsInfo>> response) {
            if (response.m160417g()) {
                this.f537a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TDataListNew<TopicTagsInfo>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$g0 */
    public class g0 implements InterfaceC39534f<TDataList<TopicReply>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f539a;

        public g0(final MediatorLiveData val$topicDetailReplyList) {
            this.f539a = val$topicDetailReplyList;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TDataList<TopicReply>> call, C39533e0<TDataList<TopicReply>> response) {
            if (response.m160417g()) {
                this.f539a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TDataList<TopicReply>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$h */
    public class h implements InterfaceC39534f<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f541a;

        public h(final MediatorLiveData val$deleteReply) {
            this.f541a = val$deleteReply;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<String>> call, C39533e0<TData<String>> response) {
            if (response.m160417g()) {
                this.f541a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<String>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$h0 */
    public class h0 implements InterfaceC39534f<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f543a;

        public h0(final MediatorLiveData val$replylist) {
            this.f543a = val$replylist;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<String>> call, Throwable t11) {
            this.f543a.postValue(null);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<String>> call, C39533e0<TData<String>> response) {
            if (response.m160417g()) {
                this.f543a.postValue(response.m160413a());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$i */
    public class i implements InterfaceC39534f<TData<TopicTagsInfo>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f545a;

        public i(final MediatorLiveData val$deleteReply) {
            this.f545a = val$deleteReply;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<TopicTagsInfo>> call, C39533e0<TData<TopicTagsInfo>> response) {
            if (response.m160417g()) {
                this.f545a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<TopicTagsInfo>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$i0 */
    public class i0 implements InterfaceC39534f<TData<TGroupAuthority<GroupAuthorityBean>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f547a;

        public i0(final MediatorLiveData val$tDataMediatorLiveData) {
            this.f547a = val$tDataMediatorLiveData;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<TGroupAuthority<GroupAuthorityBean>>> call, C39533e0<TData<TGroupAuthority<GroupAuthorityBean>>> response) {
            if (response.m160417g()) {
                this.f547a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<TGroupAuthority<GroupAuthorityBean>>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$j */
    public class j implements InterfaceC39534f<TData<TopicTagsInfo>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f549a;

        public j(final MediatorLiveData val$deleteReply) {
            this.f549a = val$deleteReply;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<TopicTagsInfo>> call, C39533e0<TData<TopicTagsInfo>> response) {
            if (response.m160417g()) {
                this.f549a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<TopicTagsInfo>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$j0 */
    public class j0 implements InterfaceC39534f<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f551a;

        public j0(final MediatorLiveData val$mediatorLiveData) {
            this.f551a = val$mediatorLiveData;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<String>> call, C39533e0<TData<String>> response) {
            if (response.m160417g()) {
                this.f551a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<String>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$k */
    public class k implements InterfaceC39534f<TData<TopicBody>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f553a;

        public k(final MediatorLiveData val$topicDetail) {
            this.f553a = val$topicDetail;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<TopicBody>> call, C39533e0<TData<TopicBody>> response) {
            if (response.m160417g()) {
                this.f553a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<TopicBody>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$k0 */
    public class k0 implements InterfaceC39534f<TData<TopicEditResult>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f555a;

        public k0(final MediatorLiveData val$addTopicDraft) {
            this.f555a = val$addTopicDraft;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<TopicEditResult>> call, Throwable t11) {
            TData tData = new TData();
            tData.setErrorMsg(C41628a.m168537a(t11));
            this.f555a.postValue(tData);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<TopicEditResult>> call, C39533e0<TData<TopicEditResult>> response) {
            if (response.m160417g()) {
                this.f555a.postValue(response.m160413a());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$l */
    public class l implements InterfaceC39534f<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f557a;

        public l(final MediatorLiveData val$deleteReply) {
            this.f557a = val$deleteReply;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<String>> call, C39533e0<TData<String>> response) {
            if (response.m160417g()) {
                this.f557a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<String>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$l0 */
    public class l0 implements InterfaceC39534f<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f559a;

        public l0(final MediatorLiveData val$mediatorLiveDataDelDraft) {
            this.f559a = val$mediatorLiveDataDelDraft;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<String>> call, C39533e0<TData<String>> response) {
            if (response.m160417g()) {
                this.f559a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<String>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$m */
    public class m implements InterfaceC39534f<TData<TopicTagsInfo>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f561a;

        public m(final MediatorLiveData val$liveDataReason) {
            this.f561a = val$liveDataReason;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<TopicTagsInfo>> call, C39533e0<TData<TopicTagsInfo>> response) {
            if (response.m160417g()) {
                this.f561a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<TopicTagsInfo>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$m0 */
    public class m0 implements InterfaceC39534f<TData<TPageOffTopicList<Topic>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f563a;

        public m0(final MediatorLiveData val$liveDataDraftList) {
            this.f563a = val$liveDataDraftList;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<TPageOffTopicList<Topic>>> call, C39533e0<TData<TPageOffTopicList<Topic>>> response) {
            if (response.m160417g()) {
                this.f563a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<TPageOffTopicList<Topic>>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$n */
    public class n implements InterfaceC39534f<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f565a;

        public n(final MediatorLiveData val$liveDataReason) {
            this.f565a = val$liveDataReason;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<String>> call, C39533e0<TData<String>> response) {
            if (response.m160417g()) {
                this.f565a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<String>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$n0 */
    public class n0 implements InterfaceC39534f<TDataList<TopicReply>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f567a;

        public n0(final MediatorLiveData val$topReplyList) {
            this.f567a = val$topReplyList;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TDataList<TopicReply>> call, C39533e0<TDataList<TopicReply>> response) {
            if (response.m160417g()) {
                this.f567a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TDataList<TopicReply>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$o */
    public class o implements InterfaceC39534f<TData<TopicTagsInfo>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f569a;

        public o(final MediatorLiveData val$liveDataReason) {
            this.f569a = val$liveDataReason;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<TopicTagsInfo>> call, C39533e0<TData<TopicTagsInfo>> response) {
            if (response.m160417g()) {
                this.f569a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<TopicTagsInfo>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$o0 */
    public class o0 implements InterfaceC39534f<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f571a;

        public o0(final MediatorLiveData val$deleteReply) {
            this.f571a = val$deleteReply;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<String>> call, C39533e0<TData<String>> response) {
            if (response.m160417g()) {
                this.f571a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<String>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$p */
    public class p implements InterfaceC39534f<TDataListNew<TopicTagsInfo>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f573a;

        public p(final MediatorLiveData val$liveDataReason) {
            this.f573a = val$liveDataReason;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TDataListNew<TopicTagsInfo>> call, C39533e0<TDataListNew<TopicTagsInfo>> response) {
            if (response.m160417g()) {
                this.f573a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TDataListNew<TopicTagsInfo>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$p0 */
    public class p0 implements InterfaceC39534f<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f575a;

        public p0(final MediatorLiveData val$deleteTopic) {
            this.f575a = val$deleteTopic;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<String>> call, C39533e0<TData<String>> response) {
            if (response.m160417g()) {
                this.f575a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<String>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$q */
    public class q implements InterfaceC39534f<TData<TopicParseList<GroupManagerList>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f577a;

        public q(final MediatorLiveData val$deleteReply) {
            this.f577a = val$deleteReply;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<TopicParseList<GroupManagerList>>> call, C39533e0<TData<TopicParseList<GroupManagerList>>> response) {
            if (response.m160417g()) {
                this.f577a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<TopicParseList<GroupManagerList>>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$q0 */
    public class q0 implements InterfaceC39534f<TData<TopicEditResult>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f579a;

        public q0(final MediatorLiveData val$updataTopic) {
            this.f579a = val$updataTopic;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<TopicEditResult>> call, Throwable t11) {
            TData tData = new TData();
            tData.setErrorMsg(C41628a.m168537a(t11));
            this.f579a.postValue(tData);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<TopicEditResult>> call, C39533e0<TData<TopicEditResult>> response) {
            if (response.m160417g()) {
                this.f579a.postValue(response.m160413a());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$r */
    public class r implements InterfaceC39534f<TData<TopicParseList<RemindListBean>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f581a;

        public r(final MediatorLiveData val$deleteReply) {
            this.f581a = val$deleteReply;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<TopicParseList<RemindListBean>>> call, C39533e0<TData<TopicParseList<RemindListBean>>> response) {
            if (response.m160417g()) {
                this.f581a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<TopicParseList<RemindListBean>>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$r0 */
    public class r0 implements InterfaceC39534f<TData<TopicEditResult>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f583a;

        public r0(final MediatorLiveData val$updataTopic) {
            this.f583a = val$updataTopic;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<TopicEditResult>> call, Throwable t11) {
            TData tData = new TData();
            tData.setErrorMsg(C41628a.m168537a(t11));
            this.f583a.postValue(tData);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<TopicEditResult>> call, C39533e0<TData<TopicEditResult>> response) {
            if (response.m160417g()) {
                this.f583a.postValue(response.m160413a());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$s */
    public class s implements InterfaceC39534f<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f585a;

        public s(final MediatorLiveData val$liveDataReason) {
            this.f585a = val$liveDataReason;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<String>> call, C39533e0<TData<String>> response) {
            if (response.m160417g()) {
                this.f585a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<String>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$s0 */
    public class s0 implements InterfaceC39534f<TData<TopicEditResult>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f587a;

        public s0(final MediatorLiveData val$addTopic) {
            this.f587a = val$addTopic;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<TopicEditResult>> call, Throwable t11) {
            TData tData = new TData();
            tData.setErrorMsg(C41628a.m168537a(t11));
            this.f587a.postValue(tData);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<TopicEditResult>> call, C39533e0<TData<TopicEditResult>> response) {
            if (response.m160417g()) {
                this.f587a.postValue(response.m160413a());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$t */
    public class t implements InterfaceC39534f<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f589a;

        public t(final MediatorLiveData val$liveDataReason) {
            this.f589a = val$liveDataReason;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<String>> call, C39533e0<TData<String>> response) {
            if (response.m160417g()) {
                this.f589a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<String>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$u */
    public class u implements InterfaceC39534f<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f591a;

        public u(final MediatorLiveData val$liveDataReason) {
            this.f591a = val$liveDataReason;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<String>> call, C39533e0<TData<String>> response) {
            if (response.m160417g()) {
                this.f591a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<String>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$v */
    public class v implements InterfaceC39534f<TData<List<ScoreItem>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f593a;

        public v(final MediatorLiveData val$batchMarkDetail) {
            this.f593a = val$batchMarkDetail;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<List<ScoreItem>>> call, C39533e0<TData<List<ScoreItem>>> response) {
            if (response.m160417g()) {
                this.f593a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<List<ScoreItem>>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$w */
    public class w implements InterfaceC39534f<TDataList<ReplyInfoBean>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f595a;

        public w(final MediatorLiveData val$replylist) {
            this.f595a = val$replylist;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TDataList<ReplyInfoBean>> call, C39533e0<TDataList<ReplyInfoBean>> response) {
            if (response.m160417g()) {
                this.f595a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TDataList<ReplyInfoBean>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$x */
    public class x implements InterfaceC39534f<TDataList<ReplyInfoBean>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f597a;

        public x(final MediatorLiveData val$replylist) {
            this.f597a = val$replylist;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TDataList<ReplyInfoBean>> call, C39533e0<TDataList<ReplyInfoBean>> response) {
            if (response.m160417g()) {
                this.f597a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TDataList<ReplyInfoBean>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$y */
    public class y implements InterfaceC39534f<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f599a;

        public y(final MediatorLiveData val$replylist) {
            this.f599a = val$replylist;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<String>> call, C39533e0<TData<String>> response) {
            if (response.m160417g()) {
                this.f599a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<String>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.d$z */
    public class z implements InterfaceC39534f<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f601a;

        public z(final MediatorLiveData val$replylist) {
            this.f601a = val$replylist;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<String>> call, C39533e0<TData<String>> response) {
            if (response.m160417g()) {
                this.f601a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<String>> call, Throwable t11) {
        }
    }

    /* renamed from: C */
    public static C0151d m796C() {
        if (f512a == null) {
            synchronized (C0151d.class) {
                try {
                    if (f512a == null) {
                        f512a = new C0151d();
                    }
                } finally {
                }
            }
        }
        return f512a;
    }

    /* renamed from: F */
    public LiveData<String> m801F(C24207u personGroupDataManager, List<PraiseUser> praiseUserList) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        String str = "";
        for (int i11 = 0; i11 < praiseUserList.size() && i11 < 3; i11++) {
            PraiseUser praiseUser = praiseUserList.get(i11);
            String strM98815b0 = personGroupDataManager != null ? personGroupDataManager.m98815b0(praiseUser.getUid() + "", praiseUser.getUname()) : praiseUser.getUname();
            if (strM98815b0 != null) {
                str = (i11 >= 2 || i11 >= praiseUserList.size() - 1) ? str + strM98815b0 : str + strM98815b0 + "、";
            }
        }
        mediatorLiveData.postValue(str + " ");
        return mediatorLiveData;
    }

    /* renamed from: G */
    public LiveData<TDataListNew<TopicTagsInfo>> m802G(Map<String, Object> paramMap, String bbsid) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169818x0(paramMap).mo160392i(new p(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: J */
    public LiveData<TDataList<TopicReply>> m805J(Long topicId, String uuid, int maxW, Map<String, Object> paramMap, String bbsid) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169741C0(AccountManager.m97946E().m97969F().getPuid(), topicId, uuid, maxW, paramMap).mo160392i(new n0(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: K */
    public LiveData<TData<TopicBody>> m806K(String topicId, String uuid, int mContentImgMaxW, Map<String, Object> paramMap, String bbsid) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        if (TextUtils.isEmpty(uuid)) {
            paramMap.put("topicId", topicId);
        } else {
            paramMap.put("uuid", uuid);
        }
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169777d(AccountManager.m97946E().m97969F().getPuid(), mContentImgMaxW, paramMap).mo160392i(new k(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: L */
    public LiveData<TDataList<TopicReply>> m807L(String uuid, int maxW, Map<String, String> paramMap, String bbsid) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169769Y(AccountManager.m97946E().m97969F().getPuid(), uuid, maxW, paramMap).mo160392i(new g0(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: O */
    public LiveData<TData<PraiseResult>> m810O(String uuid, String bbsid) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169812u0(uuid, AccountManager.m97946E().m97969F().getPuid()).mo160392i(new a(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: R */
    public LiveData<TData<TopicEditResult>> m813R(String uuid, Map<String, Object> paramMap, String bbsid) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169792k0(uuid + "", AccountManager.m97946E().m97969F().getPuid(), paramMap).mo160392i(new q0(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: S */
    public LiveData<TData<TopicEditResult>> m814S(String uuid, Map<String, Object> paramMap, String bbsid) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169744E(uuid + "", AccountManager.m97946E().m97969F().getPuid(), paramMap).mo160392i(new r0(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: d */
    public LiveData<TData<TopicEditResult>> m825d(Map<String, Object> paramMap, String bbsid) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169787i(AccountManager.m97946E().m97969F().getPuid(), paramMap).mo160392i(new k0(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: h */
    public LiveData<TData<TopicEditResult>> m829h(Map<String, Object> paramMap, String bbsid) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169809t(AccountManager.m97946E().m97969F().getPuid(), paramMap).mo160392i(new s0(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: k */
    public LiveData<TData<PraiseResult>> m832k(String uuid, String bbsid) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169808s0(uuid, AccountManager.m97946E().m97969F().getPuid()).mo160392i(new b(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: u */
    public LiveData<TData<String>> m842u(Long topicId, String replyId, Map<String, String> paramMap, String bbsid) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169770Z(String.valueOf(topicId), replyId, AccountManager.m97946E().m97969F().getUid(), paramMap).mo160392i(new o0(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: v */
    public LiveData<TData<String>> m843v(String circleId, String topicId, Map<String, String> paramMap, String bbsid) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169788i0(circleId, topicId, AccountManager.m97946E().m97969F().getPuid(), paramMap).mo160392i(new p0(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: w */
    public LiveData<TData<TPageOffTopicList<Topic>>> m844w(Map<String, Object> paramMap, String bbsid) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169751H0(AccountManager.m97946E().m97969F().getPuid(), paramMap).mo160392i(new m0(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: x */
    public LiveData<TData<List<ScoreItem>>> m845x(int puid, String uuids, int score, String bbsid) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169816w0(Integer.parseInt(AccountManager.m97946E().m97969F().getPuid()), uuids, score, bbsid).mo160392i(new v(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: A */
    public LiveData<TData<TopicParseList<CommModuleSetupBean>>> m797A(Map<String, Object> paramMap, String bbsid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169766V(puid, paramMap).mo160392i(new d0(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: B */
    public LiveData<TData<TGroupAuthority<GroupAuthorityBean>>> m798B(Map<String, Object> paramMap, String bbsid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169755K(puid, paramMap).mo160392i(new i0(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: D */
    public LiveData<TData<TopicVideoTagList>> m799D(String bbsid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d("https://lcyd.chaoxing.com/", true).m160426g(InterfaceC41941b.class)).m169745E0(puid, bbsid, "1").mo160392i(new f(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: E */
    public LiveData<TData<TopicParseList<GroupManagerList>>> m800E(Map<String, Object> paramMap, String bbsid) {
        AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169746F(paramMap).mo160392i(new q(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: H */
    public LiveData<TData<TopicParseList<RemindListBean>>> m803H(Map<String, Object> paramMap, String bbsid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169789j(puid, paramMap).mo160392i(new r(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: I */
    public LiveData<TDataList<ReplyInfoBean>> m804I(Map<String, Object> paramMap) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d("https://lcyd.chaoxing.com/", true).m160426g(InterfaceC41941b.class)).m169810t0(puid, paramMap).mo160392i(new x(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: M */
    public LiveData<TDataListNew<TopicTagsInfo>> m808M(String bbsid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169760P(puid, bbsid).mo160392i(new g(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: N */
    public LiveData<TData<String>> m809N(Map<String, Object> paramMap, String bbsid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169756L(puid, paramMap).mo160392i(new j0(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: P */
    public LiveData<C32518b<TMsg<TData<String>>>> m811P(Map<String, String> paramMap, String bbsid) {
        return ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169764T(paramMap);
    }

    /* renamed from: Q */
    public LiveData<TData<String>> m812Q(Map<String, Object> paramMap, String bbsid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169740C(puid, paramMap).mo160392i(new f0(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: T */
    public LiveData<TData<String>> m815T(Map<String, Object> paramMap, String bbsid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169747F0(puid, paramMap).mo160392i(new t(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: U */
    public LiveData<TData<String>> m816U(Map<String, Object> paramMap, String bbsid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169761Q(puid, paramMap).mo160392i(new h0(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: V */
    public LiveData<TData<String>> m817V(Map<String, Object> paramMap, String bbsid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169773b(puid, paramMap).mo160392i(new e0(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: W */
    public LiveData<TData<TopicTagsInfo>> m818W(Map<String, Object> paramMap, String bbsid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169802p0(puid, paramMap).mo160392i(new j(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: X */
    public LiveData<TData<String>> m819X(Map<String, Object> paramMap, String bbsid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169793l(puid, paramMap).mo160392i(new l(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: Y */
    public LiveData<TData<TopicTagsInfo>> m820Y(Map<String, Object> paramMap, String bbsid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169767W(puid, paramMap).mo160392i(new o(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: Z */
    public LiveData<TData<String>> m821Z(Map<String, Object> paramMap) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d("https://lcyd.chaoxing.com/", true).m160426g(InterfaceC41941b.class)).m169762R(puid, paramMap).mo160392i(new d(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: a */
    public LiveData<TData<String>> m822a(Map<String, Object> paramMap, String bbsid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169791k(puid, paramMap).mo160392i(new s(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: b */
    public LiveData<TData<String>> m823b(Map<String, Object> paramMap) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d("https://lcyd.chaoxing.com/", true).m160426g(InterfaceC41941b.class)).m169781f(puid, paramMap).mo160392i(new e(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: c */
    public LiveData<TData<String>> m824c(Map<String, Object> paramMap) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d("https://lcyd.chaoxing.com/", true).m160426g(InterfaceC41941b.class)).m169737A0(puid, paramMap).mo160392i(new b0(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: e */
    public LiveData<TData<TopicTagsInfo>> m826e(Map<String, Object> paramMap, String bbsid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169775c(puid, paramMap).mo160392i(new i(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: f */
    public LiveData<C32518b<TMsg<TData<GroupAdMapBean>>>> m827f(Map<String, String> paramMap, String bbsid) {
        return ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169796m0(paramMap);
    }

    /* renamed from: g */
    public LiveData<TData<TopicTagsInfo>> m828g(Map<String, Object> paramMap, String bbsid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169814v0(puid, paramMap).mo160392i(new m(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: i */
    public LiveData<TData<String>> m830i(Map<String, Object> paramMap) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d("https://lcyd.chaoxing.com/", true).m160426g(InterfaceC41941b.class)).m169768X(puid, paramMap).mo160392i(new c(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: j */
    public LiveData<TData<String>> m831j(Map<String, Object> paramMap) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d("https://lcyd.chaoxing.com/", true).m160426g(InterfaceC41941b.class)).m169757M(puid, paramMap).mo160392i(new c0(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: l */
    public LiveData<C32518b<TMsg<TData<String>>>> m833l(Map<String, String> paramMap, String bbsid) {
        return ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169798n0(paramMap);
    }

    /* renamed from: m */
    public LiveData<TData<String>> m834m(Map<String, Object> paramMap) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d("https://lcyd.chaoxing.com/", true).m160426g(InterfaceC41941b.class)).m169799o(puid, paramMap).mo160392i(new a0(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: n */
    public LiveData<TData<String>> m835n(Map<String, Object> paramMap) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d("https://lcyd.chaoxing.com/", true).m160426g(InterfaceC41941b.class)).m169786h0(puid, paramMap).mo160392i(new z(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: o */
    public LiveData<TData<String>> m836o(Map<String, Object> paramMap, String bbsid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169749G0(puid, paramMap).mo160392i(new l0(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: p */
    public LiveData<TData<String>> m837p(Map<String, Object> paramMap, String bbsid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169800o0(puid, paramMap).mo160392i(new n(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: q */
    public LiveData<C32518b<TMsg<TData<String>>>> m838q(Map<String, String> paramMap, String bbsid) {
        return ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169750H(paramMap);
    }

    /* renamed from: r */
    public LiveData<TData<String>> m839r(Map<String, Object> paramMap, String bbsid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169807s(puid, paramMap).mo160392i(new u(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: s */
    public LiveData<TData<String>> m840s(Map<String, Object> paramMap) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d("https://lcyd.chaoxing.com/", true).m160426g(InterfaceC41941b.class)).m169754J(puid, paramMap).mo160392i(new y(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: t */
    public LiveData<TData<String>> m841t(Map<String, Object> paramMap, String bbsid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169748G(puid, paramMap).mo160392i(new h(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: y */
    public LiveData<C32518b<TMsg<TData<GroupAdMapList>>>> m846y(Map<String, String> paramMap, String bbsid) {
        return ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169815w(paramMap);
    }

    /* renamed from: z */
    public LiveData<TDataList<ReplyInfoBean>> m847z(Map<String, Object> paramMap) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d("https://lcyd.chaoxing.com/", true).m160426g(InterfaceC41941b.class)).m169752I(puid, paramMap).mo160392i(new w(mediatorLiveData));
        return mediatorLiveData;
    }
}
