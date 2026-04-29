package com.chaoxing.mobile.fragment.abstractFragment;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.widget.ForbidenScrollViewPager;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public abstract class AbstractViewPagerAndRadioGroupFragment extends Fragment implements ViewPager.OnPageChangeListener, RadioGroup.OnCheckedChangeListener {

    /* renamed from: i */
    public static final String f46333i = "selectedItemPosition";

    /* renamed from: d */
    public RadioGroup f46334d;

    /* renamed from: e */
    public ForbidenScrollViewPager f46335e;

    /* renamed from: f */
    public int f46336f;

    /* renamed from: g */
    public AbstractPagerAdapter<?> f46337g;

    /* renamed from: h */
    public int f46338h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public abstract class AbstractPagerAdapter<T> extends FragmentPagerAdapter {

        /* renamed from: a */
        public List<T> f46339a;

        /* renamed from: b */
        public Fragment f46340b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment$AbstractPagerAdapter$a */
        public class RunnableC13472a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Object val$t;

            public RunnableC13472a(final Object val$t) {
                this.val$t = val$t;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                AbstractPagerAdapter.this.f46339a.add(this.val$t);
                AbstractPagerAdapter.this.notifyDataSetChanged();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment$AbstractPagerAdapter$b */
        public class RunnableC13473b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public RunnableC13473b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                AbstractPagerAdapter.this.f46339a.clear();
                AbstractPagerAdapter.this.notifyDataSetChanged();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public AbstractPagerAdapter(FragmentManager fm2) {
            super(fm2);
            this.f46339a = new ArrayList();
        }

        /* renamed from: c */
        public void mo51947c(final T t11) {
            AbstractViewPagerAndRadioGroupFragment.this.getView().post(new RunnableC13472a(t11));
        }

        /* renamed from: d */
        public void m51948d() {
            AbstractViewPagerAndRadioGroupFragment.this.getView().post(new RunnableC13473b());
        }

        /* renamed from: e */
        public Fragment m51949e() {
            return this.f46340b;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return AbstractViewPagerAndRadioGroupFragment.this.f46334d.getChildCount();
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
        public void setPrimaryItem(ViewGroup container, int position, Object object) {
            super.setPrimaryItem(container, position, object);
            this.f46340b = (Fragment) object;
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup container, int position, Object object) {
        }
    }

    /* renamed from: i9 */
    public boolean m51938i9(int checkedId) {
        return true;
    }

    /* renamed from: k9 */
    public abstract int mo51940k9();

    /* renamed from: l9 */
    public abstract int mo51941l9();

    /* renamed from: n9 */
    public abstract AbstractPagerAdapter mo51943n9(Fragment fragment);

    /* renamed from: p9 */
    public abstract int mo51945p9();

    public int getSelectedItemPosition() {
        return this.f46338h;
    }

    /* renamed from: j9 */
    public void m51939j9(int position) {
        if (this.f46334d.getChildCount() > position) {
            RadioGroup radioGroup = this.f46334d;
            radioGroup.check(radioGroup.getChildAt(position).getId());
        }
    }

    /* renamed from: m9 */
    public AbstractPagerAdapter<?> m51942m9() {
        return this.f46337g;
    }

    /* renamed from: o9 */
    public void m51944o9(int selectedItemPosition) {
        this.f46338h = selectedItemPosition;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int position) {
        this.f46338h = position;
        m51939j9(position);
    }

    /* renamed from: q9 */
    public int m51946q9(int color, boolean isChecked) {
        return color == 0 ? isChecked ? getResources().getColor(C8207R.color.normal_blue) : getResources().getColor(C8207R.color.open_course_gray) : getResources().getColor(color);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) throws Resources.NotFoundException {
        super.onActivityCreated(savedInstanceState);
        AbstractPagerAdapter<?> abstractPagerAdapterMo51943n9 = mo51943n9(this);
        this.f46337g = abstractPagerAdapterMo51943n9;
        this.f46335e.setAdapter(abstractPagerAdapterMo51943n9);
        this.f46335e.setOnPageChangeListener(this);
        if (savedInstanceState != null) {
            this.f46338h = savedInstanceState.getInt(f46333i);
        } else {
            this.f46338h = 0;
        }
        if (getArguments() != null) {
            this.f46338h = getArguments().getInt(f46333i);
        }
        m51939j9(this.f46338h);
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup group, int checkedId) throws Resources.NotFoundException {
        if (!m51938i9(checkedId)) {
            group.check(this.f46336f);
            return;
        }
        this.f46336f = checkedId;
        for (int i11 = 0; i11 < group.getChildCount(); i11++) {
            RadioButton radioButton = (RadioButton) group.getChildAt(i11);
            if (radioButton.getId() == checkedId) {
                radioButton.setChecked(true);
                radioButton.setTextColor(m51946q9(mo51940k9(), true));
                this.f46335e.setCurrentItem(i11);
            } else {
                radioButton.setChecked(false);
                radioButton.setTextColor(m51946q9(mo51945p9(), false));
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(mo51941l9(), container, false);
        RadioGroup radioGroup = (RadioGroup) viewInflate.findViewById(C8207R.id.rgContainer);
        this.f46334d = radioGroup;
        radioGroup.setOnCheckedChangeListener(this);
        this.f46335e = (ForbidenScrollViewPager) viewInflate.findViewById(C8207R.id.myContentContainer);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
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
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(f46333i, this.f46338h);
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

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int arg0) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int arg0, float arg1, int arg2) {
    }
}
