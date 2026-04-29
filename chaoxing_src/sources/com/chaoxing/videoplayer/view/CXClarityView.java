package com.chaoxing.videoplayer.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.videoplayer.C24946R;
import com.chaoxing.videoplayer.model.ClarityItem;
import com.chaoxing.videoplayer.view.ClarityAdapter;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CXClarityView extends RelativeLayout {

    /* renamed from: a */
    public RecyclerView f95375a;

    /* renamed from: b */
    public List<ClarityItem> f95376b;

    /* renamed from: c */
    public ClarityAdapter f95377c;

    /* renamed from: d */
    public InterfaceC25014b f95378d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.view.CXClarityView$a */
    public class C25013a implements ClarityAdapter.InterfaceC25023c {
        public C25013a() {
        }

        @Override // com.chaoxing.videoplayer.view.ClarityAdapter.InterfaceC25023c
        /* renamed from: a */
        public void mo102603a(ClarityItem clarityItem) {
            if (CXClarityView.this.f95378d != null) {
                CXClarityView.this.f95378d.mo102536a(clarityItem);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.view.CXClarityView$b */
    public interface InterfaceC25014b {
        /* renamed from: a */
        void mo102536a(ClarityItem clarityItem);
    }

    public CXClarityView(Context context) {
        super(context);
        this.f95376b = new ArrayList();
        m102602b(context);
    }

    /* renamed from: b */
    public final void m102602b(Context context) {
        View.inflate(context, C24946R.layout.view_video_clarity, this);
        RecyclerView recyclerView = (RecyclerView) findViewById(C24946R.id.rvClarity);
        this.f95375a = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        ClarityAdapter clarityAdapter = new ClarityAdapter(context, this.f95376b);
        this.f95377c = clarityAdapter;
        clarityAdapter.m102623q(new C25013a());
        this.f95375a.setAdapter(this.f95377c);
    }

    public void setClarityData(List<ClarityItem> list) {
        if (list != null) {
            this.f95376b.clear();
            this.f95376b.addAll(list);
            this.f95377c.notifyDataSetChanged();
        }
    }

    public void setClarityListener(InterfaceC25014b clarityListener) {
        this.f95378d = clarityListener;
    }

    public void setSelectedClarity(ClarityItem clarityItem) {
        this.f95377c.m102624r(clarityItem);
    }

    public CXClarityView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f95376b = new ArrayList();
        m102602b(context);
    }

    public CXClarityView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f95376b = new ArrayList();
        m102602b(context);
    }
}
