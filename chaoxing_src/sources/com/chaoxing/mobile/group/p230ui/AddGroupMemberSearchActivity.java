package com.chaoxing.mobile.group.p230ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.TopicSearchBaseActivity2;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.bean.C24159f;
import com.chaoxing.study.contacts.p267ui.SearchPersonFragment;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import org.greenrobot.eventbus.Subscribe;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class AddGroupMemberSearchActivity extends TopicSearchBaseActivity2 {

    /* renamed from: q */
    public SearchPersonFragment f50282q;

    /* renamed from: r */
    public boolean f50283r = false;

    /* renamed from: s */
    public int f50284s = 0;

    /* renamed from: t */
    public ArrayList<ContactPersonInfo> f50285t = new ArrayList<>();

    /* renamed from: u */
    public int f50286u = 0;

    @Subscribe
    public void onEventMainThread(C24159f event) {
        if (this.f50283r) {
            this.f50285t = event.f90903a;
            int i11 = event.f90904b;
            this.f50286u = i11;
            if (i11 <= 0) {
                this.f46796p.setText(getString(C8207R.string.comment_done));
                this.f46796p.setClickable(false);
                this.f46796p.setTextColor(getResources().getColor(C8207R.color.normal_gray));
                return;
            }
            this.f46796p.setText(getString(C8207R.string.comment_done) + "(" + this.f50286u + ")");
            this.f46796p.setClickable(true);
            this.f46796p.setTextColor(getResources().getColor(C8207R.color.normal_blue));
        }
    }

    /* renamed from: v5 */
    private void m56112v5() {
        int intExtra = getIntent().getIntExtra("selCount", 0);
        if (intExtra > 0) {
            this.f46796p.setText(getString(C8207R.string.comment_done) + "(" + intExtra + ")");
            this.f46796p.setClickable(true);
            this.f46796p.setTextColor(getResources().getColor(C8207R.color.normal_blue));
            return;
        }
        this.f46796p.setText(getString(C8207R.string.comment_done));
        this.f46796p.setClickable(false);
        this.f46796p.setTextColor(getResources().getColor(C8207R.color.normal_gray));
    }

    @Override // com.chaoxing.mobile.group.TopicSearchBaseActivity
    /* renamed from: X4 */
    public String mo52475X4() {
        int intExtra = getIntent().getIntExtra(C10883e.f36843a, 0);
        this.f50284s = intExtra;
        if (intExtra == C10883e.f36825I) {
            return getString(C8207R.string.chaoxing_finding);
        }
        return getString(C24133R.string.chaoxing_finding_hint);
    }

    @Override // com.chaoxing.mobile.group.TopicSearchBaseActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.mobile.group.TopicSearchBaseActivity
    /* renamed from: n5 */
    public void mo52484n5(String kw2) {
        if (C26117w.m106865q(kw2)) {
            m52482j5();
            return;
        }
        this.f50282q = new SearchPersonFragment();
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        extras.putString("kw", kw2);
        this.f50282q.setArguments(extras);
        getSupportFragmentManager().beginTransaction().add(C8207R.id.fragment_search, this.f50282q).addToBackStack(getClass().getName()).commit();
    }

    @Override // com.chaoxing.mobile.group.TopicSearchBaseActivity2, com.chaoxing.mobile.group.TopicSearchBaseActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        getIntent().putExtra("isShowSearchHistory", true);
        getIntent().putExtra("isShowSearchButton", false);
        this.f46788i = 10;
        super.onCreate(savedInstanceState);
        this.f50283r = getIntent().getBooleanExtra("choiceModel", false);
        this.f50284s = getIntent().getIntExtra(C10883e.f36843a, 0);
        if (this.f50283r) {
            this.f46796p.setVisibility(0);
            m56112v5();
        }
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.mobile.group.TopicSearchBaseActivity, com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.chaoxing.mobile.group.TopicSearchBaseActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.mobile.group.TopicSearchBaseActivity, android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.mobile.group.TopicSearchBaseActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.mobile.group.TopicSearchBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.mobile.group.TopicSearchBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    @Override // com.chaoxing.mobile.group.TopicSearchBaseActivity2
    /* renamed from: u5 */
    public void mo52488u5() {
        super.mo52488u5();
        if (this.f50286u <= 0) {
            C6518a.m23606k(this, "至少选中一个要添加的人").m23623s();
            return;
        }
        Intent intent = new Intent();
        intent.putParcelableArrayListExtra("selectedItems", this.f50285t);
        setResult(-1, intent);
        finish();
    }
}
