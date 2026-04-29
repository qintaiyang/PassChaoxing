package com.chaoxing.mobile.chat.p217ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.widget.ConversationPersonFooter;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.p267ui.AllContactNewFragment2;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import p583fs.C33140i;
import p790ns.C38006a;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ConversationPersonDetailActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: j */
    public static final int f31517j = 2;

    /* renamed from: k */
    public static final int f31518k = 22;

    /* renamed from: l */
    public static final int f31519l = 3;

    /* renamed from: a */
    public Button f31520a;

    /* renamed from: b */
    public ContactPersonInfo f31521b;

    /* renamed from: c */
    public TextView f31522c;

    /* renamed from: d */
    public ConversationPersonFooter f31523d;

    /* renamed from: e */
    public ImageView f31524e;

    /* renamed from: f */
    public TextView f31525f;

    /* renamed from: g */
    public TextView f31526g;

    /* renamed from: h */
    public ViewGroup f31527h;

    /* renamed from: i */
    public ImageView f31528i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationPersonDetailActivity$a */
    public class ViewOnClickListenerC9406a implements View.OnClickListener {
        public ViewOnClickListenerC9406a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ConversationPersonDetailActivity.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: T4 */
    private void m36283T4() {
        this.f31522c = (TextView) findViewById(C8207R.id.tvTitle);
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f31520a = button;
        button.setVisibility(0);
        this.f31524e = (ImageView) findViewById(C8207R.id.ivAvatar0);
        this.f31525f = (TextView) findViewById(C8207R.id.tvUserName0);
        this.f31526g = (TextView) findViewById(C8207R.id.tv_add_friend0);
        this.f31527h = (ViewGroup) findViewById(C8207R.id.rlUser1);
        this.f31528i = (ImageView) findViewById(C8207R.id.ivAvatar1);
        this.f31523d = (ConversationPersonFooter) findViewById(C8207R.id.vPersonFooter);
        this.f31520a.setOnClickListener(new ViewOnClickListenerC9406a());
        if (C39327a.f143047y) {
            return;
        }
        this.f31527h.setVisibility(8);
    }

    /* renamed from: U4 */
    private boolean m36284U4() {
        ContactPersonInfo contactPersonInfo = this.f31521b;
        return contactPersonInfo != null && contactPersonInfo.isSmartService();
    }

    private void initData() {
        this.f31523d.setPersonData(this.f31521b);
        m36285W4();
        if (m36284U4()) {
            this.f31527h.setVisibility(8);
        }
        this.f31528i.setOnClickListener(this);
        this.f31524e.setOnClickListener(this);
    }

    /* renamed from: W4 */
    public final void m36285W4() {
        C26119y.m106942q(this, this.f31521b.getPic(), this.f31524e, C25727R.drawable.icon_user_head_portrait);
        this.f31525f.setText(C8768q1.m33759m0(this.f31521b));
        this.f31526g.setVisibility(8);
        this.f31526g.setOnClickListener(this);
    }

    /* renamed from: j2 */
    public void m36286j2() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("showDeptList", true);
        bundle.putBoolean("showSearchHeader", true);
        bundle.putInt(C10883e.f36847c, C10883e.f36889x);
        bundle.putInt("newTeamDept", 2);
        bundle.putString("from", "addGroupMember");
        bundle.putBoolean("onlyChoicePerson", true);
        bundle.putBoolean("showSelectMessage", false);
        bundle.putInt("chatSign", 2);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        arrayList.add(this.f31521b);
        bundle.putParcelableArrayList("selectedItems", arrayList);
        C38006a.m156581c(new ArrayList());
        C8107h.m31048c(this, AllContactNewFragment2.class, bundle, 22);
        C33140i.m134546m(this).m134553o(this, false);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 22) {
            if (resultCode == -1) {
                setResult(1, null);
            }
        } else if (requestCode == 3) {
            m36285W4();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f31526g) {
            ValidateFriendActivity.m100022q5(this, 3, this.f31521b.getUid(), false);
        } else if (v11 == this.f31528i) {
            m36286j2();
        } else if (v11 == this.f31524e) {
            startActivity(C24702w.m101055b(this, null, this.f31521b.getUid()));
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_conversation_person_detail);
        m36283T4();
        this.f31522c.setText(getString(C8207R.string.pcenter_wechat_chat_info));
        this.f31521b = (ContactPersonInfo) getIntent().getParcelableExtra("personInfo");
        initData();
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

    @Override // android.view.Window.Callback
    public void onPointerCaptureChanged(boolean hasCapture) {
    }
}
