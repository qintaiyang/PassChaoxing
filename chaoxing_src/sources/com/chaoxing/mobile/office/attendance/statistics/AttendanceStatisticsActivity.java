package com.chaoxing.mobile.office.attendance.statistics;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.fragment.app.Fragment;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.p230ui.NoScrollViewPager;
import com.chaoxing.mobile.office.PunchBaseActivity;
import com.chaoxing.mobile.office.widget.PunchTopTitleLayout;
import com.fort.andjni.JniLib;
import com.google.android.material.tabs.TabLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import java.util.ArrayList;
import java.util.List;
import pk.C39059t0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AttendanceStatisticsActivity extends PunchBaseActivity {

    /* renamed from: a */
    public NoScrollViewPager f73102a;

    /* renamed from: b */
    public TabLayout f73103b;

    /* renamed from: c */
    public final List<Fragment> f73104c = new ArrayList();

    @Override // com.chaoxing.mobile.office.PunchBaseActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        JniLib.m107279cV(AttendanceStatisticsActivity.class, this, bundle, 89);
    }

    @Override // com.chaoxing.mobile.office.PunchBaseActivity
    /* renamed from: T4 */
    public int mo78003T4() {
        return C8207R.layout.activity_attendance_statistics;
    }

    @Override // com.chaoxing.mobile.office.PunchBaseActivity
    /* renamed from: W4 */
    public void mo78005W4() {
        C39059t0.m159050a();
        PunchTopTitleLayout punchTopTitleLayout = (PunchTopTitleLayout) findViewById(C8207R.id.titleLayout);
        NoScrollViewPager noScrollViewPager = (NoScrollViewPager) findViewById(C8207R.id.viewPager);
        this.f73102a = noScrollViewPager;
        noScrollViewPager.setNoScroll(true);
        this.f73103b = (TabLayout) findViewById(C8207R.id.tabLayout);
        punchTopTitleLayout.m79925o(C8207R.string.attendance_statistics).m79924n(8).m79918h();
    }

    @Override // com.chaoxing.mobile.office.PunchBaseActivity
    /* renamed from: X4 */
    public void mo78006X4(Bundle savedInstanceState) throws Resources.NotFoundException {
        mo78005W4();
        initData();
        mo78004U4();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.mobile.office.PunchBaseActivity
    public void initData() throws Resources.NotFoundException {
        String[] stringArray = getResources().getStringArray(C8207R.array.attendance_statistics_tab_title);
        this.f73103b.setupWithViewPager(this.f73102a);
        DailyStatisticsFragment dailyStatisticsFragmentM78570N9 = DailyStatisticsFragment.m78570N9();
        MonthlyStatisticsFragment monthlyStatisticsFragmentM78773E9 = MonthlyStatisticsFragment.m78773E9();
        this.f73104c.add(dailyStatisticsFragmentM78570N9);
        this.f73104c.add(monthlyStatisticsFragmentM78773E9);
        this.f73102a.setAdapter(new FragmentAdapter(this.f73104c, getSupportFragmentManager()));
        for (int i11 = 0; i11 < stringArray.length; i11++) {
            TabLayout.Tab tabAt = this.f73103b.getTabAt(i11);
            if (tabAt != null) {
                tabAt.setText(stringArray[i11]);
            }
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C39059t0.m159050a();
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

    @Override // com.chaoxing.mobile.office.PunchBaseActivity
    /* renamed from: U4 */
    public void mo78004U4() {
    }
}
