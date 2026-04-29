package com.chaoxing.aivoiceui.p209ui.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aivoiceui.C5947R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.ui.view.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6144a {

    /* renamed from: a */
    public PopupWindow f18863a;

    /* renamed from: b */
    public SwipeRecyclerView f18864b;

    /* renamed from: d */
    public f f18866d;

    /* renamed from: e */
    public e f18867e;

    /* renamed from: c */
    public List<AiPanelOptionItem> f18865c = new ArrayList();

    /* renamed from: f */
    public boolean f18868f = false;

    /* renamed from: g */
    public SparseBooleanArray f18869g = new SparseBooleanArray();

    /* renamed from: h */
    public boolean f18870h = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.view.a$a */
    public class a implements OnApplyWindowInsetsListener {

        /* renamed from: a */
        public final /* synthetic */ View f18871a;

        public a(View view) {
            this.f18871a = view;
        }

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        @NonNull
        public WindowInsetsCompat onApplyWindowInsets(@NonNull View view, @NonNull WindowInsetsCompat windowInsetsCompat) {
            int paddingBottom = this.f18871a.getPaddingBottom();
            Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.navigationBars());
            View view2 = this.f18871a;
            view2.setPadding(view2.getPaddingLeft(), this.f18871a.getPaddingTop(), this.f18871a.getPaddingRight(), paddingBottom + insets.bottom);
            return windowInsetsCompat;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aivoiceui.ui.view.a$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C6144a.this.f18863a.dismiss();
            if (C6144a.this.f18867e != null) {
                C6144a.this.f18867e.onCancel();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aivoiceui.ui.view.a$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C6144a.this.f18863a.dismiss();
            if (C6144a.this.f18867e != null) {
                C6144a.this.f18867e.onCancel();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.view.a$e */
    public interface e {
        /* renamed from: a */
        void mo20290a(AiPanelOptionItem aiPanelOptionItem);

        void onCancel();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aivoiceui.ui.view.a$f */
    public final class f extends RecyclerView.Adapter {

        /* renamed from: a */
        public final List<AiPanelOptionItem> f18877a;

        /* renamed from: b */
        public final Context f18878b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.aivoiceui.ui.view.a$f$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ int f18880a;

            /* renamed from: b */
            public final /* synthetic */ AiPanelOptionItem f18881b;

            public a(int i11, AiPanelOptionItem aiPanelOptionItem) {
                this.f18880a = i11;
                this.f18881b = aiPanelOptionItem;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                if (C6144a.this.f18870h) {
                    C6144a.this.f18863a.dismiss();
                }
                if (C6144a.this.f18867e != null) {
                    if (C6144a.this.f18868f) {
                        C6144a.this.f18869g.clear();
                        C6144a.this.f18869g.put(this.f18880a, true);
                    }
                    C6144a.this.f18867e.mo20290a(this.f18881b);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public f(Context context, List<AiPanelOptionItem> list) {
            this.f18877a = list;
            this.f18878b = context;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f18877a.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
            return new d(LayoutInflater.from(this.f18878b).inflate(C5947R.layout.cxai_image_option_pannel_item, (ViewGroup) null));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, @SuppressLint({"RecyclerView"}) int i11) {
            NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
            AiPanelOptionItem aiPanelOptionItem = (AiPanelOptionItem) C6144a.this.f18865c.get(i11);
            if (viewHolder instanceof d) {
                d dVar = (d) viewHolder;
                dVar.f18875a.setTextColor(this.f18878b.getResources().getColor(C5947R.color.color_333333));
                dVar.f18875a.setText(aiPanelOptionItem.getTitle());
                if (C6144a.this.f18869g.size() > 0) {
                    if (C6144a.this.f18869g.get(i11)) {
                        dVar.f18875a.setTextColor(this.f18878b.getResources().getColor(C5947R.color.color_0099FF));
                    } else {
                        dVar.f18875a.setTextColor(this.f18878b.getResources().getColor(C5947R.color.color_333333));
                    }
                }
                dVar.f18876b.setImageResource(aiPanelOptionItem.getIcon());
                viewHolder.itemView.setOnClickListener(new a(i11, aiPanelOptionItem));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.view.a$d */
    public static class d extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f18875a;

        /* renamed from: b */
        public ImageView f18876b;

        public d(View view) {
            super(view);
            this.f18875a = (TextView) view.findViewById(C5947R.id.tv_title);
            this.f18876b = (ImageView) view.findViewById(C5947R.id.iv_logo);
        }
    }

    /* renamed from: g */
    public void m22131g(Context context, View view, List<AiPanelOptionItem> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m22140p(context, view, list, false);
    }

    /* renamed from: h */
    public void m22132h(Context context, View view, List<String> list, boolean z11) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                AiPanelOptionItem aiPanelOptionItem = new AiPanelOptionItem();
                aiPanelOptionItem.setTitle(str);
                arrayList.add(aiPanelOptionItem);
            }
            m22140p(context, view, arrayList, z11);
        }
    }

    /* renamed from: i */
    public void m22133i() {
        PopupWindow popupWindow = this.f18863a;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.f18863a.dismiss();
    }

    /* renamed from: j */
    public boolean m22134j() {
        return this.f18863a.isShowing();
    }

    /* renamed from: k */
    public void m22135k(List<AiPanelOptionItem> list) {
        if (list != null) {
            this.f18865c.clear();
            this.f18865c.addAll(list);
            f fVar = this.f18866d;
            if (fVar != null) {
                fVar.notifyDataSetChanged();
            }
        }
    }

    /* renamed from: l */
    public void m22136l(boolean z11) {
        this.f18870h = z11;
    }

    /* renamed from: m */
    public void m22137m(Context context, int i11) {
        PopupWindow popupWindow = this.f18863a;
        if (popupWindow != null) {
            popupWindow.setBackgroundDrawable(ContextCompat.getDrawable(context, i11));
        }
    }

    /* renamed from: n */
    public void m22138n(int i11) {
        this.f18869g.clear();
        this.f18869g.put(i11, true);
        this.f18866d.notifyDataSetChanged();
    }

    /* renamed from: o */
    public void m22139o(e eVar) {
        this.f18867e = eVar;
    }

    /* renamed from: p */
    public void m22140p(Context context, View view, List<AiPanelOptionItem> list, boolean z11) {
        this.f18868f = z11;
        this.f18865c.clear();
        this.f18865c.addAll(list);
        View viewInflate = LayoutInflater.from(context).inflate(C5947R.layout.cxai_image_options_panel, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(C5947R.id.menu);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1, true);
        this.f18863a = popupWindow;
        popupWindow.setOutsideTouchable(true);
        this.f18863a.setBackgroundDrawable(new BitmapDrawable());
        this.f18863a.setFocusable(true);
        this.f18863a.setOutsideTouchable(true);
        this.f18863a.setClippingEnabled(false);
        ViewCompat.setOnApplyWindowInsetsListener(viewFindViewById, new a(viewFindViewById));
        this.f18864b = (SwipeRecyclerView) viewInflate.findViewById(C5947R.id.rv_options);
        viewInflate.findViewById(C5947R.id.tv_cancel).setOnClickListener(new b());
        viewInflate.findViewById(C5947R.id.rlpop).setOnClickListener(new c());
        this.f18864b.setLayoutManager(new GridLayoutManager(context, 5));
        f fVar = new f(context, this.f18865c);
        this.f18866d = fVar;
        this.f18864b.setAdapter(fVar);
        this.f18866d.notifyDataSetChanged();
        this.f18863a.showAtLocation(view, 80, 0, 0);
    }
}
