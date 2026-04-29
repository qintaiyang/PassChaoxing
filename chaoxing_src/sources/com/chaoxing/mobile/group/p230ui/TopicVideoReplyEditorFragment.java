package com.chaoxing.mobile.group.p230ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttRedPacket;
import com.chaoxing.mobile.chat.p217ui.CreateRedPacketFragment;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.AtToInfo;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupAuth;
import com.chaoxing.mobile.group.ReplyResult;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.TopicReply;
import com.chaoxing.mobile.group.TopicReplyCache;
import com.chaoxing.mobile.group.bean.CourseGroupClassItem;
import com.chaoxing.mobile.group.dao.C14140c0;
import com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment;
import com.chaoxing.mobile.group.topic.C14531c;
import com.chaoxing.mobile.group.topic.ReplySelectImageFragment;
import com.chaoxing.mobile.live.C16689r1;
import com.chaoxing.mobile.login.C16753a;
import com.chaoxing.mobile.redpaper.RedPaperParam;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicVideoReplyEditorFragment extends BaseReplyEditorFragment {

    /* renamed from: l1 */
    public static final int f55394l1 = 65315;

    /* renamed from: m1 */
    public static final int f55395m1 = 65512;

    /* renamed from: n1 */
    public static final int f55396n1 = 65513;

    /* renamed from: o1 */
    public static final int f55397o1 = 65442;

    /* renamed from: p1 */
    public static final String f55398p1 = "courseGroupClassInfo";

    /* renamed from: c1 */
    public String f55399c1;

    /* renamed from: d1 */
    public String f55400d1;

    /* renamed from: e1 */
    public String f55401e1;

    /* renamed from: f1 */
    public boolean f55402f1;

    /* renamed from: g1 */
    public Group f55403g1;

    /* renamed from: h1 */
    public UUID f55404h1;

    /* renamed from: i1 */
    public String f55405i1;

    /* renamed from: j1 */
    public CourseGroupClassItem f55406j1;

    /* renamed from: k1 */
    public C14140c0 f55407k1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicVideoReplyEditorFragment$a */
    public class C15755a implements C16753a.c {
        public C15755a() {
        }

        @Override // com.chaoxing.mobile.login.C16753a.c
        /* renamed from: a */
        public void mo35347a() {
            TopicVideoReplyEditorFragment.this.m60935fb();
        }
    }

    /* renamed from: eb */
    private void m60934eb() {
        C16753a.m64942c(this.f50515F, new C15755a());
    }

    /* renamed from: gb */
    private Object m60936gb() {
        return C14531c.m56036i(this.f55406j1, 0);
    }

    /* renamed from: ib */
    public static TopicVideoReplyEditorFragment m60938ib(Bundle bundle) {
        TopicVideoReplyEditorFragment topicVideoReplyEditorFragment = new TopicVideoReplyEditorFragment();
        if (bundle != null) {
            topicVideoReplyEditorFragment.setArguments(bundle);
        }
        return topicVideoReplyEditorFragment;
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: Ba */
    public void mo56330Ba() {
        Bundle bundle = new Bundle();
        bundle.putInt(RemoteMessageConst.INPUT_TYPE, this.f50535n);
        bundle.putInt("imageMaxCount", this.f50517H);
        bundle.putString("from", ReplySelectImageFragment.f49467F);
        if (m56332Ea()) {
            bundle.putString("hintText", String.format(getString(C8207R.string.topic_reply_note_edit), this.f50531j.getCreater_name()));
            bundle.putString("historyText", this.f50531j.getContent());
            TopicReply topicReply = this.f50531j;
            if (topicReply != null && topicReply.getAttachment() != null) {
                bundle.putParcelableArrayList("attachments", (ArrayList) this.f50531j.getAttachment());
            }
            if (this.f50530i == null) {
                bundle.putBoolean("isFromMain", true);
                bundle.putParcelable("group", this.f55403g1);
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
            if (TextUtils.isEmpty(this.f55401e1)) {
                bundle.putString("hintText", getString(C8207R.string.something_xuexitong_reply));
            } else {
                bundle.putString("hintText", this.f55401e1);
            }
            if (TextUtils.isEmpty(this.f55400d1)) {
                bundle.putBoolean("isFromMain", true);
            } else {
                bundle.putBoolean("isFromMain", false);
            }
            bundle.putParcelable("group", this.f55403g1);
        }
        bundle.putInt("canChooseOriginalImg", this.f50514E);
        if (m60937hb(this.f55403g1)) {
            bundle.putBoolean("isCourseGroup", m60937hb(this.f55403g1));
        } else {
            GroupAuth groupAuth = this.f55403g1.getGroupAuth();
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
        Group group = this.f55403g1;
        if (group == null || group.getId() == null || this.f55403g1.getId().equals("0") || (topicReplyCacheM54377m = this.f55407k1.m54377m(String.valueOf(this.f55403g1.getId()))) == null) {
            return;
        }
        if (this.f50530i == null && !this.f55402f1) {
            if ((topicReplyCacheM54377m.getTopicId() + "").equals(this.f55403g1.getId()) && topicReplyCacheM54377m.getParentId() > 0) {
                TopicReply topicReply = new TopicReply();
                this.f50530i = topicReply;
                topicReply.setId(topicReplyCacheM54377m.getParentId());
                this.f50530i.setCreater_name(topicReplyCacheM54377m.getParentName());
            }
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
        Group group = this.f55403g1;
        if (group == null || TextUtils.isEmpty(group.getBbsid())) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40267b.f146621k + "testPaper/preAddQuestion?uid=%s&appType=6&notFromGroupCreateActive=false&groupId=%s", AccountManager.m97946E().m97969F().getPuid(), this.f55403g1.getId()));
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
        bundle.putInt("memberCount", this.f55403g1.getMem_count());
        bundle.putInt(C10883e.f36843a, C10883e.f36853f);
        C8107h.m31050e(this, CreateRedPacketFragment.class, bundle, 65513);
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: ca */
    public void mo56355ca() {
        WebViewerParams webViewerParams = new WebViewerParams();
        Group group = this.f55403g1;
        webViewerParams.setUrl((group == null || C26117w.m106865q(group.getBbsid())) ? "" : C21883s.m86686G0(this.f50515F, 6, this.f55403g1.getBbsid(), this.f55403g1.getId()));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setPostFields(m56362oa());
        Intent intent = new Intent(this.f50515F, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65512);
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: ia */
    public String mo56361ia() {
        ArrayList arrayList = new ArrayList();
        if (this.f55404h1 == null) {
            this.f55404h1 = UUID.randomUUID();
        }
        arrayList.add(new BasicNameValuePair("puid", AccountManager.m97946E().m97969F().getPuid()));
        arrayList.add(new BasicNameValuePair("bbsid", this.f55403g1.getBbsid()));
        arrayList.add(new BasicNameValuePair("dataUuid", this.f55399c1 + ""));
        if (this.f50534m > 0) {
            arrayList.add(new BasicNameValuePair("maxW", this.f50534m + ""));
        }
        if (m56332Ea()) {
            arrayList.add(new BasicNameValuePair("uuid", this.f55405i1 + ""));
            return C21883s.m86899Uc(arrayList);
        }
        arrayList.add(new BasicNameValuePair("uuid", this.f55404h1 + ""));
        if (!TextUtils.isEmpty(this.f55400d1)) {
            arrayList.add(new BasicNameValuePair("replyUuid", this.f55400d1 + ""));
        }
        return C21883s.m86970a(arrayList);
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: xa */
    public void mo56365xa(TData<ReplyResult> data, String replyText, List<AtToInfo> remindList, List<Attachment> attachments) {
        Group group;
        if (data != null) {
            if (data.getResult() != 1) {
                C6518a.m23606k(this.f50515F, !TextUtils.isEmpty(data.getMsg()) ? data.getMsg() : "评论失败").m23623s();
                return;
            }
            C14140c0 c14140c0 = this.f55407k1;
            if (c14140c0 != null && (group = this.f55403g1) != null) {
                c14140c0.m54373i(String.valueOf(group.getId()));
            }
            C6518a.m23606k(this.f50515F, data.getMsg()).m23623s();
            String json = data.getJson();
            if (TextUtils.isEmpty(json)) {
                return;
            }
            try {
                String strOptString = new JSONObject(json).optString("data");
                if (this.f50521L != 2) {
                    Intent intent = new Intent();
                    Bundle bundle = new Bundle();
                    bundle.putString("reply", strOptString);
                    intent.putExtra("args", bundle);
                    getActivity().setResult(-1, intent);
                    getActivity().finish();
                } else if (this.f50516G != null) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("reply", strOptString);
                    this.f50516G.mo56371Z8(bundle2);
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fb */
    public void m60935fb() {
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
    private boolean m60937hb(Group group) {
        if (group.getDeptId() == 10000) {
            return true;
        }
        return false;
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: Ca */
    public boolean mo56331Ca(Bundle params) {
        super.mo56331Ca(params);
        this.f55403g1 = (Group) params.getParcelable("group");
        this.f55399c1 = params.getString("dataUuid", "");
        this.f55405i1 = params.getString("updateUUID", "");
        this.f55407k1 = new C14140c0(this.f50515F);
        this.f55401e1 = params.getString("hintText", "");
        this.f55400d1 = params.getString("replyUuid", "");
        if (this.f55403g1 == null) {
            return false;
        }
        return true;
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: Ha */
    public void mo56335Ha() {
        m60934eb();
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: La */
    public void mo56339La(String msg) {
        super.mo56339La(msg);
        if (!m56332Ea()) {
            this.f55407k1.m54373i(String.valueOf(this.f55403g1.getId()));
        }
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: Pa */
    public void mo56343Pa(String replyText, String atContent, List<AlbumItem> selectedImages) throws Throwable {
        Group group;
        String strM107913D;
        if (!m56332Ea() && (group = this.f55403g1) != null && group.getId() != null && !this.f55403g1.getId().equals("0")) {
            if (C26117w.m106865q(replyText) && selectedImages.isEmpty()) {
                this.f55407k1.m54373i(String.valueOf(this.f55403g1.getId()));
                return;
            }
            TopicReplyCache topicReplyCacheM54377m = this.f55407k1.m54377m(String.valueOf(this.f55403g1.getId()));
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
                topicReplyCache.setGroupId(this.f55403g1.getId());
                TopicReply topicReply = this.f50530i;
                if (topicReply != null) {
                    topicReplyCache.setParentId(topicReply.getId());
                    topicReplyCache.setParentName(this.f50530i.getCreater_name());
                }
                topicReplyCache.setTopicId(Long.parseLong(this.f55403g1.getId()));
                topicReplyCache.setContent(replyText);
                topicReplyCache.setAtTo(atContent);
                topicReplyCache.setImages(strM107913D);
                this.f55407k1.m54381s(topicReplyCache);
            }
        }
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: Ra */
    public void mo56344Ra(BaseReplyEditorFragment.InterfaceC14603t onReplyCompletedListener) {
        super.mo56344Ra(onReplyCompletedListener);
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: bb */
    public void mo56354bb(List<Attachment> attachments) {
    }

    /* renamed from: jb */
    private void m60939jb() {
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: ab */
    public void mo56353ab(AttRedPacket attRedPacket, ReplyResult replyResult, List<Attachment> attachments) {
    }
}
