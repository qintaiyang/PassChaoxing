package com.chaoxing.mobile.office.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CustomConstraintLayout extends ConstraintLayout {

    /* renamed from: a */
    public SwipeRefreshLayout f74044a;

    /* renamed from: b */
    public float f74045b;

    /* renamed from: c */
    public boolean f74046c;

    /* renamed from: d */
    public boolean f74047d;

    public CustomConstraintLayout(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    private void m79647a(MotionEvent event) {
        this.f74046c = false;
        this.f74045b = event.getX();
    }

    /* renamed from: c */
    public final void m79649c() {
        this.f74046c = false;
        this.f74044a.setEnabled(this.f74047d);
    }

    public CustomConstraintLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public void setCanRefresh(boolean refresh) {
        this.f74047d = refresh;
    }

    public void setupRefreshLayout(SwipeRefreshLayout refreshLayout) {
        this.f74044a = refreshLayout;
    }

    public CustomConstraintLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    /* renamed from: b */
    private void m79648b(MotionEvent event) {
        float fAbs = Math.abs(event.getX() - this.f74045b);
        if (!this.f74046c && fAbs < ViewConfiguration.get(getContext()).getScaledWindowTouchSlop() * 2) {
            return;
        }
        this.f74046c = true;
        this.f74044a.setEnabled(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0014  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        int actionMasked = ev2.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked == 3) {
                    }
                } else {
                    m79648b(ev2);
                }
            } else {
                m79649c();
            }
        } else {
            m79647a(ev2);
        }
        return super.dispatchTouchEvent(ev2);
    }
}
