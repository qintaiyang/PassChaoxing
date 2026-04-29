package com.chaoxing.mobile.live;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LiveReportView extends LinearLayout {

    /* renamed from: a */
    public TextView f59064a;

    /* renamed from: b */
    public TextView f59065b;

    /* renamed from: c */
    public InterfaceC16549c f59066c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveReportView$a */
    public class ViewOnTouchListenerC16547a implements View.OnTouchListener {
        public ViewOnTouchListenerC16547a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            if (event.getAction() == 1 && LiveReportView.this.f59066c != null) {
                LiveReportView.this.f59066c.mo63947a();
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveReportView$b */
    public class ViewTreeObserverOnGlobalLayoutListenerC16548b implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC16548b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (LiveReportView.this.getViewTreeObserver().isAlive() && LiveReportView.this.f59065b.getWidth() > 0) {
                LiveReportView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
            if (C6515e.m23597b(C6515e.m23600e(LiveReportView.this.getContext())).getWidth() > C6515e.m23597b(C6515e.m23600e(LiveReportView.this.getContext())).getHeight()) {
                LiveReportView.this.f59064a.setMaxWidth((int) (((((C6515e.m23597b(C6515e.m23600e(LiveReportView.this.getContext())).getWidth() - C6514d.m23592a(LiveReportView.this.getContext(), 80.0f)) - LiveReportView.this.getPaddingLeft()) - LiveReportView.this.getPaddingRight()) - C6514d.m23592a(LiveReportView.this.getContext(), 15.0f)) - LiveReportView.this.f59065b.getWidth()));
            } else {
                LiveReportView.this.f59064a.setMaxWidth((int) (((((C6515e.m23597b(C6515e.m23600e(LiveReportView.this.getContext())).getWidth() - C6514d.m23592a(LiveReportView.this.getContext(), 60.0f)) - LiveReportView.this.getPaddingLeft()) - LiveReportView.this.getPaddingRight()) - C6514d.m23592a(LiveReportView.this.getContext(), 15.0f)) - LiveReportView.this.f59065b.getWidth()));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveReportView$c */
    public interface InterfaceC16549c {
        /* renamed from: a */
        void mo63947a();
    }

    public LiveReportView(Context context) throws Resources.NotFoundException {
        super(context);
        m64289d();
    }

    /* renamed from: d */
    public final void m64289d() throws Resources.NotFoundException {
        setOrientation(0);
        setBackgroundResource(C8207R.drawable.bg_live_report);
        setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        setPadding((int) C6514d.m23592a(getContext(), 6.0f), (int) C6514d.m23592a(getContext(), 6.0f), (int) C6514d.m23592a(getContext(), 10.0f), (int) C6514d.m23592a(getContext(), 6.0f));
        View.inflate(getContext(), C8207R.layout.view_live_report, this);
        TextView textView = (TextView) findViewById(C8207R.id.content);
        this.f59064a = textView;
        textView.setTextColor(getResources().getColor(C8207R.color.white));
        this.f59064a.setTextSize(16.0f);
        this.f59064a.setSingleLine();
        this.f59064a.setEllipsize(TextUtils.TruncateAt.END);
        TextView textView2 = (TextView) findViewById(C8207R.id.report);
        this.f59065b = textView2;
        textView2.setText(C8207R.string.topic_Report);
        this.f59065b.setTextColor(getResources().getColor(C8207R.color.white));
        this.f59065b.setTextSize(16.0f);
        Drawable drawable = getResources().getDrawable(C8207R.drawable.live_more_report);
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        this.f59065b.setCompoundDrawables(drawable, null, null, null);
        this.f59065b.setCompoundDrawablePadding((int) C6514d.m23592a(getContext(), 6.0f));
        this.f59065b.setOnTouchListener(new ViewOnTouchListenerC16547a());
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC16548b());
    }

    public void setContent(int resId) {
        this.f59064a.setText(resId);
    }

    public void setContent(String content) {
        this.f59064a.setText(content);
    }

    public void setOnReportListener(InterfaceC16549c onReportListener) {
        this.f59066c = onReportListener;
    }

    public LiveReportView(Context context, @Nullable AttributeSet attrs) throws Resources.NotFoundException {
        super(context, attrs);
        m64289d();
    }

    public LiveReportView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) throws Resources.NotFoundException {
        super(context, attrs, defStyleAttr);
        m64289d();
    }
}
