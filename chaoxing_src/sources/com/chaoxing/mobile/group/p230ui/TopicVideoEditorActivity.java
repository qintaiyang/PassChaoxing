package com.chaoxing.mobile.group.p230ui;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.library.helper.C8163b;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicVideoEditorActivity extends BaseActivity implements BaseReplyEditorFragment.InterfaceC14603t {

    /* renamed from: a */
    public View f55391a;

    /* renamed from: b */
    public TopicVideoReplyEditorFragment f55392b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicVideoEditorActivity$a */
    public class ViewOnClickListenerC15754a implements View.OnClickListener {
        public ViewOnClickListenerC15754a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicVideoEditorActivity.this.f55392b != null) {
                TopicVideoEditorActivity.this.f55392b.onBackPressed();
            }
            if (TopicVideoEditorActivity.this.f55391a != null) {
                TopicVideoEditorActivity.this.f55391a.setVisibility(8);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment.InterfaceC14603t
    /* renamed from: Z8 */
    public void mo56371Z8(Bundle bundle) {
        if (this.f55392b != null) {
            getSupportFragmentManager().beginTransaction().remove(this.f55392b).commitAllowingStateLoss();
        }
        this.f55392b = null;
        View view = this.f55391a;
        if (view != null) {
            view.setVisibility(8);
        }
        onBackPressed();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        Bundle bundleExtra = getIntent().getBundleExtra("args");
        if (bundleExtra.getInt(RemoteMessageConst.INPUT_TYPE) == 1) {
            getWindow().setSoftInputMode(18);
        } else {
            getWindow().setSoftInputMode(20);
        }
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_topic_video_editor);
        C8121c.m31110c(this).m31129n(false);
        this.f55392b = TopicVideoReplyEditorFragment.m60938ib(bundleExtra);
        getSupportFragmentManager().beginTransaction().add(C8207R.id.flContainer, this.f55392b).commit();
        TopicVideoReplyEditorFragment topicVideoReplyEditorFragment = this.f55392b;
        if (topicVideoReplyEditorFragment != null) {
            topicVideoReplyEditorFragment.mo56344Ra(this);
        }
        View viewFindViewById = findViewById(C8207R.id.reply_bg);
        this.f55391a = viewFindViewById;
        viewFindViewById.setVisibility(0);
        this.f55391a.setOnClickListener(new ViewOnClickListenerC15754a());
        C8163b.m31317j(getWindow(), ContextCompat.getColor(this, C8207R.color.night_float_color), false);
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

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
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

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment.InterfaceC14603t
    /* renamed from: g */
    public void mo56372g(boolean state) {
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment.InterfaceC14603t
    /* renamed from: l7 */
    public void mo56373l7(int visible) {
    }
}
