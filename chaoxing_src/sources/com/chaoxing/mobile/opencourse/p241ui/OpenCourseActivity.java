package com.chaoxing.mobile.opencourse.p241ui;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.res.C6447R;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.DefaultFragmentActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment;
import com.chaoxing.mobile.opencourse.p241ui.C20275c;
import com.fanzhou.C25727R;
import com.fanzhou.document.NamedInfo;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.util.AnimationAnimationListenerC26094a;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import uk.C40543b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class OpenCourseActivity extends DefaultFragmentActivity implements View.OnClickListener, InterfaceC20273a, AdapterView.OnItemClickListener, InterfaceC26057a {

    /* renamed from: u */
    public static final String f74636u = "OpenCourseActivity";

    /* renamed from: v */
    public static final int f74637v = 0;

    /* renamed from: a */
    public TextView f74638a;

    /* renamed from: b */
    public View f74639b;

    /* renamed from: c */
    public ImageView f74640c;

    /* renamed from: d */
    public TextView f74641d;

    /* renamed from: e */
    public C20263h f74642e;

    /* renamed from: f */
    public ImageView f74643f;

    /* renamed from: g */
    public Button f74644g;

    /* renamed from: h */
    public Button f74645h;

    /* renamed from: i */
    public Button f74646i;

    /* renamed from: j */
    public Button f74647j;

    /* renamed from: k */
    public RelativeLayout f74648k;

    /* renamed from: m */
    public OpenCourseFragment f74650m;

    /* renamed from: o */
    public C40543b f74652o;

    /* renamed from: p */
    public GridView f74653p;

    /* renamed from: s */
    public int f74656s;

    /* renamed from: t */
    public boolean f74657t;

    /* renamed from: l */
    public List<NamedInfo> f74649l = new ArrayList();

    /* renamed from: n */
    public boolean f74651n = false;

    /* renamed from: q */
    public boolean f74654q = false;

    /* renamed from: r */
    public boolean f74655r = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class OpenCourseFragment extends AbstractViewPagerAndRadioGroupFragment {

        /* renamed from: l */
        public static final String f74658l = "OpenCourseFragment";

        /* renamed from: j */
        public InterfaceC20273a f74659j;

        /* renamed from: k */
        public C20255a f74660k;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.opencourse.ui.OpenCourseActivity$OpenCourseFragment$a */
        public class C20255a extends AbstractViewPagerAndRadioGroupFragment.AbstractPagerAdapter<Object> {

            /* renamed from: d */
            public OpenCourseListFragment f74661d;

            /* renamed from: e */
            public OpenCourseDownloadFragment f74662e;

            /* renamed from: f */
            public OpenCourseRecordFragment f74663f;

            public C20255a(FragmentManager fm2) {
                super(fm2);
            }

            /* renamed from: f */
            public OpenCourseListFragment m80188f() {
                return this.f74661d;
            }

            /* renamed from: g */
            public OpenCourseDownloadFragment m80189g() {
                return this.f74662e;
            }

            /* renamed from: h */
            public OpenCourseRecordFragment m80190h() {
                return this.f74663f;
            }

            @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment.AbstractPagerAdapter, androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
            public void destroyItem(ViewGroup container, int position, Object object) {
                super.destroyItem(container, position, object);
            }

            @Override // androidx.fragment.app.FragmentPagerAdapter
            public Fragment getItem(int position) {
                C6335d.m22919d().mo22905d(OpenCourseFragment.f74658l, "getItem " + position + ", " + new Date().toLocaleString());
                if (position == 0) {
                    return OpenCourseRecommendFragment.m80255x9();
                }
                if (position == 2) {
                    OpenCourseDownloadFragment openCourseDownloadFragment = (OpenCourseDownloadFragment) OpenCourseDownloadFragment.m80226y9(1);
                    this.f74662e = openCourseDownloadFragment;
                    return openCourseDownloadFragment;
                }
                if (position == 3) {
                    if (this.f74663f == null) {
                        this.f74663f = new OpenCourseRecordFragment();
                    }
                    return this.f74663f;
                }
                OpenCourseListFragment openCourseListFragment = (OpenCourseListFragment) OpenCourseListFragment.m80234q9("", 0);
                this.f74661d = openCourseListFragment;
                return openCourseListFragment;
            }
        }

        /* renamed from: A9 */
        public void m80175A9(int id2) {
            if (id2 == -1) {
                this.f74660k.m80188f().m80243r9("", 0);
                return;
            }
            this.f74660k.m80188f().m80243r9("" + id2, 0);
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

        /* renamed from: x9 */
        public static OpenCourseFragment m80174x9(FragmentManager fm2, int fragmentcontainer) {
            String str = f74658l;
            OpenCourseFragment openCourseFragment = (OpenCourseFragment) fm2.findFragmentByTag(str);
            if (openCourseFragment != null) {
                C6335d.m22919d().mo22905d(str, "onCreate replaces OpenCourseFragment");
                fm2.beginTransaction().replace(fragmentcontainer, openCourseFragment, str).commit();
                return openCourseFragment;
            }
            OpenCourseFragment openCourseFragment2 = new OpenCourseFragment();
            C6335d.m22919d().mo22905d(str, "onCreate new OpenCourseFragment");
            fm2.beginTransaction().add(fragmentcontainer, openCourseFragment2, str).commit();
            return openCourseFragment2;
        }

        /* renamed from: B9 */
        public void m80176B9(boolean editMode) {
            this.f74660k.m80189g().m80231z9(editMode);
        }

        /* renamed from: C9 */
        public void m80177C9(C20275c.c selectedCallBack) {
            this.f74660k.m80189g().m80227A9(selectedCallBack);
        }

        /* renamed from: D9 */
        public void m80178D9(boolean editMode) {
            this.f74660k.m80190h().m80262n9(editMode);
        }

        /* renamed from: E9 */
        public void m80179E9(String stringExtra) {
            this.f74660k.m80188f().m80243r9("", 0);
        }

        /* renamed from: F9 */
        public void m80180F9(C20275c.c selectedCallBack) {
            this.f74660k.m80190h().m80263o9(selectedCallBack);
        }

        @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment
        /* renamed from: l9 */
        public int mo51941l9() {
            return C8207R.layout.fragment_opencourse;
        }

        @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment
        /* renamed from: n9 */
        public AbstractViewPagerAndRadioGroupFragment.AbstractPagerAdapter<Object> mo51943n9(Fragment fragment) {
            C20255a c20255a = new C20255a(fragment.getChildFragmentManager());
            this.f74660k = c20255a;
            return c20255a;
        }

        /* renamed from: s9 */
        public boolean m80181s9() {
            return this.f74660k.m80189g().m80228v9();
        }

        /* renamed from: u9 */
        public void m80183u9() {
            this.f74660k.m80190h().m80259k9();
        }

        /* renamed from: v9 */
        public void m80184v9() {
            this.f74660k.m80189g().m80229w9();
        }

        /* renamed from: w9 */
        public void m80185w9() {
            this.f74660k.m80190h().m80258j9();
        }

        /* renamed from: y9 */
        public boolean m80186y9() {
            return this.f74660k.m80190h().m80260l9();
        }

        /* renamed from: z9 */
        public boolean m80187z9() {
            if (this.f74660k.m80190h() == null) {
                return false;
            }
            return this.f74660k.m80190h().m80260l9();
        }

        @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment, androidx.fragment.app.Fragment
        public void onActivityCreated(Bundle savedInstanceState) throws Resources.NotFoundException {
            super.onActivityCreated(savedInstanceState);
            this.f46335e.setForbidenScroll(true);
            this.f46335e.setExpenseOnTouch(true);
            C6335d.m22919d().mo22905d(f74658l, "onActivityCreated");
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.fragment.app.Fragment
        public void onAttach(Activity activity) {
            super.onAttach(activity);
            if (activity instanceof InterfaceC20273a) {
                this.f74659j = (InterfaceC20273a) activity;
            }
            C6335d.m22919d().mo22905d(f74658l, "onAttach");
        }

        @Override // androidx.fragment.app.Fragment
        public void onDestroy() {
            super.onDestroy();
            C6335d.m22919d().mo22905d(f74658l, "onDestroy " + new Date().toLocaleString());
        }

        @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int arg0, float arg1, int arg2) {
            super.onPageScrolled(arg0, arg1, arg2);
            m80182t9(arg0);
        }

        @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int item) {
            super.onPageSelected(item);
            InterfaceC20273a interfaceC20273a = this.f74659j;
            if (interfaceC20273a != null) {
                interfaceC20273a.mo66653b3(item);
            }
            m80182t9(item);
        }

        @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment, androidx.fragment.app.Fragment
        public void onPause() {
            super.onPause();
            C6335d.m22919d().mo22905d(f74658l, "onPause " + new Date().toLocaleString());
        }

        @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment, androidx.fragment.app.Fragment
        public void onResume() {
            super.onResume();
            C6335d.m22919d().mo22905d(f74658l, "onResume " + new Date().toLocaleString());
        }

        /* renamed from: t9 */
        public final void m80182t9(int arg0) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.opencourse.ui.OpenCourseActivity$a */
    public class ViewOnTouchListenerC20256a implements View.OnTouchListener {
        public ViewOnTouchListenerC20256a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View arg0, MotionEvent arg1) {
            if (OpenCourseActivity.this.f74639b.getVisibility() != 0) {
                return false;
            }
            if (arg1.getAction() == 1) {
                OpenCourseActivity.this.f74641d.setTextColor(OpenCourseActivity.this.getResources().getColor(C8207R.color.normal_black));
                return false;
            }
            OpenCourseActivity.this.f74641d.setTextColor(OpenCourseActivity.this.getResources().getColor(C8207R.color.white));
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.opencourse.ui.OpenCourseActivity$b */
    public class C20257b implements C20275c.c {
        public C20257b() {
        }

        @Override // com.chaoxing.mobile.opencourse.p241ui.C20275c.c
        /* renamed from: a */
        public void mo80191a(int num) {
            OpenCourseActivity.this.m80172q5(num);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.opencourse.ui.OpenCourseActivity$c */
    public class C20258c extends AnimationAnimationListenerC26094a {
        public C20258c() {
        }

        @Override // com.fanzhou.util.AnimationAnimationListenerC26094a, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            OpenCourseActivity.this.f74653p.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.opencourse.ui.OpenCourseActivity$d */
    public class C20259d extends AnimationAnimationListenerC26094a {
        public C20259d() {
        }

        @Override // com.fanzhou.util.AnimationAnimationListenerC26094a, android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            OpenCourseActivity.this.f74640c.setVisibility(0);
            OpenCourseActivity.this.f74640c.bringToFront();
        }

        @Override // com.fanzhou.util.AnimationAnimationListenerC26094a, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.opencourse.ui.OpenCourseActivity$e */
    public class C20260e extends AnimationAnimationListenerC26094a {
        public C20260e() {
        }

        @Override // com.fanzhou.util.AnimationAnimationListenerC26094a, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            OpenCourseActivity.this.f74640c.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.opencourse.ui.OpenCourseActivity$f */
    public class C20261f implements C20275c.c {
        @Override // com.chaoxing.mobile.opencourse.p241ui.C20275c.c
        /* renamed from: a */
        public void mo80191a(int num) {
            if (num == -1) {
                OpenCourseActivity.this.m80165j5(true);
                num = 0;
            }
            OpenCourseActivity.this.m80172q5(num);
        }

        public C20261f() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.opencourse.ui.OpenCourseActivity$g */
    public interface InterfaceC20262g {
        /* renamed from: r */
        void m80192r(String cataId);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.opencourse.ui.OpenCourseActivity$h */
    public class C20263h extends BaseAdapter {

        /* renamed from: a */
        public int f74671a = 0;

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return position;
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = OpenCourseActivity.this.getLayoutInflater().inflate(C8207R.layout.opencourse_popup_item, parent, false);
            }
            TextView textView = (TextView) convertView.findViewById(C8207R.id.tvItem);
            textView.setText(((NamedInfo) OpenCourseActivity.this.f74649l.get(position)).getName());
            if (position == this.f74671a) {
                textView.setSelected(true);
                textView.setTextColor(OpenCourseActivity.this.getResources().getColor(C8207R.color.white));
                return convertView;
            }
            textView.setSelected(false);
            textView.setTextColor(OpenCourseActivity.this.getResources().getColor(C8207R.color.normal_gray));
            return convertView;
        }

        public C20263h() {
        }

        /* renamed from: b */
        public void m80193b(int selectedItem) {
            this.f74671a = selectedItem;
            notifyDataSetChanged();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return OpenCourseActivity.this.f74649l.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            return OpenCourseActivity.this.f74649l.get(position);
        }
    }

    @Override // com.fanzhou.task.InterfaceC26057a
    public void onPostExecute(Object obj) {
        this.f74651n = true;
        if (this.f74657t) {
            return;
        }
        if (this.f74649l.size() > 1) {
            m80171l5();
        } else {
            C6518a.m23606k(this, "获取讲堂分类信息失败").m23623s();
        }
    }

    /* renamed from: g5 */
    private void m80163g5() {
        this.f74653p = (GridView) findViewById(C8207R.id.gvAllClass);
        C20263h c20263h = new C20263h();
        this.f74642e = c20263h;
        this.f74653p.setAdapter((ListAdapter) c20263h);
        this.f74653p.setOnItemClickListener(this);
        findViewById(C8207R.id.ivTransBlack).setOnClickListener(this);
        this.f74640c = (ImageView) findViewById(C8207R.id.ivTransBlack);
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f74638a = textView;
        textView.setText("公开课");
        ImageView imageView = (ImageView) findViewById(C8207R.id.ivSearch);
        this.f74643f = imageView;
        imageView.setOnClickListener(this);
        Button button = (Button) findViewById(C8207R.id.btnEdit);
        this.f74645h = button;
        button.setOnClickListener(this);
        View viewFindViewById = findViewById(C8207R.id.llAll);
        this.f74639b = viewFindViewById;
        viewFindViewById.setOnClickListener(this);
        this.f74641d = (TextView) findViewById(C8207R.id.tvAll);
        Button button2 = (Button) findViewById(C8207R.id.btnBack);
        this.f74644g = button2;
        button2.setText("");
        this.f74644g.setVisibility(0);
        this.f74644g.setOnClickListener(this);
        this.f74648k = (RelativeLayout) findViewById(C8207R.id.rlEdit);
        this.f74647j = (Button) findViewById(C8207R.id.btnDelete);
        m80172q5(0);
        this.f74646i = (Button) findViewById(C8207R.id.btnDone);
        this.f74647j.setOnClickListener(this);
        this.f74646i.setOnClickListener(this);
        this.f74639b.setOnTouchListener(new ViewOnTouchListenerC20256a());
    }

    /* renamed from: i5 */
    private void m80164i5(boolean b11) {
        this.f74655r = b11;
        this.f74650m.m80176B9(b11);
        this.f74645h.setVisibility(b11 ? 8 : 0);
        this.f74648k.setVisibility(b11 ? 0 : 8);
        this.f74644g.setVisibility(b11 ? 8 : 0);
        this.f74638a.setVisibility(b11 ? 8 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j5 */
    public void m80165j5(boolean b11) {
        this.f74655r = b11;
        if (!b11) {
            this.f74650m.m80178D9(b11);
        }
        this.f74648k.setVisibility(b11 ? 0 : 8);
        this.f74644g.setVisibility(b11 ? 8 : 0);
        this.f74638a.setVisibility(b11 ? 8 : 0);
    }

    /* renamed from: n5 */
    private void m80166n5(boolean show) {
        if (show) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(500);
            alphaAnimation.setAnimationListener(new C20259d());
            this.f74640c.startAnimation(alphaAnimation);
            return;
        }
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation2.setDuration(500);
        alphaAnimation2.setAnimationListener(new C20260e());
        this.f74640c.startAnimation(alphaAnimation2);
    }

    @Override // com.chaoxing.mobile.opencourse.p241ui.InterfaceC20273a
    /* renamed from: b3 */
    public void mo66653b3(int curItem) {
        this.f74656s = curItem;
        boolean z11 = curItem == 1;
        this.f74638a.setVisibility(z11 ? 8 : 0);
        this.f74639b.setVisibility(z11 ? 0 : 8);
        this.f74643f.setVisibility(z11 ? 0 : 8);
        this.f74645h.setVisibility(curItem == 2 ? 0 : 8);
        if (curItem != 3 && this.f74650m.m80187z9()) {
            m80165j5(false);
            if (curItem == 1) {
                this.f74638a.setVisibility(8);
            }
        }
        if (curItem == 3) {
            this.f74650m.m80180F9(new C20261f());
        }
    }

    /* renamed from: c5 */
    public final void m80167c5() {
        NamedInfo namedInfo = new NamedInfo();
        namedInfo.setId(-1);
        namedInfo.setName("全部");
        this.f74649l.add(namedInfo);
    }

    /* renamed from: e5 */
    public final void m80168e5() {
        C40543b c40543b = this.f74652o;
        if (c40543b != null) {
            if (!c40543b.m106460k()) {
                this.f74652o.m106455d(true);
            }
            this.f74652o.mo890t(null);
            this.f74652o = null;
        }
    }

    /* renamed from: f5 */
    public final void m80169f5() throws Resources.NotFoundException {
        if (this.f74654q) {
            this.f74654q = false;
            m80166n5(false);
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(this, C6447R.anim.cx_slide_out_top);
            animationLoadAnimation.setAnimationListener(new C20258c());
            this.f74653p.startAnimation(animationLoadAnimation);
        }
    }

    /* renamed from: l5 */
    public final void m80171l5() {
        if (this.f74654q) {
            return;
        }
        m80166n5(true);
        this.f74654q = true;
        this.f74653p.setVisibility(0);
        this.f74653p.startAnimation(AnimationUtils.loadAnimation(this, C25727R.anim.slide_in_top));
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!this.f74655r) {
            super.onBackPressed();
            return;
        }
        int i11 = this.f74656s;
        if (i11 == 2) {
            m80164i5(false);
        } else if (i11 == 3) {
            m80165j5(false);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        if (this.f74650m != null) {
            getSupportFragmentManager().beginTransaction().remove(this.f74650m).commitAllowingStateLoss();
        }
        super.onDestroy();
        C6335d.m22919d().mo22905d(f74636u, "onDestroy");
        m80168e5();
    }

    @Override // com.fanzhou.task.InterfaceC26057a
    public void onPreExecute() {
        this.f74649l.clear();
        m80167c5();
    }

    @Override // com.fanzhou.task.InterfaceC26057a
    public void onUpdateProgress(Object obj) {
        this.f74649l.add((NamedInfo) obj);
    }

    /* renamed from: q5 */
    public final void m80172q5(int num) {
        this.f74647j.setText(String.format(getResources().getString(C25727R.string.delete_num), Integer.valueOf(num)));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: h5 */
    public final void m80170h5() {
        C6335d.m22919d().mo22905d(f74636u, "loadCata " + new Date().toLocaleString());
        m80168e5();
        C40543b c40543b = new C40543b();
        this.f74652o = c40543b;
        c40543b.mo890t(this);
        this.f74652o.m106456f(new Void[0]);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 0 && resultCode == -1 && data != null) {
            this.f74650m.m80179E9(data.getStringExtra("keyWord"));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) throws Resources.NotFoundException {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnBack) {
            m80169f5();
            finish();
        } else if (id2 == C8207R.id.llAll) {
            if (this.f74651n) {
                if (this.f74649l.size() > 1) {
                    if (this.f74654q) {
                        m80169f5();
                    } else {
                        m80171l5();
                    }
                } else {
                    this.f74651n = false;
                    this.f74657t = false;
                    m80170h5();
                }
            } else {
                C6518a.m23605j(this, C8207R.string.loading_data_please_wait).m23623s();
            }
        } else if (id2 == C8207R.id.ivSearch) {
            m80169f5();
            C6335d.m22919d().mo22909i(f74636u, "btnSearch onclick");
            Intent intent = new Intent(this, (Class<?>) OpenCourseSearchActivity.class);
            intent.putExtra("channel", 5);
            startActivityForResult(intent, 0);
        } else if (id2 == C8207R.id.btnEdit) {
            if (!this.f74650m.m80181s9()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            } else {
                m80164i5(true);
                if (this.f74656s == 2) {
                    this.f74650m.m80177C9(new C20257b());
                }
            }
        } else if (id2 == C8207R.id.ivTransBlack) {
            m80169f5();
        } else if (id2 == C8207R.id.btnDone) {
            int i11 = this.f74656s;
            if (i11 == 2) {
                m80164i5(false);
            } else if (i11 == 3) {
                m80165j5(false);
            }
        } else if (id2 == C8207R.id.btnDelete) {
            int i12 = this.f74656s;
            if (i12 == 2) {
                this.f74650m.m80184v9();
            } else if (i12 == 3) {
                this.f74650m.m80185w9();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.opencourse);
        m80163g5();
        this.f74650m = OpenCourseFragment.m80174x9(getSupportFragmentManager(), C8207R.id.fragmentContainer);
        this.f74657t = true;
        m80170h5();
        C6335d.m22919d().mo22905d(f74636u, "onCreate");
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) throws Resources.NotFoundException {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        NamedInfo namedInfo = (NamedInfo) this.f74642e.getItem(position);
        this.f74641d.setText(namedInfo.getName());
        m80169f5();
        this.f74642e.m80193b(position);
        this.f74650m.m80175A9(namedInfo.getId());
        NBSActionInstrumentation.onItemClickExit();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        C6335d.m22919d().mo22905d(f74636u, "onPause");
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
        C6335d.m22919d().mo22905d(f74636u, "onResume");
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
