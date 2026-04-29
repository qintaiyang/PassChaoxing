package com.yanzhenjie.recyclerview;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37620b;
import m30.InterfaceC37623e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class SwipeMenuView extends LinearLayout implements View.OnClickListener {

    /* renamed from: a */
    public RecyclerView.ViewHolder f124388a;

    /* renamed from: b */
    public InterfaceC37623e f124389b;

    public SwipeMenuView(Context context) {
        this(context, null);
    }

    public SwipeMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public final ImageView m131399a(C37627i c37627i) {
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(c37627i.m154654c());
        return imageView;
    }

    /* renamed from: c */
    public final TextView m131401c(C37627i c37627i) {
        TextView textView = new TextView(getContext());
        textView.setText(c37627i.m154655d());
        textView.setGravity(17);
        int iM154657f = c37627i.m154657f();
        if (iM154657f > 0) {
            textView.setTextSize(2, iM154657f);
        }
        ColorStateList colorStateListM154659h = c37627i.m154659h();
        if (colorStateListM154659h != null) {
            textView.setTextColor(colorStateListM154659h);
        }
        int iM154656e = c37627i.m154656e();
        if (iM154656e != 0) {
            TextViewCompat.setTextAppearance(textView, iM154656e);
        }
        Typeface typefaceM154658g = c37627i.m154658g();
        if (typefaceM154658g != null) {
            textView.setTypeface(typefaceM154658g);
        }
        return textView;
    }

    public SwipeMenuView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        setGravity(16);
    }

    /* renamed from: b */
    public void m131400b(RecyclerView.ViewHolder viewHolder, C37624f c37624f, InterfaceC37620b interfaceC37620b, int i11, InterfaceC37623e interfaceC37623e) {
        removeAllViews();
        this.f124388a = viewHolder;
        this.f124389b = interfaceC37623e;
        List<C37627i> listM154642b = c37624f.m154642b();
        for (int i12 = 0; i12 < listM154642b.size(); i12++) {
            C37627i c37627i = listM154642b.get(i12);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(c37627i.m154661j(), c37627i.m154653b());
            layoutParams.weight = c37627i.m154660i();
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setId(i12);
            linearLayout.setGravity(17);
            linearLayout.setOrientation(1);
            linearLayout.setLayoutParams(layoutParams);
            ViewCompat.setBackground(linearLayout, c37627i.m154652a());
            linearLayout.setOnClickListener(this);
            addView(linearLayout);
            linearLayout.setTag(new C37625g(interfaceC37620b, i11, i12));
            if (c37627i.m154654c() != null) {
                linearLayout.addView(m131399a(c37627i));
            }
            if (!TextUtils.isEmpty(c37627i.m154655d())) {
                linearLayout.addView(m131401c(c37627i));
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC37623e interfaceC37623e = this.f124389b;
        if (interfaceC37623e != null) {
            interfaceC37623e.mo23861a7((C37625g) view.getTag(), this.f124388a.getAdapterPosition());
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
