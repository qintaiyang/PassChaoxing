package com.chaoxing.mobile.group.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MyHorizontalScrollView extends HorizontalScrollView {

    /* renamed from: a */
    public LinearLayout f56980a;

    /* renamed from: b */
    public InterfaceC15978b f56981b;

    /* renamed from: c */
    public InterfaceC15979c f56982c;

    /* renamed from: d */
    public int f56983d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.widget.MyHorizontalScrollView$a */
    public class ViewOnClickListenerC15977a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f56984a;

        public ViewOnClickListenerC15977a(final int val$position) {
            this.f56984a = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (MyHorizontalScrollView.this.f56982c != null) {
                MyHorizontalScrollView.this.f56982c.mo59272a(v11, this.f56984a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.widget.MyHorizontalScrollView$b */
    public interface InterfaceC15978b {
        /* renamed from: a */
        View mo59273a(View contentView, int position);

        int getCount();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.widget.MyHorizontalScrollView$c */
    public interface InterfaceC15979c {
        /* renamed from: a */
        void mo59272a(View v11, int index);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.widget.MyHorizontalScrollView$d */
    public interface InterfaceC15980d {
        /* renamed from: m */
        boolean m61843m(View view, int position);
    }

    public MyHorizontalScrollView(Context context) {
        this(context, null);
    }

    public MyHorizontalScrollView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f56980a = (LinearLayout) getChildAt(0);
    }

    /* renamed from: b */
    public final void m61841b(View view, final int position) {
        view.setOnClickListener(new ViewOnClickListenerC15977a(position));
    }

    /* renamed from: c */
    public void m61842c() {
        View viewMo59273a;
        if (this.f56980a == null) {
            this.f56980a = (LinearLayout) getChildAt(0);
        }
        int count = this.f56981b.getCount();
        if (this.f56983d > count) {
            for (int i11 = count; i11 < this.f56983d; i11++) {
                this.f56980a.removeViewAt(count - 1);
            }
        }
        for (int i12 = 0; i12 < count; i12++) {
            View childAt = this.f56980a.getChildAt(i12);
            if (childAt == null) {
                viewMo59273a = this.f56981b.mo59273a(null, i12);
                this.f56980a.addView(viewMo59273a);
            } else {
                viewMo59273a = this.f56981b.mo59273a(childAt, i12);
            }
            m61841b(viewMo59273a, i12);
        }
        this.f56983d = count;
    }

    public void setAdpter(InterfaceC15978b adatper) {
        this.f56981b = adatper;
        m61842c();
    }

    public void setOnItemClickListener(final InterfaceC15979c click) {
        this.f56982c = click;
        if (this.f56981b == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f56981b.getCount(); i11++) {
            m61841b(getChildAt(i11), i11);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent ev2) {
        return super.onTouchEvent(ev2);
    }
}
