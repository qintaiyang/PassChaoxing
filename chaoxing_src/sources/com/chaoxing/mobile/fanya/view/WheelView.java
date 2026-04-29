package com.chaoxing.mobile.fanya.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.chaoxing.android.log.C6335d;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class WheelView extends ScrollView {

    /* renamed from: A */
    public static final int f45501A = 1;

    /* renamed from: B */
    public static final int f45502B = 0;

    /* renamed from: C */
    public static final int f45503C = 1;

    /* renamed from: r */
    public static final String f45504r = "WheelView";

    /* renamed from: s */
    public static final int f45505s = 44;

    /* renamed from: t */
    public static final int f45506t = 34;

    /* renamed from: u */
    public static final int f45507u = 24;

    /* renamed from: v */
    public static final int f45508v = 14;

    /* renamed from: w */
    public static final String f45509w = "#0099FF";

    /* renamed from: x */
    public static final String f45510x = "#808080";

    /* renamed from: y */
    public static final String f45511y = "#b3b3b3";

    /* renamed from: z */
    public static final String f45512z = "#cccccc";

    /* renamed from: a */
    public HashMap<Integer, Integer> f45513a;

    /* renamed from: b */
    public HashMap<Integer, String> f45514b;

    /* renamed from: c */
    public Context f45515c;

    /* renamed from: d */
    public LinearLayout f45516d;

    /* renamed from: e */
    public List<String> f45517e;

    /* renamed from: f */
    public int f45518f;

    /* renamed from: g */
    public int f45519g;

    /* renamed from: h */
    public int f45520h;

    /* renamed from: i */
    public int f45521i;

    /* renamed from: j */
    public Runnable f45522j;

    /* renamed from: k */
    public int f45523k;

    /* renamed from: l */
    public int f45524l;

    /* renamed from: m */
    public int[] f45525m;

    /* renamed from: n */
    public int f45526n;

    /* renamed from: o */
    public Paint f45527o;

    /* renamed from: p */
    public int f45528p;

    /* renamed from: q */
    public C13267c f45529q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.view.WheelView$a */
    public class RunnableC13265a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.fanya.view.WheelView$a$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ int val$divided;
            final /* synthetic */ int val$remainder;

            public a(final int val$remainder, final int val$divided) {
                this.val$remainder = val$remainder;
                this.val$divided = val$divided;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                WheelView wheelView = WheelView.this;
                wheelView.smoothScrollTo(0, (wheelView.f45521i - this.val$remainder) + wheelView.f45524l);
                WheelView wheelView2 = WheelView.this;
                wheelView2.f45520h = this.val$divided + wheelView2.f45518f + 1;
                wheelView2.m50999h();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.fanya.view.WheelView$a$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ int val$divided;
            final /* synthetic */ int val$remainder;

            public b(final int val$remainder, final int val$divided) {
                this.val$remainder = val$remainder;
                this.val$divided = val$divided;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                WheelView wheelView = WheelView.this;
                wheelView.smoothScrollTo(0, wheelView.f45521i - this.val$remainder);
                WheelView wheelView2 = WheelView.this;
                wheelView2.f45520h = this.val$divided + wheelView2.f45518f;
                wheelView2.m50999h();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC13265a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            int scrollY = WheelView.this.getScrollY();
            WheelView wheelView = WheelView.this;
            int i11 = wheelView.f45521i;
            if (i11 - scrollY == 0) {
                int i12 = wheelView.f45524l;
                int i13 = i11 % i12;
                int i14 = i11 / i12;
                if (i13 == 0) {
                    wheelView.f45520h = i14 + wheelView.f45518f;
                    wheelView.m50999h();
                } else if (i13 > i12 / 2) {
                    wheelView.post(new a(i13, i14));
                } else {
                    wheelView.post(new b(i13, i14));
                }
            } else {
                wheelView.f45521i = wheelView.getScrollY();
                WheelView wheelView2 = WheelView.this;
                wheelView2.postDelayed(wheelView2.f45522j, wheelView2.f45523k);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.view.WheelView$b */
    public class RunnableC13266b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$p;

        public RunnableC13266b(final int val$p) {
            this.val$p = val$p;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            WheelView wheelView = WheelView.this;
            wheelView.smoothScrollTo(0, this.val$p * wheelView.f45524l);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public WheelView(Context context) {
        super(context);
        this.f45513a = new HashMap() { // from class: com.chaoxing.mobile.fanya.view.WheelView.1
            {
                put(0, 44);
                put(1, 34);
                put(2, 24);
                put(3, 14);
            }
        };
        this.f45514b = new HashMap() { // from class: com.chaoxing.mobile.fanya.view.WheelView.2
            {
                put(0, WheelView.f45509w);
                put(1, WheelView.f45510x);
                put(2, WheelView.f45511y);
                put(3, WheelView.f45512z);
            }
        };
        this.f45518f = 1;
        this.f45520h = 1;
        this.f45523k = 50;
        this.f45524l = 0;
        this.f45526n = -1;
        m50996e(context);
    }

    /* renamed from: d */
    public final int m50995d(View view) {
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE));
        return view.getMeasuredHeight();
    }

    private List<String> getItems() {
        return this.f45517e;
    }

    /* renamed from: b */
    public final TextView m50993b(String item) {
        TextView textView = new TextView(this.f45515c);
        textView.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        textView.setSingleLine(true);
        textView.setTextSize(2, 20.0f);
        textView.setText(item);
        textView.setGravity(17);
        int iM50994c = m50994c(3.0f);
        textView.setPadding(iM50994c, iM50994c, iM50994c, iM50994c);
        if (this.f45524l == 0) {
            this.f45524l = m50995d(textView);
            C6335d.m22919d().mo22905d(f45504r, "itemHeight: " + this.f45524l);
            this.f45516d.setLayoutParams(new FrameLayout.LayoutParams(-1, this.f45524l * this.f45519g));
            setLayoutParams(new RelativeLayout.LayoutParams(((RelativeLayout.LayoutParams) getLayoutParams()).width, this.f45524l * this.f45519g));
        }
        return textView;
    }

    /* renamed from: c */
    public final int m50994c(float dpValue) {
        return (int) ((dpValue * this.f45515c.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: e */
    public final void m50996e(Context context) {
        this.f45515c = context;
        C6335d.m22919d().mo22905d(f45504r, "parent: " + getParent());
        setVerticalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.f45516d = linearLayout;
        linearLayout.setOrientation(1);
        addView(this.f45516d);
        this.f45522j = new RunnableC13265a();
    }

    /* renamed from: f */
    public final void m50997f() {
        this.f45519g = (this.f45518f * 2) + 1;
        Iterator<String> it = this.f45517e.iterator();
        while (it.hasNext()) {
            this.f45516d.addView(m50993b(it.next()));
        }
        m51000i(0);
    }

    @Override // android.widget.ScrollView
    public void fling(int velocityY) {
        super.fling(velocityY / 3);
    }

    /* renamed from: g */
    public final int[] m50998g() {
        if (this.f45525m == null) {
            this.f45525m = new int[]{i * i, i * (i + 1)};
            int i11 = this.f45524l;
            int i12 = this.f45518f;
        }
        return this.f45525m;
    }

    public int getOffset() {
        return this.f45518f;
    }

    public C13267c getOnWheelViewListener() {
        return this.f45529q;
    }

    public int getSeletedIndex() {
        return this.f45520h - this.f45518f;
    }

    public String getSeletedItem() {
        return this.f45517e.get(this.f45520h);
    }

    /* renamed from: h */
    public final void m50999h() {
        C13267c c13267c = this.f45529q;
        if (c13267c != null) {
            int i11 = this.f45520h;
            c13267c.m51002a(i11, this.f45517e.get(i11));
        }
    }

    /* renamed from: i */
    public final void m51000i(int y11) {
        int i11 = this.f45524l;
        int i12 = this.f45518f;
        int i13 = (y11 / i11) + i12;
        int i14 = y11 % i11;
        int i15 = y11 / i11;
        if (i14 == 0) {
            i13 = i15 + i12;
        } else if (i14 > i11 / 2) {
            i13 = i15 + i12 + 1;
        }
        int childCount = this.f45516d.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            TextView textView = (TextView) this.f45516d.getChildAt(i16);
            if (textView == null) {
                return;
            }
            if (i13 == i16) {
                textView.setTextColor(Color.parseColor(f45509w));
                textView.setTextSize(2, 25.0f);
            } else {
                textView.setTextColor(Color.parseColor(f45510x));
                textView.setTextSize(2, 20.0f);
            }
        }
    }

    public void setItems(List<String> list) {
        if (this.f45517e == null) {
            this.f45517e = new ArrayList();
        }
        this.f45517e.clear();
        this.f45517e.addAll(list);
        for (int i11 = 0; i11 < this.f45518f; i11++) {
            this.f45517e.add(0, "");
            this.f45517e.add("");
        }
        m50997f();
    }

    public void setOffset(int offset) {
        this.f45518f = offset;
    }

    public void setOnWheelViewListener(C13267c onWheelViewListener) {
        this.f45529q = onWheelViewListener;
    }

    public void setSeletion(int position) {
        this.f45520h = this.f45518f + position;
        post(new RunnableC13266b(position));
    }

    /* renamed from: j */
    public void m51001j() {
        this.f45521i = getScrollY();
        postDelayed(this.f45522j, this.f45523k);
    }

    @Override // android.view.View
    public void onScrollChanged(int l11, int t11, int oldl, int oldt) {
        super.onScrollChanged(l11, t11, oldl, oldt);
        m51000i(t11);
        if (t11 > oldt) {
            this.f45526n = 1;
        } else {
            this.f45526n = 0;
        }
    }

    @Override // android.widget.ScrollView, android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
        C6335d.m22919d().mo22905d(f45504r, "w: " + w11 + ", h: " + h11 + ", oldw: " + oldw + ", oldh: " + oldh);
        this.f45528p = w11;
        setBackgroundDrawable(null);
    }

    @Override // android.widget.ScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent ev2) {
        if (ev2.getAction() == 1) {
            m51001j();
        }
        return super.onTouchEvent(ev2);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable background) {
        super.setBackgroundDrawable(background);
    }

    public WheelView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f45513a = new HashMap() { // from class: com.chaoxing.mobile.fanya.view.WheelView.1
            {
                put(0, 44);
                put(1, 34);
                put(2, 24);
                put(3, 14);
            }
        };
        this.f45514b = new HashMap() { // from class: com.chaoxing.mobile.fanya.view.WheelView.2
            {
                put(0, WheelView.f45509w);
                put(1, WheelView.f45510x);
                put(2, WheelView.f45511y);
                put(3, WheelView.f45512z);
            }
        };
        this.f45518f = 1;
        this.f45520h = 1;
        this.f45523k = 50;
        this.f45524l = 0;
        this.f45526n = -1;
        m50996e(context);
    }

    public WheelView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f45513a = new HashMap() { // from class: com.chaoxing.mobile.fanya.view.WheelView.1
            {
                put(0, 44);
                put(1, 34);
                put(2, 24);
                put(3, 14);
            }
        };
        this.f45514b = new HashMap() { // from class: com.chaoxing.mobile.fanya.view.WheelView.2
            {
                put(0, WheelView.f45509w);
                put(1, WheelView.f45510x);
                put(2, WheelView.f45511y);
                put(3, WheelView.f45512z);
            }
        };
        this.f45518f = 1;
        this.f45520h = 1;
        this.f45523k = 50;
        this.f45524l = 0;
        this.f45526n = -1;
        m50996e(context);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.view.WheelView$c */
    public static class C13267c {
        /* renamed from: a */
        public void m51002a(int selectedIndex, String item) {
        }
    }
}
