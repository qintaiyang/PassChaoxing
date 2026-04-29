package com.chaoxing.mobile.notify.p239ui;

import android.content.Intent;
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
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.notify.bean.NoticeSendAuthInfo;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeReadersActivity extends BaseActivity {

    /* renamed from: a */
    public RadioGroup f70810a;

    /* renamed from: b */
    public RadioButton f70811b;

    /* renamed from: c */
    public RadioButton f70812c;

    /* renamed from: d */
    public NoticeInfo f70813d;

    /* renamed from: e */
    public ViewPager f70814e;

    /* renamed from: f */
    public TextView f70815f;

    /* renamed from: g */
    public NoticeSendAuthInfo f70816g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeReadersActivity$a */
    public class ViewOnClickListenerC19361a implements View.OnClickListener {
        public ViewOnClickListenerC19361a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            Intent intent = new Intent(NoticeReadersActivity.this, (Class<?>) NoticeUnreadActivity.class);
            Bundle bundle = new Bundle();
            C12265d.m47318b().m47322e("notice", NoticeReadersActivity.this.f70813d);
            bundle.putBoolean("read", false);
            intent.putExtras(bundle);
            NoticeReadersActivity.this.startActivity(intent);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeReadersActivity$b */
    public class C19362b implements ViewPager.OnPageChangeListener {
        public C19362b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int position) {
            if (NoticeReadersActivity.this.f70813d.getSourceType() == 10000) {
                NoticeReadersActivity.this.f70810a.check(NoticeReadersActivity.this.f70811b.getId());
            } else if (position != 0) {
                NoticeReadersActivity.this.f70810a.check(NoticeReadersActivity.this.f70812c.getId());
            } else {
                NoticeReadersActivity.this.f70810a.check(NoticeReadersActivity.this.f70811b.getId());
                NoticeReadersActivity.this.f70815f.setVisibility(8);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int state) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeReadersActivity$c */
    public class ViewOnClickListenerC19363c implements View.OnClickListener {
        public ViewOnClickListenerC19363c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws Resources.NotFoundException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NoticeReadersActivity.this.f70814e.setCurrentItem(0);
            NoticeReadersActivity.this.f70815f.setVisibility(8);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeReadersActivity$d */
    public class ViewOnClickListenerC19364d implements View.OnClickListener {
        public ViewOnClickListenerC19364d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws Resources.NotFoundException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NoticeReadersActivity.this.f70814e.setCurrentItem(1);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeReadersActivity$e */
    public class ViewOnClickListenerC19365e implements View.OnClickListener {
        public ViewOnClickListenerC19365e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NoticeReadersActivity.this.finish();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeReadersActivity$f */
    public class C19366f extends FragmentStatePagerAdapter {
        public C19366f(FragmentManager fm2) {
            super(fm2);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return NoticeReadersActivity.this.f70813d.getSourceType() == 10000 ? 1 : 2;
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        public Fragment getItem(int position) {
            if (NoticeReadersActivity.this.f70813d.getSourceType() == 10000) {
                NoticeReadersFragment noticeReadersFragment = new NoticeReadersFragment();
                Bundle bundle = new Bundle();
                C12265d.m47318b().m47322e("notice", NoticeReadersActivity.this.f70813d);
                bundle.putBoolean("read", true);
                noticeReadersFragment.setArguments(bundle);
                return noticeReadersFragment;
            }
            if (position == 0) {
                NoticeReadersFragment noticeReadersFragment2 = new NoticeReadersFragment();
                Bundle bundle2 = new Bundle();
                C12265d.m47318b().m47322e("notice", NoticeReadersActivity.this.f70813d);
                bundle2.putBoolean("read", true);
                noticeReadersFragment2.setArguments(bundle2);
                return noticeReadersFragment2;
            }
            NoticeUnReadersFragment noticeUnReadersFragment = new NoticeUnReadersFragment();
            Bundle bundle3 = new Bundle();
            C12265d.m47318b().m47322e("notice", NoticeReadersActivity.this.f70813d);
            C12265d.m47318b().m47322e("noticeSendAuthInfo", NoticeReadersActivity.this.f70816g);
            bundle3.putBoolean("read", false);
            bundle3.putBoolean("isShow", true);
            noticeUnReadersFragment.setArguments(bundle3);
            return noticeUnReadersFragment;
        }
    }

    /* renamed from: e5 */
    private void m76246e5() throws Resources.NotFoundException {
        this.f70810a = (RadioGroup) findViewById(C8207R.id.rg_head);
        this.f70811b = (RadioButton) findViewById(C8207R.id.rb_notice_tab_left);
        this.f70812c = (RadioButton) findViewById(C8207R.id.rb_notice_tab_right);
        this.f70814e = (ViewPager) findViewById(C8207R.id.viewpager);
        TextView textView = (TextView) findViewById(C8207R.id.tv_remind);
        this.f70815f = textView;
        textView.setOnClickListener(new ViewOnClickListenerC19361a());
        this.f70814e.setAdapter(new C19366f(getSupportFragmentManager()));
        this.f70814e.setOnPageChangeListener(new C19362b());
        this.f70811b.setOnClickListener(new ViewOnClickListenerC19363c());
        this.f70812c.setOnClickListener(new ViewOnClickListenerC19364d());
        findViewById(C8207R.id.btnLeft).setOnClickListener(new ViewOnClickListenerC19365e());
    }

    /* renamed from: f5 */
    public void m76247f5(int count) {
        if (count <= 0) {
            this.f70811b.setText(getString(C8207R.string.pcenter_contents_Readed) + "(0)");
            return;
        }
        this.f70811b.setText(getString(C8207R.string.pcenter_contents_Readed) + "(" + count + ")");
    }

    @Override // com.chaoxing.library.app.BaseActivity, android.app.Activity
    public void finish() {
        setResult(-1, new Intent());
        super.finish();
    }

    /* renamed from: g5 */
    public void m76248g5(int count) {
        this.f70812c.setText(getString(C8207R.string.pcenter_contents_Unread) + "(" + count + ")");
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
        setContentView(C8207R.layout.activity_notify_readers);
        Object objM47321d = C12265d.m47318b().m47321d("notice");
        C12265d.m47318b().m47320c("notice");
        if (objM47321d != null) {
            this.f70813d = (NoticeInfo) objM47321d;
        }
        Object objM47321d2 = C12265d.m47318b().m47321d("noticeSendAuthInfo");
        C12265d.m47318b().m47320c("noticeSendAuthInfo");
        if (objM47321d2 != null) {
            this.f70816g = (NoticeSendAuthInfo) objM47321d2;
        }
        if (this.f70813d == null) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        m76246e5();
        if (this.f70813d.getSourceType() == 10000) {
            this.f70812c.setVisibility(8);
            this.f70811b.setBackgroundResource(0);
        } else {
            this.f70812c.setVisibility(0);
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
