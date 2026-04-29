package com.chaoxing.mobile.main.p235ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.main.ui.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17117e {

    /* renamed from: a */
    public c f61084a;

    /* renamed from: b */
    public Context f61085b;

    /* renamed from: c */
    public PopupWindow f61086c;

    /* renamed from: d */
    public int f61087d = C8207R.array.home_popupwindow_subscripte;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.ui.e$a */
    public class a implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ b f61088a;

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C26117w.m106852d(this.f61088a.getItem(position), C17117e.this.f61085b.getResources().getString(C8207R.string.create_folder)) && C17117e.this.f61084a != null) {
                C17117e.this.f61084a.mo66344k();
            } else if (C26117w.m106852d(this.f61088a.getItem(position), C17117e.this.f61085b.getResources().getString(C8207R.string.inviteCode_title)) && C17117e.this.f61084a != null) {
                C17117e.this.f61084a.mo66285l();
            } else if (C26117w.m106852d(this.f61088a.getItem(position), C17117e.this.f61085b.getResources().getString(C8207R.string.to_scan)) && C17117e.this.f61084a != null) {
                C17117e.this.f61084a.mo66284g();
            } else if (C26117w.m106852d(this.f61088a.getItem(position), C17117e.this.f61085b.getResources().getString(C8207R.string.tab_personal)) && C17117e.this.f61084a != null) {
                C17117e.this.f61084a.mo66337c();
            } else if (C26117w.m106852d(this.f61088a.getItem(position), C17117e.this.f61085b.getResources().getString(C8207R.string.app_market_title)) && C17117e.this.f61084a != null) {
                C17117e.this.f61084a.mo66341h();
            } else if (C26117w.m106852d(this.f61088a.getItem(position), C17117e.this.f61085b.getResources().getString(C8207R.string.create_group)) && C17117e.this.f61084a != null) {
                C17117e.this.f61084a.mo66335a();
            } else if (C26117w.m106852d(this.f61088a.getItem(position), C17117e.this.f61085b.getResources().getString(C8207R.string.create_resource)) && C17117e.this.f61084a != null) {
                C17117e.this.f61084a.mo66342i();
            } else if (C26117w.m106852d(this.f61088a.getItem(position), C17117e.this.f61085b.getResources().getString(C8207R.string.create_course)) && C17117e.this.f61084a != null) {
                C17117e.this.f61084a.mo66345m();
            } else if (C26117w.m106852d(this.f61088a.getItem(position), C17117e.this.f61085b.getResources().getString(C8207R.string.sort_resource)) && C17117e.this.f61084a != null) {
                C17117e.this.f61084a.mo66338d();
            } else if (C26117w.m106852d(this.f61088a.getItem(position), C17117e.this.f61085b.getResources().getString(C8207R.string.edit_resources)) && C17117e.this.f61084a != null) {
                C17117e.this.f61084a.mo66340f();
            } else if (C26117w.m106852d(this.f61088a.getItem(position), C17117e.this.f61085b.getResources().getString(C8207R.string.create_folder_subject)) && C17117e.this.f61084a != null) {
                C17117e.this.f61084a.mo66343j();
            } else if (C26117w.m106852d(this.f61088a.getItem(position), C17117e.this.f61085b.getResources().getString(C8207R.string.menu_book_room_transfer))) {
                C17117e.this.f61084a.mo66336b();
            } else if (C26117w.m106852d(this.f61088a.getItem(position), C17117e.this.f61085b.getResources().getString(C8207R.string.menu_bookMark))) {
                C17117e.this.f61084a.mo66339e();
            }
            C17117e.this.f61086c.dismiss();
            NBSActionInstrumentation.onItemClickExit();
        }

        public a(final b val$adapter) {
            this.f61088a = val$adapter;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.e$b */
    public class b extends ArrayAdapter {

        /* renamed from: a */
        public String[] f61090a;

        public b(Context context, int resource, String[] objects) {
            super(context, resource, objects);
            this.f61090a = objects;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public String getItem(int position) {
            return this.f61090a[position];
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            return super.getView(position, LayoutInflater.from(C17117e.this.f61085b).inflate(C8207R.layout.group_popupwindow_item, (ViewGroup) null), parent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.e$c */
    public interface c {
        /* renamed from: a */
        void mo66335a();

        /* renamed from: b */
        void mo66336b();

        /* renamed from: c */
        void mo66337c();

        /* renamed from: d */
        void mo66338d();

        /* renamed from: e */
        void mo66339e();

        /* renamed from: f */
        void mo66340f();

        /* renamed from: g */
        void mo66284g();

        /* renamed from: h */
        void mo66341h();

        /* renamed from: i */
        void mo66342i();

        /* renamed from: j */
        void mo66343j();

        /* renamed from: k */
        void mo66344k();

        /* renamed from: l */
        void mo66285l();

        /* renamed from: m */
        void mo66345m();
    }

    /* renamed from: d */
    public PopupWindow m66328d(int layoutId, int windowBg) throws Resources.NotFoundException {
        View viewInflate = LayoutInflater.from(this.f61085b).inflate(layoutId, (ViewGroup) null);
        if (windowBg != 0) {
            viewInflate.setBackgroundResource(windowBg);
        }
        this.f61086c = new PopupWindow(viewInflate, (int) C6514d.m23592a(this.f61085b, 100.0f), -2);
        ListView listView = (ListView) viewInflate.findViewById(C8207R.id.listView);
        b bVar = new b(this.f61085b, C8207R.layout.group_popupwindow_item, this.f61085b.getResources().getStringArray(this.f61087d));
        listView.setAdapter((ListAdapter) bVar);
        listView.setOnItemClickListener(new a(bVar));
        this.f61086c.setBackgroundDrawable(new BitmapDrawable());
        this.f61086c.setOutsideTouchable(true);
        this.f61086c.setFocusable(true);
        return this.f61086c;
    }

    /* renamed from: e */
    public void m66329e(int arrayId) {
        this.f61087d = arrayId;
    }

    /* renamed from: f */
    public void m66330f(c listener) {
        this.f61084a = listener;
    }

    /* renamed from: g */
    public void m66331g(View v11) throws Resources.NotFoundException {
        if (this.f61086c == null) {
            m66328d(C8207R.layout.group_popupwindow, 0);
        }
        this.f61086c.showAtLocation(v11, 53, (int) C6514d.m23592a(this.f61085b, 5.0f), (int) C6514d.m23592a(this.f61085b, 64.0f));
        C6778g.m24682d().m24684b(this.f61086c);
    }

    /* renamed from: h */
    public void m66332h(View v11) throws Resources.NotFoundException {
        if (this.f61086c == null) {
            m66328d(C8207R.layout.home_popwindow_left, 0);
        }
        this.f61086c.showAtLocation(v11, 51, (int) C6514d.m23592a(this.f61085b, 6.0f), (int) C6514d.m23592a(this.f61085b, 64.0f));
        C6778g.m24682d().m24684b(this.f61086c);
    }

    /* renamed from: i */
    public void m66333i(View v11) throws Resources.NotFoundException {
        if (this.f61086c == null) {
            m66328d(C8207R.layout.group_popupwindow, C25727R.drawable.bg_popup_mid);
        }
        this.f61086c.showAtLocation(v11, 53, (int) C6514d.m23592a(this.f61085b, 8.0f), (int) C6514d.m23592a(this.f61085b, 64.0f));
        C6778g.m24682d().m24684b(this.f61086c);
    }

    public C17117e(Context context) {
        this.f61085b = context;
    }
}
