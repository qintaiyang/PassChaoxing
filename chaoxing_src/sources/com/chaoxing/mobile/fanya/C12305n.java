package com.chaoxing.mobile.fanya;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.GridLayoutManager;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.model.TaskItem;
import com.chaoxing.mobile.fanya.view.SelectTaskAdapter;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.List;
import rw.C39620a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.fanya.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12305n {

    /* renamed from: a */
    public PopupWindow f42245a;

    /* renamed from: b */
    public SwipeRecyclerView f42246b;

    /* renamed from: c */
    public List<TaskItem> f42247c = new ArrayList();

    /* renamed from: d */
    public SelectTaskAdapter f42248d;

    /* renamed from: e */
    public f f42249e;

    /* renamed from: f */
    public Activity f42250f;

    /* renamed from: g */
    public Bitmap f42251g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.n$a */
    public class a extends GridLayoutManager.SpanSizeLookup {
        public a() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int position) {
            int itemViewType = C12305n.this.f42248d.getItemViewType(position);
            return (itemViewType == TaskItem.ItemType.ITEM_TASK.ordinal() || itemViewType == TaskItem.ItemType.ITEM_COMMON_PANEL.ordinal()) ? 1 : 4;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.n$b */
    public class b implements SelectTaskAdapter.InterfaceC13250g {
        public b() {
        }

        @Override // com.chaoxing.mobile.fanya.view.SelectTaskAdapter.InterfaceC13250g
        /* renamed from: a */
        public void mo39206a() {
            if (C12305n.this.f42249e != null) {
                C12305n.this.f42249e.mo47499a();
            }
        }

        @Override // com.chaoxing.mobile.fanya.view.SelectTaskAdapter.InterfaceC13250g
        /* renamed from: b */
        public void mo39207b(int position) {
            if (C12305n.this.f42249e != null) {
                C12305n.this.f42249e.mo47500b((TaskItem) C12305n.this.f42247c.get(position));
            }
            C12305n.this.m47491f();
        }

        @Override // com.chaoxing.mobile.fanya.view.SelectTaskAdapter.InterfaceC13250g
        /* renamed from: c */
        public void mo39208c() {
            if (C12305n.this.f42249e != null) {
                C12305n.this.f42249e.mo47501c();
            }
            C12305n.this.m47491f();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.n$c */
    public class c implements PopupWindow.OnDismissListener {
        public c() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            C12305n.this.f42245a.setAnimationStyle(C25727R.anim.slide_alpha_out_top);
            C12305n.this.m47491f();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.n$d */
    public class d implements CToolbar.InterfaceC8173c {
        public d() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == toolbar.getLeftAction()) {
                C12305n.this.m47491f();
                C12305n.this.f42245a.setAnimationStyle(C25727R.anim.slide_alpha_out_top);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.n$e */
    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C12305n.this.m47491f();
            C12305n.this.f42245a.setAnimationStyle(C25727R.anim.slide_alpha_out_top);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.n$f */
    public interface f {
        /* renamed from: a */
        void mo47499a();

        /* renamed from: b */
        void mo47500b(TaskItem item);

        /* renamed from: c */
        void mo47501c();

        void onDismiss();
    }

    /* renamed from: e */
    public final Bitmap m47490e() {
        Bitmap bitmap = this.f42251g;
        if (bitmap != null && !bitmap.isRecycled()) {
            return this.f42251g;
        }
        Bitmap bitmapM47325c = C12266e.m47325c(this.f42250f);
        this.f42251g = Bitmap.createBitmap((int) (bitmapM47325c.getWidth() / 15.0f), (int) (bitmapM47325c.getHeight() / 15.0f), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(this.f42251g);
        canvas.scale(0.06666667f, 0.06666667f);
        Paint paint = new Paint();
        paint.setFlags(2);
        canvas.drawBitmap(bitmapM47325c, 0.0f, 0.0f, paint);
        try {
            this.f42251g = C12266e.m47323a(this.f42251g, (int) 60.0f, true);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return this.f42251g;
    }

    /* renamed from: f */
    public void m47491f() {
        PopupWindow popupWindow = this.f42245a;
        if (popupWindow == null || !popupWindow.isShowing()) {
            f fVar = this.f42249e;
            if (fVar != null) {
                fVar.onDismiss();
                return;
            }
            return;
        }
        f fVar2 = this.f42249e;
        if (fVar2 != null) {
            fVar2.onDismiss();
        }
        this.f42245a.dismiss();
    }

    /* renamed from: g */
    public boolean m47492g() {
        PopupWindow popupWindow = this.f42245a;
        if (popupWindow == null) {
            return false;
        }
        return popupWindow.isShowing();
    }

    /* renamed from: h */
    public void m47493h() {
        SelectTaskAdapter selectTaskAdapter = this.f42248d;
        if (selectTaskAdapter != null) {
            selectTaskAdapter.notifyDataSetChanged();
        }
    }

    /* renamed from: i */
    public void m47494i(Context context, int resId) {
        PopupWindow popupWindow = this.f42245a;
        if (popupWindow != null) {
            popupWindow.setBackgroundDrawable(context.getResources().getDrawable(resId));
        }
    }

    /* renamed from: j */
    public void m47495j(f onOptionsListener) {
        this.f42249e = onOptionsListener;
    }

    /* renamed from: k */
    public void m47496k(Activity context, View v11) {
        C39620a.m160853a(this.f42245a, v11);
    }

    /* renamed from: l */
    public void m47497l(Activity context, List<TaskItem> items, View v11) {
        this.f42250f = context;
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.pw_clazz_select_task, (ViewGroup) null);
        viewInflate.findViewById(C8207R.id.contentLayout);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1, true);
        this.f42245a = popupWindow;
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        this.f42246b = (SwipeRecyclerView) viewInflate.findViewById(C8207R.id.rv_task);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(context, 4);
        this.f42248d = new SelectTaskAdapter(context, this.f42247c);
        gridLayoutManager.setSpanSizeLookup(new a());
        this.f42246b.setLayoutManager(gridLayoutManager);
        this.f42248d.m50945t(new b());
        this.f42245a.setOnDismissListener(new c());
        CToolbar cToolbar = (CToolbar) viewInflate.findViewById(C8207R.id.toolBar);
        cToolbar.getBottomLine().setVisibility(8);
        cToolbar.setOnActionClickListener(new d());
        ((ImageView) viewInflate.findViewById(C8207R.id.iv_close)).setOnClickListener(new e());
        this.f42246b.setAdapter(this.f42248d);
        if (items != null && !items.isEmpty()) {
            this.f42247c.clear();
            this.f42247c.addAll(items);
            this.f42248d.notifyDataSetChanged();
        }
        this.f42245a.showAtLocation(v11, 80, 0, 0);
        this.f42245a.setAnimationStyle(C8207R.anim.slide_alpha_in_bottom);
    }

    /* renamed from: m */
    public void m47498m(List<TaskItem> list) {
        this.f42247c.clear();
        this.f42247c.addAll(list);
        this.f42248d.notifyDataSetChanged();
    }
}
