package p1063wv;

import android.R;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.util.C6778g;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: wv.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41241b {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: wv.b$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f149761a;

        /* renamed from: b */
        public final /* synthetic */ d f149762b;

        /* renamed from: c */
        public final /* synthetic */ String f149763c;

        public a(final PopupWindow val$pw, final d val$listener, final String val$option) {
            this.f149761a = val$pw;
            this.f149762b = val$listener;
            this.f149763c = val$option;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f149761a.dismiss();
            d dVar = this.f149762b;
            if (dVar != null) {
                dVar.mo83031a(this.f149763c);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: wv.b$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f149765a;

        /* renamed from: b */
        public final /* synthetic */ d f149766b;

        public b(final PopupWindow val$pw, final d val$listener) {
            this.f149765a = val$pw;
            this.f149766b = val$listener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f149765a.dismiss();
            d dVar = this.f149766b;
            if (dVar != null) {
                dVar.onCancel();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: wv.b$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f149768a;

        /* renamed from: b */
        public final /* synthetic */ d f149769b;

        public c(final PopupWindow val$pw, final d val$listener) {
            this.f149768a = val$pw;
            this.f149769b = val$listener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f149768a.dismiss();
            d dVar = this.f149769b;
            if (dVar != null) {
                dVar.onCancel();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: wv.b$d */
    public interface d {
        /* renamed from: a */
        void mo83031a(String option);

        void onCancel();
    }

    /* renamed from: a */
    public void m166796a(Context context, View parent, List<String> optionList, String cancelString, final d listener) {
        PopupWindow popupWindow = new PopupWindow();
        View viewInflate = LayoutInflater.from(context).inflate(C25727R.layout.pw_alert, (ViewGroup) null);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C25727R.id.options_panel);
        for (int i11 = 0; i11 < optionList.size(); i11++) {
            LinearLayout linearLayout2 = new LinearLayout(context);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.topMargin = (int) C6514d.m23592a(context, 1.0f);
            linearLayout2.setLayoutParams(layoutParams);
            String str = optionList.get(i11);
            TextView textView = new TextView(context);
            textView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            int iM23592a = (int) C6514d.m23592a(context, 15.0f);
            textView.setPadding(iM23592a, iM23592a, iM23592a, iM23592a);
            textView.setGravity(17);
            textView.setBackgroundResource(C25727R.color.white);
            textView.setTextColor(context.getResources().getColor(R.color.black));
            textView.setTextSize(16.0f);
            textView.setText(str);
            textView.setOnClickListener(new a(popupWindow, listener, str));
            linearLayout2.addView(textView);
            linearLayout.addView(linearLayout2);
        }
        LinearLayout linearLayout3 = (LinearLayout) viewInflate.findViewById(C25727R.id.cancel_panel);
        if (C26117w.m106865q(cancelString)) {
            linearLayout3.setVisibility(8);
        } else {
            TextView textView2 = (TextView) linearLayout3.findViewById(C25727R.id.btn_cancel);
            textView2.setText(cancelString);
            textView2.setOnClickListener(new b(popupWindow, listener));
        }
        popupWindow.setContentView(viewInflate);
        popupWindow.setWindowLayoutMode(-1, -2);
        popupWindow.setFocusable(true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        popupWindow.setOutsideTouchable(false);
        popupWindow.setAnimationStyle(C25727R.style.popup_window);
        viewInflate.findViewById(C25727R.id.viewContainer).setOnClickListener(new c(popupWindow, listener));
        popupWindow.showAtLocation(parent, 17, 0, 0);
        C6778g.m24682d().m24684b(popupWindow);
    }
}
