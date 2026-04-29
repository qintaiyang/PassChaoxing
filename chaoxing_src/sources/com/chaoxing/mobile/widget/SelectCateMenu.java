package com.chaoxing.mobile.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.appcompat.widget.AppCompatTextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.rss.RssCataInfo;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SelectCateMenu extends ScrollView implements View.OnClickListener {

    /* renamed from: m */
    public static final int f86423m = -1;

    /* renamed from: a */
    public LinearLayout f86424a;

    /* renamed from: b */
    public int f86425b;

    /* renamed from: c */
    public final int f86426c;

    /* renamed from: d */
    public int f86427d;

    /* renamed from: e */
    public Paint f86428e;

    /* renamed from: f */
    public Rect f86429f;

    /* renamed from: g */
    public Rect f86430g;

    /* renamed from: h */
    public int f86431h;

    /* renamed from: i */
    public C23396a f86432i;

    /* renamed from: j */
    public C23396a f86433j;

    /* renamed from: k */
    public C23396a f86434k;

    /* renamed from: l */
    public InterfaceC23397b f86435l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.SelectCateMenu$a */
    public class C23396a extends AppCompatTextView {

        /* renamed from: a */
        public RssCataInfo f86436a;

        public C23396a(Context context) {
            super(context, null);
        }

        /* renamed from: e */
        public RssCataInfo m93823e() {
            return this.f86436a;
        }

        /* renamed from: f */
        public void m93824f(RssCataInfo rssCataInfo) {
            this.f86436a = rssCataInfo;
        }

        public C23396a(Context context, AttributeSet attrs) {
            super(context, attrs);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.SelectCateMenu$b */
    public interface InterfaceC23397b {
        /* renamed from: r */
        void mo43957r(String cataId);
    }

    public SelectCateMenu(Context context) {
        this(context, null);
    }

    @Override // android.widget.ScrollView
    public void setSmoothScrollingEnabled(boolean smoothScrollingEnabled) {
        super.setSmoothScrollingEnabled(true);
    }

    public SelectCateMenu(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f86426c = 50;
        LinearLayout linearLayout = new LinearLayout(context);
        this.f86424a = linearLayout;
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f86424a.setOrientation(1);
        this.f86424a.setGravity(16);
        addView(this.f86424a);
        this.f86431h = getContext().getResources().getColor(C8207R.color.blue_0e6fe7);
        Paint paint = new Paint();
        this.f86428e = paint;
        paint.setAntiAlias(true);
        this.f86425b = (int) C6514d.m23592a(getContext(), 50.0f);
        this.f86427d = computeVerticalScrollOffset();
    }

    /* renamed from: a */
    public void m93822a(RssCataInfo cataInfo) {
        C23396a c23396a = new C23396a(getContext());
        c23396a.m93824f(cataInfo);
        c23396a.setLayoutParams(new FrameLayout.LayoutParams(-1, this.f86425b));
        c23396a.setTextColor(getContext().getResources().getColor(C8207R.color.normal_black));
        c23396a.setSingleLine(true);
        c23396a.setText(cataInfo.getCataName());
        c23396a.setTextSize(16.0f);
        c23396a.setGravity(17);
        c23396a.setOnClickListener(this);
        this.f86424a.addView(c23396a);
        if (this.f86424a.getChildCount() == 1) {
            this.f86432i = c23396a;
            this.f86433j = c23396a;
            c23396a.setTextColor(-1);
        }
    }

    public LinearLayout getContainer() {
        return this.f86424a;
    }

    public void setmCallback(InterfaceC23397b mCallback) {
        this.f86435l = mCallback;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        this.f86430g.top = v11.getTop();
        this.f86430g.bottom = v11.getBottom();
        invalidate();
        if (this.f86435l != null && (v11 instanceof C23396a)) {
            this.f86434k = (C23396a) v11;
            this.f86433j.setTextColor(getContext().getResources().getColor(C8207R.color.normal_black));
            this.f86434k.setTextColor(-1);
            this.f86435l.mo43957r(this.f86434k.m93823e().getCataId());
            this.f86433j = this.f86434k;
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f86432i == null) {
            return;
        }
        int i11 = this.f86425b;
        this.f86428e.setColor(this.f86431h);
        this.f86428e.setStyle(Paint.Style.FILL);
        if (this.f86429f == null) {
            this.f86429f = new Rect(this.f86432i.getLeft(), this.f86432i.getTop(), this.f86432i.getRight(), this.f86432i.getBottom());
        }
        if (this.f86430g == null) {
            this.f86430g = new Rect(this.f86432i.getLeft(), this.f86432i.getTop(), this.f86432i.getRight(), this.f86432i.getBottom());
        }
        if (Math.abs(this.f86429f.top - this.f86430g.top) < i11) {
            Rect rect = this.f86429f;
            Rect rect2 = this.f86430g;
            rect.top = rect2.top;
            rect.bottom = rect2.bottom;
        }
        Rect rect3 = this.f86429f;
        int i12 = rect3.top;
        if (i12 > this.f86430g.top) {
            rect3.top = i12 - i11;
            rect3.bottom -= i11;
            invalidate();
        }
        Rect rect4 = this.f86429f;
        int i13 = rect4.top;
        if (i13 < this.f86430g.top) {
            rect4.top = i13 + i11;
            rect4.bottom += i11;
            invalidate();
        }
        canvas.drawRect(this.f86429f, this.f86428e);
    }
}
