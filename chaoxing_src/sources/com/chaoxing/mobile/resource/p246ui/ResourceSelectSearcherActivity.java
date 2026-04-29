package com.chaoxing.mobile.resource.p246ui;

import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.library.data.DataSelector;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseSearchActivity;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResourceSelectSearcherActivity extends BaseSearchActivity {

    /* renamed from: q */
    public ResourceSelectorFragment f79032q;

    /* renamed from: r */
    public int f79033r;

    /* renamed from: s */
    public DataSelector<Object> f79034s;

    /* renamed from: t */
    public String f79035t;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.ResourceSelectSearcherActivity$a */
    public class ViewOnClickListenerC21503a implements View.OnClickListener {
        public ViewOnClickListenerC21503a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ResourceSelectSearcherActivity.this.f79032q != null) {
                ResourceSelectSearcherActivity.this.f79032q.m84945ab(-1);
            } else {
                ResourceSelectSearcherActivity.this.setResult(0);
                ResourceSelectSearcherActivity.this.finish();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.ResourceSelectSearcherActivity$b */
    public class C21504b implements ResourceSelectorFragment.InterfaceC21530s {
        public C21504b() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment.InterfaceC21530s
        /* renamed from: a */
        public void mo84806a(List<Resource> selectedList) {
            int size;
            if (ResourceSelectSearcherActivity.this.f79034s == null) {
                size = selectedList.size();
            } else {
                size = selectedList.size() + ResourceSelectSearcherActivity.this.f79034s.m31277j().size();
            }
            if (size < 1) {
                ResourceSelectSearcherActivity.this.f26995f.setEnabled(false);
                ResourceSelectSearcherActivity.this.f26995f.setText(ResourceSelectSearcherActivity.this.getString(C8207R.string.comment_done));
                ResourceSelectSearcherActivity.this.f26995f.setTextColor(Color.parseColor("#999999"));
                return;
            }
            ResourceSelectSearcherActivity.this.f26995f.setEnabled(true);
            ResourceSelectSearcherActivity.this.f26995f.setText(ResourceSelectSearcherActivity.this.getString(C8207R.string.comment_done) + "(" + size + ")");
            ResourceSelectSearcherActivity.this.f26995f.setTextColor(Color.parseColor(WheelView.f45509w));
        }
    }

    @Override // com.chaoxing.mobile.app.BaseSearchActivity
    /* renamed from: e5 */
    public Fragment mo26016e5() {
        if (this.f79032q == null) {
            ResourceSelectorFragment resourceSelectorFragmentM84876Ua = ResourceSelectorFragment.m84876Ua(getIntent().getExtras());
            this.f79032q = resourceSelectorFragmentM84876Ua;
            resourceSelectorFragmentM84876Ua.m84948hb(new C21504b());
        }
        return this.f79032q;
    }

    @Override // com.chaoxing.mobile.app.BaseSearchActivity
    /* renamed from: g5 */
    public void mo26017g5(String keyword) {
        ResourceSelectorFragment resourceSelectorFragment = this.f79032q;
        if (resourceSelectorFragment == null || !resourceSelectorFragment.isAdded()) {
            return;
        }
        this.f79032q.m84936N8(keyword);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        ResourceSelectorFragment resourceSelectorFragment = this.f79032q;
        if (resourceSelectorFragment != null) {
            resourceSelectorFragment.m84943Va(0);
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Bundle extras;
        NBSAppInstrumentation.activityCreateBeginIns(this);
        this.f26990a = 14;
        super.onCreate(savedInstanceState);
        C8121c.m31110c(this).m31129n(false);
        if (getIntent() != null && (extras = getIntent().getExtras()) != null) {
            this.f79033r = extras.getInt(ResourceSelectorFragment.f79081U);
            String string = extras.getString(ResourceSelectorFragment.f79074C0);
            this.f79035t = string;
            this.f79034s = DataSelector.m31253m(string, Object.class);
        }
        this.f26995f.setText(getString(C8207R.string.sure));
        this.f26995f.setTextColor(Color.parseColor(WheelView.f45509w));
        this.f26995f.setOnClickListener(new ViewOnClickListenerC21503a());
        this.f26995f.setVisibility(0);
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
