package com.chaoxing.mobile.group.widget;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import jm.C35164d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.widget.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16007e {

    /* renamed from: a */
    public List<e> f57113a = new ArrayList();

    /* renamed from: b */
    public e f57114b;

    /* renamed from: c */
    public int f57115c;

    /* renamed from: d */
    public int f57116d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.widget.e$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f57117a;

        public a(final PopupWindow val$popupWindow) {
            this.f57117a = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C35164d.m139657g(5);
            this.f57117a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.widget.e$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f57119a;

        public b(final PopupWindow val$popupWindow) {
            this.f57119a = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f57119a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.widget.e$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ e f57121a;

        /* renamed from: b */
        public final /* synthetic */ PopupWindow f57122b;

        public c(final e val$mItemView, final PopupWindow val$popupWindow) {
            this.f57121a = val$mItemView;
            this.f57122b = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            e eVar = this.f57121a;
            eVar.mo53585g(eVar.mo53584d(), this.f57121a.m61929e());
            this.f57122b.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.widget.e$d */
    public class d implements PopupWindow.OnDismissListener {
        public d() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (C16007e.this.f57113a != null) {
                C16007e.this.f57113a.clear();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.widget.e$e */
    public static abstract class e {

        /* renamed from: a */
        public int f57125a;

        /* renamed from: b */
        public boolean f57126b;

        /* renamed from: c */
        public int f57127c;

        /* renamed from: d */
        public int f57128d;

        /* renamed from: d */
        public abstract int mo53584d();

        /* renamed from: g */
        public abstract void mo53585g(int id2, int type);

        /* renamed from: a */
        public e m61926a(int type) {
            this.f57125a = type;
            this.f57126b = true;
            return this;
        }

        /* renamed from: b */
        public int m61927b() {
            return this.f57127c;
        }

        /* renamed from: c */
        public int m61928c() {
            return this.f57128d;
        }

        /* renamed from: e */
        public int m61929e() {
            return this.f57125a;
        }

        /* renamed from: f */
        public boolean m61930f() {
            return this.f57126b;
        }

        /* renamed from: h */
        public e m61931h(int ordinaryColor) {
            this.f57127c = ordinaryColor;
            return this;
        }

        /* renamed from: i */
        public e m61932i(int selectColor) {
            this.f57128d = selectColor;
            return this;
        }
    }

    /* renamed from: b */
    public e m61921b(e itemView) {
        this.f57113a.add(itemView);
        return itemView;
    }

    /* renamed from: c */
    public void m61922c(int type) {
        this.f57115c = type;
    }

    /* renamed from: d */
    public void m61923d(e itemView) {
        this.f57114b = itemView;
    }

    /* renamed from: e */
    public void m61924e(int showLine) {
        this.f57116d = showLine;
    }

    /* renamed from: f */
    public void m61925f(Context context, View parentView) {
        if (context == null || parentView == null || this.f57113a.isEmpty()) {
            return;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        View viewInflate = layoutInflaterFrom.inflate(C8207R.layout.layout_menu_pup, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C8207R.id.llContainer);
        viewInflate.findViewById(C8207R.id.tv_cancel).setOnClickListener(new a(popupWindow));
        viewInflate.findViewById(C8207R.id.llRootView).setOnClickListener(new b(popupWindow));
        for (e eVar : this.f57113a) {
            if (eVar != null) {
                View viewInflate2 = layoutInflaterFrom.inflate(C8207R.layout.item_new_menu_pup, (ViewGroup) null);
                TextView textView = (TextView) viewInflate2.findViewById(C8207R.id.tvName);
                View viewFindViewById = viewInflate2.findViewById(C8207R.id.rlRootView);
                View viewFindViewById2 = viewInflate2.findViewById(C8207R.id.view_line);
                if (this.f57116d == 1) {
                    viewFindViewById2.setVisibility(8);
                } else {
                    viewFindViewById2.setVisibility(0);
                }
                viewFindViewById.setOnClickListener(new c(eVar, popupWindow));
                textView.setText(eVar.mo53584d());
                if (!eVar.m61930f()) {
                    e eVar2 = this.f57114b;
                    if (eVar2 == null || eVar2 != eVar) {
                        textView.setTextColor(context.getResources().getColor(C8207R.color.color_333333));
                    } else {
                        textView.setTextColor(context.getResources().getColor(C8207R.color.chaoxing_blue));
                    }
                } else if (this.f57115c == eVar.m61929e()) {
                    textView.setTextColor(eVar.m61928c());
                } else {
                    textView.setTextColor(eVar.m61927b());
                }
                linearLayout.addView(viewInflate2);
            }
        }
        popupWindow.setOnDismissListener(new d());
        popupWindow.setOutsideTouchable(true);
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setFocusable(true);
        popupWindow.showAtLocation(parentView, 80, 0, 0);
    }
}
