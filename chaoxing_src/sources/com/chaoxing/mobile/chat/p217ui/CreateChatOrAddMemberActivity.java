package com.chaoxing.mobile.chat.p217ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.manager.C8709e2;
import com.chaoxing.mobile.group.dao.C14164z;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.p267ui.BuildNewDeptActivity;
import com.chaoxing.study.contacts.p267ui.BuildPersonActivity;
import com.fanzhou.C25727R;
import com.fanzhou.task.C26058b;
import com.hyphenate.chat.EMGroup;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import hk.C33665n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CreateChatOrAddMemberActivity extends BaseActivity {

    /* renamed from: a */
    public SelPersonInfo f32105a;

    /* renamed from: b */
    public String f32106b;

    /* renamed from: c */
    public String f32107c;

    /* renamed from: d */
    public EMGroup f32108d = null;

    /* renamed from: e */
    public View f32109e;

    /* renamed from: f */
    public TextView f32110f;

    /* renamed from: g */
    public int f32111g;

    /* renamed from: h */
    public String f32112h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CreateChatOrAddMemberActivity$a */
    public class C9617a extends C26058b {
        public C9617a() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            CreateChatOrAddMemberActivity.this.f32109e.setVisibility(8);
            if (((Integer) obj).intValue() == 1) {
                BuildNewDeptActivity.f91630o = true;
                BuildPersonActivity.f91652H = true;
                Intent intent = new Intent();
                if (CreateChatOrAddMemberActivity.this.f32108d != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("groupChatId", CreateChatOrAddMemberActivity.this.f32108d.getGroupId());
                    intent.putExtra("data", bundle);
                }
                CreateChatOrAddMemberActivity.this.setResult(-1, intent);
            } else {
                CreateChatOrAddMemberActivity.this.setResult(-1);
            }
            CreateChatOrAddMemberActivity.this.finish();
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            CreateChatOrAddMemberActivity.this.f32109e.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CreateChatOrAddMemberActivity$b */
    public class C9618b implements C8709e2.b0 {
        public C9618b() {
        }

        @Override // com.chaoxing.mobile.chat.manager.C8709e2.b0
        /* renamed from: a */
        public void mo33102a(EMGroup emGroup) {
            CreateChatOrAddMemberActivity.this.f32108d = emGroup;
        }
    }

    private void initView() {
        this.f32109e = findViewById(C8207R.id.pbWait);
        TextView textView = (TextView) findViewById(C8207R.id.tvLoading);
        this.f32110f = textView;
        textView.setText(C8207R.string.common_please_wait);
        this.f32110f.setVisibility(0);
    }

    /* renamed from: X4 */
    public final void m37070X4(int chatCreateFrom) {
        C8709e2 c8709e2 = new C8709e2(this, this.f32105a, new C9617a());
        c8709e2.m33087Y(new C9618b());
        c8709e2.m33088Z(this.f32112h);
        if (TextUtils.isEmpty(this.f32106b)) {
            c8709e2.m33068F(this.f32107c, chatCreateFrom, this.f32111g);
        } else {
            c8709e2.m33098z(this.f32106b, null, false);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.wait_circle_bar_with_text_match_parent_transprent);
        initView();
        Intent intent = getIntent();
        this.f32105a = (SelPersonInfo) intent.getParcelableExtra(C33665n.f128666z);
        this.f32106b = intent.getStringExtra("imGroupId");
        this.f32107c = intent.getStringExtra(C14164z.f48667f);
        this.f32111g = intent.getIntExtra("groupSetting", 0);
        int intExtra = intent.getIntExtra("chatCreateFrom", 0);
        this.f32112h = intent.getStringExtra("password");
        if (this.f32105a == null) {
            finish();
        } else {
            m37070X4(intExtra);
        }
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
}
