package com.chaoxing.mobile.group.branch;

import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseSearchActivity;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.branch.GroupSelectorFragment;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupSelectorSearchActivity extends BaseSearchActivity {

    /* renamed from: q */
    public GroupSelectorFragment f47380q;

    /* renamed from: r */
    public int f47381r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.GroupSelectorSearchActivity$a */
    public class ViewOnClickListenerC13829a implements View.OnClickListener {
        public ViewOnClickListenerC13829a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (GroupSelectorSearchActivity.this.f47380q != null && GroupSelectorSearchActivity.this.f47380q.isAdded()) {
                GroupSelectorSearchActivity.this.f47380q.m53218O9(true);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupSelectorSearchActivity$b */
    public class C13830b implements GroupSelectorFragment.InterfaceC13828j {
        public C13830b() {
        }

        @Override // com.chaoxing.mobile.group.branch.GroupSelectorFragment.InterfaceC13828j
        /* renamed from: a */
        public void mo53236a(List<Group> selectedList) {
            if (selectedList.isEmpty()) {
                GroupSelectorSearchActivity.this.f26995f.setEnabled(false);
                GroupSelectorSearchActivity.this.f26995f.setText(GroupSelectorSearchActivity.this.getString(C8207R.string.comment_done));
                GroupSelectorSearchActivity.this.f26995f.setTextColor(Color.parseColor("#999999"));
                return;
            }
            GroupSelectorSearchActivity.this.f26995f.setEnabled(true);
            GroupSelectorSearchActivity.this.f26995f.setText(GroupSelectorSearchActivity.this.getString(C8207R.string.comment_done) + "(" + selectedList.size() + ")");
            GroupSelectorSearchActivity.this.f26995f.setTextColor(Color.parseColor(WheelView.f45509w));
        }
    }

    @Override // com.chaoxing.mobile.app.BaseSearchActivity
    /* renamed from: e5 */
    public Fragment mo26016e5() {
        if (this.f47380q == null) {
            GroupSelectorFragment groupSelectorFragmentM53190X9 = GroupSelectorFragment.m53190X9(getIntent().getExtras());
            this.f47380q = groupSelectorFragmentM53190X9;
            groupSelectorFragmentM53190X9.m53226ia(new C13830b());
        }
        return this.f47380q;
    }

    @Override // com.chaoxing.mobile.app.BaseSearchActivity
    /* renamed from: g5 */
    public void mo26017g5(String keyword) {
        GroupSelectorFragment groupSelectorFragment = this.f47380q;
        if (groupSelectorFragment == null || !groupSelectorFragment.isAdded()) {
            return;
        }
        this.f47380q.m53216N8(keyword);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        GroupSelectorFragment groupSelectorFragment = this.f47380q;
        if (groupSelectorFragment == null || !groupSelectorFragment.isAdded()) {
            return;
        }
        this.f47380q.m53218O9(false);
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
        m31673i5(true);
        super.onCreate(savedInstanceState);
        C8121c.m31110c(this).m31129n(false);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f47381r = extras.getInt(GroupSelectorFragment.f47336P);
        }
        this.f26995f.setText(getString(C8207R.string.comment_serarch));
        this.f26995f.setTextColor(Color.parseColor("#999999"));
        this.f26995f.setOnClickListener(new ViewOnClickListenerC13829a());
        if (this.f47381r == 1) {
            this.f26995f.setVisibility(8);
        } else {
            this.f26995f.setVisibility(0);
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
