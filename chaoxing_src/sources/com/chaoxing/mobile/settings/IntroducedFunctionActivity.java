package com.chaoxing.mobile.settings;

import android.R;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.res.C6447R;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.DefaultFragmentActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fragment.abstractFragment.ImageFromResFragment;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class IntroducedFunctionActivity extends DefaultFragmentActivity {

    /* renamed from: a */
    public static final String f80948a = "IntroducedFunctionActivity";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static class NewNavigationFragment extends Fragment {

        /* renamed from: e */
        public static int[] f80949e;

        /* renamed from: d */
        public ViewPager f80950d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        public static class MyImageFragment extends ImageFromResFragment {
            @Override // com.chaoxing.mobile.fragment.abstractFragment.ImageFromResFragment
            /* renamed from: i9 */
            public int mo51952i9() {
                return C8207R.layout.newhand_navigation_fragment_image;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                NBSActionInstrumentation.onClickEventExit();
            }

            @Override // com.chaoxing.mobile.fragment.abstractFragment.ImageFromResFragment, androidx.fragment.app.Fragment
            public void onViewCreated(View view, Bundle savedInstanceState) {
                super.onViewCreated(view, savedInstanceState);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public class MyPagerAdapter extends FragmentStatePagerAdapter {
            public MyPagerAdapter(FragmentManager fm2) {
                super(fm2);
            }

            @Override // androidx.fragment.app.FragmentStatePagerAdapter
            public Fragment getItem(int position) {
                return ImageFromResFragment.m51951j9(new MyImageFragment(), NewNavigationFragment.f80949e[position], "" + position);
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public int getCount() {
                return NewNavigationFragment.f80949e.length;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.settings.IntroducedFunctionActivity$NewNavigationFragment$a */
        public class ViewOnClickListenerC21924a implements View.OnClickListener {
            public ViewOnClickListenerC21924a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                NewNavigationFragment.this.getActivity().finish();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.settings.IntroducedFunctionActivity$NewNavigationFragment$b */
        public class C21925b implements ViewPager.OnPageChangeListener {

            /* renamed from: a */
            public int f80953a = 0;

            public C21925b() {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int arg0) {
                this.f80953a = arg0;
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int arg0) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int arg0, float arg1, int arg2) {
            }
        }

        /* renamed from: j9 */
        public static NewNavigationFragment m87550j9(Bundle args) {
            NewNavigationFragment newNavigationFragment = new NewNavigationFragment();
            newNavigationFragment.setArguments(args);
            return newNavigationFragment;
        }

        @Override // androidx.fragment.app.Fragment
        public void onCreate(Bundle savedInstanceState) throws Resources.NotFoundException {
            super.onCreate(savedInstanceState);
            TypedArray typedArrayObtainTypedArray = getResources().obtainTypedArray(C8207R.array.introduce_function_drawables);
            f80949e = new int[typedArrayObtainTypedArray.length()];
            for (int i11 = 0; i11 < typedArrayObtainTypedArray.length(); i11++) {
                f80949e[i11] = typedArrayObtainTypedArray.getResourceId(i11, -1);
            }
            typedArrayObtainTypedArray.recycle();
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) throws Resources.NotFoundException {
            NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
            RelativeLayout relativeLayout = (RelativeLayout) inflater.inflate(C8207R.layout.fragment_new_navigation, container, false);
            this.f80950d = (ViewPager) relativeLayout.findViewById(C8207R.id.myContentContainer);
            this.f80950d.setAdapter(new MyPagerAdapter(getChildFragmentManager()));
            this.f80950d.setOnPageChangeListener(new C21925b());
            if (getArguments() != null && getArguments().getBoolean("fromLast")) {
                this.f80950d.setCurrentItem(f80949e.length - 1);
            }
            ImageButton imageButton = new ImageButton(getActivity());
            imageButton.setBackgroundResource(R.color.transparent);
            imageButton.setOnClickListener(new ViewOnClickListenerC21924a());
            imageButton.setImageResource(C8207R.drawable.function_out_btn);
            int iM23592a = (int) C6514d.m23592a(getActivity(), 22.0f);
            imageButton.setPadding(iM23592a, iM23592a, iM23592a, iM23592a);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(10);
            layoutParams.addRule(11);
            relativeLayout.addView(imageButton, layoutParams);
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return relativeLayout;
        }

        @Override // androidx.fragment.app.Fragment
        @NBSInstrumented
        public void onHiddenChanged(boolean z11) {
            super.onHiddenChanged(z11);
            FragmentTrackHelper.trackOnHiddenChanged(this, z11);
        }

        @Override // androidx.fragment.app.Fragment
        @NBSInstrumented
        public void onPause() {
            super.onPause();
            FragmentTrackHelper.trackFragmentPause(this);
        }

        @Override // androidx.fragment.app.Fragment
        public void onResume() {
            NBSFragmentSession.fragmentResumeBegin(this);
            super.onResume();
            NBSFragmentSession.fragmentResumeEnd(this);
        }

        @Override // androidx.fragment.app.Fragment
        public void onStart() {
            NBSFragmentSession.fragmentStartBegin(this);
            super.onStart();
            NBSFragmentSession.fragmentStartEnd(this);
        }

        @Override // androidx.fragment.app.Fragment
        @NBSInstrumented
        public void onViewCreated(View view, Bundle bundle) {
            super.onViewCreated(view, bundle);
            FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
        }

        @Override // androidx.fragment.app.Fragment
        @NBSInstrumented
        public void setUserVisibleHint(boolean z11) {
            super.setUserVisibleHint(z11);
            FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(C6447R.anim.cx_empty, C8207R.anim.slide_out_left);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_newhand_navigation);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("newHelper");
        if (fragmentFindFragmentByTag == null) {
            supportFragmentManager.beginTransaction().add(C8207R.id.fragmentContainer, NewNavigationFragment.m87550j9(getIntent().getExtras()), "newHelper").commit();
            C6335d.m22919d().mo22909i(f80948a, "add fragment");
        } else {
            supportFragmentManager.beginTransaction().replace(C8207R.id.fragmentContainer, fragmentFindFragmentByTag, "newHelper").commit();
            C6335d.m22919d().mo22909i(f80948a, "replace fragment");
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
