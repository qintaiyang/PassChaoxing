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
/* renamed from: com.fanzhou.widget.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26168d {

    /* renamed from: a */
    public PopupWindow f100728a;

    /* renamed from: b */
    public ListView f100729b;

    /* renamed from: c */
    public List<String> f100730c = new ArrayList();

    /* renamed from: d */
    public b f100731d;

    /* renamed from: e */
    public c f100732e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.widget.d$a */
    public class a implements AdapterView.OnItemClickListener {
        public a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C26168d.this.f100732e != null) {
                C26168d.this.f100732e.onClickItem((String) parent.getItemAtPosition(position));
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.widget.d$b */
    public final class b extends ArrayAdapter<String> {

        /* renamed from: a */
        public LayoutInflater f100734a;

        public b(Context context, List<String> items) {
            super(context, C25727R.layout.item_pw_menu, items);
            this.f100734a = LayoutInflater.from(context);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            View viewInflate = this.f100734a.inflate(C25727R.layout.item_pw_menu, (ViewGroup) null);
            ((TextView) viewInflate.findViewById(C25727R.id.tvMenu)).setText((String) getItem(position));
            return viewInflate;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.widget.d$c */
    public interface c {
        void onClickItem(String item);
    }

    /* renamed from: b */
    public void m107261b(Context context, List<String> items) {
        m107262c(context, items, (int) C6514d.m23592a(context, 100.0f));
    }

    /* renamed from: c */
    public void m107262c(Context context, List<String> items, int width) {
        if (items != null) {
            this.f100730c.clear();
            this.f100730c.addAll(items);
        }
        View viewInflate = LayoutInflater.from(context).inflate(C25727R.layout.pw_menu, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, width, -2, true);
        this.f100728a = popupWindow;
        popupWindow.setBackgroundDrawable(context.getResources().getDrawable(C25727R.drawable.bg_pw_menu3));
        this.f100728a.setOutsideTouchable(true);
        this.f100729b = (ListView) viewInflate.findViewById(C25727R.id.lvMenu);
        b bVar = new b(context, this.f100730c);
        this.f100731d = bVar;
        this.f100729b.setAdapter((ListAdapter) bVar);
        this.f100729b.setOnItemClickListener(new a());
    }

    /* renamed from: d */
    public void m107263d(Context context, String... items) {
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, items);
        m107261b(context, arrayList);
    }

    /* renamed from: e */
    public void m107264e() {
        PopupWindow popupWindow = this.f100728a;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.f100728a.dismiss();
    }

    /* renamed from: f */
    public void m107265f(List<String> items) {
        if (items != null) {
            this.f100730c.clear();
            this.f100730c.addAll(items);
            b bVar = this.f100731d;
            if (bVar != null) {
                bVar.notifyDataSetChanged();
            }
        }
    }

    /* renamed from: g */
    public void m107266g(Context context, int resId) {
        PopupWindow popupWindow = this.f100728a;
        if (popupWindow != null) {
            popupWindow.setBackgroundDrawable(context.getResources().getDrawable(resId));
        }
    }

    /* renamed from: h */
    public void m107267h(c onMenuClickedListener) {
        this.f100732e = onMenuClickedListener;
    }

    /* renamed from: j */
    public void m107269j(View v11, int gravity, int x11, int y11) {
        this.f100728a.showAtLocation(v11, gravity, x11, y11);
        C6778g.m24682d().m24684b(this.f100728a);
    }

    /* renamed from: i */
    public void m107268i(View v11, int gravity) {
        m107269j(v11, gravity, (int) C6514d.m23592a(v11.getContext(), 6.0f), (int) C6514d.m23592a(v11.getContext(), 64.0f));
    }
}
