package com.chaoxing.mobile.note.p238ui;

import android.os.Parcelable;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.DynamicRecommend;
import com.chaoxing.mobile.group.DynamicRecommendList;
import com.chaoxing.mobile.note.p238ui.LoadmoreWrapper;
import com.chaoxing.mobile.note.widget.ShareDynamicRecommendItemView;
import java.util.List;
import p1099xu.AbstractC41484a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.t1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18564t1 extends AbstractC41484a<Parcelable, BaseViewHolder> {

    /* renamed from: c */
    public ShareDynamicRecommendListAdapter f67243c;

    /* renamed from: d */
    public ShareDynamicRecommendItemView.InterfaceC18916a f67244d;

    /* renamed from: e */
    public c f67245e;

    /* renamed from: f */
    public LoadmoreWrapper f67246f;

    /* renamed from: g */
    public boolean f67247g = false;

    /* renamed from: h */
    public int f67248h = 0;

    /* renamed from: i */
    public boolean f67249i = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.t1$a */
    public class a implements LoadmoreWrapper.InterfaceC17799b {
        public a() {
        }

        @Override // com.chaoxing.mobile.note.p238ui.LoadmoreWrapper.InterfaceC17799b
        /* renamed from: m0 */
        public void mo69534m0() {
            if (C18564t1.this.f67245e != null) {
                C18564t1.this.f67245e.mo67964i();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.t1$b */
    public class b extends RecyclerView.OnScrollListener {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            super.onScrollStateChanged(recyclerView, newState);
            if (!C18564t1.this.f67247g) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
                int childCount = linearLayoutManager.getChildCount();
                if (childCount + linearLayoutManager.findFirstVisibleItemPosition() >= linearLayoutManager.getItemCount()) {
                    if (C18564t1.this.f67246f != null) {
                        C18564t1.this.f67246f.m69529r(true);
                        C18564t1.this.f67246f.notifyDataSetChanged();
                        C18564t1.this.f67247g = true;
                        return;
                    }
                    return;
                }
                if (C18564t1.this.f67246f != null) {
                    C18564t1.this.f67246f.m69529r(false);
                    C18564t1.this.f67246f.notifyDataSetChanged();
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int dx2, int dy2) {
            super.onScrolled(recyclerView, dx2, dy2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.t1$c */
    public interface c {
        /* renamed from: i */
        void mo67964i();
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: b */
    public int mo54678b() {
        return C8207R.layout.item_share_dynamic_recommendlist_view;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: e */
    public int mo54679e() {
        return ShareDynamicListAdapterNew.f65317C0;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public void mo54677a(BaseViewHolder baseViewHolder, Parcelable parcelable, int i11) {
        if (parcelable instanceof DynamicRecommendList) {
            m72956k(baseViewHolder, parcelable);
        }
    }

    /* renamed from: k */
    public void m72956k(BaseViewHolder baseViewHolder, Parcelable parcelable) {
        DynamicRecommendList dynamicRecommendList = (DynamicRecommendList) parcelable;
        int type = dynamicRecommendList.getType();
        this.f67247g = false;
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.m18688t(C8207R.id.recycler_view);
        if (this.f67243c == null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(this.f150820a, 0, false));
            recyclerView.setFocusableInTouchMode(false);
            recyclerView.setFocusable(false);
            ShareDynamicRecommendListAdapter shareDynamicRecommendListAdapter = new ShareDynamicRecommendListAdapter(this.f150820a);
            this.f67243c = shareDynamicRecommendListAdapter;
            LoadmoreWrapper loadmoreWrapper = new LoadmoreWrapper(shareDynamicRecommendListAdapter);
            this.f67246f = loadmoreWrapper;
            loadmoreWrapper.m69530s(C8207R.layout.horizontal_listview_footer_common);
            recyclerView.setAdapter(this.f67246f);
        }
        this.f67243c.m71311n(this.f67244d);
        this.f67248h = (C6515e.m23597b(C6515e.m23600e(this.f150820a)).getWidth() - 30) / 150;
        this.f67246f.m69532u(new a());
        recyclerView.addOnScrollListener(new b());
        this.f67247g = false;
        List<DynamicRecommend> list = dynamicRecommendList.getList();
        this.f67243c.m71312o(list);
        ImageView imageView = (ImageView) baseViewHolder.m18688t(C8207R.id.iv_img);
        if (type == 200000001) {
            imageView.setBackgroundResource(C8207R.drawable.dynamic_recommend_person);
        } else if (type == 5) {
            imageView.setBackgroundResource(C8207R.drawable.dynamic_recommend_group);
        }
        if (list.size() < this.f67248h) {
            LoadmoreWrapper loadmoreWrapper2 = this.f67246f;
            if (loadmoreWrapper2 != null) {
                loadmoreWrapper2.m69529r(false);
            }
            recyclerView.clearOnScrollListeners();
        } else {
            LoadmoreWrapper loadmoreWrapper3 = this.f67246f;
            if (loadmoreWrapper3 != null) {
                loadmoreWrapper3.m69529r(this.f67249i);
            }
        }
        this.f67243c.notifyDataSetChanged();
        this.f67246f.notifyDataSetChanged();
    }

    /* renamed from: l */
    public void m72957l(boolean hasMoreData) {
        this.f67249i = hasMoreData;
    }

    /* renamed from: m */
    public void m72958m(ShareDynamicRecommendItemView.InterfaceC18916a joinGroupListener) {
        this.f67244d = joinGroupListener;
    }

    /* renamed from: n */
    public void m72959n(c onLoadMoreDataListener) {
        this.f67245e = onLoadMoreDataListener;
    }
}
