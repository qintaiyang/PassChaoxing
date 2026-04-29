package com.chaoxing.mobile.study.home.invitecode.search;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class InviteHeader extends RelativeLayout {
    public InviteHeader(Context context) {
        this(context, null);
    }

    public InviteHeader(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public final Drawable m88294a() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-657672);
        gradientDrawable.setCornerRadius(C6514d.m23592a(getContext(), 15.0f));
        return gradientDrawable;
    }

    public InviteHeader(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m88295b();
    }

    /* renamed from: b */
    public final void m88295b() {
        int iM23592a = (int) C6514d.m23592a(getContext(), 15.0f);
        int iM23592a2 = (int) C6514d.m23592a(getContext(), 10.0f);
        setPadding(iM23592a, iM23592a2, iM23592a, iM23592a2);
        View.inflate(getContext(), C8207R.layout.view_invite_code_header, this);
        findViewById(C8207R.id.rl_container).setBackground(m88294a());
    }
}
