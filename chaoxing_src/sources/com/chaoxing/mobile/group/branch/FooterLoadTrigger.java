package com.chaoxing.mobile.group.branch;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class FooterLoadTrigger extends RelativeLayout {

    /* renamed from: a */
    public Context f46984a;

    /* renamed from: b */
    public View f46985b;

    /* renamed from: a */
    public void m52705a() {
        ViewGroup.LayoutParams layoutParams = this.f46985b.getLayoutParams();
        layoutParams.height = 0;
        this.f46985b.setLayoutParams(layoutParams);
    }

    /* renamed from: b */
    public void m52706b() {
        ViewGroup.LayoutParams layoutParams = this.f46985b.getLayoutParams();
        layoutParams.height = -2;
        this.f46985b.setLayoutParams(layoutParams);
    }

    public FooterLoadTrigger(Context context) {
        super(context);
        this.f46984a = context;
        this.f46985b = LayoutInflater.from(context).inflate(C8207R.layout.footer_load_trigger, (ViewGroup) null);
        addView(this.f46985b, new RelativeLayout.LayoutParams(-1, -2));
    }
}
