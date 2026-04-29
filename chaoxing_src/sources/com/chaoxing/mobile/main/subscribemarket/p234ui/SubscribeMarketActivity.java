package com.chaoxing.mobile.main.subscribemarket.p234ui;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.core.DefaultFragmentActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.widget.ForbidenScrollViewPager;
import com.chaoxing.mobile.widget.GeneralSelectBar;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public abstract class SubscribeMarketActivity extends DefaultFragmentActivity implements View.OnClickListener, ViewPager.OnPageChangeListener, RadioGroup.OnCheckedChangeListener {

    /* renamed from: a */
    public TextView f60593a;

    /* renamed from: b */
    public Button f60594b;

    /* renamed from: c */
    public ForbidenScrollViewPager f60595c;

    /* renamed from: d */
    public RadioGroup f60596d;

    /* renamed from: e */
    public AbstractPagerAdapter<?> f60597e;

    /* renamed from: f */
    public GeneralSelectBar f60598f;

    /* renamed from: g */
    public int f60599g = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public abstract class AbstractPagerAdapter<T> extends FragmentPagerAdapter {

        /* renamed from: a */
        public List<T> f60600a;

        /* renamed from: b */
        public Fragment f60601b;

        /* renamed from: c */
        public boolean f60602c;

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return 1;
        }

        public AbstractPagerAdapter(FragmentManager fm2) {
            super(fm2);
            this.f60600a = new ArrayList();
            this.f60602c = false;
        }

        /* renamed from: c */
        public Fragment m65919c() {
            return this.f60601b;
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
        public void setPrimaryItem(ViewGroup container, int position, Object object) {
            super.setPrimaryItem(container, position, object);
            this.f60601b = (Fragment) object;
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup container, int position, Object object) {
        }
    }

    /* renamed from: T4 */
    public abstract AbstractPagerAdapter<?> mo65865T4(FragmentManager fm2);

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup group, int checkedId) throws Resources.NotFoundException {
        for (int i11 = 0; i11 < group.getChildCount(); i11++) {
            RadioButton radioButton = (RadioButton) group.getChildAt(i11);
            if (radioButton.getId() == checkedId) {
                radioButton.setChecked(true);
                radioButton.setTextColor(getResources().getColor(C8207R.color.white));
                this.f60595c.setCurrentItem(i11);
            } else {
                radioButton.setChecked(false);
                radioButton.setTextColor(getResources().getColor(C8207R.color.normal_blue));
            }
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int position) {
        m65918U4(position, 0.0f);
        m65917Q4(position);
        this.f60599g = position;
    }

    /* renamed from: Q4 */
    public void m65917Q4(int position) {
        if (this.f60596d.getChildCount() > position) {
            RadioGroup radioGroup = this.f60596d;
            radioGroup.check(radioGroup.getChildAt(position).getId());
        }
    }

    /* renamed from: U4 */
    public void m65918U4(int position, float positionOffset) {
        this.f60598f.m93757b(position, positionOffset, 0.0f);
    }

    public void injectViews() {
        this.f60593a = (TextView) findViewById(C8207R.id.tvTitle);
        this.f60594b = (Button) findViewById(C8207R.id.btnBack);
        this.f60595c = (ForbidenScrollViewPager) findViewById(C8207R.id.vpContainer);
        this.f60598f = (GeneralSelectBar) findViewById(C8207R.id.selectBar);
        this.f60596d = (RadioGroup) findViewById(C8207R.id.rgContainer);
        findViewById(C8207R.id.btnDone).setVisibility(8);
        AbstractPagerAdapter<?> abstractPagerAdapterMo65865T4 = mo65865T4(getSupportFragmentManager());
        this.f60597e = abstractPagerAdapterMo65865T4;
        this.f60595c.setAdapter(abstractPagerAdapterMo65865T4);
        this.f60594b.setVisibility(0);
        this.f60594b.setOnClickListener(this);
        this.f60595c.setOnPageChangeListener(this);
        this.f60596d.setOnCheckedChangeListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f60594b) {
            super.onBackPressed();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_subscribe_market);
        injectViews();
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int position, float positionOffsex, int pixOffset) {
        m65918U4(position, positionOffsex);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int arg0) {
    }
}
