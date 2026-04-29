package com.chaoxing.mobile.note.p238ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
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
public class CooperateNoteMemberListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f62834a;

    /* renamed from: c */
    public boolean f62836c;

    /* renamed from: f */
    public String f62839f;

    /* renamed from: d */
    public boolean f62837d = false;

    /* renamed from: e */
    public int f62838e = 0;

    /* renamed from: b */
    public List<CooperateNoteMember> f62835b = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ItemType {
        CONTACTPERSON
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CooperateNoteMemberListAdapter$a */
    public class C17489a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f62840a;

        /* renamed from: b */
        public CircleImageView f62841b;

        /* renamed from: c */
        public TextView f62842c;

        /* renamed from: d */
        public CooperateNoteMember f62843d;

        /* renamed from: e */
        public LiveData<ContactPersonInfo> f62844e;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.ui.CooperateNoteMemberListAdapter$a$a */
        public class a implements Observer<ContactPersonInfo> {
            public a() {
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(@Nullable ContactPersonInfo personInfo) {
                if (personInfo != null && C17489a.this.f62843d != null) {
                    if (!TextUtils.equals(personInfo.getPuid(), C17489a.this.f62843d.getPuid())) {
                        return;
                    }
                    C17489a.this.f62843d.setName(personInfo.getName());
                    C17489a.this.f62843d.setPic(personInfo.getPic());
                    C17489a.this.f62840a.setText(personInfo.getName());
                    C26119y.m106942q(CooperateNoteMemberListAdapter.this.f62834a, personInfo.getPic(), C17489a.this.f62841b, C25727R.drawable.icon_user_head_portrait);
                }
                C17489a.this.f62844e.removeObserver(this);
            }
        }

        public C17489a(View itemView) {
            super(itemView);
            this.f62840a = (TextView) itemView.findViewById(C8207R.id.tvName);
            this.f62841b = (CircleImageView) itemView.findViewById(C8207R.id.ivAvatar);
            this.f62842c = (TextView) itemView.findViewById(C8207R.id.tvRole);
        }

        /* renamed from: k */
        private void m68196k() {
            LiveData<ContactPersonInfo> liveData = this.f62844e;
            if (liveData != null) {
                liveData.removeObservers((LifecycleOwner) CooperateNoteMemberListAdapter.this.f62834a);
            }
            if (this.f62843d == null) {
                return;
            }
            LiveData<ContactPersonInfo> liveDataM98589n = C24197p.m98584k(CooperateNoteMemberListAdapter.this.f62834a).m98589n(this.f62843d.getPuid());
            this.f62844e = liveDataM98589n;
            liveDataM98589n.observe((LifecycleOwner) CooperateNoteMemberListAdapter.this.f62834a, new a());
        }

        /* renamed from: l */
        public void m68197l(CooperateNoteMember personInfo) {
            this.f62843d = personInfo;
            if (personInfo != null) {
                if (TextUtils.isEmpty(personInfo.getName())) {
                    this.f62840a.setText(personInfo.getPuid());
                    m68196k();
                } else {
                    this.f62840a.setText(personInfo.getName());
                }
                if (TextUtils.equals(personInfo.getPuid(), CooperateNoteMemberListAdapter.this.f62839f)) {
                    this.f62842c.setVisibility(0);
                } else {
                    this.f62842c.setVisibility(8);
                }
                C26119y.m106942q(CooperateNoteMemberListAdapter.this.f62834a, personInfo.getPic(), this.f62841b, C25727R.drawable.icon_user_head_portrait);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f62835b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return ItemType.CONTACTPERSON.ordinal();
    }

    /* renamed from: o */
    public CooperateNoteMember m68190o(int position) {
        if (position < 0 || position >= this.f62835b.size()) {
            return null;
        }
        return this.f62835b.get(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C17489a(LayoutInflater.from(this.f62834a).inflate(C8207R.layout.item_note_cooperate_member_list_item, (ViewGroup) null));
    }

    /* renamed from: p */
    public void m68191p(boolean choiceModel) {
        this.f62836c = choiceModel;
    }

    /* renamed from: q */
    public void m68192q(String createPuid) {
        this.f62839f = createPuid;
    }

    /* renamed from: r */
    public void m68193r(List<CooperateNoteMember> objList) {
        this.f62835b = objList;
    }

    /* renamed from: s */
    public void m68194s(boolean searchMode) {
        this.f62837d = searchMode;
    }

    public CooperateNoteMemberListAdapter(Context context) {
        this.f62834a = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        ((C17489a) holder).m68197l(this.f62835b.get(position));
    }
}
