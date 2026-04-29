package com.chaoxing.mobile.personalinfo.dynamic;

import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.personalinfo.dynamic.NoteListFragment;
import com.chaoxing.mobile.personalinfo.dynamic.SubjectListFragment;
import com.chaoxing.mobile.study.home.mainpage2.video.ZhiVideoListFragment;
import com.chaoxing.mobile.study.home.mainpage2.video.bean.ZhiVideoListParams;
import com.chaoxing.mobile.study.home.mainpage2.widget.MainPageTabLayout;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import p1125yk.C41643a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DynamicFragment extends BaseFragment {

    /* renamed from: k */
    public static final String f74895k = "params";

    /* renamed from: e */
    public MainPageTabLayout f74896e;

    /* renamed from: f */
    public ViewPager f74897f;

    /* renamed from: g */
    public C20304b f74898g;

    /* renamed from: h */
    public List<C41643a> f74899h = new ArrayList();

    /* renamed from: i */
    public DynamicViewModel f74900i;

    /* renamed from: j */
    public int f74901j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Params implements Parcelable {
        public static final Parcelable.Creator<Params> CREATOR = new C20302a();
        public String puid;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.DynamicFragment$Params$a */
        public class C20302a implements Parcelable.Creator<Params> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Params createFromParcel(Parcel in2) {
                return new Params(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Params[] newArray(int size) {
                return new Params[size];
            }
        }

        private Params() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Params(Parcel in2) {
            this.puid = in2.readString();
        }

        public static Params create(String puid) {
            Params params = new Params();
            params.puid = puid;
            return params;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.puid);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.DynamicFragment$a */
    public class C20303a implements Observer<TabDataCounter> {
        public C20303a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TabDataCounter dataCounter) {
            DynamicFragment.this.m80403o9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.DynamicFragment$b */
    public class C20304b extends FragmentPagerAdapter {
        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(@NonNull Object object) {
            for (int i11 = 0; i11 < DynamicFragment.this.f74899h.size(); i11++) {
                if (((C41643a) DynamicFragment.this.f74899h.get(i11)).m168631a() == object) {
                    return i11;
                }
            }
            return -2;
        }

        public C20304b(FragmentManager fm2) {
            super(fm2);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return DynamicFragment.this.f74899h.size();
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter
        public Fragment getItem(int position) {
            return ((C41643a) DynamicFragment.this.f74899h.get(position)).m168631a();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @Nullable
        public CharSequence getPageTitle(int position) {
            return ((C41643a) DynamicFragment.this.f74899h.get(position)).m168632b();
        }
    }

    /* renamed from: p9 */
    public static DynamicFragment m80399p9(Params params) {
        DynamicFragment dynamicFragment = new DynamicFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("params", params);
        dynamicFragment.setArguments(bundle);
        return dynamicFragment;
    }

    /* renamed from: l9 */
    public final void m80400l9() {
        NoteListFragment noteListFragmentM80443z9 = NoteListFragment.m80443z9(NoteListFragment.Params.create(this.f74900i.m80416g().puid));
        noteListFragmentM80443z9.m80445B9(this.f74901j);
        this.f74899h.add(0, new C41643a(this.f74900i.m80413d(), noteListFragmentM80443z9));
        this.f74898g.notifyDataSetChanged();
        this.f74896e.m90294f();
    }

    /* renamed from: m9 */
    public final void m80401m9() {
        C41643a c41643a = new C41643a(this.f74900i.m80414e(), SubjectListFragment.m80482q9(SubjectListFragment.Params.create(this.f74900i.m80416g().puid)));
        int size = this.f74899h.size();
        int i11 = 1;
        if (size > 1) {
            i11 = 2;
        } else if (size <= 0) {
            i11 = 0;
        }
        this.f74899h.add(i11, c41643a);
        this.f74898g.notifyDataSetChanged();
        this.f74896e.m90294f();
    }

    /* renamed from: n9 */
    public final void m80402n9() {
        C41643a c41643a = new C41643a(this.f74900i.m80415f(), ZhiVideoListFragment.m89816E9(ZhiVideoListParams.create4PersonInfo(this.f74900i.m80416g().puid)));
        List<C41643a> list = this.f74899h;
        list.add(list.size() > 0 ? 1 : 0, c41643a);
        this.f74898g.notifyDataSetChanged();
        this.f74896e.m90294f();
    }

    /* renamed from: o9 */
    public final void m80403o9() {
        int subjectCount;
        int zhiVideoCount;
        TabDataCounter value = this.f74900i.m80412c().getValue();
        if (value != null) {
            zhiVideoCount = value.getZhiVideoCount();
            subjectCount = value.getSubjectCount();
        } else {
            subjectCount = -1;
            zhiVideoCount = -1;
        }
        if (zhiVideoCount == -1 || subjectCount == -1) {
            return;
        }
        if (zhiVideoCount > 0) {
            m80402n9();
        }
        if (subjectCount > 0) {
            m80401m9();
        }
    }

    /* renamed from: q9 */
    public final void m80404q9() {
        this.f74900i.m80412c().observe(getViewLifecycleOwner(), new C20303a());
    }

    /* renamed from: r9 */
    public void m80405r9(int height) {
        this.f74901j = height;
        if (this.f74898g != null) {
            for (int i11 = 0; i11 < this.f74898g.getCount(); i11++) {
                Fragment item = this.f74898g.getItem(i11);
                if (item instanceof NoteListFragment) {
                    ((NoteListFragment) item).m80445B9(height);
                }
            }
        }
    }

    /* renamed from: s9 */
    public void m80406s9() {
        ViewPager viewPager = this.f74897f;
        if (viewPager != null) {
            Fragment item = this.f74898g.getItem(viewPager.getCurrentItem());
            if (item instanceof NoteListFragment) {
                ((NoteListFragment) item).m80447D9();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        Params params;
        super.onActivityCreated(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            params = (Params) arguments.getParcelable("params");
        } else {
            params = null;
        }
        DynamicViewModel dynamicViewModel = (DynamicViewModel) new ViewModelProvider(this).get(DynamicViewModel.class);
        this.f74900i = dynamicViewModel;
        dynamicViewModel.m80417h(params);
        m80400l9();
        m80404q9();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_personal_dynamic_tab, container, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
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

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        super.onViewCreated(view, savedInstanceState);
        this.f74896e = (MainPageTabLayout) view.findViewById(C8207R.id.tab_layout);
        this.f74897f = (ViewPager) view.findViewById(C8207R.id.dynamic_pager);
        C20304b c20304b = new C20304b(getChildFragmentManager());
        this.f74898g = c20304b;
        this.f74897f.setAdapter(c20304b);
        this.f74896e.setupWithViewPager(this.f74897f);
        this.f74896e.setVisibility(8);
    }
}
