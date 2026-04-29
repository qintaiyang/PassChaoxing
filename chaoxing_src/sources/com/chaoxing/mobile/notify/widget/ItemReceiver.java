package com.chaoxing.mobile.notify.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ItemReceiver extends RelativeLayout {

    /* renamed from: a */
    public TextView f72121a;

    /* renamed from: b */
    public ImageView f72122b;

    /* renamed from: c */
    public ImageView f72123c;

    /* renamed from: d */
    public LinearLayout f72124d;

    public ItemReceiver(Context context) {
        super(context);
        m77509a();
    }

    public ItemReceiver(Context context, AttributeSet attrs) {
        super(context, attrs);
        m77509a();
    }

    /* renamed from: a */
    public final void m77509a() {
        LayoutInflater.from(getContext()).inflate(C8207R.layout.item_receiver2, this);
        this.f72121a = (TextView) findViewById(C8207R.id.tv_name);
        this.f72122b = (ImageView) findViewById(C8207R.id.ivDelete);
        this.f72123c = (ImageView) findViewById(C8207R.id.iv_icon);
        this.f72124d = (LinearLayout) findViewById(C8207R.id.ll_receiver);
    }

    @Override // android.view.View
    public void setSelected(boolean selected) {
        super.setSelected(selected);
        if (selected) {
            this.f72124d.setBackgroundResource(C8207R.drawable.bg_receiver_item_select);
            this.f72122b.setVisibility(0);
        } else {
            this.f72124d.setBackgroundResource(C8207R.drawable.bg_receiver_item);
            this.f72122b.setVisibility(8);
        }
    }
}
