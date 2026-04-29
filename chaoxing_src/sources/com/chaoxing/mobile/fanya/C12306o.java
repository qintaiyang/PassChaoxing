package com.chaoxing.mobile.fanya;

import android.content.Context;
import android.graphics.Color;
import android.util.SparseBooleanArray;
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
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.p434rd.animation.type.C29916b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.fanya.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12306o {

    /* renamed from: a */
    public PopupWindow f42257a;

    /* renamed from: b */
    public ListView f42258b;

    /* renamed from: d */
    public b f42260d;

    /* renamed from: e */
    public c f42261e;

    /* renamed from: g */
    public Context f42263g;

    /* renamed from: c */
    public List<String> f42259c = new ArrayList();

    /* renamed from: f */
    public SparseBooleanArray f42262f = new SparseBooleanArray();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.o$a */
    public class a implements AdapterView.OnItemClickListener {
        public a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C12306o.this.f42261e != null) {
                C12306o.this.f42261e.m47516a(position, (String) parent.getItemAtPosition(position));
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.o$b */
    public final class b extends ArrayAdapter<String> {

        /* renamed from: a */
        public LayoutInflater f42265a;

        public b(Context context, List<String> items) {
            super(context, C25727R.layout.item_pw_video_menu, items);
            this.f42265a = LayoutInflater.from(context);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            View viewInflate = this.f42265a.inflate(C25727R.layout.item_pw_video_menu, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tvMenu);
            if (C12306o.this.f42262f.get(position)) {
                textView.setTextColor(Color.parseColor("#0099ff"));
            } else {
                textView.setTextColor(Color.parseColor(C29916b.f113391i));
            }
            textView.setText((String) getItem(position));
            return viewInflate;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.o$c */
    public interface c {
        /* renamed from: a */
        void m47516a(int position, String item);
    }

    /* renamed from: c */
    public void m47504c(Context context, List<String> items) {
        m47505d(context, items, (int) C6514d.m23592a(context, 100.0f));
    }

    /* renamed from: d */
    public void m47505d(Context context, List<String> items, int width) {
        if (items != null) {
            this.f42259c.clear();
            this.f42259c.addAll(items);
        }
        this.f42263g = context;
        View viewInflate = LayoutInflater.from(context).inflate(C25727R.layout.pw_menu, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, width, -2, true);
        this.f42257a = popupWindow;
        popupWindow.setBackgroundDrawable(context.getResources().getDrawable(C25727R.drawable.video_line_bg));
        this.f42257a.setOutsideTouchable(true);
        this.f42258b = (ListView) viewInflate.findViewById(C8207R.id.lvMenu);
        b bVar = new b(context, this.f42259c);
        this.f42260d = bVar;
        this.f42258b.setAdapter((ListAdapter) bVar);
        this.f42258b.setOnItemClickListener(new a());
    }

    /* renamed from: e */
    public void m47506e(Context context, String... items) {
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, items);
        m47504c(context, arrayList);
    }

    /* renamed from: f */
    public void m47507f() {
        PopupWindow popupWindow = this.f42257a;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.f42257a.dismiss();
    }

    /* renamed from: g */
    public boolean m47508g() {
        PopupWindow popupWindow = this.f42257a;
        if (popupWindow == null) {
            return false;
        }
        return popupWindow.isShowing();
    }

    /* renamed from: h */
    public void m47509h() {
        b bVar = this.f42260d;
        if (bVar != null) {
            bVar.notifyDataSetChanged();
        }
    }

    /* renamed from: i */
    public void m47510i(List<String> items) {
        if (items != null) {
            this.f42259c.clear();
            this.f42259c.addAll(items);
            b bVar = this.f42260d;
            if (bVar != null) {
                bVar.notifyDataSetChanged();
            }
        }
    }

    /* renamed from: j */
    public void m47511j(Context context, int resId) {
        PopupWindow popupWindow = this.f42257a;
        if (popupWindow != null) {
            popupWindow.setBackgroundDrawable(context.getResources().getDrawable(resId));
        }
    }

    /* renamed from: k */
    public void m47512k(int position) {
        this.f42262f.clear();
        this.f42262f.append(position, true);
    }

    /* renamed from: l */
    public void m47513l(c onMenuClickedListener) {
        this.f42261e = onMenuClickedListener;
    }

    /* renamed from: n */
    public void m47515n(View v11, int gravity, int x11, int y11) {
        this.f42257a.showAtLocation(v11, gravity, x11, y11);
        C6778g.m24682d().m24684b(this.f42257a);
    }

    /* renamed from: m */
    public void m47514m(View v11, int gravity) {
        m47515n(v11, gravity, (int) C6514d.m23592a(v11.getContext(), 0.0f), (int) C6514d.m23592a(v11.getContext(), 50.0f));
    }
}
