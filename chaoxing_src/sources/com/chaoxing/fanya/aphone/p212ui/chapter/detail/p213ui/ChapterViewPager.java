package com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.MotionEventCompat;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.StretchViewPager;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChapterViewPager extends StretchViewPager implements StretchViewPager.InterfaceC6993a {

    /* renamed from: A */
    public int f22054A;

    /* renamed from: B */
    public int f22055B;

    /* renamed from: C */
    public boolean f22056C;

    /* renamed from: D */
    public int f22057D;

    /* renamed from: E */
    public boolean f22058E;

    /* renamed from: v */
    public TextView f22059v;

    /* renamed from: w */
    public TextView f22060w;

    /* renamed from: x */
    public int f22061x;

    /* renamed from: y */
    public int f22062y;

    /* renamed from: z */
    public InterfaceC6992b f22063z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.ui.ChapterViewPager$a */
    public class C6991a implements ViewPager.OnPageChangeListener {
        public C6991a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int position) {
            ChapterViewPager chapterViewPager = ChapterViewPager.this;
            chapterViewPager.f22057D = chapterViewPager.f22054A;
            if (ChapterViewPager.this.f22063z != null) {
                ChapterViewPager.this.f22063z.mo25848H3(ChapterViewPager.this.f22057D, position);
            }
            ChapterViewPager.this.f22054A = position;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int state) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.ui.ChapterViewPager$b */
    public interface InterfaceC6992b {
        /* renamed from: C3 */
        void mo25845C3(int direction);

        /* renamed from: H3 */
        void mo25848H3(int lastPosition, int currentPage);

        /* renamed from: O2 */
        void mo25854O2(boolean nextPage);
    }

    public ChapterViewPager(@NonNull Context context) {
        this(context, null);
    }

    /* renamed from: J */
    public void m25917J() {
        this.f22057D = 0;
    }

    @Override // com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.StretchViewPager.InterfaceC6993a
    public void onRelease(int direction) {
        this.f22061x = 0;
        if (1 == direction) {
            this.f22059v.setText("滑动加载上一章节");
        } else if (16 == direction) {
            this.f22060w.setText("滑动加载下一章节");
        }
    }

    public ChapterViewPager(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.f22054A = 0;
        this.f22057D = 0;
        this.f22058E = true;
        this.f22055B = (int) C6514d.m23592a(getContext(), 20.0f);
        m25911E();
        m25912G();
    }

    /* renamed from: F */
    public final void m25914F(View view) {
        TextView textView = (TextView) view.findViewById(C8207R.id.tv_chapter_load_pre);
        this.f22059v = textView;
        textView.setVisibility(0);
    }

    /* renamed from: H */
    public final void m25915H(View view) {
        TextView textView = (TextView) view.findViewById(C8207R.id.tv_chapter_load_after);
        this.f22060w = textView;
        textView.setVisibility(0);
    }

    /* renamed from: I */
    public boolean m25916I() {
        return this.f22058E;
    }

    @Override // com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.StretchViewPager.InterfaceC6993a
    /* renamed from: d */
    public void mo25918d(int direction, int distance) {
        int i11;
        if (!this.f22058E) {
            this.f22059v.setText("滑动加载上一章节");
            this.f22060w.setText("滑动加载下一章节");
            if (this.f22056C || Math.abs(distance) <= this.f22055B) {
                return;
            }
            this.f22056C = true;
            InterfaceC6992b interfaceC6992b = this.f22063z;
            if (interfaceC6992b != null) {
                interfaceC6992b.mo25845C3(direction);
                return;
            }
            return;
        }
        if (1 == direction) {
            i11 = Math.abs(distance) <= this.f22062y ? 0 : 1;
            if (i11 != this.f22061x) {
                this.f22059v.setText(i11 != 0 ? "释放加载上一章节" : "滑动加载上一章节");
            }
            this.f22061x = i11;
            return;
        }
        if (16 == direction) {
            i11 = Math.abs(distance) <= this.f22062y ? 0 : 1;
            if (i11 != this.f22061x) {
                this.f22060w.setText(i11 != 0 ? "释放加载下一章节" : "滑动加载下一章节");
            }
            this.f22061x = i11;
        }
    }

    @Override // com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.StretchViewPager.InterfaceC6993a
    /* renamed from: e */
    public void mo25919e(int direction, int distance) {
        InterfaceC6992b interfaceC6992b;
        InterfaceC6992b interfaceC6992b2;
        if (this.f22058E) {
            if (1 == direction) {
                if (distance < this.f22062y || (interfaceC6992b2 = this.f22063z) == null) {
                    return;
                }
                interfaceC6992b2.mo25854O2(false);
                return;
            }
            if (16 != direction || distance < this.f22062y || (interfaceC6992b = this.f22063z) == null) {
                return;
            }
            interfaceC6992b.mo25854O2(true);
        }
    }

    public void setOnChapterLoadListener(InterfaceC6992b onChapterLoadListener) {
        this.f22063z = onChapterLoadListener;
    }

    public void setScroll(boolean mScroll) {
        this.f22058E = mScroll;
    }

    /* renamed from: E */
    private void m25911E() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C8207R.layout.view_chapter_load_more, (ViewGroup) null);
        View viewInflate2 = LayoutInflater.from(getContext()).inflate(C8207R.layout.view_chapter_load_more, (ViewGroup) null);
        m25942y(viewInflate, viewInflate2);
        m25914F(viewInflate);
        m25915H(viewInflate2);
    }

    /* renamed from: G */
    private void m25912G() {
        setOnStretchListener(this);
        addOnPageChangeListener(new C6991a());
    }

    public int getCurrentPage() {
        return getCurrentItem();
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
        this.f22062y = (int) C6514d.m23592a(getContext(), 76.0f);
    }

    @Override // com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.StretchViewPager, androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent ev2) {
        int actionMasked = MotionEventCompat.getActionMasked(ev2);
        if (actionMasked == 0 || actionMasked == 1 || actionMasked == 3) {
            this.f22056C = false;
        }
        return super.onTouchEvent(ev2);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int item) throws Resources.NotFoundException {
        super.setCurrentItem(item);
        this.f22054A = item;
    }

    @Override // com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.StretchViewPager
    /* renamed from: v */
    public void mo25920v() {
        super.mo25920v();
        this.f22061x = 0;
        this.f22057D = 0;
    }
}
