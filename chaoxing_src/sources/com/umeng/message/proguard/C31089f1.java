package com.umeng.message.proguard;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.umeng.message.push.C31318R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.f1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31089f1 {

    /* renamed from: a */
    public final C31086e9 f119893a;

    /* renamed from: b */
    public final ImageView f119894b;

    /* renamed from: c */
    public final C31154l0 f119895c;

    /* renamed from: d */
    public ViewOnClickListenerC31080e3 f119896d;

    public C31089f1(Activity activity, C31086e9 c31086e9) {
        float f11;
        float f12;
        FrameLayout.LayoutParams layoutParams;
        this.f119893a = c31086e9;
        C31154l0 c31154l0 = new C31154l0(activity);
        this.f119895c = c31154l0;
        c31154l0.setClipChildren(false);
        c31154l0.setClipToPadding(false);
        c31154l0.setClickable(true);
        int iM126813a = AbstractC31231s0.m126813a(8.0f);
        c31154l0.setBackgroundDrawable(new ShapeDrawable(new C31088f0(iM126813a)));
        float f13 = iM126813a;
        c31154l0.setElevation(f13);
        c31154l0.setTranslationZ(f13);
        if (AbstractC31121i0.m126749a(c31086e9.f119884a.f119945b.optInt("style", -1)) == 1) {
            ImageView imageView = new ImageView(activity);
            imageView.setImageDrawable(new C31220r0(c31086e9.f119886c, iM126813a));
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            imageView.setLayoutParams(new FrameLayout.LayoutParams(-2, -1));
            c31154l0.addView(imageView);
            f11 = 4.0f;
            f12 = 10.0f;
        } else {
            LinearLayout linearLayout = new LinearLayout(activity);
            linearLayout.setOrientation(0);
            linearLayout.setPadding(AbstractC31231s0.m126813a(12.0f), 0, AbstractC31231s0.m126813a(26.0f), 0);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
            layoutParams2.gravity = 16;
            linearLayout.setLayoutParams(layoutParams2);
            c31154l0.addView(linearLayout);
            Bitmap bitmap = c31086e9.f119886c;
            if (bitmap == null || bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) {
                f11 = 4.0f;
                f12 = 10.0f;
            } else {
                ImageView imageView2 = new ImageView(activity);
                f11 = 4.0f;
                int iM126813a2 = AbstractC31231s0.m126813a(48.0f);
                f12 = 10.0f;
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams((bitmap.getWidth() * iM126813a2) / bitmap.getHeight(), iM126813a2);
                layoutParams3.gravity = 16;
                layoutParams3.setMarginStart(AbstractC31231s0.m126813a(4.0f));
                linearLayout.addView(imageView2, layoutParams3);
                imageView2.setImageDrawable(new C31220r0(bitmap, iM126813a));
            }
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams4.gravity = 16;
            if (bitmap != null) {
                layoutParams4.setMarginStart(AbstractC31231s0.m126813a(f12));
            }
            LinearLayout linearLayout2 = new LinearLayout(activity);
            linearLayout2.setOrientation(1);
            linearLayout.addView(linearLayout2, layoutParams4);
            TextView textView = new TextView(activity);
            textView.setText(c31086e9.f119884a.f119945b.optString("title"));
            textView.setSingleLine();
            textView.setMaxLines(1);
            textView.setTypeface(Typeface.DEFAULT_BOLD);
            textView.setTextColor(-14341836);
            textView.setTextSize(2, 16.0f);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView.setEllipsize(truncateAt);
            linearLayout2.addView(textView);
            TextView textView2 = new TextView(activity);
            textView2.setText(c31086e9.f119884a.f119945b.optString("content"));
            textView2.setTextColor(-14341836);
            textView2.setSingleLine();
            textView2.setMaxLines(1);
            textView2.setTextSize(2, 14.0f);
            textView2.setEllipsize(truncateAt);
            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams5.topMargin = AbstractC31231s0.m126813a(f11);
            linearLayout2.addView(textView2, layoutParams5);
        }
        int iM126813a3 = AbstractC31231s0.m126813a(24.0f);
        int iM126813a4 = AbstractC31231s0.m126813a(f12);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(iM126813a3, iM126813a3);
        layoutParams6.gravity = 8388661;
        ImageView imageView3 = new ImageView(activity);
        imageView3.setImageResource(C31318R.drawable.umeng_p_fb_close);
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        imageView3.setScaleType(scaleType);
        imageView3.setLayoutParams(layoutParams6);
        int iM126813a5 = AbstractC31231s0.m126813a(f11);
        imageView3.setPadding(iM126813a5, iM126813a4, iM126813a4, iM126813a5);
        c31154l0.addView(imageView3);
        this.f119894b = imageView3;
        if (c31086e9.f119884a.f119945b.optInt("ic", 0) == 1) {
            ImageView imageView4 = new ImageView(activity);
            if (AbstractC31121i0.m126749a(c31086e9.f119884a.f119945b.optInt("style", -1)) == 1) {
                layoutParams = new FrameLayout.LayoutParams(AbstractC31231s0.m126813a(20.0f), AbstractC31231s0.m126813a(f12));
                layoutParams.gravity = 8388691;
                imageView4.setImageResource(C31318R.drawable.umeng_p_fb_mark);
            } else {
                layoutParams = new FrameLayout.LayoutParams(AbstractC31231s0.m126813a(24.0f), AbstractC31231s0.m126813a(f12));
                layoutParams.gravity = 8388693;
                layoutParams.setMarginEnd(iM126813a5);
                layoutParams.bottomMargin = iM126813a5;
                imageView4.setImageResource(C31318R.drawable.umeng_p_fi_mark);
            }
            imageView4.setScaleType(scaleType);
            imageView4.setLayoutParams(layoutParams);
            c31154l0.addView(imageView4);
        }
    }
}
