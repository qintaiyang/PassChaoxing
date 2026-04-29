package com.chaoxing.mobile.forward;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ImageButton;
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
/* renamed from: com.chaoxing.mobile.forward.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ViewOnClickListenerC13453q implements View.OnClickListener, PopupWindow.OnDismissListener {

    /* renamed from: a */
    public PopupWindow f46240a;

    /* renamed from: b */
    public d f46241b;

    /* renamed from: c */
    public e f46242c;

    /* renamed from: d */
    public boolean f46243d;

    /* renamed from: e */
    public boolean f46244e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.q$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ViewOnClickListenerC13453q.this.f46240a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.q$b */
    public class b implements AdapterView.OnItemClickListener {
        public b() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            String str = (String) parent.getItemAtPosition(position);
            if (ViewOnClickListenerC13453q.this.f46241b != null) {
                ViewOnClickListenerC13453q.this.f46241b.mo27064a(str);
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.q$c */
    public interface c {
        /* renamed from: a */
        void m51876a(View view, int position);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.q$d */
    public interface d {
        /* renamed from: a */
        void mo27064a(String item);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.q$e */
    public interface e {
        /* renamed from: a */
        void mo51571a();
    }

    public ViewOnClickListenerC13453q() {
        this.f46243d = true;
        this.f46244e = false;
    }

    /* renamed from: c */
    public void m51871c() {
        PopupWindow popupWindow = this.f46240a;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.f46240a.dismiss();
    }

    /* renamed from: d */
    public boolean m51872d() {
        PopupWindow popupWindow = this.f46240a;
        if (popupWindow != null) {
            return popupWindow.isShowing();
        }
        return false;
    }

    /* renamed from: e */
    public void m51873e(d onItemOperateListener) {
        this.f46241b = onItemOperateListener;
    }

    /* renamed from: f */
    public void m51874f(e onWindowDismissListener) {
        this.f46242c = onWindowDismissListener;
    }

    /* renamed from: g */
    public void m51875g(Context context, View parent, LinkedHashMap<String, Integer> items) throws Resources.NotFoundException {
        if (items == null || items.isEmpty()) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        linkedHashMap.putAll(items);
        Collections.addAll(arrayList, (String[]) linkedHashMap.keySet().toArray(new String[linkedHashMap.keySet().size()]));
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.pw_options_panel, (ViewGroup) null);
        viewInflate.setOnClickListener(new a());
        View viewFindViewById = viewInflate.findViewById(C8207R.id.toolBar);
        if (this.f46243d) {
            ((ImageButton) viewInflate.findViewById(C8207R.id.btn_dismiss)).setOnClickListener(this);
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
        ((ImageButton) viewInflate.findViewById(C8207R.id.btn_dismiss)).setOnClickListener(this);
        ViewPager viewPager = (ViewPager) viewInflate.findViewById(C8207R.id.vp_operation);
        CirclePageIndicator circlePageIndicator = (CirclePageIndicator) viewInflate.findViewById(C8207R.id.indicator);
        ArrayList arrayList2 = new ArrayList();
        int i11 = 1;
        while (true) {
            int i12 = i11 * 8;
            List listSubList = arrayList.size() >= i12 ? arrayList.subList((i11 - 1) * 8, i12) : arrayList.subList((i11 - 1) * 8, arrayList.size());
            GridView gridView = new GridView(context);
            gridView.setSelector(new ColorDrawable(0));
            gridView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            gridView.setNumColumns(4);
            gridView.setAdapter((ListAdapter) new C13452p(context, listSubList, linkedHashMap));
            gridView.setOnItemClickListener(new b());
            arrayList2.add(gridView);
            int i13 = i11 + 1;
            if (arrayList.size() <= i11 * 8) {
                break;
            } else {
                i11 = i13;
            }
        }
        viewPager.setAdapter(new C13450n(arrayList2));
        circlePageIndicator.setViewPager(viewPager);
        if (arrayList2.size() == 1) {
            circlePageIndicator.setVisibility(8);
        }
        if (this.f46244e) {
            PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1, true);
            this.f46240a = popupWindow;
            popupWindow.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#33000000")));
            this.f46240a.setAnimationStyle(C25727R.style.popup_window);
        } else {
            PopupWindow popupWindow2 = new PopupWindow(viewInflate, -1, -2, true);
            this.f46240a = popupWindow2;
            popupWindow2.setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(R.color.transparent)));
            this.f46240a.setAnimationStyle(C25727R.style.popupwindow_bottom_anmation);
        }
        this.f46240a.setOutsideTouchable(true);
        this.f46240a.setOnDismissListener(this);
        this.f46240a.showAtLocation(parent, 80, 0, 0);
        C6778g.m24682d().m24684b(this.f46240a);
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        e eVar = this.f46242c;
        if (eVar != null) {
            eVar.mo51571a();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.btn_dismiss) {
            this.f46240a.dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    public ViewOnClickListenerC13453q(boolean showCloseButton, boolean showBackground) {
        this.f46243d = showCloseButton;
        this.f46244e = showBackground;
    }
}
