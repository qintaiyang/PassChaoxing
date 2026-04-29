package com.chaoxing.fanya.aphone.p212ui.course;

import android.content.Context;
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
import androidx.core.content.ContextCompat;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.fanya.aphone.ui.course.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7376o {

    /* renamed from: a */
    public C7322f f23455a;

    /* renamed from: b */
    public ListView f23456b;

    /* renamed from: c */
    public View f23457c;

    /* renamed from: d */
    public List<String> f23458d = new ArrayList();

    /* renamed from: e */
    public d f23459e;

    /* renamed from: f */
    public e f23460f;

    /* renamed from: g */
    public String f23461g;

    /* renamed from: h */
    public Context f23462h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.o$a */
    public class a implements PopupWindow.OnDismissListener {
        public a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (C7376o.this.f23460f != null) {
                C7376o.this.f23460f.onDismiss();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.o$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C7376o.this.f23455a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.o$c */
    public class c implements AdapterView.OnItemClickListener {
        public c() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C7376o.this.f23460f != null) {
                C7376o.this.f23460f.mo27103a(position, (String) parent.getItemAtPosition(position));
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.o$d */
    public final class d extends ArrayAdapter<String> {

        /* renamed from: a */
        public LayoutInflater f23466a;

        public d(Context context, List<String> items) {
            super(context, C8207R.layout.item_spinner_pw_menu, items);
            this.f23466a = LayoutInflater.from(context);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            View viewInflate = this.f23466a.inflate(C8207R.layout.item_spinner_pw_menu, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tvMenu);
            ImageView imageView = (ImageView) viewInflate.findViewById(C8207R.id.iv_select);
            String str = (String) getItem(position);
            if (C26117w.m106852d(C7376o.this.f23461g, str)) {
                imageView.setVisibility(8);
                textView.setTextColor(ContextCompat.getColor(C7376o.this.f23462h, C8207R.color.chaoxing_blue));
            } else {
                textView.setTextColor(ContextCompat.getColor(C7376o.this.f23462h, C8207R.color.color_333333));
                imageView.setVisibility(8);
            }
            textView.setText(str);
            return viewInflate;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.o$e */
    public interface e {
        /* renamed from: a */
        void mo27103a(int position, String item);

        void onDismiss();
    }

    /* renamed from: j */
    public void m27422j(View v11, int gravity) {
        int[] iArr = new int[2];
        v11.getLocationOnScreen(iArr);
        int height = iArr[1] + v11.getHeight();
        int i11 = Build.VERSION.SDK_INT;
        if (i11 != 24) {
            this.f23455a.showAtLocation(v11, gravity, (int) C6514d.m23592a(v11.getContext(), 6.0f), height);
        } else {
            if (i11 == 25) {
                this.f23455a.setHeight(((WindowManager) this.f23462h.getSystemService("window")).getDefaultDisplay().getHeight() - height);
            }
            this.f23455a.showAtLocation(v11, gravity, 0, height);
        }
        C6778g.m24682d().m24684b(this.f23455a);
    }

    /* renamed from: e */
    public void m27417e(Context context, List<String> items) {
        m27418f(context, items, (int) C6514d.m23592a(context, 140.0f), C8207R.layout.spinner_pw_menu);
    }

    /* renamed from: f */
    public void m27418f(Context context, List<String> items, int width, int layoutId) {
        if (items != null) {
            this.f23458d.clear();
            this.f23458d.addAll(items);
        }
        View viewInflate = LayoutInflater.from(context).inflate(layoutId, (ViewGroup) null);
        C7322f c7322f = new C7322f(this.f23462h, viewInflate, width, -2, true);
        this.f23455a = c7322f;
        c7322f.setBackgroundDrawable(context.getResources().getDrawable(C25727R.drawable.bg_popup_mid));
        this.f23455a.setOutsideTouchable(true);
        this.f23455a.setOnDismissListener(new a());
        this.f23456b = (ListView) viewInflate.findViewById(C8207R.id.lvMenu);
        View viewFindViewById = viewInflate.findViewById(C8207R.id.viewClick);
        this.f23457c = viewFindViewById;
        viewFindViewById.setOnClickListener(new b());
        d dVar = new d(context, this.f23458d);
        this.f23459e = dVar;
        this.f23456b.setAdapter((ListAdapter) dVar);
        this.f23456b.setOnItemClickListener(new c());
    }

    /* renamed from: g */
    public void m27419g() {
        C7322f c7322f = this.f23455a;
        if (c7322f == null || !c7322f.isShowing()) {
            return;
        }
        this.f23455a.dismiss();
    }

    /* renamed from: h */
    public void m27420h(String checkItem) {
        this.f23461g = checkItem;
    }

    /* renamed from: i */
    public void m27421i(e onMenuClickedListener) {
        this.f23460f = onMenuClickedListener;
    }

    public C7376o(Context context) {
        this.f23462h = context;
    }
}
