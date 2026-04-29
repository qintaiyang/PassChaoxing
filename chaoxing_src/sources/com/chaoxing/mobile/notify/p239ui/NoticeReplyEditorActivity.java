package com.chaoxing.mobile.notify.p239ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.loader.app.LoaderManager;
import ax.C2815a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttRedPacket;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.group.ReplyResult;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.TopicReply;
import com.chaoxing.mobile.group.dao.C14146h;
import com.chaoxing.mobile.live.C16689r1;
import com.chaoxing.mobile.login.C16753a;
import com.chaoxing.mobile.note.p238ui.BaseReplyEditorActivity;
import com.chaoxing.mobile.note.util.C18593k;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.redpaper.RedPaperParam;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.util.C26117w;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import hk.C33668q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import junit.framework.C35212b;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeReplyEditorActivity extends BaseReplyEditorActivity {

    /* renamed from: C0 */
    public View f70903C0;

    /* renamed from: P0 */
    public int f70904P0;

    /* renamed from: V0 */
    public int f70905V0;

    /* renamed from: W0 */
    public int f70906W0 = 9;

    /* renamed from: Z */
    public NoticeInfo f70907Z;

    /* renamed from: a0 */
    public String f70908a0;

    /* renamed from: b0 */
    public LoaderManager f70909b0;

    /* renamed from: c0 */
    public C14146h f70910c0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeReplyEditorActivity$a */
    public class C19376a extends C2815a<List<String>> {
        public C19376a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeReplyEditorActivity$b */
    public class C19377b implements C16753a.c {
        public C19377b() {
        }

        @Override // com.chaoxing.mobile.login.C16753a.c
        /* renamed from: a */
        public void mo35347a() {
            NoticeReplyEditorActivity.this.m76331e7();
        }
    }

    /* renamed from: K6 */
    private void m76327K6() {
        Bundle bundle = new Bundle();
        bundle.putInt(RemoteMessageConst.INPUT_TYPE, this.f70904P0);
        bundle.putInt(C10883e.f36843a, this.f62663s);
        bundle.putInt("imageMaxCount", this.f70906W0);
        if (mo59084e5()) {
            bundle.putString("hintText", String.format(getString(C8207R.string.topic_reply_note_edit), this.f62654j.getCreater_name()));
            bundle.putString("historyText", this.f62654j.getContent());
            if (this.f62653i == null) {
                bundle.putBoolean("isFromMain", true);
            }
            List<TopicImage> img_data = this.f62654j.getImg_data();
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
            if (this.f62653i == null) {
                bundle.putString("hintText", mo68069x6());
                bundle.putBoolean("isFromMain", true);
            } else {
                bundle.putString("hintText", getString(C8207R.string.topic_review) + this.f62653i.getCreater_name());
            }
            m76328N6(bundle);
        }
        bundle.putInt("canChooseOriginalImg", this.f70905V0);
        m59093s5(bundle);
    }

    /* renamed from: N6 */
    private void m76328N6(Bundle args) {
        Map<String, String> mapM54417h;
        if (C26117w.m106867s(this.f62662r) || (mapM54417h = this.f70910c0.m54417h(this.f62662r)) == null) {
            return;
        }
        args.putString("historyText", mapM54417h.get("replyContent"));
        String str = mapM54417h.get("images");
        if (C26117w.m106865q(str)) {
            return;
        }
        try {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            List<String> list = (List) C41243d.m166798a().m107936s(str, new C19376a().m2969g());
            if (list == null || list.isEmpty()) {
                return;
            }
            for (String str2 : list) {
                if (!C26117w.m106865q(str2)) {
                    AlbumItem albumItem = new AlbumItem();
                    if (C26117w.m106871w(str2)) {
                        albumItem.setFromServer(true);
                        albumItem.setMediaUrl(str2);
                    } else {
                        albumItem.setMediaPath(str2);
                    }
                    arrayList.add(albumItem);
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            args.putParcelableArrayList("historyImages", arrayList);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: c7 */
    private void m76330c7() {
        C16753a.m64942c(this, new C19377b());
    }

    @Override // com.chaoxing.mobile.note.p238ui.BaseReplyEditorActivity
    /* renamed from: W6 */
    public void mo68062W6(AttRedPacket attRedPacket, ReplyResult replyResult) {
        RedPaperParam redPaperParam = new RedPaperParam();
        redPaperParam.setSid(this.f70907Z.getId() + "");
        redPaperParam.setName(m76332f7(this.f70907Z));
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

    @Override // com.chaoxing.mobile.note.p238ui.BaseReplyEditorActivity
    /* renamed from: q6 */
    public String mo68067q6() {
        ArrayList arrayList = new ArrayList();
        if (this.f62661q == null) {
            this.f62661q = UUID.randomUUID();
        }
        if (mo59084e5()) {
            arrayList.add(new BasicNameValuePair(C33668q.f128739i, this.f62654j.getId() + ""));
            arrayList.add(new BasicNameValuePair("uid", String.valueOf(AccountManager.m97946E().m97969F().getUid())));
            arrayList.add(new BasicNameValuePair("maxW", this.f62655k + ""));
            arrayList.add(new BasicNameValuePair("puid", AccountManager.m97946E().m97969F().getPuid()));
            return C21883s.m87269td(arrayList);
        }
        arrayList.add(new BasicNameValuePair("sid", this.f70907Z.getIdCode()));
        arrayList.add(new BasicNameValuePair("noticeUUID", this.f70907Z.getUuid()));
        arrayList.add(new BasicNameValuePair("uid", String.valueOf(AccountManager.m97946E().m97969F().getUid())));
        arrayList.add(new BasicNameValuePair("puid", AccountManager.m97946E().m97969F().getPuid()));
        if (this.f62655k > 0) {
            arrayList.add(new BasicNameValuePair("maxW", this.f62655k + ""));
        }
        if (!C26117w.m106865q(this.f62657m)) {
            arrayList.add(new BasicNameValuePair("flagInfo", this.f62657m));
        }
        TopicReply topicReply = this.f62653i;
        if (topicReply != null) {
            arrayList.add(new BasicNameValuePair(C33668q.f128739i, String.valueOf(topicReply.getId())));
        }
        arrayList.add(new BasicNameValuePair("uuid", this.f62661q.toString()));
        return C21883s.m87356za(arrayList);
    }

    @Override // com.chaoxing.mobile.note.p238ui.BaseReplyEditorActivity
    /* renamed from: x6 */
    public String mo68069x6() {
        return getString(C8207R.string.topic_review);
    }

    @Override // com.chaoxing.mobile.note.p238ui.BaseReplyEditorActivity
    /* renamed from: y6 */
    public String mo68070y6() {
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e7 */
    public void m76331e7() {
        if (C16689r1.m64771c()) {
            C16689r1.m64774f(this);
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m87331y0(this, 3));
        webViewerParams.setUseClientTool(1);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65512);
    }

    @Override // com.chaoxing.mobile.note.p238ui.BaseReplyEditorActivity
    /* renamed from: L6 */
    public boolean mo68059L6(Bundle params) {
        super.mo68059L6(params);
        this.f70904P0 = params.getInt(RemoteMessageConst.INPUT_TYPE);
        Object objM47321d = C12265d.m47318b().m47321d("noticeInfo");
        C12265d.m47318b().m47320c("noticeInfo");
        if (objM47321d != null) {
            this.f70907Z = (NoticeInfo) objM47321d;
        }
        this.f70908a0 = params.getString("typeStr", "评论");
        this.f70905V0 = params.getInt("canChooseOriginalImg");
        this.f62663s = C10883e.f36851e;
        if (this.f70907Z != null) {
            this.f62662r = "notice_" + this.f70907Z.getId();
            return true;
        }
        return false;
    }

    @Override // com.chaoxing.mobile.note.p238ui.BaseReplyEditorActivity
    /* renamed from: P6 */
    public void mo68060P6() {
        m76330c7();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: f7 */
    public final String m76332f7(NoticeInfo noticeInfo) {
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

    @Override // com.chaoxing.mobile.note.p238ui.BaseReplyEditorActivity, com.chaoxing.mobile.group.p230ui.ReplyEditorActivity, com.chaoxing.mobile.app.BaseActivity2, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        this.f70909b0 = getSupportLoaderManager();
        this.f70903C0 = findViewById(C8207R.id.container);
        this.f70910c0 = C14146h.m54415i(this, AccountManager.m97946E().m97969F().getUid());
        m76327K6();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.mobile.group.p230ui.ReplyEditorActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.mobile.app.BaseActivity2, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    @Override // com.chaoxing.mobile.note.p238ui.BaseReplyEditorActivity
    /* renamed from: X6 */
    public void mo68063X6(List<Attachment> attachments) {
    }
}
