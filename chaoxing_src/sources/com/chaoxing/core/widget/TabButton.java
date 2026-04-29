package com.chaoxing.core.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class TabButton extends FrameLayout {

    /* renamed from: a */
    public Context f21217a;

    /* renamed from: b */
    public int f21218b;

    /* renamed from: c */
    public ViewOnClickListenerC6816b f21219c;

    /* renamed from: d */
    public Drawable f21220d;

    /* renamed from: e */
    public String f21221e;

    /* renamed from: f */
    public ImageView f21222f;

    /* renamed from: g */
    public TextView f21223g;

    /* renamed from: h */
    public boolean f21224h;

    /* renamed from: i */
    public int f21225i;

    public TabButton(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f21218b = -1;
        this.f21217a = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C25727R.styleable.TabButton);
        this.f21218b = typedArrayObtainStyledAttributes.getInteger(C25727R.styleable.TabButton_itemId, -1);
        this.f21221e = typedArrayObtainStyledAttributes.getString(C25727R.styleable.TabButton_label);
        this.f21225i = typedArrayObtainStyledAttributes.getResourceId(C25727R.styleable.TabButton_tabLayout, C25727R.layout.tab_button);
        this.f21224h = typedArrayObtainStyledAttributes.getBoolean(C25727R.styleable.TabButton_selected, false);
        typedArrayObtainStyledAttributes.recycle();
        m24958b();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.core.widget.TabButton$b */
    public class ViewOnClickListenerC6816b implements View.OnClickListener {
        public ViewOnClickListenerC6816b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TabButton.this.getTabHost().m24959a(TabButton.this.f21218b, TabButton.this);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: b */
    public final void m24958b() {
        if (this.f21219c == null) {
            this.f21219c = new ViewOnClickListenerC6816b();
        }
        setOnClickListener(this.f21219c);
        LayoutInflater.from(getContext()).inflate(this.f21225i, this);
        if (this.f21220d != null) {
            ImageView imageView = (ImageView) findViewById(C25727R.id.tab_button_icon);
            this.f21222f = imageView;
            imageView.setImageDrawable(this.f21220d);
        }
        if (this.f21221e != null) {
            TextView textView = (TextView) findViewById(C25727R.id.tab_button_label);
            this.f21223g = textView;
            textView.setText(this.f21221e);
        }
    }

    public int getItemId() {
        return this.f21218b;
    }

    public void setItemId(int itemId) {
        this.f21218b = itemId;
    }

    public TabHost getTabHost() {
        ViewParent parent = getParent();
        if (parent instanceof TabHost) {
            return (TabHost) parent;
        }
        throw new IllegalStateException("TabButton should be in a TabHost.");
    }

    public TabButton(Context context) {
        super(context);
        this.f21218b = -1;
        m24958b();
    }
}
