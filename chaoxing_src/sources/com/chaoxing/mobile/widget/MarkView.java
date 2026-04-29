package com.chaoxing.mobile.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.GroupLable;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MarkView extends LinearLayout implements View.OnClickListener {

    /* renamed from: a */
    public TextView f86351a;

    /* renamed from: b */
    public ImageView f86352b;

    /* renamed from: c */
    public Context f86353c;

    /* renamed from: d */
    public boolean f86354d;

    /* renamed from: e */
    public GroupLable f86355e;

    /* renamed from: f */
    public InterfaceC23388a f86356f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.MarkView$a */
    public interface InterfaceC23388a {
        /* renamed from: a */
        void m93776a(GroupLable groupLable1, boolean isSelected);
    }

    public MarkView(Context context) {
        this(context, null);
    }

    public MarkView(Context context, AttributeSet attrs) {
        super(context, attrs);
        setOrientation(0);
        setGravity(17);
        setLayoutParams(new LinearLayout.LayoutParams(-2, (int) C6514d.m23592a(this.f86353c, 34.0f)));
        this.f86353c = context;
        m93774a();
    }

    /* renamed from: a */
    public void m93774a() {
        TextView textView = new TextView(this.f86353c);
        this.f86351a = textView;
        textView.setSingleLine(true);
        this.f86351a.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.f86351a.setTextSize(16.0f);
        this.f86351a.setTextColor(this.f86353c.getResources().getColor(C8207R.color.normal_gray));
        addView(this.f86351a);
        int width = (((int) ((C6515e.m23597b(C6515e.m23600e(this.f86353c)).getWidth() - C6514d.m23592a(this.f86353c, 20.0f)) - C6514d.m23592a(this.f86353c, 30.0f))) / 4) - m93775b();
        ImageView imageView = new ImageView(this.f86353c);
        this.f86352b = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) C6514d.m23592a(this.f86353c, 14.0f), (int) C6514d.m23592a(this.f86353c, 14.0f));
        if (width > 0) {
            layoutParams.leftMargin = (int) (width + C6514d.m23592a(this.f86353c, 6.0f));
        } else {
            layoutParams.leftMargin = (int) C6514d.m23592a(this.f86353c, 6.0f);
        }
        this.f86352b.setLayoutParams(layoutParams);
        addView(this.f86352b);
        setOnClickListener(this);
    }

    public GroupLable getGroupLable() {
        return this.f86355e;
    }

    @Override // android.view.View
    public boolean isSelected() {
        return this.f86354d;
    }

    public void setGroupLable(GroupLable groupLable) {
        this.f86355e = groupLable;
        m93775b();
    }

    public void setIvIcon(int resId) {
        ImageView imageView = this.f86352b;
        if (imageView != null) {
            imageView.setImageResource(resId);
        }
    }

    public void setOnMarkOnclickListener(InterfaceC23388a onMarkOnclickListener) {
        this.f86356f = onMarkOnclickListener;
    }

    @Override // android.view.View
    public void setSelected(boolean isSelected) {
        this.f86354d = isSelected;
    }

    public void setTvMarkName(String markName) {
        TextView textView = this.f86351a;
        if (textView != null) {
            textView.setText(markName);
        }
    }

    /* renamed from: b */
    public int m93775b() {
        return (int) (C6514d.m23595d(getContext(), 32) + C6514d.m23592a(getContext(), 20.0f) + C6514d.m23592a(getContext(), 20.0f));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        InterfaceC23388a interfaceC23388a = this.f86356f;
        if (interfaceC23388a != null) {
            interfaceC23388a.m93776a(this.f86355e, this.f86354d);
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
