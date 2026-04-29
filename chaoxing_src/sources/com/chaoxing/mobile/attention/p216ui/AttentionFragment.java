package com.chaoxing.mobile.attention.p216ui;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.core.ChildFragment;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.note.p238ui.ShareNoteListFragment;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.analytics.MobclickAgent;
import java.util.ArrayList;
import java.util.List;
import p986ue.InterfaceC40501a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttentionFragment extends ChildFragment implements View.OnClickListener, InterfaceC40501a {

    /* renamed from: h */
    public Activity f27664h;

    /* renamed from: i */
    public Button f27665i;

    /* renamed from: j */
    public Button f27666j;

    /* renamed from: k */
    public Button f27667k;

    /* renamed from: l */
    public Button f27668l;

    /* renamed from: m */
    public Button f27669m;

    /* renamed from: n */
    public ViewPager f27670n;

    /* renamed from: o */
    public AttentionFragmentPagerAdapter f27671o;

    /* renamed from: p */
    public Button[] f27672p = null;

    /* renamed from: q */
    public List<Fragment> f27673q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class AttentionFragmentPagerAdapter extends FragmentPagerAdapter {

        /* renamed from: a */
        public List<Fragment> f27674a;

        /* renamed from: b */
        public String[] f27675b;

        public AttentionFragmentPagerAdapter(FragmentManager fm2, List<Fragment> fragments) {
            super(fm2);
            this.f27674a = fragments;
            this.f27675b = AttentionFragment.this.f27664h.getResources().getStringArray(C8207R.array.attention_title);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.f27674a.size();
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter
        public Fragment getItem(int position) {
            return this.f27674a.get(position);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public CharSequence getPageTitle(int position) {
            return this.f27675b[position];
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attention.ui.AttentionFragment$a */
    public class C8484a implements ViewPager.OnPageChangeListener {
        public C8484a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int position) {
            AttentionFragment.this.m32132I9(position);
            AttentionFragment.this.m32134L9(position == 3 ? 0 : 8);
            AttentionFragment.this.m32133K9(position);
            Fragment fragment = (Fragment) AttentionFragment.this.f27673q.get(position);
            if (fragment instanceof ChildFragment) {
                ((ChildFragment) fragment).mo24540y9();
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int state) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        }
    }

    /* renamed from: I9 */
    public final void m32132I9(int position) {
        int i11 = 0;
        while (true) {
            Button[] buttonArr = this.f27672p;
            if (i11 >= buttonArr.length) {
                return;
            }
            if (i11 == position) {
                buttonArr[i11].setTextColor(Color.parseColor("#0099ff"));
            } else {
                buttonArr[i11].setTextColor(Color.parseColor("#666666"));
            }
            i11++;
        }
    }

    /* renamed from: J9 */
    private void m32131J9() throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        this.f27673q = arrayList;
        arrayList.add(SharedDataFragment.m32169v9(false));
        this.f27673q.add(GroupActionFragment.m32143s9(false));
        this.f27673q.add(new ShareNoteListFragment());
        AttentionFragmentPagerAdapter attentionFragmentPagerAdapter = new AttentionFragmentPagerAdapter(getChildFragmentManager(), this.f27673q);
        this.f27671o = attentionFragmentPagerAdapter;
        this.f27670n.setAdapter(attentionFragmentPagerAdapter);
        this.f27670n.setCurrentItem(1);
    }

    private void initView(View view) throws Resources.NotFoundException {
        this.f27665i = (Button) view.findViewById(C8207R.id.btnRight);
        this.f27666j = (Button) view.findViewById(C8207R.id.btnRight2);
        ((TextView) view.findViewById(C8207R.id.tvTitle)).setText("关注");
        Button button = (Button) view.findViewById(C8207R.id.btnTab1);
        this.f27667k = button;
        button.setTag(0);
        Button button2 = (Button) view.findViewById(C8207R.id.btnTab2);
        this.f27668l = button2;
        button2.setTag(1);
        Button button3 = (Button) view.findViewById(C8207R.id.btnTab3);
        this.f27669m = button3;
        button3.setTag(2);
        this.f27672p = new Button[]{this.f27667k, this.f27668l, this.f27669m};
        ViewPager viewPager = (ViewPager) view.findViewById(C8207R.id.fragmentPager);
        this.f27670n = viewPager;
        viewPager.setOffscreenPageLimit(3);
        this.f27670n.setOnPageChangeListener(new C8484a());
        this.f27667k.setOnClickListener(this);
        this.f27668l.setOnClickListener(this);
        this.f27669m.setOnClickListener(this);
    }

    /* renamed from: K9 */
    public final void m32133K9(int position) {
        MobclickAgent.onEvent(this.f27664h, position == 0 ? "getIntoSharedResource" : position == 1 ? "getIntoTrend" : position == 2 ? "getIntoSharedNote" : position == 3 ? "getIntoContacts" : "");
    }

    /* renamed from: L9 */
    public final void m32134L9(int visibility) {
        this.f27665i.setVisibility(visibility);
        this.f27666j.setVisibility(visibility);
    }

    @Override // p986ue.InterfaceC40501a
    /* renamed from: d9 */
    public Button mo32135d9() {
        return this.f27665i;
    }

    @Override // p986ue.InterfaceC40501a
    /* renamed from: v8 */
    public Button mo32136v8() {
        return this.f27666j;
    }

    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Fragment fragment;
        if (requestCode == 52377 && (fragment = this.f27673q.get(this.f27670n.getCurrentItem())) != null) {
            fragment.onActivityResult(requestCode, resultCode, data);
        }
    }

    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f27664h = activity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) throws Resources.NotFoundException {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f27667k || v11 == this.f27668l || v11 == this.f27669m) {
            ((Integer) v11.getTag()).getClass();
            this.f27670n.setCurrentItem(((Integer) v11.getTag()).intValue(), true);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) throws Resources.NotFoundException {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_attention, container, false);
        initView(viewInflate);
        m32131J9();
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

    @Override // com.chaoxing.core.ChildFragment
    /* renamed from: y9 */
    public void mo24540y9() {
        super.mo24540y9();
        List<Fragment> list = this.f27673q;
        if (list != null) {
            for (Fragment fragment : list) {
                if (fragment instanceof ChildFragment) {
                    ((ChildFragment) fragment).mo24540y9();
                }
            }
        }
    }
}
