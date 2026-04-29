package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SmilesView extends ViewGroup {

    /* renamed from: p */
    public static final int f34254p = 7;

    /* renamed from: a */
    public int f34255a;

    /* renamed from: b */
    public List<SmileUtils.C10002a> f34256b;

    /* renamed from: c */
    public List<SmileUtils.C10002a> f34257c;

    /* renamed from: d */
    public TextView f34258d;

    /* renamed from: e */
    public TextView f34259e;

    /* renamed from: f */
    public int f34260f;

    /* renamed from: g */
    public int f34261g;

    /* renamed from: h */
    public int f34262h;

    /* renamed from: i */
    public int f34263i;

    /* renamed from: j */
    public int f34264j;

    /* renamed from: k */
    public int f34265k;

    /* renamed from: l */
    public InterfaceC10169a f34266l;

    /* renamed from: m */
    public int f34267m;

    /* renamed from: n */
    public int f34268n;

    /* renamed from: o */
    public int f34269o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.SmilesView$a */
    public interface InterfaceC10169a {
        /* renamed from: a */
        void mo37985a(SmileUtils.C10002a smileData);
    }

    public SmilesView(Context context) {
        this(context, null);
    }

    public void setDataList(List<SmileUtils.C10002a> dataList) {
        this.f34256b = null;
        removeAllViewsInLayout();
        m38842e(dataList);
    }

    public SmilesView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f34267m = -1;
        this.f34268n = 0;
        this.f34269o = (int) C6514d.m23592a(getContext(), 30.0f);
        this.f34263i = (int) C6514d.m23592a(getContext(), 52.0f);
        this.f34255a = (int) C6514d.m23592a(getContext(), 15.0f);
        this.f34262h = (int) C6514d.m23592a(getContext(), 5.0f);
    }

    /* renamed from: e */
    public final void m38842e(List<SmileUtils.C10002a> dataList) {
        this.f34257c = dataList;
        if (dataList == null) {
            return;
        }
        for (int i11 = 0; i11 < dataList.size(); i11++) {
            m38843f(dataList.get(i11));
        }
        requestLayout();
        post(new Runnable() { // from class: com.chaoxing.mobile.chat.widget.x0
            @Override // java.lang.Runnable
            public final void run() {
                SmilesView smilesView = this.f34851a;
                smilesView.setViewTop(smilesView.f34268n);
            }
        });
        postDelayed(new Runnable() { // from class: com.chaoxing.mobile.chat.widget.y0
            @Override // java.lang.Runnable
            public final void run() {
                SmilesView smilesView = this.f34853a;
                smilesView.setViewTop(smilesView.f34268n);
            }
        }, 50L);
        postDelayed(new Runnable() { // from class: com.chaoxing.mobile.chat.widget.z0
            @Override // java.lang.Runnable
            public final void run() {
                SmilesView smilesView = this.f34855a;
                smilesView.setViewTop(smilesView.f34268n);
            }
        }, 150L);
    }

    /* renamed from: f */
    public final RelativeLayout m38843f(final SmileUtils.C10002a data) {
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(data.f33456b);
        imageView.setTag(data);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        int i11 = this.f34269o;
        imageView.setLayoutParams(new LinearLayout.LayoutParams(i11, i11));
        relativeLayout.addView(imageView);
        addView(relativeLayout);
        relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.widget.w0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SmilesView.m38840c(this.f34848a, data, view);
            }
        });
        return relativeLayout;
    }

    /* renamed from: g */
    public final void m38844g(View view, int startRowTop, int pos) {
        int i11 = pos / 7;
        int i12 = pos % 7;
        int measuredWidth = i12 == 6 ? getMeasuredWidth() - this.f34265k : i12 > 0 ? this.f34265k + (this.f34264j * (i12 - 1)) : 0;
        int i13 = startRowTop + (this.f34263i * i11);
        view.layout(measuredWidth, i13, view.getMeasuredWidth() + measuredWidth, view.getMeasuredHeight() + i13);
    }

    public InterfaceC10169a getOnItemClickListener() {
        return this.f34266l;
    }

    /* renamed from: h */
    public final void m38845h(View view, int pos) {
        int i11 = pos % 7;
        if (i11 == 0) {
            view.setPadding(this.f34255a, this.f34262h, 0, 0);
            view.measure(View.MeasureSpec.makeMeasureSpec(this.f34265k, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f34263i, 1073741824));
        } else if (i11 == 6) {
            view.setPadding(this.f34261g, this.f34262h, 0, 0);
            view.measure(View.MeasureSpec.makeMeasureSpec(this.f34265k, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f34263i, 1073741824));
        } else {
            view.setPadding(this.f34261g, this.f34262h, 0, 0);
            view.measure(View.MeasureSpec.makeMeasureSpec(this.f34264j, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f34263i, 1073741824));
        }
    }

    /* renamed from: i */
    public void m38846i(List<SmileUtils.C10002a> recentList, List<SmileUtils.C10002a> dataList) {
        this.f34256b = recentList;
        removeAllViewsInLayout();
        List<SmileUtils.C10002a> list = this.f34256b;
        if (list != null && !list.isEmpty()) {
            if (this.f34258d == null) {
                TextView textView = new TextView(getContext());
                this.f34258d = textView;
                textView.setText(getResources().getString(C8207R.string.message_expression_recent));
                this.f34258d.setTextColor(-6710887);
                this.f34258d.setTextSize(10.0f);
                this.f34258d.setPadding(this.f34255a, 0, 0, 0);
            }
            addView(this.f34258d);
            if (this.f34259e == null) {
                TextView textView2 = new TextView(getContext());
                this.f34259e = textView2;
                textView2.setText(getResources().getString(C8207R.string.message_expression_all));
                this.f34259e.setTextColor(-6710887);
                this.f34259e.setTextSize(10.0f);
                this.f34259e.setPadding(this.f34255a, 0, 0, 0);
            }
            addView(this.f34259e);
            for (int i11 = 0; i11 < Math.min(recentList.size(), 7); i11++) {
                m38843f(recentList.get(i11));
            }
        }
        m38842e(dataList);
    }

    /* renamed from: j */
    public final void m38847j(View view, int numPos) {
        int bottom;
        int i11;
        if (numPos % 7 != 6 || (bottom = view.getBottom() - this.f34268n) <= (i11 = this.f34267m)) {
            view.setAlpha(1.0f);
            view.setClickable(true);
        } else {
            float fMax = Math.max(Math.min(1.0f - ((bottom - i11) / (this.f34263i / 2)), 1.0f), 0.0f);
            view.setAlpha(fMax);
            view.setClickable(((double) fMax) >= 0.4d);
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        float f11;
        float fM23592a;
        if (this.f34257c == null) {
            return;
        }
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        List<SmileUtils.C10002a> list = this.f34256b;
        int iMin = list == null ? 0 : Math.min(list.size(), 7);
        if (iMin > 0) {
            f11 = 0;
            fM23592a = C6514d.m23592a(getContext(), 97.0f);
        } else {
            f11 = 0;
            fM23592a = C6514d.m23592a(getContext(), 6.0f);
        }
        setMeasuredDimension(size, (int) (((int) (((int) (f11 + fM23592a)) + (((this.f34257c.size() / 7) + 1) * this.f34263i) + C6514d.m23592a(getContext(), 6.0f))) + C6514d.m23592a(getContext(), 10.0f)));
        int i11 = 0;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            View childAt = getChildAt(i12);
            if (childAt instanceof RelativeLayout) {
                if (this.f34260f == 0) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                    int measuredWidth = childAt.getMeasuredWidth();
                    this.f34260f = measuredWidth;
                    int i13 = this.f34255a;
                    int i14 = ((size - measuredWidth) - (i13 * 2)) / 6;
                    this.f34264j = i14;
                    int i15 = (i14 - measuredWidth) / 2;
                    this.f34261g = i15;
                    this.f34265k = i13 + measuredWidth + i15;
                }
                if (i11 < iMin) {
                    m38845h(childAt, i11);
                } else {
                    m38845h(childAt, i11 - iMin);
                }
                i11++;
            } else {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            }
        }
    }

    public void setDelBtnTop(int delBtnTop) {
        this.f34267m = delBtnTop;
    }

    public void setOnItemClickListener(InterfaceC10169a onItemClickListener) {
        this.f34266l = onItemClickListener;
    }

    public void setViewTop(int viewTop) {
        this.f34268n = viewTop;
        if (this.f34267m >= 0) {
            List<SmileUtils.C10002a> list = this.f34256b;
            int iMin = list == null ? 0 : Math.min(list.size(), 7);
            int i11 = 0;
            for (int i12 = 0; i12 < getChildCount(); i12++) {
                View childAt = getChildAt(i12);
                if (childAt instanceof RelativeLayout) {
                    if (i11 >= iMin) {
                        m38847j(childAt, i11 - iMin);
                    }
                    i11++;
                }
            }
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m38840c(SmilesView smilesView, SmileUtils.C10002a c10002a, View view) {
        smilesView.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC10169a interfaceC10169a = smilesView.f34266l;
        if (interfaceC10169a != null) {
            interfaceC10169a.mo37985a(c10002a);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        C6335d.m22919d().mo22909i("SmilesView", "onDraw()");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l11, int t11, int r11, int b11) {
        int iMin;
        float f11;
        C6335d.m22919d().mo22909i("SmilesView", "onLayout()");
        if (this.f34257c != null) {
            List<SmileUtils.C10002a> list = this.f34256b;
            if (list == null) {
                iMin = 0;
            } else {
                iMin = Math.min(list.size(), 7);
            }
            Context context = getContext();
            if (iMin > 0) {
                f11 = 97.0f;
            } else {
                f11 = 6.0f;
            }
            int iM23592a = (int) C6514d.m23592a(context, f11);
            int iM23592a2 = (int) C6514d.m23592a(getContext(), 30.0f);
            int i11 = 0;
            for (int i12 = 0; i12 < getChildCount(); i12++) {
                View childAt = getChildAt(i12);
                if (childAt == this.f34258d) {
                    int iM23592a3 = (int) C6514d.m23592a(getContext(), 15.0f);
                    childAt.layout(0, iM23592a3, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + iM23592a3);
                } else if (childAt == this.f34259e) {
                    int iM23592a4 = (int) C6514d.m23592a(getContext(), 82.0f);
                    childAt.layout(0, iM23592a4, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + iM23592a4);
                } else if (childAt instanceof RelativeLayout) {
                    if (i11 < iMin) {
                        m38844g(childAt, iM23592a2, i11);
                    } else {
                        m38844g(childAt, iM23592a, i11 - iMin);
                    }
                    i11++;
                }
            }
        }
    }

    @Override // android.view.View
    public void scrollTo(int x11, int y11) {
        super.scrollTo(x11, y11);
        requestLayout();
    }
}
