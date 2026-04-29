package com.fanzhou.scholarship.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6515e;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SelectBar extends HorizontalScrollView {

    /* renamed from: a */
    public int f99963a;

    /* renamed from: b */
    public int f99964b;

    /* renamed from: c */
    public int f99965c;

    /* renamed from: d */
    public boolean f99966d;

    /* renamed from: e */
    public boolean f99967e;

    /* renamed from: f */
    public LinearLayout f99968f;

    /* renamed from: g */
    public LinearLayout f99969g;

    /* renamed from: h */
    public LinearLayout f99970h;

    /* renamed from: i */
    public LinearLayout f99971i;

    /* renamed from: j */
    public LinearLayout f99972j;

    /* renamed from: k */
    public LinearLayout f99973k;

    /* renamed from: l */
    public Paint f99974l;

    /* renamed from: m */
    public Rect f99975m;

    /* renamed from: n */
    public Rect f99976n;

    /* renamed from: o */
    public float f99977o;

    /* renamed from: p */
    public float f99978p;

    /* renamed from: q */
    public float f99979q;

    /* renamed from: r */
    public float f99980r;

    /* renamed from: s */
    public int f99981s;

    /* renamed from: t */
    public int f99982t;

    /* renamed from: u */
    public int f99983u;

    /* renamed from: v */
    public InterfaceC26041c f99984v;

    /* renamed from: w */
    public ViewGroup f99985w;

    /* renamed from: x */
    public LinearLayout f99986x;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.widget.SelectBar$a */
    public class ViewOnClickListenerC26039a implements View.OnClickListener {
        public ViewOnClickListenerC26039a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            SelectBar.this.f99976n.left = v11.getLeft() + 10;
            SelectBar.this.f99976n.right = v11.getRight() - 10;
            SelectBar.this.f99976n.top = v11.getBottom() - 8;
            SelectBar.this.f99976n.bottom = v11.getBottom();
            SelectBar.this.f99967e = true;
            SelectBar.this.invalidate();
            SelectBar.this.f99984v.mo106130a(v11);
            SelectBar.this.m106337h();
            SelectBar.this.m106341l((ViewGroup) v11, true);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.widget.SelectBar$b */
    public class ViewOnTouchListenerC26040b implements View.OnTouchListener {
        public ViewOnTouchListenerC26040b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View arg0, MotionEvent arg1) {
            if (arg1.getAction() == 0) {
                SelectBar.this.f99966d = true;
                SelectBar.this.m106340k(arg0.getLeft(), arg0.getRight(), arg0.getTop(), arg0.getBottom());
                SelectBar.this.invalidate();
            } else if (arg1.getAction() == 3 || arg1.getAction() == 1) {
                SelectBar.this.f99966d = false;
                SelectBar.this.f99967e = false;
                SelectBar.this.invalidate();
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.widget.SelectBar$c */
    public interface InterfaceC26041c {
        /* renamed from: a */
        void mo106130a(View view);

        void moveAnimationOver();
    }

    public SelectBar(Context context) {
        this(context, null);
    }

    /* renamed from: l */
    public final void m106341l(ViewGroup itemView, boolean checked) {
        for (int i11 = 0; i11 < itemView.getChildCount(); i11++) {
            View childAt = itemView.getChildAt(i11);
            if (childAt instanceof TextView) {
                ((TextView) childAt).setTextColor(checked ? -16737793 : -10066330);
                return;
            }
        }
    }

    @Override // android.widget.HorizontalScrollView
    public void setSmoothScrollingEnabled(boolean smoothScrollingEnabled) {
        super.setSmoothScrollingEnabled(true);
    }

    public SelectBar(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f99966d = false;
        this.f99967e = false;
        this.f99981s = Color.rgb(InterfaceC32369r.f125198e1, InterfaceC32369r.f125198e1, InterfaceC32369r.f125198e1);
        this.f99982t = Color.rgb(240, 240, 240);
        this.f99983u = -16737793;
        this.f99963a = C6515e.m23597b(C6515e.m23600e(context)).getWidth();
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, C25727R.styleable.ScholarShipSelectBar);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(C25727R.styleable.ScholarShipSelectBar_inflateLayoutResource, 0);
        float f11 = typedArrayObtainStyledAttributes.getFloat(C25727R.styleable.ScholarShipSelectBar_showItemNum, 5.0f);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(C25727R.styleable.ScholarShipSelectBar_bgColor, 0);
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(C25727R.styleable.ScholarShipSelectBar_scrollbarColor, 0);
        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(C25727R.styleable.ScholarShipSelectBar_touchColor, 0);
        if (resourceId2 != 0) {
            this.f99982t = getResources().getColor(resourceId2);
        }
        if (resourceId3 != 0) {
            this.f99983u = getResources().getColor(resourceId3);
        }
        if (resourceId4 != 0) {
            this.f99981s = getResources().getColor(resourceId4);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.f99964b = (int) (this.f99963a / f11);
        this.f99985w = (ViewGroup) LayoutInflater.from(context).inflate(resourceId == 0 ? C25727R.layout.select_bar : resourceId, (ViewGroup) this, true);
        setWillNotDraw(false);
        setHorizontalScrollBarEnabled(false);
        m106339j();
        this.f99986x = this.f99969g;
        Paint paint = new Paint();
        this.f99974l = paint;
        paint.setAntiAlias(true);
        this.f99965c = computeVerticalScrollOffset();
        ViewOnClickListenerC26039a viewOnClickListenerC26039a = new ViewOnClickListenerC26039a();
        ViewOnTouchListenerC26040b viewOnTouchListenerC26040b = new ViewOnTouchListenerC26040b();
        this.f99968f.setOnClickListener(viewOnClickListenerC26039a);
        this.f99969g.setOnClickListener(viewOnClickListenerC26039a);
        this.f99970h.setOnClickListener(viewOnClickListenerC26039a);
        this.f99972j.setOnClickListener(viewOnClickListenerC26039a);
        this.f99973k.setOnClickListener(viewOnClickListenerC26039a);
        this.f99968f.setOnTouchListener(viewOnTouchListenerC26040b);
        this.f99969g.setOnTouchListener(viewOnTouchListenerC26040b);
        this.f99970h.setOnTouchListener(viewOnTouchListenerC26040b);
        this.f99972j.setOnTouchListener(viewOnTouchListenerC26040b);
        this.f99973k.setOnTouchListener(viewOnTouchListenerC26040b);
        m106341l(this.f99969g, true);
    }

    public InterfaceC26041c getSelectedViewOnClickListener() {
        return this.f99984v;
    }

    /* renamed from: h */
    public final void m106337h() {
        m106341l(this.f99968f, false);
        m106341l(this.f99969g, false);
        m106341l(this.f99970h, false);
        m106341l(this.f99972j, false);
        m106341l(this.f99973k, false);
    }

    /* renamed from: i */
    public void m106338i(int selectedItemIndex) {
        View childAt;
        ViewGroup viewGroup = (ViewGroup) this.f99985w.getChildAt(0);
        if (viewGroup == null || (childAt = viewGroup.getChildAt(selectedItemIndex)) == null) {
            return;
        }
        this.f99986x = (LinearLayout) childAt;
    }

    /* renamed from: j */
    public final void m106339j() {
        this.f99968f = (LinearLayout) findViewById(C25727R.id.llChapter);
        this.f99969g = (LinearLayout) findViewById(C25727R.id.llBook);
        this.f99970h = (LinearLayout) findViewById(C25727R.id.llJournal);
        this.f99972j = (LinearLayout) findViewById(C25727R.id.llVideo);
        this.f99973k = (LinearLayout) findViewById(C25727R.id.llThesis);
        setWidth(this.f99968f);
        setWidth(this.f99969g);
        setWidth(this.f99970h);
        setWidth(this.f99972j);
        setWidth(this.f99973k);
    }

    /* renamed from: k */
    public final void m106340k(int left2, int right2, int top2, int bottom2) {
        this.f99977o = left2 + 8;
        this.f99978p = right2 - 8;
        this.f99979q = top2 - 15;
        this.f99980r = bottom2 - 10;
    }

    public void setSelectedViewOnClickListener(InterfaceC26041c selectedViewOnClickListener) {
        this.f99984v = selectedViewOnClickListener;
    }

    private void setWidth(LinearLayout linearLayout) {
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        layoutParams.width = this.f99964b;
        linearLayout.setLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        super.onDraw(canvas);
        int width = getWidth() / 10;
        if (this.f99966d) {
            Paint paint = new Paint();
            paint.setColor(this.f99981s);
            canvas2 = canvas;
            canvas2.drawRect(this.f99977o, this.f99979q, this.f99978p, this.f99980r, paint);
            this.f99966d = false;
        } else {
            canvas2 = canvas;
            canvas2.drawColor(this.f99982t);
            this.f99974l.setColor(this.f99983u);
            this.f99974l.setStyle(Paint.Style.FILL);
            if (this.f99975m == null) {
                this.f99975m = new Rect(this.f99986x.getLeft() + 10, this.f99986x.getBottom() - 8, this.f99986x.getRight() - 10, this.f99986x.getBottom());
            }
            if (this.f99976n == null) {
                this.f99976n = new Rect(this.f99986x.getLeft() + 10, this.f99986x.getBottom() - 8, this.f99986x.getRight() - 10, this.f99986x.getBottom());
            }
            if (Math.abs(this.f99975m.left - this.f99976n.left) < width) {
                Rect rect = this.f99975m;
                Rect rect2 = this.f99976n;
                rect.left = rect2.left;
                rect.right = rect2.right;
            }
            Rect rect3 = this.f99975m;
            int i11 = rect3.left;
            if (i11 > this.f99976n.left) {
                rect3.left = i11 - width;
                rect3.right -= width;
                invalidate();
            }
            Rect rect4 = this.f99975m;
            int i12 = rect4.left;
            if (i12 < this.f99976n.left) {
                rect4.left = i12 + width;
                rect4.right += width;
                invalidate();
            }
            if (this.f99975m.left == this.f99976n.left && this.f99967e) {
                this.f99984v.moveAnimationOver();
                this.f99967e = false;
            }
        }
        canvas2.drawRect(this.f99975m, this.f99974l);
    }
}
