package com.chaoxing.study.contacts.p267ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.PersonGroup;
import com.chaoxing.study.contacts.widget.PersonGroupItemView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.ui.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24499z extends BaseAdapter {

    /* renamed from: a */
    public List<PersonGroup> f93081a;

    /* renamed from: b */
    public Context f93082b;

    /* renamed from: c */
    public c f93083c;

    /* renamed from: d */
    public PersonGroup f93084d;

    /* renamed from: e */
    public boolean f93085e;

    /* renamed from: f */
    public List<PersonGroup> f93086f;

    /* renamed from: g */
    public int f93087g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.z$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PersonGroup f93088a;

        public a(final PersonGroup val$personGroup1) {
            this.f93088a = val$personGroup1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C24499z.this.f93083c != null) {
                C24499z.this.f93083c.m100174P0(this.f93088a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.z$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PersonGroup f93090a;

        public b(final PersonGroup val$personGroup1) {
            this.f93090a = val$personGroup1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C24499z.this.f93083c != null) {
                C24499z.this.f93083c.m100175x1(this.f93090a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.z$c */
    public interface c {
        /* renamed from: P0 */
        void m100174P0(PersonGroup personGroup);

        /* renamed from: x1 */
        void m100175x1(PersonGroup personGroup);
    }

    public C24499z(List<PersonGroup> lists, Context context) {
        this.f93087g = 0;
        this.f93081a = lists;
        this.f93082b = context;
    }

    /* renamed from: b */
    public List<PersonGroup> m100168b() {
        return this.f93086f;
    }

    /* renamed from: c */
    public boolean m100169c(int id2) {
        List<PersonGroup> list = this.f93086f;
        if (list != null && !list.isEmpty()) {
            Iterator<PersonGroup> it = this.f93086f.iterator();
            while (it.hasNext()) {
                if (id2 == it.next().getId()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: d */
    public void m100170d(boolean choiceModel) {
        this.f93085e = choiceModel;
    }

    /* renamed from: e */
    public void m100171e(c deleteItemListener) {
        this.f93083c = deleteItemListener;
    }

    /* renamed from: f */
    public void m100172f(PersonGroup personGroup) {
        this.f93084d = personGroup;
    }

    /* renamed from: g */
    public void m100173g(List<PersonGroup> selected_persongroups) {
        this.f93086f = selected_persongroups;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<PersonGroup> list = this.f93081a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        List<PersonGroup> list = this.f93081a;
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
        if (convertView == null || !(convertView instanceof PersonGroupItemView)) {
            convertView = LayoutInflater.from(this.f93082b).inflate(C24133R.layout.fragment_person_group_item, (ViewGroup) null);
        }
        PersonGroupItemView personGroupItemView = (PersonGroupItemView) convertView;
        PersonGroup personGroup = this.f93081a.get(position);
        personGroupItemView.setPersonInfo(personGroup);
        personGroupItemView.f93292c.setText(personGroup.getName());
        TextView textView = personGroupItemView.f93295f;
        String str = "";
        if (personGroup.getCnt() != 0) {
            str = personGroup.getCnt() + "";
        }
        textView.setText(str);
        if (this.f93087g == 9) {
            personGroupItemView.f93296g.setVisibility(0);
            personGroupItemView.f93295f.setVisibility(8);
            personGroupItemView.f93297h.setVisibility(8);
        } else {
            personGroupItemView.f93296g.setVisibility(8);
        }
        PersonGroup personGroup2 = this.f93084d;
        if (personGroup2 != null) {
            if (personGroup2.getId() == personGroup.getId()) {
                personGroupItemView.f93292c.setTextColor(this.f93082b.getResources().getColor(C24133R.color.gray_999999));
            } else {
                personGroupItemView.f93292c.setTextColor(this.f93082b.getResources().getColor(C24133R.color.color_333333));
            }
        }
        if (this.f93085e) {
            personGroupItemView.f93291b.setVisibility(0);
            if (m100169c(personGroup.getId())) {
                personGroupItemView.f93291b.setChecked(true);
            } else {
                personGroupItemView.f93291b.setChecked(false);
            }
        } else {
            personGroupItemView.f93291b.setVisibility(8);
        }
        personGroupItemView.f93293d.setOnClickListener(new a(personGroup));
        personGroupItemView.f93294e.setOnClickListener(new b(personGroup));
        return convertView;
    }

    public C24499z(List<PersonGroup> lists, Context context, int sort_key) {
        this.f93081a = lists;
        this.f93082b = context;
        this.f93087g = sort_key;
    }
}
