package com.chaoxing.reader.pdz.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.reader.C23502R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.p434rd.animation.type.C29916b;
import java.util.ArrayList;
import java.util.Collections;
import pl.droidsonroids.gif.C39099k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BookSlidingTabLayout extends HorizontalScrollView implements ViewPager.OnPageChangeListener {

    /* renamed from: U */
    public static final int f89383U = 0;

    /* renamed from: V */
    public static final int f89384V = 1;

    /* renamed from: W */
    public static final int f89385W = 2;

    /* renamed from: a0 */
    public static final int f89386a0 = 0;

    /* renamed from: b0 */
    public static final int f89387b0 = 1;

    /* renamed from: c0 */
    public static final int f89388c0 = 2;

    /* renamed from: A */
    public int f89389A;

    /* renamed from: B */
    public boolean f89390B;

    /* renamed from: C */
    public int f89391C;

    /* renamed from: D */
    public float f89392D;

    /* renamed from: E */
    public int f89393E;

    /* renamed from: F */
    public int f89394F;

    /* renamed from: G */
    public float f89395G;

    /* renamed from: H */
    public float f89396H;

    /* renamed from: I */
    public float f89397I;

    /* renamed from: J */
    public int f89398J;

    /* renamed from: K */
    public int f89399K;

    /* renamed from: L */
    public int f89400L;

    /* renamed from: M */
    public boolean f89401M;

    /* renamed from: N */
    public int f89402N;

    /* renamed from: O */
    public int f89403O;

    /* renamed from: P */
    public boolean f89404P;

    /* renamed from: Q */
    public float f89405Q;

    /* renamed from: R */
    public Paint f89406R;

    /* renamed from: S */
    public SparseArray<Boolean> f89407S;

    /* renamed from: T */
    public InterfaceC23855c f89408T;

    /* renamed from: a */
    public Context f89409a;

    /* renamed from: b */
    public ViewPager f89410b;

    /* renamed from: c */
    public ArrayList<String> f89411c;

    /* renamed from: d */
    public LinearLayout f89412d;

    /* renamed from: e */
    public int f89413e;

    /* renamed from: f */
    public float f89414f;

    /* renamed from: g */
    public int f89415g;

    /* renamed from: h */
    public Rect f89416h;

    /* renamed from: i */
    public Rect f89417i;

    /* renamed from: j */
    public GradientDrawable f89418j;

    /* renamed from: k */
    public Paint f89419k;

    /* renamed from: l */
    public Paint f89420l;

    /* renamed from: m */
    public Paint f89421m;

    /* renamed from: n */
    public Path f89422n;

    /* renamed from: o */
    public int f89423o;

    /* renamed from: p */
    public float f89424p;

    /* renamed from: q */
    public boolean f89425q;

    /* renamed from: r */
    public float f89426r;

    /* renamed from: s */
    public int f89427s;

    /* renamed from: t */
    public float f89428t;

    /* renamed from: u */
    public float f89429u;

    /* renamed from: v */
    public float f89430v;

    /* renamed from: w */
    public float f89431w;

    /* renamed from: x */
    public float f89432x;

    /* renamed from: y */
    public float f89433y;

    /* renamed from: z */
    public float f89434z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.pdz.widget.BookSlidingTabLayout$a */
    public class ViewOnClickListenerC23853a implements View.OnClickListener {
        public ViewOnClickListenerC23853a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws Resources.NotFoundException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int iIndexOfChild = BookSlidingTabLayout.this.f89412d.indexOfChild(v11);
            if (iIndexOfChild != -1) {
                if (BookSlidingTabLayout.this.f89410b.getCurrentItem() != iIndexOfChild) {
                    if (BookSlidingTabLayout.this.f89404P) {
                        BookSlidingTabLayout.this.f89410b.setCurrentItem(iIndexOfChild, false);
                    } else {
                        BookSlidingTabLayout.this.f89410b.setCurrentItem(iIndexOfChild);
                    }
                    if (BookSlidingTabLayout.this.f89408T != null) {
                        BookSlidingTabLayout.this.f89408T.m96728a(iIndexOfChild);
                    }
                } else if (BookSlidingTabLayout.this.f89408T != null) {
                    BookSlidingTabLayout.this.f89408T.m96729b(iIndexOfChild);
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.widget.BookSlidingTabLayout$b */
    public class C23854b extends FragmentPagerAdapter {

        /* renamed from: a */
        public ArrayList<Fragment> f89436a;

        /* renamed from: b */
        public String[] f89437b;

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(Object object) {
            return -2;
        }

        public C23854b(FragmentManager fm2, ArrayList<Fragment> fragments, String[] titles) {
            super(fm2);
            new ArrayList();
            this.f89436a = fragments;
            this.f89437b = titles;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.f89436a.size();
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter
        public Fragment getItem(int position) {
            return this.f89436a.get(position);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public CharSequence getPageTitle(int position) {
            return this.f89437b[position];
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup container, int position, Object object) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.widget.BookSlidingTabLayout$c */
    public interface InterfaceC23855c {
        /* renamed from: a */
        void m96728a(int position);

        /* renamed from: b */
        void m96729b(int position);
    }

    public BookSlidingTabLayout(Context context) {
        this(context, null, 0);
    }

    /* renamed from: s */
    public final void m96726s(int position) {
        int i11 = 0;
        while (i11 < this.f89415g) {
            View childAt = this.f89412d.getChildAt(i11);
            boolean z11 = i11 == position;
            TextView textView = (TextView) childAt.findViewById(C23502R.id.tv_tab_title);
            if (textView != null) {
                textView.setTextColor(z11 ? this.f89398J : this.f89399K);
                if (this.f89400L == 1) {
                    textView.getPaint().setFakeBoldText(z11);
                }
            }
            i11++;
        }
    }

    /* renamed from: t */
    public final void m96727t() {
        int i11 = 0;
        while (i11 < this.f89415g) {
            TextView textView = (TextView) this.f89412d.getChildAt(i11).findViewById(C23502R.id.tv_tab_title);
            if (textView != null) {
                textView.setTextColor(i11 == this.f89413e ? this.f89398J : this.f89399K);
                textView.setTextSize(0, this.f89397I);
                float f11 = this.f89424p;
                textView.setPadding((int) f11, 0, (int) f11, 0);
                if (this.f89401M) {
                    textView.setText(textView.getText().toString().toUpperCase());
                }
                int i12 = this.f89400L;
                if (i12 == 2) {
                    textView.getPaint().setFakeBoldText(true);
                } else if (i12 == 0) {
                    textView.getPaint().setFakeBoldText(false);
                }
            }
            i11++;
        }
    }

    public BookSlidingTabLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: e */
    public void m96712e(String title) {
        View viewInflate = View.inflate(this.f89409a, C23502R.layout.lib_reader_pdz_view_book_menu_tab, null);
        ArrayList<String> arrayList = this.f89411c;
        if (arrayList != null) {
            arrayList.add(title);
        }
        ArrayList<String> arrayList2 = this.f89411c;
        m96713f(this.f89415g, (arrayList2 == null ? this.f89410b.getAdapter().getPageTitle(this.f89415g) : arrayList2.get(this.f89415g)).toString(), viewInflate);
        ArrayList<String> arrayList3 = this.f89411c;
        this.f89415g = arrayList3 == null ? this.f89410b.getAdapter().getCount() : arrayList3.size();
        m96727t();
    }

    /* renamed from: f */
    public final void m96713f(final int position, String title, View tabView) {
        TextView textView = (TextView) tabView.findViewById(C23502R.id.tv_tab_title);
        if (textView != null && title != null) {
            textView.setText(title);
        }
        tabView.setOnClickListener(new ViewOnClickListenerC23853a());
        LinearLayout.LayoutParams layoutParams = this.f89425q ? new LinearLayout.LayoutParams(0, -1, 1.0f) : new LinearLayout.LayoutParams(-2, -1);
        if (this.f89426r > 0.0f) {
            layoutParams = new LinearLayout.LayoutParams((int) this.f89426r, -1);
        }
        this.f89412d.addView(tabView, position, layoutParams);
    }

    /* renamed from: g */
    public final void m96714g() {
        View childAt = this.f89412d.getChildAt(this.f89413e);
        float left = childAt.getLeft();
        float right = childAt.getRight();
        if (this.f89423o == 0 && this.f89390B) {
            TextView textView = (TextView) childAt.findViewById(C23502R.id.tv_tab_title);
            this.f89406R.setTextSize(this.f89397I);
            this.f89405Q = ((right - left) - this.f89406R.measureText(textView.getText().toString())) / 2.0f;
        }
        int i11 = this.f89413e;
        if (i11 < this.f89415g - 1) {
            View childAt2 = this.f89412d.getChildAt(i11 + 1);
            float left2 = childAt2.getLeft();
            float right2 = childAt2.getRight();
            float f11 = this.f89414f;
            left += (left2 - left) * f11;
            right += f11 * (right2 - right);
            if (this.f89423o == 0 && this.f89390B) {
                TextView textView2 = (TextView) childAt2.findViewById(C23502R.id.tv_tab_title);
                this.f89406R.setTextSize(this.f89397I);
                float fMeasureText = ((right2 - left2) - this.f89406R.measureText(textView2.getText().toString())) / 2.0f;
                float f12 = this.f89405Q;
                this.f89405Q = f12 + (this.f89414f * (fMeasureText - f12));
            }
        }
        Rect rect = this.f89416h;
        int i12 = (int) left;
        rect.left = i12;
        int i13 = (int) right;
        rect.right = i13;
        if (this.f89423o == 0 && this.f89390B) {
            float f13 = this.f89405Q;
            rect.left = (int) ((left + f13) - 1.0f);
            rect.right = (int) ((right - f13) - 1.0f);
        }
        Rect rect2 = this.f89417i;
        rect2.left = i12;
        rect2.right = i13;
        if (this.f89429u < 0.0f) {
            return;
        }
        float left3 = childAt.getLeft() + ((childAt.getWidth() - this.f89429u) / 2.0f);
        if (this.f89413e < this.f89415g - 1) {
            left3 += this.f89414f * ((childAt.getWidth() / 2) + (this.f89412d.getChildAt(r2 + 1).getWidth() / 2));
        }
        Rect rect3 = this.f89416h;
        int i14 = (int) left3;
        rect3.left = i14;
        rect3.right = (int) (i14 + this.f89429u);
    }

    public int getCurrentTab() {
        return this.f89413e;
    }

    public int getDividerColor() {
        return this.f89394F;
    }

    public float getDividerPadding() {
        return this.f89396H;
    }

    public float getDividerWidth() {
        return this.f89395G;
    }

    public int getIndicatorColor() {
        return this.f89427s;
    }

    public float getIndicatorCornerRadius() {
        return this.f89430v;
    }

    public float getIndicatorHeight() {
        return this.f89428t;
    }

    public float getIndicatorMarginBottom() {
        return this.f89434z;
    }

    public float getIndicatorMarginLeft() {
        return this.f89431w;
    }

    public float getIndicatorMarginRight() {
        return this.f89433y;
    }

    public float getIndicatorMarginTop() {
        return this.f89432x;
    }

    public int getIndicatorStyle() {
        return this.f89423o;
    }

    public float getIndicatorWidth() {
        return this.f89429u;
    }

    public int getTabCount() {
        return this.f89415g;
    }

    public float getTabPadding() {
        return this.f89424p;
    }

    public float getTabWidth() {
        return this.f89426r;
    }

    public int getTextBold() {
        return this.f89400L;
    }

    public int getTextSelectColor() {
        return this.f89398J;
    }

    public int getTextUnselectColor() {
        return this.f89399K;
    }

    public float getTextsize() {
        return this.f89397I;
    }

    public int getUnderlineColor() {
        return this.f89391C;
    }

    public float getUnderlineHeight() {
        return this.f89392D;
    }

    /* renamed from: h */
    public int m96715h(float dp2) {
        return (int) ((dp2 * this.f89409a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: i */
    public TextView m96716i(int tab) {
        return (TextView) this.f89412d.getChildAt(tab).findViewById(C23502R.id.tv_tab_title);
    }

    /* renamed from: j */
    public boolean m96717j() {
        return this.f89425q;
    }

    /* renamed from: k */
    public boolean m96718k() {
        return this.f89401M;
    }

    /* renamed from: l */
    public final void m96719l(Context context, AttributeSet attrs) {
        float f11;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C23502R.styleable.lib_reader_SlideTabLayout);
        int i11 = typedArrayObtainStyledAttributes.getInt(C23502R.styleable.lib_reader_SlideTabLayout_lib_reader_tl_indicator_style, 0);
        this.f89423o = i11;
        this.f89427s = typedArrayObtainStyledAttributes.getColor(C23502R.styleable.lib_reader_SlideTabLayout_lib_reader_tl_indicator_color, Color.parseColor(i11 == 2 ? "#4B6A87" : C29916b.f113391i));
        int i12 = C23502R.styleable.lib_reader_SlideTabLayout_lib_reader_tl_indicator_height;
        int i13 = this.f89423o;
        if (i13 == 1) {
            f11 = 4.0f;
        } else {
            f11 = i13 == 2 ? -1 : 2;
        }
        this.f89428t = typedArrayObtainStyledAttributes.getDimension(i12, m96715h(f11));
        this.f89429u = typedArrayObtainStyledAttributes.getDimension(C23502R.styleable.lib_reader_SlideTabLayout_lib_reader_tl_indicator_width, m96715h(this.f89423o == 1 ? 10.0f : -1.0f));
        this.f89430v = typedArrayObtainStyledAttributes.getDimension(C23502R.styleable.lib_reader_SlideTabLayout_lib_reader_tl_indicator_corner_radius, m96715h(this.f89423o == 2 ? -1.0f : 0.0f));
        this.f89431w = typedArrayObtainStyledAttributes.getDimension(C23502R.styleable.lib_reader_SlideTabLayout_lib_reader_tl_indicator_margin_left, m96715h(0.0f));
        this.f89432x = typedArrayObtainStyledAttributes.getDimension(C23502R.styleable.lib_reader_SlideTabLayout_lib_reader_tl_indicator_margin_top, m96715h(this.f89423o == 2 ? 7.0f : 0.0f));
        this.f89433y = typedArrayObtainStyledAttributes.getDimension(C23502R.styleable.lib_reader_SlideTabLayout_lib_reader_tl_indicator_margin_right, m96715h(0.0f));
        this.f89434z = typedArrayObtainStyledAttributes.getDimension(C23502R.styleable.lib_reader_SlideTabLayout_lib_reader_tl_indicator_margin_bottom, m96715h(this.f89423o != 2 ? 0.0f : 7.0f));
        this.f89389A = typedArrayObtainStyledAttributes.getInt(C23502R.styleable.lib_reader_SlideTabLayout_lib_reader_tl_indicator_gravity, 80);
        this.f89390B = typedArrayObtainStyledAttributes.getBoolean(C23502R.styleable.f87303xdbe579b0, false);
        this.f89391C = typedArrayObtainStyledAttributes.getColor(C23502R.styleable.lib_reader_SlideTabLayout_lib_reader_tl_underline_color, Color.parseColor(C29916b.f113391i));
        this.f89392D = typedArrayObtainStyledAttributes.getDimension(C23502R.styleable.lib_reader_SlideTabLayout_lib_reader_tl_underline_height, m96715h(0.0f));
        this.f89393E = typedArrayObtainStyledAttributes.getInt(C23502R.styleable.lib_reader_SlideTabLayout_lib_reader_tl_underline_gravity, 80);
        this.f89394F = typedArrayObtainStyledAttributes.getColor(C23502R.styleable.lib_reader_SlideTabLayout_lib_reader_tl_divider_color, Color.parseColor(C29916b.f113391i));
        this.f89395G = typedArrayObtainStyledAttributes.getDimension(C23502R.styleable.lib_reader_SlideTabLayout_lib_reader_tl_divider_width, m96715h(0.0f));
        this.f89396H = typedArrayObtainStyledAttributes.getDimension(C23502R.styleable.lib_reader_SlideTabLayout_lib_reader_tl_divider_padding, m96715h(0.0f));
        this.f89397I = typedArrayObtainStyledAttributes.getDimension(C23502R.styleable.lib_reader_SlideTabLayout_lib_reader_tl_textsize, m96725r(14.0f));
        this.f89398J = typedArrayObtainStyledAttributes.getColor(C23502R.styleable.lib_reader_SlideTabLayout_lib_reader_tl_textSelectColor, Color.parseColor(C29916b.f113391i));
        this.f89399K = typedArrayObtainStyledAttributes.getColor(C23502R.styleable.lib_reader_SlideTabLayout_lib_reader_tl_textUnselectColor, Color.parseColor("#AAffffff"));
        this.f89400L = typedArrayObtainStyledAttributes.getInt(C23502R.styleable.lib_reader_SlideTabLayout_lib_reader_tl_textBold, 0);
        this.f89401M = typedArrayObtainStyledAttributes.getBoolean(C23502R.styleable.lib_reader_SlideTabLayout_lib_reader_tl_textAllCaps, false);
        this.f89425q = typedArrayObtainStyledAttributes.getBoolean(C23502R.styleable.lib_reader_SlideTabLayout_lib_reader_tl_tab_space_equal, false);
        float dimension = typedArrayObtainStyledAttributes.getDimension(C23502R.styleable.lib_reader_SlideTabLayout_lib_reader_tl_tab_width, m96715h(-1.0f));
        this.f89426r = dimension;
        this.f89424p = typedArrayObtainStyledAttributes.getDimension(C23502R.styleable.lib_reader_SlideTabLayout_lib_reader_tl_tab_padding, (this.f89425q || dimension > 0.0f) ? m96715h(0.0f) : m96715h(20.0f));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: m */
    public final void m96720m() {
        if (this.f89415g <= 0) {
            return;
        }
        int width = (int) (this.f89414f * this.f89412d.getChildAt(this.f89413e).getWidth());
        int left = this.f89412d.getChildAt(this.f89413e).getLeft() + width;
        if (this.f89413e > 0 || width > 0) {
            int width2 = left - ((getWidth() / 2) - getPaddingLeft());
            m96714g();
            Rect rect = this.f89417i;
            left = width2 + ((rect.right - rect.left) / 2);
        }
        if (left != this.f89402N) {
            this.f89402N = left;
            scrollTo(left, 0);
        }
    }

    /* renamed from: n */
    public void m96721n(int currentTab, boolean smoothScroll) throws Resources.NotFoundException {
        this.f89413e = currentTab;
        this.f89410b.setCurrentItem(currentTab, smoothScroll);
    }

    public void notifyDataSetChanged() {
        this.f89412d.removeAllViews();
        ArrayList<String> arrayList = this.f89411c;
        this.f89415g = arrayList == null ? this.f89410b.getAdapter().getCount() : arrayList.size();
        for (int i11 = 0; i11 < this.f89415g; i11++) {
            View viewInflate = View.inflate(this.f89409a, C23502R.layout.lib_reader_pdz_view_book_menu_tab, null);
            ArrayList<String> arrayList2 = this.f89411c;
            m96713f(i11, (arrayList2 == null ? this.f89410b.getAdapter().getPageTitle(i11) : arrayList2.get(i11)).toString(), viewInflate);
        }
        m96727t();
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        this.f89413e = position;
        this.f89414f = positionOffset;
        m96720m();
        invalidate();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public void onRestoreInstanceState(Parcelable state) {
        if (state instanceof Bundle) {
            Bundle bundle = (Bundle) state;
            this.f89413e = bundle.getInt("mCurrentTab");
            state = bundle.getParcelable("instanceState");
            if (this.f89413e != 0 && this.f89412d.getChildCount() > 0) {
                m96726s(this.f89413e);
                m96720m();
            }
        }
        super.onRestoreInstanceState(state);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("mCurrentTab", this.f89413e);
        return bundle;
    }

    /* renamed from: p */
    public void m96723p(ViewPager vp2, String[] titles) {
        if (vp2 == null || vp2.getAdapter() == null) {
            throw new IllegalStateException("ViewPager or ViewPager adapter can not be NULL !");
        }
        if (titles == null || titles.length == 0) {
            throw new IllegalStateException("Titles can not be EMPTY !");
        }
        if (titles.length != vp2.getAdapter().getCount()) {
            throw new IllegalStateException("Titles length must be the same as the page count !");
        }
        this.f89410b = vp2;
        ArrayList<String> arrayList = new ArrayList<>();
        this.f89411c = arrayList;
        Collections.addAll(arrayList, titles);
        this.f89410b.removeOnPageChangeListener(this);
        this.f89410b.addOnPageChangeListener(this);
        notifyDataSetChanged();
    }

    /* renamed from: q */
    public void m96724q(ViewPager vp2, String[] titles, FragmentActivity fa2, ArrayList<Fragment> fragments) throws Resources.NotFoundException {
        if (vp2 == null) {
            throw new IllegalStateException("ViewPager can not be NULL !");
        }
        if (titles == null || titles.length == 0) {
            throw new IllegalStateException("Titles can not be EMPTY !");
        }
        this.f89410b = vp2;
        vp2.setAdapter(new C23854b(fa2.getSupportFragmentManager(), fragments, titles));
        this.f89410b.removeOnPageChangeListener(this);
        this.f89410b.addOnPageChangeListener(this);
        notifyDataSetChanged();
    }

    /* renamed from: r */
    public int m96725r(float sp2) {
        return (int) ((sp2 * this.f89409a.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    public void setCurrentTab(int currentTab) throws Resources.NotFoundException {
        this.f89413e = currentTab;
        this.f89410b.setCurrentItem(currentTab);
    }

    public void setDividerColor(int dividerColor) {
        this.f89394F = dividerColor;
        invalidate();
    }

    public void setIndicatorColor(int indicatorColor) {
        this.f89427s = indicatorColor;
        invalidate();
    }

    public void setIndicatorGravity(int indicatorGravity) {
        this.f89389A = indicatorGravity;
        invalidate();
    }

    public void setIndicatorStyle(int indicatorStyle) {
        this.f89423o = indicatorStyle;
        invalidate();
    }

    public void setIndicatorWidthEqualTitle(boolean indicatorWidthEqualTitle) {
        this.f89390B = indicatorWidthEqualTitle;
        invalidate();
    }

    public void setOnTabSelectListener(InterfaceC23855c listener) {
        this.f89408T = listener;
    }

    public void setSnapOnTabClick(boolean snapOnTabClick) {
        this.f89404P = snapOnTabClick;
    }

    public void setTabSpaceEqual(boolean tabSpaceEqual) {
        this.f89425q = tabSpaceEqual;
        m96727t();
    }

    public void setTextAllCaps(boolean textAllCaps) {
        this.f89401M = textAllCaps;
        m96727t();
    }

    public void setTextBold(int textBold) {
        this.f89400L = textBold;
        m96727t();
    }

    public void setTextSelectColor(int textSelectColor) {
        this.f89398J = textSelectColor;
        m96727t();
    }

    public void setTextUnselectColor(int textUnselectColor) {
        this.f89399K = textUnselectColor;
        m96727t();
    }

    public void setUnderlineColor(int underlineColor) {
        this.f89391C = underlineColor;
        invalidate();
    }

    public void setUnderlineGravity(int underlineGravity) {
        this.f89393E = underlineGravity;
        invalidate();
    }

    public void setViewPager(ViewPager vp2) {
        if (vp2 == null || vp2.getAdapter() == null) {
            throw new IllegalStateException("ViewPager or ViewPager adapter can not be NULL !");
        }
        this.f89410b = vp2;
        vp2.removeOnPageChangeListener(this);
        this.f89410b.addOnPageChangeListener(this);
        notifyDataSetChanged();
    }

    public BookSlidingTabLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f89416h = new Rect();
        this.f89417i = new Rect();
        this.f89418j = new GradientDrawable();
        this.f89419k = new Paint(1);
        this.f89420l = new Paint(1);
        this.f89421m = new Paint(1);
        this.f89422n = new Path();
        this.f89423o = 0;
        this.f89406R = new Paint(1);
        this.f89407S = new SparseArray<>();
        setFillViewport(true);
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        this.f89409a = context;
        LinearLayout linearLayout = new LinearLayout(context);
        this.f89412d = linearLayout;
        addView(linearLayout);
        m96719l(context, attrs);
        String attributeValue = attrs.getAttributeValue(C39099k.f142190a, "layout_height");
        if (attributeValue.equals("-1") || attributeValue.equals("-2")) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, new int[]{R.attr.layout_height});
        this.f89403O = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -2);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: o */
    public void m96722o(float indicatorMarginLeft, float indicatorMarginTop, float indicatorMarginRight, float indicatorMarginBottom) {
        this.f89431w = m96715h(indicatorMarginLeft);
        this.f89432x = m96715h(indicatorMarginTop);
        this.f89433y = m96715h(indicatorMarginRight);
        this.f89434z = m96715h(indicatorMarginBottom);
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!isInEditMode() && this.f89415g > 0) {
            int height = getHeight();
            int paddingLeft = getPaddingLeft();
            float f11 = this.f89395G;
            if (f11 > 0.0f) {
                this.f89420l.setStrokeWidth(f11);
                this.f89420l.setColor(this.f89394F);
                for (int i11 = 0; i11 < this.f89415g - 1; i11++) {
                    View childAt = this.f89412d.getChildAt(i11);
                    canvas.drawLine(childAt.getRight() + paddingLeft, this.f89396H, childAt.getRight() + paddingLeft, height - this.f89396H, this.f89420l);
                }
            }
            if (this.f89392D > 0.0f) {
                this.f89419k.setColor(this.f89391C);
                if (this.f89393E == 80) {
                    float f12 = height;
                    canvas.drawRect(paddingLeft, f12 - this.f89392D, this.f89412d.getWidth() + paddingLeft, f12, this.f89419k);
                } else {
                    canvas.drawRect(paddingLeft, 0.0f, this.f89412d.getWidth() + paddingLeft, this.f89392D, this.f89419k);
                }
            }
            m96714g();
            int i12 = this.f89423o;
            if (i12 == 1) {
                if (this.f89428t > 0.0f) {
                    this.f89421m.setColor(this.f89427s);
                    this.f89422n.reset();
                    float f13 = height;
                    this.f89422n.moveTo(this.f89416h.left + paddingLeft, f13);
                    Path path = this.f89422n;
                    Rect rect = this.f89416h;
                    path.lineTo((rect.left / 2) + paddingLeft + (rect.right / 2), f13 - this.f89428t);
                    this.f89422n.lineTo(paddingLeft + this.f89416h.right, f13);
                    this.f89422n.close();
                    canvas.drawPath(this.f89422n, this.f89421m);
                    return;
                }
                return;
            }
            if (i12 == 2) {
                if (this.f89428t < 0.0f) {
                    this.f89428t = (height - this.f89432x) - this.f89434z;
                }
                float f14 = this.f89428t;
                if (f14 > 0.0f) {
                    float f15 = this.f89430v;
                    if (f15 < 0.0f || f15 > f14 / 2.0f) {
                        this.f89430v = f14 / 2.0f;
                    }
                    this.f89418j.setColor(this.f89427s);
                    GradientDrawable gradientDrawable = this.f89418j;
                    int i13 = ((int) this.f89431w) + paddingLeft + this.f89416h.left;
                    float f16 = this.f89432x;
                    gradientDrawable.setBounds(i13, (int) f16, (int) ((paddingLeft + r3.right) - this.f89433y), (int) (f16 + this.f89428t));
                    this.f89418j.setCornerRadius(this.f89430v);
                    this.f89418j.draw(canvas);
                    return;
                }
                return;
            }
            if (this.f89428t > 0.0f) {
                this.f89418j.setColor(this.f89427s);
                if (this.f89389A == 80) {
                    GradientDrawable gradientDrawable2 = this.f89418j;
                    int i14 = ((int) this.f89431w) + paddingLeft;
                    Rect rect2 = this.f89416h;
                    int i15 = i14 + rect2.left;
                    int i16 = height - ((int) this.f89428t);
                    float f17 = this.f89434z;
                    gradientDrawable2.setBounds(i15, i16 - ((int) f17), (paddingLeft + rect2.right) - ((int) this.f89433y), height - ((int) f17));
                } else {
                    GradientDrawable gradientDrawable3 = this.f89418j;
                    int i17 = ((int) this.f89431w) + paddingLeft;
                    Rect rect3 = this.f89416h;
                    int i18 = i17 + rect3.left;
                    float f18 = this.f89432x;
                    gradientDrawable3.setBounds(i18, (int) f18, (paddingLeft + rect3.right) - ((int) this.f89433y), ((int) this.f89428t) + ((int) f18));
                }
                this.f89418j.setCornerRadius(this.f89430v);
                this.f89418j.draw(canvas);
            }
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int position) {
        m96726s(position);
    }

    public void setDividerPadding(float dividerPadding) {
        this.f89396H = m96715h(dividerPadding);
        invalidate();
    }

    public void setDividerWidth(float dividerWidth) {
        this.f89395G = m96715h(dividerWidth);
        invalidate();
    }

    public void setIndicatorCornerRadius(float indicatorCornerRadius) {
        this.f89430v = m96715h(indicatorCornerRadius);
        invalidate();
    }

    public void setIndicatorHeight(float indicatorHeight) {
        this.f89428t = m96715h(indicatorHeight);
        invalidate();
    }

    public void setIndicatorWidth(float indicatorWidth) {
        this.f89429u = m96715h(indicatorWidth);
        invalidate();
    }

    public void setTabPadding(float tabPadding) {
        this.f89424p = m96715h(tabPadding);
        m96727t();
    }

    public void setTabWidth(float tabWidth) {
        this.f89426r = m96715h(tabWidth);
        m96727t();
    }

    public void setTextsize(float textsize) {
        this.f89397I = m96725r(textsize);
        m96727t();
    }

    public void setUnderlineHeight(float underlineHeight) {
        this.f89392D = m96715h(underlineHeight);
        invalidate();
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int state) {
    }
}
