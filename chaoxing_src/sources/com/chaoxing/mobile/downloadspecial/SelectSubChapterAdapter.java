package com.chaoxing.mobile.downloadspecial;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.downloadspecial.bean.SubjectChapterItem;
import com.chaoxing.mobile.resource.ResWeb;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SelectSubChapterAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public final LayoutInflater f41555a;

    /* renamed from: b */
    public Activity f41556b;

    /* renamed from: c */
    public ArrayList<SubjectChapterItem> f41557c;

    /* renamed from: d */
    public InterfaceC12071b f41558d;

    /* renamed from: e */
    public int f41559e = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ChapterHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f41560a;

        /* renamed from: b */
        public CheckBox f41561b;

        /* renamed from: c */
        public View f41562c;

        public ChapterHolder(View itemView) {
            super(itemView);
            this.f41562c = itemView.findViewById(C8207R.id.llContainer);
            this.f41560a = (TextView) itemView.findViewById(C8207R.id.tvTitle);
            this.f41561b = (CheckBox) itemView.findViewById(C8207R.id.cb_checked);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ChapterNodeHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f41564a;

        public ChapterNodeHolder(View itemView) {
            super(itemView);
            this.f41564a = (TextView) itemView.findViewById(C8207R.id.tvTitle);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ItemType {
        ITEM_NODE,
        ITEM_SUB
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.downloadspecial.SelectSubChapterAdapter$a */
    public class ViewOnClickListenerC12070a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ChapterHolder f41566a;

        /* renamed from: b */
        public final /* synthetic */ SubjectChapterItem f41567b;

        public ViewOnClickListenerC12070a(final ChapterHolder val$holder, final SubjectChapterItem val$chapterItem) {
            this.f41566a = val$holder;
            this.f41567b = val$chapterItem;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            boolean zIsChecked = this.f41566a.f41561b.isChecked();
            this.f41566a.f41561b.setChecked(!zIsChecked);
            if (!zIsChecked) {
                SelectSubChapterAdapter.this.f41558d.mo46557b(this.f41567b);
            } else {
                SelectSubChapterAdapter.this.f41558d.mo46556a(this.f41567b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadspecial.SelectSubChapterAdapter$b */
    public interface InterfaceC12071b {
        /* renamed from: a */
        void mo46556a(SubjectChapterItem chapterItem);

        /* renamed from: b */
        void mo46557b(SubjectChapterItem chapterItem);

        /* renamed from: c */
        boolean mo46558c(SubjectChapterItem chapterItem);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        ArrayList<SubjectChapterItem> arrayList = this.f41557c;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return this.f41557c.get(position).getLayer() == 1 ? ItemType.ITEM_NODE.ordinal() : ItemType.ITEM_SUB.ordinal();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return viewType == ItemType.ITEM_NODE.ordinal() ? new ChapterNodeHolder(this.f41555a.inflate(C8207R.layout.item_select_subchapter_node, parent, false)) : new ChapterHolder(this.f41555a.inflate(C8207R.layout.item_select_subchapter, parent, false));
    }

    /* renamed from: p */
    public final void m46553p(final ChapterHolder holder, final SubjectChapterItem chapterItem) {
        holder.f41561b.setOnCheckedChangeListener(null);
        Object contents = chapterItem.getResource().getContents();
        if (contents instanceof ResWeb) {
            holder.f41560a.setText(((ResWeb) contents).getResTitle());
        }
        holder.f41561b.setVisibility(0);
        holder.f41561b.setEnabled(true);
        InterfaceC12071b interfaceC12071b = this.f41558d;
        if (interfaceC12071b != null) {
            if (interfaceC12071b.mo46558c(chapterItem)) {
                holder.f41561b.setChecked(true);
            } else {
                holder.f41561b.setChecked(false);
            }
        }
        holder.f41561b.setButtonDrawable(C25727R.drawable.checkbox_group_member);
        holder.f41562c.setOnClickListener(new ViewOnClickListenerC12070a(holder, chapterItem));
    }

    /* renamed from: q */
    public void m46554q(InterfaceC12071b onItemCheckedChangedListener) {
        this.f41558d = onItemCheckedChangedListener;
    }

    /* renamed from: r */
    public void m46555r(int selectMode) {
        this.f41559e = selectMode;
    }

    public SelectSubChapterAdapter(Activity activity, ArrayList<SubjectChapterItem> datas) {
        this.f41557c = new ArrayList<>();
        this.f41556b = activity;
        this.f41555a = LayoutInflater.from(activity);
        this.f41557c = datas;
    }

    /* renamed from: o */
    public final void m46552o(final ChapterNodeHolder holder, final SubjectChapterItem item) {
        Object contents = item.getResource().getContents();
        if (contents instanceof ResWeb) {
            holder.f41564a.setText(((ResWeb) contents).getResTitle());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        SubjectChapterItem subjectChapterItem = this.f41557c.get(position);
        if (holder instanceof ChapterNodeHolder) {
            m46552o((ChapterNodeHolder) holder, subjectChapterItem);
        } else if (holder instanceof ChapterHolder) {
            m46553p((ChapterHolder) holder, subjectChapterItem);
        }
    }
}
