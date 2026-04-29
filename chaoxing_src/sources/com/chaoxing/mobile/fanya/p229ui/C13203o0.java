package com.chaoxing.mobile.fanya.p229ui;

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
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.fanya.ui.o0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C13203o0 {

    /* renamed from: a */
    public b f45261a;

    /* renamed from: b */
    public Context f45262b;

    /* renamed from: c */
    public PopupWindow f45263c;

    /* renamed from: d */
    public int f45264d = C8207R.array.course_popupwindow;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.o0$a */
    public class a implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ ArrayAdapter f45265a;

        public a(final ArrayAdapter val$adapter) {
            this.f45265a = val$adapter;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C26117w.m106852d((String) this.f45265a.getItem(position), C13203o0.this.f45262b.getResources().getString(C8207R.string.course_teach)) && C13203o0.this.f45261a != null) {
                C13203o0.this.f45261a.m50835c();
            } else if (C26117w.m106852d((String) this.f45265a.getItem(position), C13203o0.this.f45262b.getResources().getString(C8207R.string.course_manage)) && C13203o0.this.f45261a != null) {
                C13203o0.this.f45261a.m50833a();
            } else if (C26117w.m106852d((String) this.f45265a.getItem(position), C13203o0.this.f45262b.getResources().getString(C8207R.string.course_statistics)) && C13203o0.this.f45261a != null) {
                C13203o0.this.f45261a.m50841i();
            } else if (C26117w.m106852d((String) this.f45265a.getItem(position), C13203o0.this.f45262b.getResources().getString(C8207R.string.student_manage)) && C13203o0.this.f45261a != null) {
                C13203o0.this.f45261a.m50836d();
            } else if (C26117w.m106852d((String) this.f45265a.getItem(position), C13203o0.this.f45262b.getResources().getString(C8207R.string.course_edit)) && C13203o0.this.f45261a != null) {
                C13203o0.this.f45261a.m50840h();
            } else if (C26117w.m106852d((String) this.f45265a.getItem(position), C13203o0.this.f45262b.getResources().getString(C8207R.string.course_exam)) && C13203o0.this.f45261a != null) {
                C13203o0.this.f45261a.m50837e();
            } else if (C26117w.m106852d((String) this.f45265a.getItem(position), C13203o0.this.f45262b.getResources().getString(C8207R.string.course_thesis)) && C13203o0.this.f45261a != null) {
                C13203o0.this.f45261a.m50838f();
            } else if (C26117w.m106852d((String) this.f45265a.getItem(position), C13203o0.this.f45262b.getResources().getString(C8207R.string.course_notice)) && C13203o0.this.f45261a != null) {
                C13203o0.this.f45261a.m50839g();
            } else if (C26117w.m106852d((String) this.f45265a.getItem(position), C13203o0.this.f45262b.getResources().getString(C8207R.string.course_homework)) && C13203o0.this.f45261a != null) {
                C13203o0.this.f45261a.m50843k();
            } else if (C26117w.m106852d((String) this.f45265a.getItem(position), C13203o0.this.f45262b.getResources().getString(C8207R.string.course_mission)) && C13203o0.this.f45261a != null) {
                C13203o0.this.f45261a.m50834b();
            } else if (C26117w.m106852d((String) this.f45265a.getItem(position), C13203o0.this.f45262b.getResources().getString(C8207R.string.course_catalog)) && C13203o0.this.f45261a != null) {
                C13203o0.this.f45261a.m50842j();
            }
            C13203o0.this.f45263c.dismiss();
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.o0$b */
    public interface b {
        /* renamed from: a */
        void m50833a();

        /* renamed from: b */
        void m50834b();

        /* renamed from: c */
        void m50835c();

        /* renamed from: d */
        void m50836d();

        /* renamed from: e */
        void m50837e();

        /* renamed from: f */
        void m50838f();

        /* renamed from: g */
        void m50839g();

        /* renamed from: h */
        void m50840h();

        /* renamed from: i */
        void m50841i();

        /* renamed from: j */
        void m50842j();

        /* renamed from: k */
        void m50843k();
    }

    /* renamed from: d */
    public PopupWindow m50828d(int layoutId) throws Resources.NotFoundException {
        View viewInflate = LayoutInflater.from(this.f45262b).inflate(layoutId, (ViewGroup) null);
        this.f45263c = new PopupWindow(viewInflate, (int) C6514d.m23592a(this.f45262b, 116.0f), -2);
        ListView listView = (ListView) viewInflate.findViewById(C8207R.id.listView);
        ArrayAdapter arrayAdapter = new ArrayAdapter(this.f45262b, C8207R.layout.group_popupwindow_item, this.f45262b.getResources().getStringArray(this.f45264d));
        listView.setAdapter((ListAdapter) arrayAdapter);
        listView.setOnItemClickListener(new a(arrayAdapter));
        this.f45263c.setBackgroundDrawable(new BitmapDrawable());
        this.f45263c.setOutsideTouchable(true);
        this.f45263c.setFocusable(true);
        return this.f45263c;
    }

    /* renamed from: e */
    public void m50829e(int arrayId) {
        this.f45264d = arrayId;
    }

    /* renamed from: f */
    public void m50830f(b listener) {
        this.f45261a = listener;
    }

    /* renamed from: g */
    public void m50831g(View v11) throws Resources.NotFoundException {
        if (this.f45263c == null) {
            m50828d(C8207R.layout.group_popupwindow);
        }
        this.f45263c.showAtLocation(v11, 53, (int) C6514d.m23592a(this.f45262b, 5.0f), (int) C6514d.m23592a(this.f45262b, 64.0f));
        C6778g.m24682d().m24684b(this.f45263c);
    }

    /* renamed from: h */
    public void m50832h(View v11) throws Resources.NotFoundException {
        if (this.f45263c == null) {
            m50828d(C8207R.layout.home_popwindow_left);
        }
        this.f45263c.showAtLocation(v11, 51, (int) C6514d.m23592a(this.f45262b, 6.0f), (int) C6514d.m23592a(this.f45262b, 64.0f));
        C6778g.m24682d().m24684b(this.f45263c);
    }

    public C13203o0(Context context) {
        this.f45262b = context;
    }
}
