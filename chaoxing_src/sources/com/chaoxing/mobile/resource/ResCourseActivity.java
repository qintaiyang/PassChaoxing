package com.chaoxing.mobile.resource;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.p230ui.NoScrollViewPager;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.C26167c;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResCourseActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: a */
    public RadioGroup f76502a;

    /* renamed from: b */
    public RadioButton f76503b;

    /* renamed from: c */
    public RadioButton f76504c;

    /* renamed from: d */
    public NoScrollViewPager f76505d;

    /* renamed from: e */
    public ResCourseFragment f76506e;

    /* renamed from: f */
    public WebAppViewerFragment f76507f;

    /* renamed from: g */
    public List<Fragment> f76508g = new ArrayList();

    /* renamed from: h */
    public WebViewerParams f76509h;

    /* renamed from: i */
    public Button f76510i;

    /* renamed from: j */
    public Button f76511j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResCourseActivity$a */
    public class C20835a implements RadioGroup.OnCheckedChangeListener {
        public C20835a() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup group, int checkedId) throws Resources.NotFoundException {
            if (group.getCheckedRadioButtonId() == C8207R.id.rbtnLeft) {
                ResCourseActivity.this.f76505d.setCurrentItem(0, false);
                ResCourseActivity.this.f76511j.setVisibility(0);
            } else {
                ResCourseActivity.this.f76505d.setCurrentItem(1, false);
                ResCourseActivity.this.f76511j.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResCourseActivity$b */
    public class C20836b implements C26167c.e {

        /* renamed from: a */
        public final /* synthetic */ C26167c f76513a;

        public C20836b(final C26167c val$pwMenu) {
            this.f76513a = val$pwMenu;
        }

        @Override // com.fanzhou.widget.C26167c.e
        public void onClickItem(String item) {
            this.f76513a.m107252f();
            if (C26117w.m106852d(item, ResCourseActivity.this.getString(C8207R.string.create_course))) {
                ResCourseActivity.this.m82357e5();
            } else if (C26117w.m106852d(item, ResCourseActivity.this.getString(C8207R.string.sort_resource))) {
                ResCourseActivity.this.m82359b5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResCourseActivity$c */
    public class C20837c extends FragmentPagerAdapter {
        public C20837c(FragmentManager fm2) {
            super(fm2);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return ResCourseActivity.this.f76508g.size();
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter
        public Fragment getItem(int position) {
            return (Fragment) ResCourseActivity.this.f76508g.get(position);
        }
    }

    /* renamed from: c5 */
    private void m82356c5() {
        this.f76502a.setOnCheckedChangeListener(new C20835a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e5 */
    public void m82357e5() {
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUseClientTool(2);
        webViewerParams.setUrl(C40492a.m164795l0());
        webViewerParams.setTitle("新建课程");
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: f5 */
    private void m82358f5() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(getString(C8207R.string.create_course));
        arrayList.add(getString(C8207R.string.sort_resource));
        C26167c c26167c = new C26167c();
        c26167c.m107249c(this, arrayList);
        c26167c.m107257k(this.f76511j, 53);
        c26167c.m107256j(new C20836b(c26167c));
    }

    private void initView() {
        this.f76502a = (RadioGroup) findViewById(C8207R.id.rgContainer);
        this.f76503b = (RadioButton) findViewById(C8207R.id.rbtnLeft);
        this.f76504c = (RadioButton) findViewById(C8207R.id.rbtnRight);
        this.f76505d = (NoScrollViewPager) findViewById(C8207R.id.viewpager);
        this.f76510i = (Button) findViewById(C8207R.id.btnLeft);
        Button button = (Button) findViewById(C8207R.id.btnRight);
        this.f76511j = button;
        button.setCompoundDrawablesWithIntrinsicBounds(C25727R.drawable.icon_group_add, 0, 0, 0);
        this.f76510i.setOnClickListener(this);
        this.f76511j.setOnClickListener(this);
        this.f76511j.setVisibility(0);
    }

    /* renamed from: b5 */
    public final void m82359b5() {
        startActivity(new Intent(this, (Class<?>) CourseListEditorActivity.class));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        ResCourseFragment resCourseFragment = this.f76506e;
        if (resCourseFragment == null || !resCourseFragment.hasPrevious()) {
            super.onBackPressed();
        } else {
            this.f76506e.onBackPressed();
        }
    }

    private void initData() throws Resources.NotFoundException {
        this.f76506e = ResCourseFragment.m82450oa();
        Bundle bundle = new Bundle();
        bundle.putInt("toolBar", 2);
        bundle.putInt("mode", 26928);
        this.f76506e.setArguments(bundle);
        this.f76509h = new WebViewerParams();
        this.f76509h.setUrl(C21883s.m87184o3());
        this.f76509h.setToolbarType(2);
        this.f76509h.setIsOffline(2);
        this.f76509h.setLoadType(0);
        this.f76507f = WebAppViewerFragment.m93488qa(this.f76509h);
        this.f76508g.add(this.f76506e);
        this.f76508g.add(this.f76507f);
        this.f76505d.setCurrentItem(0, false);
        this.f76505d.setNoScroll(true);
        this.f76505d.setAdapter(new C20837c(getSupportFragmentManager()));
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
        if (id2 == C8207R.id.btnLeft) {
            onBackPressed();
        } else if (id2 == C8207R.id.btnRight) {
            m82358f5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws Resources.NotFoundException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_course_market);
        initView();
        initData();
        m82356c5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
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
