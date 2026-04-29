package com.chaoxing.aivoiceui.p209ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.ocr.p261ui.camera.C23470c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ProgressStepView extends LinearLayout {

    /* renamed from: i */
    public static final int f18853i = -12957707;

    /* renamed from: j */
    public static final int f18854j = -12957707;

    /* renamed from: a */
    public CircleProgressBar f18855a;

    /* renamed from: b */
    public CircleProgressBar f18856b;

    /* renamed from: c */
    public CircleProgressBar f18857c;

    /* renamed from: d */
    public CircleProgressBar f18858d;

    /* renamed from: e */
    public TextView f18859e;

    /* renamed from: f */
    public TextView f18860f;

    /* renamed from: g */
    public TextView f18861g;

    /* renamed from: h */
    public TextView f18862h;

    public ProgressStepView(Context context) {
        super(context);
        m22119h();
    }

    /* renamed from: a */
    public static /* synthetic */ void m22112a(ProgressStepView progressStepView) {
        progressStepView.f18855a.m22106a();
        progressStepView.m22122k();
        progressStepView.f18859e.setTextColor(-12957707);
    }

    /* renamed from: b */
    public static /* synthetic */ void m22113b(ProgressStepView progressStepView) {
        progressStepView.f18856b.m22106a();
        progressStepView.m22123l();
        progressStepView.f18860f.setTextColor(-12957707);
    }

    /* renamed from: c */
    public static /* synthetic */ void m22114c(ProgressStepView progressStepView) {
        progressStepView.f18858d.m22106a();
        progressStepView.f18862h.setTextColor(-12957707);
    }

    /* renamed from: d */
    public static /* synthetic */ void m22115d(ProgressStepView progressStepView) {
        progressStepView.f18857c.m22106a();
        progressStepView.m22124m();
        progressStepView.f18861g.setTextColor(-12957707);
    }

    /* renamed from: e */
    public void m22116e() {
        this.f18855a.m22106a();
        this.f18856b.m22106a();
        this.f18857c.m22106a();
        this.f18858d.m22106a();
        this.f18859e.setTextColor(-12957707);
        this.f18860f.setTextColor(-12957707);
        this.f18861g.setTextColor(-12957707);
        this.f18862h.setTextColor(-12957707);
    }

    /* renamed from: f */
    public final CircleProgressBar m22117f(int i11) {
        return i11 == 0 ? this.f18855a : i11 == 1 ? this.f18856b : i11 == 2 ? this.f18857c : this.f18858d;
    }

    /* renamed from: g */
    public final TextView m22118g(int i11) {
        return i11 == 0 ? this.f18859e : i11 == 1 ? this.f18860f : i11 == 2 ? this.f18861g : this.f18862h;
    }

    /* renamed from: i */
    public void m22120i() {
        this.f18855a.m22110e();
        this.f18856b.m22110e();
        this.f18857c.m22110e();
        this.f18858d.m22110e();
    }

    /* renamed from: k */
    public final void m22122k() {
        this.f18856b.m22111f();
        this.f18856b.postDelayed(new Runnable() { // from class: com.chaoxing.aivoiceui.ui.view.d
            @Override // java.lang.Runnable
            public final void run() {
                ProgressStepView.m22113b(this.f18888a);
            }
        }, 3000L);
    }

    /* renamed from: l */
    public final void m22123l() {
        this.f18857c.m22111f();
        this.f18857c.postDelayed(new Runnable() { // from class: com.chaoxing.aivoiceui.ui.view.f
            @Override // java.lang.Runnable
            public final void run() {
                ProgressStepView.m22115d(this.f18890a);
            }
        }, 3000L);
    }

    /* renamed from: m */
    public final void m22124m() {
        this.f18858d.m22111f();
        this.f18858d.postDelayed(new Runnable() { // from class: com.chaoxing.aivoiceui.ui.view.c
            @Override // java.lang.Runnable
            public final void run() {
                ProgressStepView.m22114c(this.f18887a);
            }
        }, C23470c.f86893b);
    }

    public ProgressStepView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m22119h();
    }

    /* renamed from: h */
    public final void m22119h() {
        View.inflate(getContext(), C5947R.layout.cxai_step_view, this);
        this.f18855a = (CircleProgressBar) findViewById(C5947R.id.step1);
        this.f18856b = (CircleProgressBar) findViewById(C5947R.id.step2);
        this.f18857c = (CircleProgressBar) findViewById(C5947R.id.step3);
        this.f18858d = (CircleProgressBar) findViewById(C5947R.id.step4);
        this.f18859e = (TextView) findViewById(C5947R.id.tv_step1);
        this.f18860f = (TextView) findViewById(C5947R.id.tv_step2);
        this.f18861g = (TextView) findViewById(C5947R.id.tv_step3);
        this.f18862h = (TextView) findViewById(C5947R.id.tv_step4);
    }

    /* renamed from: j */
    public void m22121j() {
        m22120i();
        this.f18859e.setTextColor(-12957707);
        this.f18860f.setTextColor(-12957707);
        this.f18861g.setTextColor(-12957707);
        this.f18862h.setTextColor(-12957707);
        this.f18855a.setCenterText("1");
        this.f18856b.setCenterText("2");
        this.f18857c.setCenterText("3");
        this.f18858d.setCenterText("4");
        this.f18855a.m22111f();
        this.f18855a.postDelayed(new Runnable() { // from class: com.chaoxing.aivoiceui.ui.view.e
            @Override // java.lang.Runnable
            public final void run() {
                ProgressStepView.m22112a(this.f18889a);
            }
        }, 1000L);
    }

    public void setStep(int i11) {
        m22120i();
        int i12 = 0;
        while (i12 < 4) {
            int i13 = i12 + 1;
            m22117f(i12).setCenterText(String.valueOf(i13));
            m22118g(i12).setTextColor(-12957707);
            i12 = i13;
        }
        for (int i14 = 0; i14 < 4; i14++) {
            CircleProgressBar circleProgressBarM22117f = m22117f(i14);
            if (i14 == i11) {
                circleProgressBarM22117f.m22111f();
                return;
            }
            TextView textViewM22118g = m22118g(i14);
            circleProgressBarM22117f.m22106a();
            textViewM22118g.setTextColor(-12957707);
        }
    }

    public ProgressStepView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m22119h();
    }
}
