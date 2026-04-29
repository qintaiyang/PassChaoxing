package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SmilesViewGroup extends RelativeLayout {

    /* renamed from: e */
    public static final int f34270e = 0;

    /* renamed from: f */
    public static final int f34271f = 1;

    /* renamed from: g */
    public static final int f34272g = 2;

    /* renamed from: a */
    public SmilesScrollView f34273a;

    /* renamed from: b */
    public ImageView f34274b;

    /* renamed from: c */
    public int f34275c;

    /* renamed from: d */
    public int f34276d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.chaoxing.mobile.chat.widget.SmilesViewGroup$a */
    public @interface InterfaceC10170a {
    }

    public SmilesViewGroup(@NonNull Context context) {
        this(context, null);
    }

    public SmilesViewGroup(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.f34273a = new SmilesScrollView(getContext());
        addView(this.f34273a, new ViewGroup.LayoutParams(-1, -1));
        ImageView imageView = new ImageView(getContext());
        this.f34274b = imageView;
        imageView.setImageResource(SmileUtils.getDelSmileData().f33456b);
        this.f34274b.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.widget.a1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SmilesViewGroup.m38848a(this.f34459a, view);
            }
        });
        this.f34274b.setPadding((int) C6514d.m23592a(getContext(), 8.0f), (int) C6514d.m23592a(getContext(), 8.0f), (int) C6514d.m23592a(getContext(), 15.0f), (int) C6514d.m23592a(getContext(), 12.0f));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = (int) C6514d.m23592a(getContext(), 164.0f);
        this.f34275c = (int) C6514d.m23592a(getContext(), 164.0f);
        layoutParams.addRule(11);
        addView(this.f34274b, layoutParams);
    }

    public SmilesView getSmilesView() {
        return this.f34273a.getSmilesView();
    }

    public void setShowDelStatus(int showDelStatus) {
        this.f34276d = showDelStatus;
        if (showDelStatus == 0) {
            this.f34274b.setVisibility(8);
            getSmilesView().setDelBtnTop(-1);
        } else {
            this.f34274b.setVisibility(0);
            getSmilesView().setDelBtnTop(this.f34275c);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m38848a(SmilesViewGroup smilesViewGroup, View view) {
        smilesViewGroup.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (smilesViewGroup.getSmilesView().getOnItemClickListener() != null) {
            smilesViewGroup.getSmilesView().getOnItemClickListener().mo37985a(SmileUtils.getDelSmileData());
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
