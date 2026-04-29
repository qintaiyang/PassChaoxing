package com.chaoxing.mobile.login.p231ui;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.google.android.flexbox.C26197f;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.List;
import m30.InterfaceC37621c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class FlowView extends RelativeLayout implements InterfaceC37621c {

    /* renamed from: a */
    public C16834b f59875a;

    /* renamed from: b */
    public InterfaceC16833a f59876b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.ui.FlowView$a */
    public interface InterfaceC16833a {
        /* renamed from: a */
        void mo65188a(String content);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.login.ui.FlowView$b */
    public static class C16834b extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

        /* renamed from: a */
        public final List<String> f59877a = new ArrayList();

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f59877a.size();
        }

        /* renamed from: n */
        public String m65189n(int position) {
            if (position < 0 || position >= this.f59877a.size()) {
                return null;
            }
            return this.f59877a.get(position);
        }

        /* renamed from: o */
        public void m65190o(List<String> dataList) {
            this.f59877a.clear();
            if (dataList != null) {
                this.f59877a.addAll(dataList);
            }
            notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            return new C16836d(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_flow_invite_code, parent, false));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int position) {
            NBSActionInstrumentation.setRowTagForList(viewHolder, position);
            ((C16836d) viewHolder).f59879a.setText(this.f59877a.get(position));
        }
    }

    public FlowView(Context context) {
        this(context, null);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.ui.FlowView$c */
    public static class C16835c extends RecyclerView.ItemDecoration {

        /* renamed from: a */
        public final int f59878a;

        public C16835c(Context context, int dp_margin) {
            this.f59878a = (int) C6514d.m23592a(context, dp_margin);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
            FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) parent.getLayoutManager();
            if (flexboxLayoutManager == null) {
                return;
            }
            outRect.right = this.f59878a;
            int position = flexboxLayoutManager.getPosition(view);
            List<C26197f> flexLinesInternal = flexboxLayoutManager.getFlexLinesInternal();
            if (!flexLinesInternal.isEmpty() && position >= flexLinesInternal.get(0).m107531c()) {
                outRect.top = this.f59878a;
            } else {
                outRect.top = 0;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.ui.FlowView$d */
    public static class C16836d extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f59879a;

        public C16836d(@NonNull View itemView) {
            super(itemView);
            this.f59879a = (TextView) itemView.findViewById(C8207R.id.tv_content);
        }
    }

    public FlowView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: b */
    private void m65187b() {
        SwipeRecyclerView swipeRecyclerView = new SwipeRecyclerView(getContext());
        addView(swipeRecyclerView, new RelativeLayout.LayoutParams(-1, -2));
        swipeRecyclerView.setOnItemClickListener(this);
        FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(getContext(), 0);
        flexboxLayoutManager.setFlexWrap(1);
        flexboxLayoutManager.setJustifyContent(0);
        swipeRecyclerView.setLayoutManager(flexboxLayoutManager);
        swipeRecyclerView.addItemDecoration(new C16835c(getContext(), 10));
        C16834b c16834b = new C16834b();
        this.f59875a = c16834b;
        swipeRecyclerView.setAdapter(c16834b);
    }

    @Override // m30.InterfaceC37621c
    /* renamed from: a */
    public void mo20919a(View view, int adapterPosition) {
        String strM65189n = this.f59875a.m65189n(adapterPosition);
        InterfaceC16833a interfaceC16833a = this.f59876b;
        if (interfaceC16833a != null) {
            interfaceC16833a.mo65188a(strM65189n);
        }
    }

    public void setCallback(InterfaceC16833a callback) {
        this.f59876b = callback;
    }

    public void setData(List<String> dataList) {
        this.f59875a.m65190o(dataList);
    }

    public FlowView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m65187b();
    }
}
