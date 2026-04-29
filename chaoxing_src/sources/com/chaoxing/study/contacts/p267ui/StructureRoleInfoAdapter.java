package com.chaoxing.study.contacts.p267ui;

import android.content.Context;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.CommonReceiver;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.bean.ContactRoleInfo;
import com.chaoxing.study.contacts.bean.RoleGroupInfo;
import com.chaoxing.study.contacts.p267ui.StructureRoleInfoAdapter;
import com.chaoxing.study.contacts.widget.RoleInfoItemView;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import tg.C40304w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class StructureRoleInfoAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final Context f92655a;

    /* renamed from: b */
    public List<Parcelable> f92656b;

    /* renamed from: c */
    public int f92657c;

    /* renamed from: e */
    public InterfaceC24440b f92659e;

    /* renamed from: d */
    public boolean f92658d = false;

    /* renamed from: f */
    public ArrayList<RoleGroupInfo> f92660f = new ArrayList<>();

    /* renamed from: g */
    public ArrayList<ContactRoleInfo> f92661g = new ArrayList<>();

    /* renamed from: h */
    public ArrayList<ContactPersonInfo> f92662h = new ArrayList<>();

    /* renamed from: i */
    public ArrayList<CommonReceiver> f92663i = new ArrayList<>();

    /* renamed from: j */
    public ArrayList<ContactPersonInfo> f92664j = new ArrayList<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ItemType {
        TYPE_ROLE_GROUP,
        TYPE_ROLE_INFO,
        TYPE_ROLE_INFO_PERSON
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.StructureRoleInfoAdapter$a */
    public class C24439a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final int f92665a;

        /* renamed from: b */
        public RoleInfoItemView f92666b;

        /* renamed from: n */
        public boolean m99952n(RoleGroupInfo roleGroupInfo, int type) {
            if (type == 0) {
                if (!C33960f.m137131g(StructureRoleInfoAdapter.this.f92660f)) {
                    Iterator it = StructureRoleInfoAdapter.this.f92660f.iterator();
                    while (it.hasNext()) {
                        if (((RoleGroupInfo) it.next()).getId().equals(roleGroupInfo.getId())) {
                            return true;
                        }
                    }
                }
            } else if (type == 1 && !C33960f.m137131g(StructureRoleInfoAdapter.this.f92663i)) {
                Iterator it2 = StructureRoleInfoAdapter.this.f92663i.iterator();
                while (it2.hasNext()) {
                    CommonReceiver commonReceiver = (CommonReceiver) it2.next();
                    if (!C26117w.m106865q(commonReceiver.getExt())) {
                        try {
                            if (new JSONObject(commonReceiver.getExt()).optString("roleGroupId").equals(roleGroupInfo.getId())) {
                                return true;
                            }
                        } catch (JSONException unused) {
                        }
                    }
                }
            }
            return false;
        }

        /* renamed from: o */
        public boolean m99953o(ContactRoleInfo contactRoleInfo, int type) {
            if (type == 0) {
                if (!C33960f.m137131g(StructureRoleInfoAdapter.this.f92661g)) {
                    Iterator it = StructureRoleInfoAdapter.this.f92661g.iterator();
                    while (it.hasNext()) {
                        if (((ContactRoleInfo) it.next()).getRole().equals(contactRoleInfo.getRole())) {
                            return true;
                        }
                    }
                }
            } else if (type == 1 && !C33960f.m137131g(StructureRoleInfoAdapter.this.f92663i)) {
                Iterator it2 = StructureRoleInfoAdapter.this.f92663i.iterator();
                while (it2.hasNext()) {
                    CommonReceiver commonReceiver = (CommonReceiver) it2.next();
                    if (!C26117w.m106865q(commonReceiver.getExt())) {
                        try {
                            if (new JSONObject(commonReceiver.getExt()).optString(C40304w.f146831k).equals(contactRoleInfo.getRole())) {
                                return true;
                            }
                        } catch (JSONException unused) {
                        }
                    }
                }
            }
            return false;
        }

        /* renamed from: p */
        public boolean m99954p(ContactPersonInfo contactRolePersonInfo, int type) {
            if (type == 0) {
                if (!C33960f.m137131g(StructureRoleInfoAdapter.this.f92662h)) {
                    Iterator it = StructureRoleInfoAdapter.this.f92662h.iterator();
                    while (it.hasNext()) {
                        if (((ContactPersonInfo) it.next()).getPuid().equals(contactRolePersonInfo.getPuid())) {
                            return true;
                        }
                    }
                }
            } else if (type == 1 && !C33960f.m137131g(StructureRoleInfoAdapter.this.f92664j)) {
                Iterator it2 = StructureRoleInfoAdapter.this.f92664j.iterator();
                while (it2.hasNext()) {
                    if (((ContactPersonInfo) it2.next()).getPuid().equals(contactRolePersonInfo.getPuid())) {
                        return true;
                    }
                }
            }
            return false;
        }

        public C24439a(@NonNull View itemView, int viewType) {
            super(itemView);
            this.f92665a = viewType;
            RoleInfoItemView roleInfoItemView = (RoleInfoItemView) itemView;
            this.f92666b = roleInfoItemView;
            roleInfoItemView.setChooseRoleGroup(StructureRoleInfoAdapter.this.f92657c);
            this.f92666b.setItemType(viewType);
            this.f92666b.setChoosePerson(StructureRoleInfoAdapter.this.f92658d);
            this.f92666b.m100302e();
            this.f92666b.f93330c.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.study.contacts.ui.i0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StructureRoleInfoAdapter.C24439a.m99948j(this.f92929a, view);
                }
            });
        }

        /* renamed from: m */
        public final void m99951m(Parcelable data, int type) {
            this.f92666b.setData(data);
            ItemType itemType = ItemType.TYPE_ROLE_GROUP;
            boolean zM99954p = false;
            boolean zM99952n = type == itemType.ordinal() ? m99952n((RoleGroupInfo) data, 1) : type == ItemType.TYPE_ROLE_INFO.ordinal() ? m99953o((ContactRoleInfo) data, 1) : type == ItemType.TYPE_ROLE_INFO_PERSON.ordinal() ? m99954p((ContactPersonInfo) data, 1) : false;
            this.f92666b.setEnableClick(!zM99952n);
            if (zM99952n) {
                this.f92666b.f93330c.setClickable(false);
                this.f92666b.f93330c.setButtonDrawable(C25727R.drawable.group_member_mr_checked);
                return;
            }
            if (type == itemType.ordinal()) {
                zM99954p = m99952n((RoleGroupInfo) data, 0);
            } else if (type == ItemType.TYPE_ROLE_INFO.ordinal()) {
                zM99954p = m99953o((ContactRoleInfo) data, 0);
            } else if (type == ItemType.TYPE_ROLE_INFO_PERSON.ordinal()) {
                zM99954p = m99954p((ContactPersonInfo) data, 0);
            }
            this.f92666b.m100301d(zM99954p);
            this.f92666b.f93330c.setButtonDrawable(zM99954p ? C25727R.drawable.group_member_checked : C25727R.drawable.state_unchecked);
        }

        /* renamed from: j */
        public static /* synthetic */ void m99948j(C24439a c24439a, View view) {
            c24439a.getClass();
            NBSActionInstrumentation.onClickEventEnter(view);
            if (StructureRoleInfoAdapter.this.f92659e != null) {
                StructureRoleInfoAdapter.this.f92659e.mo99955j7(c24439a.f92666b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.StructureRoleInfoAdapter$b */
    public interface InterfaceC24440b {
        /* renamed from: j7 */
        void mo99955j7(RoleInfoItemView roleInfoItemView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: A */
    public void m99939A(ArrayList<ContactPersonInfo> selectFixedRolePersonInfoList) {
        this.f92664j = selectFixedRolePersonInfoList;
    }

    /* renamed from: B */
    public void m99940B(ArrayList<RoleGroupInfo> selectRoleGroupList) {
        this.f92660f = selectRoleGroupList;
    }

    /* renamed from: C */
    public void m99941C(ArrayList<ContactRoleInfo> selectRoleInfoList) {
        this.f92661g = selectRoleInfoList;
    }

    /* renamed from: D */
    public void m99942D(ArrayList<ContactPersonInfo> selectRolePersonInfoList) {
        this.f92662h = selectRolePersonInfoList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Parcelable> list = this.f92656b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View viewInflate = LayoutInflater.from(this.f92655a).inflate(C24133R.layout.fragment_structure_role_info, parent, false);
        ItemType itemType = ItemType.TYPE_ROLE_GROUP;
        if (viewType == itemType.ordinal()) {
            return new C24439a(viewInflate, itemType.ordinal());
        }
        ItemType itemType2 = ItemType.TYPE_ROLE_INFO;
        if (viewType == itemType2.ordinal()) {
            return new C24439a(viewInflate, itemType2.ordinal());
        }
        ItemType itemType3 = ItemType.TYPE_ROLE_INFO_PERSON;
        if (viewType == itemType3.ordinal()) {
            return new C24439a(viewInflate, itemType3.ordinal());
        }
        return null;
    }

    /* renamed from: v */
    public Parcelable m99943v(int position) {
        List<Parcelable> list = this.f92656b;
        if (list == null) {
            return null;
        }
        return list.get(position);
    }

    /* renamed from: w */
    public void m99944w(boolean choosePerson) {
        this.f92658d = choosePerson;
    }

    /* renamed from: x */
    public void m99945x(int chooseRoleGroup) {
        this.f92657c = chooseRoleGroup;
    }

    /* renamed from: y */
    public void m99946y(InterfaceC24440b onItemCbClickListener) {
        this.f92659e = onItemCbClickListener;
    }

    /* renamed from: z */
    public void m99947z(ArrayList<CommonReceiver> selectFixedCommonReceiver) {
        this.f92663i = selectFixedCommonReceiver;
    }

    public StructureRoleInfoAdapter(Context mContext, List<Parcelable> objList) {
        this.f92656b = new ArrayList();
        this.f92655a = mContext;
        this.f92656b = objList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        Parcelable parcelableM99943v = m99943v(position);
        if (parcelableM99943v instanceof RoleGroupInfo) {
            return ItemType.TYPE_ROLE_GROUP.ordinal();
        }
        if (parcelableM99943v instanceof ContactRoleInfo) {
            return ItemType.TYPE_ROLE_INFO.ordinal();
        }
        if (parcelableM99943v instanceof ContactPersonInfo) {
            return ItemType.TYPE_ROLE_INFO_PERSON.ordinal();
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof C24439a) {
            C24439a c24439a = (C24439a) holder;
            c24439a.m99951m(m99943v(position), c24439a.f92665a);
        }
    }
}
