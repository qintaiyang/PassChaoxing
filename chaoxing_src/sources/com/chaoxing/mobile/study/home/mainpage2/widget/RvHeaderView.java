package com.chaoxing.mobile.study.home.mainpage2.widget;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RvHeaderView extends FrameLayout {

    /* renamed from: a */
    public TextView f83391a;

    public RvHeaderView(@NonNull Context context) {
        this(context, null);
    }

    public RvHeaderView(@NonNull Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public final void m90308a() {
        TextView textView = new TextView(getContext());
        this.f83391a = textView;
        textView.setTextSize(2, 14.0f);
        this.f83391a.setTextColor(Color.parseColor("#999999"));
        this.f83391a.setSingleLine();
        this.f83391a.setEllipsize(TextUtils.TruncateAt.END);
        this.f83391a.setGravity(17);
        addView(this.f83391a, new FrameLayout.LayoutParams(-1, -2));
    }

    public void setTitle(String title) {
        this.f83391a.setText(title);
    }

    public RvHeaderView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m90308a();
    }
}
