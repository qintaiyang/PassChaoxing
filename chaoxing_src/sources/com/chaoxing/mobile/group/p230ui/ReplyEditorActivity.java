package com.chaoxing.mobile.group.p230ui;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import ax.C2815a;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseActivity2;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.group.AtToInfo;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.topic.NewReplyEditorFragment;
import com.chaoxing.mobile.note.C17300b;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.util.C26117w;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.List;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public abstract class ReplyEditorActivity extends BaseActivity2 {

    /* renamed from: h */
    public static final int f53483h = 1920;

    /* renamed from: c */
    public NewReplyEditorFragment f53484c;

    /* renamed from: d */
    public View f53485d;

    /* renamed from: e */
    public C17300b f53486e;

    /* renamed from: f */
    public TextView f53487f;

    /* renamed from: g */
    public NewReplyEditorFragment.InterfaceC14302m f53488g = new C15296a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ReplyEditorActivity$a */
    public class C15296a implements NewReplyEditorFragment.InterfaceC14302m {
        public C15296a() {
        }

        @Override // com.chaoxing.mobile.group.topic.NewReplyEditorFragment.InterfaceC14302m
        /* renamed from: a */
        public void mo55268a(int opt, String replyText, String atContent, List<AtToInfo> atList, List<AlbumItem> selectedImages, List<Attachment> attachments) {
            ReplyEditorActivity.this.mo59082b5(opt, replyText, atContent, atList, selectedImages, attachments);
        }

        @Override // com.chaoxing.mobile.group.topic.NewReplyEditorFragment.InterfaceC14302m
        /* renamed from: b */
        public void mo55269b(String replyText, String atContent, List<AtToInfo> atList, List<AlbumItem> selectedImages, List<Attachment> attachments) {
            ReplyEditorActivity.this.mo59095u5(replyText, atContent, atList, selectedImages, attachments);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ReplyEditorActivity$b */
    public class C15297b extends C2815a<List<String>> {
        public C15297b() {
        }
    }

    /* renamed from: b5 */
    public abstract void mo59082b5(int opt, String replyText, String atContent, List<AtToInfo> atList, List<AlbumItem> selectedImages, List<Attachment> attachments);

    /* renamed from: c5 */
    public boolean m59083c5(List<AlbumItem> src, List<AlbumItem> dst) {
        if (src == null && dst == null) {
            return true;
        }
        if (src == null || dst == null || src.size() != dst.size()) {
            return false;
        }
        for (int i11 = 0; i11 < src.size(); i11++) {
            AlbumItem albumItem = src.get(i11);
            AlbumItem albumItem2 = dst.get(i11);
            if (!C26117w.m106852d(albumItem.getMediaUrl(), albumItem2.getMediaUrl()) || !C26117w.m106852d(albumItem.getMediaPath(), albumItem2.getMediaPath())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: e5 */
    public boolean mo59084e5() {
        return false;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode != 4) {
            return super.onKeyDown(keyCode, event);
        }
        NewReplyEditorFragment newReplyEditorFragment = this.f53484c;
        if (newReplyEditorFragment != null) {
            newReplyEditorFragment.m55251ha();
            return true;
        }
        finish();
        return true;
    }

    private void initView() {
        this.f53485d = findViewById(C8207R.id.viewLoading);
        this.f53487f = (TextView) findViewById(C8207R.id.tvLoading);
    }

    /* renamed from: a5 */
    public List<AlbumItem> m59081a5(String jsonImages) {
        ArrayList arrayList = new ArrayList();
        if (!C26117w.m106865q(jsonImages)) {
            try {
                List<String> list = (List) C41243d.m166798a().m107936s(jsonImages, new C15297b().m2969g());
                if (list != null && !list.isEmpty()) {
                    for (String str : list) {
                        if (!C26117w.m106865q(str)) {
                            AlbumItem albumItem = new AlbumItem();
                            if (C26117w.m106871w(str)) {
                                albumItem.setFromServer(true);
                                albumItem.setMediaUrl(str);
                            } else {
                                albumItem.setMediaPath(str);
                            }
                            arrayList.add(albumItem);
                        }
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return arrayList;
    }

    /* renamed from: g5 */
    public void m59086g5() {
        this.f53485d.setVisibility(8);
    }

    /* renamed from: h5 */
    public void m59087h5(String errorMsg) {
        this.f53484c.m55252ia();
        if (C26117w.m106865q(errorMsg)) {
            return;
        }
        C6518a.m23606k(this, errorMsg).m23623s();
    }

    /* renamed from: i5 */
    public void m59088i5() {
        this.f53484c.m55252ia();
    }

    /* renamed from: j5 */
    public void m59089j5() {
        this.f53485d.setVisibility(0);
        this.f53487f.setText(C8207R.string.note_repley_isending);
    }

    /* renamed from: l5 */
    public void mo59090l5(String msg) {
        this.f53484c.m55253ja();
        if (C26117w.m106865q(msg)) {
            return;
        }
        C6518a.m23606k(this, msg).m23623s();
    }

    /* renamed from: t5 */
    public void m59094t5() {
        NewReplyEditorFragment newReplyEditorFragment = this.f53484c;
        if (newReplyEditorFragment == null || !newReplyEditorFragment.isAdded()) {
            return;
        }
        this.f53484c.m55255oa();
    }

    /* renamed from: v5 */
    public List<AlbumItem> m59096v5(List<TopicImage> topicImages) {
        ArrayList arrayList = new ArrayList();
        if (topicImages != null) {
            for (TopicImage topicImage : topicImages) {
                AlbumItem albumItem = new AlbumItem();
                albumItem.setFromServer(true);
                albumItem.setMediaUrl(topicImage.getImgUrl());
                arrayList.add(albumItem);
            }
        }
        return arrayList;
    }

    @Override // com.chaoxing.library.app.BaseActivity, android.app.Activity
    public void finish() {
        String strM55247X9;
        List<AlbumItem> listM55249Z9;
        String strM55248Y9;
        m31657U4();
        ArrayList arrayList = new ArrayList();
        NewReplyEditorFragment newReplyEditorFragment = this.f53484c;
        if (newReplyEditorFragment != null && newReplyEditorFragment.isAdded()) {
            strM55248Y9 = this.f53484c.m55248Y9();
            strM55247X9 = this.f53484c.m55247X9();
            listM55249Z9 = this.f53484c.m55249Z9();
        } else {
            strM55247X9 = "";
            listM55249Z9 = arrayList;
            strM55248Y9 = "";
        }
        mo59092q5(strM55248Y9, strM55247X9, listM55249Z9);
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // com.chaoxing.library.app.BaseActivity
    public int getBaseStatusBarColor() {
        return -6118238;
    }

    /* renamed from: n5 */
    public void m59091n5() {
        m31657U4();
        setResult(0);
        finish();
    }

    @Override // com.chaoxing.mobile.app.BaseActivity2, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        int i11;
        Bundle bundleExtra = getIntent().getBundleExtra("args");
        if (bundleExtra != null) {
            i11 = bundleExtra.getInt(RemoteMessageConst.INPUT_TYPE);
        } else {
            i11 = 0;
        }
        if (i11 != 1 && i11 != 3) {
            getWindow().setSoftInputMode(20);
        } else {
            getWindow().setSoftInputMode(18);
        }
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_reply_editor);
        this.f53486e = new C17300b(this);
        initView();
    }

    /* renamed from: s5 */
    public void m59093s5(Bundle args) {
        NewReplyEditorFragment newReplyEditorFragmentM55222ga = NewReplyEditorFragment.m55222ga(args);
        this.f53484c = newReplyEditorFragmentM55222ga;
        newReplyEditorFragmentM55222ga.m55254ka(this.f53488g);
        getSupportFragmentManager().beginTransaction().replace(C8207R.id.flReplyEditor, this.f53484c).commit();
    }

    /* renamed from: f5 */
    public void mo59085f5(String replyText, List<AlbumItem> images) {
    }

    /* renamed from: q5 */
    public void mo59092q5(String replyText, String atContent, List<AlbumItem> selectedImages) {
    }

    /* renamed from: u5 */
    public void mo59095u5(String replyText, String atContent, List<AtToInfo> atList, List<AlbumItem> selectedImages, List<Attachment> attachments) {
    }
}
