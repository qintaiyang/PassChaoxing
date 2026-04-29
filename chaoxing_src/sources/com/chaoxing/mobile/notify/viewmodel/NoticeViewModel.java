package com.chaoxing.mobile.notify.viewmodel;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.PraiseResult;
import com.chaoxing.mobile.group.ReplyPosition;
import com.chaoxing.mobile.group.TopicReply;
import com.chaoxing.mobile.note.NotePraiseUser;
import com.chaoxing.mobile.note.TListData;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.notify.NoticeReplyTopResult;
import com.chaoxing.mobile.notify.NotifyHistory;
import com.chaoxing.mobile.notify.bean.Folders;
import com.chaoxing.mobile.notify.bean.NoticeDetailsPersonnel;
import com.chaoxing.mobile.notify.bean.NoticeReadInfo;
import com.chaoxing.mobile.notify.bean.NoticeReadResult;
import com.chaoxing.mobile.notify.bean.NoticeRecentReceiverDataInfo;
import com.chaoxing.mobile.notify.bean.NoticeSelectSenderInfoList;
import com.chaoxing.mobile.notify.bean.NoticeSendAuthInfo;
import com.chaoxing.mobile.notify.bean.PullFilter;
import com.chaoxing.mobile.notify.bean.TDataReaderList;
import com.chaoxing.mobile.notify.bean.TNoticeData;
import com.chaoxing.mobile.notify.persistence.C19075a;
import com.chaoxing.mobile.notify.persistence.C19077c;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TMsg;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import hk.C33659h;
import java.util.List;
import java.util.Map;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeViewModel extends AndroidViewModel {

    /* renamed from: a */
    public C19075a f72088a;

    /* renamed from: b */
    public MediatorLiveData<List<Folders>> f72089b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.viewmodel.NoticeViewModel$a */
    public class C19658a implements Observer<C32518b<List<Folders>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f72090a;

        public C19658a(final LiveData val$liveData) {
            this.f72090a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<List<Folders>> response) {
            if (!response.m132375f()) {
                NoticeViewModel.this.f72089b.removeSource(this.f72090a);
                if (response.m132376g()) {
                    NoticeViewModel.this.f72089b.setValue(response.f125855c);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.viewmodel.NoticeViewModel$b */
    public class C19659b implements InterfaceC40498c<Integer> {

        /* renamed from: a */
        public final /* synthetic */ Context f72092a;

        /* renamed from: b */
        public final /* synthetic */ MediatorLiveData f72093b;

        public C19659b(final Context val$context, final MediatorLiveData val$liveData) {
            this.f72092a = val$context;
            this.f72093b = val$liveData;
        }

        /* renamed from: a */
        public Integer m77493a() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f72093b.postValue(Integer.valueOf(C33659h.m136085t(this.f72092a).m136143s()));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Integer doInBackground() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            Integer numM77493a = m77493a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return numM77493a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.viewmodel.NoticeViewModel$c */
    public class C19660c implements InterfaceC40498c<Integer> {

        /* renamed from: a */
        public final /* synthetic */ Context f72095a;

        /* renamed from: b */
        public final /* synthetic */ MediatorLiveData f72096b;

        public C19660c(final Context val$context, final MediatorLiveData val$liveData) {
            this.f72095a = val$context;
            this.f72096b = val$liveData;
        }

        /* renamed from: a */
        public Integer m77494a() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f72096b.postValue(Integer.valueOf(C33659h.m136085t(this.f72095a).m136136o0()));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Integer doInBackground() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            Integer numM77494a = m77494a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return numM77494a;
        }
    }

    /* renamed from: A */
    public LiveData<C32518b<TData<ReplyPosition>>> m77448A(String noticeId, String idCode, String noticeUUID, String replyId) {
        return this.f72088a.m75129A(noticeId, idCode, noticeUUID, replyId);
    }

    /* renamed from: B */
    public LiveData<C32518b<TDataList<TopicReply>>> m77449B(String noticeId, String sid, String noticeUUID, String lastValue, String order, String maxW, String from, String page) {
        return this.f72088a.m75130B(noticeId, sid, noticeUUID, lastValue, order, maxW, from, page);
    }

    /* renamed from: C */
    public LiveData<C32518b<TData<NoticeDetailsPersonnel>>> m77450C(String noticeId, String idCode, String noticeUUID) {
        return this.f72088a.m75131C(noticeId, idCode, noticeUUID);
    }

    /* renamed from: D */
    public LiveData<C32518b<TData<NoticeSelectSenderInfoList>>> m77451D() {
        return this.f72088a.m75132D();
    }

    /* renamed from: E */
    public LiveData<C32518b<TData<TNoticeData>>> m77452E(String lastGetId, String type, String notice_type, String from, String folderId, String read, String kw2, String tag) {
        return this.f72088a.m75134F(lastGetId, type, notice_type, from, folderId, read, kw2, tag);
    }

    /* renamed from: F */
    public LiveData<C32518b<Result<String>>> m77453F(String data) {
        return this.f72088a.m75136H(data);
    }

    /* renamed from: G */
    public LiveData<C32518b<TData<NoticeReadResult>>> m77454G(String noticeId, String sid, String uuid) {
        return this.f72088a.m75137I(noticeId, sid, uuid);
    }

    /* renamed from: H */
    public LiveData<C32518b<TData<NoticeInfo>>> m77455H(String noticeId, String noticeUUID, String sid) {
        return this.f72088a.m75138J(noticeId, noticeUUID, sid);
    }

    /* renamed from: I */
    public LiveData<C32518b<TData<NoticeReplyTopResult>>> m77456I(String replyId) {
        return this.f72088a.m75139K(replyId);
    }

    /* renamed from: J */
    public LiveData<C32518b<TData<String>>> m77457J(String idCode, String replyId, String noticeUUID) {
        return this.f72088a.m75140L(idCode, replyId, noticeUUID);
    }

    /* renamed from: K */
    public LiveData<C32518b<TData<NoticeReplyTopResult>>> m77458K(String replyId) {
        return this.f72088a.m75141M(replyId);
    }

    /* renamed from: L */
    public LiveData<C32518b<Result<String>>> m77459L(String data) {
        return this.f72088a.m75142N(data);
    }

    /* renamed from: M */
    public LiveData<C32518b<TData<NoticeInfo>>> m77460M(Map<String, String> map) {
        return this.f72088a.m75143O(map);
    }

    /* renamed from: N */
    public LiveData<C32518b<TData<NoticeInfo>>> m77461N(Map<String, String> map) {
        return this.f72088a.m75144P(map);
    }

    /* renamed from: O */
    public LiveData<C32518b<TData<NoticeInfo>>> m77462O(String noticeId, String idCode, String noticeUUID, String send_msg_email, String send_msg_sms, String send_msg_voice, String send_msg_app, String send_msg_wx, String puids, String un_puids) {
        return this.f72088a.m75145Q(noticeId, idCode, noticeUUID, send_msg_email, send_msg_sms, send_msg_voice, send_msg_app, send_msg_wx, puids, un_puids);
    }

    /* renamed from: P */
    public LiveData<C32518b<TData<NoticeInfo>>> m77463P(String noticeId, String noticeUUID, String sid) {
        return this.f72088a.m75146R(noticeId, noticeUUID, sid);
    }

    /* renamed from: Q */
    public LiveData<C32518b<TData<String>>> m77464Q(String folderId, String keywordRule) {
        return this.f72088a.m75147S(folderId, keywordRule);
    }

    /* renamed from: R */
    public LiveData<C32518b<TData<NoticeInfo>>> m77465R(Map<String, String> map) {
        return this.f72088a.m75150V(map);
    }

    /* renamed from: S */
    public LiveData<C32518b<TData<NoticeRecentReceiverDataInfo>>> m77466S(String uuid, int operateType, int sourceType) {
        return this.f72088a.m75151W(uuid, operateType, sourceType);
    }

    /* renamed from: b */
    public LiveData<C32518b<TData<String>>> m77467b(String folderId, String rules) {
        return this.f72088a.m75152b(folderId, rules);
    }

    /* renamed from: c */
    public LiveData<C32518b<TData<Folders>>> m77468c(String folder_name, String rules, String keywordRules) {
        return this.f72088a.m75153c(folder_name, rules, keywordRules);
    }

    /* renamed from: d */
    public LiveData<C32518b<TData>> m77469d(String noticeId, String collect) {
        return this.f72088a.m75155e(noticeId, collect);
    }

    /* renamed from: e */
    public LiveData<C32518b<TData<PraiseResult>>> m77470e(String type, String relationId, String isPraise) {
        return this.f72088a.m75156f(type, relationId, isPraise);
    }

    /* renamed from: f */
    public LiveData<C32518b<TData<NoticeRecentReceiverDataInfo>>> m77471f(String sourceType, String recentReceiver, String toccRecentReceiver) {
        return this.f72088a.m75157g(sourceType, recentReceiver, toccRecentReceiver);
    }

    /* renamed from: g */
    public LiveData<C32518b<TData<NoticeInfo>>> m77472g(String noticeId, String sid, String noticeUUID) {
        return this.f72088a.m75158h(noticeId, sid, noticeUUID);
    }

    /* renamed from: h */
    public LiveData<C32518b<TData<String>>> m77473h(String folderId, String filterId) {
        return this.f72088a.m75160j(folderId, filterId);
    }

    /* renamed from: i */
    public LiveData<C32518b<TMsg<String>>> m77474i(String noticeId, String sendTag, String idCode) {
        return this.f72088a.m75162l(noticeId, sendTag, idCode);
    }

    /* renamed from: j */
    public LiveData<C32518b<TData<String>>> m77475j(String uuid) {
        return this.f72088a.m75163m(uuid);
    }

    /* renamed from: k */
    public LiveData<C32518b<TData<PullFilter>>> m77476k(String folderId, String lastId) {
        return this.f72088a.m75165o(folderId, lastId);
    }

    /* renamed from: m */
    public LiveData<C32518b<TDataList<Group>>> m77478m(int maxW, int mems_magnitude, String kw2, int page, int pageSize) {
        return this.f72088a.m75167r(maxW, mems_magnitude, kw2, page, pageSize);
    }

    /* renamed from: n */
    public LiveData<C32518b<TMsg<NoticeInfo>>> m77479n(int sendTag, String id2, String sid, String noticeUUID, String s_noticeId, String maxW) {
        return this.f72088a.m75168s(sendTag, id2, sid, noticeUUID, s_noticeId, maxW, 0L);
    }

    /* renamed from: o */
    public LiveData<C32518b<TMsg<NoticeInfo>>> m77480o(int sendTag, String id2, String sid, String noticeUUID, String s_noticeId, String maxW, long updateTime) {
        return this.f72088a.m75168s(sendTag, id2, sid, noticeUUID, s_noticeId, maxW, updateTime);
    }

    /* renamed from: p */
    public LiveData<Integer> m77481p(Context context) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new C19659b(context, mediatorLiveData)).execute();
        return mediatorLiveData;
    }

    /* renamed from: q */
    public void m77482q() {
        LiveData<C32518b<List<Folders>>> liveDataM75166p = this.f72088a.m75166p();
        this.f72089b.addSource(liveDataM75166p, new C19658a(liveDataM75166p));
    }

    /* renamed from: r */
    public LiveData<List<Folders>> m77483r() {
        return this.f72089b;
    }

    /* renamed from: s */
    public LiveData<C32518b<TData<List<NoticeReadInfo>>>> m77484s(String datas) {
        return this.f72088a.m75169t(datas);
    }

    /* renamed from: t */
    public LiveData<C32518b<TData<NoticeSendAuthInfo>>> m77485t(String sourceType, String noticeId, String idCode, String noticeUUID) {
        return this.f72088a.m75170u(sourceType, noticeId, idCode, noticeUUID);
    }

    /* renamed from: u */
    public LiveData<C32518b<TData<List<NoticeSendAuthInfo>>>> m77486u(String sourceType, String noticeId, String idCode, String noticeUUID, String remindTypes) {
        return this.f72088a.m75171v(sourceType, noticeId, idCode, noticeUUID, remindTypes);
    }

    /* renamed from: v */
    public LiveData<Integer> m77487v(Context context) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new C19660c(context, mediatorLiveData)).execute();
        return mediatorLiveData;
    }

    /* renamed from: w */
    public LiveData<C32518b<TListData<ContactPersonInfo>>> m77488w(String noticeId, String sid, String kw2, String lastId, String pageSize) {
        return this.f72088a.m75172w(noticeId, sid, kw2, lastId, pageSize);
    }

    /* renamed from: x */
    public LiveData<C32518b<TDataList<NotePraiseUser>>> m77489x(String relationId, String lastId, String pageSize, String order, String page) {
        return this.f72088a.m75173x(relationId, lastId, pageSize, order, page);
    }

    /* renamed from: y */
    public LiveData<C32518b<TDataReaderList>> m77490y(String noticeId, String noticeUUID, String s_noticeId, String isread, String kw2, String lastId, String pageSize, String page) {
        return this.f72088a.m75174y(noticeId, noticeUUID, s_noticeId, isread, kw2, lastId, pageSize, page);
    }

    /* renamed from: z */
    public LiveData<C32518b<TData<List<NotifyHistory>>>> m77491z(int sourceType) {
        return this.f72088a.m75175z(sourceType);
    }

    public NoticeViewModel(@NonNull Application application) {
        super(application);
        this.f72089b = new MediatorLiveData<>();
        this.f72088a = C19075a.m75128q();
    }

    /* renamed from: l */
    public LiveData<NoticeInfo> m77477l(int noticeId, int sendTag) {
        return C19077c.m75179b().m75180c(noticeId, sendTag);
    }
}
