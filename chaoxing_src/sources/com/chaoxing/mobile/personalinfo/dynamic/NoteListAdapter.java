package com.chaoxing.mobile.personalinfo.dynamic;

import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.recyclerview.widget.LoadMoreFooterView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.DynamicDataInfo;
import com.chaoxing.mobile.note.widget.ShareDynamicChapterView;
import com.chaoxing.mobile.note.widget.ShareDynamicItemView;
import com.chaoxing.mobile.note.widget.ShareDynamicSubjectView;
import com.chaoxing.study.mine.ItemViewHolder;
import com.chaoxing.study.mine.ViewHolderEmpty;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import p679ja.InterfaceC35112a;
import p679ja.InterfaceC35113b;
import p915ra.AbstractC39494a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public AbstractC39494a f74909a;

    /* renamed from: b */
    public InterfaceC35112a f74910b;

    /* renamed from: c */
    public InterfaceC35113b f74911c;

    /* renamed from: d */
    public LoadMoreFooterView f74912d;

    /* renamed from: e */
    public C20332a f74913e;

    /* renamed from: f */
    public List<Integer> f74914f = new ArrayList();

    /* renamed from: g */
    public InterfaceC20308c f74915g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.NoteListAdapter$a */
    public class ViewOnClickListenerC20306a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f74916a;

        public ViewOnClickListenerC20306a(final int val$position) {
            this.f74916a = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NoteListAdapter.this.f74913e.m80540i0(v11, this.f74916a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.NoteListAdapter$b */
    public class ViewOnLongClickListenerC20307b implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f74918a;

        public ViewOnLongClickListenerC20307b(final int val$position) {
            this.f74918a = val$position;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            boolean zM80544m0 = NoteListAdapter.this.f74913e.m80544m0(v11, this.f74918a);
            NBSActionInstrumentation.onLongClickEventExit();
            return zM80544m0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.NoteListAdapter$c */
    public interface InterfaceC20308c {
        void removeItem(int position);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.NoteListAdapter$d */
    public static class C20309d extends RecyclerView.ViewHolder {
        public C20309d(ShareDynamicChapterView itemView) {
            super(itemView);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.NoteListAdapter$e */
    public static class C20310e extends RecyclerView.ViewHolder {
        public C20310e(ShareDynamicItemView itemView) {
            super(itemView);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.NoteListAdapter$f */
    public static class C20311f extends RecyclerView.ViewHolder {
        public C20311f(ShareDynamicSubjectView itemView) {
            super(itemView);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.NoteListAdapter$g */
    public static class C20312g extends RecyclerView.ViewHolder {
        public C20312g(View itemView) {
            super(itemView);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.NoteListAdapter$h */
    public static class C20313h extends RecyclerView.ViewHolder {
        public C20313h(ShareDynamicItemView itemView) {
            super(itemView);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f74909a.mo80457b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return this.f74909a.mo80459d(position);
    }

    /* renamed from: o */
    public InterfaceC20308c m80420o() {
        return this.f74915g;
    }

    /* renamed from: p */
    public LoadMoreFooterView m80421p() {
        return this.f74912d;
    }

    /* renamed from: q */
    public InterfaceC35112a m80422q() {
        return this.f74910b;
    }

    /* renamed from: r */
    public InterfaceC35113b m80423r() {
        return this.f74911c;
    }

    /* renamed from: s */
    public AbstractC39494a m80424s() {
        return this.f74909a;
    }

    /* renamed from: t */
    public void m80425t(InterfaceC20308c callback) {
        this.f74915g = callback;
    }

    /* renamed from: u */
    public void m80426u(C20332a listener) {
        this.f74913e = listener;
    }

    /* renamed from: v */
    public void m80427v(LoadMoreFooterView footerView) {
        this.f74912d = footerView;
    }

    /* renamed from: w */
    public void m80428w(InterfaceC35112a onItemClickListener) {
        this.f74910b = onItemClickListener;
    }

    /* renamed from: x */
    public void m80429x(InterfaceC35113b onItemLongClickListener) {
        this.f74911c = onItemLongClickListener;
    }

    public NoteListAdapter(AbstractC39494a itemHolder) {
        this.f74909a = itemHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, @SuppressLint({"RecyclerView"}) int position) throws Resources.NotFoundException {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        int iHashCode = holder.hashCode();
        if (!this.f74914f.contains(Integer.valueOf(iHashCode))) {
            this.f74914f.add(Integer.valueOf(iHashCode));
            C6335d.m22919d().mo22952m("holder hashCode: " + iHashCode + " viewType: " + holder.getItemViewType());
        }
        if (holder instanceof C20313h) {
            DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) this.f74909a.mo80456a(holder.getAdapterPosition());
            ShareDynamicItemView shareDynamicItemView = (ShareDynamicItemView) ((C20313h) holder).itemView;
            shareDynamicItemView.setDynamicDataInfo(dynamicDataInfo);
            shareDynamicItemView.setContentItemListener(this.f74913e);
            shareDynamicItemView.m74494i();
        } else if (holder instanceof C20310e) {
            ShareDynamicItemView shareDynamicItemView2 = (ShareDynamicItemView) ((C20310e) holder).itemView;
            shareDynamicItemView2.setDynamicDataInfo((DynamicDataInfo) this.f74909a.mo80456a(holder.getAdapterPosition()));
            shareDynamicItemView2.setContentItemListener(this.f74913e);
            shareDynamicItemView2.m74494i();
        } else if (holder instanceof C20311f) {
            ((ShareDynamicSubjectView) ((C20311f) holder).itemView).setDynamicRecommendInfo((DynamicDataInfo) this.f74909a.mo80456a(holder.getAdapterPosition()));
        } else if (holder instanceof C20309d) {
            ((ShareDynamicChapterView) ((C20309d) holder).itemView).setDynamicRecommendInfo((DynamicDataInfo) this.f74909a.mo80456a(holder.getAdapterPosition()));
        }
        int itemViewType = getItemViewType(holder.getAdapterPosition());
        if (itemViewType != -2 && itemViewType != -3) {
            holder.itemView.setOnClickListener(new ViewOnClickListenerC20306a(position));
            holder.itemView.setOnLongClickListener(new ViewOnLongClickListenerC20307b(position));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        int iApplyDimension = (int) TypedValue.applyDimension(1, 5.0f, parent.getContext().getResources().getDisplayMetrics());
        if (viewType == 1) {
            ShareDynamicItemView shareDynamicItemView = new ShareDynamicItemView(parent.getContext());
            shareDynamicItemView.setPaddingLeft(iApplyDimension);
            shareDynamicItemView.setPaddingRight(iApplyDimension);
            return new C20313h(shareDynamicItemView);
        }
        if (viewType == 0) {
            ShareDynamicItemView shareDynamicItemView2 = new ShareDynamicItemView(parent.getContext());
            shareDynamicItemView2.setPaddingLeft(iApplyDimension);
            shareDynamicItemView2.setPaddingRight(iApplyDimension);
            return new C20310e(shareDynamicItemView2);
        }
        if (viewType == 2) {
            ShareDynamicSubjectView shareDynamicSubjectView = new ShareDynamicSubjectView(parent.getContext());
            shareDynamicSubjectView.setPaddingLeft(iApplyDimension);
            shareDynamicSubjectView.setPaddingRight(iApplyDimension);
            return new C20311f(shareDynamicSubjectView);
        }
        if (viewType == 3) {
            ShareDynamicChapterView shareDynamicChapterView = new ShareDynamicChapterView(parent.getContext());
            shareDynamicChapterView.setPaddingLeft(iApplyDimension);
            shareDynamicChapterView.setPaddingRight(iApplyDimension);
            return new C20309d(shareDynamicChapterView);
        }
        if (viewType == -2) {
            return new C20312g(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.personal_info_header_tab_note, parent, false));
        }
        if (viewType == -3) {
            return new ItemViewHolder(this.f74912d);
        }
        return new ViewHolderEmpty(new View(parent.getContext()));
    }
}
