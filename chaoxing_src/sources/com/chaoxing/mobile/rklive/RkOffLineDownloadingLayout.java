package com.chaoxing.mobile.rklive;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
class RkOffLineDownloadingLayout extends RelativeLayout {

    /* renamed from: a */
    public TextView f80031a;

    public RkOffLineDownloadingLayout(Context context) {
        super(context);
        m85859a();
    }

    /* renamed from: b */
    public void m85860b(int resId) {
        this.f80031a.setText(resId);
    }

    /* renamed from: c */
    public void m85861c(CharSequence content) {
        this.f80031a.setText(content);
    }

    public RkOffLineDownloadingLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        m85859a();
    }

    /* renamed from: a */
    public final void m85859a() {
        int iM23592a = (int) C6514d.m23592a(getContext(), 15.0f);
        setPadding(iM23592a, iM23592a, iM23592a, iM23592a);
        setBackgroundColor(getResources().getColor(C8207R.color.white));
        LayoutInflater.from(getContext()).inflate(C8207R.layout.view_rk_offline_downloading, this);
        this.f80031a = (TextView) findViewById(C8207R.id.title);
    }

    public RkOffLineDownloadingLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m85859a();
    }
}
