package com.chaoxing.mobile.study.home.mainpage.adapter;

import android.content.Context;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.mainpage.RecommendType;
import com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.ColumnAudioViewHolder;
import com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.ColumnBannerViewHolder;
import com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.ColumnBookViewHolder;
import com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.ColumnClassicViewHolder;
import com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.ColumnGroupViewHolder;
import com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.ColumnJournalViewHolder;
import com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.ColumnSubjectViewHolder;
import com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.ColumnVideoViewHolder;
import com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.OtherViewHolder;
import com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.RecommendBookViewHolder;
import com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.RecommendLiveViewHolder;
import com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.RecommendVideoViewHolder;
import com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.RecommendViewHolder;
import com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.RecommmendWebHolder;
import com.chaoxing.mobile.study.home.mainpage.bean.RecommendData;
import com.chaoxing.mobile.study.home.mainpage.p253ui.C22304f;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p1021vm.InterfaceC40762a;
import p1021vm.InterfaceC40763b;
import p1021vm.InterfaceC40764c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainPageListAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public Context f81798a;

    /* renamed from: b */
    public C22304f f81799b;

    /* renamed from: d */
    public InterfaceC40762a f81801d;

    /* renamed from: e */
    public InterfaceC40764c f81802e;

    /* renamed from: f */
    public InterfaceC40763b f81803f;

    /* renamed from: g */
    public RecommmendWebHolder.InterfaceC22224e f81804g;

    /* renamed from: c */
    public Map<String, Parcelable> f81800c = new HashMap();

    /* renamed from: h */
    public List<RecommendData> f81805h = new ArrayList();

    /* renamed from: i */
    public List<RecommendData> f81806i = new ArrayList();

    /* renamed from: j */
    public InterfaceC22192b f81807j = new C22191a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.adapter.MainPageListAdapter$a */
    public class C22191a implements InterfaceC22192b {
        public C22191a() {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.adapter.MainPageListAdapter.InterfaceC22192b
        /* renamed from: a */
        public boolean mo88348a(RecommendData data) {
            return MainPageListAdapter.this.f81799b.m88785j(data);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.adapter.MainPageListAdapter$b */
    public interface InterfaceC22192b {
        /* renamed from: a */
        boolean mo88348a(RecommendData data);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f81799b.m88779d();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return this.f81799b.m88780e(position);
    }

    /* renamed from: o */
    public void m88341o() {
        Map<String, Parcelable> map = this.f81800c;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return viewType == RecommendType.AdapterType.ITEM_TYPE_RECOMMEND.ordinal() ? new RecommendViewHolder(LayoutInflater.from(this.f81798a).inflate(C8207R.layout.item_home_page_recommend, (ViewGroup) null)) : viewType == RecommendType.AdapterType.ITEM_TYPE_RECOMMEND_VIDEO.ordinal() ? new RecommendVideoViewHolder(LayoutInflater.from(this.f81798a).inflate(C8207R.layout.item_home_page_recommend_video, (ViewGroup) null)) : viewType == RecommendType.AdapterType.ITEM_TYPE_RECOMMEND_LIVE.ordinal() ? new RecommendLiveViewHolder(LayoutInflater.from(this.f81798a).inflate(C8207R.layout.item_home_recommend_live, (ViewGroup) null)) : viewType == RecommendType.AdapterType.ITEM_TYPE_COLUMN_VIDEO.ordinal() ? new ColumnVideoViewHolder(LayoutInflater.from(this.f81798a).inflate(C8207R.layout.home_video_view, (ViewGroup) null)) : viewType == RecommendType.AdapterType.ITEM_TYPE_COLUMN_BOOK.ordinal() ? new ColumnBookViewHolder(LayoutInflater.from(this.f81798a).inflate(C8207R.layout.item_home_recommend_column_horizontal, (ViewGroup) null)) : viewType == RecommendType.AdapterType.ITEM_TYPE_COLUMN_JOURNAL.ordinal() ? new ColumnJournalViewHolder(LayoutInflater.from(this.f81798a).inflate(C8207R.layout.item_home_recommend_column_horizontal, (ViewGroup) null)) : viewType == RecommendType.AdapterType.ITEM_TYPE_COLUMN_GROUP.ordinal() ? new ColumnGroupViewHolder(LayoutInflater.from(this.f81798a).inflate(C8207R.layout.item_home_recommend_column_horizontal, (ViewGroup) null)) : viewType == RecommendType.AdapterType.ITEM_TYPE_COLUMN_AUDIO.ordinal() ? new ColumnAudioViewHolder(LayoutInflater.from(this.f81798a).inflate(C8207R.layout.home_common_root_view, (ViewGroup) null)) : viewType == RecommendType.AdapterType.ITEM_TYPE_COLUMN_CLASSIC.ordinal() ? new ColumnClassicViewHolder(LayoutInflater.from(this.f81798a).inflate(C8207R.layout.home_common_root_view, (ViewGroup) null)) : viewType == RecommendType.AdapterType.ITEM_TYPE_COLUMN_SUBJECT.ordinal() ? new ColumnSubjectViewHolder(LayoutInflater.from(this.f81798a).inflate(C8207R.layout.home_common_root_view, (ViewGroup) null)) : viewType == RecommendType.AdapterType.ITEM_TYPE_COLUMN_BANNER.ordinal() ? new ColumnBannerViewHolder(LayoutInflater.from(this.f81798a).inflate(C8207R.layout.item_home_recommend_column_banner, (ViewGroup) null)) : (viewType == RecommendType.AdapterType.ITEM_TYPE_RECOMMEND_WEB.ordinal() || viewType == RecommendType.AdapterType.ITEM_TYPE_COLUMN_WEB.ordinal()) ? new RecommmendWebHolder(LayoutInflater.from(this.f81798a).inflate(C8207R.layout.item_home_page_web, (ViewGroup) null), this.f81804g) : viewType == RecommendType.AdapterType.ITEM_TYPE_RECOMMEND_BOOK.ordinal() ? new RecommendBookViewHolder(LayoutInflater.from(this.f81798a).inflate(C8207R.layout.item_home_recommend_book, (ViewGroup) null)) : new OtherViewHolder(LayoutInflater.from(this.f81798a).inflate(C8207R.layout.item_home_other, (ViewGroup) null));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(@NonNull RecyclerView.ViewHolder holder) {
        if (holder instanceof ColumnBannerViewHolder) {
            Parcelable parcelableMo88336l = ((ColumnBannerViewHolder) holder).mo88336l();
            if (holder.getAdapterPosition() >= 0) {
                Object objM88778c = this.f81799b.m88778c(holder.getAdapterPosition());
                if (objM88778c instanceof RecommendData) {
                    this.f81800c.put("column_banner_" + ((RecommendData) objM88778c).getId(), parcelableMo88336l);
                }
            }
        }
    }

    /* renamed from: p */
    public List<RecommendData> m88342p() {
        return this.f81806i;
    }

    /* renamed from: q */
    public List<RecommendData> m88343q() {
        return this.f81805h;
    }

    /* renamed from: r */
    public void m88344r(InterfaceC40762a mColumnListener) {
        this.f81801d = mColumnListener;
    }

    /* renamed from: s */
    public void m88345s(RecommmendWebHolder.InterfaceC22224e jsProtocalListener) {
        this.f81804g = jsProtocalListener;
    }

    /* renamed from: t */
    public void m88346t(InterfaceC40763b onChildItemClickListener) {
        this.f81803f = onChildItemClickListener;
    }

    /* renamed from: u */
    public void m88347u(InterfaceC40764c mResourceListener) {
        this.f81802e = mResourceListener;
    }

    public MainPageListAdapter(Context context, C22304f multiItemManager) {
        this.f81798a = context;
        this.f81799b = multiItemManager;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int position) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, position);
        if (viewHolder instanceof AbsHomeRecommendViewHolder) {
            Object objM88778c = this.f81799b.m88778c(position);
            AbsHomeRecommendViewHolder absHomeRecommendViewHolder = (AbsHomeRecommendViewHolder) viewHolder;
            absHomeRecommendViewHolder.m88337m(this.f81801d);
            absHomeRecommendViewHolder.m88339o(this.f81802e);
            absHomeRecommendViewHolder.m88338n(this.f81807j);
            if ((viewHolder instanceof ColumnBannerViewHolder) && (objM88778c instanceof RecommendData)) {
                absHomeRecommendViewHolder.mo88335k(this.f81800c.get("column_banner_" + ((RecommendData) objM88778c).getId()));
            }
            absHomeRecommendViewHolder.mo88334j((RecommendData) objM88778c);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(@NonNull RecyclerView.ViewHolder holder) {
        RecommendData recommendData;
        int adapterPosition = holder.getAdapterPosition();
        if (adapterPosition >= 0 && (holder instanceof AbsHomeRecommendViewHolder) && (recommendData = (RecommendData) this.f81799b.m88778c(adapterPosition)) != null && RecommendType.InterfaceC22186d.f81771b.equals(recommendData.getDataType())) {
            recommendData.setTimeTag(System.currentTimeMillis());
            this.f81805h.add(recommendData);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(@NonNull RecyclerView.ViewHolder holder) {
        RecommendData recommendData;
        int adapterPosition = holder.getAdapterPosition();
        if (adapterPosition >= 0 && (holder instanceof AbsHomeRecommendViewHolder) && (recommendData = (RecommendData) this.f81799b.m88778c(adapterPosition)) != null && RecommendType.InterfaceC22186d.f81771b.equals(recommendData.getDataType())) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (recommendData.getTimeTag() > 0 && jCurrentTimeMillis - recommendData.getTimeTag() >= 1000) {
                this.f81806i.add(recommendData);
            }
            recommendData.setTimeTag(0L);
            this.f81805h.remove(recommendData);
        }
    }
}
