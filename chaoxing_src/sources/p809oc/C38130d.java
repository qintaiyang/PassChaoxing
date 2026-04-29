package p809oc;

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
import com.chaoxing.imageeditlibrary.C7489R;
import com.chaoxing.imageeditlibrary.editimage.view.BottomItem;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import p045b9.InterfaceC2930m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: oc.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C38130d {

    /* renamed from: a */
    public PopupWindow f140785a;

    /* renamed from: b */
    public SwipeRecyclerView f140786b;

    /* renamed from: d */
    public h f140788d;

    /* renamed from: e */
    public g f140789e;

    /* renamed from: f */
    public f f140790f;

    /* renamed from: c */
    public List<BottomItem> f140787c = new ArrayList();

    /* renamed from: g */
    public boolean f140791g = false;

    /* renamed from: h */
    public SparseBooleanArray f140792h = new SparseBooleanArray();

    /* renamed from: i */
    public boolean f140793i = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: oc.d$a */
    public class a implements Observer<InterfaceC2930m.a> {

        /* renamed from: a */
        public final /* synthetic */ View f140794a;

        /* renamed from: b */
        public final /* synthetic */ int f140795b;

        public a(View view, int i11) {
            this.f140794a = view;
            this.f140795b = i11;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable InterfaceC2930m.a aVar) {
            View view = this.f140794a;
            view.setPadding(view.getPaddingLeft(), this.f140794a.getPaddingTop(), this.f140794a.getPaddingRight(), this.f140795b + aVar.f2962a.bottom);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: oc.d$b */
    public class b implements PopupWindow.OnDismissListener {

        /* renamed from: a */
        public final /* synthetic */ Context f140797a;

        /* renamed from: b */
        public final /* synthetic */ Observer f140798b;

        public b(Context context, Observer observer) {
            this.f140797a = context;
            this.f140798b = observer;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            ((InterfaceC2930m) this.f140797a).mo4115L0().removeObserver(this.f140798b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: oc.d$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C38130d.this.f140785a.dismiss();
            if (C38130d.this.f140789e != null) {
                C38130d.this.f140789e.onCancel();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: oc.d$d */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C38130d.this.f140785a.dismiss();
            if (C38130d.this.f140789e != null) {
                C38130d.this.f140789e.onCancel();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: oc.d$e */
    public class e extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f140802a;

        /* renamed from: b */
        public ImageView f140803b;

        public e(View view) {
            super(view);
            this.f140802a = (TextView) view.findViewById(C7489R.id.tv_title);
            this.f140803b = (ImageView) view.findViewById(C7489R.id.iv_logo);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: oc.d$f */
    public interface f {
        /* renamed from: a */
        void m156991a(String str, int i11);

        /* renamed from: b */
        void m156992b(String str, int i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: oc.d$g */
    public interface g {
        /* renamed from: a */
        void mo28138a(BottomItem bottomItem);

        void onCancel();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: oc.d$h */
    public final class h extends RecyclerView.Adapter {

        /* renamed from: a */
        public List<BottomItem> f140805a;

        /* renamed from: b */
        public Context f140806b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: oc.d$h$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ int f140808a;

            /* renamed from: b */
            public final /* synthetic */ BottomItem f140809b;

            public a(int i11, BottomItem bottomItem) {
                this.f140808a = i11;
                this.f140809b = bottomItem;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                if (C38130d.this.f140793i) {
                    C38130d.this.f140785a.dismiss();
                }
                if (C38130d.this.f140789e != null) {
                    if (C38130d.this.f140791g) {
                        C38130d.this.f140792h.clear();
                        C38130d.this.f140792h.put(this.f140808a, true);
                    }
                    C38130d.this.f140789e.mo28138a(this.f140809b);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public h(Context context, List<BottomItem> list) {
            this.f140805a = list;
            this.f140806b = context;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f140805a.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
            return C38130d.this.new e(LayoutInflater.from(this.f140806b).inflate(C7489R.layout.image_edit_option_grid_item_view, (ViewGroup) null));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, @SuppressLint({"RecyclerView"}) int i11) {
            NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
            BottomItem bottomItem = (BottomItem) C38130d.this.f140787c.get(i11);
            if (viewHolder instanceof e) {
                e eVar = (e) viewHolder;
                if (bottomItem.getTextColor() != -1) {
                    eVar.f140802a.setTextColor(bottomItem.getTextColor());
                } else {
                    eVar.f140802a.setTextColor(this.f140806b.getResources().getColor(C7489R.color.image_edit_color_333333));
                }
                eVar.f140802a.setText(bottomItem.getTitle());
                if (C38130d.this.f140792h.size() > 0) {
                    if (C38130d.this.f140792h.get(i11)) {
                        eVar.f140802a.setTextColor(this.f140806b.getResources().getColor(C7489R.color.image_edit_chaoxing_blue));
                    } else {
                        eVar.f140802a.setTextColor(this.f140806b.getResources().getColor(C7489R.color.image_edit_color_333333));
                    }
                }
                eVar.f140803b.setImageResource(bottomItem.getIcon());
                viewHolder.itemView.setOnClickListener(new a(i11, bottomItem));
            }
        }
    }

    /* renamed from: g */
    public void m156974g(Context context, List<BottomItem> list) {
        if (C33960f.m137131g(list)) {
            return;
        }
        m156989v(context, list, "", false, list.size() < 5 ? list.size() : 5);
    }

    /* renamed from: h */
    public void m156975h(Context context, List<String> list, String str) {
        m156976i(context, list, str, false);
    }

    /* renamed from: j */
    public void m156977j(Context context, List<String> list, boolean z11) {
        m156976i(context, list, null, z11);
    }

    /* renamed from: i */
    public void m156976i(Context context, List<String> list, String str, boolean z11) {
        int size;
        C38130d c38130d;
        Context context2;
        String str2;
        boolean z12;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (String str3 : list) {
                BottomItem bottomItem = new BottomItem();
                bottomItem.setTitle(str3);
                arrayList.add(bottomItem);
            }
            if (arrayList.size() < 5) {
                size = arrayList.size();
                context2 = context;
                str2 = str;
                z12 = z11;
                c38130d = this;
            } else {
                size = 5;
                c38130d = this;
                context2 = context;
                str2 = str;
                z12 = z11;
            }
            c38130d.m156989v(context2, arrayList, str2, z12, size);
        }
    }

    /* renamed from: k */
    public void m156978k() {
        PopupWindow popupWindow = this.f140785a;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.f140785a.dismiss();
    }

    /* renamed from: l */
    public boolean m156979l() {
        return this.f140793i;
    }

    /* renamed from: m */
    public boolean m156980m() {
        return this.f140785a.isShowing();
    }

    /* renamed from: n */
    public void m156981n(List<BottomItem> list) {
        if (list != null) {
            this.f140787c.clear();
            this.f140787c.addAll(list);
            h hVar = this.f140788d;
            if (hVar != null) {
                hVar.notifyDataSetChanged();
            }
        }
    }

    /* renamed from: o */
    public void m156982o(boolean z11) {
        this.f140793i = z11;
    }

    /* renamed from: p */
    public void m156983p(Context context, int i11) {
        PopupWindow popupWindow = this.f140785a;
        if (popupWindow != null) {
            popupWindow.setBackgroundDrawable(context.getResources().getDrawable(i11));
        }
    }

    /* renamed from: q */
    public void m156984q(int i11) {
        this.f140792h.clear();
        this.f140792h.put(i11, true);
        this.f140788d.notifyDataSetChanged();
    }

    /* renamed from: r */
    public void m156985r(f fVar) {
        this.f140790f = fVar;
    }

    /* renamed from: s */
    public void m156986s(g gVar) {
        this.f140789e = gVar;
    }

    /* renamed from: t */
    public void m156987t(View view) {
        this.f140785a.showAtLocation(view, 80, 0, 0);
        this.f140788d.notifyDataSetChanged();
    }

    /* renamed from: u */
    public void m156988u(View view, int i11, int i12, int i13) {
        this.f140785a.showAtLocation(view, i11, i12, i13);
        this.f140788d.notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: v */
    public void m156989v(Context context, List<BottomItem> list, String str, boolean z11, int i11) {
        this.f140791g = z11;
        this.f140787c.clear();
        this.f140787c.addAll(list);
        View viewInflate = LayoutInflater.from(context).inflate(C7489R.layout.image_edit_grid_options_panel_view, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(C7489R.id.menu);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1, true);
        this.f140785a = popupWindow;
        popupWindow.setOutsideTouchable(true);
        this.f140785a.setBackgroundDrawable(new BitmapDrawable());
        this.f140785a.setFocusable(true);
        this.f140785a.setOutsideTouchable(true);
        if (Build.VERSION.SDK_INT > 29 && (context instanceof InterfaceC2930m) && (context instanceof LifecycleOwner)) {
            a aVar = new a(viewFindViewById, viewFindViewById.getPaddingBottom());
            ((InterfaceC2930m) context).mo4115L0().observe((LifecycleOwner) context, aVar);
            this.f140785a.setClippingEnabled(false);
            this.f140785a.setOnDismissListener(new b(context, aVar));
        }
        this.f140786b = (SwipeRecyclerView) viewInflate.findViewById(C7489R.id.rv_options);
        viewInflate.findViewById(C7489R.id.tv_cancel).setOnClickListener(new c());
        viewInflate.findViewById(C7489R.id.rlpop).setOnClickListener(new d());
        SwipeRecyclerView swipeRecyclerView = this.f140786b;
        if (i11 == 0) {
            i11 = 5;
        }
        swipeRecyclerView.setLayoutManager(new GridLayoutManager(context, i11));
        h hVar = new h(context, this.f140787c);
        this.f140788d = hVar;
        this.f140786b.setAdapter(hVar);
    }
}
