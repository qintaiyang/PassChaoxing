package com.chaoxing.mobile.webapp.jsprotocal;

import android.R;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23072h {

    /* renamed from: a */
    public PopupWindow f85156a;

    /* renamed from: b */
    public ListView f85157b;

    /* renamed from: c */
    public View f85158c;

    /* renamed from: d */
    public List<String> f85159d = new ArrayList();

    /* renamed from: e */
    public c f85160e;

    /* renamed from: f */
    public d f85161f;

    /* renamed from: g */
    public int f85162g;

    /* renamed from: h */
    public Context f85163h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.h$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C23072h.this.f85161f != null) {
                C23072h.this.f85161f.m92567b();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.h$b */
    public class b implements AdapterView.OnItemClickListener {
        public b() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C23072h.this.f85161f != null) {
                C23072h.this.f85161f.m92566a(position, (String) parent.getItemAtPosition(position));
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.h$c */
    public final class c extends ArrayAdapter<String> {

        /* renamed from: a */
        public LayoutInflater f85166a;

        public c(Context context, List<String> items) {
            super(context, C8207R.layout.item_spinner_pw_menu, items);
            this.f85166a = LayoutInflater.from(context);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            e eVar;
            if (convertView == null) {
                convertView = this.f85166a.inflate(C8207R.layout.item_spinner_pw_menu, (ViewGroup) null);
                eVar = C23072h.this.new e();
                eVar.f85169b = (ImageView) convertView.findViewById(C8207R.id.iv_select);
                eVar.f85168a = (TextView) convertView.findViewById(C8207R.id.tvMenu);
                convertView.setTag(eVar);
            } else {
                eVar = (e) convertView.getTag();
            }
            String str = (String) getItem(position);
            if (C23072h.this.f85162g == position) {
                eVar.f85169b.setVisibility(0);
            } else {
                eVar.f85169b.setVisibility(8);
            }
            eVar.f85168a.setText(str);
            return convertView;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.h$d */
    public interface d {
        /* renamed from: a */
        void m92566a(int position, String item);

        /* renamed from: b */
        void m92567b();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.h$e */
    public class e {

        /* renamed from: a */
        public TextView f85168a;

        /* renamed from: b */
        public ImageView f85169b;

        public e() {
        }
    }

    /* renamed from: c */
    public void m92559c(final Context context, List<String> items, int width, int layoutId) {
        if (items != null) {
            this.f85159d.clear();
            this.f85159d.addAll(items);
        }
        View viewInflate = LayoutInflater.from(context).inflate(layoutId, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, width, -2);
        this.f85156a = popupWindow;
        popupWindow.setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(R.color.transparent)));
        this.f85156a.setOutsideTouchable(true);
        this.f85156a.setFocusable(true);
        this.f85157b = (ListView) viewInflate.findViewById(C8207R.id.lvMenu);
        View viewFindViewById = viewInflate.findViewById(C8207R.id.viewClick);
        this.f85158c = viewFindViewById;
        viewFindViewById.setOnClickListener(new a());
        c cVar = new c(context, this.f85159d);
        this.f85160e = cVar;
        this.f85157b.setAdapter((ListAdapter) cVar);
        this.f85157b.setOnItemClickListener(new b());
    }

    /* renamed from: d */
    public void m92560d() {
        PopupWindow popupWindow = this.f85156a;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.f85156a.dismiss();
    }

    /* renamed from: e */
    public boolean m92561e() {
        PopupWindow popupWindow = this.f85156a;
        if (popupWindow == null) {
            return false;
        }
        return popupWindow.isShowing();
    }

    /* renamed from: f */
    public void m92562f(List<String> items) {
        if (items != null) {
            this.f85159d.clear();
            this.f85159d.addAll(items);
            c cVar = this.f85160e;
            if (cVar != null) {
                cVar.notifyDataSetChanged();
            }
        }
    }

    /* renamed from: g */
    public void m92563g(int position) {
        this.f85162g = position;
    }

    /* renamed from: h */
    public void m92564h(d onMenuClickedListener) {
        this.f85161f = onMenuClickedListener;
    }

    /* renamed from: i */
    public void m92565i(View v11) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 != 24) {
            this.f85156a.showAsDropDown(v11, 0, 0);
        } else {
            int[] iArr = new int[2];
            v11.getLocationOnScreen(iArr);
            int height = iArr[1] + v11.getHeight();
            if (i11 == 25) {
                this.f85156a.setHeight(((WindowManager) this.f85163h.getSystemService("window")).getDefaultDisplay().getHeight() - height);
            }
            this.f85156a.showAtLocation(v11, 0, 0, height);
        }
        C6778g.m24682d().m24684b(this.f85156a);
    }

    public C23072h(Context context) {
        this.f85163h = context;
    }
}
