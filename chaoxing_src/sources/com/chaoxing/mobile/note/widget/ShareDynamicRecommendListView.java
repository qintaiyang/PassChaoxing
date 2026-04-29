package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.DynamicRecommend;
import com.chaoxing.mobile.group.DynamicRecommendList;
import com.chaoxing.mobile.note.p238ui.LoadmoreWrapper;
import com.chaoxing.mobile.note.p238ui.ShareDynamicRecommendListAdapter;
import com.chaoxing.mobile.note.widget.ShareDynamicRecommendItemView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ShareDynamicRecommendListView extends LinearLayout {

    /* renamed from: a */
    public View f69157a;

    /* renamed from: b */
    public Context f69158b;

    /* renamed from: c */
    public ImageView f69159c;

    /* renamed from: d */
    public RecyclerView f69160d;

    /* renamed from: e */
    public ShareDynamicRecommendListAdapter f69161e;

    /* renamed from: f */
    public List<DynamicRecommend> f69162f;

    /* renamed from: g */
    public int f69163g;

    /* renamed from: h */
    public ShareDynamicRecommendItemView.InterfaceC18916a f69164h;

    /* renamed from: i */
    public boolean f69165i;

    /* renamed from: j */
    public int f69166j;

    /* renamed from: k */
    public boolean f69167k;

    /* renamed from: l */
    public int f69168l;

    /* renamed from: m */
    public int f69169m;

    /* renamed from: n */
    public int f69170n;

    /* renamed from: o */
    public LinearLayoutManager f69171o;

    /* renamed from: p */
    public InterfaceC18919c f69172p;

    /* renamed from: q */
    public LoadmoreWrapper f69173q;

    /* renamed from: r */
    public boolean f69174r;

    /* renamed from: s */
    public int f69175s;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.ShareDynamicRecommendListView$a */
    public class C18917a implements LoadmoreWrapper.InterfaceC17799b {
        public C18917a() {
        }

        @Override // com.chaoxing.mobile.note.p238ui.LoadmoreWrapper.InterfaceC17799b
        /* renamed from: m0 */
        public void mo69534m0() {
            if (ShareDynamicRecommendListView.this.f69172p != null) {
                ShareDynamicRecommendListView.this.f69172p.m74518i();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.ShareDynamicRecommendListView$b */
    public class C18918b extends RecyclerView.OnScrollListener {
        public C18918b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            super.onScrollStateChanged(recyclerView, newState);
            if (!ShareDynamicRecommendListView.this.f69174r) {
                int childCount = ShareDynamicRecommendListView.this.f69171o.getChildCount();
                if (childCount + ShareDynamicRecommendListView.this.f69171o.findFirstVisibleItemPosition() >= ShareDynamicRecommendListView.this.f69171o.getItemCount()) {
                    if (ShareDynamicRecommendListView.this.f69173q != null) {
                        ShareDynamicRecommendListView.this.f69173q.m69529r(true);
                        ShareDynamicRecommendListView.this.f69173q.notifyDataSetChanged();
                        ShareDynamicRecommendListView.this.f69174r = true;
                        return;
                    }
                    return;
                }
                if (ShareDynamicRecommendListView.this.f69173q != null) {
                    ShareDynamicRecommendListView.this.f69173q.m69529r(false);
                    ShareDynamicRecommendListView.this.f69173q.notifyDataSetChanged();
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int dx2, int dy2) {
            super.onScrolled(recyclerView, dx2, dy2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.ShareDynamicRecommendListView$c */
    public interface InterfaceC18919c {
        /* renamed from: i */
        void m74518i();
    }

    public ShareDynamicRecommendListView(Context context) {
        super(context);
        this.f69166j = 0;
        this.f69167k = true;
        this.f69174r = false;
        this.f69175s = 0;
        m74516f(context);
    }

    /* renamed from: f */
    public final void m74516f(Context context) {
        this.f69158b = context;
        this.f69174r = false;
        LayoutInflater.from(getContext()).inflate(C8207R.layout.item_share_dynamic_recommendlist_view, this);
        this.f69157a = findViewById(C8207R.id.container);
        this.f69159c = (ImageView) findViewById(C8207R.id.iv_img);
        this.f69160d = (RecyclerView) findViewById(C8207R.id.recycler_view);
        this.f69162f = new ArrayList();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f69158b, 0, false);
        this.f69171o = linearLayoutManager;
        this.f69160d.setLayoutManager(linearLayoutManager);
        ShareDynamicRecommendListAdapter shareDynamicRecommendListAdapter = new ShareDynamicRecommendListAdapter(this.f69158b);
        this.f69161e = shareDynamicRecommendListAdapter;
        shareDynamicRecommendListAdapter.m71312o(this.f69162f);
        this.f69175s = (C6515e.m23597b(C6515e.m23600e(this.f69158b)).getWidth() - 30) / 150;
        LoadmoreWrapper loadmoreWrapper = new LoadmoreWrapper(this.f69161e);
        this.f69173q = loadmoreWrapper;
        loadmoreWrapper.m69530s(C8207R.layout.horizontal_listview_footer_common);
        this.f69173q.m69532u(new C18917a());
        this.f69160d.setAdapter(this.f69173q);
        this.f69160d.addOnScrollListener(new C18918b());
    }

    /* renamed from: g */
    public void m74517g() {
        RecyclerView recyclerView = this.f69160d;
        if (recyclerView != null) {
            recyclerView.scrollToPosition(0);
        }
    }

    public void setHasMoreData(boolean hasMoreData) {
        LoadmoreWrapper loadmoreWrapper = this.f69173q;
        if (loadmoreWrapper != null) {
            loadmoreWrapper.m69529r(hasMoreData);
        }
    }

    public void setJoinGroupListener(ShareDynamicRecommendItemView.InterfaceC18916a joinGroupListener) {
        this.f69164h = joinGroupListener;
        ShareDynamicRecommendListAdapter shareDynamicRecommendListAdapter = this.f69161e;
        if (shareDynamicRecommendListAdapter != null) {
            shareDynamicRecommendListAdapter.m71311n(joinGroupListener);
        }
    }

    public void setOnLoadMoreDataListener(InterfaceC18919c onLoadMoreDataListener) {
        this.f69172p = onLoadMoreDataListener;
    }

    public void setDynamicRecommendInfo(final DynamicRecommendList recommendInfo) {
        this.f69163g = recommendInfo.getType();
        this.f69162f.clear();
        this.f69174r = false;
        List<DynamicRecommend> list = recommendInfo.getList();
        if (!list.isEmpty()) {
            this.f69162f.addAll(list);
        }
        int i11 = this.f69163g;
        if (i11 == 200000001) {
            this.f69159c.setBackgroundResource(C8207R.drawable.dynamic_recommend_person);
        } else if (i11 == 5) {
            this.f69159c.setBackgroundResource(C8207R.drawable.dynamic_recommend_group);
        }
        if (this.f69162f.size() < this.f69175s) {
            LoadmoreWrapper loadmoreWrapper = this.f69173q;
            if (loadmoreWrapper != null) {
                loadmoreWrapper.m69529r(false);
            }
            RecyclerView recyclerView = this.f69160d;
            if (recyclerView != null) {
                recyclerView.clearOnScrollListeners();
            }
        }
        this.f69161e.notifyDataSetChanged();
        this.f69173q.notifyDataSetChanged();
    }

    public ShareDynamicRecommendListView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f69166j = 0;
        this.f69167k = true;
        this.f69174r = false;
        this.f69175s = 0;
        m74516f(context);
    }
}
