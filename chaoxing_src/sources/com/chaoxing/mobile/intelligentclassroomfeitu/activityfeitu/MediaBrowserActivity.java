package com.chaoxing.mobile.intelligentclassroomfeitu.activityfeitu;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.intelligentclassroomfeitu.common.BaseFeituActivity;
import com.chaoxing.mobile.intelligentclassroomfeitu.fragmentfeitu.BaseFragment;
import com.chaoxing.mobile.intelligentclassroomfeitu.fragmentfeitu.MusicFragment;
import com.chaoxing.mobile.intelligentclassroomfeitu.fragmentfeitu.PhotoFragment;
import com.chaoxing.mobile.intelligentclassroomfeitu.fragmentfeitu.VideoFragment;
import com.google.android.material.tabs.TabLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import p886qi.C39290b;
import y20.C41515b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MediaBrowserActivity extends BaseFeituActivity implements PhotoFragment.InterfaceC16281d, MusicFragment.InterfaceC16277f, VideoFragment.InterfaceC16284c, BaseFragment.InterfaceC16271b, View.OnClickListener {

    /* renamed from: m */
    public static final String f57955m = "MediaBrowserActivity";

    /* renamed from: n */
    public static String f57956n;

    /* renamed from: o */
    public static int f57957o;

    /* renamed from: c */
    public ViewPager f57960c;

    /* renamed from: d */
    public TabLayout f57961d;

    /* renamed from: e */
    public TabAdapter f57962e;

    /* renamed from: g */
    public String[] f57964g;

    /* renamed from: h */
    public ImageView f57965h;

    /* renamed from: i */
    public IntentFilter f57966i;

    /* renamed from: a */
    public int f57958a = 0;

    /* renamed from: b */
    public String f57959b = null;

    /* renamed from: f */
    public List<Fragment> f57963f = new ArrayList();

    /* renamed from: j */
    public TabLayout.OnTabSelectedListener f57967j = new C16206a();

    /* renamed from: k */
    public ViewPager.OnPageChangeListener f57968k = new C16207b();

    /* renamed from: l */
    public BroadcastReceiver f57969l = new C16208c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class TabAdapter extends FragmentPagerAdapter {

        /* renamed from: a */
        public List<Fragment> f57970a;

        public TabAdapter(FragmentManager fm2) {
            super(fm2);
        }

        /* renamed from: c */
        public void m62694c(List<Fragment> fragments) {
            this.f57970a = fragments;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            List<Fragment> list = this.f57970a;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter
        public Fragment getItem(int position) {
            return this.f57970a.get(position);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public CharSequence getPageTitle(int position) {
            return MediaBrowserActivity.this.f57964g[position];
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.activityfeitu.MediaBrowserActivity$a */
    public class C16206a implements TabLayout.OnTabSelectedListener {
        public C16206a() {
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabSelected(TabLayout.Tab tab) {
            MediaBrowserActivity.f57957o = tab.getPosition();
            Log.e(MediaBrowserActivity.f57955m, "onTabSelected() curTag=" + MediaBrowserActivity.f57957o);
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabReselected(TabLayout.Tab tab) {
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabUnselected(TabLayout.Tab tab) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.activityfeitu.MediaBrowserActivity$b */
    public class C16207b implements ViewPager.OnPageChangeListener {
        public C16207b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int position) {
            MediaBrowserActivity.f57957o = position;
            Log.e(MediaBrowserActivity.f57955m, "onPageSelected() curTag=" + MediaBrowserActivity.f57957o);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int state) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.activityfeitu.MediaBrowserActivity$c */
    public class C16208c extends BroadcastReceiver {
        public C16208c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            Log.e(MediaBrowserActivity.f57955m, "onReceive() action=" + action);
            if (C39290b.f142862W.equals(action)) {
                MediaBrowserActivity.this.finish();
            }
        }
    }

    private void initView() throws Resources.NotFoundException {
        ImageView imageView = (ImageView) findViewById(C8207R.id.iv_back);
        this.f57965h = imageView;
        imageView.setOnClickListener(this);
        this.f57960c = (ViewPager) findViewById(C8207R.id.view_pager);
        TabLayout tabLayout = (TabLayout) findViewById(C8207R.id.tab_layout);
        this.f57961d = tabLayout;
        tabLayout.addOnTabSelectedListener(this.f57967j);
        this.f57963f.add(MusicFragment.m63009da(this.f57959b));
        this.f57963f.add(VideoFragment.m63043Q9(this.f57959b));
        this.f57963f.add(PhotoFragment.m63029S9(this.f57959b));
        TabAdapter tabAdapter = new TabAdapter(getSupportFragmentManager());
        this.f57962e = tabAdapter;
        tabAdapter.m62694c(this.f57963f);
        this.f57960c.setAdapter(this.f57962e);
        this.f57960c.addOnPageChangeListener(this.f57968k);
        this.f57961d.setupWithViewPager(this.f57960c);
        this.f57961d.getTabAt(this.f57958a).select();
    }

    @Override // com.chaoxing.mobile.intelligentclassroomfeitu.fragmentfeitu.PhotoFragment.InterfaceC16281d, com.chaoxing.mobile.intelligentclassroomfeitu.fragmentfeitu.MusicFragment.InterfaceC16277f, com.chaoxing.mobile.intelligentclassroomfeitu.fragmentfeitu.VideoFragment.InterfaceC16284c, com.chaoxing.mobile.intelligentclassroomfeitu.fragmentfeitu.BaseFragment.InterfaceC16271b
    /* renamed from: o */
    public void mo62693o(Uri uri) {
        Log.e(f57955m, "onFragmentInteraction Uri=" + uri.toString());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (C41515b.m167933g().m167970h() != 0) {
            C41515b.m167933g().m167956W();
        }
        finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f57965h) {
            if (C41515b.m167933g().m167970h() != 0) {
                C41515b.m167933g().m167956W();
            }
            finish();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.mobile.intelligentclassroomfeitu.common.BaseFeituActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws Resources.NotFoundException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        if (getIntent() != null) {
            int intExtra = getIntent().getIntExtra("position", this.f57958a);
            this.f57958a = intExtra;
            f57957o = intExtra;
            f57956n = getIntent().getStringExtra("dev_name");
            this.f57959b = getIntent().getStringExtra("dev_ip");
            Log.e(f57955m, "onCreate() curTag=" + f57957o + "; devName=" + f57956n + "; devIp=" + this.f57959b);
        }
        setContentView(C8207R.layout.activity_feitu_media_browser);
        this.f57964g = getResources().getStringArray(C8207R.array.fragment_feitu_tab_title);
        initView();
        IntentFilter intentFilter = new IntentFilter();
        this.f57966i = intentFilter;
        intentFilter.addAction(C39290b.f142862W);
        registerReceiver(this.f57969l, this.f57966i);
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.mobile.intelligentclassroomfeitu.common.BaseFeituActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Log.e(f57955m, "onDestroy()");
        unregisterReceiver(this.f57969l);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.mobile.intelligentclassroomfeitu.common.BaseFeituActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        Log.e(f57955m, "onPause");
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.mobile.intelligentclassroomfeitu.common.BaseFeituActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        Log.e(f57955m, "onResume");
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.mobile.intelligentclassroomfeitu.common.BaseFeituActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
        Log.e(f57955m, "onStop()");
    }
}
