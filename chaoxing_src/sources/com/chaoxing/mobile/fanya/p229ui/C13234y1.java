package com.chaoxing.mobile.fanya.p229ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.fanya.ui.y1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C13234y1 extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public List<ContactPersonInfo> f45374a;

    /* renamed from: b */
    public Context f45375b;

    /* renamed from: c */
    public Course f45376c;

    /* renamed from: d */
    public c f45377d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.y1$a */
    public class a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f45378a;

        public a(final ContactPersonInfo val$item) {
            this.f45378a = val$item;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            C13234y1.this.f45377d.mo50100b(isChecked, this.f45378a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.y1$b */
    public class b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ImageView f45380a;

        /* renamed from: b */
        public TextView f45381b;

        /* renamed from: c */
        public TextView f45382c;

        /* renamed from: d */
        public CheckBox f45383d;

        public b(View itemView) {
            super(itemView);
            this.f45383d = (CheckBox) itemView.findViewById(C8207R.id.cb_selected);
            this.f45380a = (ImageView) itemView.findViewById(C8207R.id.iv_icon);
            this.f45381b = (TextView) itemView.findViewById(C8207R.id.tv_name);
            this.f45382c = (TextView) itemView.findViewById(C8207R.id.tv_unit);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.y1$c */
    public interface c {
        /* renamed from: a */
        boolean mo50099a(ContactPersonInfo item);

        /* renamed from: b */
        void mo50100b(boolean isChecked, ContactPersonInfo item);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f45374a.size();
    }

    /* renamed from: o */
    public ContactPersonInfo m50885o(int position) {
        return this.f45374a.get(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new b(LayoutInflater.from(this.f45375b).inflate(C8207R.layout.item_notice_teacher_item, parent, false));
    }

    /* renamed from: p */
    public final void m50886p(final ContactPersonInfo item, final b holder) {
        holder.f45383d.setOnCheckedChangeListener(null);
        Context context = this.f45375b;
        String pic = item.getPic();
        ImageView imageView = holder.f45380a;
        int i11 = C25727R.drawable.icon_user_head_portrait;
        C26119y.m106944r(context, pic, imageView, i11, i11);
        holder.f45381b.setText(item.getShowName());
        if (C26117w.m106867s(item.getSchoolname())) {
            holder.f45382c.setVisibility(8);
        } else {
            holder.f45382c.setVisibility(0);
            holder.f45382c.setText(item.getSchoolname());
        }
        holder.f45383d.setVisibility(0);
        c cVar = this.f45377d;
        if (cVar != null) {
            boolean zMo50099a = cVar.mo50099a(item);
            holder.f45383d.setEnabled(true);
            holder.f45383d.setChecked(zMo50099a);
            holder.f45383d.setButtonDrawable(C25727R.drawable.checkbox_group_member);
            holder.f45383d.setOnCheckedChangeListener(new a(item));
        }
    }

    /* renamed from: q */
    public void m50887q(c onItemOperationListener) {
        this.f45377d = onItemOperationListener;
    }

    public C13234y1(List<ContactPersonInfo> list, Context context) {
        this.f45374a = list;
        this.f45375b = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        m50886p(this.f45374a.get(position), (b) holder);
    }
}
