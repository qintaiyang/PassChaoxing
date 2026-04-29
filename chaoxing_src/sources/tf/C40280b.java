package tf;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.view.BottomItem;
import com.chaoxing.mobile.group.bean.LearnCommMenu;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.List;
import p045b9.InterfaceC2930m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tf.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40280b {

    /* renamed from: a */
    public Context f146696a;

    /* renamed from: b */
    public PopupWindow f146697b;

    /* renamed from: c */
    public View f146698c;

    /* renamed from: d */
    public TextView f146699d;

    /* renamed from: e */
    public SwipeRecyclerView f146700e;

    /* renamed from: g */
    public h f146702g;

    /* renamed from: h */
    public g f146703h;

    /* renamed from: i */
    public f f146704i;

    /* renamed from: f */
    public List<Parcelable> f146701f = new ArrayList();

    /* renamed from: j */
    public boolean f146705j = false;

    /* renamed from: k */
    public SparseBooleanArray f146706k = new SparseBooleanArray();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tf.b$a */
    public class a implements Observer<InterfaceC2930m.a> {

        /* renamed from: a */
        public final /* synthetic */ View f146707a;

        /* renamed from: b */
        public final /* synthetic */ int f146708b;

        public a(final View val$menu, final int val$paddingBottom) {
            this.f146707a = val$menu;
            this.f146708b = val$paddingBottom;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable InterfaceC2930m.a insets) {
            View view = this.f146707a;
            view.setPadding(view.getPaddingLeft(), this.f146707a.getPaddingTop(), this.f146707a.getPaddingRight(), this.f146708b + insets.f2962a.bottom);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tf.b$b */
    public class b implements PopupWindow.OnDismissListener {

        /* renamed from: a */
        public final /* synthetic */ Context f146710a;

        /* renamed from: b */
        public final /* synthetic */ Observer f146711b;

        public b(final Context val$context, final Observer val$observer) {
            this.f146710a = val$context;
            this.f146711b = val$observer;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            ((InterfaceC2930m) this.f146710a).mo4115L0().removeObserver(this.f146711b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: tf.b$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C40280b.this.f146697b.dismiss();
            if (C40280b.this.f146703h != null) {
                C40280b.this.f146703h.onCancel();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: tf.b$d */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C40280b.this.f146697b.dismiss();
            if (C40280b.this.f146703h != null) {
                C40280b.this.f146703h.onCancel();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tf.b$e */
    public class e extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f146715a;

        /* renamed from: b */
        public ImageView f146716b;

        public e(View view) {
            super(view);
            this.f146715a = (TextView) view.findViewById(C8207R.id.tv_title);
            this.f146716b = (ImageView) view.findViewById(C8207R.id.tv_left);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tf.b$f */
    public interface f {
        /* renamed from: a */
        void m163597a(String title, int left);

        /* renamed from: b */
        void m163598b(String title, int right);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tf.b$g */
    public interface g {
        /* renamed from: a */
        void mo92536a(Parcelable item);

        void onCancel();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: tf.b$h */
    public final class h extends RecyclerView.Adapter {

        /* renamed from: a */
        public List<Parcelable> f146718a;

        /* renamed from: b */
        public Context f146719b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: tf.b$h$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ int f146721a;

            /* renamed from: b */
            public final /* synthetic */ LearnCommMenu f146722b;

            public a(final int val$position, final LearnCommMenu val$item) {
                this.f146721a = val$position;
                this.f146722b = val$item;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                C40280b.this.f146697b.dismiss();
                if (C40280b.this.f146703h != null) {
                    if (C40280b.this.f146705j) {
                        C40280b.this.f146706k.clear();
                        C40280b.this.f146706k.put(this.f146721a, true);
                    }
                    C40280b.this.f146703h.mo92536a(this.f146722b);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public h(Context context, List<Parcelable> list) {
            this.f146718a = list;
            this.f146719b = context;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f146718a.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            return C40280b.this.new e(LayoutInflater.from(this.f146719b).inflate(C8207R.layout.option_window_item_viewnew, (ViewGroup) null));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
            NBSActionInstrumentation.setRowTagForList(holder, position);
            Parcelable parcelable = (Parcelable) C40280b.this.f146701f.get(position);
            if (parcelable instanceof LearnCommMenu) {
                LearnCommMenu learnCommMenu = (LearnCommMenu) parcelable;
                if (holder instanceof e) {
                    e eVar = (e) holder;
                    eVar.f146715a.setTextColor(this.f146719b.getResources().getColor(C8207R.color.color_333333));
                    eVar.f146715a.setText(learnCommMenu.getShowName());
                    if (!TextUtils.isEmpty(learnCommMenu.getLogoUrl())) {
                        ComponentCallbacks2C5403c.m17354E(C40280b.this.f146696a).mo17592t().load(learnCommMenu.getLogoUrl()).m17547m1(eVar.f146716b);
                    }
                    if (C40280b.this.f146706k.size() > 0) {
                        if (C40280b.this.f146706k.get(position)) {
                            eVar.f146715a.setTextColor(this.f146719b.getResources().getColor(C8207R.color.chaoxing_blue));
                        } else {
                            eVar.f146715a.setTextColor(this.f146719b.getResources().getColor(C8207R.color.color_333333));
                        }
                    }
                    holder.itemView.setOnClickListener(new a(position, learnCommMenu));
                }
            }
        }
    }

    /* renamed from: g */
    public void m163584g(Context context, List<Parcelable> items) {
        this.f146696a = context;
        m163585h(context, items, null, false);
    }

    /* renamed from: h */
    public void m163585h(Context context, List<Parcelable> items, String title, boolean focusable) {
        if (items != null) {
            m163595r(context, items, title, focusable);
        }
    }

    /* renamed from: i */
    public void m163586i() {
        PopupWindow popupWindow = this.f146697b;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.f146697b.dismiss();
    }

    /* renamed from: j */
    public boolean m163587j() {
        return this.f146697b.isShowing();
    }

    /* renamed from: k */
    public void m163588k(List<BottomItem> items) {
        if (items != null) {
            this.f146701f.clear();
            this.f146701f.addAll(items);
            h hVar = this.f146702g;
            if (hVar != null) {
                hVar.notifyDataSetChanged();
            }
        }
    }

    /* renamed from: l */
    public void m163589l(Context context, int resId) {
        PopupWindow popupWindow = this.f146697b;
        if (popupWindow != null) {
            popupWindow.setBackgroundDrawable(context.getResources().getDrawable(resId));
        }
    }

    /* renamed from: m */
    public void m163590m(int position) {
        this.f146706k.clear();
        this.f146706k.put(position, true);
        this.f146702g.notifyDataSetChanged();
    }

    /* renamed from: n */
    public void m163591n(f onOptionsClickedListener) {
        this.f146704i = onOptionsClickedListener;
    }

    /* renamed from: o */
    public void m163592o(g onOptionsClickedListener) {
        this.f146703h = onOptionsClickedListener;
    }

    /* renamed from: p */
    public void m163593p(View v11) {
        this.f146697b.showAtLocation(v11, 80, 0, 0);
        this.f146702g.notifyDataSetChanged();
    }

    /* renamed from: q */
    public void m163594q(View v11, int gravity, int x11, int y11) {
        this.f146697b.showAtLocation(v11, gravity, x11, y11);
        this.f146702g.notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: r */
    public void m163595r(Context context, List<Parcelable> items, String title, boolean focusable) {
        this.f146705j = focusable;
        this.f146701f.clear();
        this.f146701f.addAll(items);
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.bottom_options_window_viewnew, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(C8207R.id.menu);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1, true);
        this.f146697b = popupWindow;
        popupWindow.setSoftInputMode(16);
        this.f146697b.setOutsideTouchable(true);
        this.f146697b.setBackgroundDrawable(new BitmapDrawable());
        this.f146697b.setFocusable(true);
        this.f146697b.setOutsideTouchable(true);
        if (Build.VERSION.SDK_INT > 29 && (context instanceof InterfaceC2930m) && (context instanceof LifecycleOwner)) {
            a aVar = new a(viewFindViewById, viewFindViewById.getPaddingBottom());
            ((InterfaceC2930m) context).mo4115L0().observe((LifecycleOwner) context, aVar);
            this.f146697b.setClippingEnabled(false);
            this.f146697b.setOnDismissListener(new b(context, aVar));
        }
        this.f146700e = (SwipeRecyclerView) viewInflate.findViewById(C8207R.id.rv_options);
        this.f146698c = viewInflate.findViewById(C8207R.id.ll_title);
        this.f146699d = (TextView) viewInflate.findViewById(C8207R.id.tv_title);
        if (C26117w.m106867s(title)) {
            this.f146698c.setVisibility(8);
        } else {
            this.f146698c.setVisibility(0);
            this.f146699d.setText(title);
        }
        viewInflate.findViewById(C8207R.id.tv_cancel).setOnClickListener(new c());
        viewInflate.findViewById(C8207R.id.rlpop).setOnClickListener(new d());
        this.f146700e.setLayoutManager(new LinearLayoutManager(context));
        h hVar = new h(context, this.f146701f);
        this.f146702g = hVar;
        this.f146700e.setAdapter(hVar);
    }
}
