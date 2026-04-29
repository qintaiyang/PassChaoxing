package com.chaoxing.mobile.chat.p217ui;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.bean.MissionStatusBean;
import com.chaoxing.mobile.chat.p217ui.CourseMissionListFragment;
import com.chaoxing.mobile.group.p230ui.NoScrollViewPager;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CourseMissionListActivity extends BaseActivity implements View.OnClickListener, CourseMissionListFragment.InterfaceC9613g {

    /* renamed from: a */
    public TextView f32051a;

    /* renamed from: b */
    public TextView f32052b;

    /* renamed from: c */
    public RadioButton f32053c;

    /* renamed from: d */
    public RadioButton f32054d;

    /* renamed from: e */
    public NoScrollViewPager f32055e;

    /* renamed from: f */
    public List<Fragment> f32056f = new ArrayList();

    /* renamed from: g */
    public RadioGroup f32057g;

    /* renamed from: h */
    public MissionViewPageAdapter f32058h;

    /* renamed from: i */
    public View f32059i;

    /* renamed from: j */
    public View f32060j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class MissionViewPageAdapter extends FragmentPagerAdapter {
        public MissionViewPageAdapter(FragmentManager fm2) {
            super(fm2);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return CourseMissionListActivity.this.f32056f.size();
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter
        public Fragment getItem(int position) {
            return (Fragment) CourseMissionListActivity.this.f32056f.get(position);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseMissionListActivity$a */
    public class C9606a implements RadioGroup.OnCheckedChangeListener {
        public C9606a() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup group, int checkedId) throws Resources.NotFoundException {
            if (checkedId == C8207R.id.rbtnLeft) {
                CourseMissionListActivity.this.f32055e.setCurrentItem(0, false);
            } else {
                CourseMissionListActivity.this.f32055e.setCurrentItem(1, false);
            }
            ((CourseMissionListFragment) CourseMissionListActivity.this.f32056f.get(CourseMissionListActivity.this.f32055e.getCurrentItem())).m37056ba();
        }
    }

    /* renamed from: X4 */
    private void m37021X4() {
        this.f32051a = (TextView) findViewById(C8207R.id.btnLeft);
        this.f32052b = (TextView) findViewById(C8207R.id.btnRight);
        this.f32053c = (RadioButton) findViewById(C8207R.id.rbtnLeft);
        this.f32054d = (RadioButton) findViewById(C8207R.id.rbtnRight);
        NoScrollViewPager noScrollViewPager = (NoScrollViewPager) findViewById(C8207R.id.viewpager);
        this.f32055e = noScrollViewPager;
        noScrollViewPager.setNoScroll(true);
        this.f32057g = (RadioGroup) findViewById(C8207R.id.rgContainer);
        View viewFindViewById = findViewById(C8207R.id.viewLoading2);
        this.f32059i = viewFindViewById;
        viewFindViewById.setVisibility(0);
        this.f32060j = findViewById(C8207R.id.titlebar);
    }

    private void initData() throws Resources.NotFoundException {
        int height = this.f32060j.getHeight();
        Bundle bundle = new Bundle();
        bundle.putInt("type", 1);
        bundle.putInt(CourseMissionListFragment.f32064v, height);
        CourseMissionListFragment courseMissionListFragmentM37044V9 = CourseMissionListFragment.m37044V9(bundle);
        courseMissionListFragmentM37044V9.m37057ca(this);
        this.f32056f.add(courseMissionListFragmentM37044V9);
        Bundle bundle2 = new Bundle();
        bundle2.putInt("type", 2);
        bundle2.putInt(CourseMissionListFragment.f32064v, height);
        CourseMissionListFragment courseMissionListFragmentM37044V92 = CourseMissionListFragment.m37044V9(bundle2);
        courseMissionListFragmentM37044V9.m37057ca(this);
        this.f32056f.add(courseMissionListFragmentM37044V92);
        MissionViewPageAdapter missionViewPageAdapter = new MissionViewPageAdapter(getSupportFragmentManager());
        this.f32058h = missionViewPageAdapter;
        this.f32055e.setAdapter(missionViewPageAdapter);
    }

    /* renamed from: W4 */
    public final void m37022W4() {
        this.f32051a.setOnClickListener(this);
        this.f32057g.setOnCheckedChangeListener(new C9606a());
    }

    @Override // com.chaoxing.mobile.chat.p217ui.CourseMissionListFragment.InterfaceC9613g
    /* renamed from: s1 */
    public void mo37023s1(MissionStatusBean bean) {
        this.f32053c.setText("进行中: " + bean.getUnderWayCount());
        this.f32054d.setText("已结束: " + bean.getFinishCount());
        this.f32059i.setVisibility(8);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.btnLeft) {
            onBackPressed();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws Resources.NotFoundException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_message_mission_list);
        m37021X4();
        initData();
        m37022W4();
        this.f32055e.setCurrentItem(0, false);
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
