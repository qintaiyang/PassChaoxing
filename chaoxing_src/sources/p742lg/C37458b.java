package p742lg;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.view.BottomItem;
import com.fanzhou.util.C26117w;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: lg.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C37458b {

    /* renamed from: a */
    public PopupWindow f138272a;

    /* renamed from: b */
    public View f138273b;

    /* renamed from: c */
    public TextView f138274c;

    /* renamed from: d */
    public SwipeRecyclerView f138275d;

    /* renamed from: f */
    public f f138277f;

    /* renamed from: g */
    public e f138278g;

    /* renamed from: e */
    public List<BottomItem> f138276e = new ArrayList();

    /* renamed from: h */
    public boolean f138279h = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lg.b$a */
    public class a implements View.OnApplyWindowInsetsListener {

        /* renamed from: a */
        public final /* synthetic */ View f138280a;

        /* renamed from: b */
        public final /* synthetic */ int f138281b;

        public a(final View val$menu, final int val$paddingBottom) {
            this.f138280a = val$menu;
            this.f138281b = val$paddingBottom;
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View v11, WindowInsets insets) {
            View view = this.f138280a;
            view.setPadding(view.getPaddingLeft(), this.f138280a.getPaddingTop(), this.f138280a.getPaddingRight(), this.f138281b + insets.getSystemWindowInsetBottom());
            return insets;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: lg.b$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C37458b.this.f138272a.dismiss();
            if (C37458b.this.f138278g != null) {
                C37458b.this.f138278g.onCancel();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: lg.b$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C37458b.this.f138272a.dismiss();
            if (C37458b.this.f138278g != null) {
                C37458b.this.f138278g.onCancel();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lg.b$d */
    public class d extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f138285a;

        /* renamed from: b */
        public RoundedImageView f138286b;

        /* renamed from: c */
        public ImageView f138287c;

        public d(View view) {
            super(view);
            this.f138285a = (TextView) view.findViewById(C8207R.id.tvTitle);
            this.f138286b = (RoundedImageView) view.findViewById(C8207R.id.iv_left);
            this.f138287c = (ImageView) view.findViewById(C8207R.id.iv_right);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lg.b$e */
    public interface e {
        /* renamed from: a */
        void mo26822a(BottomItem item);

        void onCancel();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: lg.b$f */
    public final class f extends RecyclerView.Adapter {

        /* renamed from: a */
        public List<BottomItem> f138289a;

        /* renamed from: b */
        public Context f138290b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: lg.b$f$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ BottomItem f138292a;

            public a(final BottomItem val$item) {
                this.f138292a = val$item;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (C37458b.this.f138279h) {
                    C37458b.this.f138272a.dismiss();
                }
                if (C37458b.this.f138278g != null) {
                    C37458b.this.f138278g.mo26822a(this.f138292a);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public f(Context context, List<BottomItem> list) {
            this.f138289a = list;
            this.f138290b = context;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f138289a.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            return C37458b.this.new d(LayoutInflater.from(this.f138290b).inflate(C8207R.layout.curriculum_window_item_view, (ViewGroup) null));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
            NBSActionInstrumentation.setRowTagForList(holder, position);
            BottomItem bottomItem = (BottomItem) C37458b.this.f138276e.get(position);
            if (holder instanceof d) {
                d dVar = (d) holder;
                dVar.f138285a.setTextColor(this.f138290b.getResources().getColor(C8207R.color.color_333333));
                dVar.f138285a.setText(bottomItem.getTitle());
                dVar.f138286b.setImageResource(bottomItem.getLeft());
                dVar.f138286b.setVisibility(0);
                holder.itemView.setOnClickListener(new a(bottomItem));
            }
        }
    }

    /* renamed from: e */
    public void m153908e(Context context, List<String> items, String title) {
        if (items != null) {
            ArrayList arrayList = new ArrayList();
            for (String str : items) {
                BottomItem bottomItem = new BottomItem();
                bottomItem.setTitle(str);
                arrayList.add(bottomItem);
            }
            m153916m(context, arrayList, title);
        }
    }

    /* renamed from: f */
    public void m153909f() {
        PopupWindow popupWindow = this.f138272a;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.f138272a.dismiss();
    }

    /* renamed from: g */
    public boolean m153910g() {
        return this.f138272a.isShowing();
    }

    /* renamed from: h */
    public void m153911h(List<BottomItem> items) {
        if (items != null) {
            this.f138276e.clear();
            this.f138276e.addAll(items);
            f fVar = this.f138277f;
            if (fVar != null) {
                fVar.notifyDataSetChanged();
            }
        }
    }

    /* renamed from: i */
    public void m153912i(Context context, int resId) {
        PopupWindow popupWindow = this.f138272a;
        if (popupWindow != null) {
            popupWindow.setBackgroundDrawable(context.getResources().getDrawable(resId));
        }
    }

    /* renamed from: j */
    public void m153913j(e onOptionsClickedListener) {
        this.f138278g = onOptionsClickedListener;
    }

    /* renamed from: k */
    public void m153914k(View v11) {
        this.f138272a.showAtLocation(v11, 80, 0, 0);
        this.f138277f.notifyDataSetChanged();
    }

    /* renamed from: l */
    public void m153915l(View v11, int gravity, int x11, int y11) {
        this.f138272a.showAtLocation(v11, gravity, x11, y11);
        this.f138277f.notifyDataSetChanged();
    }

    /* renamed from: m */
    public void m153916m(Context context, List<BottomItem> items, String title) {
        this.f138276e.clear();
        this.f138276e.addAll(items);
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.curriculum_options_window_view, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(C8207R.id.menu);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1, true);
        this.f138272a = popupWindow;
        popupWindow.setOutsideTouchable(true);
        this.f138272a.setBackgroundDrawable(new BitmapDrawable());
        this.f138272a.setFocusable(true);
        this.f138272a.setOutsideTouchable(true);
        if (Build.VERSION.SDK_INT > 29) {
            viewInflate.setOnApplyWindowInsetsListener(new a(viewFindViewById, viewFindViewById.getPaddingBottom()));
            this.f138272a.setClippingEnabled(false);
        }
        this.f138275d = (SwipeRecyclerView) viewInflate.findViewById(C8207R.id.rv_options);
        this.f138273b = viewInflate.findViewById(C8207R.id.ll_title);
        this.f138274c = (TextView) viewInflate.findViewById(C8207R.id.tv_title);
        if (C26117w.m106867s(title)) {
            this.f138273b.setVisibility(8);
        } else {
            this.f138273b.setVisibility(0);
            this.f138274c.setText(title);
        }
        viewInflate.findViewById(C8207R.id.iv_close).setOnClickListener(new b());
        viewInflate.findViewById(C8207R.id.rlpop).setOnClickListener(new c());
        this.f138275d.setLayoutManager(new LinearLayoutManager(context));
        f fVar = new f(context, this.f138276e);
        this.f138277f = fVar;
        this.f138275d.setAdapter(fVar);
    }
}
