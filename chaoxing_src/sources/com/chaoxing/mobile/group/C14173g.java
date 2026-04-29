package com.chaoxing.mobile.group;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import rw.C39620a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14173g {

    /* renamed from: a */
    public c f48707a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.g$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f48708a;

        /* renamed from: b */
        public final /* synthetic */ String f48709b;

        public a(final PopupWindow val$pw, final String val$menu) {
            this.f48708a = val$pw;
            this.f48709b = val$menu;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f48708a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f48708a.dismiss();
            }
            C14173g.this.f48707a.mo54633a(this.f48709b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.g$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f48711a;

        /* renamed from: b */
        public final /* synthetic */ String f48712b;

        public b(final PopupWindow val$pw, final String val$menu) {
            this.f48711a = val$pw;
            this.f48712b = val$menu;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f48711a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f48711a.dismiss();
            }
            C14173g.this.f48707a.mo54633a(this.f48712b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.g$c */
    public interface c {
        /* renamed from: a */
        void mo54633a(String menu);
    }

    /* renamed from: d */
    public final int m54632d(View parentView) {
        int[] iArr = new int[2];
        parentView.getLocationOnScreen(iArr);
        return iArr[1];
    }

    /* renamed from: a */
    public void m54629a(Context context, View parent, String[] menus) {
        m54630b(context, parent, menus, 16);
    }

    /* renamed from: c */
    public void m54631c(c onAttachmentLongClickListener) {
        this.f48707a = onAttachmentLongClickListener;
    }

    /* renamed from: b */
    public void m54630b(Context context, View parent, String[] menus, int offsety) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        View viewInflate = layoutInflaterFrom.inflate(C8207R.layout.pw_toolbar_1_group, (ViewGroup) null);
        viewInflate.findViewById(C8207R.id.btn).setVisibility(8);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C8207R.id.llItems);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        popupWindow.setOutsideTouchable(true);
        for (int i11 = 0; i11 < menus.length; i11++) {
            String str = menus[i11];
            if (i11 == 0) {
                View viewInflate2 = layoutInflaterFrom.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
                viewInflate2.findViewById(C8207R.id.show_divler).setVisibility(8);
                Button button = (Button) viewInflate2.findViewById(C8207R.id.btn1);
                linearLayout.addView(viewInflate2);
                button.setText(str);
                button.setOnClickListener(new a(popupWindow, str));
            } else {
                View viewInflate3 = layoutInflaterFrom.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
                Button button2 = (Button) viewInflate3.findViewById(C8207R.id.btn1);
                linearLayout.addView(viewInflate3);
                button2.setText(str);
                button2.setOnClickListener(new b(popupWindow, str));
            }
        }
        C39620a.m160855c(popupWindow, parent, popupWindow.getContentView().findViewById(C8207R.id.rlContent));
    }
}
