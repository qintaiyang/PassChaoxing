package com.chaoxing.mobile.fanya.p229ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.ClassTaskItem;
import com.chaoxing.mobile.fanya.TaskGroup;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.fanya.ui.g1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C13180g1 extends RecyclerView.Adapter {

    /* renamed from: a */
    public Context f45194a;

    /* renamed from: b */
    public List<TaskGroup> f45195b;

    /* renamed from: c */
    public int f45196c;

    /* renamed from: d */
    public c f45197d;

    /* renamed from: e */
    public List<ClassTaskItem> f45198e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.g1$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TaskGroup f45199a;

        /* renamed from: b */
        public final /* synthetic */ int f45200b;

        public a(final TaskGroup val$group, final int val$position) {
            this.f45199a = val$group;
            this.f45200b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C13180g1.this.f45197d != null) {
                C13180g1.this.f45197d.mo50228a(this.f45199a, this.f45200b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.g1$b */
    public class b implements View.OnTouchListener {

        /* renamed from: a */
        public final /* synthetic */ d f45202a;

        public b(final d val$holder) {
            this.f45202a = val$holder;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            if (event.getActionMasked() == 0 && C13180g1.this.f45197d != null) {
                C13180g1.this.f45197d.mo50229b(this.f45202a);
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.g1$c */
    public interface c {
        /* renamed from: a */
        void mo50228a(TaskGroup group, int position);

        /* renamed from: b */
        void mo50229b(d holder);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.g1$d */
    public class d extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f45204a;

        /* renamed from: b */
        public TextView f45205b;

        /* renamed from: c */
        public ImageView f45206c;

        /* renamed from: d */
        public ImageView f45207d;

        public d(View convertView) {
            super(convertView);
            this.f45204a = convertView.findViewById(C8207R.id.item_container);
            this.f45205b = (TextView) convertView.findViewById(C8207R.id.tv_name);
            this.f45206c = (ImageView) convertView.findViewById(C8207R.id.iv_delete);
            this.f45207d = (ImageView) convertView.findViewById(C8207R.id.iv_sort);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f45195b.size();
    }

    /* renamed from: o */
    public int m50805o() {
        return this.f45196c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new d(LayoutInflater.from(this.f45194a).inflate(C8207R.layout.misson_group_item, (ViewGroup) null));
    }

    /* renamed from: p */
    public TaskGroup m50806p(int position) {
        return this.f45195b.get(position);
    }

    /* renamed from: q */
    public boolean m50807q(TaskGroup group) {
        Iterator<ClassTaskItem> it = this.f45198e.iterator();
        while (it.hasNext()) {
            if (it.next().getClassTask().getPlanId() == group.getId()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: r */
    public void m50808r(int mEditMode) {
        this.f45196c = mEditMode;
    }

    /* renamed from: s */
    public void m50809s(c itemListener) {
        this.f45197d = itemListener;
    }

    /* renamed from: t */
    public void m50810t(List<ClassTaskItem> moveList) {
        this.f45198e = moveList;
    }

    /* renamed from: u */
    public final void m50811u(d holder, final TaskGroup group, final int position) {
        holder.f45204a.setVisibility(0);
        holder.f45205b.setText(group.getName());
        if (m50807q(group)) {
            holder.f45205b.setTextColor(this.f45194a.getResources().getColor(C8207R.color.color_333333));
        } else {
            holder.f45205b.setTextColor(this.f45194a.getResources().getColor(C8207R.color.color_cccccc));
        }
        if (this.f45196c == 39169) {
            holder.f45207d.setVisibility(8);
            holder.f45206c.setVisibility(8);
        } else {
            holder.f45207d.setVisibility(0);
            holder.f45206c.setVisibility(0);
        }
        holder.f45206c.setOnClickListener(new a(group, position));
        holder.f45207d.setOnTouchListener(new b(holder));
    }

    public C13180g1(Context context, List<TaskGroup> missionGroups) {
        this.f45194a = context;
        this.f45195b = missionGroups;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof d) {
            m50811u((d) holder, m50806p(position), position);
        }
    }
}
