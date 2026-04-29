package com.chaoxing.mobile.conferencesw;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.conferencesw.bean.MeetRole;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.manager.C24197p;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class OnlineCourseMember4ChooseAdapter extends RecyclerView.Adapter<ViewOnClickListenerC11186c> {

    /* renamed from: a */
    public Context f37849a;

    /* renamed from: d */
    public String f37852d;

    /* renamed from: e */
    public Comparator<UserStatusData> f37853e;

    /* renamed from: f */
    public InterfaceC11185b f37854f;

    /* renamed from: g */
    public InterfaceC11184a f37855g;

    /* renamed from: h */
    public boolean f37856h;

    /* renamed from: i */
    public List<UserStatusData> f37857i;

    /* renamed from: b */
    public List<UserStatusData> f37850b = Collections.synchronizedList(new ArrayList());

    /* renamed from: c */
    public Boolean f37851c = Boolean.FALSE;

    /* renamed from: j */
    public String f37858j = OnlineCourseMember4ChooseAdapter.class.getSimpleName();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.OnlineCourseMember4ChooseAdapter$a */
    public interface InterfaceC11184a {
        /* renamed from: v6 */
        void mo41570v6(UserStatusData statusData);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.OnlineCourseMember4ChooseAdapter$b */
    public interface InterfaceC11185b {
        /* renamed from: s1 */
        void mo41569s1(boolean isTrue);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.OnlineCourseMember4ChooseAdapter$c */
    public class ViewOnClickListenerC11186c extends RecyclerView.ViewHolder implements View.OnClickListener {

        /* renamed from: a */
        public TextView f37859a;

        /* renamed from: b */
        public TextView f37860b;

        /* renamed from: c */
        public View f37861c;

        /* renamed from: d */
        public RoundedImageView f37862d;

        /* renamed from: e */
        public RelativeLayout f37863e;

        /* renamed from: f */
        public CheckBox f37864f;

        /* renamed from: g */
        public LiveData<ContactPersonInfo> f37865g;

        /* renamed from: h */
        public UserStatusData f37866h;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.OnlineCourseMember4ChooseAdapter$c$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ OnlineCourseMember4ChooseAdapter f37868a;

            public a(final OnlineCourseMember4ChooseAdapter val$this$0) {
                this.f37868a = val$this$0;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                if (OnlineCourseMember4ChooseAdapter.this.f37855g != null) {
                    OnlineCourseMember4ChooseAdapter.this.f37855g.mo41570v6(ViewOnClickListenerC11186c.this.f37866h);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.OnlineCourseMember4ChooseAdapter$c$b */
        public class b implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ OnlineCourseMember4ChooseAdapter f37870a;

            public b(final OnlineCourseMember4ChooseAdapter val$this$0) {
                this.f37870a = val$this$0;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                String str = ViewOnClickListenerC11186c.this.f37866h.mUid + "";
                if (!TextUtils.isEmpty(str)) {
                    v11.getContext().startActivity(C24702w.m101054a(v11.getContext(), str));
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.OnlineCourseMember4ChooseAdapter$c$c */
        public class c implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ OnlineCourseMember4ChooseAdapter f37872a;

            public c(final OnlineCourseMember4ChooseAdapter val$this$0) {
                this.f37872a = val$this$0;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                String str = ViewOnClickListenerC11186c.this.f37866h.mUid + "";
                if (!TextUtils.isEmpty(str)) {
                    v11.getContext().startActivity(C24702w.m101054a(v11.getContext(), str));
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.conferencesw.OnlineCourseMember4ChooseAdapter$c$d */
        public class d implements Observer<ContactPersonInfo> {
            public d() {
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(@Nullable ContactPersonInfo personInfo) {
                C6335d.m22919d().mo22905d(OnlineCourseMember4ChooseAdapter.this.f37858j, "-----loadPersonInfo()----onChanged-----");
                if (personInfo != null) {
                    if (!TextUtils.equals(personInfo.getPuid(), ViewOnClickListenerC11186c.this.f37866h.getPuid())) {
                        return;
                    }
                    C26119y.m106942q(OnlineCourseMember4ChooseAdapter.this.f37849a, personInfo.getPic(), ViewOnClickListenerC11186c.this.f37862d, C25727R.drawable.icon_user_head_portrait);
                    if (ViewOnClickListenerC11186c.this.f37866h.getLessonMember() != null) {
                        ViewOnClickListenerC11186c.this.f37866h.getLessonMember().setUsername(personInfo.getName());
                    } else {
                        ViewOnClickListenerC11186c.this.f37866h.setLessonMember(C11350s1.m43545A().m43612u(personInfo));
                    }
                    ViewOnClickListenerC11186c.this.f37859a.setText(personInfo.getShowName());
                }
                ViewOnClickListenerC11186c.this.f37865g.removeObserver(this);
            }
        }

        public ViewOnClickListenerC11186c(View view) {
            super(view);
            this.f37859a = (TextView) this.itemView.findViewById(C8207R.id.tv_name);
            this.f37860b = (TextView) this.itemView.findViewById(C8207R.id.tv_role);
            this.f37861c = this.itemView.findViewById(C8207R.id.rl_avatar);
            this.f37862d = (RoundedImageView) this.itemView.findViewById(C8207R.id.iv_avatar);
            this.f37863e = (RelativeLayout) this.itemView.findViewById(C8207R.id.rlCheckContainer);
            this.f37864f = (CheckBox) this.itemView.findViewById(C8207R.id.cb_selected);
            this.f37863e.setOnClickListener(new a(OnlineCourseMember4ChooseAdapter.this));
            this.f37861c.setOnClickListener(new b(OnlineCourseMember4ChooseAdapter.this));
            this.f37859a.setOnClickListener(new c(OnlineCourseMember4ChooseAdapter.this));
        }

        /* renamed from: k */
        public final void m42818k() {
            C6335d.m22919d().mo22909i(OnlineCourseMember4ChooseAdapter.this.f37858j, "-----appendIcon()----");
            if (this.f37866h.getRole() != MeetRole.SPECTATOR && this.f37866h.getRole() != MeetRole.ASS_SPECTATOR) {
                this.f37859a.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                this.f37859a.setCompoundDrawablePadding(0);
            } else {
                this.f37859a.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.icon_lesson_audit, 0);
                this.f37859a.setCompoundDrawablePadding(10);
            }
        }

        /* renamed from: l */
        public final void m42819l() {
            C6335d.m22919d().mo22905d(OnlineCourseMember4ChooseAdapter.this.f37858j, "-----loadPersonInfo()----");
            String str = this.f37866h.mUid + "";
            if (this.f37866h.getLessonMember() != null) {
                this.f37859a.setText(this.f37866h.getLessonMember().getUsername());
                C26119y.m106942q(OnlineCourseMember4ChooseAdapter.this.f37849a, this.f37866h.getLessonMember().getPic(), this.f37862d, C25727R.drawable.icon_user_head_portrait);
            } else {
                this.f37859a.setText(str);
                this.f37862d.setImageResource(C25727R.drawable.icon_user_head_portrait);
            }
            m42818k();
            LiveData<ContactPersonInfo> liveData = this.f37865g;
            if (liveData != null) {
                liveData.removeObservers((LifecycleOwner) OnlineCourseMember4ChooseAdapter.this.f37849a);
            }
            LiveData<ContactPersonInfo> liveDataM98589n = C24197p.m98584k(OnlineCourseMember4ChooseAdapter.this.f37849a).m98589n(str);
            this.f37865g = liveDataM98589n;
            liveDataM98589n.observe((LifecycleOwner) OnlineCourseMember4ChooseAdapter.this.f37849a, new d());
        }

        /* renamed from: m */
        public final void m42820m(UserStatusData userStatusData) {
            boolean z11;
            C6335d.m22919d().mo22905d(OnlineCourseMember4ChooseAdapter.this.f37858j, "-----setRole----");
            if (userStatusData.getUid() == C11350s1.m43545A().f38513i) {
                z11 = true;
            } else {
                z11 = false;
            }
            MeetRole role = userStatusData.getRole();
            this.f37860b.setVisibility(8);
            StringBuilder sb2 = new StringBuilder();
            if (z11) {
                this.f37860b.setVisibility(0);
                sb2.append(OnlineCourseMember4ChooseAdapter.this.f37849a.getResources().getString(C8207R.string.course_online_course_me));
                if (C11350s1.m43557a0(role)) {
                    sb2.append(",");
                }
            }
            if (C11350s1.m43563i0(role)) {
                sb2.append(OnlineCourseMember4ChooseAdapter.this.f37849a.getResources().getString(C8207R.string.course_online_teacher));
                this.f37860b.setVisibility(0);
            } else if (role == MeetRole.ASSISTANT || role == MeetRole.ASS_SPECTATOR) {
                sb2.append(OnlineCourseMember4ChooseAdapter.this.f37849a.getResources().getString(C8207R.string.course_online_assistant));
                this.f37860b.setVisibility(0);
            }
            if (userStatusData.containStatus(8)) {
                if (!TextUtils.isEmpty(sb2)) {
                    sb2.append(" ");
                }
                sb2.append(OnlineCourseMember4ChooseAdapter.this.f37849a.getResources().getString(C8207R.string.course_online_calling));
                this.f37860b.setVisibility(0);
            } else if (TextUtils.isEmpty(sb2)) {
                this.f37860b.setVisibility(8);
            }
            this.f37860b.setText(sb2.toString());
        }

        /* renamed from: n */
        public void m42821n(UserStatusData userStatusData) {
            C6335d.m22919d().mo22909i(OnlineCourseMember4ChooseAdapter.this.f37858j, "-----setUserStatusData----");
            this.f37866h = userStatusData;
            m42819l();
            m42820m(userStatusData);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: C */
    private boolean m42801C() {
        if (this.f37853e == null) {
            this.f37853e = new Comparator() { // from class: com.chaoxing.mobile.conferencesw.d1
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return OnlineCourseMember4ChooseAdapter.m42802n((UserStatusData) obj, (UserStatusData) obj2);
                }
            };
        }
        int i11 = 0;
        while (true) {
            int i12 = i11 + 1;
            if (i11 >= 5) {
                return false;
            }
            try {
                Collections.sort(this.f37850b, this.f37853e);
                return true;
            } catch (Exception e11) {
                e11.printStackTrace();
                i11 = i12;
            }
        }
    }

    /* renamed from: B */
    public void m42807B(List<UserStatusData> selectUsers) {
        this.f37857i = selectUsers;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<UserStatusData> list = this.f37850b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: r */
    public void m42808r(String kw2, List<UserStatusData> mStatusDatas) {
        if (mStatusDatas == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(mStatusDatas);
        if (!arrayList2.isEmpty()) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                UserStatusData userStatusData = (UserStatusData) it.next();
                if (userStatusData.getLessonMember() != null) {
                    String username = userStatusData.getLessonMember().getUsername();
                    if (!TextUtils.isEmpty(kw2) && username.contains(kw2)) {
                        arrayList.add(userStatusData);
                    }
                }
            }
        }
        if (TextUtils.isEmpty(kw2) || !arrayList.isEmpty()) {
            InterfaceC11185b interfaceC11185b = this.f37854f;
            if (interfaceC11185b != null) {
                interfaceC11185b.mo41569s1(false);
            }
        } else {
            InterfaceC11185b interfaceC11185b2 = this.f37854f;
            if (interfaceC11185b2 != null) {
                interfaceC11185b2.mo41569s1(true);
            }
        }
        this.f37850b.clear();
        this.f37850b.addAll(arrayList);
        m42801C();
        notifyDataSetChanged();
    }

    /* renamed from: s */
    public UserStatusData m42809s(int position) {
        List<UserStatusData> list = this.f37850b;
        if (list == null) {
            return null;
        }
        return list.get(position);
    }

    /* renamed from: t */
    public List<UserStatusData> m42810t() {
        return this.f37850b;
    }

    /* renamed from: u */
    public void m42811u(@NonNull ViewOnClickListenerC11186c holder, int position) {
        UserStatusData userStatusData = this.f37850b.get(position);
        holder.m42821n(userStatusData);
        if (this.f37856h) {
            holder.f37863e.setVisibility(0);
        } else {
            holder.f37863e.setVisibility(8);
        }
        List<UserStatusData> list = this.f37857i;
        if (list == null || !list.contains(userStatusData)) {
            holder.f37864f.setChecked(false);
        } else {
            holder.f37864f.setChecked(true);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public ViewOnClickListenerC11186c onCreateViewHolder(ViewGroup parent, int viewType) {
        return new ViewOnClickListenerC11186c(LayoutInflater.from(this.f37849a).inflate(C8207R.layout.fragment_choose_lesson_member_item, (ViewGroup) null));
    }

    /* renamed from: w */
    public void m42813w(boolean choiceModel) {
        this.f37856h = choiceModel;
    }

    /* renamed from: x */
    public void m42814x(String kw2) {
        this.f37852d = kw2;
        if (this.f37851c.booleanValue()) {
            m42808r(kw2, C11350s1.m43545A().m43573L());
        }
    }

    /* renamed from: y */
    public void m42815y(InterfaceC11184a onMemberCheckListener) {
        this.f37855g = onMemberCheckListener;
    }

    /* renamed from: z */
    public void m42816z(InterfaceC11185b onSearchListener) {
        this.f37854f = onSearchListener;
    }

    public OnlineCourseMember4ChooseAdapter(Context context) {
        this.f37849a = context;
        this.f37850b.addAll(C11350s1.m43545A().m43573L());
        m42801C();
    }

    /* renamed from: n */
    public static /* synthetic */ int m42802n(UserStatusData userStatusData, UserStatusData userStatusData2) {
        if (userStatusData.getUid() != C11350s1.m43545A().f38513i) {
            if (userStatusData2.getUid() != C11350s1.m43545A().f38513i) {
                boolean zContainStatus = userStatusData.containStatus(1);
                if ((!zContainStatus) != (!userStatusData2.containStatus(1))) {
                    if (!zContainStatus) {
                        return -1;
                    }
                } else if (!zContainStatus) {
                    if (userStatusData2.getRole() != userStatusData.getRole()) {
                        return Integer.compare(userStatusData.getRole().value, userStatusData2.getRole().value);
                    }
                    boolean zContainStatus2 = userStatusData.containStatus(4);
                    if (zContainStatus2 != userStatusData2.containStatus(4)) {
                        if (zContainStatus2) {
                            return -1;
                        }
                    } else {
                        boolean zContainStatus3 = userStatusData.containStatus(2);
                        if ((!zContainStatus3) != (!userStatusData2.containStatus(2))) {
                            if (!zContainStatus3) {
                                return -1;
                            }
                        } else {
                            long statusChangeTime = userStatusData.getStatusChangeTime(2, false);
                            long statusChangeTime2 = userStatusData2.getStatusChangeTime(2, false);
                            if (statusChangeTime != statusChangeTime2) {
                                return Long.compare(statusChangeTime, statusChangeTime2);
                            }
                            long statusChangeTime3 = userStatusData.getStatusChangeTime(1, false);
                            long statusChangeTime4 = userStatusData2.getStatusChangeTime(1, false);
                            if (statusChangeTime3 != statusChangeTime4) {
                                return Long.compare(statusChangeTime3, statusChangeTime4);
                            }
                            return Long.compare(userStatusData.getJoinTime(), userStatusData2.getJoinTime());
                        }
                    }
                } else {
                    if (userStatusData2.getRole() != userStatusData.getRole()) {
                        return Integer.compare(userStatusData.getRole().value, userStatusData2.getRole().value);
                    }
                    boolean zContainStatus4 = userStatusData.containStatus(4);
                    if (zContainStatus4 != userStatusData2.containStatus(4)) {
                        if (zContainStatus4) {
                            return -1;
                        }
                    } else {
                        boolean zContainStatus5 = userStatusData.containStatus(2);
                        if ((!zContainStatus5) != (!userStatusData2.containStatus(2))) {
                            if (!zContainStatus5) {
                                return -1;
                            }
                        } else {
                            if (!zContainStatus5) {
                                return Long.compare(userStatusData.getStatusChangeTime(2, false), userStatusData2.getStatusChangeTime(2, false));
                            }
                            return Long.compare(userStatusData.getJoinTime(), userStatusData2.getJoinTime());
                        }
                    }
                }
            }
            return 1;
        }
        return -1;
    }

    /* renamed from: A */
    public void m42806A(Boolean searchMode) {
        C6335d.m22919d().mo22909i(this.f37858j, "-----setSearchMode----");
        this.f37851c = searchMode;
        if (searchMode.booleanValue()) {
            this.f37850b.clear();
            notifyDataSetChanged();
        } else {
            this.f37850b.addAll(C11350s1.m43545A().m43573L());
            m42801C();
            notifyDataSetChanged();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        m42811u((ViewOnClickListenerC11186c) holder, position);
    }
}
