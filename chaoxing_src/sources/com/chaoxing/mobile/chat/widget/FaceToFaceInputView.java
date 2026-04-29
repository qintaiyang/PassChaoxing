package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class FaceToFaceInputView extends LinearLayout {

    /* renamed from: c */
    public static final int f34077c = 4;

    /* renamed from: d */
    public static final int f34078d = 1;

    /* renamed from: a */
    public StringBuilder f34079a;

    /* renamed from: b */
    public TextView[] f34080b;

    public FaceToFaceInputView(Context context) {
        super(context);
        this.f34079a = new StringBuilder();
        this.f34080b = new TextView[4];
        m38701d();
    }

    /* renamed from: a */
    public boolean m38698a(String text) {
        int length = this.f34079a.length();
        if (length == 4) {
            return true;
        }
        this.f34079a.append(text);
        m38702e(this.f34080b[length], text);
        return this.f34079a.length() == 4;
    }

    /* renamed from: b */
    public void m38699b() {
        this.f34079a = new StringBuilder();
        for (TextView textView : this.f34080b) {
            textView.setText("");
        }
    }

    /* renamed from: c */
    public void m38700c() {
        int length = this.f34079a.length();
        if (length == 0) {
            return;
        }
        m38702e(this.f34080b[length - 1], "");
        this.f34079a.deleteCharAt(r0.length() - 1);
    }

    /* renamed from: d */
    public final void m38701d() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) C6514d.m23592a(getContext(), 28.0f), (int) C6514d.m23592a(getContext(), 50.0f));
        for (int i11 = 0; i11 < 4; i11++) {
            TextView faceToFaceInputItemView = new FaceToFaceInputItemView(getContext());
            faceToFaceInputItemView.setGravity(17);
            faceToFaceInputItemView.setTextSize(36.0f);
            faceToFaceInputItemView.setTextColor(-16737793);
            m38702e(faceToFaceInputItemView, "");
            if (i11 > 0) {
                layoutParams.leftMargin = (int) C6514d.m23592a(getContext(), 7.0f);
            }
            addView(faceToFaceInputItemView, layoutParams);
            this.f34080b[i11] = faceToFaceInputItemView;
        }
    }

    public String getInputText() {
        return this.f34079a.toString();
    }

    /* renamed from: e */
    public void m38702e(TextView textView, String text) {
        textView.setText(text);
    }

    public FaceToFaceInputView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f34079a = new StringBuilder();
        this.f34080b = new TextView[4];
        m38701d();
    }
}
