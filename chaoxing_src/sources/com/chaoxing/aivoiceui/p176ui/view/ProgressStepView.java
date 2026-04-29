package com.chaoxing.aivoiceui.p176ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.alipay.sdk.app.PayTask;
import com.baidu.geofence.GeoFence;
import com.chaoxing.aivoiceui.C5421R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ProgressStepView extends LinearLayout {

    /* renamed from: i */
    public static final int f17126i = -12957707;

    /* renamed from: j */
    public static final int f17127j = -12957707;

    /* renamed from: a */
    public CircleProgressBar f17128a;

    /* renamed from: b */
    public CircleProgressBar f17129b;

    /* renamed from: c */
    public CircleProgressBar f17130c;

    /* renamed from: d */
    public CircleProgressBar f17131d;

    /* renamed from: e */
    public TextView f17132e;

    /* renamed from: f */
    public TextView f17133f;

    /* renamed from: g */
    public TextView f17134g;

    /* renamed from: h */
    public TextView f17135h;

    public ProgressStepView(Context context) {
        super(context);
        m18880h();
    }

    /* renamed from: a */
    public static /* synthetic */ void m18873a(ProgressStepView progressStepView) {
        progressStepView.f17128a.m18867a();
        progressStepView.m18883k();
        progressStepView.f17132e.setTextColor(-12957707);
    }

    /* renamed from: b */
    public static /* synthetic */ void m18874b(ProgressStepView progressStepView) {
        progressStepView.f17129b.m18867a();
        progressStepView.m18884l();
        progressStepView.f17133f.setTextColor(-12957707);
    }

    /* renamed from: c */
    public static /* synthetic */ void m18875c(ProgressStepView progressStepView) {
        progressStepView.f17131d.m18867a();
        progressStepView.f17135h.setTextColor(-12957707);
    }

    /* renamed from: d */
    public static /* synthetic */ void m18876d(ProgressStepView progressStepView) {
        progressStepView.f17130c.m18867a();
        progressStepView.m18885m();
        progressStepView.f17134g.setTextColor(-12957707);
    }

    /* renamed from: e */
    public void m18877e() {
        this.f17128a.m18867a();
        this.f17129b.m18867a();
        this.f17130c.m18867a();
        this.f17131d.m18867a();
        this.f17132e.setTextColor(-12957707);
        this.f17133f.setTextColor(-12957707);
        this.f17134g.setTextColor(-12957707);
        this.f17135h.setTextColor(-12957707);
    }

    /* renamed from: f */
    public final CircleProgressBar m18878f(int i9) {
        return i9 == 0 ? this.f17128a : i9 == 1 ? this.f17129b : i9 == 2 ? this.f17130c : this.f17131d;
    }

    /* renamed from: g */
    public final TextView m18879g(int i9) {
        return i9 == 0 ? this.f17132e : i9 == 1 ? this.f17133f : i9 == 2 ? this.f17134g : this.f17135h;
    }

    /* renamed from: i */
    public void m18881i() {
        this.f17128a.m18871e();
        this.f17129b.m18871e();
        this.f17130c.m18871e();
        this.f17131d.m18871e();
    }

    /* renamed from: k */
    public final void m18883k() {
        this.f17129b.m18872f();
        this.f17129b.postDelayed(new Runnable() { // from class: com.chaoxing.aivoiceui.ui.view.d
            @Override // java.lang.Runnable
            public final void run() {
                ProgressStepView.m18874b(this.f17161a);
            }
        }, PayTask.f7964j);
    }

    /* renamed from: l */
    public final void m18884l() {
        this.f17130c.m18872f();
        this.f17130c.postDelayed(new Runnable() { // from class: com.chaoxing.aivoiceui.ui.view.f
            @Override // java.lang.Runnable
            public final void run() {
                ProgressStepView.m18876d(this.f17163a);
            }
        }, PayTask.f7964j);
    }

    /* renamed from: m */
    public final void m18885m() {
        this.f17131d.m18872f();
        this.f17131d.postDelayed(new Runnable() { // from class: com.chaoxing.aivoiceui.ui.view.c
            @Override // java.lang.Runnable
            public final void run() {
                ProgressStepView.m18875c(this.f17160a);
            }
        }, 2000L);
    }

    public ProgressStepView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m18880h();
    }

    /* renamed from: h */
    public final void m18880h() {
        View.inflate(getContext(), C5421R.layout.cxai_step_view, this);
        this.f17128a = (CircleProgressBar) findViewById(C5421R.id.step1);
        this.f17129b = (CircleProgressBar) findViewById(C5421R.id.step2);
        this.f17130c = (CircleProgressBar) findViewById(C5421R.id.step3);
        this.f17131d = (CircleProgressBar) findViewById(C5421R.id.step4);
        this.f17132e = (TextView) findViewById(C5421R.id.tv_step1);
        this.f17133f = (TextView) findViewById(C5421R.id.tv_step2);
        this.f17134g = (TextView) findViewById(C5421R.id.tv_step3);
        this.f17135h = (TextView) findViewById(C5421R.id.tv_step4);
    }

    /* renamed from: j */
    public void m18882j() {
        m18881i();
        this.f17132e.setTextColor(-12957707);
        this.f17133f.setTextColor(-12957707);
        this.f17134g.setTextColor(-12957707);
        this.f17135h.setTextColor(-12957707);
        this.f17128a.setCenterText("1");
        this.f17129b.setCenterText("2");
        this.f17130c.setCenterText("3");
        this.f17131d.setCenterText(GeoFence.BUNDLE_KEY_LOCERRORCODE);
        this.f17128a.m18872f();
        this.f17128a.postDelayed(new Runnable() { // from class: com.chaoxing.aivoiceui.ui.view.e
            @Override // java.lang.Runnable
            public final void run() {
                ProgressStepView.m18873a(this.f17162a);
            }
        }, 1000L);
    }

    public void setStep(int i9) {
        m18881i();
        int i10 = 0;
        while (i10 < 4) {
            int i11 = i10 + 1;
            m18878f(i10).setCenterText(String.valueOf(i11));
            m18879g(i10).setTextColor(-12957707);
            i10 = i11;
        }
        for (int i12 = 0; i12 < 4; i12++) {
            CircleProgressBar circleProgressBarM18878f = m18878f(i12);
            if (i12 == i9) {
                circleProgressBarM18878f.m18872f();
                return;
            }
            TextView textViewM18879g = m18879g(i12);
            circleProgressBarM18878f.m18867a();
            textViewM18879g.setTextColor(-12957707);
        }
    }

    public ProgressStepView(Context context, @Nullable AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        m18880h();
    }
}
