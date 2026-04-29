package com.fanzhou.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.util.C6778g;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.widget.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26167c {

    /* renamed from: a */
    public PopupWindow f100718a;

    /* renamed from: b */
    public ListView f100719b;

    /* renamed from: c */
    public List<String> f100720c = new ArrayList();

    /* renamed from: d */
    public c f100721d;

    /* renamed from: e */
    public e f100722e;

    /* renamed from: f */
    public d f100723f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.widget.c$a */
    public class a implements AdapterView.OnItemClickListener {
        public a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C26167c.this.f100722e != null) {
                C26167c.this.f100722e.onClickItem((String) parent.getItemAtPosition(position));
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.widget.c$b */
    public class b implements PopupWindow.OnDismissListener {
        public b() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (C26167c.this.f100723f != null) {
                C26167c.this.f100723f.onDismiss();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.widget.c$c */
    public final class c extends ArrayAdapter<String> {

        /* renamed from: a */
        public LayoutInflater f100726a;

        public c(Context context, List<String> items) {
            super(context, C25727R.layout.item_pw_menu, items);
            this.f100726a = LayoutInflater.from(context);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            View viewInflate = this.f100726a.inflate(C25727R.layout.item_pw_menu, (ViewGroup) null);
            ((TextView) viewInflate.findViewById(C25727R.id.tvMenu)).setText((String) getItem(position));
            return viewInflate;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.widget.c$d */
    public interface d {
        void onDismiss();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.widget.c$e */
    public interface e {
        void onClickItem(String item);
    }

    /* renamed from: c */
    public void m107249c(Context context, List<String> items) {
        m107250d(context, items, (int) C6514d.m23592a(context, 100.0f));
    }

    /* renamed from: d */
    public void m107250d(Context context, List<String> items, int width) {
        if (items != null) {
            this.f100720c.clear();
            this.f100720c.addAll(items);
        }
        View viewInflate = LayoutInflater.from(context).inflate(C25727R.layout.pw_menu, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, width, -2, true);
        this.f100718a = popupWindow;
        popupWindow.setBackgroundDrawable(context.getResources().getDrawable(C25727R.drawable.bg_pw_menu4));
        this.f100718a.setOutsideTouchable(true);
        this.f100719b = (ListView) viewInflate.findViewById(C25727R.id.lvMenu);
        c cVar = new c(context, this.f100720c);
        this.f100721d = cVar;
        this.f100719b.setAdapter((ListAdapter) cVar);
        this.f100719b.setOnItemClickListener(new a());
        this.f100718a.setOnDismissListener(new b());
    }

    /* renamed from: e */
    public void m107251e(Context context, String... items) {
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, items);
        m107249c(context, arrayList);
    }

    /* renamed from: f */
    public void m107252f() {
        PopupWindow popupWindow = this.f100718a;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.f100718a.dismiss();
    }

    /* renamed from: g */
    public void m107253g(List<String> items) {
        if (items != null) {
            this.f100720c.clear();
            this.f100720c.addAll(items);
            c cVar = this.f100721d;
            if (cVar != null) {
                cVar.notifyDataSetChanged();
            }
        }
    }

    /* renamed from: h */
    public void m107254h(Context context, int resId) {
        PopupWindow popupWindow = this.f100718a;
        if (popupWindow != null) {
            popupWindow.setBackgroundDrawable(context.getResources().getDrawable(resId));
        }
    }

    /* renamed from: i */
    public void m107255i(d onDismissListener) {
        this.f100723f = onDismissListener;
    }

    /* renamed from: j */
    public void m107256j(e onMenuClickedListener) {
        this.f100722e = onMenuClickedListener;
    }

    /* renamed from: l */
    public void m107258l(View v11, int gravity, int x11, int y11) {
        this.f100718a.showAtLocation(v11, gravity, x11, y11);
        C6778g.m24682d().m24684b(this.f100718a);
    }

    /* renamed from: m */
    public void m107259m(View v11, int gravity, int x11, int y11) {
        this.f100718a.showAsDropDown(v11, x11, y11, gravity);
        C6778g.m24682d().m24684b(this.f100718a);
    }

    /* renamed from: k */
    public void m107257k(View v11, int gravity) {
        m107258l(v11, gravity, (int) C6514d.m23592a(v11.getContext(), 5.0f), (int) C6514d.m23592a(v11.getContext(), 64.0f));
    }
}
