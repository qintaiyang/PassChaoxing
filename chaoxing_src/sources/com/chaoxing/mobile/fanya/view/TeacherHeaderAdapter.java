package com.chaoxing.mobile.fanya.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.model.HeaderItem;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TeacherHeaderAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public Context f45493a;

    /* renamed from: b */
    public List<HeaderItem> f45494b;

    /* renamed from: c */
    public int f45495c;

    /* renamed from: d */
    public InterfaceC13261b f45496d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.view.TeacherHeaderAdapter$a */
    public class ViewOnClickListenerC13260a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ HeaderItem f45497a;

        public ViewOnClickListenerC13260a(final HeaderItem val$item) {
            this.f45497a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TeacherHeaderAdapter.this.f45496d.mo45833a(this.f45497a.getTitle());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.view.TeacherHeaderAdapter$b */
    public interface InterfaceC13261b {
        /* renamed from: a */
        void mo45833a(String title);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.view.TeacherHeaderAdapter$c */
    public class C13262c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f45499a;

        public C13262c(View view) {
            super(view);
            this.f45499a = (TextView) view.findViewById(C8207R.id.item);
        }
    }

    public TeacherHeaderAdapter(Context context, List<HeaderItem> list) {
        this(context, list, 0);
    }

    public TeacherHeaderAdapter(Context context, List<HeaderItem> list, int orientation) {
        this.f45493a = context;
        this.f45494b = list;
        this.f45495c = orientation;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f45494b.size();
    }

    /* renamed from: o */
    public void m50991o(InterfaceC13261b onItemClickListener) {
        this.f45496d = onItemClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C13262c(LayoutInflater.from(this.f45493a).inflate(C8207R.layout.item_course_hearder, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        HeaderItem headerItem = this.f45494b.get(position);
        if (holder instanceof C13262c) {
            C13262c c13262c = (C13262c) holder;
            c13262c.f45499a.setText(headerItem.getTitle());
            int i11 = this.f45495c;
            if (i11 == 0) {
                c13262c.f45499a.setCompoundDrawablesWithIntrinsicBounds(headerItem.getIcon(), 0, C8207R.drawable.ic_right_arrow, 0);
                c13262c.f45499a.setGravity(16);
                c13262c.f45499a.setPadding((int) C6514d.m23592a(this.f45493a, 15.0f), (int) C6514d.m23592a(this.f45493a, 10.0f), (int) C6514d.m23592a(this.f45493a, 15.0f), (int) C6514d.m23592a(this.f45493a, 10.0f));
                c13262c.f45499a.setTextSize(16.0f);
            } else if (i11 == 1) {
                c13262c.f45499a.setTextSize(13.0f);
                c13262c.f45499a.setTextColor(ContextCompat.getColor(this.f45493a, C8207R.color.color_ff475466));
                c13262c.f45499a.setCompoundDrawablesWithIntrinsicBounds(0, headerItem.getIcon(), 0, 0);
                c13262c.f45499a.setGravity(17);
                c13262c.f45499a.setPadding((int) C6514d.m23592a(this.f45493a, 12.0f), (int) C6514d.m23592a(this.f45493a, 10.0f), (int) C6514d.m23592a(this.f45493a, 12.0f), (int) C6514d.m23592a(this.f45493a, 10.0f));
            }
            if (this.f45496d != null) {
                holder.itemView.setOnClickListener(new ViewOnClickListenerC13260a(headerItem));
            }
        }
    }
}
