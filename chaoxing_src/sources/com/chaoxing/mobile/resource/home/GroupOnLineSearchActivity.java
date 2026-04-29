package com.chaoxing.mobile.resource.home;

import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseSearchActivity;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class GroupOnLineSearchActivity extends BaseSearchActivity {

    /* renamed from: q */
    public GroupOnLineFragment f77662q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.home.GroupOnLineSearchActivity$a */
    public class ViewOnClickListenerC21135a implements View.OnClickListener {
        public ViewOnClickListenerC21135a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupOnLineSearchActivity.this.m31672h5();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    @Override // com.chaoxing.mobile.app.BaseSearchActivity
    /* renamed from: e5 */
    public Fragment mo26016e5() {
        if (this.f77662q == null) {
            Bundle bundle = new Bundle();
            bundle.putInt("from", 1);
            bundle.putString("keyword", this.f26994e.getText().toString().trim());
            this.f77662q = GroupOnLineFragment.m83527R9(bundle);
        }
        return this.f77662q;
    }

    @Override // com.chaoxing.mobile.app.BaseSearchActivity
    /* renamed from: g5 */
    public void mo26017g5(String keyword) {
        GroupOnLineFragment groupOnLineFragment = this.f77662q;
        if (groupOnLineFragment == null || groupOnLineFragment.m24547l9()) {
            return;
        }
        this.f77662q.m83532N8(keyword);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        this.f26990a = 2;
        super.onCreate(savedInstanceState);
        C8121c.m31110c(this).m31129n(false);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            int i11 = extras.getInt("showToolBar", 0);
            int i12 = extras.getInt("showSearchView", 0);
            if (i11 == 1) {
                this.f26992c.setVisibility(0);
            } else {
                this.f26992c.setVisibility(8);
            }
            if (i12 == 1) {
                this.f26998i.setVisibility(8);
                this.f26992c.setTitle("小组广场");
            } else {
                this.f26998i.setVisibility(0);
            }
        }
        this.f26995f.setText(getString(C8207R.string.comment_serarch));
        this.f26995f.setTextColor(Color.parseColor("#999999"));
        this.f26995f.setOnClickListener(new ViewOnClickListenerC21135a());
        this.f26995f.setVisibility(8);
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
