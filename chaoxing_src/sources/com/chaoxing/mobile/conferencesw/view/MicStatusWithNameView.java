package com.chaoxing.mobile.conferencesw.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MicStatusWithNameView extends LinearLayout {

    /* renamed from: a */
    public MicStatusView f38800a;

    /* renamed from: b */
    public TextView f38801b;

    /* renamed from: c */
    public int f38802c;

    public MicStatusWithNameView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m43787a() {
        setOrientation(0);
        setGravity(16);
        int iM23592a = (int) C6514d.m23592a(getContext(), 14.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iM23592a, iM23592a);
        this.f38800a = new MicStatusView(getContext());
        layoutParams.leftMargin = (int) C6514d.m23592a(getContext(), 4.0f);
        addView(this.f38800a, layoutParams);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.leftMargin = (int) C6514d.m23592a(getContext(), 4.0f);
        TextView textView = new TextView(getContext());
        this.f38801b = textView;
        textView.setTextColor(-1);
        this.f38801b.setTextSize(10.0f);
        this.f38801b.setMaxLines(1);
        this.f38801b.setEllipsize(TextUtils.TruncateAt.END);
        addView(this.f38801b, layoutParams2);
    }

    public MicStatusWithNameView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        m43787a();
    }

    public void setFrom(int from) {
        this.f38802c = from;
        this.f38800a.setFrom(from);
    }
}
