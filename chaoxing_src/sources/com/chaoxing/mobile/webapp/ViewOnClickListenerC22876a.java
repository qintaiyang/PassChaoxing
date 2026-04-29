package com.chaoxing.mobile.webapp;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.viewpagerindicator.CirclePageIndicator;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.List;
import m30.InterfaceC37621c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.webapp.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ViewOnClickListenerC22876a implements View.OnClickListener, PopupWindow.OnDismissListener {

    /* renamed from: a */
    public PopupWindow f84464a;

    /* renamed from: b */
    public d f84465b;

    /* renamed from: c */
    public e f84466c;

    /* renamed from: d */
    public boolean f84467d;

    /* renamed from: e */
    public boolean f84468e;

    /* renamed from: f */
    public RightConfig f84469f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.a$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ViewOnClickListenerC22876a.this.f84464a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.a$b */
    public class b implements InterfaceC37621c {

        /* renamed from: a */
        public final /* synthetic */ List f84471a;

        public b(final List val$finalOp) {
            this.f84471a = val$finalOp;
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View view, int position) {
            BottomTool bottomTool = (BottomTool) this.f84471a.get(position);
            if (ViewOnClickListenerC22876a.this.f84465b != null) {
                ViewOnClickListenerC22876a.this.f84465b.mo91866a(bottomTool);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.a$c */
    public interface c {
        /* renamed from: a */
        void m91865a(View view, int position);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.a$d */
    public interface d {
        /* renamed from: a */
        void mo91866a(BottomTool item);

        /* renamed from: b */
        void mo91867b(RightConfig config);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.a$e */
    public interface e {
        /* renamed from: a */
        void m91868a();
    }

    /* renamed from: c */
    public void m91860c() {
        PopupWindow popupWindow = this.f84464a;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.f84464a.dismiss();
    }

    /* renamed from: d */
    public boolean m91861d() {
        PopupWindow popupWindow = this.f84464a;
        if (popupWindow != null) {
            return popupWindow.isShowing();
        }
        return false;
    }

    /* renamed from: e */
    public void m91862e(d onItemOperateListener) {
        this.f84465b = onItemOperateListener;
    }

    /* renamed from: f */
    public void m91863f(e onWindowDismissListener) {
        this.f84466c = onWindowDismissListener;
    }

    /* renamed from: g */
    public void m91864g(Context context, View parent, List<BottomTool> items) throws Resources.NotFoundException {
        if (items == null || items.isEmpty()) {
            return;
        }
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.pw_options_panel, (ViewGroup) null);
        viewInflate.setOnClickListener(new a());
        View viewFindViewById = viewInflate.findViewById(C8207R.id.toolBar);
        if (this.f84467d) {
            ((ImageButton) viewInflate.findViewById(C8207R.id.btn_dismiss)).setOnClickListener(this);
            viewFindViewById.setVisibility(0);
            ImageView imageView = (ImageView) viewInflate.findViewById(C8207R.id.btn_right);
            RightConfig rightConfig = this.f84469f;
            if (rightConfig == null || rightConfig.getShow() != 1) {
                imageView.setVisibility(8);
            } else {
                C26119y.m106942q(context, this.f84469f.getIcon(), imageView, 0);
                imageView.setOnClickListener(this);
            }
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
        ((ImageButton) viewInflate.findViewById(C8207R.id.btn_dismiss)).setOnClickListener(this);
        ViewPager viewPager = (ViewPager) viewInflate.findViewById(C8207R.id.vp_operation);
        CirclePageIndicator circlePageIndicator = (CirclePageIndicator) viewInflate.findViewById(C8207R.id.indicator);
        ArrayList arrayList = new ArrayList();
        int i11 = 1;
        while (true) {
            int i12 = i11 * 8;
            List<BottomTool> listSubList = items.size() >= i12 ? items.subList((i11 - 1) * 8, i12) : items.subList((i11 - 1) * 8, items.size());
            SwipeRecyclerView swipeRecyclerView = new SwipeRecyclerView(context);
            swipeRecyclerView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            swipeRecyclerView.setLayoutManager(new GridLayoutManager(context, 4));
            C22893i c22893i = new C22893i(context, listSubList);
            swipeRecyclerView.setOnItemClickListener(new b(listSubList));
            swipeRecyclerView.setAdapter(c22893i);
            arrayList.add(swipeRecyclerView);
            int i13 = i11 + 1;
            if (items.size() <= i11 * 8) {
                break;
            } else {
                i11 = i13;
            }
        }
        viewPager.setAdapter(new C22891g(arrayList));
        circlePageIndicator.setViewPager(viewPager);
        if (arrayList.size() == 1) {
            circlePageIndicator.setVisibility(8);
        }
        if (this.f84468e) {
            PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1, true);
            this.f84464a = popupWindow;
            popupWindow.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#33000000")));
            this.f84464a.setAnimationStyle(C25727R.style.popup_window);
        } else {
            PopupWindow popupWindow2 = new PopupWindow(viewInflate, -1, -2, true);
            this.f84464a = popupWindow2;
            popupWindow2.setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(R.color.transparent)));
            this.f84464a.setAnimationStyle(C25727R.style.popupwindow_bottom_anmation);
        }
        this.f84464a.setOutsideTouchable(true);
        this.f84464a.setOnDismissListener(this);
        this.f84464a.showAtLocation(parent, 80, 0, 0);
        C6778g.m24682d().m24684b(this.f84464a);
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        e eVar = this.f84466c;
        if (eVar != null) {
            eVar.m91868a();
        }
    }

    public ViewOnClickListenerC22876a(boolean showToolBar, RightConfig config, boolean showBackground) {
        this.f84467d = showToolBar;
        this.f84468e = showBackground;
        this.f84469f = config;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        d dVar;
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btn_dismiss) {
            this.f84464a.dismiss();
        } else if (id2 == C8207R.id.btn_right && (dVar = this.f84465b) != null) {
            dVar.mo91867b(this.f84469f);
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
