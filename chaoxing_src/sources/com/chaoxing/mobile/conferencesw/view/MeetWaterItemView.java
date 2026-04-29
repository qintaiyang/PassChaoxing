package com.chaoxing.mobile.conferencesw.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.util.C26117w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MeetWaterItemView extends RelativeLayout {

    /* renamed from: a */
    public MeetWaterTextView f38771a;

    /* renamed from: b */
    public MeetWaterTextView f38772b;

    /* renamed from: c */
    public String f38773c;

    /* renamed from: d */
    public String f38774d;

    public MeetWaterItemView(Context context) {
        super(context);
        this.f38773c = "";
        this.f38774d = "";
        m43768a();
    }

    /* renamed from: b */
    public void m43769b(String name, String number) {
        this.f38773c = name;
        this.f38774d = number;
        if (C26117w.m106867s(name)) {
            this.f38771a.setVisibility(8);
        } else {
            this.f38771a.setText(name);
            this.f38771a.setVisibility(0);
        }
        if (C26117w.m106867s(number)) {
            this.f38772b.setVisibility(8);
        } else {
            this.f38772b.setText(number);
            this.f38772b.setVisibility(0);
        }
    }

    public float getNeedWidth() {
        float fM43770e = !C26117w.m106867s(this.f38773c) ? this.f38771a.m43770e(this.f38773c) : 0.0f;
        if (!C26117w.m106867s(this.f38774d)) {
            fM43770e = Math.max(fM43770e, this.f38772b.m43770e(this.f38774d));
        }
        return fM43770e + (C6514d.m23592a(getContext(), 70.0f) * 2.0f);
    }

    /* renamed from: a */
    public final void m43768a() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C8207R.layout.meet_water_item, (ViewGroup) null);
        this.f38771a = (MeetWaterTextView) viewInflate.findViewById(C8207R.id.waterName);
        this.f38772b = (MeetWaterTextView) viewInflate.findViewById(C8207R.id.waterNumber);
        addView(viewInflate, new RelativeLayout.LayoutParams(-2, -2));
    }

    public MeetWaterItemView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f38773c = "";
        this.f38774d = "";
        m43768a();
    }

    public MeetWaterItemView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f38773c = "";
        this.f38774d = "";
        m43768a();
    }
}
