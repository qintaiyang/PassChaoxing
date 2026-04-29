package com.chaoxing.mobile.clouddisk.p219ui;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.C0264s;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.bean.AuthSetting;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import p883qf.C39281b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AuthorityListAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* renamed from: a */
    public Context f35234a;

    /* renamed from: b */
    public List<AuthSetting> f35235b = new ArrayList();

    /* renamed from: c */
    public InterfaceC10416c f35236c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f35237a;

        /* renamed from: b */
        public TextView f35238b;

        /* renamed from: c */
        public ImageView f35239c;

        /* renamed from: d */
        public SwitchButton f35240d;

        /* renamed from: e */
        public View f35241e;

        /* renamed from: f */
        public LinearLayout f35242f;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            this.f35237a = (TextView) itemView.findViewById(C8207R.id.tvTitle);
            this.f35240d = (SwitchButton) itemView.findViewById(C8207R.id.switch_button);
            this.f35241e = itemView.findViewById(C8207R.id.ll_divider_line);
            this.f35242f = (LinearLayout) itemView.findViewById(C8207R.id.ll_select_button);
            this.f35238b = (TextView) itemView.findViewById(C8207R.id.tv_option);
            this.f35239c = (ImageView) itemView.findViewById(C8207R.id.iv_arrow);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.AuthorityListAdapter$a */
    public class ViewOnClickListenerC10414a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ AuthSetting f35244a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.clouddisk.ui.AuthorityListAdapter$a$a */
        public class a implements C39281b.e {
            public a() {
            }

            @Override // p883qf.C39281b.e
            /* renamed from: a */
            public void mo39804a(int authorStatus, String item2) {
                if (AuthorityListAdapter.this.f35236c != null) {
                    AuthorityListAdapter.this.f35236c.mo39805a(authorStatus, ViewOnClickListenerC10414a.this.f35244a);
                    ViewOnClickListenerC10414a.this.f35244a.setAuthorStatus(authorStatus);
                }
            }

            @Override // p883qf.C39281b.e
            public void onDismiss() {
            }
        }

        public ViewOnClickListenerC10414a(final AuthSetting val$item) {
            this.f35244a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C39281b c39281b = new C39281b(AuthorityListAdapter.this.f35234a);
            c39281b.m159860e(new a());
            c39281b.m159861f();
            c39281b.m159859d(this.f35244a.getAuthorStatus());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.AuthorityListAdapter$b */
    public class C10415b implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ AuthSetting f35247a;

        public C10415b(final AuthSetting val$item) {
            this.f35247a = val$item;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (AuthorityListAdapter.this.f35236c != null) {
                AuthorityListAdapter.this.f35236c.mo39806b(isChecked, this.f35247a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.AuthorityListAdapter$c */
    public interface InterfaceC10416c {
        /* renamed from: a */
        void mo39805a(int authorStatus, AuthSetting item);

        /* renamed from: b */
        void mo39806b(boolean isChecked, AuthSetting item);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f35235b.size();
    }

    /* renamed from: p */
    public void m39793p(@NonNull ViewHolder viewHolder, int i11) {
        AuthSetting authSetting = this.f35235b.get(i11);
        if (C0264s.m968a(viewHolder)) {
            m39797t(i11, authSetting, viewHolder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new ViewHolder(LayoutInflater.from(this.f35234a).inflate(C8207R.layout.item_auth_setting, (ViewGroup) null));
    }

    /* renamed from: r */
    public void m39795r(List<AuthSetting> authSettings) {
        this.f35235b.clear();
        this.f35235b.addAll(authSettings);
        notifyDataSetChanged();
    }

    /* renamed from: s */
    public void m39796s(InterfaceC10416c listener) {
        this.f35236c = listener;
    }

    /* renamed from: t */
    public final void m39797t(int index, AuthSetting item, ViewHolder holder) {
        if (index == 0) {
            holder.f35241e.setVisibility(0);
        } else {
            holder.f35241e.setVisibility(8);
        }
        holder.f35237a.setText(item.getTitle());
        holder.f35240d.setOnCheckedChangeListener(null);
        holder.f35240d.setCheckedImmediatelyNoEvent(item.isChecked());
        holder.f35240d.setEnabled(item.isOperable() || item.isOperable());
        if (item.isOperable() || item.isChecked()) {
            holder.f35240d.setAlpha(1.0f);
        } else {
            holder.f35240d.setAlpha(0.5f);
        }
        holder.f35242f.setVisibility(8);
        holder.f35240d.setVisibility(0);
        if ("create".equals(item.getOptions()) || "download".equals(item.getOptions())) {
            holder.f35242f.setVisibility(0);
            holder.f35240d.setVisibility(8);
            if (item.getAuthorStatus() == 0) {
                holder.f35238b.setText("不允许");
            } else if (item.getAuthorStatus() == 1) {
                holder.f35238b.setText("允许");
            } else if (item.getAuthorStatus() == 2) {
                holder.f35238b.setText("需要申请");
            }
            if (item.isOperable()) {
                holder.f35238b.setTextColor(Color.parseColor(WheelView.f45509w));
                holder.f35239c.getDrawable().setAlpha(200);
                holder.f35242f.setOnClickListener(new ViewOnClickListenerC10414a(item));
            } else {
                holder.f35242f.setOnClickListener(null);
                holder.f35238b.setTextColor(Color.parseColor("#800099FF"));
                holder.f35239c.setImageResource(C8207R.drawable.blue_ic_down);
                holder.f35239c.getDrawable().setAlpha(100);
            }
        }
        holder.f35240d.setOnCheckedChangeListener(new C10415b(item));
    }

    public AuthorityListAdapter(Context context) {
        this.f35234a = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        m39793p((ViewHolder) viewHolder, i11);
    }
}
