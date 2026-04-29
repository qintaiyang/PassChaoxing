package com.chaoxing.study.contacts.p267ui;

import android.content.Context;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import p1135yv.C41778e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.ui.h0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24475h0 extends BaseAdapter {

    /* renamed from: a */
    public Context f92913a;

    /* renamed from: b */
    public SelPersonInfo f92914b;

    /* renamed from: d */
    public b f92916d;

    /* renamed from: e */
    public C41778e f92917e;

    /* renamed from: g */
    public int f92919g;

    /* renamed from: c */
    public C25836a f92915c = C25836a.m105597h();

    /* renamed from: f */
    public ArrayList<Parcelable> f92918f = new ArrayList<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.h0$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Parcelable f92920a;

        public a(final Parcelable val$info) {
            this.f92920a = val$info;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C24475h0.this.f92916d != null) {
                C24475h0.this.f92916d.mo76988P(this.f92920a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.h0$b */
    public interface b {
        /* renamed from: P */
        void mo76988P(Object item);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.h0$c */
    public static class c {

        /* renamed from: a */
        public View f92922a;

        /* renamed from: b */
        public CircleImageView f92923b;

        /* renamed from: c */
        public CircleImageView f92924c;

        /* renamed from: d */
        public LinearLayout f92925d;

        public c(View rootView) {
            this.f92922a = rootView;
            this.f92923b = (CircleImageView) rootView.findViewById(C24133R.id.ivAvatar);
            this.f92924c = (CircleImageView) rootView.findViewById(C24133R.id.ivTag);
            this.f92925d = (LinearLayout) rootView.findViewById(C24133R.id.ivDelete);
        }
    }

    /* renamed from: f */
    public static void m100087f(List<Parcelable> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (Parcelable parcelable : list) {
            if (!arrayList.contains(parcelable)) {
                arrayList.add(parcelable);
            }
        }
        list.clear();
        list.addAll(arrayList);
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Parcelable getItem(int position) {
        return this.f92918f.get(position);
    }

    /* renamed from: c */
    public ArrayList<Parcelable> m100089c() {
        return this.f92918f;
    }

    /* renamed from: d */
    public final void m100090d() {
        SelPersonInfo selPersonInfo = this.f92914b;
        if (selPersonInfo != null) {
            SelPersonInfo.ArrayListObj<ContactPersonInfo> arrayListObj = selPersonInfo.list_person;
            SelPersonInfo.ArrayListObj<ContactsDepartmentInfo> arrayListObj2 = selPersonInfo.list_dept;
            SelPersonInfo.ArrayListObj<Clazz> arrayListObj3 = selPersonInfo.list_clazz;
            SelPersonInfo.ArrayListObj<Group> arrayListObj4 = selPersonInfo.list_group;
            SelPersonInfo.ArrayListObj<AttChatGroup> arrayListObj5 = selPersonInfo.list_chat_group;
            if (arrayListObj != null && !arrayListObj.isEmpty()) {
                this.f92918f.addAll(arrayListObj);
            }
            if (arrayListObj2 != null && !arrayListObj2.isEmpty()) {
                this.f92918f.addAll(arrayListObj2);
            }
            if (arrayListObj3 != null && !arrayListObj3.isEmpty()) {
                this.f92918f.addAll(arrayListObj3);
            }
            if (arrayListObj4 != null && !arrayListObj4.isEmpty()) {
                this.f92918f.addAll(arrayListObj4);
            }
            if (arrayListObj5 != null && !arrayListObj5.isEmpty()) {
                this.f92918f.addAll(arrayListObj5);
            }
            m100087f(this.f92918f);
        }
    }

    /* renamed from: e */
    public void m100091e(Object item) {
        try {
            this.f92918f.remove(item);
        } catch (Exception unused) {
        }
        super.notifyDataSetChanged();
    }

    /* renamed from: g */
    public void m100092g(b itemListener) {
        this.f92916d = itemListener;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f92918f.size();
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        c cVar;
        if (convertView == null) {
            convertView = LayoutInflater.from(this.f92913a).inflate(C24133R.layout.item_sel_search_person, (ViewGroup) null);
            cVar = new c(convertView);
            convertView.setTag(cVar);
        } else {
            cVar = (c) convertView.getTag();
        }
        Parcelable item = getItem(position);
        if (item instanceof ContactPersonInfo) {
            C26119y.m106942q(this.f92913a, ((ContactPersonInfo) item).getPic(), cVar.f92923b, C25727R.drawable.icon_user_head_portrait);
        } else if (item instanceof ContactsDepartmentInfo) {
            if (((ContactsDepartmentInfo) item).getCustom() == 1) {
                C26119y.m106942q(this.f92913a, "", cVar.f92923b, C24133R.drawable.icon_team);
            } else {
                C26119y.m106942q(this.f92913a, "", cVar.f92923b, C24133R.drawable.icon_depa);
            }
        } else if (item instanceof Clazz) {
            C26119y.m106942q(this.f92913a, "", cVar.f92923b, C25727R.drawable.icon_user_head_portrait);
        } else if (item instanceof Group) {
            C26119y.m106942q(this.f92913a, "", cVar.f92923b, C24133R.drawable.icon_group);
        } else if (item instanceof AttChatGroup) {
            C26119y.m106942q(this.f92913a, "", cVar.f92923b, C24133R.drawable.icon_attchatgroup);
        }
        LinearLayout linearLayout = cVar.f92925d;
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new a(item));
        }
        return convertView;
    }

    /* renamed from: h */
    public void m100093h(ArrayList<Parcelable> list) {
        this.f92918f = list;
    }

    /* renamed from: i */
    public void m100094i(int mType) {
        this.f92919g = mType;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        this.f92914b.updateData(true);
        m100090d();
        super.notifyDataSetChanged();
    }

    public C24475h0(Context context, SelPersonInfo selPersonInfo) {
        this.f92913a = context;
        this.f92914b = selPersonInfo;
        this.f92917e = new C41778e(context.getResources().getInteger(C25727R.integer.avatar_width), this.f92913a.getResources().getInteger(C25727R.integer.avatar_height));
        if (selPersonInfo != null) {
            selPersonInfo.updateData(true);
            m100090d();
        }
    }
}
