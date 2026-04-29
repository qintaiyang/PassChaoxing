package com.chaoxing.mobile.notify.persistence;

import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import ax.C2815a;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.PraiseResult;
import com.chaoxing.mobile.group.ReplyPosition;
import com.chaoxing.mobile.group.TopicReply;
import com.chaoxing.mobile.note.NotePraiseUser;
import com.chaoxing.mobile.note.TListData;
import com.chaoxing.mobile.notify.InterfaceC19019a;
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
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TMsg;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import java.io.IOException;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p047bk.C2986a;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.notify.persistence.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C19075a {

    /* renamed from: a */
    public static C19075a f69792a = new C19075a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.persistence.a$a */
    public class a extends AbstractC33340c<List<Folders>> {
        public a() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public List<Folders> mo879a(ResponseBody responseBody) throws IOException {
            return C19075a.this.m75135G(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.persistence.a$b */
    public class b extends C2815a<List<Folders>> {
        public b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.persistence.a$c */
    public class c extends AbstractC33340c<TMsg<NoticeInfo>> {
        public c() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public TMsg<NoticeInfo> mo879a(ResponseBody responseBody) throws IOException {
            JSONObject jSONObjectOptJSONObject;
            String strString = responseBody.string();
            if (strString != null) {
                try {
                    JSONObject jSONObject = new JSONObject(strString);
                    TMsg<NoticeInfo> tMsg = new TMsg<>();
                    int iOptInt = jSONObject.optInt("result");
                    tMsg.setResult(iOptInt);
                    tMsg.setErrorMsg(jSONObject.optString("errorMsg"));
                    if (iOptInt == 1 && (jSONObjectOptJSONObject = jSONObject.optJSONObject("msg")) != null) {
                        NoticeInfo noticeInfo = (NoticeInfo) C41243d.m166798a().m107935r(jSONObjectOptJSONObject.toString(), NoticeInfo.class);
                        if (noticeInfo != null && !jSONObjectOptJSONObject.has("isread")) {
                            noticeInfo.setIsread(1);
                            noticeInfo.setRedDot(1);
                        }
                        tMsg.setMsg(noticeInfo);
                    }
                    return tMsg;
                } catch (JSONException unused) {
                    return null;
                }
            }
            return null;
        }
    }

    /* renamed from: q */
    public static C19075a m75128q() {
        return f69792a;
    }

    /* renamed from: A */
    public LiveData<C32518b<TData<ReplyPosition>>> m75129A(String noticeId, String idCode, String noticeUUID, String replyId) {
        return ((InterfaceC19019a) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19019a.class)).m74806A(AccountManager.m97946E().m97969F().getPuid(), noticeId, idCode, noticeUUID, replyId, "replyTo");
    }

    /* renamed from: B */
    public LiveData<C32518b<TDataList<TopicReply>>> m75130B(String noticeId, String sid, String noticeUUID, String lastValue, String order, String maxW, String from, String page) {
        return ((InterfaceC19019a) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19019a.class)).m74855w(AccountManager.m97946E().m97969F().getPuid(), noticeId, sid, noticeUUID, lastValue, order, maxW, from, page);
    }

    /* renamed from: C */
    public LiveData<C32518b<TData<NoticeDetailsPersonnel>>> m75131C(String noticeId, String idCode, String noticeUUID) {
        return ((InterfaceC19019a) C32535s.m132432d(C2986a.f3180f, true).m160426g(InterfaceC19019a.class)).m74832a(AccountManager.m97946E().m97969F().getPuid(), noticeId, idCode, noticeUUID);
    }

    /* renamed from: D */
    public LiveData<C32518b<TData<NoticeSelectSenderInfoList>>> m75132D() {
        return ((InterfaceC19019a) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19019a.class)).m74809D(AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getName());
    }

    /* renamed from: F */
    public LiveData<C32518b<TData<TNoticeData>>> m75134F(String lastGetId, String type, String notice_type, String from, String folderId, String read, String kw2, String tag) {
        return ((InterfaceC19019a) C32535s.m132432d(C2986a.f3180f, true).m160426g(InterfaceC19019a.class)).m74842j(AccountManager.m97946E().m97969F().getPuid(), lastGetId, type, notice_type, from, folderId, read, kw2, tag, "20", "0", "10", "30");
    }

    /* renamed from: H */
    public LiveData<C32518b<Result<String>>> m75136H(String data) {
        return ((InterfaceC19019a) C32535s.m132431c("https://mobilelearn.chaoxing.com/").m160426g(InterfaceC19019a.class)).m74830Y(AccountManager.m97946E().m97969F().getPuid(), data);
    }

    /* renamed from: I */
    public LiveData<C32518b<TData<NoticeReadResult>>> m75137I(String noticeId, String sid, String uuid) {
        return ((InterfaceC19019a) C32535s.m132432d(C2986a.f3180f, true).m160426g(InterfaceC19019a.class)).m74819N(AccountManager.m97946E().m97969F().getPuid(), noticeId, sid, uuid);
    }

    /* renamed from: J */
    public LiveData<C32518b<TData<NoticeInfo>>> m75138J(String noticeId, String noticeUUID, String sid) {
        return ((InterfaceC19019a) C32535s.m132432d(C2986a.f3180f, true).m160426g(InterfaceC19019a.class)).m74817L(AccountManager.m97946E().m97969F().getPuid(), noticeId, noticeUUID, sid);
    }

    /* renamed from: K */
    public LiveData<C32518b<TData<NoticeReplyTopResult>>> m75139K(String replyId) {
        return ((InterfaceC19019a) C32535s.m132432d(C2986a.f3180f, true).m160426g(InterfaceC19019a.class)).m74808C(AccountManager.m97946E().m97969F().getPuid(), replyId);
    }

    /* renamed from: L */
    public LiveData<C32518b<TData<String>>> m75140L(String idCode, String replyId, String noticeUUID) {
        return ((InterfaceC19019a) C32535s.m132432d(C2986a.f3180f, true).m160426g(InterfaceC19019a.class)).m74848p(AccountManager.m97946E().m97969F().getPuid(), idCode, replyId, noticeUUID);
    }

    /* renamed from: M */
    public LiveData<C32518b<TData<NoticeReplyTopResult>>> m75141M(String replyId) {
        return ((InterfaceC19019a) C32535s.m132432d(C2986a.f3180f, true).m160426g(InterfaceC19019a.class)).m74853u(AccountManager.m97946E().m97969F().getPuid(), replyId);
    }

    /* renamed from: N */
    public LiveData<C32518b<Result<String>>> m75142N(String data) {
        return ((InterfaceC19019a) C32535s.m132431c("https://mobilelearn.chaoxing.com/").m160426g(InterfaceC19019a.class)).m74854v(AccountManager.m97946E().m97969F().getPuid(), data);
    }

    /* renamed from: P */
    public LiveData<C32518b<TData<NoticeInfo>>> m75144P(Map<String, String> map) {
        return ((InterfaceC19019a) C32535s.m132432d(C2986a.f3180f, true).m160426g(InterfaceC19019a.class)).m74813H(AccountManager.m97946E().m97969F().getPuid(), m75133E(), map);
    }

    /* renamed from: Q */
    public LiveData<C32518b<TData<NoticeInfo>>> m75145Q(String noticeId, String idCode, String noticeUUID, String send_msg_email, String send_msg_sms, String send_msg_voice, String send_msg_app, String send_msg_wx, String puids, String un_puids) {
        return ((InterfaceC19019a) C32535s.m132432d(C2986a.f3180f, true).m160426g(InterfaceC19019a.class)).m74837e(AccountManager.m97946E().m97969F().getPuid(), noticeId, idCode, noticeUUID, send_msg_email, send_msg_sms, send_msg_voice, send_msg_app, send_msg_wx, puids, un_puids);
    }

    /* renamed from: R */
    public LiveData<C32518b<TData<NoticeInfo>>> m75146R(String noticeId, String noticeUUID, String sid) {
        return ((InterfaceC19019a) C32535s.m132432d(C2986a.f3180f, true).m160426g(InterfaceC19019a.class)).m74815J(AccountManager.m97946E().m97969F().getPuid(), noticeId, noticeUUID, sid);
    }

    /* renamed from: S */
    public LiveData<C32518b<TData<String>>> m75147S(String folderId, String keywordRule) {
        return ((InterfaceC19019a) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19019a.class)).m74858z(AccountManager.m97946E().m97969F().getPuid(), folderId, keywordRule);
    }

    /* renamed from: T */
    public void m75148T(LifecycleOwner owner, String folder_uuid, String folder_name, String top2, Observer<C32518b<TData<Folders>>> observer) {
        ((InterfaceC19019a) C32535s.m132432d(C2986a.f3180f, true).m160426g(InterfaceC19019a.class)).m74814I(AccountManager.m97946E().m97969F().getPuid(), folder_uuid, folder_name, top2).observe(owner, observer);
    }

    /* renamed from: U */
    public void m75149U(LifecycleOwner owner, String folderUUID, String folderName, String personRules, String keywordRules, String delFilterIds, String delKeywordFilterIds, Observer<C32518b<TData<Folders>>> observer) {
        ((InterfaceC19019a) C32535s.m132432d(C2986a.f3180f, true).m160426g(InterfaceC19019a.class)).m74857y(AccountManager.m97946E().m97969F().getPuid(), folderUUID, folderName, personRules, keywordRules, delFilterIds, delKeywordFilterIds).observe(owner, observer);
    }

    /* renamed from: V */
    public LiveData<C32518b<TData<NoticeInfo>>> m75150V(Map<String, String> map) {
        return ((InterfaceC19019a) C32535s.m132432d(C2986a.f3180f, true).m160426g(InterfaceC19019a.class)).m74826U(AccountManager.m97946E().m97969F().getPuid(), map);
    }

    /* renamed from: W */
    public LiveData<C32518b<TData<NoticeRecentReceiverDataInfo>>> m75151W(String uuid, int operateType, int sourceType) {
        return ((InterfaceC19019a) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19019a.class)).m74845m(AccountManager.m97946E().m97969F().getPuid(), uuid, operateType, sourceType);
    }

    /* renamed from: b */
    public LiveData<C32518b<TData<String>>> m75152b(String folderId, String rules) {
        return ((InterfaceC19019a) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19019a.class)).m74820O(AccountManager.m97946E().m97969F().getPuid(), folderId, rules);
    }

    /* renamed from: c */
    public LiveData<C32518b<TData<Folders>>> m75153c(String folder_name, String rules, String keywordRules) {
        return ((InterfaceC19019a) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19019a.class)).m74828W(AccountManager.m97946E().m97969F().getPuid(), folder_name, rules, keywordRules);
    }

    /* renamed from: d */
    public void m75154d(LifecycleOwner owner, String folder_uuid, String noticeIds, String idCodes, Observer<C32518b<TData<Folders>>> observer) {
        ((InterfaceC19019a) C32535s.m132432d(C2986a.f3180f, true).m160426g(InterfaceC19019a.class)).m74810E(AccountManager.m97946E().m97969F().getPuid(), folder_uuid, noticeIds, idCodes).observe(owner, observer);
    }

    /* renamed from: e */
    public LiveData<C32518b<TData>> m75155e(String noticeId, String collect) {
        return ((InterfaceC19019a) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19019a.class)).m74816K(AccountManager.m97946E().m97969F().getPuid(), noticeId, collect);
    }

    /* renamed from: f */
    public LiveData<C32518b<TData<PraiseResult>>> m75156f(String type, String relationId, String isPraise) {
        return ((InterfaceC19019a) C32535s.m132432d(C2986a.f3180f, true).m160426g(InterfaceC19019a.class)).m74811F(AccountManager.m97946E().m97969F().getPuid(), type, relationId, isPraise);
    }

    /* renamed from: g */
    public LiveData<C32518b<TData<NoticeRecentReceiverDataInfo>>> m75157g(String sourceType, String recentReceiver, String toccRecentReceiver) {
        return ((InterfaceC19019a) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19019a.class)).m74824S(AccountManager.m97946E().m97969F().getPuid(), sourceType, recentReceiver, toccRecentReceiver);
    }

    /* renamed from: h */
    public LiveData<C32518b<TData<NoticeInfo>>> m75158h(String noticeId, String sid, String noticeUUID) {
        return ((InterfaceC19019a) C32535s.m132432d(C2986a.f3180f, true).m160426g(InterfaceC19019a.class)).m74807B(AccountManager.m97946E().m97969F().getPuid(), noticeId, sid, noticeUUID);
    }

    /* renamed from: i */
    public LiveData<C32518b<TData<String>>> m75159i(JSONArray params, int type) {
        return ((InterfaceC19019a) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19019a.class)).m74825T(AccountManager.m97946E().m97969F().getPuid(), params == null ? "" : params.toString(), type);
    }

    /* renamed from: j */
    public LiveData<C32518b<TData<String>>> m75160j(String folderId, String filterId) {
        return ((InterfaceC19019a) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19019a.class)).m74852t(AccountManager.m97946E().m97969F().getPuid(), folderId, filterId);
    }

    /* renamed from: k */
    public void m75161k(LifecycleOwner owner, JSONArray folderUuids, JSONArray noticeIds, Observer<C32518b<TData<Folders>>> observer) {
        ((InterfaceC19019a) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19019a.class)).m74840h(AccountManager.m97946E().m97969F().getPuid(), folderUuids == null ? "" : folderUuids.toString(), noticeIds != null ? noticeIds.toString() : "").observe(owner, observer);
    }

    /* renamed from: l */
    public LiveData<C32518b<TMsg<String>>> m75162l(String noticeId, String sendTag, String idCode) {
        return ((InterfaceC19019a) C32535s.m132432d(C2986a.f3180f, true).m160426g(InterfaceC19019a.class)).m74835c(AccountManager.m97946E().m97969F().getPuid(), noticeId, sendTag, idCode);
    }

    /* renamed from: m */
    public LiveData<C32518b<TData<String>>> m75163m(String uuid) {
        return ((InterfaceC19019a) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19019a.class)).m74846n(AccountManager.m97946E().m97969F().getPuid(), uuid);
    }

    /* renamed from: n */
    public void m75164n(LifecycleOwner owner, String folderOrders, Observer<C32518b<TData<Folders>>> observer) {
        ((InterfaceC19019a) C32535s.m132432d(C2986a.f3180f, true).m160426g(InterfaceC19019a.class)).m74818M(AccountManager.m97946E().m97969F().getPuid(), folderOrders).observe(owner, observer);
    }

    /* renamed from: o */
    public LiveData<C32518b<TData<PullFilter>>> m75165o(String folderId, String lastId) {
        return ((InterfaceC19019a) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19019a.class)).m74831Z(AccountManager.m97946E().m97969F().getPuid(), folderId, lastId);
    }

    /* renamed from: r */
    public LiveData<C32518b<TDataList<Group>>> m75167r(int maxW, int mems_magnitude, String kw2, int page, int pageSize) {
        return ((InterfaceC19019a) C32535s.m132434f(C2986a.f3179e).m160426g(InterfaceC19019a.class)).m74843k(AccountManager.m97946E().m97969F().getPuid(), maxW, mems_magnitude, kw2, page, pageSize);
    }

    /* renamed from: t */
    public LiveData<C32518b<TData<List<NoticeReadInfo>>>> m75169t(String datas) {
        return ((InterfaceC19019a) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19019a.class)).m74850r(AccountManager.m97946E().m97969F().getPuid(), datas);
    }

    /* renamed from: u */
    public LiveData<C32518b<TData<NoticeSendAuthInfo>>> m75170u(String sourceType, String noticeId, String idCode, String noticeUUID) {
        return ((InterfaceC19019a) C32535s.m132432d(C2986a.f3180f, true).m160426g(InterfaceC19019a.class)).m74847o(AccountManager.m97946E().m97969F().getPuid(), sourceType, noticeId, idCode, noticeUUID);
    }

    /* renamed from: v */
    public LiveData<C32518b<TData<List<NoticeSendAuthInfo>>>> m75171v(String sourceType, String noticeId, String idCode, String noticeUUID, String remindTypes) {
        return ((InterfaceC19019a) C32535s.m132432d(C2986a.f3180f, true).m160426g(InterfaceC19019a.class)).m74834b(AccountManager.m97946E().m97969F().getPuid(), noticeId, idCode, noticeUUID, sourceType, remindTypes);
    }

    /* renamed from: w */
    public LiveData<C32518b<TListData<ContactPersonInfo>>> m75172w(String noticeId, String sid, String kw2, String lastId, String pageSize) {
        return ((InterfaceC19019a) C32535s.m132432d(C2986a.f3180f, true).m160426g(InterfaceC19019a.class)).m74839g(AccountManager.m97946E().m97969F().getPuid(), noticeId, sid, kw2, lastId, pageSize);
    }

    /* renamed from: x */
    public LiveData<C32518b<TDataList<NotePraiseUser>>> m75173x(String relationId, String lastId, String pageSize, String order, String page) {
        return ((InterfaceC19019a) C32535s.m132432d(C2986a.f3180f, true).m160426g(InterfaceC19019a.class)).m74833a0(AccountManager.m97946E().m97969F().getPuid(), "0", relationId, lastId, pageSize, order, page);
    }

    /* renamed from: y */
    public LiveData<C32518b<TDataReaderList>> m75174y(String noticeId, String noticeUUID, String s_noticeId, String isread, String kw2, String lastId, String pageSize, String page) {
        return ((InterfaceC19019a) C32535s.m132432d(C2986a.f3180f, true).m160426g(InterfaceC19019a.class)).m74838f(AccountManager.m97946E().m97969F().getPuid(), noticeId, noticeUUID, s_noticeId, isread, kw2, lastId, pageSize, page);
    }

    /* renamed from: z */
    public LiveData<C32518b<TData<List<NotifyHistory>>>> m75175z(int sourceType) {
        return ((InterfaceC19019a) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19019a.class)).m74821P(AccountManager.m97946E().m97969F().getPuid(), sourceType);
    }

    /* renamed from: E */
    public final String m75133E() {
        String string = UUID.randomUUID().toString();
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = Calendar.getInstance().get(1); i11 > 0; i11 /= 10) {
            sb2.insert(0, (char) ((i11 % 10) + 65));
        }
        sb2.insert(0, "$");
        sb2.append("$");
        sb2.append(string);
        return sb2.toString();
    }

    /* renamed from: G */
    public final List<Folders> m75135G(String ss2) {
        if (TextUtils.isEmpty(ss2)) {
            return null;
        }
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(ss2).optJSONArray("data");
            if (jSONArrayOptJSONArray != null) {
                return (List) C41243d.m166798a().m107936s(jSONArrayOptJSONArray.toString(), new b().m2969g());
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return null;
    }

    /* renamed from: O */
    public LiveData<C32518b<TData<NoticeInfo>>> m75143O(Map<String, String> map) {
        String strM75133E = m75133E();
        C6335d.m22919d().m23008u().mo22909i("sendNotice", " uuidNew " + strM75133E);
        return ((InterfaceC19019a) C32535s.m132432d(C2986a.f3180f, true).m160426g(InterfaceC19019a.class)).m74841i(AccountManager.m97946E().m97969F().getPuid(), strM75133E, map);
    }

    /* renamed from: p */
    public LiveData<C32518b<List<Folders>>> m75166p() {
        return ((InterfaceC19019a) C32535s.m132430b().m135176k(new a()).m135168c(C2986a.f3180f).m160426g(InterfaceC19019a.class)).m74836d(AccountManager.m97946E().m97969F().getPuid());
    }

    /* renamed from: s */
    public LiveData<C32518b<TMsg<NoticeInfo>>> m75168s(int sendTag, String id2, String sid, String noticeUUID, String s_noticeId, String maxW, long updateTime) {
        return ((InterfaceC19019a) C32535s.m132430b().m135176k(new c()).m135168c(C2986a.f3180f).m160426g(InterfaceC19019a.class)).m74827V(sendTag, AccountManager.m97946E().m97969F().getPuid(), id2, sid, noticeUUID, s_noticeId, maxW, updateTime + "");
    }
}
