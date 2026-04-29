package com.chaoxing.study.contacts.p267ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.PersonGroup;
import com.chaoxing.study.contacts.widget.PersonGroupItemNewView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.ui.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24461a0 extends BaseAdapter {

    /* renamed from: a */
    public List<PersonGroup> f92788a;

    /* renamed from: b */
    public Context f92789b;

    /* renamed from: c */
    public d f92790c;

    /* renamed from: d */
    public PersonGroup f92791d;

    /* renamed from: e */
    public boolean f92792e;

    /* renamed from: f */
    public List<PersonGroup> f92793f;

    /* renamed from: g */
    public int f92794g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.a0$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PersonGroup f92795a;

        public a(final PersonGroup val$personGroup1) {
            this.f92795a = val$personGroup1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C24461a0.this.f92790c != null) {
                C24461a0.this.f92790c.mo99785P0(this.f92795a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.a0$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PersonGroup f92797a;

        public b(final PersonGroup val$personGroup1) {
            this.f92797a = val$personGroup1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C24461a0.this.f92790c != null) {
                C24461a0.this.f92790c.mo99780C2(this.f92797a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.a0$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PersonGroup f92799a;

        public c(final PersonGroup val$personGroup1) {
            this.f92799a = val$personGroup1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C24461a0.this.f92790c != null) {
                C24461a0.this.f92790c.mo99788x1(this.f92799a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.a0$d */
    public interface d {
        /* renamed from: C2 */
        void mo99780C2(PersonGroup personGroup);

        /* renamed from: P0 */
        void mo99785P0(PersonGroup personGroup);

        /* renamed from: x1 */
        void mo99788x1(PersonGroup personGroup);
    }

    public C24461a0(List<PersonGroup> lists, Context context) {
        this.f92794g = 0;
        this.f92788a = lists;
        this.f92789b = context;
    }

    /* renamed from: b */
    public List<PersonGroup> m100030b() {
        return this.f92793f;
    }

    /* renamed from: c */
    public boolean m100031c(int id2) {
        List<PersonGroup> list = this.f92793f;
        if (list != null && !list.isEmpty()) {
            Iterator<PersonGroup> it = this.f92793f.iterator();
            while (it.hasNext()) {
                if (id2 == it.next().getId()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: d */
    public void m100032d(boolean choiceModel) {
        this.f92792e = choiceModel;
    }

    /* renamed from: e */
    public void m100033e(d deleteItemListener) {
        this.f92790c = deleteItemListener;
    }

    /* renamed from: f */
    public void m100034f(PersonGroup personGroup) {
        this.f92791d = personGroup;
    }

    /* renamed from: g */
    public void m100035g(List<PersonGroup> selected_persongroups) {
        this.f92793f = selected_persongroups;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<PersonGroup> list = this.f92788a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        List<PersonGroup> list = this.f92788a;
        if (list == null) {
            return null;
        }
        return list.get(position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null || !(convertView instanceof PersonGroupItemNewView)) {
            convertView = LayoutInflater.from(this.f92789b).inflate(C24133R.layout.fragment_person_group_new_item, (ViewGroup) null);
        }
        PersonGroupItemNewView personGroupItemNewView = (PersonGroupItemNewView) convertView;
        PersonGroup personGroup = this.f92788a.get(position);
        personGroupItemNewView.setPersonInfo(personGroup);
        personGroupItemNewView.f93281c.setText(personGroup.getName());
        TextView textView = personGroupItemNewView.f93284f;
        String str = "";
        if (personGroup.getCnt() != 0) {
            str = personGroup.getCnt() + "";
        }
        textView.setText(str);
        int i11 = this.f92794g;
        if (i11 == 9) {
            personGroupItemNewView.f93285g.setVisibility(0);
            personGroupItemNewView.f93284f.setVisibility(8);
            personGroupItemNewView.f93286h.setVisibility(8);
        } else if (i11 == 10) {
            personGroupItemNewView.f93285g.setVisibility(8);
            personGroupItemNewView.f93284f.setVisibility(0);
            personGroupItemNewView.f93286h.setVisibility(8);
        } else {
            personGroupItemNewView.f93285g.setVisibility(8);
        }
        PersonGroup personGroup2 = this.f92791d;
        if (personGroup2 != null) {
            if (personGroup2.getId() == personGroup.getId()) {
                personGroupItemNewView.f93281c.setTextColor(this.f92789b.getResources().getColor(C24133R.color.gray_999999));
            } else {
                personGroupItemNewView.f93281c.setTextColor(this.f92789b.getResources().getColor(C24133R.color.color_333333));
            }
        }
        if (this.f92792e) {
            personGroupItemNewView.f93280b.setVisibility(0);
            if (m100031c(personGroup.getId())) {
                personGroupItemNewView.f93280b.setChecked(true);
            } else {
                personGroupItemNewView.f93280b.setChecked(false);
            }
        } else {
            personGroupItemNewView.f93280b.setVisibility(8);
        }
        personGroupItemNewView.f93282d.setOnClickListener(new a(personGroup));
        personGroupItemNewView.f93287i.setOnClickListener(new b(personGroup));
        personGroupItemNewView.f93283e.setOnClickListener(new c(personGroup));
        return convertView;
    }

    public C24461a0(List<PersonGroup> lists, Context context, int sort_key) {
        this.f92788a = lists;
        this.f92789b = context;
        this.f92794g = sort_key;
    }
}
