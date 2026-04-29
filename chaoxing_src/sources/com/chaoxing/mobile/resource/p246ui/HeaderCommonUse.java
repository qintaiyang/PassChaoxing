package com.chaoxing.mobile.resource.p246ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class HeaderCommonUse extends RelativeLayout {

    /* renamed from: a */
    public Context f78685a;

    /* renamed from: b */
    public View f78686b;

    public HeaderCommonUse(Context context) {
        this(context, null);
    }

    public HeaderCommonUse(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public void m84467a() {
        this.f78686b.setVisibility(8);
    }

    /* renamed from: b */
    public final void m84468b() {
        this.f78686b = LayoutInflater.from(this.f78685a).inflate(C8207R.layout.header_common_use, (ViewGroup) null);
        addView(this.f78686b, new RelativeLayout.LayoutParams(-1, -2));
    }

    /* renamed from: c */
    public void m84469c() {
        this.f78686b.setVisibility(0);
    }

    public HeaderCommonUse(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f78685a = context;
        m84468b();
    }
}
