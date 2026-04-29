package com.chaoxing.mobile.fanya.p229ui;

import android.app.Activity;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.FilterItemBean;
import com.chaoxing.mobile.fanya.FilterLabelBean;
import com.chaoxing.mobile.fanya.p229ui.C13165b1;
import com.chaoxing.mobile.resource.C21097f;
import com.chaoxing.mobile.resource.Resource;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import rw.C39620a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.fanya.ui.y0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C13233y0 {

    /* renamed from: a */
    public Activity f45351a;

    /* renamed from: b */
    public ListView f45352b;

    /* renamed from: c */
    public Button f45353c;

    /* renamed from: d */
    public Button f45354d;

    /* renamed from: e */
    public View f45355e;

    /* renamed from: f */
    public C13165b1 f45356f;

    /* renamed from: g */
    public FilterLabelBean f45357g;

    /* renamed from: h */
    public FilterLabelBean f45358h;

    /* renamed from: i */
    public FilterLabelBean f45359i;

    /* renamed from: k */
    public e f45361k;

    /* renamed from: l */
    public PopupWindow f45362l;

    /* renamed from: n */
    public String f45364n;

    /* renamed from: p */
    public C21097f.g0 f45366p;

    /* renamed from: j */
    public List<FilterLabelBean> f45360j = new ArrayList();

    /* renamed from: o */
    public List<Course> f45365o = new ArrayList();

    /* renamed from: q */
    public List<FilterItemBean> f45367q = new ArrayList();

    /* renamed from: r */
    public C13165b1.b f45368r = new c();

    /* renamed from: s */
    public View.OnClickListener f45369s = new d();

    /* renamed from: m */
    public C13168c1 f45363m = new C13168c1();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.y0$a */
    public class a implements PopupWindow.OnDismissListener {
        public a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            C13233y0.this.m50872j();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.y0$b */
    public class b implements C21097f.g0 {
        public b() {
        }

        @Override // com.chaoxing.mobile.resource.C21097f.g0
        /* renamed from: a */
        public void mo26204a(List<Resource> courseList) {
            C13233y0.this.m50874l(C21097f.m83252H().m83264C());
            C13233y0.this.m50873k();
        }

        @Override // com.chaoxing.mobile.resource.C21097f.g0
        public void onStart() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.y0$c */
    public class c implements C13165b1.b {
        public c() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.C13165b1.b
        /* renamed from: a */
        public void mo50787a() {
            if (C13233y0.this.f45358h != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(C13233y0.this.m50876n());
                C13233y0.this.f45358h.setFilterList(arrayList);
                C13233y0.this.f45356f.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.y0$d */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btn_reset) {
                C13233y0.this.m50880r();
            } else if (id2 == C8207R.id.btn_positive) {
                C13233y0.this.f45361k.mo49994a(C13233y0.this.f45360j);
                C13233y0.this.f45362l.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.y0$e */
    public interface e {
        /* renamed from: a */
        void mo49994a(List<FilterLabelBean> listData);

        void onDismiss();
    }

    /* renamed from: j */
    public void m50872j() {
        PopupWindow popupWindow = this.f45362l;
        if (popupWindow == null || !popupWindow.isShowing()) {
            e eVar = this.f45361k;
            if (eVar != null) {
                eVar.onDismiss();
                return;
            }
            return;
        }
        e eVar2 = this.f45361k;
        if (eVar2 != null) {
            eVar2.onDismiss();
        }
        this.f45362l.dismiss();
    }

    /* renamed from: l */
    public final void m50874l(List<Resource> courseList) {
        this.f45365o.clear();
        Iterator<Resource> it = courseList.iterator();
        while (it.hasNext()) {
            Object contents = it.next().getContents();
            if (contents instanceof Course) {
                this.f45365o.add((Course) contents);
            }
        }
    }

    /* renamed from: m */
    public final FilterItemBean m50875m() {
        FilterItemBean filterItemBean = new FilterItemBean();
        filterItemBean.setName(this.f45351a.getResources().getString(C8207R.string.mission_lib_task_all));
        filterItemBean.setChecked(false);
        filterItemBean.setCourseId("-1");
        filterItemBean.setFilterType(1);
        return filterItemBean;
    }

    @NonNull
    /* renamed from: n */
    public final List<FilterItemBean> m50876n() {
        ArrayList arrayList = new ArrayList();
        for (Course course : this.f45365o) {
            FilterItemBean filterItemBean = new FilterItemBean();
            filterItemBean.setFilterType(1);
            filterItemBean.setCourseId(course.f23564id);
            filterItemBean.setName(course.name);
            if (C26117w.m106852d(this.f45364n, course.f23564id)) {
                filterItemBean.setChecked(true);
                arrayList.add(0, filterItemBean);
            } else {
                filterItemBean.setChecked(false);
                arrayList.add(filterItemBean);
            }
        }
        return arrayList;
    }

    /* renamed from: o */
    public final FilterItemBean m50877o() {
        FilterItemBean filterItemBean = new FilterItemBean();
        filterItemBean.setName(this.f45351a.getResources().getString(C25727R.string.more));
        filterItemBean.setChecked(false);
        filterItemBean.setCourseId("-2");
        filterItemBean.setFilterType(4);
        return filterItemBean;
    }

    /* renamed from: p */
    public boolean m50878p() {
        PopupWindow popupWindow = this.f45362l;
        if (popupWindow != null) {
            return popupWindow.isShowing();
        }
        return false;
    }

    /* renamed from: r */
    public final void m50880r() {
        if (this.f45360j.isEmpty()) {
            return;
        }
        this.f45360j.clear();
        this.f45367q.clear();
        this.f45358h = null;
        m50873k();
    }

    /* renamed from: s */
    public void m50881s() {
        if (this.f45366p != null) {
            C21097f.m83252H().m83276P(this.f45366p);
        }
    }

    /* renamed from: t */
    public void m50882t(e onOptionListener) {
        this.f45361k = onOptionListener;
    }

    /* renamed from: u */
    public void m50883u(List<FilterLabelBean> filterList, View view) {
        this.f45355e = LayoutInflater.from(this.f45351a).inflate(C8207R.layout.filter_popwindow_view, (ViewGroup) null);
        this.f45362l = new PopupWindow(this.f45355e, -1, -2);
        this.f45352b = (ListView) this.f45355e.findViewById(C8207R.id.list_view);
        C13165b1 c13165b1 = new C13165b1(this.f45351a, this.f45360j);
        this.f45356f = c13165b1;
        c13165b1.m50786b(this.f45368r);
        this.f45352b.setAdapter((ListAdapter) this.f45356f);
        this.f45353c = (Button) this.f45355e.findViewById(C8207R.id.btn_reset);
        this.f45354d = (Button) this.f45355e.findViewById(C8207R.id.btn_positive);
        this.f45362l.setOutsideTouchable(true);
        this.f45362l.setFocusable(true);
        this.f45362l.setBackgroundDrawable(new BitmapDrawable());
        this.f45362l.setOnDismissListener(new a());
        C39620a.m160853a(this.f45362l, view);
        this.f45354d.setOnClickListener(this.f45369s);
        this.f45353c.setOnClickListener(this.f45369s);
        if (filterList.isEmpty()) {
            m50879q();
            return;
        }
        if (!this.f45360j.isEmpty()) {
            this.f45360j.clear();
        }
        this.f45360j.addAll(filterList);
    }

    public C13233y0(Activity context, String courseId) {
        this.f45351a = context;
        this.f45364n = courseId;
    }

    /* renamed from: k */
    public final void m50873k() {
        List<FilterItemBean> listM50876n = m50876n();
        this.f45367q.clear();
        this.f45367q.add(m50875m());
        if (listM50876n.size() > 13) {
            this.f45367q.addAll(listM50876n.subList(0, 11));
            this.f45367q.add(m50877o());
        } else {
            this.f45367q.addAll(listM50876n);
        }
        if (this.f45358h == null) {
            FilterLabelBean filterLabelBean = new FilterLabelBean();
            this.f45358h = filterLabelBean;
            filterLabelBean.setName(this.f45351a.getResources().getString(C8207R.string.mission_course_label));
            this.f45358h.setFold(false);
            this.f45358h.setType(1);
            this.f45358h.setFilterList(this.f45367q);
        }
        this.f45357g = this.f45363m.m50790c(this.f45351a);
        this.f45359i = this.f45363m.m50789b(this.f45351a);
        if (!this.f45360j.isEmpty()) {
            this.f45360j.clear();
        }
        this.f45360j.add(this.f45359i);
        this.f45360j.add(this.f45357g);
        this.f45360j.add(this.f45358h);
        this.f45356f.notifyDataSetChanged();
    }

    /* renamed from: q */
    public final void m50879q() {
        C21097f.m83252H().m83269I(this.f45351a);
        if (this.f45366p == null) {
            this.f45366p = new b();
        }
        C21097f.m83252H().m83283W(this.f45366p);
    }
}
