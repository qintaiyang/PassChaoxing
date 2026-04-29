package com.chaoxing.aivoiceui.p176ui.view;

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
import com.chaoxing.aivoiceui.C5421R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.ui.view.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5618a {

    /* renamed from: a */
    public PopupWindow f17136a;

    /* renamed from: b */
    public SwipeRecyclerView f17137b;

    /* renamed from: d */
    public f f17139d;

    /* renamed from: e */
    public e f17140e;

    /* renamed from: c */
    public List<AiPanelOptionItem> f17138c = new ArrayList();

    /* renamed from: f */
    public boolean f17141f = false;

    /* renamed from: g */
    public SparseBooleanArray f17142g = new SparseBooleanArray();

    /* renamed from: h */
    public boolean f17143h = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.view.a$a */
    public class a implements OnApplyWindowInsetsListener {

        /* renamed from: a */
        public final /* synthetic */ View f17144a;

        public a(View view) {
            this.f17144a = view;
        }

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        @NonNull
        public WindowInsetsCompat onApplyWindowInsets(@NonNull View view, @NonNull WindowInsetsCompat windowInsetsCompat) {
            int paddingBottom = this.f17144a.getPaddingBottom();
            Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.navigationBars());
            View view2 = this.f17144a;
            view2.setPadding(view2.getPaddingLeft(), this.f17144a.getPaddingTop(), this.f17144a.getPaddingRight(), paddingBottom + insets.bottom);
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
            C5618a.this.f17136a.dismiss();
            if (C5618a.this.f17140e != null) {
                C5618a.this.f17140e.onCancel();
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
            C5618a.this.f17136a.dismiss();
            if (C5618a.this.f17140e != null) {
                C5618a.this.f17140e.onCancel();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.view.a$e */
    public interface e {
        /* renamed from: a */
        void mo17031a(AiPanelOptionItem aiPanelOptionItem);

        void onCancel();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aivoiceui.ui.view.a$f */
    public final class f extends RecyclerView.Adapter {

        /* renamed from: a */
        public final List<AiPanelOptionItem> f17150a;

        /* renamed from: b */
        public final Context f17151b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.aivoiceui.ui.view.a$f$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ int f17153a;

            /* renamed from: b */
            public final /* synthetic */ AiPanelOptionItem f17154b;

            public a(int i9, AiPanelOptionItem aiPanelOptionItem) {
                this.f17153a = i9;
                this.f17154b = aiPanelOptionItem;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                if (C5618a.this.f17143h) {
                    C5618a.this.f17136a.dismiss();
                }
                if (C5618a.this.f17140e != null) {
                    if (C5618a.this.f17141f) {
                        C5618a.this.f17142g.clear();
                        C5618a.this.f17142g.put(this.f17153a, true);
                    }
                    C5618a.this.f17140e.mo17031a(this.f17154b);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public f(Context context, List<AiPanelOptionItem> list) {
            this.f17150a = list;
            this.f17151b = context;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f17150a.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i9) {
            return new d(LayoutInflater.from(this.f17151b).inflate(C5421R.layout.cxai_image_option_pannel_item, (ViewGroup) null));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, @SuppressLint({"RecyclerView"}) int i9) {
            NBSActionInstrumentation.setRowTagForList(viewHolder, i9);
            AiPanelOptionItem aiPanelOptionItem = (AiPanelOptionItem) C5618a.this.f17138c.get(i9);
            if (viewHolder instanceof d) {
                d dVar = (d) viewHolder;
                dVar.f17148a.setTextColor(this.f17151b.getResources().getColor(C5421R.color.color_333333));
                dVar.f17148a.setText(aiPanelOptionItem.getTitle());
                if (C5618a.this.f17142g.size() > 0) {
                    if (C5618a.this.f17142g.get(i9)) {
                        dVar.f17148a.setTextColor(this.f17151b.getResources().getColor(C5421R.color.color_0099FF));
                    } else {
                        dVar.f17148a.setTextColor(this.f17151b.getResources().getColor(C5421R.color.color_333333));
                    }
                }
                dVar.f17149b.setImageResource(aiPanelOptionItem.getIcon());
                viewHolder.itemView.setOnClickListener(new a(i9, aiPanelOptionItem));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.view.a$d */
    public static class d extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f17148a;

        /* renamed from: b */
        public ImageView f17149b;

        public d(View view) {
            super(view);
            this.f17148a = (TextView) view.findViewById(C5421R.id.tv_title);
            this.f17149b = (ImageView) view.findViewById(C5421R.id.iv_logo);
        }
    }

    /* renamed from: g */
    public void m18892g(Context context, View view, List<AiPanelOptionItem> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m18901p(context, view, list, false);
    }

    /* renamed from: h */
    public void m18893h(Context context, View view, List<String> list, boolean z9) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                AiPanelOptionItem aiPanelOptionItem = new AiPanelOptionItem();
                aiPanelOptionItem.setTitle(str);
                arrayList.add(aiPanelOptionItem);
            }
            m18901p(context, view, arrayList, z9);
        }
    }

    /* renamed from: i */
    public void m18894i() {
        PopupWindow popupWindow = this.f17136a;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.f17136a.dismiss();
    }

    /* renamed from: j */
    public boolean m18895j() {
        return this.f17136a.isShowing();
    }

    /* renamed from: k */
    public void m18896k(List<AiPanelOptionItem> list) {
        if (list != null) {
            this.f17138c.clear();
            this.f17138c.addAll(list);
            f fVar = this.f17139d;
            if (fVar != null) {
                fVar.notifyDataSetChanged();
            }
        }
    }

    /* renamed from: l */
    public void m18897l(boolean z9) {
        this.f17143h = z9;
    }

    /* renamed from: m */
    public void m18898m(Context context, int i9) {
        PopupWindow popupWindow = this.f17136a;
        if (popupWindow != null) {
            popupWindow.setBackgroundDrawable(ContextCompat.getDrawable(context, i9));
        }
    }

    /* renamed from: n */
    public void m18899n(int i9) {
        this.f17142g.clear();
        this.f17142g.put(i9, true);
        this.f17139d.notifyDataSetChanged();
    }

    /* renamed from: o */
    public void m18900o(e eVar) {
        this.f17140e = eVar;
    }

    /* renamed from: p */
    public void m18901p(Context context, View view, List<AiPanelOptionItem> list, boolean z9) {
        this.f17141f = z9;
        this.f17138c.clear();
        this.f17138c.addAll(list);
        View viewInflate = LayoutInflater.from(context).inflate(C5421R.layout.cxai_image_options_panel, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(C5421R.id.menu);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1, true);
        this.f17136a = popupWindow;
        popupWindow.setOutsideTouchable(true);
        this.f17136a.setBackgroundDrawable(new BitmapDrawable());
        this.f17136a.setFocusable(true);
        this.f17136a.setOutsideTouchable(true);
        this.f17136a.setClippingEnabled(false);
        ViewCompat.setOnApplyWindowInsetsListener(viewFindViewById, new a(viewFindViewById));
        this.f17137b = viewInflate.findViewById(C5421R.id.rv_options);
        viewInflate.findViewById(C5421R.id.tv_cancel).setOnClickListener(new b());
        viewInflate.findViewById(C5421R.id.rlpop).setOnClickListener(new c());
        this.f17137b.setLayoutManager(new GridLayoutManager(context, 5));
        f fVar = new f(context, this.f17138c);
        this.f17139d = fVar;
        this.f17137b.setAdapter(fVar);
        this.f17139d.notifyDataSetChanged();
        this.f17136a.showAtLocation(view, 80, 0, 0);
    }
}
