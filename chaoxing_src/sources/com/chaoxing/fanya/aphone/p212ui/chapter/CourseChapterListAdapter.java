package com.chaoxing.fanya.aphone.p212ui.chapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.fanya.common.model.Knowledge;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.p229ui.CourseChapterSelectAdapter;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CourseChapterListAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public Context f21905a;

    /* renamed from: b */
    public List<Knowledge> f21906b;

    /* renamed from: c */
    public int f21907c = 0;

    /* renamed from: d */
    public String f21908d = "";

    /* renamed from: e */
    public CourseChapterSelectAdapter.InterfaceC12708d f21909e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ITEM_TYPE {
        ITEM_TYPE_NODE,
        ITEM_TYPE_SUB_NODE
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.CourseChapterListAdapter$a */
    public class C6944a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ Knowledge f21910a;

        public C6944a(final Knowledge val$item) {
            this.f21910a = val$item;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            CourseChapterListAdapter.this.f21909e.mo25736b(isChecked, this.f21910a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.CourseChapterListAdapter$b */
    public class C6945b implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ Knowledge f21912a;

        public C6945b(final Knowledge val$item) {
            this.f21912a = val$item;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            CourseChapterListAdapter.this.f21909e.mo25736b(isChecked, this.f21912a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.CourseChapterListAdapter$c */
    public class C6946c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ViewGroup f21914a;

        /* renamed from: b */
        public TextView f21915b;

        /* renamed from: c */
        public TextView f21916c;

        /* renamed from: d */
        public CheckBox f21917d;

        public C6946c(View view) {
            super(view);
            this.f21914a = (ViewGroup) view.findViewById(C8207R.id.node_view);
            this.f21915b = (TextView) view.findViewById(C8207R.id.tv_node_index);
            this.f21916c = (TextView) view.findViewById(C8207R.id.tv_node_title);
            this.f21917d = (CheckBox) view.findViewById(C8207R.id.cb_selector);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.CourseChapterListAdapter$d */
    public class C6947d extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ViewGroup f21919a;

        /* renamed from: b */
        public TextView f21920b;

        /* renamed from: c */
        public TextView f21921c;

        /* renamed from: d */
        public TextView f21922d;

        /* renamed from: e */
        public CheckBox f21923e;

        public C6947d(View view) {
            super(view);
            this.f21919a = (ViewGroup) view.findViewById(C8207R.id.sub_node_view);
            this.f21920b = (TextView) view.findViewById(C8207R.id.tv_index);
            this.f21921c = (TextView) view.findViewById(C8207R.id.tv_title);
            this.f21922d = (TextView) view.findViewById(C8207R.id.tv_icon);
            this.f21923e = (CheckBox) view.findViewById(C8207R.id.cb_selector);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.CourseChapterListAdapter$e */
    public interface InterfaceC6948e {
        /* renamed from: a */
        boolean m25745a(Knowledge chapter);

        /* renamed from: b */
        void m25746b(boolean selected, Knowledge chapter);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f21906b.size();
    }

    /* renamed from: o */
    public Knowledge m25739o(int position) {
        return this.f21906b.get(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return viewType == ITEM_TYPE.ITEM_TYPE_NODE.ordinal() ? new C6946c(LayoutInflater.from(this.f21905a).inflate(C8207R.layout.course_chapter_node, parent, false)) : new C6947d(LayoutInflater.from(this.f21905a).inflate(C8207R.layout.course_chapter_sub_node, parent, false));
    }

    /* renamed from: p */
    public void m25740p(String bulletformat) {
        this.f21908d = bulletformat;
    }

    /* renamed from: q */
    public void m25741q(int editMode) {
        this.f21907c = editMode;
    }

    /* renamed from: r */
    public final void m25742r(C6946c holder, Knowledge item) {
        holder.f21917d.setOnCheckedChangeListener(null);
        if (TextUtils.isEmpty(this.f21908d) || TextUtils.equals("Number", this.f21908d)) {
            holder.f21915b.setText(item.label);
        } else if (TextUtils.equals("Dot", this.f21908d)) {
            holder.f21915b.setText("");
        }
        holder.f21916c.setText(item.name);
        if (this.f21907c == 0) {
            holder.f21917d.setVisibility(8);
        } else {
            holder.f21917d.setVisibility(0);
        }
        holder.f21917d.setChecked(this.f21909e.mo25735a(item));
        holder.f21917d.setCompoundDrawablesRelativeWithIntrinsicBounds(C25727R.drawable.checkbox_group_member, 0, 0, 0);
        holder.f21917d.setOnCheckedChangeListener(new C6945b(item));
    }

    /* renamed from: s */
    public void m25743s(CourseChapterSelectAdapter.InterfaceC12708d onItemSelectedListener) {
        this.f21909e = onItemSelectedListener;
    }

    /* renamed from: t */
    public final void m25744t(C6947d holder, Knowledge item) {
        holder.f21923e.setOnCheckedChangeListener(null);
        if (TextUtils.isEmpty(this.f21908d) || TextUtils.equals("Number", this.f21908d)) {
            holder.f21920b.setText(item.label);
        } else if (TextUtils.equals("Dot", this.f21908d)) {
            holder.f21920b.setText("");
        }
        holder.f21921c.setText(item.name);
        if (item.jobcount > 0) {
            holder.f21922d.setText(item.jobcount + "");
            holder.f21922d.setBackgroundResource(C8207R.drawable.yellownode);
        } else {
            holder.f21922d.setBackgroundResource(C8207R.drawable.whitenode);
            holder.f21922d.setText("");
        }
        if (this.f21907c == 0) {
            holder.f21923e.setVisibility(8);
        } else {
            holder.f21923e.setVisibility(0);
        }
        holder.f21923e.setChecked(this.f21909e.mo25735a(item));
        holder.f21923e.setCompoundDrawablesRelativeWithIntrinsicBounds(C25727R.drawable.checkbox_group_member, 0, 0, 0);
        holder.f21923e.setOnCheckedChangeListener(new C6944a(item));
    }

    public CourseChapterListAdapter(Context context, List<Knowledge> chapterList) {
        this.f21905a = context;
        this.f21906b = chapterList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (m25739o(position).layer == 1) {
            return ITEM_TYPE.ITEM_TYPE_NODE.ordinal();
        }
        return ITEM_TYPE.ITEM_TYPE_SUB_NODE.ordinal();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof C6946c) {
            m25742r((C6946c) holder, m25739o(position));
        } else if (holder instanceof C6947d) {
            m25744t((C6947d) holder, m25739o(position));
        }
    }
}
