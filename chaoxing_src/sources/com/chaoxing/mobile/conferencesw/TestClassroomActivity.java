package com.chaoxing.mobile.conferencesw;

import android.R;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TestClassroomActivity extends BaseActivity {

    /* renamed from: n */
    public static final int f37987n = 300;

    /* renamed from: a */
    public AppBarLayout f37988a;

    /* renamed from: b */
    public Toolbar f37989b;

    /* renamed from: c */
    public TabLayout f37990c;

    /* renamed from: d */
    public View f37991d;

    /* renamed from: e */
    public ViewPager2 f37992e;

    /* renamed from: f */
    public TabLayout f37993f;

    /* renamed from: g */
    public final ValueAnimator f37994g = new ValueAnimator();

    /* renamed from: h */
    public final ValueAnimator f37995h = new ValueAnimator();

    /* renamed from: i */
    public final Map<Integer, Integer> f37996i = new HashMap();

    /* renamed from: j */
    public final Map<Integer, Integer> f37997j = new HashMap();

    /* renamed from: k */
    public final Map<Integer, Integer> f37998k = new HashMap();

    /* renamed from: l */
    public final Map<Integer, Integer> f37999l = new HashMap();

    /* renamed from: m */
    public final View.OnClickListener f38000m = new ViewOnClickListenerC11212e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.TestClassroomActivity$a */
    public class ViewOnApplyWindowInsetsListenerC11208a implements View.OnApplyWindowInsetsListener {

        /* renamed from: a */
        public final /* synthetic */ AppBarLayout f38001a;

        /* renamed from: b */
        public final /* synthetic */ int f38002b;

        /* renamed from: c */
        public final /* synthetic */ int f38003c;

        /* renamed from: d */
        public final /* synthetic */ int f38004d;

        /* renamed from: e */
        public final /* synthetic */ View f38005e;

        /* renamed from: f */
        public final /* synthetic */ int f38006f;

        /* renamed from: g */
        public final /* synthetic */ int f38007g;

        /* renamed from: h */
        public final /* synthetic */ int f38008h;

        public ViewOnApplyWindowInsetsListenerC11208a(final AppBarLayout val$appBarLayout, final int val$paddingAppBarStart, final int val$paddingAppBarTop, final int val$paddingAppBarEnd, final View val$bottomNavigationView, final int val$paddingBottomNavigationStart, final int val$paddingBottomNavigationEnd, final int val$paddingBottomNavigationBottom) {
            this.f38001a = val$appBarLayout;
            this.f38002b = val$paddingAppBarStart;
            this.f38003c = val$paddingAppBarTop;
            this.f38004d = val$paddingAppBarEnd;
            this.f38005e = val$bottomNavigationView;
            this.f38006f = val$paddingBottomNavigationStart;
            this.f38007g = val$paddingBottomNavigationEnd;
            this.f38008h = val$paddingBottomNavigationBottom;
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        @NonNull
        public WindowInsets onApplyWindowInsets(@NonNull View v11, @NonNull WindowInsets insets) {
            Rect rectM42943i5 = TestClassroomActivity.this.m42943i5(insets);
            AppBarLayout appBarLayout = this.f38001a;
            appBarLayout.setPadding(this.f38002b + rectM42943i5.left, this.f38003c + rectM42943i5.top, this.f38004d + rectM42943i5.right, appBarLayout.getPaddingBottom());
            View view = this.f38005e;
            view.setPadding(this.f38006f + rectM42943i5.left, view.getPaddingTop(), this.f38007g + rectM42943i5.right, this.f38008h + rectM42943i5.bottom);
            return insets;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.TestClassroomActivity$b */
    public class ViewOnClickListenerC11209b implements View.OnClickListener {
        public ViewOnClickListenerC11209b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TestClassroomActivity.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.TestClassroomActivity$c */
    public class C11210c extends ViewPager2.OnPageChangeCallback {
        public C11210c() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrollStateChanged(int state) {
            super.onPageScrollStateChanged(state);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            super.onPageScrolled(position, positionOffset, positionOffsetPixels);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageSelected(int position) {
            super.onPageSelected(position);
            if (position != 0) {
                TestClassroomActivity.this.m42940s5();
                TestClassroomActivity.this.m42941t5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.TestClassroomActivity$d */
    public class C11211d implements TabLayoutMediator.TabConfigurationStrategy {
        public C11211d() {
        }

        @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
        public void onConfigureTab(@NonNull TabLayout.Tab tab, int position) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.TestClassroomActivity$e */
    public class ViewOnClickListenerC11212e implements View.OnClickListener {
        public ViewOnClickListenerC11212e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            v11.getId();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.TestClassroomActivity$f */
    public class C11213f implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        public final /* synthetic */ float f38014a;

        public C11213f(final float val$tY) {
            this.f38014a = val$tY;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator animation) {
            float fFloatValue = ((Float) animation.getAnimatedValue()).floatValue();
            float f11 = -fFloatValue;
            TestClassroomActivity.this.f37988a.setTranslationY(f11);
            TestClassroomActivity.this.f37991d.setTranslationY(f11);
            if (fFloatValue == this.f38014a) {
                TestClassroomActivity.this.f37988a.setVisibility(4);
                TestClassroomActivity.this.m42939q5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.TestClassroomActivity$g */
    public class C11214g implements ValueAnimator.AnimatorUpdateListener {
        public C11214g() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator animation) {
            float fFloatValue = ((Float) animation.getAnimatedValue()).floatValue();
            float f11 = -fFloatValue;
            TestClassroomActivity.this.f37988a.setTranslationY(f11);
            TestClassroomActivity.this.f37991d.setTranslationY(f11);
            if (fFloatValue == 0.0f) {
                TestClassroomActivity.this.m42942v5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.TestClassroomActivity$h */
    public class C11215h implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        public final /* synthetic */ float f38017a;

        public C11215h(final float val$tY) {
            this.f38017a = val$tY;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator animation) {
            float fFloatValue = ((Float) animation.getAnimatedValue()).floatValue();
            TestClassroomActivity.this.f37990c.setTranslationY(fFloatValue);
            if (fFloatValue == this.f38017a) {
                TestClassroomActivity.this.f37990c.setVisibility(4);
                TestClassroomActivity.this.m42944n5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.TestClassroomActivity$i */
    public class C11216i implements ValueAnimator.AnimatorUpdateListener {
        public C11216i() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator animation) {
            float fFloatValue = ((Float) animation.getAnimatedValue()).floatValue();
            TestClassroomActivity.this.f37990c.setTranslationY(fFloatValue);
            if (fFloatValue == 0.0f) {
                TestClassroomActivity.this.m42945u5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.TestClassroomActivity$j */
    public class C11217j extends FragmentStateAdapter {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.conferencesw.TestClassroomActivity$j$a */
        public class a implements InterfaceC11218k {
            public a() {
            }

            @Override // com.chaoxing.mobile.conferencesw.TestClassroomActivity.InterfaceC11218k
            /* renamed from: a */
            public void mo42947a() {
                TestClassroomActivity.this.m42946w5();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return 3;
        }

        public C11217j(@NonNull FragmentActivity fragmentActivity) {
            super(fragmentActivity);
        }

        @Override // androidx.viewpager2.adapter.FragmentStateAdapter
        @NonNull
        public Fragment createFragment(int position) {
            if (position != 0) {
                return TestFaceFragment.m42948j9();
            }
            TestBlackboardFragment testBlackboardFragmentM42923k9 = TestBlackboardFragment.m42923k9();
            testBlackboardFragmentM42923k9.m42925l9(new a());
            return testBlackboardFragmentM42923k9;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.TestClassroomActivity$k */
    public interface InterfaceC11218k {
        /* renamed from: a */
        void mo42947a();
    }

    /* renamed from: i5 */
    public final Rect m42943i5(WindowInsets insets) {
        int i11 = getResources().getConfiguration().orientation;
        int systemWindowInsetLeft = insets.getSystemWindowInsetLeft();
        int systemWindowInsetTop = insets.getSystemWindowInsetTop();
        int systemWindowInsetRight = insets.getSystemWindowInsetRight();
        int systemWindowInsetBottom = insets.getSystemWindowInsetBottom();
        Integer numValueOf = this.f37996i.get(Integer.valueOf(i11));
        if (numValueOf == null) {
            numValueOf = numValueOf;
        }
        if (systemWindowInsetLeft > numValueOf.intValue()) {
            numValueOf = Integer.valueOf(systemWindowInsetLeft);
            this.f37996i.put(Integer.valueOf(i11), numValueOf);
        }
        int iIntValue = numValueOf.intValue();
        Integer numValueOf2 = this.f37997j.get(Integer.valueOf(i11));
        if (numValueOf2 == null) {
            numValueOf2 = numValueOf;
        }
        if (systemWindowInsetTop > numValueOf2.intValue()) {
            numValueOf2 = Integer.valueOf(systemWindowInsetTop);
            this.f37997j.put(Integer.valueOf(i11), numValueOf2);
        }
        int iIntValue2 = numValueOf2.intValue();
        Integer numValueOf3 = this.f37998k.get(Integer.valueOf(i11));
        if (numValueOf3 == null) {
            numValueOf3 = numValueOf;
        }
        if (systemWindowInsetRight > numValueOf3.intValue()) {
            numValueOf3 = Integer.valueOf(systemWindowInsetRight);
            this.f37998k.put(Integer.valueOf(i11), numValueOf3);
        }
        int iIntValue3 = numValueOf3.intValue();
        Integer num = this.f37999l.get(Integer.valueOf(i11));
        numValueOf = num != null ? num : 0;
        if (systemWindowInsetBottom > numValueOf.intValue()) {
            numValueOf = Integer.valueOf(systemWindowInsetBottom);
            this.f37999l.put(Integer.valueOf(i11), numValueOf);
        }
        return new Rect(iIntValue, iIntValue2, iIntValue3, numValueOf.intValue());
    }

    /* renamed from: j5 */
    private void m42937j5() {
        if (this.f37988a.getVisibility() == 0 || this.f37994g.isRunning()) {
            if (this.f37994g.isRunning()) {
                this.f37994g.cancel();
            }
            float fAbs = Math.abs(this.f37988a.getHeight() + this.f37988a.getTranslationY());
            this.f37994g.removeAllUpdateListeners();
            this.f37994g.setFloatValues(0.0f, fAbs);
            this.f37994g.setDuration((long) ((this.f37988a.getHeight() / 300.0f) * fAbs)).addUpdateListener(new C11213f(fAbs));
            this.f37994g.start();
        }
    }

    /* renamed from: l5 */
    private void m42938l5() {
        if (this.f37990c.getVisibility() == 0 || this.f37995h.isRunning()) {
            if (this.f37995h.isRunning()) {
                this.f37995h.cancel();
            }
            float fAbs = Math.abs(this.f37990c.getHeight() - this.f37990c.getTranslationY());
            this.f37995h.removeAllUpdateListeners();
            this.f37995h.setFloatValues(0.0f, fAbs);
            this.f37995h.setDuration((long) ((this.f37990c.getHeight() / 300.0f) * fAbs)).addUpdateListener(new C11215h(fAbs));
            this.f37995h.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s5 */
    public void m42940s5() {
        if (this.f37988a.getVisibility() != 0 || this.f37994g.isRunning()) {
            if (this.f37994g.isRunning()) {
                this.f37994g.cancel();
            }
            this.f37988a.setVisibility(0);
            float fAbs = Math.abs(this.f37988a.getTranslationY());
            this.f37994g.removeAllUpdateListeners();
            this.f37994g.setFloatValues(fAbs, 0.0f);
            this.f37994g.setDuration((long) ((this.f37988a.getHeight() / 300.0f) * fAbs)).addUpdateListener(new C11214g());
            this.f37994g.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t5 */
    public void m42941t5() {
        if (this.f37990c.getVisibility() != 0 || this.f37995h.isRunning()) {
            if (this.f37995h.isRunning()) {
                this.f37995h.cancel();
            }
            this.f37990c.setVisibility(0);
            float fAbs = Math.abs(this.f37990c.getTranslationY());
            this.f37995h.removeAllUpdateListeners();
            this.f37995h.setFloatValues(fAbs, 0.0f);
            this.f37995h.setDuration((long) ((this.f37990c.getHeight() / 300.0f) * fAbs)).addUpdateListener(new C11216i());
            this.f37995h.start();
        }
    }

    public void initView() {
        this.f37988a = (AppBarLayout) findViewById(C8207R.id.appBarLayout);
        Toolbar toolbar = (Toolbar) findViewById(C8207R.id.toolbar);
        this.f37989b = toolbar;
        toolbar.setNavigationOnClickListener(new ViewOnClickListenerC11209b());
        TabLayout tabLayout = (TabLayout) findViewById(C8207R.id.bottomNavigationView);
        this.f37990c = tabLayout;
        tabLayout.setSelectedTabIndicator(R.color.transparent);
        this.f37991d = findViewById(C8207R.id.followedAppBarLayout);
        ViewPager2 viewPager2 = (ViewPager2) findViewById(C8207R.id.viewPager);
        this.f37992e = viewPager2;
        viewPager2.registerOnPageChangeCallback(new C11210c());
        this.f37992e.setAdapter(new C11217j(this));
        TabLayout tabLayout2 = (TabLayout) findViewById(C8207R.id.pagerIndicator);
        this.f37993f = tabLayout2;
        new TabLayoutMediator(tabLayout2, this.f37992e, new C11211d()).attach();
    }

    /* renamed from: w5 */
    public final void m42946w5() {
        if (this.f37994g.isRunning() || this.f37995h.isRunning()) {
            return;
        }
        if (this.f37988a.getVisibility() == 0) {
            m42937j5();
        } else {
            m42940s5();
        }
        if (this.f37990c.getVisibility() == 0) {
            m42938l5();
        } else {
            m42941t5();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q5 */
    public void m42939q5() {
        WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView()).hide(WindowInsetsCompat.Type.statusBars());
    }

    private void setSystemUI() {
        Window window = getWindow();
        if (Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            window.setAttributes(attributes);
        }
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        WindowCompat.setDecorFitsSystemWindows(window, false);
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        insetsController.setAppearanceLightStatusBars(false);
        insetsController.setAppearanceLightNavigationBars(false);
        AppBarLayout appBarLayout = (AppBarLayout) findViewById(C8207R.id.appBarLayout);
        View viewFindViewById = findViewById(C8207R.id.bottomNavigationView);
        int paddingTop = appBarLayout.getPaddingTop();
        int paddingStart = appBarLayout.getPaddingStart();
        int paddingEnd = appBarLayout.getPaddingEnd();
        int paddingBottom = viewFindViewById.getPaddingBottom();
        window.getDecorView().setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC11208a(appBarLayout, paddingStart, paddingTop, paddingEnd, viewFindViewById, viewFindViewById.getPaddingStart(), viewFindViewById.getPaddingEnd(), paddingBottom));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v5 */
    public void m42942v5() {
        WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView()).show(WindowInsetsCompat.Type.statusBars());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: n5 */
    public final void m42944n5() {
        WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView()).hide(WindowInsetsCompat.Type.navigationBars());
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_test_classroom);
        setSystemUI();
        initView();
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

    /* renamed from: u5 */
    public final void m42945u5() {
        WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView()).show(WindowInsetsCompat.Type.navigationBars());
    }

    @Override // com.chaoxing.library.app.BaseActivity
    public void setStatusBarColor() {
    }
}
