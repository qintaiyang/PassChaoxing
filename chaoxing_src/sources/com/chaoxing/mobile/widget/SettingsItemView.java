package com.chaoxing.mobile.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.widget.Switch;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SettingsItemView extends RelativeLayout {

    /* renamed from: a */
    public int f86438a;

    /* renamed from: b */
    public TextView f86439b;

    /* renamed from: c */
    public ImageView f86440c;

    /* renamed from: d */
    public Switch f86441d;

    /* renamed from: e */
    public TextView f86442e;

    /* renamed from: f */
    public ImageView f86443f;

    /* renamed from: g */
    public TextView f86444g;

    /* renamed from: h */
    public View f86445h;

    public SettingsItemView(Context context) {
        super(context);
        this.f86438a = C8207R.layout.settings_item_view;
        m93825a();
    }

    public void setRightTitle(CharSequence text) {
        this.f86442e.setText(text);
    }

    public void setTitle(CharSequence text) {
        this.f86439b.setText(text);
    }

    /* renamed from: b */
    public void m93826b(int icon, float degree) {
        this.f86443f.setImageResource(icon);
        this.f86443f.setRotation(degree);
        this.f86443f.setVisibility(0);
    }

    /* renamed from: c */
    public void m93827c(int left, int top2, int right, int bottom) {
        this.f86442e.setPadding(left, top2, right, bottom);
    }

    public void setDivideLineVisibility(int visibility) {
        this.f86445h.setVisibility(visibility);
    }

    public void setHintText(String text) {
        this.f86444g.setText(text);
    }

    public void setHintVisibility(int visibility) {
        this.f86444g.setVisibility(visibility);
    }

    public void setIcon(Drawable icon) {
        this.f86439b.setCompoundDrawables(icon, null, null, null);
        this.f86439b.setCompoundDrawablePadding((int) C6514d.m23592a(getContext(), 10.0f));
    }

    public void setRightArrowVisibility(int visibility) {
        this.f86440c.setVisibility(visibility);
    }

    public void setRightTitle(int resId) {
        this.f86442e.setText(resId);
    }

    public void setRightTitleVisibility(int visibility) {
        this.f86442e.setVisibility(visibility);
    }

    public void setSwitchCheckChangedListener(CompoundButton.OnCheckedChangeListener listener) {
        this.f86441d.setOnCheckedChangeListener(listener);
    }

    public void setSwitchChecked(boolean checked) {
        this.f86441d.setChecked(checked);
    }

    public void setSwitchVisibility(int visibility) {
        this.f86441d.setVisibility(visibility);
    }

    public void setTitle(int resId) {
        this.f86439b.setText(resId);
    }

    public void setTitleVisibility(int visibility) {
        this.f86439b.setVisibility(visibility);
    }

    /* renamed from: a */
    public final void m93825a() {
        View.inflate(getContext(), this.f86438a, this);
        this.f86439b = (TextView) findViewById(C8207R.id.tvTitle);
        this.f86442e = (TextView) findViewById(C8207R.id.tvRightTitle);
        this.f86440c = (ImageView) findViewById(C8207R.id.ivRightArrow);
        this.f86441d = (Switch) findViewById(C8207R.id.switcher);
        this.f86444g = (TextView) findViewById(C8207R.id.tvHint);
        this.f86443f = (ImageView) findViewById(C8207R.id.siPic);
        this.f86445h = findViewById(C8207R.id.divideLine);
    }

    public SettingsItemView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f86438a = C8207R.layout.settings_item_view;
        m93825a();
    }

    public SettingsItemView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f86438a = C8207R.layout.settings_item_view;
        m93825a();
    }
}
