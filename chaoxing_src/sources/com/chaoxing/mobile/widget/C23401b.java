package com.chaoxing.mobile.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.widget.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23401b {

    /* renamed from: a */
    public List<String> f86501a = new ArrayList();

    /* renamed from: b */
    public PopupWindow f86502b;

    /* renamed from: c */
    public c f86503c;

    /* renamed from: d */
    public d f86504d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.widget.b$a */
    public class a implements AdapterView.OnItemClickListener {
        public a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C23401b.this.f86504d != null) {
                C23401b.this.f86504d.onClickItem((String) C23401b.this.f86501a.get(position));
            }
            C23401b.this.f86502b.dismiss();
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.widget.b$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        public /* synthetic */ b(C23401b c23401b, a aVar) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.getId() == C8207R.id.tvCancel) {
                if (C23401b.this.f86502b != null) {
                    C23401b.this.f86502b.dismiss();
                }
            } else if (v11.getId() == C8207R.id.rlParent && C23401b.this.f86502b != null) {
                C23401b.this.f86502b.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.b$c */
    public final class c extends ArrayAdapter<String> {

        /* renamed from: a */
        public LayoutInflater f86507a;

        public c(Context context, List<String> items) {
            super(context, C25727R.layout.item_pw_menu, items);
            this.f86507a = LayoutInflater.from(context);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            View viewInflate = this.f86507a.inflate(C8207R.layout.item_pw_bottom_menu, (ViewGroup) null);
            ((TextView) viewInflate.findViewById(C8207R.id.tvMenu)).setText((String) getItem(position));
            return viewInflate;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.b$d */
    public interface d {
        void onClickItem(String item);
    }

    /* renamed from: d */
    public void m93846d(Context mContext, List<String> menus) {
        if (menus == null || menus.isEmpty()) {
            return;
        }
        this.f86501a.addAll(menus);
        a aVar = null;
        View viewInflate = LayoutInflater.from(mContext).inflate(C8207R.layout.popupwindow_bottom_menu, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1, true);
        this.f86502b = popupWindow;
        popupWindow.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#33000000")));
        this.f86502b.setOutsideTouchable(true);
        ListView listView = (ListView) viewInflate.findViewById(C8207R.id.lvMenu);
        c cVar = new c(mContext, this.f86501a);
        this.f86503c = cVar;
        listView.setAdapter((ListAdapter) cVar);
        listView.setOnItemClickListener(new a());
        TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tvCancel);
        View viewFindViewById = viewInflate.findViewById(C8207R.id.rlParent);
        textView.setOnClickListener(new b(this, aVar));
        viewFindViewById.setOnClickListener(new b(this, aVar));
    }

    /* renamed from: e */
    public void m93847e(d onMenuClickedListener) {
        this.f86504d = onMenuClickedListener;
    }

    /* renamed from: f */
    public void m93848f(View v11, int gravity, int x11, int y11) {
        this.f86502b.showAtLocation(v11, gravity, x11, y11);
        C6778g.m24682d().m24684b(this.f86502b);
    }
}
