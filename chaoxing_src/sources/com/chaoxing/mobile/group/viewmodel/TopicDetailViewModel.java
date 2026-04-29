package com.chaoxing.mobile.group.viewmodel;

import ai.C0151d;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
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
import com.chaoxing.study.contacts.C24207u;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TDataListNew;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.util.C26117w;
import de.C32518b;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicDetailViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final C0151d f56827a;

    /* renamed from: A */
    public LiveData<TData<TGroupAuthority<GroupAuthorityBean>>> m61630A(Map<String, Object> paramMap, String bbsid) {
        return this.f56827a.m798B(paramMap, bbsid);
    }

    /* renamed from: B */
    public LiveData<TData<TopicVideoTagList>> m61631B(String bbisd) {
        return this.f56827a.m799D(bbisd);
    }

    /* renamed from: C */
    public LiveData<TData<TopicParseList<GroupManagerList>>> m61632C(Map<String, Object> paramMap, String bbsid) {
        return this.f56827a.m800E(paramMap, bbsid);
    }

    /* renamed from: D */
    public LiveData<TDataListNew<TopicTagsInfo>> m61633D(Map<String, Object> paramMap, String bbsid) {
        return this.f56827a.m802G(paramMap, bbsid);
    }

    /* renamed from: E */
    public LiveData<TData<TopicParseList<RemindListBean>>> m61634E(Map<String, Object> paramMap, String bbsid) {
        return this.f56827a.m803H(paramMap, bbsid);
    }

    /* renamed from: F */
    public LiveData<String> m61635F(C24207u personGroupDataManager, List<PraiseUser> praiseUserList) {
        return this.f56827a.m801F(personGroupDataManager, praiseUserList);
    }

    /* renamed from: G */
    public LiveData<TDataList<ReplyInfoBean>> m61636G(Map<String, Object> paramMap) {
        return this.f56827a.m804I(paramMap);
    }

    /* renamed from: H */
    public LiveData<TDataList<TopicReply>> m61637H(Long topicId, String uuid, int maxW, Map<String, Object> paramMap, String bbsid) {
        return this.f56827a.m805J(topicId, uuid, maxW, paramMap, bbsid);
    }

    /* renamed from: I */
    public LiveData<TData<TopicBody>> m61638I(String topicId, String uuid, int mContentImgMaxW, Map<String, Object> paramMap, String bbsid) {
        return this.f56827a.m806K(topicId, uuid, mContentImgMaxW, paramMap, bbsid);
    }

    /* renamed from: K */
    public LiveData<TDataListNew<TopicTagsInfo>> m61640K(String bbisd) {
        return this.f56827a.m808M(bbisd);
    }

    /* renamed from: L */
    public LiveData<TData<String>> m61641L(Map<String, Object> paramMap, String bbsid) {
        return this.f56827a.m809N(paramMap, bbsid);
    }

    /* renamed from: M */
    public LiveData<TData<PraiseResult>> m61642M(String uuid, String bbsid) {
        return this.f56827a.m810O(uuid, bbsid);
    }

    /* renamed from: N */
    public LiveData<C32518b<TMsg<TData<String>>>> m61643N(Map<String, String> paramMap, String bbsid) {
        return this.f56827a.m811P(paramMap, bbsid);
    }

    /* renamed from: O */
    public LiveData<TData<String>> m61644O(Map<String, Object> paramMap, String bbsid) {
        return this.f56827a.m812Q(paramMap, bbsid);
    }

    /* renamed from: P */
    public LiveData<TData<TopicEditResult>> m61645P(Map<String, Object> paramMap, String bbsid) {
        return this.f56827a.m825d(paramMap, bbsid);
    }

    /* renamed from: Q */
    public LiveData<TData<TopicEditResult>> m61646Q(String uuid, Map<String, Object> paramMap, String bbsid) {
        return this.f56827a.m813R(uuid, paramMap, bbsid);
    }

    /* renamed from: R */
    public LiveData<TData<TopicEditResult>> m61647R(String uuid, Map<String, Object> paramMap, String bbsid) {
        return this.f56827a.m814S(uuid, paramMap, bbsid);
    }

    /* renamed from: S */
    public LiveData<TData<String>> m61648S(Map<String, Object> paramMap, String bbsid) {
        return this.f56827a.m815T(paramMap, bbsid);
    }

    /* renamed from: T */
    public LiveData<TData<String>> m61649T(Map<String, Object> paramMap, String bbsid) {
        return this.f56827a.m816U(paramMap, bbsid);
    }

    /* renamed from: U */
    public LiveData<TData<String>> m61650U(Map<String, Object> paramMap, String bbsid) {
        return this.f56827a.m817V(paramMap, bbsid);
    }

    /* renamed from: V */
    public LiveData<TData<TopicTagsInfo>> m61651V(Map<String, Object> paramMap, String bbsid) {
        return this.f56827a.m818W(paramMap, bbsid);
    }

    /* renamed from: W */
    public LiveData<TData<String>> m61652W(Map<String, Object> paramMap, String bbsid) {
        return this.f56827a.m819X(paramMap, bbsid);
    }

    /* renamed from: X */
    public LiveData<TData<TopicTagsInfo>> m61653X(Map<String, Object> paramMap, String bbsid) {
        return this.f56827a.m820Y(paramMap, bbsid);
    }

    /* renamed from: Y */
    public LiveData<TData<String>> m61654Y(Map<String, Object> paramMap) {
        return this.f56827a.m821Z(paramMap);
    }

    /* renamed from: a */
    public LiveData<TData<String>> m61655a(Map<String, Object> paramMap, String bbsid) {
        return this.f56827a.m822a(paramMap, bbsid);
    }

    /* renamed from: b */
    public LiveData<TData<String>> m61656b(Map<String, Object> paramMap) {
        return this.f56827a.m823b(paramMap);
    }

    /* renamed from: c */
    public LiveData<TData<String>> m61657c(Map<String, Object> paramMap) {
        return this.f56827a.m824c(paramMap);
    }

    /* renamed from: d */
    public LiveData<TData<TopicTagsInfo>> m61658d(Map<String, Object> paramMap, String bbsid) {
        return this.f56827a.m826e(paramMap, bbsid);
    }

    /* renamed from: e */
    public LiveData<C32518b<TMsg<TData<GroupAdMapBean>>>> m61659e(Map<String, String> paramMap, String bbsid) {
        return this.f56827a.m827f(paramMap, bbsid);
    }

    /* renamed from: f */
    public LiveData<TData<TopicTagsInfo>> m61660f(Map<String, Object> paramMap, String bbsid) {
        return this.f56827a.m828g(paramMap, bbsid);
    }

    /* renamed from: g */
    public LiveData<TData<TopicEditResult>> m61661g(Map<String, Object> paramMap, String bbsid) {
        return this.f56827a.m829h(paramMap, bbsid);
    }

    /* renamed from: h */
    public LiveData<TData<String>> m61662h(Map<String, Object> paramMap) {
        return this.f56827a.m830i(paramMap);
    }

    /* renamed from: i */
    public LiveData<TData<String>> m61663i(Map<String, Object> paramMap) {
        return this.f56827a.m831j(paramMap);
    }

    /* renamed from: j */
    public LiveData<TData<PraiseResult>> m61664j(String uuid, String bbsid) {
        return this.f56827a.m832k(uuid, bbsid);
    }

    /* renamed from: k */
    public LiveData<C32518b<TMsg<TData<String>>>> m61665k(Map<String, String> paramMap, String bbsid) {
        return this.f56827a.m833l(paramMap, bbsid);
    }

    /* renamed from: l */
    public LiveData<TData<String>> m61666l(Map<String, Object> paramMap) {
        return this.f56827a.m834m(paramMap);
    }

    /* renamed from: m */
    public LiveData<TData<String>> m61667m(Map<String, Object> paramMap) {
        return this.f56827a.m835n(paramMap);
    }

    /* renamed from: n */
    public LiveData<TData<String>> m61668n(Map<String, Object> paramMap, String bbsid) {
        return this.f56827a.m836o(paramMap, bbsid);
    }

    /* renamed from: o */
    public LiveData<TData<String>> m61669o(Map<String, Object> paramMap, String bbsid) {
        return this.f56827a.m837p(paramMap, bbsid);
    }

    /* renamed from: p */
    public LiveData<C32518b<TMsg<TData<String>>>> m61670p(Map<String, String> paramMap, String bbsid) {
        return this.f56827a.m838q(paramMap, bbsid);
    }

    /* renamed from: q */
    public LiveData<TData<String>> m61671q(Map<String, Object> paramMap, String bbsid) {
        return this.f56827a.m839r(paramMap, bbsid);
    }

    /* renamed from: r */
    public LiveData<TData<String>> m61672r(Map<String, Object> paramMap) {
        return this.f56827a.m840s(paramMap);
    }

    /* renamed from: s */
    public LiveData<TData<String>> m61673s(Map<String, Object> paramMap, String bbsid) {
        return this.f56827a.m841t(paramMap, bbsid);
    }

    /* renamed from: t */
    public LiveData<TData<String>> m61674t(String circleId, String topicId, Map<String, String> paramMap, String bbsid) {
        return this.f56827a.m843v(circleId, topicId, paramMap, bbsid);
    }

    /* renamed from: u */
    public LiveData<TData<String>> m61675u(Long topicId, String replyId, Map<String, String> paramMap, String bbsid) {
        return this.f56827a.m842u(topicId, replyId, paramMap, bbsid);
    }

    /* renamed from: v */
    public LiveData<TData<TPageOffTopicList<Topic>>> m61676v(Map<String, Object> paramMap, String bbsid) {
        return this.f56827a.m844w(paramMap, bbsid);
    }

    /* renamed from: w */
    public LiveData<TData<List<ScoreItem>>> m61677w(int puid, String uuids, int score, String bbsid) {
        return this.f56827a.m845x(puid, uuids, score, bbsid);
    }

    /* renamed from: x */
    public LiveData<C32518b<TMsg<TData<GroupAdMapList>>>> m61678x(Map<String, String> paramMap, String bbsid) {
        return this.f56827a.m846y(paramMap, bbsid);
    }

    /* renamed from: y */
    public LiveData<TDataList<ReplyInfoBean>> m61679y(Map<String, Object> paramMap) {
        return this.f56827a.m847z(paramMap);
    }

    /* renamed from: z */
    public LiveData<TData<TopicParseList<CommModuleSetupBean>>> m61680z(Map<String, Object> paramMap, String bbsid) {
        return this.f56827a.m797A(paramMap, bbsid);
    }

    public TopicDetailViewModel(@NonNull Application application) {
        super(application);
        this.f56827a = C0151d.m796C();
    }

    /* renamed from: J */
    public LiveData<TDataList<TopicReply>> m61639J(Topic topic, int maxW, Map<String, String> paramMap, String bbsid) {
        String uuid = topic.getUuid();
        if (C26117w.m106867s(uuid)) {
            paramMap.put("topicId", String.valueOf(topic.getId()));
        } else {
            paramMap.put("uuid", uuid);
        }
        return this.f56827a.m807L(uuid, maxW, paramMap, bbsid);
    }
}
