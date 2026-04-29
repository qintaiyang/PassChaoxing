package com.chaoxing.mobile.notify.p239ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.CommonReceiver;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.MultipleUnitsInfo;
import com.chaoxing.study.contacts.widget.FriendItemView;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.notify.ui.q0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C19637q0 extends BaseAdapter {

    /* renamed from: a */
    public Context f72008a;

    /* renamed from: b */
    public ArrayList f72009b;

    /* renamed from: c */
    public k f72010c;

    /* renamed from: f */
    public C24207u f72013f;

    /* renamed from: h */
    public String f72015h;

    /* renamed from: i */
    public int f72016i;

    /* renamed from: j */
    public boolean f72017j;

    /* renamed from: k */
    public boolean f72018k;

    /* renamed from: l */
    public String f72019l;

    /* renamed from: o */
    public l f72022o;

    /* renamed from: r */
    public GroupManager f72025r;

    /* renamed from: s */
    public m f72026s;

    /* renamed from: d */
    public ArrayList<ContactPersonInfo> f72011d = new ArrayList<>();

    /* renamed from: e */
    public ArrayList<ContactPersonInfo> f72012e = new ArrayList<>();

    /* renamed from: m */
    public ArrayList<ContactsDepartmentInfo> f72020m = new ArrayList<>();

    /* renamed from: n */
    public ArrayList<ContactsDepartmentInfo> f72021n = new ArrayList<>();

    /* renamed from: p */
    public ArrayList<CommonReceiver> f72023p = new ArrayList<>();

    /* renamed from: q */
    public ArrayList<CommonReceiver> f72024q = new ArrayList<>();

    /* renamed from: t */
    public boolean f72027t = false;

    /* renamed from: g */
    public String f72014g = AccountManager.m97946E().m97969F().getUid();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.q0$a */
    public class a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ Group f72028a;

        public a(final Group val$group) {
            this.f72028a = val$group;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean checked) {
            C19637q0.this.f72026s.mo76769E(this.f72028a, checked);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.q0$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.q0$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactsDepartmentInfo f72031a;

        public c(final ContactsDepartmentInfo val$departmentInfo) {
            this.f72031a = val$departmentInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C19637q0.this.f72022o != null) {
                C19637q0.this.f72022o.mo76758n5(this.f72031a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.q0$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f72033a;

        public d(final ContactPersonInfo val$personInfo) {
            this.f72033a = val$personInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C19637q0.this.f72010c != null) {
                C19637q0.this.f72010c.mo76746c(this.f72033a, false);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.q0$e */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f72035a;

        public e(final ContactPersonInfo val$personInfo) {
            this.f72035a = val$personInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C19637q0.this.f72010c != null) {
                C19637q0.this.f72010c.mo76746c(this.f72035a, false);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.q0$f */
    public class f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f72037a;

        public f(final ContactPersonInfo val$personInfo) {
            this.f72037a = val$personInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C19637q0.this.f72010c != null) {
                C19637q0.this.f72010c.mo76746c(this.f72037a, true);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.q0$g */
    public class g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f72039a;

        public g(final ContactPersonInfo val$personInfo) {
            this.f72039a = val$personInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C19637q0.this.f72010c != null) {
                C19637q0.this.f72010c.mo76746c(this.f72039a, true);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.q0$h */
    public class h implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ Group f72041a;

        public h(final Group val$folder) {
            this.f72041a = val$folder;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean checked) {
            C19637q0.this.f72026s.mo76769E(this.f72041a, checked);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.q0$i */
    public class i implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Group f72043a;

        public i(final Group val$folder) {
            this.f72043a = val$folder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C19637q0.this.f72026s.mo76768D(this.f72043a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.q0$j */
    public class j implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ n f72045a;

        public j(final n val$holder) {
            this.f72045a = val$holder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f72045a.f72048b.setChecked(true);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.q0$k */
    public interface k {
        /* renamed from: c */
        void mo76746c(ContactPersonInfo personInfo, boolean add);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.q0$l */
    public interface l {
        /* renamed from: n5 */
        void mo76758n5(ContactsDepartmentInfo departmentInfo);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.q0$m */
    public interface m {
        /* renamed from: D */
        void mo76768D(Group item);

        /* renamed from: E */
        void mo76769E(Group item, boolean checked);

        /* renamed from: a */
        boolean mo76770a(Group item);

        /* renamed from: b */
        int mo76771b();

        /* renamed from: c */
        boolean mo76772c(Group item);

        /* renamed from: z */
        boolean mo76773z(Group item);
    }

    /* renamed from: f */
    public final boolean m77422f(String deptId, int flag) {
        ArrayList<ContactsDepartmentInfo> arrayList;
        ArrayList<ContactsDepartmentInfo> arrayList2;
        if (flag == 0) {
            if (TextUtils.isEmpty(deptId) || (arrayList2 = this.f72021n) == null) {
                return false;
            }
            Iterator<ContactsDepartmentInfo> it = arrayList2.iterator();
            while (it.hasNext()) {
                if (deptId.equals(it.next().getId())) {
                    return true;
                }
            }
        } else if (!TextUtils.isEmpty(deptId) && (arrayList = this.f72020m) != null) {
            Iterator<ContactsDepartmentInfo> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (deptId.equals(it2.next().getId())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: g */
    public final boolean m77423g(String puid, int flag) {
        ArrayList<ContactPersonInfo> arrayList;
        ArrayList<ContactPersonInfo> arrayList2;
        if (flag == 0) {
            if (TextUtils.isEmpty(puid) || (arrayList2 = this.f72011d) == null) {
                return false;
            }
            Iterator<ContactPersonInfo> it = arrayList2.iterator();
            while (it.hasNext()) {
                if (puid.equals(it.next().getPuid())) {
                    return true;
                }
            }
        } else if (!TextUtils.isEmpty(puid) && (arrayList = this.f72012e) != null) {
            Iterator<ContactPersonInfo> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (puid.equals(it2.next().getPuid())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: h */
    public final boolean m77424h(String fid, int flag) {
        ArrayList<CommonReceiver> arrayList;
        ArrayList<CommonReceiver> arrayList2;
        if (flag == 0) {
            if (TextUtils.isEmpty(fid) || (arrayList2 = this.f72024q) == null) {
                return false;
            }
            Iterator<CommonReceiver> it = arrayList2.iterator();
            while (it.hasNext()) {
                if (fid.equals(it.next().getId())) {
                    return true;
                }
            }
        } else if (!TextUtils.isEmpty(fid) && (arrayList = this.f72023p) != null) {
            Iterator<CommonReceiver> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (fid.equals(it2.next().getId())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: y */
    public final void m77441y(FriendItemView itemView, final ContactPersonInfo personInfo, int followStatus) {
        if (followStatus == 2 || followStatus == 3) {
            if (followStatus == 2) {
                itemView.f93237m.setText(this.f72008a.getString(C8207R.string.pcenter_message_addfirend_Added));
                itemView.f93237m.setVisibility(8);
            } else if (TextUtils.isEmpty(this.f72015h) || followStatus != 3) {
                itemView.f93237m.setText(C8207R.string.persioninfo_added_friend);
            } else {
                itemView.f93237m.setVisibility(8);
            }
            itemView.f93237m.setOnClickListener(new d(personInfo));
            itemView.f93244t.setOnClickListener(new e(personInfo));
            itemView.f93237m.setBackgroundResource(C25727R.drawable.gray_btn_attachment);
            itemView.f93237m.setTextColor(this.f72008a.getResources().getColor(C8207R.color.account_gray));
        } else {
            itemView.f93237m.setText(this.f72008a.getString(C8207R.string.pcenter_message_addfirend_addFriend));
            itemView.f93237m.setOnClickListener(new f(personInfo));
            itemView.f93244t.setOnClickListener(new g(personInfo));
            itemView.f93237m.setBackgroundResource(C25727R.drawable.blue_btn_attachment);
            itemView.f93237m.setTextColor(this.f72008a.getResources().getColor(C8207R.color.normal_blue));
        }
        if (followStatus == 1) {
            itemView.f93241q.setVisibility(0);
        } else {
            itemView.f93241q.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.q0$n */
    public static class n {

        /* renamed from: a */
        public TextView f72047a;

        /* renamed from: b */
        public CheckBox f72048b;

        /* renamed from: c */
        public RoundedImageView f72049c;

        /* renamed from: d */
        public TextView f72050d;

        /* renamed from: e */
        public TextView f72051e;

        /* renamed from: f */
        public TextView f72052f;

        /* renamed from: g */
        public TextView f72053g;

        /* renamed from: h */
        public TextView f72054h;

        public n(View convertView) {
            this.f72048b = (CheckBox) convertView.findViewById(C8207R.id.cb_selector);
            this.f72049c = (RoundedImageView) convertView.findViewById(C8207R.id.ga_icon);
            this.f72050d = (TextView) convertView.findViewById(C8207R.id.tv_name);
            this.f72051e = (TextView) convertView.findViewById(C8207R.id.tv_count);
            this.f72052f = (TextView) convertView.findViewById(C8207R.id.tv_self);
            this.f72053g = (TextView) convertView.findViewById(C8207R.id.tv_top);
            this.f72054h = (TextView) convertView.findViewById(C8207R.id.tvEnterFolder);
            this.f72047a = (TextView) convertView.findViewById(C8207R.id.tvContent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.q0$o */
    public static class o {

        /* renamed from: a */
        public CheckBox f72055a;

        /* renamed from: b */
        public CircleImageView f72056b;

        /* renamed from: c */
        public TextView f72057c;

        /* renamed from: d */
        public TextView f72058d;

        /* renamed from: e */
        public TextView f72059e;

        public o(View convertView) {
            this.f72055a = (CheckBox) convertView.findViewById(C8207R.id.cb_selected);
            this.f72056b = (CircleImageView) convertView.findViewById(C8207R.id.ivPhoto);
            this.f72057c = (TextView) convertView.findViewById(C8207R.id.tv_name);
            this.f72058d = (TextView) convertView.findViewById(C8207R.id.tv_self_create);
            this.f72059e = (TextView) convertView.findViewById(C8207R.id.tvCount);
        }
    }

    /* renamed from: d */
    public final boolean m77420d(ContactPersonInfo personInfo) {
        ArrayList<ContactPersonInfo> arrayList;
        if (personInfo == null || (arrayList = this.f72011d) == null) {
            return false;
        }
        Iterator<ContactPersonInfo> it = arrayList.iterator();
        while (it.hasNext()) {
            ContactPersonInfo next = it.next();
            if (next != null && !TextUtils.isEmpty(next.getUid()) && !TextUtils.isEmpty(personInfo.getUid()) && next.getUid().equals(personInfo.getUid())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public final void m77421e(n holder) {
        holder.f72051e.setVisibility(0);
        holder.f72054h.setVisibility(0);
        holder.f72054h.setOnClickListener(null);
        holder.f72054h.setText("");
        holder.f72049c.setVisibility(0);
        holder.f72050d.setVisibility(0);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList arrayList = this.f72009b;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f72009b.get(position);
    }

    /* renamed from: j */
    public void m77426j(boolean choiceModel) {
        this.f72017j = choiceModel;
    }

    /* renamed from: k */
    public final void m77427k(n holder, final Group folder) {
        holder.f72047a.setVisibility(8);
        if (this.f72026s.mo76771b() == 1) {
            holder.f72048b.setVisibility(8);
            holder.f72048b.setEnabled(false);
        } else {
            if (this.f72027t) {
                holder.f72048b.setVisibility(8);
            } else {
                holder.f72048b.setVisibility(0);
            }
            holder.f72048b.setEnabled(false);
        }
        holder.f72048b.setOnCheckedChangeListener(null);
        holder.f72048b.setChecked(this.f72026s.mo76773z(folder));
        if (holder.f72048b.isEnabled()) {
            holder.f72048b.setButtonDrawable(C25727R.drawable.checkbox_group_member);
            holder.f72048b.setOnCheckedChangeListener(new h(folder));
        } else {
            holder.f72048b.setButtonDrawable(C8207R.drawable.checkbox_unnable);
        }
        if (this.f72026s.mo76772c(folder)) {
            holder.f72054h.setVisibility(0);
            holder.f72051e.setVisibility(8);
            holder.f72054h.setOnClickListener(new i(folder));
        } else {
            holder.f72051e.setVisibility(0);
            holder.f72054h.setVisibility(8);
        }
        holder.f72049c.setImageResource(C8207R.drawable.ic_folder_course_group_42dp);
        holder.f72050d.setText(folder.getName());
        GroupManager groupManager = this.f72025r;
        if (groupManager == null) {
            holder.f72051e.setVisibility(8);
            return;
        }
        int iM53114H = groupManager.m53114H(folder);
        TextView textView = holder.f72051e;
        String str = "";
        if (iM53114H != 0) {
            str = iM53114H + "";
        }
        textView.setText(str);
    }

    /* renamed from: l */
    public void m77428l(int from) {
        this.f72016i = from;
        if (from == C10883e.f36870n0) {
            this.f72027t = true;
        }
    }

    /* renamed from: m */
    public final void m77429m(final n holder, final Group group) {
        if (this.f72026s.mo76771b() == 1) {
            holder.f72048b.setVisibility(8);
            holder.f72048b.setEnabled(false);
        } else {
            if (this.f72027t) {
                holder.f72048b.setVisibility(8);
            } else {
                holder.f72048b.setVisibility(0);
            }
            holder.f72048b.setEnabled(true);
        }
        holder.f72049c.setOnClickListener(new j(holder));
        holder.f72048b.setOnCheckedChangeListener(null);
        if (this.f72026s.mo76770a(group)) {
            holder.f72048b.setChecked(true);
            holder.f72048b.setButtonDrawable(C25727R.drawable.group_member_mr_checked);
        } else {
            holder.f72048b.setButtonDrawable(C25727R.drawable.checkbox_group_member);
            holder.f72048b.setChecked(this.f72026s.mo76773z(group));
            holder.f72048b.setOnCheckedChangeListener(new a(group));
        }
        if (group.getLogo_img() != null) {
            m77425i(holder.f72049c, group.getLogo_img().getLitimg(), C25727R.drawable.ic_group_head_item);
        }
        holder.f72050d.setText(group.getName());
        holder.f72051e.setVisibility(8);
        if (!group.isShowMemberCount()) {
            holder.f72047a.setVisibility(8);
            return;
        }
        holder.f72047a.setText(this.f72008a.getString(C8207R.string.grouplist_Sharedwith) + group.getS_memCount2() + this.f72008a.getString(C8207R.string.grouplist_people) + " ");
    }

    /* renamed from: n */
    public void m77430n(k itemListener) {
        this.f72010c = itemListener;
    }

    /* renamed from: o */
    public void m77431o(String kw2) {
        this.f72015h = kw2;
    }

    /* renamed from: p */
    public void m77432p(l onDeptItemListener) {
        this.f72022o = onDeptItemListener;
    }

    /* renamed from: q */
    public void m77433q(ArrayList<CommonReceiver> mSelectedCommonItemListAll) {
        this.f72024q = mSelectedCommonItemListAll;
    }

    /* renamed from: r */
    public void m77434r(ArrayList<CommonReceiver> mSelectedCommonItemList) {
        this.f72023p = mSelectedCommonItemList;
    }

    /* renamed from: s */
    public void m77435s(ArrayList<ContactsDepartmentInfo> mSelectedDeptItemListAll) {
        this.f72021n = mSelectedDeptItemListAll;
    }

    /* renamed from: t */
    public void m77436t(ArrayList<ContactsDepartmentInfo> mSelectedDeptItemIdList) {
        this.f72020m = mSelectedDeptItemIdList;
    }

    /* renamed from: u */
    public void m77437u(ArrayList<ContactPersonInfo> mSelectedFixedItemList) {
        this.f72012e = mSelectedFixedItemList;
    }

    /* renamed from: v */
    public void m77438v(ArrayList<ContactPersonInfo> mSelectedItemList) {
        this.f72011d = mSelectedItemList;
    }

    /* renamed from: w */
    public void m77439w(m selectorCallbacks) {
        this.f72026s = selectorCallbacks;
    }

    /* renamed from: x */
    public void m77440x(boolean showContacts) {
        this.f72018k = showContacts;
    }

    /* renamed from: z */
    public void m77442z(String fromString) {
        this.f72019l = fromString;
    }

    public C19637q0(Context context, ArrayList list_data) {
        this.f72008a = context;
        this.f72009b = list_data;
        this.f72013f = C24207u.m98746M(context);
        this.f72025r = GroupManager.m53092I(this.f72008a);
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        o oVar;
        n nVar;
        o oVar2;
        Object item = getItem(position);
        if (item instanceof ContactPersonInfo) {
            ContactPersonInfo contactPersonInfo = (ContactPersonInfo) item;
            if (!(convertView instanceof FriendItemView)) {
                convertView = LayoutInflater.from(this.f72008a).inflate(C24133R.layout.activity_myfriends_item_forsearch, (ViewGroup) null);
            }
            if (convertView instanceof FriendItemView) {
                FriendItemView friendItemView = (FriendItemView) convertView;
                friendItemView.m100269d(this.f72018k);
                if (TextUtils.isEmpty(contactPersonInfo.getDescription())) {
                    friendItemView.f93226b.setVisibility(8);
                } else {
                    friendItemView.f93232h.setText(contactPersonInfo.getDescription());
                    friendItemView.f93232h.setVisibility(0);
                    friendItemView.f93226b.setVisibility(0);
                }
                ((LinearLayout.LayoutParams) friendItemView.f93227c.getLayoutParams()).setMargins((int) C6514d.m23592a(this.f72008a, 99.0f), 0, 0, 0);
                friendItemView.m100272g(contactPersonInfo, false);
                if (this.f72017j) {
                    friendItemView.f93229e.setVisibility(0);
                    friendItemView.f93237m.setVisibility(8);
                    friendItemView.f93244t.setVisibility(8);
                    friendItemView.f93229e.setChecked(m77420d(contactPersonInfo));
                    if (m77423g(contactPersonInfo.getPuid(), 1)) {
                        friendItemView.f93229e.setChecked(true);
                        friendItemView.f93229e.setButtonDrawable(C25727R.drawable.group_member_mr_checked);
                    } else if (m77423g(contactPersonInfo.getPuid(), 0)) {
                        friendItemView.f93229e.setChecked(true);
                        friendItemView.f93229e.setButtonDrawable(C25727R.drawable.group_member_checked);
                    } else {
                        friendItemView.f93229e.setChecked(false);
                        friendItemView.f93229e.setButtonDrawable(C25727R.drawable.state_unchecked);
                    }
                } else {
                    friendItemView.f93229e.setVisibility(8);
                    friendItemView.f93237m.setVisibility(0);
                    if (!TextUtils.isEmpty(this.f72015h)) {
                        friendItemView.f93244t.setVisibility(8);
                    } else {
                        friendItemView.f93244t.setVisibility(0);
                    }
                    if (this.f72014g.equals(contactPersonInfo.getUid()) || this.f72016i == C10883e.f36859i) {
                        friendItemView.f93237m.setVisibility(8);
                        friendItemView.f93244t.setVisibility(8);
                    }
                }
                friendItemView.f93237m.setVisibility(8);
                friendItemView.f93244t.setVisibility(8);
                friendItemView.f93233i.setOnClickListener(new b());
            }
            return convertView;
        }
        if (item instanceof ContactsDepartmentInfo) {
            ContactsDepartmentInfo contactsDepartmentInfo = (ContactsDepartmentInfo) item;
            if (convertView != null && (convertView.getTag() instanceof o)) {
                oVar2 = (o) convertView.getTag();
            } else {
                convertView = LayoutInflater.from(this.f72008a).inflate(C8207R.layout.notice_department_item_forsearch, (ViewGroup) null);
                oVar2 = new o(convertView);
                convertView.setTag(oVar2);
            }
            if (oVar2 == null) {
                return convertView;
            }
            oVar2.f72057c.setText(contactsDepartmentInfo.getName());
            if (contactsDepartmentInfo.getOpen() == 2) {
                oVar2.f72056b.setImageResource(C8207R.drawable.icon_functional_department);
                oVar2.f72059e.setVisibility(0);
                oVar2.f72059e.setText(contactsDepartmentInfo.getUnit());
                oVar2.f72058d.setVisibility(8);
            } else if (contactsDepartmentInfo.getCustom() == 1) {
                oVar2.f72056b.setImageResource(C8207R.drawable.icon_search_result_team);
                oVar2.f72059e.setVisibility(8);
                if (TextUtils.equals(contactsDepartmentInfo.getCreatorid() + "", AccountManager.m97946E().m97969F().getUid())) {
                    oVar2.f72058d.setVisibility(8);
                } else {
                    oVar2.f72058d.setVisibility(8);
                }
            } else {
                oVar2.f72056b.setImageResource(C8207R.drawable.icon_search_result_dept);
                oVar2.f72059e.setVisibility(8);
                oVar2.f72058d.setVisibility(8);
            }
            if (m77422f(contactsDepartmentInfo.getId(), 1)) {
                oVar2.f72055a.setChecked(true);
                oVar2.f72055a.setButtonDrawable(C25727R.drawable.group_member_mr_checked);
            } else if (m77422f(contactsDepartmentInfo.getId(), 0)) {
                oVar2.f72055a.setChecked(true);
                oVar2.f72055a.setButtonDrawable(C25727R.drawable.group_member_checked);
            } else {
                oVar2.f72055a.setChecked(false);
                oVar2.f72055a.setButtonDrawable(C25727R.drawable.state_unchecked);
            }
            oVar2.f72055a.setOnClickListener(new c(contactsDepartmentInfo));
            return convertView;
        }
        if (item instanceof Group) {
            Group group = (Group) item;
            if (convertView != null && (convertView.getTag() instanceof n)) {
                nVar = (n) convertView.getTag();
            } else {
                convertView = LayoutInflater.from(this.f72008a).inflate(C8207R.layout.notice_group_item_forsearch, (ViewGroup) null);
                nVar = new n(convertView);
                convertView.setTag(nVar);
            }
            if (nVar == null) {
                return convertView;
            }
            m77421e(nVar);
            if (group.getIsFolder() == 1) {
                m77427k(nVar, group);
            } else {
                m77429m(nVar, group);
            }
            if (group.getIsCreater() == 1) {
                nVar.f72052f.setVisibility(0);
            } else {
                nVar.f72052f.setVisibility(8);
            }
            if (group.getTop() == 0) {
                nVar.f72053g.setVisibility(8);
                return convertView;
            }
            nVar.f72053g.setText(this.f72008a.getString(C8207R.string.grouplist_Top));
            nVar.f72053g.setVisibility(0);
            return convertView;
        }
        if (item instanceof MultipleUnitsInfo) {
            MultipleUnitsInfo multipleUnitsInfo = (MultipleUnitsInfo) item;
            if (convertView != null && (convertView.getTag() instanceof o)) {
                oVar = (o) convertView.getTag();
            } else {
                convertView = LayoutInflater.from(this.f72008a).inflate(C8207R.layout.notice_department_item_forsearch, (ViewGroup) null);
                oVar = new o(convertView);
                convertView.setTag(oVar);
            }
            if (oVar == null) {
                return convertView;
            }
            oVar.f72057c.setText(multipleUnitsInfo.getName());
            oVar.f72056b.setImageResource(C8207R.drawable.icon_search_result_unit);
            oVar.f72059e.setVisibility(8);
            oVar.f72058d.setVisibility(8);
            if (m77424h(multipleUnitsInfo.getFid(), 1)) {
                oVar.f72055a.setChecked(true);
                oVar.f72055a.setButtonDrawable(C25727R.drawable.group_member_mr_checked);
                return convertView;
            }
            if (m77424h(multipleUnitsInfo.getFid(), 0)) {
                oVar.f72055a.setChecked(true);
                oVar.f72055a.setButtonDrawable(C25727R.drawable.group_member_checked);
                return convertView;
            }
            oVar.f72055a.setChecked(false);
            oVar.f72055a.setButtonDrawable(C25727R.drawable.state_unchecked);
        }
        return convertView;
    }

    /* renamed from: i */
    public final void m77425i(ImageView ivAvatar, String avatarUrl, int placeholder) {
        C26119y.m106942q(ivAvatar.getContext(), ImageUrlBuilder.m98169l(avatarUrl).m98180k(120).m98171b(), ivAvatar, placeholder);
    }
}
