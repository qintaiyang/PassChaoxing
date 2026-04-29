package com.chaoxing.mobile.fanya.p229ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.TextView;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.fanya.ui.f1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C13177f1 extends BaseAdapter {

    /* renamed from: a */
    public List<Clazz> f45180a;

    /* renamed from: b */
    public Context f45181b;

    /* renamed from: c */
    public ArrayList<Clazz> f45182c;

    /* renamed from: d */
    public b f45183d;

    /* renamed from: e */
    public ArrayList<Clazz> f45184e = new ArrayList<>();

    /* renamed from: f */
    public boolean f45185f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.f1$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Clazz f45186a;

        public a(final Clazz val$clazz) {
            this.f45186a = val$clazz;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C13177f1.this.f45183d != null) {
                C13177f1.this.f45183d.mo50079k8(this.f45186a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.f1$b */
    public interface b {
        /* renamed from: k8 */
        void mo50079k8(Clazz clazz);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) {
        c cVar;
        if (convertView == null) {
            convertView = LayoutInflater.from(this.f45181b).inflate(C8207R.layout.sel_clazz_item, (ViewGroup) null);
            cVar = new c(convertView);
            convertView.setTag(cVar);
        } else {
            cVar = (c) convertView.getTag();
        }
        Clazz clazz = this.f45180a.get(position);
        if (this.f45185f) {
            cVar.f45188a.setVisibility(0);
        } else {
            cVar.f45188a.setVisibility(8);
        }
        if (clazz != null) {
            cVar.f45189b.setText(clazz.name);
            cVar.f45191d.setText(clazz.studentcount + "");
            cVar.f45190c.setOnClickListener(new a(clazz));
            if (m50797c(clazz.getId())) {
                cVar.f45190c.setOnClickListener(null);
                cVar.f45188a.setButtonDrawable(C25727R.drawable.group_member_mr_checked);
                return convertView;
            }
            if (m50798d(clazz)) {
                cVar.f45188a.setButtonDrawable(C25727R.drawable.group_member_checked);
                cVar.f45188a.setChecked(m50798d(clazz));
                return convertView;
            }
            cVar.f45188a.setChecked(m50798d(clazz));
            cVar.f45188a.setButtonDrawable(C25727R.drawable.state_unchecked);
        }
        return convertView;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.f1$c */
    public static class c {

        /* renamed from: a */
        public CheckBox f45188a;

        /* renamed from: b */
        public TextView f45189b;

        /* renamed from: c */
        public View f45190c;

        /* renamed from: d */
        public TextView f45191d;

        public c(View convertView) {
            this.f45188a = (CheckBox) convertView.findViewById(C8207R.id.cb_selected);
            this.f45189b = (TextView) convertView.findViewById(C8207R.id.tvName);
            this.f45190c = convertView.findViewById(C8207R.id.v_left_area);
            this.f45191d = (TextView) convertView.findViewById(C8207R.id.tv_num_count);
        }
    }

    /* renamed from: b */
    public ArrayList<Clazz> m50796b() {
        return this.f45184e;
    }

    /* renamed from: c */
    public boolean m50797c(String ccid) {
        ArrayList<Clazz> arrayList = this.f45184e;
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        Iterator<Clazz> it = this.f45184e.iterator();
        while (it.hasNext()) {
            if ((it.next().getId() + "").equals(ccid)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public final boolean m50798d(Clazz clazz) {
        ArrayList<Clazz> arrayList = this.f45182c;
        if (arrayList == null) {
            return false;
        }
        Iterator<Clazz> it = arrayList.iterator();
        while (it.hasNext()) {
            if (it.next().f23564id.equals(clazz.f23564id)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public boolean m50799e() {
        return this.f45185f;
    }

    /* renamed from: f */
    public void m50800f(ArrayList<Clazz> clazz_select) {
        this.f45182c = clazz_select;
    }

    /* renamed from: g */
    public void m50801g(b itemListener) {
        this.f45183d = itemListener;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f45180a.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f45180a.get(position);
    }

    /* renamed from: h */
    public void m50802h(ArrayList<Clazz> pSelectedFixedClazzItemList) {
        this.f45184e = pSelectedFixedClazzItemList;
    }

    /* renamed from: i */
    public void m50803i(boolean pShowCheck) {
        this.f45185f = pShowCheck;
    }

    public C13177f1(List<Clazz> list, Context mContext) {
        this.f45180a = list;
        this.f45181b = mContext;
    }
}
