package com.chaoxing.mobile.notify.p239ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttRedPacket;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.group.ReplyResult;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.TopicReply;
import com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment;
import com.chaoxing.mobile.live.C16689r1;
import com.chaoxing.mobile.login.C16753a;
import com.chaoxing.mobile.note.util.C18593k;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.redpaper.RedPaperParam;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.util.C26117w;
import com.huawei.hms.push.constant.RemoteMessageConst;
import hk.C33668q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import junit.framework.C35212b;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeReplyEditorFragment extends BaseReplyEditorFragment {

    /* renamed from: c1 */
    public NoticeInfo f70913c1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeReplyEditorFragment$a */
    public class C19378a implements C16753a.c {
        public C19378a() {
        }

        @Override // com.chaoxing.mobile.login.C16753a.c
        /* renamed from: a */
        public void mo35347a() {
            NoticeReplyEditorFragment.this.m76335fb();
        }
    }

    /* renamed from: eb */
    private void m76334eb() {
        C16753a.m64942c(this.f50515F, new C19378a());
    }

    /* renamed from: hb */
    public static NoticeReplyEditorFragment m76337hb(Bundle bundle) {
        NoticeReplyEditorFragment noticeReplyEditorFragment = new NoticeReplyEditorFragment();
        if (bundle != null) {
            noticeReplyEditorFragment.setArguments(bundle);
        }
        return noticeReplyEditorFragment;
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: Ba */
    public void mo56330Ba() {
        Bundle bundle = new Bundle();
        bundle.putInt(RemoteMessageConst.INPUT_TYPE, this.f50535n);
        bundle.putInt(C10883e.f36843a, this.f50542u);
        bundle.putInt("imageMaxCount", this.f50517H);
        if (m56332Ea()) {
            bundle.putString("hintText", String.format(getString(C8207R.string.topic_reply_note_edit), this.f50531j.getCreater_name()));
            bundle.putString("historyText", this.f50531j.getContent());
            TopicReply topicReply = this.f50531j;
            if (topicReply != null && topicReply.getAttachment() != null) {
                bundle.putParcelableArrayList("attachments", (ArrayList) this.f50531j.getAttachment());
            }
            if (this.f50530i == null) {
                bundle.putBoolean("isFromMain", true);
            }
            List<TopicImage> img_data = this.f50531j.getImg_data();
            if (img_data != null && !img_data.isEmpty()) {
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (TopicImage topicImage : img_data) {
                    AlbumItem albumItem = new AlbumItem();
                    albumItem.setFromServer(true);
                    albumItem.setMediaUrl(topicImage.getImgUrl());
                    arrayList.add(albumItem);
                }
                bundle.putParcelableArrayList("historyImages", arrayList);
            }
        } else {
            if (this.f50530i == null) {
                bundle.putString("hintText", mo56363pa());
                bundle.putBoolean("isFromMain", true);
            } else {
                bundle.putString("hintText", getString(C8207R.string.topic_review) + this.f50530i.getCreater_name());
            }
            mo56333Fa(bundle);
        }
        bundle.putInt("canChooseOriginalImg", this.f50514E);
        m56345Sa(bundle);
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: ab */
    public void mo56353ab(AttRedPacket attRedPacket, ReplyResult replyResult, List<Attachment> attachments) {
        RedPaperParam redPaperParam = new RedPaperParam();
        redPaperParam.setSid(this.f70913c1.getId() + "");
        redPaperParam.setName(m76336gb(this.f70913c1));
        redPaperParam.setStype("8");
        redPaperParam.setSid3(replyResult.getReplyId() + "");
        redPaperParam.setName3(replyResult.getUpdateText());
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", attRedPacket.getId());
            jSONObject.put("attachs", C41243d.m166798a().m107913D(redPaperParam));
            jSONArray.put(jSONObject);
            String strM87284ud = C21883s.m87284ud();
            HashMap map = new HashMap();
            map.put("redpacketAttach", jSONArray.toString());
            C18593k.m73108e(this, strM87284ud, map, null);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: ia */
    public String mo56361ia() {
        ArrayList arrayList = new ArrayList();
        if (this.f50540s == null) {
            this.f50540s = UUID.randomUUID();
        }
        if (m56332Ea()) {
            arrayList.add(new BasicNameValuePair(C33668q.f128739i, this.f50531j.getId() + ""));
            arrayList.add(new BasicNameValuePair("uid", String.valueOf(AccountManager.m97946E().m97969F().getUid())));
            arrayList.add(new BasicNameValuePair("maxW", this.f50534m + ""));
            arrayList.add(new BasicNameValuePair("puid", AccountManager.m97946E().m97969F().getPuid()));
            return C21883s.m87269td(arrayList);
        }
        arrayList.add(new BasicNameValuePair("sid", this.f70913c1.getIdCode()));
        arrayList.add(new BasicNameValuePair("noticeUUID", this.f70913c1.getUuid()));
        arrayList.add(new BasicNameValuePair("uid", String.valueOf(AccountManager.m97946E().m97969F().getUid())));
        arrayList.add(new BasicNameValuePair("puid", AccountManager.m97946E().m97969F().getPuid()));
        if (this.f50534m > 0) {
            arrayList.add(new BasicNameValuePair("maxW", this.f50534m + ""));
        }
        if (!C26117w.m106865q(this.f50536o)) {
            arrayList.add(new BasicNameValuePair("flagInfo", this.f50536o));
        }
        TopicReply topicReply = this.f50530i;
        if (topicReply != null) {
            arrayList.add(new BasicNameValuePair(C33668q.f128739i, String.valueOf(topicReply.getId())));
        }
        arrayList.add(new BasicNameValuePair("uuid", this.f50540s.toString()));
        return C21883s.m87356za(arrayList);
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: pa */
    public String mo56363pa() {
        return getString(C8207R.string.topic_review);
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: qa */
    public String mo56364qa() {
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fb */
    public void m76335fb() {
        if (C16689r1.m64771c()) {
            C16689r1.m64774f(this.f50515F);
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m87331y0(this.f50515F, 3));
        webViewerParams.setUseClientTool(1);
        Intent intent = new Intent(this.f50515F, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65512);
    }

    /* renamed from: gb */
    private String m76336gb(NoticeInfo noticeInfo) {
        String title = noticeInfo.getTitle();
        if (!TextUtils.isEmpty(title)) {
            return title;
        }
        if (!TextUtils.isEmpty(noticeInfo.getContent())) {
            if (noticeInfo.getContent().length() > 30) {
                return noticeInfo.getContent().substring(0, 28) + C35212b.f133044f;
            }
            return noticeInfo.getContent();
        }
        if (noticeInfo.getImgs() != null && noticeInfo.getImgs().size() > 0) {
            return "[图片]";
        }
        if (noticeInfo.getList_attachment() != null && !noticeInfo.getList_attachment().isEmpty()) {
            Iterator<Attachment> it = noticeInfo.getList_attachment().iterator();
            while (it.hasNext()) {
                if (it.next().getAtt_red_packet() == null) {
                    return "[附件]";
                }
            }
            return "[红包]";
        }
        return getString(C8207R.string.something_xuexitong_notices);
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: Ca */
    public boolean mo56331Ca(Bundle params) {
        super.mo56331Ca(params);
        this.f50535n = params.getInt(RemoteMessageConst.INPUT_TYPE);
        NoticeInfo noticeInfo = (NoticeInfo) C12265d.m47318b().m47321d("noticeInfo");
        this.f70913c1 = noticeInfo;
        if (noticeInfo != null) {
            C12265d.m47318b().m47320c("noticeInfo");
        }
        this.f50514E = params.getInt("canChooseOriginalImg");
        this.f50542u = C10883e.f36822F;
        if (this.f70913c1 != null) {
            this.f50541t = "notice_" + this.f70913c1.getId();
            return true;
        }
        return false;
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: Ha */
    public void mo56335Ha() {
        m76334eb();
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: bb */
    public void mo56354bb(List<Attachment> attachments) {
    }
}
