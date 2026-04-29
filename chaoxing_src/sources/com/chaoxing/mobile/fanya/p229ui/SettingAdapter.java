package com.chaoxing.mobile.fanya.p229ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.AuthoritySetting;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SettingAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public List<AuthoritySetting> f44584a;

    /* renamed from: b */
    public Context f44585b;

    /* renamed from: c */
    public InterfaceC12982b f44586c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.SettingAdapter$a */
    public class C12981a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ AuthoritySetting f44587a;

        public C12981a(final AuthoritySetting val$setting) {
            this.f44587a = val$setting;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (SettingAdapter.this.f44586c != null) {
                SettingAdapter.this.f44586c.mo49241a(isChecked, this.f44587a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.SettingAdapter$b */
    public interface InterfaceC12982b {
        /* renamed from: a */
        void mo49241a(boolean check, AuthoritySetting setting);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.SettingAdapter$c */
    public class C12983c extends RecyclerView.Adapter {

        /* renamed from: a */
        public List<AuthoritySetting> f44589a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.fanya.ui.SettingAdapter$c$a */
        public class a implements CompoundButton.OnCheckedChangeListener {

            /* renamed from: a */
            public final /* synthetic */ AuthoritySetting f44591a;

            public a(final AuthoritySetting val$setting) {
                this.f44591a = val$setting;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (SettingAdapter.this.f44586c != null) {
                    SettingAdapter.this.f44586c.mo49241a(isChecked, this.f44591a);
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.fanya.ui.SettingAdapter$c$b */
        public class b extends RecyclerView.ViewHolder {

            /* renamed from: a */
            public TextView f44593a;

            /* renamed from: b */
            public SwitchButton f44594b;

            public b(View view) {
                super(view);
                this.f44593a = (TextView) view.findViewById(C8207R.id.tv_authority);
                this.f44594b = (SwitchButton) view.findViewById(C8207R.id.switch_button);
            }
        }

        public C12983c(List<AuthoritySetting> subList) {
            this.f44589a = subList;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f44589a.size();
        }

        /* renamed from: n */
        public final void m50149n(b holder, AuthoritySetting setting) {
            holder.f44594b.setOnCheckedChangeListener(null);
            holder.f44593a.setText(setting.getTitle());
            if (setting.getAllowChange() != 1) {
                holder.f44594b.setEnabled(false);
                return;
            }
            holder.f44594b.setEnabled(true);
            if (setting.getOpenState() == 1) {
                holder.f44594b.setCheckedImmediatelyNoEvent(true);
            } else {
                holder.f44594b.setCheckedImmediatelyNoEvent(false);
            }
            holder.f44594b.setOnCheckedChangeListener(new a(setting));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
            NBSActionInstrumentation.setRowTagForList(holder, position);
            if (holder instanceof b) {
                m50149n((b) holder, this.f44589a.get(position));
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            return new b(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.sub_setting_item, parent, false));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.SettingAdapter$d */
    public class C12984d extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f44596a;

        /* renamed from: b */
        public SwitchButton f44597b;

        /* renamed from: c */
        public RecyclerView f44598c;

        /* renamed from: d */
        public View f44599d;

        /* renamed from: e */
        public View f44600e;

        /* renamed from: f */
        public View f44601f;

        /* renamed from: g */
        public View f44602g;

        public C12984d(View view) {
            super(view);
            this.f44596a = (TextView) view.findViewById(C8207R.id.tv_authority);
            this.f44597b = (SwitchButton) view.findViewById(C8207R.id.switch_button);
            this.f44598c = (RecyclerView) view.findViewById(C8207R.id.subList);
            this.f44599d = view.findViewById(C8207R.id.top_divider);
            this.f44600e = view.findViewById(C8207R.id.divider1);
            this.f44601f = view.findViewById(C8207R.id.divider2);
            this.f44602g = view.findViewById(C8207R.id.divider3);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f44584a.size();
    }

    /* renamed from: o */
    public void m50145o(InterfaceC12982b onOptionListener) {
        this.f44586c = onOptionListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new C12984d(LayoutInflater.from(this.f44585b).inflate(C8207R.layout.authority_setting_item, parent, false));
    }

    /* renamed from: p */
    public final void m50146p(C12984d holder, final AuthoritySetting setting, int position) {
        holder.f44597b.setOnCheckedChangeListener(null);
        holder.f44596a.setText(setting.getTitle());
        if (setting.getAllowChange() == 1) {
            holder.f44597b.setEnabled(true);
            if (setting.getOpenState() == 1) {
                holder.f44597b.setCheckedImmediatelyNoEvent(true);
            } else {
                holder.f44597b.setCheckedImmediatelyNoEvent(false);
            }
            holder.f44597b.setOnCheckedChangeListener(new C12981a(setting));
        } else {
            holder.f44597b.setEnabled(false);
        }
        if (setting.getOpenState() == 1 && C33960f.m137141q(setting.getSubSet())) {
            holder.f44598c.setVisibility(0);
            holder.f44601f.setVisibility(0);
            m50147q(holder, setting);
        } else {
            holder.f44598c.setVisibility(8);
            holder.f44601f.setVisibility(8);
        }
        m50148r(holder, position, setting);
    }

    /* renamed from: q */
    public final void m50147q(C12984d holder, AuthoritySetting setting) {
        holder.f44598c.setLayoutManager(new LinearLayoutManager(this.f44585b));
        holder.f44598c.setAdapter(new C12983c(setting.getSubSet()));
    }

    /* renamed from: r */
    public final void m50148r(C12984d holder, int position, AuthoritySetting setting) {
        boolean z11;
        boolean z12;
        AuthoritySetting authoritySetting;
        AuthoritySetting authoritySetting2;
        int i11 = position - 1;
        boolean z13 = i11 >= 0 && i11 < this.f44584a.size() && (authoritySetting2 = this.f44584a.get(i11)) != null && authoritySetting2.getGroupid() < setting.getGroupid();
        int i12 = position + 1;
        if (i12 >= this.f44584a.size() || (authoritySetting = this.f44584a.get(i12)) == null || authoritySetting.getGroupid() <= setting.getGroupid()) {
            z11 = false;
            z12 = false;
        } else {
            z11 = true;
            z12 = true;
        }
        if (z11) {
            holder.f44600e.setVisibility(0);
        } else {
            holder.f44600e.setVisibility(8);
        }
        if (z12) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) holder.f44602g.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new LinearLayout.LayoutParams(-1, -2);
            }
            if (setting.getOpenState() == 1) {
                layoutParams.height = (int) C6514d.m23592a(this.f44585b, 15.0f);
            } else {
                layoutParams.height = (int) C6514d.m23592a(this.f44585b, 25.0f);
            }
            holder.f44602g.setLayoutParams(layoutParams);
            holder.f44602g.setVisibility(0);
        } else {
            holder.f44602g.setVisibility(8);
        }
        if (z13) {
            holder.f44599d.setVisibility(0);
        } else {
            holder.f44599d.setVisibility(8);
        }
    }

    public SettingAdapter(Context context, List<AuthoritySetting> list) {
        this.f44585b = context;
        this.f44584a = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof C12984d) {
            m50146p((C12984d) holder, this.f44584a.get(position), position);
        }
    }
}
