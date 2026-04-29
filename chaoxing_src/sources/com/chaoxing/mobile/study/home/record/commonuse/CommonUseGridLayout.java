package com.chaoxing.mobile.study.home.record.commonuse;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import p605go.InterfaceC33375b;
import p992um.InterfaceC40548b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CommonUseGridLayout extends RelativeLayout implements InterfaceC40548b, View.OnClickListener {

    /* renamed from: a */
    public RecordPageIndicator f83604a;

    /* renamed from: b */
    public LinearLayout f83605b;

    /* renamed from: c */
    public ViewPager2Wrapper f83606c;

    /* renamed from: d */
    public C22632b f83607d;

    /* renamed from: e */
    public InterfaceC33375b f83608e;

    /* renamed from: f */
    public boolean f83609f;

    /* renamed from: g */
    public final ViewPager2.OnPageChangeCallback f83610g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.record.commonuse.CommonUseGridLayout$a */
    public class C22631a extends ViewPager2.OnPageChangeCallback {
        public C22631a() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageSelected(int position) {
            CommonUseGridLayout.this.m90585e(position);
            if (CommonUseGridLayout.this.f83604a.m90591a()) {
                CommonUseGridLayout.this.f83604a.setSelectIndicator(position);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.record.commonuse.CommonUseGridLayout$b */
    public static class C22632b extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

        /* renamed from: a */
        public final List<List<ResourceLog>> f83612a = new ArrayList();

        /* renamed from: b */
        public InterfaceC33375b f83613b;

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f83612a.size();
        }

        /* renamed from: n */
        public void m90587n() {
            this.f83612a.clear();
            notifyDataSetChanged();
        }

        /* renamed from: o */
        public void m90588o(List<List<ResourceLog>> dataList) {
            this.f83612a.clear();
            this.f83612a.addAll(dataList);
            notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            return new C22633c(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.view_main_record_common_use_item, parent, false));
        }

        /* renamed from: p */
        public void m90589p(InterfaceC33375b recordGridCallback) {
            this.f83613b = recordGridCallback;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
            NBSActionInstrumentation.setRowTagForList(holder, position);
            if (holder instanceof C22633c) {
                List<ResourceLog> list = this.f83612a.get(position);
                C22633c c22633c = (C22633c) holder;
                c22633c.f83614a.setRecordGridCallback(this.f83613b);
                c22633c.f83614a.setData(list);
            }
        }
    }

    public CommonUseGridLayout(Context context) {
        this(context, null);
    }

    /* renamed from: e */
    public final void m90585e(int position) {
        boolean z11 = position > 0 && !this.f83609f;
        this.f83605b.setVisibility(z11 ? 8 : 0);
        setPadding(0, 0, 0, z11 ? (int) C6514d.m23592a(getContext(), 10.0f) : 0);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.record.commonuse.CommonUseGridLayout$c */
    public static class C22633c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public RecordGridView f83614a;

        public C22633c(@NonNull View itemView) {
            super(itemView);
            this.f83614a = (RecordGridView) itemView.findViewById(C8207R.id.view_common_use_page);
        }
    }

    public CommonUseGridLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: f */
    public void m90586f(@NonNull List<ResourceLog> dataList, int mode, boolean hasMore) {
        this.f83606c.m90603k();
        this.f83606c.setUserInputEnabled(mode == 1 && dataList.size() > 1);
        this.f83609f = hasMore;
        m90585e(0);
        if (mode == 0) {
            this.f83607d.m90587n();
            setVisibility(8);
            return;
        }
        this.f83606c.setViewPagerHeight(-2);
        ArrayList arrayList = new ArrayList();
        m90584d(dataList, arrayList);
        this.f83607d.m90588o(arrayList);
        this.f83604a.setIndicatorCount(arrayList.size());
        if (dataList.isEmpty()) {
            setVisibility(8);
        } else {
            setVisibility(0);
            this.f83606c.m90605m(0, false, 0L);
        }
    }

    public void setRecordGridCallback(InterfaceC33375b recordGridCallback) {
        this.f83608e = recordGridCallback;
        this.f83607d.m90589p(recordGridCallback);
    }

    public CommonUseGridLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f83610g = new C22631a();
        m90583c();
    }

    /* renamed from: c */
    private void m90583c() {
        View.inflate(getContext(), C8207R.layout.view_main_record_common_use, this);
        this.f83606c = (ViewPager2Wrapper) findViewById(C8207R.id.vp_record_wrapper);
        this.f83604a = (RecordPageIndicator) findViewById(C8207R.id.indicator);
        this.f83605b = (LinearLayout) findViewById(C8207R.id.ll_more);
        C22632b c22632b = new C22632b();
        this.f83607d = c22632b;
        this.f83606c.setAdapter(c22632b);
        this.f83605b.setOnClickListener(this);
        this.f83606c.m90602j(this.f83610g);
    }

    /* renamed from: d */
    public final void m90584d(List<ResourceLog> commonList, List<List<ResourceLog>> list) {
        if (commonList.size() >= 12) {
            list.add(commonList.subList(0, 12));
            m90584d(commonList.subList(12, commonList.size()), list);
        } else if (!commonList.isEmpty()) {
            list.add(commonList);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        InterfaceC33375b interfaceC33375b;
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f83605b && (interfaceC33375b = this.f83608e) != null) {
            interfaceC33375b.mo89232c(1);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
        int i11;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            if (visibility == 0) {
                i11 = -2;
            } else {
                i11 = 0;
            }
            layoutParams.height = i11;
            setLayoutParams(layoutParams);
        }
        super.setVisibility(visibility);
    }
}
