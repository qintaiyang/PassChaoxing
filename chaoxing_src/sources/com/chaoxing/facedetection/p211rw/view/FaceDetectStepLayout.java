package com.chaoxing.facedetection.p211rw.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.chaoxing.facedetection.p211rw.C6878R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class FaceDetectStepLayout extends LinearLayout {

    /* renamed from: a */
    public FaceDetectStepView f21632a;

    /* renamed from: b */
    public FaceDetectStepView f21633b;

    /* renamed from: c */
    public FaceDetectStepView f21634c;

    /* renamed from: d */
    public View f21635d;

    /* renamed from: e */
    public View f21636e;

    public FaceDetectStepLayout(Context context) {
        this(context, null);
    }

    public void setMaxStep(int i11) {
        setVisibility(i11 > 1 ? 0 : 8);
        View view = this.f21636e;
        if (view != null) {
            view.setVisibility(i11 > 2 ? 0 : 8);
        }
        FaceDetectStepView faceDetectStepView = this.f21634c;
        if (faceDetectStepView != null) {
            faceDetectStepView.setVisibility(i11 > 2 ? 0 : 8);
        }
    }

    public void setStep(int i11) {
        if (i11 == 0) {
            this.f21632a.setState(1);
            this.f21633b.setState(0);
            this.f21634c.setState(0);
            return;
        }
        if (i11 == 1) {
            this.f21632a.setState(2);
            this.f21633b.setState(1);
            this.f21634c.setState(0);
        } else if (i11 == 2) {
            this.f21632a.setState(2);
            this.f21633b.setState(2);
            this.f21634c.setState(1);
        } else if (i11 >= 3) {
            this.f21632a.setState(2);
            this.f21633b.setState(2);
            this.f21634c.setState(2);
        }
    }

    public FaceDetectStepLayout(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public final void m25374a() {
        this.f21632a = (FaceDetectStepView) findViewById(C6878R.id.view_detect_step1);
        this.f21633b = (FaceDetectStepView) findViewById(C6878R.id.view_detect_step2);
        this.f21634c = (FaceDetectStepView) findViewById(C6878R.id.view_detect_step3);
        this.f21635d = findViewById(C6878R.id.view_divider1);
        this.f21636e = findViewById(C6878R.id.view_divider2);
    }

    public FaceDetectStepLayout(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        m25374a();
    }
}
