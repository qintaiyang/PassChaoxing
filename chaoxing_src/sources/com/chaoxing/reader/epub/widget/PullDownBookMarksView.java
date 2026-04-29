package com.chaoxing.reader.epub.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.chaoxing.reader.C23502R;
import com.chaoxing.reader.epub.mark.BookMarks;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PullDownBookMarksView extends LinearLayout {

    /* renamed from: q */
    public static final int f88264q = 150;

    /* renamed from: r */
    public static final float f88265r = 2.5f;

    /* renamed from: s */
    public static final int f88266s = 50;

    /* renamed from: t */
    public static final int f88267t = 0;

    /* renamed from: u */
    public static final int f88268u = 1;

    /* renamed from: v */
    public static final int f88269v = 2;

    /* renamed from: a */
    public int f88270a;

    /* renamed from: b */
    public final int f88271b;

    /* renamed from: c */
    public int f88272c;

    /* renamed from: d */
    public int f88273d;

    /* renamed from: e */
    public float f88274e;

    /* renamed from: f */
    public float f88275f;

    /* renamed from: g */
    public float f88276g;

    /* renamed from: h */
    public int f88277h;

    /* renamed from: i */
    public BookMarkHeaderView f88278i;

    /* renamed from: j */
    public String f88279j;

    /* renamed from: k */
    public String f88280k;

    /* renamed from: l */
    public BookMarks f88281l;

    /* renamed from: m */
    public boolean f88282m;

    /* renamed from: n */
    public boolean f88283n;

    /* renamed from: o */
    public boolean f88284o;

    /* renamed from: p */
    public InterfaceC23700a f88285p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.widget.PullDownBookMarksView$a */
    public interface InterfaceC23700a {
        /* renamed from: a */
        void m95741a(boolean show, String text, boolean add, boolean change, boolean showTipsView);

        /* renamed from: b */
        void m95742b(boolean add);

        void onDelete();

        /* renamed from: q1 */
        void m95743q1();
    }

    public PullDownBookMarksView(Context context) {
        this(context, null);
    }

    /* renamed from: e */
    public final void m95730e() {
        setOrientation(1);
        this.f88272c = ViewConfiguration.getTouchSlop();
        setBackgroundColor(getContext().getResources().getColor(C23502R.color.lib_reader_pull_down_bookmark_background_color));
        this.f88279j = getContext().getResources().getString(C23502R.string.lib_reader_pull_down_add_bookmark);
        this.f88280k = getContext().getResources().getString(C23502R.string.lib_reader_release_add_bookmark);
        BookMarkHeaderView bookMarkHeaderView = new BookMarkHeaderView(getContext());
        this.f88278i = bookMarkHeaderView;
        addView(bookMarkHeaderView, 0, new FrameLayout.LayoutParams(-1, -2));
        m95733h(this.f88278i);
        int measuredHeight = this.f88278i.getMeasuredHeight();
        this.f88277h = measuredHeight;
        setPadding(0, -measuredHeight, 0, 0);
    }

    /* renamed from: j */
    public void m95735j() {
        this.f88281l = null;
        this.f88273d = 0;
        this.f88282m = false;
        this.f88278i.m95661c();
    }

    /* renamed from: o */
    public void m95740o(int style) {
        if (style == 3) {
            m95736k();
        } else {
            m95737l();
        }
        this.f88278i.m95664f(style);
    }

    public PullDownBookMarksView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    private void setHeaderScroll(int scrollY) {
        this.f88278i.m95668j(this.f88282m);
        if (Math.abs(scrollY) < this.f88277h) {
            this.f88278i.m95660b();
            InterfaceC23700a interfaceC23700a = this.f88285p;
            if (interfaceC23700a != null) {
                interfaceC23700a.m95741a(false, this.f88279j, this.f88282m, false, false);
            }
        } else {
            this.f88278i.m95659a();
            if (Math.abs(scrollY) >= this.f88277h) {
                InterfaceC23700a interfaceC23700a2 = this.f88285p;
                if (interfaceC23700a2 != null) {
                    interfaceC23700a2.m95741a(true, this.f88280k, this.f88282m, true, true);
                }
            } else {
                InterfaceC23700a interfaceC23700a3 = this.f88285p;
                if (interfaceC23700a3 != null) {
                    interfaceC23700a3.m95741a(true, this.f88279j, this.f88282m, false, true);
                }
            }
        }
        if (scrollY == 0) {
            this.f88278i.m95668j(this.f88282m);
        }
        int iAbs = Math.abs(scrollY);
        int i11 = this.f88270a;
        if (iAbs >= i11) {
            scrollY = -i11;
        }
        scrollTo(0, scrollY);
    }

    /* renamed from: b */
    public void m95727b() {
        if (this.f88282m) {
            this.f88279j = getContext().getResources().getString(C23502R.string.lib_reader_pull_down_delete_bookmark);
            this.f88280k = getContext().getResources().getString(C23502R.string.lib_reader_release_delete_bookmark);
        } else {
            this.f88279j = getContext().getResources().getString(C23502R.string.lib_reader_pull_down_add_bookmark);
            this.f88280k = getContext().getResources().getString(C23502R.string.lib_reader_release_add_bookmark);
        }
    }

    /* renamed from: f */
    public boolean m95731f() {
        return this.f88284o;
    }

    /* renamed from: g */
    public void m95732g(BookMarks bookMarks) {
        this.f88281l = bookMarks;
        boolean z11 = bookMarks != null;
        this.f88282m = z11;
        this.f88278i.m95667i(z11);
    }

    public int getMode() {
        return this.f88273d;
    }

    /* renamed from: i */
    public final void m95734i() {
        int iRound = Math.round(Math.min(this.f88274e - this.f88275f, 0.0f) / 2.5f);
        m95729d(iRound);
        m95727b();
        setHeaderScroll(iRound);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        if (!this.f88284o) {
            return false;
        }
        int action = ev2.getAction() & ev2.getActionMasked();
        if (action == 3 || action == 1) {
            this.f88283n = false;
            return false;
        }
        if (action != 0 && this.f88283n) {
            return true;
        }
        if (action == 0) {
            float y11 = ev2.getY();
            this.f88274e = y11;
            this.f88275f = y11;
            this.f88276g = ev2.getX();
            this.f88283n = false;
            this.f88273d = 0;
        } else if (action == 2) {
            float y12 = ev2.getY();
            float f11 = y12 - this.f88275f;
            float fAbs = Math.abs(f11);
            float fAbs2 = Math.abs(ev2.getX() - this.f88276g);
            if (fAbs > this.f88272c && fAbs > fAbs2 && f11 >= 50.0f) {
                this.f88275f = y12;
                this.f88273d = 1;
                this.f88283n = true;
            }
        }
        return this.f88283n;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0033  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent event) {
        if (!this.f88284o) {
            return false;
        }
        if (event.getAction() == 0 && event.getEdgeFlags() != 0) {
            return false;
        }
        int action = event.getAction();
        if (action == 0) {
            float y11 = event.getY();
            this.f88274e = y11;
            this.f88275f = y11;
        } else if (action == 1) {
            if (this.f88283n) {
                this.f88283n = false;
                this.f88273d = 2;
                if (Math.abs(getScrollY()) >= this.f88277h) {
                    this.f88278i.m95666h(this.f88282m);
                }
                m95738m();
                m95728c();
            }
        } else if (action != 2) {
            if (action == 3) {
            }
        } else if (this.f88283n) {
            this.f88275f = event.getY();
            this.f88273d = 1;
            m95734i();
        }
        return true;
    }

    public void setHeaderVisible(int visible) {
        this.f88278i.setHeaderVisible(visible);
    }

    public void setOnScrollChangedListener(InterfaceC23700a onScrollChangedListener) {
        this.f88285p = onScrollChangedListener;
    }

    public void setPullDownEnabled(boolean pullDownEnabled) {
        this.f88284o = pullDownEnabled;
    }

    public PullDownBookMarksView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f88271b = 0;
        this.f88273d = 0;
        this.f88284o = true;
        m95730e();
    }

    /* renamed from: a */
    public static /* synthetic */ void m95726a(PullDownBookMarksView pullDownBookMarksView, ValueAnimator valueAnimator) {
        pullDownBookMarksView.getClass();
        pullDownBookMarksView.m95739n((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* renamed from: c */
    public final void m95728c() {
        if (Math.abs(getScrollY()) >= this.f88277h) {
            if (this.f88282m) {
                InterfaceC23700a interfaceC23700a = this.f88285p;
                if (interfaceC23700a != null) {
                    interfaceC23700a.onDelete();
                    return;
                }
                return;
            }
            InterfaceC23700a interfaceC23700a2 = this.f88285p;
            if (interfaceC23700a2 != null) {
                interfaceC23700a2.m95743q1();
            }
        }
    }

    /* renamed from: d */
    public final void m95729d(int height) {
        InterfaceC23700a interfaceC23700a;
        if (Math.abs(height) > this.f88272c * 2 && (interfaceC23700a = this.f88285p) != null) {
            interfaceC23700a.m95742b(this.f88282m);
        }
    }

    /* renamed from: h */
    public final void m95733h(View child) {
        int iMakeMeasureSpec;
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -2);
        }
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(0, 0, layoutParams.width);
        int i11 = layoutParams.height;
        if (i11 > 0) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        }
        child.measure(childMeasureSpec, iMakeMeasureSpec);
    }

    /* renamed from: k */
    public final void m95736k() {
        setBackgroundColor(getContext().getResources().getColor(C23502R.color.lib_reader_pull_down_bookmark_background_color_night));
    }

    /* renamed from: l */
    public final void m95737l() {
        setBackgroundColor(getContext().getResources().getColor(C23502R.color.lib_reader_pull_down_bookmark_background_color));
    }

    /* renamed from: m */
    public final void m95738m() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(getScrollY(), 0.0f);
        valueAnimatorOfFloat.setDuration(150L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.chaoxing.reader.epub.widget.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                PullDownBookMarksView.m95726a(this.f88365a, valueAnimator);
            }
        });
        valueAnimatorOfFloat.setRepeatCount(0);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.start();
    }

    /* renamed from: n */
    public void m95739n(int scrollY) {
        if (Math.abs(scrollY) < this.f88277h) {
            this.f88278i.m95660b();
        } else {
            this.f88278i.m95659a();
        }
        scrollTo(0, scrollY);
        if (scrollY == 0) {
            this.f88273d = 0;
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
        this.f88270a = h11 / 3;
    }
}
