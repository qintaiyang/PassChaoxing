package tf;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.view.BottomItem;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import p045b9.InterfaceC2930m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tf.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40281c {

    /* renamed from: a */
    public PopupWindow f146724a;

    /* renamed from: b */
    public SwipeRecyclerView f146725b;

    /* renamed from: d */
    public h f146727d;

    /* renamed from: e */
    public g f146728e;

    /* renamed from: f */
    public f f146729f;

    /* renamed from: c */
    public List<BottomItem> f146726c = new ArrayList();

    /* renamed from: g */
    public boolean f146730g = false;

    /* renamed from: h */
    public SparseBooleanArray f146731h = new SparseBooleanArray();

    /* renamed from: i */
    public boolean f146732i = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tf.c$a */
    public class a implements Observer<InterfaceC2930m.a> {

        /* renamed from: a */
        public final /* synthetic */ View f146733a;

        /* renamed from: b */
        public final /* synthetic */ int f146734b;

        public a(final View val$menu, final int val$paddingBottom) {
            this.f146733a = val$menu;
            this.f146734b = val$paddingBottom;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable InterfaceC2930m.a insets) {
            View view = this.f146733a;
            view.setPadding(view.getPaddingLeft(), this.f146733a.getPaddingTop(), this.f146733a.getPaddingRight(), this.f146734b + insets.f2962a.bottom);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tf.c$b */
    public class b implements PopupWindow.OnDismissListener {

        /* renamed from: a */
        public final /* synthetic */ Context f146736a;

        /* renamed from: b */
        public final /* synthetic */ Observer f146737b;

        public b(final Context val$context, final Observer val$observer) {
            this.f146736a = val$context;
            this.f146737b = val$observer;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            ((InterfaceC2930m) this.f146736a).mo4115L0().removeObserver(this.f146737b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: tf.c$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C40281c.this.f146724a.dismiss();
            if (C40281c.this.f146728e != null) {
                C40281c.this.f146728e.onCancel();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: tf.c$d */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C40281c.this.f146724a.dismiss();
            if (C40281c.this.f146728e != null) {
                C40281c.this.f146728e.onCancel();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tf.c$e */
    public class e extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f146741a;

        /* renamed from: b */
        public ImageView f146742b;

        public e(View view) {
            super(view);
            this.f146741a = (TextView) view.findViewById(C8207R.id.tv_title);
            this.f146742b = (ImageView) view.findViewById(C8207R.id.iv_logo);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tf.c$f */
    public interface f {
        /* renamed from: a */
        void m163622a(String title, int left);

        /* renamed from: b */
        void m163623b(String title, int right);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tf.c$g */
    public interface g {
        /* renamed from: a */
        void mo60355a(String item);

        void onCancel();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: tf.c$h */
    public final class h extends RecyclerView.Adapter {

        /* renamed from: a */
        public List<BottomItem> f146744a;

        /* renamed from: b */
        public Context f146745b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: tf.c$h$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ int f146747a;

            /* renamed from: b */
            public final /* synthetic */ BottomItem f146748b;

            public a(final int val$position, final BottomItem val$item) {
                this.f146747a = val$position;
                this.f146748b = val$item;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (C40281c.this.f146732i) {
                    C40281c.this.f146724a.dismiss();
                }
                if (C40281c.this.f146728e != null) {
                    if (C40281c.this.f146730g) {
                        C40281c.this.f146731h.clear();
                        C40281c.this.f146731h.put(this.f146747a, true);
                    }
                    C40281c.this.f146728e.mo60355a(this.f146748b.getTitle());
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public h(Context context, List<BottomItem> list) {
            this.f146744a = list;
            this.f146745b = context;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f146744a.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            return C40281c.this.new e(LayoutInflater.from(this.f146745b).inflate(C8207R.layout.option_grid_item_view, (ViewGroup) null));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, @SuppressLint({"RecyclerView"}) int position) {
            NBSActionInstrumentation.setRowTagForList(holder, position);
            BottomItem bottomItem = (BottomItem) C40281c.this.f146726c.get(position);
            if (holder instanceof e) {
                e eVar = (e) holder;
                if (bottomItem.getTextColor() != -1) {
                    eVar.f146741a.setTextColor(bottomItem.getTextColor());
                } else {
                    eVar.f146741a.setTextColor(this.f146745b.getResources().getColor(C8207R.color.color_333333));
                }
                eVar.f146741a.setText(bottomItem.getTitle());
                if (C40281c.this.f146731h.size() > 0) {
                    if (C40281c.this.f146731h.get(position)) {
                        eVar.f146741a.setTextColor(this.f146745b.getResources().getColor(C8207R.color.chaoxing_blue));
                    } else {
                        eVar.f146741a.setTextColor(this.f146745b.getResources().getColor(C8207R.color.color_333333));
                    }
                }
                eVar.f146742b.setImageResource(bottomItem.getIcon());
                holder.itemView.setOnClickListener(new a(position, bottomItem));
            }
        }
    }

    /* renamed from: g */
    public void m163605g(Context context, List<BottomItem> items) {
        if (C33960f.m137131g(items)) {
            return;
        }
        m163620v(context, items, "", false);
    }

    /* renamed from: h */
    public void m163606h(Context context, List<String> items, String title) {
        m163607i(context, items, title, false);
    }

    /* renamed from: j */
    public void m163608j(Context context, List<String> items, boolean focusable) {
        m163607i(context, items, null, focusable);
    }

    /* renamed from: i */
    public void m163607i(Context context, List<String> items, String title, boolean focusable) {
        if (items != null) {
            ArrayList arrayList = new ArrayList();
            for (String str : items) {
                BottomItem bottomItem = new BottomItem();
                bottomItem.setTitle(str);
                arrayList.add(bottomItem);
            }
            m163620v(context, arrayList, title, focusable);
        }
    }

    /* renamed from: k */
    public void m163609k() {
        PopupWindow popupWindow = this.f146724a;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.f146724a.dismiss();
    }

    /* renamed from: l */
    public boolean m163610l() {
        return this.f146732i;
    }

    /* renamed from: m */
    public boolean m163611m() {
        return this.f146724a.isShowing();
    }

    /* renamed from: n */
    public void m163612n(List<BottomItem> items) {
        if (items != null) {
            this.f146726c.clear();
            this.f146726c.addAll(items);
            h hVar = this.f146727d;
            if (hVar != null) {
                hVar.notifyDataSetChanged();
            }
        }
    }

    /* renamed from: o */
    public void m163613o(boolean autoDismiss) {
        this.f146732i = autoDismiss;
    }

    /* renamed from: p */
    public void m163614p(Context context, int resId) {
        PopupWindow popupWindow = this.f146724a;
        if (popupWindow != null) {
            popupWindow.setBackgroundDrawable(context.getResources().getDrawable(resId));
        }
    }

    /* renamed from: q */
    public void m163615q(int position) {
        this.f146731h.clear();
        this.f146731h.put(position, true);
        this.f146727d.notifyDataSetChanged();
    }

    /* renamed from: r */
    public void m163616r(f onOptionsClickedListener) {
        this.f146729f = onOptionsClickedListener;
    }

    /* renamed from: s */
    public void m163617s(g onOptionsClickedListener) {
        this.f146728e = onOptionsClickedListener;
    }

    /* renamed from: t */
    public void m163618t(View v11) {
        this.f146724a.showAtLocation(v11, 80, 0, 0);
        this.f146727d.notifyDataSetChanged();
    }

    /* renamed from: u */
    public void m163619u(View v11, int gravity, int x11, int y11) {
        this.f146724a.showAtLocation(v11, gravity, x11, y11);
        this.f146727d.notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: v */
    public void m163620v(Context context, List<BottomItem> items, String title, boolean focusable) {
        this.f146730g = focusable;
        this.f146726c.clear();
        this.f146726c.addAll(items);
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.grid_options_panel_view, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(C8207R.id.menu);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1, true);
        this.f146724a = popupWindow;
        popupWindow.setOutsideTouchable(true);
        this.f146724a.setBackgroundDrawable(new BitmapDrawable());
        this.f146724a.setFocusable(true);
        this.f146724a.setOutsideTouchable(true);
        if (Build.VERSION.SDK_INT > 29 && (context instanceof InterfaceC2930m) && (context instanceof LifecycleOwner)) {
            a aVar = new a(viewFindViewById, viewFindViewById.getPaddingBottom());
            ((InterfaceC2930m) context).mo4115L0().observe((LifecycleOwner) context, aVar);
            this.f146724a.setClippingEnabled(false);
            this.f146724a.setOnDismissListener(new b(context, aVar));
        }
        this.f146725b = (SwipeRecyclerView) viewInflate.findViewById(C8207R.id.rv_options);
        viewInflate.findViewById(C8207R.id.tv_cancel).setOnClickListener(new c());
        viewInflate.findViewById(C8207R.id.rlpop).setOnClickListener(new d());
        this.f146725b.setLayoutManager(new GridLayoutManager(context, 5));
        h hVar = new h(context, this.f146726c);
        this.f146727d = hVar;
        this.f146725b.setAdapter(hVar);
    }
}
