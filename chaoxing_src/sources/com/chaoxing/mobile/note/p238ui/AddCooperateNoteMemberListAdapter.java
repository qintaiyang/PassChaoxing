package com.chaoxing.mobile.note.p238ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.note.bean.CooperateNoteMember;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.manager.C24197p;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AddCooperateNoteMemberListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f62396a;

    /* renamed from: c */
    public boolean f62398c;

    /* renamed from: f */
    public String f62401f;

    /* renamed from: d */
    public boolean f62399d = false;

    /* renamed from: e */
    public int f62400e = 0;

    /* renamed from: b */
    public List<CooperateNoteMember> f62397b = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ItemType {
        CONTACTPERSON
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AddCooperateNoteMemberListAdapter$a */
    public class C17399a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f62402a;

        /* renamed from: b */
        public CircleImageView f62403b;

        /* renamed from: c */
        public ImageView f62404c;

        /* renamed from: d */
        public TextView f62405d;

        /* renamed from: e */
        public CooperateNoteMember f62406e;

        /* renamed from: f */
        public RelativeLayout f62407f;

        /* renamed from: g */
        public LiveData<ContactPersonInfo> f62408g;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.ui.AddCooperateNoteMemberListAdapter$a$a */
        public class a implements Observer<ContactPersonInfo> {
            public a() {
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(@Nullable ContactPersonInfo personInfo) {
                if (personInfo != null && C17399a.this.f62406e != null) {
                    if (!TextUtils.equals(personInfo.getPuid(), C17399a.this.f62406e.getPuid())) {
                        return;
                    }
                    C17399a.this.f62406e.setName(personInfo.getName());
                    C17399a.this.f62406e.setPic(personInfo.getPic());
                    C17399a.this.f62402a.setText(personInfo.getName());
                    C26119y.m106942q(AddCooperateNoteMemberListAdapter.this.f62396a, personInfo.getPic(), C17399a.this.f62403b, C25727R.drawable.icon_user_head_portrait);
                }
                C17399a.this.f62408g.removeObserver(this);
            }
        }

        public C17399a(View itemView) {
            super(itemView);
            this.f62402a = (TextView) itemView.findViewById(C8207R.id.tvName);
            this.f62403b = (CircleImageView) itemView.findViewById(C8207R.id.ivAvatar);
            this.f62405d = (TextView) itemView.findViewById(C8207R.id.tvRole);
            this.f62404c = (ImageView) itemView.findViewById(C8207R.id.ivAdd);
            this.f62407f = (RelativeLayout) itemView.findViewById(C8207R.id.rl_cover);
        }

        /* renamed from: l */
        private void m67790l() {
            LiveData<ContactPersonInfo> liveData = this.f62408g;
            if (liveData != null) {
                liveData.removeObservers((LifecycleOwner) AddCooperateNoteMemberListAdapter.this.f62396a);
            }
            if (this.f62406e == null) {
                return;
            }
            LiveData<ContactPersonInfo> liveDataM98589n = C24197p.m98584k(AddCooperateNoteMemberListAdapter.this.f62396a).m98589n(this.f62406e.getPuid());
            this.f62408g = liveDataM98589n;
            liveDataM98589n.observe((LifecycleOwner) AddCooperateNoteMemberListAdapter.this.f62396a, new a());
        }

        /* renamed from: m */
        public void m67791m(CooperateNoteMember personInfo) {
            this.f62406e = personInfo;
            if (personInfo == null || personInfo.getType() != 0) {
                this.f62404c.setVisibility(0);
                this.f62403b.setVisibility(8);
                this.f62402a.setText(C8207R.string.add_group_merber);
                this.f62407f.setBackgroundResource(C8207R.drawable.bg_f5f6f8_circle_4);
                return;
            }
            if (TextUtils.isEmpty(personInfo.getName())) {
                this.f62402a.setText(personInfo.getPuid());
                m67790l();
            } else {
                this.f62402a.setText(personInfo.getName());
            }
            if (TextUtils.equals(personInfo.getPuid(), AddCooperateNoteMemberListAdapter.this.f62401f)) {
                this.f62405d.setVisibility(0);
            } else {
                this.f62405d.setVisibility(8);
            }
            this.f62404c.setVisibility(8);
            this.f62403b.setVisibility(0);
            this.f62407f.setBackgroundResource(0);
            C26119y.m106942q(AddCooperateNoteMemberListAdapter.this.f62396a, personInfo.getPic(), this.f62403b, C25727R.drawable.icon_user_head_portrait);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f62397b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return ItemType.CONTACTPERSON.ordinal();
    }

    /* renamed from: o */
    public CooperateNoteMember m67783o(int position) {
        if (position < 0 || position >= this.f62397b.size()) {
            return null;
        }
        return this.f62397b.get(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C17399a(LayoutInflater.from(this.f62396a).inflate(C8207R.layout.item_note_add_cooperate_member_list, (ViewGroup) null));
    }

    /* renamed from: p */
    public void m67784p(boolean choiceModel) {
        this.f62398c = choiceModel;
    }

    /* renamed from: q */
    public void m67785q(String createPuid) {
        this.f62401f = createPuid;
    }

    /* renamed from: r */
    public void m67786r(List<CooperateNoteMember> objList) {
        this.f62397b = objList;
    }

    /* renamed from: s */
    public void m67787s(boolean searchMode) {
        this.f62399d = searchMode;
    }

    public AddCooperateNoteMemberListAdapter(Context context) {
        this.f62396a = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        C17399a c17399a = (C17399a) holder;
        c17399a.m67791m(this.f62397b.get(position));
        if (position >= 5) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) c17399a.f62407f.getLayoutParams();
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = (int) C6514d.m23592a(this.f62396a, 10.0f);
                return;
            }
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) c17399a.f62407f.getLayoutParams();
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.topMargin = 0;
        }
    }
}
