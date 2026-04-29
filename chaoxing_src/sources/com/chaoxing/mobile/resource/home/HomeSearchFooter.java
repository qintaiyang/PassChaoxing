package com.chaoxing.mobile.resource.home;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class HomeSearchFooter extends RelativeLayout {

    /* renamed from: a */
    public Context f77853a;

    /* renamed from: b */
    public View f77854b;

    /* renamed from: a */
    public void m83662a() {
        ViewGroup.LayoutParams layoutParams = this.f77854b.getLayoutParams();
        layoutParams.height = 0;
        this.f77854b.setLayoutParams(layoutParams);
    }

    /* renamed from: b */
    public void m83663b() {
        ViewGroup.LayoutParams layoutParams = this.f77854b.getLayoutParams();
        layoutParams.height = -2;
        this.f77854b.setLayoutParams(layoutParams);
    }

    public HomeSearchFooter(Context context) {
        super(context);
        this.f77853a = context;
        this.f77854b = LayoutInflater.from(context).inflate(C8207R.layout.footer_home_search, (ViewGroup) null);
        addView(this.f77854b, new RelativeLayout.LayoutParams(-1, -2));
    }
}
