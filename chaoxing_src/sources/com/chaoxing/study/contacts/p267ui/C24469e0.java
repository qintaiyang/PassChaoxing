package com.chaoxing.study.contacts.p267ui;

import android.content.Context;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.p230ui.GroupAvatar;
import com.chaoxing.mobile.group.widget.GroupFolder;
import com.chaoxing.study.contacts.C24133R;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.ui.e0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24469e0 extends BaseAdapter {

    /* renamed from: a */
    public List<Parcelable> f92856a;

    /* renamed from: b */
    public Context f92857b;

    /* renamed from: c */
    public ArrayList<Group> f92858c;

    /* renamed from: d */
    public boolean f92859d = true;

    /* renamed from: e */
    public int f92860e;

    /* renamed from: f */
    public b f92861f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.e0$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Group f92862a;

        public a(final Group val$group) {
            this.f92862a = val$group;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C24469e0.this.f92861f != null) {
                C24469e0.this.f92861f.mo76813G7(this.f92862a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.e0$b */
    public interface b {
        /* renamed from: G7 */
        void mo76813G7(Group group);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.e0$c */
    public static class c {

        /* renamed from: a */
        public View f92864a;

        /* renamed from: b */
        public CheckBox f92865b;

        /* renamed from: c */
        public GroupAvatar f92866c;

        /* renamed from: d */
        public TextView f92867d;

        /* renamed from: e */
        public TextView f92868e;

        /* renamed from: f */
        public RelativeLayout f92869f;

        /* renamed from: g */
        public TextView f92870g;

        /* renamed from: h */
        public RelativeLayout f92871h;

        /* renamed from: i */
        public TextView f92872i;

        /* renamed from: j */
        public TextView f92873j;

        /* renamed from: k */
        public TextView f92874k;

        /* renamed from: l */
        public TextView f92875l;

        /* renamed from: m */
        public TextView f92876m;

        /* renamed from: n */
        public TextView f92877n;

        public c(View rootView) {
            this.f92864a = rootView;
            this.f92865b = (CheckBox) rootView.findViewById(C24133R.id.cbSelector);
            this.f92866c = (GroupAvatar) rootView.findViewById(C24133R.id.ivGroupAvatar);
            this.f92867d = (TextView) rootView.findViewById(C24133R.id.tvGroupName);
            this.f92868e = (TextView) rootView.findViewById(C24133R.id.tvMemberCount);
            this.f92869f = (RelativeLayout) rootView.findViewById(C24133R.id.rl_showGroup);
            this.f92870g = (TextView) rootView.findViewById(C24133R.id.name);
            this.f92871h = (RelativeLayout) rootView.findViewById(C24133R.id.ll_showFolder);
            this.f92872i = (TextView) rootView.findViewById(C24133R.id.tvGroupName_Center);
            this.f92873j = (TextView) rootView.findViewById(C24133R.id.tv_folder);
            this.f92874k = (TextView) rootView.findViewById(C24133R.id.tv_top);
            this.f92875l = (TextView) rootView.findViewById(C24133R.id.tv_top_cen);
            this.f92876m = (TextView) rootView.findViewById(C24133R.id.tv_top_cen);
            this.f92877n = (TextView) rootView.findViewById(C24133R.id.tv_self);
        }
    }

    /* renamed from: b */
    public final void m100071b(final GroupFolder groupFolder, c vHolder) {
        vHolder.f92869f.setVisibility(8);
        vHolder.f92871h.setVisibility(0);
        vHolder.f92870g.setText(groupFolder.getName());
        vHolder.f92873j.setText(groupFolder.getList().size() + "");
    }

    /* renamed from: c */
    public final void m100072c(final Group group, c vHolder) {
        String str;
        vHolder.f92871h.setVisibility(8);
        vHolder.f92869f.setVisibility(0);
        if (this.f92859d) {
            vHolder.f92865b.setVisibility(0);
        } else {
            vHolder.f92865b.setVisibility(8);
        }
        if (group != null) {
            vHolder.f92865b.setChecked(m100073d(group));
            vHolder.f92867d.setText(group.getName());
            vHolder.f92872i.setText(group.getName());
            if (group.getMem_count() > 0) {
                str = group.getMem_count() + "";
            } else {
                str = "";
            }
            if (str.equals("")) {
                vHolder.f92867d.setVisibility(8);
                vHolder.f92868e.setVisibility(8);
                vHolder.f92872i.setVisibility(0);
            } else {
                vHolder.f92867d.setVisibility(0);
                vHolder.f92868e.setVisibility(0);
                vHolder.f92872i.setVisibility(8);
                vHolder.f92868e.setText("共享给 " + str + " 人");
            }
            if (group.getLogo_img() != null) {
                vHolder.f92866c.setImage(group.getLogo_img().getLitimg());
            } else {
                vHolder.f92866c.setImage(group.getPhotoList());
            }
            if (this.f92859d) {
                vHolder.f92865b.setOnClickListener(new a(group));
            }
        }
    }

    /* renamed from: d */
    public final boolean m100073d(Group group) {
        ArrayList<Group> arrayList = this.f92858c;
        if (arrayList == null) {
            return false;
        }
        Iterator<Group> it = arrayList.iterator();
        while (it.hasNext()) {
            if (it.next().getId().equals(group.getId())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public void m100074e(boolean choiceModel) {
        this.f92859d = choiceModel;
    }

    /* renamed from: f */
    public void m100075f(int from) {
        this.f92860e = from;
    }

    /* renamed from: g */
    public void m100076g(ArrayList<Group> group_select) {
        this.f92858c = group_select;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f92856a.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f92856a.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) {
        c cVar;
        String str;
        if (convertView == null) {
            convertView = LayoutInflater.from(this.f92857b).inflate(C24133R.layout.item_group_selector, (ViewGroup) null);
            cVar = new c(convertView);
            convertView.setTag(cVar);
        } else {
            cVar = (c) convertView.getTag();
        }
        Object item = getItem(position);
        if (!(item instanceof Group)) {
            m100071b((GroupFolder) item, cVar);
            return convertView;
        }
        Group group = (Group) item;
        m100072c(group, cVar);
        if (group.getIsCreater() == 1) {
            cVar.f92877n.setVisibility(0);
        } else {
            cVar.f92877n.setVisibility(8);
        }
        if (group.getTop() == 0) {
            cVar.f92874k.setVisibility(8);
            cVar.f92875l.setVisibility(8);
            cVar.f92876m.setVisibility(8);
            return convertView;
        }
        if (group.getMem_count() > 0) {
            str = group.getMem_count() + "";
        } else {
            str = "";
        }
        if (str.equals("")) {
            cVar.f92875l.setText(this.f92857b.getString(C25727R.string.grouplist_Top));
            cVar.f92875l.setVisibility(0);
            cVar.f92874k.setVisibility(8);
            return convertView;
        }
        cVar.f92874k.setText(this.f92857b.getString(C25727R.string.grouplist_Top));
        cVar.f92874k.setVisibility(0);
        cVar.f92875l.setVisibility(8);
        return convertView;
    }

    /* renamed from: h */
    public void m100077h(b itemListener) {
        this.f92861f = itemListener;
    }

    public C24469e0(Context mContext, List<Parcelable> list) {
        this.f92856a = list;
        this.f92857b = mContext;
    }
}
