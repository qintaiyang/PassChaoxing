package com.chaoxing.facedetection.p211rw.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.chaoxing.facedetection.p211rw.C6878R;
import com.chaoxing.facedetection.p211rw.util.C6893d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class FaceDetectStepView extends AppCompatImageView {

    /* renamed from: e */
    public static final int f21637e = 0;

    /* renamed from: f */
    public static final int f21638f = 1;

    /* renamed from: g */
    public static final int f21639g = 2;

    /* renamed from: a */
    public int f21640a;

    /* renamed from: b */
    public int f21641b;

    /* renamed from: c */
    public int f21642c;

    /* renamed from: d */
    public int f21643d;

    public FaceDetectStepView(Context context) {
        this(context, null);
    }

    private void setMargin(boolean z11) {
        int iM25364b = z11 ? 0 : C6893d.m25364b(getContext(), 10.0f);
        setPadding(iM25364b, 0, iM25364b, 0);
    }

    public void setState(int i11) {
        if (i11 == 0) {
            setImageResource(this.f21641b);
            setMargin(false);
        } else if (1 == i11) {
            setImageResource(this.f21640a);
            setMargin(true);
        } else if (2 == i11) {
            setImageResource(this.f21642c);
            setMargin(false);
        }
    }

    public FaceDetectStepView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FaceDetectStepView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C6878R.styleable.face_DetectStepView);
        this.f21641b = typedArrayObtainStyledAttributes.getResourceId(C6878R.styleable.face_DetectStepView_face_drawable_not_select, 0);
        this.f21640a = typedArrayObtainStyledAttributes.getResourceId(C6878R.styleable.face_DetectStepView_face_drawable_select, 0);
        this.f21642c = typedArrayObtainStyledAttributes.getResourceId(C6878R.styleable.face_DetectStepView_face_drawable_complete, 0);
        this.f21643d = typedArrayObtainStyledAttributes.getInteger(C6878R.styleable.face_DetectStepView_face_default_state, 0);
        typedArrayObtainStyledAttributes.recycle();
        setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        setState(this.f21643d);
    }
}
