package com.chaoxing.mobile.main.branch;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.viewpagerindicator.CirclePageIndicator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.main.branch.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewOnClickListenerC16948l implements View.OnClickListener, PopupWindow.OnDismissListener {

    /* renamed from: a */
    public PopupWindow f60279a;

    /* renamed from: b */
    public d f60280b;

    /* renamed from: c */
    public e f60281c;

    /* renamed from: d */
    public boolean f60282d;

    /* renamed from: e */
    public boolean f60283e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.branch.l$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ViewOnClickListenerC16948l.this.f60279a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.branch.l$b */
    public class b implements AdapterView.OnItemClickListener {
        public b() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            String str = (String) parent.getItemAtPosition(position);
            if (ViewOnClickListenerC16948l.this.f60280b != null) {
                ViewOnClickListenerC16948l.this.f60280b.mo65610a(str);
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.l$c */
    public interface c {
        /* renamed from: a */
        void m65634a(View view, int position);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.l$d */
    public interface d {
        /* renamed from: a */
        void mo65610a(String item);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.l$e */
    public interface e {
        /* renamed from: a */
        void m65635a();
    }

    public ViewOnClickListenerC16948l() {
        this.f60282d = true;
        this.f60283e = false;
    }

    /* renamed from: c */
    public void m65630c() {
        PopupWindow popupWindow = this.f60279a;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.f60279a.dismiss();
    }

    /* renamed from: d */
    public void m65631d(d onItemOperateListener) {
        this.f60280b = onItemOperateListener;
    }

    /* renamed from: e */
    public void m65632e(e onWindowDismissListener) {
        this.f60281c = onWindowDismissListener;
    }

    /* renamed from: f */
    public void m65633f(Context context, View parent, LinkedHashMap<String, Integer> items) throws Resources.NotFoundException {
        if (items == null || items.isEmpty()) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        linkedHashMap.putAll(items);
        Collections.addAll(arrayList, (String[]) linkedHashMap.keySet().toArray(new String[linkedHashMap.keySet().size()]));
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.pw_share_options_panel, (ViewGroup) null);
        viewInflate.setOnClickListener(new a());
        ((Button) viewInflate.findViewById(C8207R.id.btnCancel)).setOnClickListener(this);
        ViewPager viewPager = (ViewPager) viewInflate.findViewById(C8207R.id.vp_operation);
        CirclePageIndicator circlePageIndicator = (CirclePageIndicator) viewInflate.findViewById(C8207R.id.indicator);
        ArrayList arrayList2 = new ArrayList();
        int i11 = 1;
        while (true) {
            int i12 = i11 * 8;
            List listSubList = arrayList.size() >= i12 ? arrayList.subList((i11 - 1) * 8, i12) : arrayList.subList((i11 - 1) * 8, arrayList.size());
            GridView gridView = new GridView(context);
            gridView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            gridView.setNumColumns(4);
            gridView.setAdapter((ListAdapter) new C16959p(context, listSubList, linkedHashMap));
            gridView.setOnItemClickListener(new b());
            arrayList2.add(gridView);
            int i13 = i11 + 1;
            if (arrayList.size() <= i11 * 8) {
                break;
            } else {
                i11 = i13;
            }
        }
        viewPager.setAdapter(new C16949m(arrayList2));
        circlePageIndicator.setViewPager(viewPager);
        if (arrayList2.size() == 1) {
            circlePageIndicator.setVisibility(8);
        }
        if (this.f60283e) {
            PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1, true);
            this.f60279a = popupWindow;
            popupWindow.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#33000000")));
            this.f60279a.setAnimationStyle(C25727R.style.popup_window);
        } else {
            PopupWindow popupWindow2 = new PopupWindow(viewInflate, -1, -2, true);
            this.f60279a = popupWindow2;
            popupWindow2.setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(R.color.transparent)));
            this.f60279a.setAnimationStyle(C25727R.style.popupwindow_bottom_anmation);
        }
        this.f60279a.setOutsideTouchable(true);
        this.f60279a.setOnDismissListener(this);
        this.f60279a.showAtLocation(parent, 80, 0, 0);
        C6778g.m24682d().m24684b(this.f60279a);
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        e eVar = this.f60281c;
        if (eVar != null) {
            eVar.m65635a();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.btnCancel) {
            this.f60279a.dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    public ViewOnClickListenerC16948l(boolean showCloseButton, boolean showBackground) {
        this.f60282d = showCloseButton;
        this.f60283e = showBackground;
    }
}
