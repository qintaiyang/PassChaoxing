package com.chaoxing.mobile.contentcenter.audio.p220ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.core.DefaultFragmentActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.contentcenter.p222ui.ContentSearchActivity;
import com.chaoxing.mobile.rss.RssCataInfo;
import com.chaoxing.mobile.upload.FileUploadActivity;
import com.chaoxing.mobile.widget.SelectCateMenu;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.upload.entity.UploadFileInfo;
import com.fanzhou.C25727R;
import com.fanzhou.task.C26058b;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import p577fg.C33060d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ContentCenterAudioActivity extends DefaultFragmentActivity implements SelectCateMenu.InterfaceC23397b, View.OnClickListener {

    /* renamed from: a */
    public TextView f39067a;

    /* renamed from: b */
    public ImageView f39068b;

    /* renamed from: c */
    public ImageView f39069c;

    /* renamed from: d */
    public ImageView f39070d;

    /* renamed from: e */
    public SelectCateMenu f39071e;

    /* renamed from: f */
    public List<RssCataInfo> f39072f;

    /* renamed from: g */
    public AudioContentFragment f39073g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.audio.ui.ContentCenterAudioActivity$a */
    public class C11448a extends C26058b {
        public C11448a() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (ContentCenterAudioActivity.this.f39072f.size() <= 0) {
                if (ContentCenterAudioActivity.this.f39073g != null) {
                    ContentCenterAudioActivity.this.f39073g.m43949q9();
                }
            } else {
                ContentCenterAudioActivity contentCenterAudioActivity = ContentCenterAudioActivity.this;
                contentCenterAudioActivity.mo43957r(((RssCataInfo) contentCenterAudioActivity.f39072f.get(0)).getCataId());
                for (int i11 = 0; i11 < ContentCenterAudioActivity.this.f39072f.size(); i11++) {
                    ContentCenterAudioActivity.this.f39071e.m93822a((RssCataInfo) ContentCenterAudioActivity.this.f39072f.get(i11));
                }
            }
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            ContentCenterAudioActivity.this.f39072f.clear();
            ContentCenterAudioActivity.this.f39071e.getContainer().removeAllViews();
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            ContentCenterAudioActivity.this.f39072f.add((RssCataInfo) obj);
        }
    }

    /* renamed from: W4 */
    public final void m43956W4() {
        this.f39072f = new ArrayList();
        C33060d c33060d = new C33060d(this);
        c33060d.mo890t(new C11448a());
        c33060d.m106456f(C21883s.m86753K7(4));
    }

    @Override // com.chaoxing.mobile.widget.SelectCateMenu.InterfaceC23397b
    /* renamed from: r */
    public void mo43957r(String cataId) {
        AudioContentFragment audioContentFragment = this.f39073g;
        if (audioContentFragment != null) {
            audioContentFragment.m43951s9(cataId);
            this.f39073g.m43950r9(false);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnBack) {
            finish();
        } else if (id2 == C8207R.id.btnSearch) {
            Intent intent = new Intent(this, (Class<?>) ContentSearchActivity.class);
            intent.putExtra("channel", 9);
            startActivity(intent);
        } else if (id2 == C25727R.id.btnaudioUpload && !AccountManager.m97946E().m98012c0()) {
            Intent intent2 = new Intent(this, (Class<?>) FileUploadActivity.class);
            intent2.putExtra("uploadType", UploadFileInfo.audioType);
            startActivity(intent2);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.content_center_add_audio);
        this.f39067a = (TextView) findViewById(C8207R.id.title);
        this.f39068b = (ImageView) findViewById(C8207R.id.btnBack);
        this.f39069c = (ImageView) findViewById(C25727R.id.btnaudioUpload);
        ImageView imageView = (ImageView) findViewById(C8207R.id.btnSearch);
        this.f39070d = imageView;
        imageView.setVisibility(0);
        this.f39069c.setVisibility(0);
        this.f39070d.setOnClickListener(this);
        this.f39069c.setOnClickListener(this);
        SelectCateMenu selectCateMenu = (SelectCateMenu) findViewById(C8207R.id.llcateView);
        this.f39071e = selectCateMenu;
        selectCateMenu.setmCallback(this);
        this.f39067a.setText("有声读物");
        this.f39068b.setOnClickListener(this);
        this.f39072f = new ArrayList();
        this.f39073g = (AudioContentFragment) getSupportFragmentManager().findFragmentById(C8207R.id.content_fragment);
        m43956W4();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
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

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
