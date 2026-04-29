package tf;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.view.BottomItem;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.List;
import p045b9.InterfaceC2930m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tf.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40279a {

    /* renamed from: a */
    public PopupWindow f146661a;

    /* renamed from: b */
    public View f146662b;

    /* renamed from: c */
    public TextView f146663c;

    /* renamed from: d */
    public SwipeRecyclerView f146664d;

    /* renamed from: f */
    public i f146666f;

    /* renamed from: g */
    public h f146667g;

    /* renamed from: h */
    public f f146668h;

    /* renamed from: e */
    public List<BottomItem> f146665e = new ArrayList();

    /* renamed from: i */
    public boolean f146669i = false;

    /* renamed from: j */
    public SparseBooleanArray f146670j = new SparseBooleanArray();

    /* renamed from: k */
    public boolean f146671k = true;

    /* renamed from: l */
    public int f146672l = -1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tf.a$a */
    public class a implements Observer<InterfaceC2930m.a> {

        /* renamed from: a */
        public final /* synthetic */ View f146673a;

        /* renamed from: b */
        public final /* synthetic */ int f146674b;

        public a(final View val$menu, final int val$paddingBottom) {
            this.f146673a = val$menu;
            this.f146674b = val$paddingBottom;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable InterfaceC2930m.a insets) {
            View view = this.f146673a;
            view.setPadding(view.getPaddingLeft(), this.f146673a.getPaddingTop(), this.f146673a.getPaddingRight(), this.f146674b + insets.f2962a.bottom);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tf.a$b */
    public class b implements PopupWindow.OnDismissListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow.OnDismissListener f146676a;

        /* renamed from: b */
        public final /* synthetic */ Context f146677b;

        /* renamed from: c */
        public final /* synthetic */ Observer f146678c;

        public b(final PopupWindow.OnDismissListener val$dismissListener, final Context val$context, final Observer val$observer) {
            this.f146676a = val$dismissListener;
            this.f146677b = val$context;
            this.f146678c = val$observer;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            PopupWindow.OnDismissListener onDismissListener = this.f146676a;
            if (onDismissListener != null) {
                onDismissListener.onDismiss();
            }
            LiveData<InterfaceC2930m.a> liveDataMo4115L0 = ((InterfaceC2930m) this.f146677b).mo4115L0();
            if (liveDataMo4115L0 != null) {
                liveDataMo4115L0.removeObserver(this.f146678c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: tf.a$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C40279a.this.f146661a.dismiss();
            if (C40279a.this.f146667g != null) {
                C40279a.this.f146667g.onCancel();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: tf.a$d */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C40279a.this.f146661a.dismiss();
            if (C40279a.this.f146667g != null) {
                C40279a.this.f146667g.onCancel();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tf.a$e */
    public class e extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f146682a;

        /* renamed from: b */
        public TextView f146683b;

        /* renamed from: c */
        public TextView f146684c;

        public e(View view) {
            super(view);
            this.f146682a = (TextView) view.findViewById(C8207R.id.tv_title);
            this.f146683b = (TextView) view.findViewById(C8207R.id.tv_left);
            this.f146684c = (TextView) view.findViewById(C8207R.id.tv_right);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tf.a$f */
    public interface f {
        /* renamed from: a */
        void mo65112a(String title, int left);

        /* renamed from: b */
        void mo65113b(String title, int right);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tf.a$g */
    public interface g extends h {
        /* renamed from: b */
        void mo65745b(BottomItem item);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tf.a$h */
    public interface h {
        /* renamed from: a */
        void mo26404a(String item);

        void onCancel();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: tf.a$i */
    public final class i extends RecyclerView.Adapter {

        /* renamed from: a */
        public List<BottomItem> f146686a;

        /* renamed from: b */
        public Context f146687b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: tf.a$i$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ BottomItem f146689a;

            public a(final BottomItem val$item) {
                this.f146689a = val$item;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (C40279a.this.f146668h != null) {
                    C40279a.this.f146668h.mo65112a(this.f146689a.getTitle(), this.f146689a.getLeft());
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: tf.a$i$b */
        public class b implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ BottomItem f146691a;

            public b(final BottomItem val$item) {
                this.f146691a = val$item;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (C40279a.this.f146668h != null) {
                    C40279a.this.f146668h.mo65113b(this.f146691a.getTitle(), this.f146691a.getRight());
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: tf.a$i$c */
        public class c implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ int f146693a;

            /* renamed from: b */
            public final /* synthetic */ BottomItem f146694b;

            public c(final int val$position, final BottomItem val$item) {
                this.f146693a = val$position;
                this.f146694b = val$item;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (C40279a.this.f146671k) {
                    C40279a.this.f146661a.dismiss();
                }
                if (C40279a.this.f146667g != null) {
                    if (C40279a.this.f146669i) {
                        C40279a.this.f146670j.clear();
                        C40279a.this.f146670j.put(this.f146693a, true);
                    }
                    C40279a.this.f146667g.mo26404a(this.f146694b.getTitle());
                    if (C40279a.this.f146667g instanceof g) {
                        ((g) C40279a.this.f146667g).mo65745b(this.f146694b);
                    }
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public i(Context context, List<BottomItem> list) {
            this.f146686a = list;
            this.f146687b = context;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f146686a.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            return C40279a.this.new e(LayoutInflater.from(this.f146687b).inflate(C8207R.layout.option_window_item_view, (ViewGroup) null));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
            NBSActionInstrumentation.setRowTagForList(holder, position);
            BottomItem bottomItem = (BottomItem) C40279a.this.f146665e.get(position);
            if (holder instanceof e) {
                e eVar = (e) holder;
                if (bottomItem.getTextColor() != -1) {
                    eVar.f146682a.setTextColor(bottomItem.getTextColor());
                } else {
                    eVar.f146682a.setTextColor(this.f146687b.getResources().getColor(C8207R.color.color_333333));
                }
                eVar.f146682a.setText(bottomItem.getTitle());
                if (bottomItem.getLeft() != -1) {
                    eVar.f146683b.setCompoundDrawablesWithIntrinsicBounds(bottomItem.getLeft(), 0, 0, 0);
                    eVar.f146683b.setVisibility(0);
                } else {
                    eVar.f146683b.setVisibility(8);
                }
                if (bottomItem.getRight() != -1) {
                    eVar.f146684c.setCompoundDrawablesWithIntrinsicBounds(bottomItem.getRight(), 0, 0, 0);
                    eVar.f146684c.setVisibility(0);
                } else {
                    eVar.f146684c.setVisibility(8);
                }
                if (bottomItem.getLeft() != bottomItem.getRight()) {
                    if (bottomItem.getLeft() == -1) {
                        eVar.f146683b.setCompoundDrawablesWithIntrinsicBounds(bottomItem.getRight(), 0, 0, 0);
                        eVar.f146683b.setVisibility(4);
                    } else {
                        eVar.f146684c.setCompoundDrawablesWithIntrinsicBounds(bottomItem.getLeft(), 0, 0, 0);
                        eVar.f146684c.setVisibility(4);
                    }
                }
                if (C40279a.this.f146670j.size() > 0) {
                    if (C40279a.this.f146670j.get(position)) {
                        if (C40279a.this.f146672l == -1) {
                            eVar.f146682a.setTextColor(this.f146687b.getResources().getColor(C8207R.color.chaoxing_blue));
                        } else {
                            eVar.f146682a.setTextColor(C40279a.this.f146672l);
                        }
                    } else {
                        eVar.f146682a.setTextColor(this.f146687b.getResources().getColor(C8207R.color.color_333333));
                    }
                }
                eVar.f146683b.setOnClickListener(new a(bottomItem));
                eVar.f146684c.setOnClickListener(new b(bottomItem));
                holder.itemView.setOnClickListener(new c(position, bottomItem));
            }
        }
    }

    /* renamed from: B */
    public void m163557B(Context context, List<BottomItem> items, String title, boolean focusable) {
        m163558C(context, items, title, focusable, null);
    }

    /* renamed from: i */
    public void m163559i(Context context, List<String> items) {
        m163561k(context, items, null, false);
    }

    /* renamed from: j */
    public void m163560j(Context context, List<String> items, String title) {
        m163561k(context, items, title, false);
    }

    /* renamed from: l */
    public void m163562l(Context context, List<String> items, boolean focusable) {
        m163561k(context, items, null, focusable);
    }

    /* renamed from: A */
    public void m163556A(View v11, int gravity, int x11, int y11) {
        this.f146661a.showAtLocation(v11, gravity, x11, y11);
        this.f146666f.notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: C */
    public void m163558C(Context context, List<BottomItem> items, String title, boolean focusable, PopupWindow.OnDismissListener dismissListener) {
        this.f146669i = focusable;
        this.f146665e.clear();
        this.f146665e.addAll(items);
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.bottom_options_window_view, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(C8207R.id.menu);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1, true);
        this.f146661a = popupWindow;
        popupWindow.setSoftInputMode(16);
        this.f146661a.setOutsideTouchable(true);
        this.f146661a.setBackgroundDrawable(new BitmapDrawable());
        this.f146661a.setFocusable(true);
        this.f146661a.setOutsideTouchable(true);
        if (dismissListener != null) {
            this.f146661a.setOnDismissListener(dismissListener);
        }
        if (Build.VERSION.SDK_INT > 29 && (context instanceof InterfaceC2930m) && (context instanceof LifecycleOwner)) {
            a aVar = new a(viewFindViewById, viewFindViewById.getPaddingBottom());
            LiveData<InterfaceC2930m.a> liveDataMo4115L0 = ((InterfaceC2930m) context).mo4115L0();
            if (liveDataMo4115L0 != null) {
                liveDataMo4115L0.observe((LifecycleOwner) context, aVar);
            }
            this.f146661a.setClippingEnabled(false);
            this.f146661a.setOnDismissListener(new b(dismissListener, context, aVar));
        }
        this.f146664d = (SwipeRecyclerView) viewInflate.findViewById(C8207R.id.rv_options);
        this.f146662b = viewInflate.findViewById(C8207R.id.ll_title);
        this.f146663c = (TextView) viewInflate.findViewById(C8207R.id.tv_title);
        if (C26117w.m106867s(title)) {
            this.f146662b.setVisibility(8);
        } else {
            this.f146662b.setVisibility(0);
            this.f146663c.setText(title);
        }
        viewInflate.findViewById(C8207R.id.tv_cancel).setOnClickListener(new c());
        viewInflate.findViewById(C8207R.id.rlpop).setOnClickListener(new d());
        this.f146664d.setLayoutManager(new LinearLayoutManager(context));
        i iVar = new i(context, this.f146665e);
        this.f146666f = iVar;
        this.f146664d.setAdapter(iVar);
    }

    /* renamed from: k */
    public void m163561k(Context context, List<String> items, String title, boolean focusable) {
        if (items != null) {
            ArrayList arrayList = new ArrayList();
            for (String str : items) {
                BottomItem bottomItem = new BottomItem();
                bottomItem.setTitle(str);
                arrayList.add(bottomItem);
            }
            m163557B(context, arrayList, title, focusable);
        }
    }

    /* renamed from: m */
    public void m163563m() {
        PopupWindow popupWindow = this.f146661a;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.f146661a.dismiss();
    }

    /* renamed from: n */
    public RecyclerView.Adapter<RecyclerView.ViewHolder> m163564n() {
        return this.f146666f;
    }

    /* renamed from: o */
    public List<BottomItem> m163565o() {
        return this.f146665e;
    }

    /* renamed from: p */
    public PopupWindow m163566p() {
        return this.f146661a;
    }

    /* renamed from: q */
    public boolean m163567q() {
        return this.f146671k;
    }

    /* renamed from: r */
    public boolean m163568r() {
        return this.f146661a.isShowing();
    }

    /* renamed from: s */
    public void m163569s(List<BottomItem> items) {
        if (items != null) {
            this.f146665e.clear();
            this.f146665e.addAll(items);
            i iVar = this.f146666f;
            if (iVar != null) {
                iVar.notifyDataSetChanged();
            }
        }
    }

    /* renamed from: t */
    public void m163570t(boolean autoDismiss) {
        this.f146671k = autoDismiss;
    }

    /* renamed from: u */
    public void m163571u(Context context, int resId) {
        PopupWindow popupWindow = this.f146661a;
        if (popupWindow != null) {
            popupWindow.setBackgroundDrawable(context.getResources().getDrawable(resId));
        }
    }

    /* renamed from: v */
    public void m163572v(int position) {
        this.f146670j.clear();
        this.f146670j.put(position, true);
        this.f146666f.notifyDataSetChanged();
    }

    /* renamed from: w */
    public void m163573w(f onOptionsClickedListener) {
        this.f146668h = onOptionsClickedListener;
    }

    /* renamed from: x */
    public void m163574x(h onOptionsClickedListener) {
        this.f146667g = onOptionsClickedListener;
    }

    /* renamed from: y */
    public void m163575y(int selectColor) {
        this.f146672l = selectColor;
    }

    /* renamed from: z */
    public void m163576z(View v11) {
        this.f146661a.showAtLocation(v11, 80, 0, 0);
        this.f146666f.notifyDataSetChanged();
    }
}
