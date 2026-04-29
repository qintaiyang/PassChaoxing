package com.chaoxing.mobile.group.p230ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttRedPacket;
import com.chaoxing.mobile.chat.p217ui.CreateRedPacketFragment;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.group.AtToInfo;
import com.chaoxing.mobile.group.C14183l;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupAuth;
import com.chaoxing.mobile.group.ReplyResult;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.TopicReply;
import com.chaoxing.mobile.group.TopicReplyCache;
import com.chaoxing.mobile.group.bean.CourseGroupClassItem;
import com.chaoxing.mobile.group.bean.IaskInfo;
import com.chaoxing.mobile.group.bean.TopicReplyItem;
import com.chaoxing.mobile.group.dao.C14140c0;
import com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment;
import com.chaoxing.mobile.group.topic.C14531c;
import com.chaoxing.mobile.group.topic.ReplySelectImageFragment;
import com.chaoxing.mobile.live.C16689r1;
import com.chaoxing.mobile.login.C16753a;
import com.chaoxing.mobile.redpaper.C20770b;
import com.chaoxing.mobile.redpaper.RedPaperParam;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.huawei.hms.push.constant.RemoteMessageConst;
import hk.C33668q;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.apache.http.message.BasicNameValuePair;
import p1063wv.C41243d;
import p774n2.C37853i;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicReplyEditorFragment extends BaseReplyEditorFragment {

    /* renamed from: l1 */
    public static final int f54846l1 = 65315;

    /* renamed from: m1 */
    public static final int f54847m1 = 65512;

    /* renamed from: n1 */
    public static final int f54848n1 = 65513;

    /* renamed from: o1 */
    public static final int f54849o1 = 65442;

    /* renamed from: p1 */
    public static final String f54850p1 = "courseGroupClassInfo";

    /* renamed from: c1 */
    public boolean f54851c1;

    /* renamed from: d1 */
    public Group f54852d1;

    /* renamed from: e1 */
    public Topic f54853e1;

    /* renamed from: f1 */
    public C14140c0 f54854f1;

    /* renamed from: g1 */
    public UUID f54855g1;

    /* renamed from: h1 */
    public CourseGroupClassItem f54856h1;

    /* renamed from: i1 */
    public IaskInfo f54857i1;

    /* renamed from: j1 */
    public boolean f54858j1;

    /* renamed from: k1 */
    public String f54859k1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicReplyEditorFragment$a */
    public class C15617a implements C16753a.c {
        public C15617a() {
        }

        @Override // com.chaoxing.mobile.login.C16753a.c
        /* renamed from: a */
        public void mo35347a() {
            TopicReplyEditorFragment.this.m60509fb();
        }
    }

    /* renamed from: eb */
    private void m60508eb() {
        C16753a.m64942c(this.f50515F, new C15617a());
    }

    /* renamed from: jb */
    public static TopicReplyEditorFragment m60511jb(Bundle bundle) {
        TopicReplyEditorFragment topicReplyEditorFragment = new TopicReplyEditorFragment();
        if (bundle != null) {
            topicReplyEditorFragment.setArguments(bundle);
        }
        return topicReplyEditorFragment;
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: Ba */
    public void mo56330Ba() {
        Group group;
        Bundle bundle = new Bundle();
        bundle.putInt(RemoteMessageConst.INPUT_TYPE, this.f50535n);
        Topic topic = this.f54853e1;
        if (topic != null && topic.getQuoteInfo() != null && this.f54853e1.getQuoteInfo().getReplySetting() != null) {
            bundle.putParcelable("replySetting", this.f54853e1.getQuoteInfo().getReplySetting());
        }
        Topic topic2 = this.f54853e1;
        if (topic2 != null && topic2.getUserAuth() != null && this.f54853e1.getUserAuth().getOperationAuth() != null) {
            bundle.putParcelable("operationAuth", this.f54853e1.getUserAuth().getOperationAuth());
        }
        bundle.putInt("imageMaxCount", this.f50517H);
        bundle.putString("from", ReplySelectImageFragment.f49467F);
        bundle.putBoolean("anonymousOpenState", this.f54858j1);
        bundle.putParcelable("editReply", this.f50531j);
        CourseGroupClassItem courseGroupClassItem = this.f54856h1;
        bundle.putBoolean("isRoleStudent", courseGroupClassItem != null && courseGroupClassItem.getRule() == 0);
        if (m56332Ea()) {
            bundle.putString("hintText", String.format(getString(C8207R.string.topic_reply_note_edit), this.f50531j.getCreater_name()));
            bundle.putString("historyText", this.f50531j.getContent());
            TopicReply topicReply = this.f50531j;
            if (topicReply != null && topicReply.getAttachment() != null) {
                bundle.putParcelableArrayList("attachments", (ArrayList) this.f50531j.getAttachment());
            }
            if (this.f50530i == null) {
                bundle.putBoolean("isFromMain", true);
                bundle.putParcelable("group", this.f54852d1);
            }
            List<TopicImage> img_data = this.f50531j.getImg_data();
            if (img_data != null && !img_data.isEmpty()) {
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (TopicImage topicImage : img_data) {
                    AlbumItem albumItem = new AlbumItem();
                    albumItem.setFromServer(true);
                    albumItem.setMediaUrl(topicImage.getImgUrl());
                    albumItem.setMediaType(AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal());
                    arrayList.add(albumItem);
                }
                bundle.putParcelableArrayList("historyImages", arrayList);
            }
        } else {
            mo56333Fa(bundle);
            if (this.f50530i == null) {
                String string = getString(C8207R.string.topic_review);
                IaskInfo iaskInfo = this.f54857i1;
                if (iaskInfo != null && !C26117w.m106867s(iaskInfo.getReplyPlaceholder())) {
                    string = this.f54857i1.getReplyPlaceholder();
                }
                if (m60514ib() || (group = this.f54852d1) == null || group.getReplyNeedCheck() != 1) {
                    bundle.putString("hintText", string);
                } else {
                    bundle.putString("hintText", "评论由管理员审核可见");
                }
                bundle.putBoolean("isFromMain", true);
                bundle.putParcelable("group", this.f54852d1);
            } else {
                bundle.putParcelable("group", this.f54852d1);
                bundle.putString("hintText", getString(C8207R.string.topiclist_code_Reply) + this.f50530i.getCreater_name());
            }
        }
        bundle.putInt("canChooseOriginalImg", this.f50514E);
        if (m60510hb(this.f54852d1)) {
            bundle.putBoolean("isCourseGroup", m60510hb(this.f54852d1));
        } else {
            GroupAuth groupAuth = this.f54852d1.getGroupAuth();
            if (groupAuth != null && groupAuth.getAddMem() == 1) {
                bundle.putBoolean("showExam", true);
                bundle.putBoolean("isManager", true);
            }
        }
        m56345Sa(bundle);
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: Fa */
    public void mo56333Fa(Bundle args) {
        TopicReplyCache topicReplyCacheM54377m;
        Group group = this.f54852d1;
        if (group == null || group.getId() == null || this.f54852d1.getId().equals("0") || (topicReplyCacheM54377m = this.f54854f1.m54377m(String.valueOf(this.f54853e1.getId()))) == null) {
            return;
        }
        if (this.f50530i == null && !this.f54851c1 && topicReplyCacheM54377m.getTopicId() == this.f54853e1.getId() && topicReplyCacheM54377m.getParentId() > 0) {
            TopicReply topicReply = new TopicReply();
            this.f50530i = topicReply;
            topicReply.setId(topicReplyCacheM54377m.getParentId());
            this.f50530i.setCreater_name(topicReplyCacheM54377m.getParentName());
        }
        args.putString("historyText", topicReplyCacheM54377m.getContent());
        List<AlbumItem> listM56346T9 = m56346T9(topicReplyCacheM54377m.getImages());
        if (listM56346T9.isEmpty()) {
            return;
        }
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        arrayList.addAll(listM56346T9);
        args.putParcelableArrayList("historyImages", arrayList);
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: V9 */
    public void mo56348V9() {
        Group group = this.f54852d1;
        if (group == null || TextUtils.isEmpty(group.getBbsid())) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40267b.f146621k + "testPaper/preAddQuestion?uid=%s&appType=6&notFromGroupCreateActive=false&groupId=%s", AccountManager.m97946E().m97969F().getPuid(), this.f54852d1.getId()));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setPostFields(m56362oa());
        Intent intent = new Intent(this.f50515F, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65442);
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: aa */
    public void mo56352aa() {
        Bundle bundle = new Bundle();
        RedPaperParam redPaperParam = new RedPaperParam();
        redPaperParam.setStype("3");
        bundle.putParcelable("attachs", redPaperParam);
        bundle.putInt("memberCount", this.f54852d1.getMem_count());
        bundle.putInt(C10883e.f36843a, C10883e.f36853f);
        C8107h.m31050e(this, CreateRedPacketFragment.class, bundle, 65513);
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: ab */
    public void mo56353ab(AttRedPacket attRedPacket, ReplyResult replyResult, List<Attachment> attachments) {
        C20770b.m82164f(this.f54852d1, this.f54853e1, this.f50531j, attachments);
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: ca */
    public void mo56355ca() {
        WebViewerParams webViewerParams = new WebViewerParams();
        Group group = this.f54852d1;
        webViewerParams.setUrl((group == null || C26117w.m106865q(group.getBbsid())) ? "" : C21883s.m86686G0(this.f50515F, 6, this.f54852d1.getBbsid(), this.f54852d1.getId()));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setPostFields(m56362oa());
        Intent intent = new Intent(this.f50515F, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65512);
    }

    /* renamed from: gb */
    public final Object m60513gb() {
        return C14531c.m56036i(this.f54856h1, 0);
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: ia */
    public String mo56361ia() {
        ArrayList arrayList = new ArrayList();
        if (this.f54855g1 == null) {
            this.f54855g1 = UUID.randomUUID();
        }
        arrayList.add(new BasicNameValuePair("puid", AccountManager.m97946E().m97969F().getPuid()));
        arrayList.add(new BasicNameValuePair("uuid", this.f54855g1 + ""));
        if (m56332Ea()) {
            arrayList.add(new BasicNameValuePair("rid", this.f50531j.getId() + ""));
        }
        if (this.f50530i != null) {
            arrayList.add(new BasicNameValuePair(C33668q.f128739i, this.f50530i.getId() + ""));
        }
        if (this.f54856h1 != null) {
            arrayList.add(new BasicNameValuePair("tag", m60513gb() + ""));
        }
        arrayList.add(new BasicNameValuePair("maxW", this.f50534m + ""));
        if (m56332Ea()) {
            arrayList.add(new BasicNameValuePair("topicId", this.f54853e1.getId() + ""));
            return C21883s.m87344yd(arrayList, this.f54852d1.getBbsid());
        }
        arrayList.add(new BasicNameValuePair("topicUUID", this.f54853e1.getUuid()));
        if (this.f50526Q) {
            arrayList.add(new BasicNameValuePair("anonymous", "1"));
        } else {
            arrayList.add(new BasicNameValuePair("anonymous", "0"));
        }
        return C21883s.m87282ub(arrayList, this.f54852d1.getBbsid());
    }

    /* renamed from: ib */
    public boolean m60514ib() {
        Group group = this.f54852d1;
        return (group == null || group.getGroupAuth() == null || this.f54852d1.getGroupAuth().getAddMem() != 1) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fb */
    public void m60509fb() {
        if (C16689r1.m64771c()) {
            C16689r1.m64774f(this.f50515F);
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m87331y0(this.f50515F, 1));
        webViewerParams.setUseClientTool(1);
        Intent intent = new Intent(this.f50515F, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65512);
    }

    /* renamed from: hb */
    private boolean m60510hb(Group group) {
        if (group.getDeptId() == 10000) {
            return true;
        }
        return false;
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: Ca */
    public boolean mo56331Ca(Bundle params) {
        super.mo56331Ca(params);
        if (params != null) {
            this.f54851c1 = params.getBoolean("replyBody");
            this.f54852d1 = (Group) params.getParcelable("group");
            Object objM47321d = C12265d.m47318b().m47321d("topic");
            if (objM47321d != null) {
                this.f54853e1 = (Topic) objM47321d;
                C12265d.m47318b().m47320c("topic");
            }
            this.f54857i1 = (IaskInfo) params.getParcelable("iaskInfo");
            this.f54858j1 = params.getBoolean("isAnonymousOpen");
            this.f54859k1 = params.getString("clazzId");
            this.f54856h1 = (CourseGroupClassItem) params.getParcelable("courseGroupClassInfo");
        }
        this.f54854f1 = new C14140c0(this.f50515F);
        if (this.f54852d1 != null && this.f54853e1 != null) {
            return true;
        }
        return false;
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: Ha */
    public void mo56335Ha() {
        m60508eb();
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: La */
    public void mo56339La(String msg) {
        Topic topic;
        super.mo56339La(msg);
        if (!m56332Ea() && (topic = this.f54853e1) != null) {
            this.f54854f1.m54373i(String.valueOf(topic.getId()));
        }
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: Pa */
    public void mo56343Pa(String replyText, String atContent, List<AlbumItem> selectedImages) throws Throwable {
        Group group;
        String strM107913D;
        if (!m56332Ea() && (group = this.f54852d1) != null && group.getId() != null && !this.f54852d1.getId().equals("0") && this.f54853e1 != null) {
            if (C26117w.m106865q(replyText) && selectedImages.isEmpty()) {
                this.f54854f1.m54373i(String.valueOf(this.f54853e1.getId()));
                return;
            }
            TopicReplyCache topicReplyCacheM54377m = this.f54854f1.m54377m(String.valueOf(this.f54853e1.getId()));
            if (topicReplyCacheM54377m == null || !C26117w.m106852d(replyText.trim(), topicReplyCacheM54377m.getContent()) || !m56358fa(selectedImages, m56346T9(topicReplyCacheM54377m.getImages()))) {
                if (selectedImages != null && !selectedImages.isEmpty()) {
                    try {
                        strM107913D = C41243d.m166798a().m107913D(selectedImages);
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                } else {
                    strM107913D = "";
                }
                TopicReplyCache topicReplyCache = new TopicReplyCache();
                topicReplyCache.setUid(AccountManager.m97946E().m97969F().getUid());
                topicReplyCache.setGroupId(this.f54852d1.getId());
                TopicReply topicReply = this.f50530i;
                if (topicReply != null) {
                    topicReplyCache.setParentId(topicReply.getId());
                    topicReplyCache.setParentName(this.f50530i.getCreater_name());
                }
                topicReplyCache.setTopicId(this.f54853e1.getId());
                topicReplyCache.setContent(replyText);
                topicReplyCache.setAtTo(atContent);
                topicReplyCache.setImages(strM107913D);
                this.f54854f1.m54381s(topicReplyCache);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0109  */
    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: xa */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo56365xa(TData<ReplyResult> data, String replyText, List<AtToInfo> remindList, List<Attachment> attachments) {
        Attachment attachment;
        C14183l.m54785a().m54786b();
        ReplyResult data2 = data.getData();
        TopicReply topicReply = new TopicReply();
        topicReply.setId(data2.getReplyId());
        topicReply.setContent(replyText);
        topicReply.setCreate_time(System.currentTimeMillis());
        topicReply.setImg_data(data2.getImg_data());
        topicReply.setAttachment(attachments);
        topicReply.setContentTag(data2.getContent());
        TopicReplyItem reply = data2.getReply();
        if (reply != null) {
            topicReply.setScore(reply.getScore());
            topicReply.setUuid(reply.getUuid() + "");
            if (TextUtils.equals(reply.getCreaterPuid() + "", AccountManager.m97946E().m97969F().getPuid())) {
                topicReply.setCreater_id(Integer.parseInt(AccountManager.m97946E().m97969F().getUid()));
                topicReply.setCreaterPuid(Integer.parseInt(AccountManager.m97946E().m97969F().getPuid()));
                topicReply.setCreater_name(AccountManager.m97946E().m97969F().getName());
            } else {
                topicReply.setCreater_id(reply.getCreater_id());
                topicReply.setCreaterPuid(reply.getCreaterPuid());
                topicReply.setIsAnonymous(1);
                topicReply.setCreater_name(reply.getCreaterName());
            }
        }
        if (this.f50530i == null) {
            if (reply != null) {
                if (TextUtils.equals(reply.getCreaterPuid() + "", AccountManager.m97946E().m97969F().getPuid())) {
                    topicReply.setPhoto(AccountManager.m97946E().m97969F().getPic());
                } else {
                    topicReply.setPhoto("");
                }
                topicReply.setFloor(data2.getFloor());
                topicReply.setCreaterFacility(AccountManager.m97946E().m97969F().getSchoolname());
                topicReply.setAtTo(data2.getAtTo());
            }
        } else {
            topicReply.setAtTo(data2.getAtTo());
        }
        if ((topicReply.getAtTo() == null || topicReply.getAtTo().size() == 0) && reply != null) {
            topicReply.setAtTo(reply.getAtTo());
        }
        if (attachments != null && !attachments.isEmpty() && (attachment = attachments.get(0)) != null && attachment.getAttachmentType() == 19 && attachment.getAtt_red_packet() != null) {
            C20770b.m82164f(this.f54852d1, this.f54853e1, topicReply, attachments);
        }
        m56341Oa();
        Bundle bundle = new Bundle();
        bundle.putInt(C37853i.f139777a, 1);
        bundle.putString("resultJson", data.getJson());
        bundle.putParcelable("reply", topicReply);
        BaseReplyEditorFragment.InterfaceC14603t interfaceC14603t = this.f50516G;
        if (interfaceC14603t != null) {
            interfaceC14603t.mo56371Z8(bundle);
        }
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: bb */
    public void mo56354bb(List<Attachment> attachments) {
    }

    /* renamed from: kb */
    private void m60512kb() {
    }
}
