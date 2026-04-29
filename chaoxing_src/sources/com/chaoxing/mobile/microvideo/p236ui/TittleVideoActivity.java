package com.chaoxing.mobile.microvideo.p236ui;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.DefaultFragmentActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.C8510b0;
import com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment;
import com.chaoxing.mobile.opencourse.p241ui.InterfaceC20273a;
import com.chaoxing.mobile.opencourse.p241ui.OpenCourseDownloadFragment;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class TittleVideoActivity extends DefaultFragmentActivity implements View.OnClickListener, InterfaceC20273a {

    /* renamed from: e */
    public static final String f61408e = "TittleVideoActivity";

    /* renamed from: a */
    public TextView f61409a;

    /* renamed from: b */
    public TittleVideoFragment f61410b;

    /* renamed from: c */
    public Button f61411c;

    /* renamed from: d */
    public boolean f61412d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class TittleVideoFragment extends AbstractViewPagerAndRadioGroupFragment {

        /* renamed from: l */
        public static final String f61413l = "TittleVideoFragment";

        /* renamed from: j */
        public InterfaceC20273a f61414j;

        /* renamed from: k */
        public C17178a f61415k;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.microvideo.ui.TittleVideoActivity$TittleVideoFragment$a */
        public class C17178a extends AbstractViewPagerAndRadioGroupFragment.AbstractPagerAdapter<Object> {

            /* renamed from: d */
            public OpenCourseDownloadFragment f61416d;

            public C17178a(FragmentManager fm2) {
                super(fm2);
            }

            /* renamed from: f */
            public OpenCourseDownloadFragment m66656f() {
                return this.f61416d;
            }

            @Override // androidx.fragment.app.FragmentPagerAdapter
            public Fragment getItem(int position) {
                if (position == 0) {
                    return TittleVideoHotFragment.m66662i9();
                }
                if (position == 1) {
                    return TittleVideoCategoryFragment.m66660u9(C8510b0.f27867E0);
                }
                OpenCourseDownloadFragment openCourseDownloadFragment = (OpenCourseDownloadFragment) OpenCourseDownloadFragment.m80226y9(2);
                this.f61416d = openCourseDownloadFragment;
                return openCourseDownloadFragment;
            }

            @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment.AbstractPagerAdapter, androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
            public void destroyItem(ViewGroup container, int position, Object object) {
            }
        }

        @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment
        /* renamed from: k9 */
        public int mo51940k9() {
            return 0;
        }

        @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment
        /* renamed from: p9 */
        public int mo51945p9() {
            return 0;
        }

        /* renamed from: r9 */
        public static TittleVideoFragment m66654r9(FragmentManager fm2, int fragmentcontainer) {
            String str = f61413l;
            TittleVideoFragment tittleVideoFragment = (TittleVideoFragment) fm2.findFragmentByTag(str);
            if (tittleVideoFragment != null) {
                C6335d.m22919d().mo22905d(str, "onCreate replaces TittleVideoFragment");
                fm2.beginTransaction().replace(fragmentcontainer, tittleVideoFragment, str).commit();
                return tittleVideoFragment;
            }
            TittleVideoFragment tittleVideoFragment2 = new TittleVideoFragment();
            C6335d.m22919d().mo22905d(str, "onCreate new TittleVideoFragment");
            fm2.beginTransaction().add(fragmentcontainer, tittleVideoFragment2, str).commit();
            return tittleVideoFragment2;
        }

        @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment
        /* renamed from: l9 */
        public int mo51941l9() {
            return C8207R.layout.fragment_tittlevideo;
        }

        @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment
        /* renamed from: n9 */
        public AbstractViewPagerAndRadioGroupFragment.AbstractPagerAdapter<Object> mo51943n9(Fragment fragment) {
            C17178a c17178a = new C17178a(fragment.getChildFragmentManager());
            this.f61415k = c17178a;
            return c17178a;
        }

        /* renamed from: s9 */
        public void m66655s9(boolean isEditMode) {
            this.f61415k.m66656f().m80231z9(isEditMode);
        }

        @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment, androidx.fragment.app.Fragment
        public void onActivityCreated(Bundle savedInstanceState) throws Resources.NotFoundException {
            super.onActivityCreated(savedInstanceState);
            this.f46335e.setForbidenScroll(true);
            this.f46335e.setExpenseOnTouch(true);
            C6335d.m22919d().mo22905d(f61413l, "onActivityCreated");
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.fragment.app.Fragment
        public void onAttach(Activity activity) {
            super.onAttach(activity);
            if (activity instanceof InterfaceC20273a) {
                this.f61414j = (InterfaceC20273a) activity;
            }
            C6335d.m22919d().mo22905d(f61413l, "onAttach");
        }

        @Override // androidx.fragment.app.Fragment
        public void onDestroy() {
            super.onDestroy();
            C6335d.m22919d().mo22905d(f61413l, "onDestroy");
        }

        @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int arg0, float arg1, int arg2) {
            super.onPageScrolled(arg0, arg1, arg2);
        }

        @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int item) {
            super.onPageSelected(item);
            InterfaceC20273a interfaceC20273a = this.f61414j;
            if (interfaceC20273a != null) {
                interfaceC20273a.mo66653b3(item);
            }
        }

        @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment, androidx.fragment.app.Fragment
        public void onPause() {
            super.onPause();
            C6335d.m22919d().mo22905d(f61413l, "onPause");
        }

        @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment, androidx.fragment.app.Fragment
        public void onResume() {
            super.onResume();
            C6335d.m22919d().mo22905d(f61413l, "onResume");
        }
    }

    @Override // com.chaoxing.mobile.opencourse.p241ui.InterfaceC20273a
    /* renamed from: b3 */
    public void mo66653b3(int curItem) {
        this.f61411c.setVisibility(curItem == 2 ? 0 : 8);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        if (this.f61410b != null) {
            getSupportFragmentManager().beginTransaction().remove(this.f61410b);
        }
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(C25727R.anim.scale_in_left, C25727R.anim.slide_out_right);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnBack) {
            finish();
        } else if (id2 == C8207R.id.btnEdit) {
            boolean z11 = this.f61412d;
            this.f61412d = !z11;
            if (!z11) {
                this.f61411c.setText(C8207R.string.done);
            } else {
                this.f61411c.setText(C8207R.string.edit);
            }
            this.f61410b.m66655s9(this.f61412d);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.tittlevideo_activity);
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f61409a = textView;
        textView.setText("微视频");
        Button button = (Button) findViewById(C8207R.id.btnBack);
        button.setVisibility(0);
        button.setOnClickListener(this);
        Button button2 = (Button) findViewById(C8207R.id.btnEdit);
        this.f61411c = button2;
        button2.setOnClickListener(this);
        this.f61410b = TittleVideoFragment.m66654r9(getSupportFragmentManager(), C8207R.id.fragmentContainer);
        C6335d.m22919d().mo22905d(f61408e, "onCreate");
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

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
