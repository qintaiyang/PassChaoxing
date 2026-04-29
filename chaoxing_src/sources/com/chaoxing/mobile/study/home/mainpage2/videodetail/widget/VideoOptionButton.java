package com.chaoxing.mobile.study.home.mainpage2.videodetail.widget;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class VideoOptionButton extends LinearLayout {

    /* renamed from: a */
    public ImageView f83254a;

    /* renamed from: b */
    public TextView f83255b;

    public VideoOptionButton(Context context) {
        this(context, null);
    }

    public VideoOptionButton(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public final void m90150a() {
        ImageView imageView = new ImageView(getContext());
        this.f83254a = imageView;
        addView(imageView, new ViewGroup.LayoutParams(-2, -2));
        TextView textView = new TextView(getContext());
        this.f83255b = textView;
        textView.setTextSize(2, 11.0f);
        this.f83255b.setTextColor(Color.parseColor("#333333"));
        this.f83255b.setSingleLine();
        this.f83255b.setEllipsize(TextUtils.TruncateAt.END);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        marginLayoutParams.topMargin = (int) C6514d.m23592a(getContext(), 4.0f);
        addView(this.f83255b, marginLayoutParams);
    }

    /* renamed from: b */
    public void m90151b(String text, @ColorInt int color) {
        this.f83255b.setText(text);
        this.f83255b.setTextColor(color);
    }

    public void setDesc(String text) {
        this.f83255b.setText(text);
        this.f83255b.setTextColor(Color.parseColor("#333333"));
    }

    public void setImage(@DrawableRes int resId) {
        this.f83254a.setImageResource(resId);
    }

    public VideoOptionButton(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        setOrientation(1);
        setGravity(1);
        m90150a();
    }
}
