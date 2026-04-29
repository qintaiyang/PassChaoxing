package com.chaoxing.mobile.forward;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.view.WheelView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ForwardItem extends LinearLayout {

    /* renamed from: a */
    public Context f46073a;

    /* renamed from: b */
    public View f46074b;

    /* renamed from: c */
    public ImageButton f46075c;

    /* renamed from: d */
    public TextView f46076d;

    /* renamed from: e */
    public ForwardOption f46077e;

    public ForwardItem(Context context) {
        super(context);
        m51680b(context);
    }

    /* renamed from: b */
    public final void m51680b(Context context) {
        setOrientation(1);
        this.f46073a = context;
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.item_forward_header, (ViewGroup) null);
        this.f46074b = viewInflate;
        addView(viewInflate);
        this.f46075c = (ImageButton) this.f46074b.findViewById(C8207R.id.btn_icon);
        this.f46076d = (TextView) this.f46074b.findViewById(C8207R.id.tv_label);
    }

    public ForwardOption getForwardOption() {
        return this.f46077e;
    }

    public String getOption() {
        ForwardOption forwardOption = this.f46077e;
        if (forwardOption == null) {
            return null;
        }
        return forwardOption.getOption();
    }

    public void setData(ForwardOption option) {
        this.f46077e = option;
        if (option.isAvailable()) {
            this.f46075c.setImageResource(m51679a(this.f46073a, option.getIcon()));
        } else {
            this.f46075c.setImageResource(m51679a(this.f46073a, option.getDisabledIcon()));
        }
        this.f46076d.setText(option.getOption());
        if (option.isAvailable()) {
            this.f46076d.setTextColor(Color.parseColor("#5b5a5b"));
        } else {
            this.f46076d.setTextColor(Color.parseColor(WheelView.f45511y));
        }
    }

    public ForwardItem(Context context, AttributeSet attrs) {
        super(context, attrs);
        m51680b(context);
    }

    /* renamed from: a */
    public static final int m51679a(Context context, String name) {
        return context.getResources().getIdentifier(name, "drawable", context.getPackageName());
    }
}
