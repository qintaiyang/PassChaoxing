package com.chaoxing.mobile.common;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import rw.C39620a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.common.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10889k {

    /* renamed from: a */
    public PopupWindow f36898a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.common.k$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ b f36899a;

        /* renamed from: b */
        public final /* synthetic */ String f36900b;

        public a(final b val$listener, final String val$option) {
            this.f36899a = val$listener;
            this.f36900b = val$option;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            b bVar = this.f36899a;
            if (bVar != null) {
                bVar.mo41506a(C10889k.this.f36898a, this.f36900b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.common.k$b */
    public interface b {
        /* renamed from: a */
        void mo41506a(PopupWindow pw2, String option);
    }

    /* renamed from: b */
    public PopupWindow m41502b() {
        return this.f36898a;
    }

    /* renamed from: d */
    public void m41504d(View anchor) {
        View contentView = this.f36898a.getContentView();
        contentView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = contentView.getMeasuredWidth();
        int measuredHeight = contentView.getMeasuredHeight();
        this.f36898a.showAsDropDown(anchor, (anchor.getWidth() - measuredWidth) / 2, -(anchor.getHeight() + measuredHeight));
    }

    /* renamed from: e */
    public void m41505e(Context context, View anchor) {
        PopupWindow popupWindow = this.f36898a;
        C39620a.m160855c(popupWindow, anchor, popupWindow.getContentView().findViewById(C25727R.id.rlContent));
    }

    /* renamed from: c */
    public C10889k m41503c(Context context, final List<String> items, final b listener) {
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.pw_toolbar_1_group, (ViewGroup) null);
        viewInflate.findViewById(C8207R.id.btn).setVisibility(8);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C8207R.id.llItems);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
        this.f36898a = popupWindow;
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        this.f36898a.setOutsideTouchable(true);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        for (int i11 = 0; i11 < items.size(); i11++) {
            View viewInflate2 = layoutInflaterFrom.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
            if (i11 == 0) {
                viewInflate2.findViewById(C8207R.id.show_divler).setVisibility(8);
            }
            TextView textView = (TextView) viewInflate2.findViewById(C8207R.id.btn1);
            String str = items.get(i11);
            textView.setText(str);
            textView.setOnClickListener(new a(listener, str));
            linearLayout.addView(viewInflate2);
        }
        return this;
    }
}
