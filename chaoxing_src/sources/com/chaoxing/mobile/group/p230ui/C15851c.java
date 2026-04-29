package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.widget.LieaveItemView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.ui.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C15851c extends BaseAdapter {

    /* renamed from: a */
    public Context f55756a;

    /* renamed from: b */
    public List<ContactsDepartmentInfo> f55757b;

    /* renamed from: c */
    public ArrayList<ContactsDepartmentInfo> f55758c = new ArrayList<>();

    /* renamed from: d */
    public c f55759d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.c$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f55760a;

        /* renamed from: b */
        public final /* synthetic */ LieaveItemView f55761b;

        public a(final int val$position, final LieaveItemView val$itemView) {
            this.f55760a = val$position;
            this.f55761b = val$itemView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            c cVar = C15851c.this.f55759d;
            if (cVar != null) {
                cVar.mo56114J1(this.f55760a, this.f55761b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.c$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f55763a;

        /* renamed from: b */
        public final /* synthetic */ LieaveItemView f55764b;

        public b(final int val$position, final LieaveItemView val$itemView) {
            this.f55763a = val$position;
            this.f55764b = val$itemView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            c cVar = C15851c.this.f55759d;
            if (cVar != null) {
                cVar.mo56114J1(this.f55763a, this.f55764b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.c$c */
    public interface c {
        /* renamed from: J1 */
        void mo56114J1(int position, LieaveItemView itemView);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: a */
    public void m61097a() {
        List<ContactsDepartmentInfo> list = this.f55757b;
        if (list != null && !list.isEmpty()) {
            for (ContactsDepartmentInfo contactsDepartmentInfo : this.f55757b) {
                Iterator<ContactsDepartmentInfo> it = this.f55758c.iterator();
                while (true) {
                    if (it.hasNext()) {
                        ContactsDepartmentInfo next = it.next();
                        if ((next.getId() + "").equals(contactsDepartmentInfo.getId())) {
                            this.f55758c.remove(next);
                            break;
                        }
                    }
                }
            }
        }
        notifyDataSetChanged();
    }

    /* renamed from: b */
    public void m61098b() {
        List<ContactsDepartmentInfo> list = this.f55757b;
        if (list != null && !list.isEmpty()) {
            for (ContactsDepartmentInfo contactsDepartmentInfo : this.f55757b) {
                Iterator<ContactsDepartmentInfo> it = this.f55758c.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        this.f55758c.add(contactsDepartmentInfo);
                        break;
                    }
                    if ((it.next().getId() + "").equals(contactsDepartmentInfo.getId())) {
                        break;
                    }
                }
            }
        }
        notifyDataSetChanged();
    }

    /* renamed from: c */
    public void m61099c(c ItemListener) {
        this.f55759d = ItemListener;
    }

    /* renamed from: d */
    public void m61100d(ArrayList<ContactsDepartmentInfo> mSelectedDeptItemIdList) {
        this.f55758c = mSelectedDeptItemIdList;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f55757b.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f55757b.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) {
        if (convertView == null || !(convertView instanceof LieaveItemView)) {
            convertView = LayoutInflater.from(this.f55756a).inflate(C24133R.layout.item_leave_addgroup, (ViewGroup) null);
        }
        LieaveItemView lieaveItemView = (LieaveItemView) convertView;
        ContactsDepartmentInfo contactsDepartmentInfo = (ContactsDepartmentInfo) getItem(position);
        lieaveItemView.setPersonInfo(contactsDepartmentInfo);
        lieaveItemView.f93271b.setText(contactsDepartmentInfo.getName());
        lieaveItemView.f93271b.setOnClickListener(new a(position, lieaveItemView));
        lieaveItemView.f93270a.setOnClickListener(new b(position, lieaveItemView));
        lieaveItemView.m100286c(false);
        ArrayList<ContactsDepartmentInfo> arrayList = this.f55758c;
        if (arrayList != null) {
            Iterator<ContactsDepartmentInfo> it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if ((it.next().getId() + "").equals(contactsDepartmentInfo.getId())) {
                    lieaveItemView.m100286c(true);
                    break;
                }
            }
        }
        return convertView;
    }

    public C15851c(Context mContext, List<ContactsDepartmentInfo> list) {
        this.f55757b = new ArrayList();
        this.f55756a = mContext;
        this.f55757b = list;
    }
}
