package com.chaoxing.mobile.group.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicGridView extends ViewGroup {

    /* renamed from: a */
    public int f57033a;

    /* renamed from: b */
    public int f57034b;

    /* renamed from: c */
    public int f57035c;

    /* renamed from: d */
    public int f57036d;

    /* renamed from: e */
    public int f57037e;

    /* renamed from: f */
    public int f57038f;

    /* renamed from: g */
    public int f57039g;

    /* renamed from: h */
    public int f57040h;

    /* renamed from: i */
    public int f57041i;

    /* renamed from: j */
    public int f57042j;

    /* renamed from: k */
    public int f57043k;

    /* renamed from: l */
    public InterfaceC15991c f57044l;

    /* renamed from: m */
    public InterfaceC15992d f57045m;

    /* renamed from: n */
    public int f57046n;

    /* renamed from: o */
    public int f57047o;

    /* renamed from: p */
    public InterfaceC15993e f57048p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.widget.TopicGridView$a */
    public class ViewOnClickListenerC15989a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f57049a;

        public ViewOnClickListenerC15989a(final int val$position) {
            this.f57049a = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicGridView.this.f57045m != null) {
                TopicGridView.this.f57045m.mo49206a(v11, this.f57049a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.widget.TopicGridView$b */
    public class ViewOnLongClickListenerC15990b implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ View f57051a;

        /* renamed from: b */
        public final /* synthetic */ int f57052b;

        public ViewOnLongClickListenerC15990b(final View val$view, final int val$position) {
            this.f57051a = val$view;
            this.f57052b = val$position;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            InterfaceC15993e interfaceC15993e = TopicGridView.this.f57048p;
            if (interfaceC15993e != null) {
                boolean zMo57052m = interfaceC15993e.mo57052m(this.f57051a, this.f57052b);
                NBSActionInstrumentation.onLongClickEventExit();
                return zMo57052m;
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.widget.TopicGridView$c */
    public interface InterfaceC15991c {
        /* renamed from: a */
        View mo50708a(View contentView, int position);

        int getCount();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.widget.TopicGridView$d */
    public interface InterfaceC15992d {
        /* renamed from: a */
        void mo49206a(View v11, int index);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.widget.TopicGridView$e */
    public interface InterfaceC15993e {
        /* renamed from: m */
        boolean mo57052m(View view, int position);
    }

    public TopicGridView(Context context) {
        this(context, null);
    }

    public TopicGridView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: b */
    public final void m61869b(View view, final int position) {
        view.setOnClickListener(new ViewOnClickListenerC15989a(position));
    }

    /* renamed from: c */
    public final void m61870c(final View view, final int position) {
        view.setOnLongClickListener(new ViewOnLongClickListenerC15990b(view, position));
    }

    /* renamed from: d */
    public void m61871d() {
        View viewMo50708a;
        int count = this.f57044l.getCount();
        int i11 = this.f57042j;
        if (i11 > count) {
            while (i11 > count) {
                int i12 = i11 - 1;
                if (getChildAt(i12) != null) {
                    removeViewAt(i12);
                }
                i11--;
            }
        }
        for (int i13 = 0; i13 < count; i13++) {
            View childAt = getChildAt(i13);
            if (childAt == null) {
                viewMo50708a = this.f57044l.mo50708a(null, i13);
                addView(viewMo50708a);
            } else {
                viewMo50708a = this.f57044l.mo50708a(childAt, i13);
            }
            m61869b(viewMo50708a, i13);
            m61870c(viewMo50708a, i13);
        }
        this.f57042j = count;
        invalidate();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        r4 = r4 + (r3.f57034b + r3.f57036d);
        r6 = r6 + 1;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean arg0, int arg1, int arg2, int arg3, int arg4) {
        if (this.f57041i == 0) {
            return;
        }
        int i11 = this.f57039g;
        int i12 = 0;
        while (i12 < this.f57043k) {
            int i13 = 0;
            while (true) {
                int i14 = this.f57033a;
                if (i13 < i14) {
                    View childAt = getChildAt((i14 * i12) + i13);
                    if (childAt == null) {
                        return;
                    }
                    int i15 = this.f57037e;
                    int i16 = this.f57034b;
                    int i17 = i15 + (i13 * i16) + (this.f57035c * i13);
                    childAt.layout(i17, i11, i17 + i16, i16 + i11);
                    i13++;
                }
            }
        }
    }

    public void setAdpter(InterfaceC15991c adatper) {
        this.f57044l = adatper;
        m61871d();
    }

    public void setOnItemClickListener(final InterfaceC15992d click) {
        this.f57045m = click;
        if (this.f57044l == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f57044l.getCount(); i11++) {
            m61869b(getChildAt(i11), i11);
        }
    }

    public void setOnItemLongClickListener(InterfaceC15993e listener) {
        this.f57048p = listener;
        if (this.f57044l == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f57044l.getCount(); i11++) {
            m61870c(getChildAt(i11), i11);
        }
    }

    public TopicGridView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f57033a = 4;
        this.f57034b = 30;
        this.f57035c = 12;
        this.f57036d = 125;
        this.f57041i = 0;
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, C8207R.styleable.AlbumGrid);
            this.f57033a = typedArrayObtainStyledAttributes.getInteger(C8207R.styleable.AlbumGrid_albumColumns, 4);
            this.f57034b = typedArrayObtainStyledAttributes.getDimensionPixelSize(C8207R.styleable.AlbumGrid_albumColumnWidth, 68);
            this.f57035c = typedArrayObtainStyledAttributes.getDimensionPixelSize(C8207R.styleable.AlbumGrid_albumHorizontalSpacing, 12);
            this.f57036d = typedArrayObtainStyledAttributes.getDimensionPixelSize(C8207R.styleable.AlbumGrid_albumVerticalSpacing, 12);
            this.f57037e = typedArrayObtainStyledAttributes.getDimensionPixelSize(C8207R.styleable.AlbumGrid_albumPaddingLeft, 24);
            this.f57038f = typedArrayObtainStyledAttributes.getDimensionPixelSize(C8207R.styleable.AlbumGrid_albumPaddingRight, 24);
            this.f57039g = typedArrayObtainStyledAttributes.getDimensionPixelSize(C8207R.styleable.AlbumGrid_albumPaddingTop, 12);
            this.f57040h = (int) typedArrayObtainStyledAttributes.getDimension(C8207R.styleable.AlbumGrid_albumPaddingBottom, 12.0f);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        this.f57046n = View.MeasureSpec.getSize(widthMeasureSpec);
        int childCount = getChildCount();
        this.f57041i = childCount;
        if (childCount == 0) {
            int i11 = this.f57034b;
            super.onMeasure(i11 | 1073741824, i11 | 1073741824);
            return;
        }
        int i12 = this.f57033a;
        int i13 = childCount % i12;
        int i14 = childCount / i12;
        if (i13 != 0) {
            i14++;
        }
        this.f57043k = i14;
        for (int i15 = 0; i15 < this.f57041i; i15++) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8) {
                int i16 = this.f57034b;
                childAt.measure(i16 | 1073741824, i16 | 1073741824);
            }
        }
        int i17 = this.f57043k;
        int i18 = (this.f57034b * i17) + ((i17 - 1) * this.f57036d) + this.f57039g + this.f57040h;
        this.f57047o = i18;
        setMeasuredDimension(this.f57046n, i18);
    }
}
