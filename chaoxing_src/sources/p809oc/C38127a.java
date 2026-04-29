package p809oc;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.imageeditlibrary.C7489R;
import com.chaoxing.imageeditlibrary.editimage.view.BottomItem;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.List;
import p045b9.InterfaceC2930m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: oc.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C38127a {

    /* renamed from: a */
    public PopupWindow f140748a;

    /* renamed from: b */
    public View f140749b;

    /* renamed from: c */
    public TextView f140750c;

    /* renamed from: d */
    public SwipeRecyclerView f140751d;

    /* renamed from: f */
    public h f140753f;

    /* renamed from: g */
    public g f140754g;

    /* renamed from: h */
    public f f140755h;

    /* renamed from: e */
    public List<BottomItem> f140752e = new ArrayList();

    /* renamed from: i */
    public boolean f140756i = false;

    /* renamed from: j */
    public SparseBooleanArray f140757j = new SparseBooleanArray();

    /* renamed from: k */
    public boolean f140758k = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: oc.a$a */
    public class a implements Observer<InterfaceC2930m.a> {

        /* renamed from: a */
        public final /* synthetic */ View f140759a;

        /* renamed from: b */
        public final /* synthetic */ int f140760b;

        public a(View view, int i11) {
            this.f140759a = view;
            this.f140760b = i11;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable InterfaceC2930m.a aVar) {
            View view = this.f140759a;
            view.setPadding(view.getPaddingLeft(), this.f140759a.getPaddingTop(), this.f140759a.getPaddingRight(), this.f140760b + aVar.f2962a.bottom);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: oc.a$b */
    public class b implements PopupWindow.OnDismissListener {

        /* renamed from: a */
        public final /* synthetic */ Context f140762a;

        /* renamed from: b */
        public final /* synthetic */ Observer f140763b;

        public b(Context context, Observer observer) {
            this.f140762a = context;
            this.f140763b = observer;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            ((InterfaceC2930m) this.f140762a).mo4115L0().removeObserver(this.f140763b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: oc.a$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C38127a.this.f140748a.dismiss();
            if (C38127a.this.f140754g != null) {
                C38127a.this.f140754g.onCancel();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: oc.a$d */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C38127a.this.f140748a.dismiss();
            if (C38127a.this.f140754g != null) {
                C38127a.this.f140754g.onCancel();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: oc.a$e */
    public class e extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f140767a;

        /* renamed from: b */
        public TextView f140768b;

        /* renamed from: c */
        public TextView f140769c;

        public e(View view) {
            super(view);
            this.f140767a = (TextView) view.findViewById(C7489R.id.tv_title);
            this.f140768b = (TextView) view.findViewById(C7489R.id.tv_left);
            this.f140769c = (TextView) view.findViewById(C7489R.id.tv_right);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: oc.a$f */
    public interface f {
        /* renamed from: a */
        void m156965a(String str, int i11);

        /* renamed from: b */
        void m156966b(String str, int i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: oc.a$g */
    public interface g {
        /* renamed from: a */
        void m156967a(String str);

        void onCancel();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: oc.a$h */
    public final class h extends RecyclerView.Adapter {

        /* renamed from: a */
        public List<BottomItem> f140771a;

        /* renamed from: b */
        public Context f140772b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: oc.a$h$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ BottomItem f140774a;

            public a(BottomItem bottomItem) {
                this.f140774a = bottomItem;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                if (C38127a.this.f140755h != null) {
                    C38127a.this.f140755h.m156965a(this.f140774a.getTitle(), this.f140774a.getLeft());
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: oc.a$h$b */
        public class b implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ BottomItem f140776a;

            public b(BottomItem bottomItem) {
                this.f140776a = bottomItem;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                if (C38127a.this.f140755h != null) {
                    C38127a.this.f140755h.m156966b(this.f140776a.getTitle(), this.f140776a.getRight());
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: oc.a$h$c */
        public class c implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ int f140778a;

            /* renamed from: b */
            public final /* synthetic */ BottomItem f140779b;

            public c(int i11, BottomItem bottomItem) {
                this.f140778a = i11;
                this.f140779b = bottomItem;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                if (C38127a.this.f140758k) {
                    C38127a.this.f140748a.dismiss();
                }
                if (C38127a.this.f140754g != null) {
                    if (C38127a.this.f140756i) {
                        C38127a.this.f140757j.clear();
                        C38127a.this.f140757j.put(this.f140778a, true);
                    }
                    C38127a.this.f140754g.m156967a(this.f140779b.getTitle());
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public h(Context context, List<BottomItem> list) {
            this.f140771a = list;
            this.f140772b = context;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f140771a.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
            return C38127a.this.new e(LayoutInflater.from(this.f140772b).inflate(C7489R.layout.image_edit_option_window_item_view, (ViewGroup) null));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, @SuppressLint({"RecyclerView"}) int i11) {
            NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
            BottomItem bottomItem = (BottomItem) C38127a.this.f140752e.get(i11);
            if (viewHolder instanceof e) {
                e eVar = (e) viewHolder;
                if (bottomItem.getTextColor() != -1) {
                    eVar.f140767a.setTextColor(bottomItem.getTextColor());
                } else {
                    eVar.f140767a.setTextColor(ContextCompat.getColor(this.f140772b, C7489R.color.image_edit_black));
                }
                eVar.f140767a.setText(bottomItem.getTitle());
                if (bottomItem.getLeft() != -1) {
                    eVar.f140768b.setCompoundDrawablesWithIntrinsicBounds(bottomItem.getLeft(), 0, 0, 0);
                    eVar.f140768b.setVisibility(0);
                } else {
                    eVar.f140768b.setVisibility(8);
                }
                if (bottomItem.getRight() != -1) {
                    eVar.f140769c.setCompoundDrawablesWithIntrinsicBounds(bottomItem.getRight(), 0, 0, 0);
                    eVar.f140769c.setVisibility(0);
                } else {
                    eVar.f140769c.setVisibility(8);
                }
                if (C38127a.this.f140757j.size() > 0) {
                    if (C38127a.this.f140757j.get(i11)) {
                        eVar.f140767a.setTextColor(ContextCompat.getColor(this.f140772b, C7489R.color.image_edit_chaoxing_blue));
                    } else {
                        eVar.f140767a.setTextColor(ContextCompat.getColor(this.f140772b, C7489R.color.image_edit_black));
                    }
                }
                eVar.f140768b.setOnClickListener(new a(bottomItem));
                eVar.f140769c.setOnClickListener(new b(bottomItem));
                viewHolder.itemView.setOnClickListener(new c(i11, bottomItem));
            }
        }
    }

    /* renamed from: h */
    public void m156948h(Context context, List<String> list) {
        m156950j(context, list, null, false);
    }

    /* renamed from: i */
    public void m156949i(Context context, List<String> list, String str) {
        m156950j(context, list, str, false);
    }

    /* renamed from: k */
    public void m156951k(Context context, List<String> list, boolean z11) {
        m156950j(context, list, null, z11);
    }

    /* renamed from: j */
    public void m156950j(Context context, List<String> list, String str, boolean z11) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (String str2 : list) {
                BottomItem bottomItem = new BottomItem();
                bottomItem.setTitle(str2);
                arrayList.add(bottomItem);
            }
            m156963w(context, arrayList, str, z11);
        }
    }

    /* renamed from: l */
    public void m156952l() {
        PopupWindow popupWindow = this.f140748a;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.f140748a.dismiss();
    }

    /* renamed from: m */
    public boolean m156953m() {
        return this.f140758k;
    }

    /* renamed from: n */
    public boolean m156954n() {
        return this.f140748a.isShowing();
    }

    /* renamed from: o */
    public void m156955o(List<BottomItem> list) {
        if (list != null) {
            this.f140752e.clear();
            this.f140752e.addAll(list);
            h hVar = this.f140753f;
            if (hVar != null) {
                hVar.notifyDataSetChanged();
            }
        }
    }

    /* renamed from: p */
    public void m156956p(boolean z11) {
        this.f140758k = z11;
    }

    /* renamed from: q */
    public void m156957q(Context context, int i11) {
        PopupWindow popupWindow = this.f140748a;
        if (popupWindow != null) {
            popupWindow.setBackgroundDrawable(context.getResources().getDrawable(i11));
        }
    }

    /* renamed from: r */
    public void m156958r(int i11) {
        this.f140757j.clear();
        this.f140757j.put(i11, true);
        this.f140753f.notifyDataSetChanged();
    }

    /* renamed from: s */
    public void m156959s(f fVar) {
        this.f140755h = fVar;
    }

    /* renamed from: t */
    public void m156960t(g gVar) {
        this.f140754g = gVar;
    }

    /* renamed from: u */
    public void m156961u(View view) {
        this.f140748a.showAtLocation(view, 80, 0, 0);
        this.f140753f.notifyDataSetChanged();
    }

    /* renamed from: v */
    public void m156962v(View view, int i11, int i12, int i13) {
        this.f140748a.showAtLocation(view, i11, i12, i13);
        this.f140753f.notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: w */
    public void m156963w(Context context, List<BottomItem> list, String str, boolean z11) {
        this.f140756i = z11;
        this.f140752e.clear();
        this.f140752e.addAll(list);
        View viewInflate = LayoutInflater.from(context).inflate(C7489R.layout.image_edit_bottom_options_window_view, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(C7489R.id.menu);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1, true);
        this.f140748a = popupWindow;
        popupWindow.setOutsideTouchable(true);
        this.f140748a.setBackgroundDrawable(new BitmapDrawable());
        this.f140748a.setFocusable(true);
        this.f140748a.setOutsideTouchable(true);
        if (Build.VERSION.SDK_INT > 29 && (context instanceof InterfaceC2930m) && (context instanceof LifecycleOwner)) {
            a aVar = new a(viewFindViewById, viewFindViewById.getPaddingBottom());
            ((InterfaceC2930m) context).mo4115L0().observe((LifecycleOwner) context, aVar);
            this.f140748a.setClippingEnabled(false);
            this.f140748a.setOnDismissListener(new b(context, aVar));
        }
        this.f140751d = (SwipeRecyclerView) viewInflate.findViewById(C7489R.id.rv_options);
        this.f140749b = viewInflate.findViewById(C7489R.id.ll_title);
        this.f140750c = (TextView) viewInflate.findViewById(C7489R.id.tv_title);
        if (TextUtils.isEmpty(str)) {
            this.f140749b.setVisibility(8);
        } else {
            this.f140749b.setVisibility(0);
            this.f140750c.setText(str);
        }
        viewInflate.findViewById(C7489R.id.tv_cancel).setOnClickListener(new c());
        viewInflate.findViewById(C7489R.id.rlpop).setOnClickListener(new d());
        this.f140751d.setLayoutManager(new LinearLayoutManager(context));
        h hVar = new h(context, this.f140752e);
        this.f140753f = hVar;
        this.f140751d.setAdapter(hVar);
    }
}
