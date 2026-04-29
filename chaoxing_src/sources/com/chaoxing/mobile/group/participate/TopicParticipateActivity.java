package com.chaoxing.mobile.group.participate;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.fanya.aphone.view.tablayout.ScaleTransitionPagerTitleView;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.participate.ireply.IReplyFragment;
import com.chaoxing.mobile.group.participate.replyme.ReplyMeFragment;
import com.chaoxing.mobile.widget.ScrollableViewPager;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import f80.C32994e;
import h80.C33605b;
import i80.AbstractC33877a;
import i80.InterfaceC33879c;
import i80.InterfaceC33880d;
import java.util.ArrayList;
import java.util.List;
import k80.C35286a;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.badge.BadgeAnchor;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.badge.BadgePagerTitleView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicParticipateActivity extends BaseActivity {

    /* renamed from: a */
    public Group f49050a;

    /* renamed from: b */
    public CToolbar f49051b;

    /* renamed from: c */
    public MagicIndicator f49052c;

    /* renamed from: d */
    public ScrollableViewPager f49053d;

    /* renamed from: e */
    public C14217d f49054e;

    /* renamed from: f */
    public View f49055f;

    /* renamed from: g */
    public View f49056g;

    /* renamed from: h */
    public int f49057h = 0;

    /* renamed from: i */
    public ViewPager.OnPageChangeListener f49058i = new C14214a();

    /* renamed from: j */
    public CToolbar.InterfaceC8173c f49059j = new C14215b();

    /* renamed from: k */
    public AbstractC33877a f49060k = new C14216c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.participate.TopicParticipateActivity$a */
    public class C14214a implements ViewPager.OnPageChangeListener {
        public C14214a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int position) {
            TopicParticipateActivity.this.f49057h = position;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int state) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.participate.TopicParticipateActivity$b */
    public class C14215b implements CToolbar.InterfaceC8173c {
        public C14215b() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == TopicParticipateActivity.this.f49051b.getLeftAction()) {
                TopicParticipateActivity.this.onBackPressed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.participate.TopicParticipateActivity$c */
    public class C14216c extends AbstractC33877a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.participate.TopicParticipateActivity$c$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ int f49064a;

            public a(final int val$index) {
                this.f49064a = val$index;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) throws Resources.NotFoundException {
                NBSActionInstrumentation.onClickEventEnter(v11);
                TopicParticipateActivity.this.f49053d.setCurrentItem(this.f49064a);
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C14216c() {
        }

        @Override // i80.AbstractC33877a
        /* renamed from: a */
        public int mo21812a() {
            return TopicParticipateActivity.this.f49053d.getAdapter().getCount();
        }

        @Override // i80.AbstractC33877a
        /* renamed from: b */
        public InterfaceC33879c mo21813b(Context context) {
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            linePagerIndicator.setColors(Integer.valueOf(Color.parseColor("#0099ff")));
            linePagerIndicator.setMode(1);
            linePagerIndicator.setRoundRadius(C33605b.m135900a(context, 3.0d));
            linePagerIndicator.setLineHeight(C33605b.m135900a(context, 2.0d));
            return linePagerIndicator;
        }

        @Override // i80.AbstractC33877a
        /* renamed from: c */
        public InterfaceC33880d mo21814c(Context context, int index) {
            BadgePagerTitleView badgePagerTitleView = new BadgePagerTitleView(context);
            ScaleTransitionPagerTitleView scaleTransitionPagerTitleView = new ScaleTransitionPagerTitleView(context);
            scaleTransitionPagerTitleView.setText(TopicParticipateActivity.this.f49053d.getAdapter().getPageTitle(index));
            scaleTransitionPagerTitleView.setTextSize(17.0f);
            scaleTransitionPagerTitleView.setNormalColor(Color.parseColor("#999999"));
            scaleTransitionPagerTitleView.setSelectedColor(Color.parseColor("#333333"));
            scaleTransitionPagerTitleView.setOnClickListener(new a(index));
            badgePagerTitleView.setInnerPagerTitleView(scaleTransitionPagerTitleView);
            TopicParticipateActivity.this.f49054e.getItem(index);
            badgePagerTitleView.setXBadgeRule(new C35286a(BadgeAnchor.CONTENT_RIGHT, -C33605b.m135900a(context, -4.0d)));
            badgePagerTitleView.setYBadgeRule(new C35286a(BadgeAnchor.CONTENT_TOP, -20));
            badgePagerTitleView.setAutoCancelBadge(false);
            badgePagerTitleView.setFocusable(true);
            badgePagerTitleView.setFocusableInTouchMode(true);
            badgePagerTitleView.setImportantForAccessibility(1);
            return badgePagerTitleView;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.participate.TopicParticipateActivity$d */
    public static class C14217d extends FragmentStatePagerAdapter {

        /* renamed from: a */
        public final List<Fragment> f49066a;

        /* renamed from: b */
        public final List<String> f49067b;

        public /* synthetic */ C14217d(FragmentManager fragmentManager, C14214a c14214a) {
            this(fragmentManager);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(Object object) {
            return -2;
        }

        public C14217d(FragmentManager fm2) {
            super(fm2);
            this.f49066a = new ArrayList();
            this.f49067b = new ArrayList();
        }

        /* renamed from: d */
        private void m54921d(int index, Fragment fragment, String title) {
            if (index > this.f49066a.size()) {
                index = this.f49066a.size();
            }
            this.f49066a.add(index, fragment);
            this.f49067b.add(index, title);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: e */
        public void m54922e(Fragment fragment, String title) {
            this.f49066a.add(fragment);
            this.f49067b.add(title);
        }

        /* renamed from: g */
        private int m54923g(String tag) {
            return this.f49067b.indexOf(tag);
        }

        /* renamed from: f */
        public void m54924f() {
            this.f49066a.clear();
            this.f49067b.clear();
            notifyDataSetChanged();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.f49066a.size();
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        public Fragment getItem(int position) {
            if (this.f49066a.isEmpty()) {
                return null;
            }
            return this.f49066a.get(position);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public CharSequence getPageTitle(int position) {
            return this.f49067b.get(position);
        }
    }

    /* renamed from: e5 */
    private void m54914e5() {
        CommonNavigator commonNavigator = new CommonNavigator(this);
        commonNavigator.setAdapter(this.f49060k);
        commonNavigator.setAdjustMode(true);
        commonNavigator.setIndicatorOnTop(true);
        this.f49052c.setNavigator(commonNavigator);
        C32994e.m134097a(this.f49052c, this.f49053d);
        this.f49052c.m156238c(this.f49057h);
    }

    /* renamed from: g5 */
    private void m54916g5() {
        this.f49051b.getRightAction().setVisibility(0);
        this.f49054e.m54922e(m54918b5(), getResources().getString(C8207R.string.topic_i_issue_in));
        this.f49054e.m54922e(m54917a5(), getResources().getString(C8207R.string.pcenter_myreply_title));
        this.f49054e.m54922e(m54919c5(), getResources().getString(C8207R.string.pcenter_replyme_title));
        this.f49054e.notifyDataSetChanged();
        m54914e5();
    }

    private void initView() throws Resources.NotFoundException {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f49051b = cToolbar;
        cToolbar.setOnActionClickListener(this.f49059j);
        this.f49051b.getLeftAction().setContentDescription(getString(C8207R.string.accessibility_back_content_description));
        this.f49051b.getTitleView().setFocusable(false);
        this.f49051b.getTitleView().setImportantForAccessibility(2);
        this.f49051b.getTitleView().setText(getString(C8207R.string.topic_i_participate_in));
        this.f49052c = (MagicIndicator) findViewById(C8207R.id.tabs);
        ScrollableViewPager scrollableViewPager = (ScrollableViewPager) findViewById(C8207R.id.vp_course);
        this.f49053d = scrollableViewPager;
        scrollableViewPager.setScrollable(false);
        C14217d c14217d = new C14217d(getSupportFragmentManager(), null);
        this.f49054e = c14217d;
        this.f49053d.setAdapter(c14217d);
        this.f49053d.addOnPageChangeListener(this.f49058i);
        this.f49053d.setOffscreenPageLimit(3);
        this.f49055f = findViewById(C8207R.id.pbWait);
        this.f49056g = findViewById(C8207R.id.reload);
    }

    /* renamed from: a5 */
    public final IReplyFragment m54917a5() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", this.f49050a);
        return IReplyFragment.m54932F9(bundle);
    }

    /* renamed from: b5 */
    public final ReleasedFragment m54918b5() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", this.f49050a);
        return ReleasedFragment.m54876Y9(bundle);
    }

    /* renamed from: c5 */
    public final ReplyMeFragment m54919c5() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", this.f49050a);
        return ReplyMeFragment.m54975J9(bundle);
    }

    /* renamed from: f5 */
    private void m54915f5() {
        m54916g5();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws Resources.NotFoundException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_participate_topic);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f49050a = (Group) extras.getParcelable("group");
        }
        initView();
        m54915f5();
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
