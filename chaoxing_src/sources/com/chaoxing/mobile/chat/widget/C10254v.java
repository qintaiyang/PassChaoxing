package com.chaoxing.mobile.chat.widget;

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
import com.chaoxing.mobile.fanya.C12266e;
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
/* renamed from: com.chaoxing.mobile.chat.widget.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10254v {

    /* renamed from: a */
    public PopupWindow f34795a;

    /* renamed from: b */
    public SwipeRecyclerView f34796b;

    /* renamed from: c */
    public List<TaskItem> f34797c = new ArrayList();

    /* renamed from: d */
    public SelectTaskAdapter f34798d;

    /* renamed from: e */
    public f f34799e;

    /* renamed from: f */
    public Activity f34800f;

    /* renamed from: g */
    public Bitmap f34801g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.v$a */
    public class a extends GridLayoutManager.SpanSizeLookup {
        public a() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int position) {
            int itemViewType = C10254v.this.f34798d.getItemViewType(position);
            return (itemViewType == TaskItem.ItemType.ITEM_TASK.ordinal() || itemViewType == TaskItem.ItemType.ITEM_COMMON_PANEL.ordinal()) ? 1 : 4;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.v$b */
    public class b implements SelectTaskAdapter.InterfaceC13250g {

        /* renamed from: a */
        public final /* synthetic */ List f34803a;

        public b(final List val$items) {
            this.f34803a = val$items;
        }

        @Override // com.chaoxing.mobile.fanya.view.SelectTaskAdapter.InterfaceC13250g
        /* renamed from: a */
        public void mo39206a() {
            if (C10254v.this.f34799e != null) {
                C10254v.this.f34799e.mo36506a();
            }
        }

        @Override // com.chaoxing.mobile.fanya.view.SelectTaskAdapter.InterfaceC13250g
        /* renamed from: b */
        public void mo39207b(int position) {
            if (C10254v.this.f34799e != null) {
                C10254v.this.f34799e.mo36507b((TaskItem) this.f34803a.get(position));
            }
            C10254v.this.m39198e();
        }

        @Override // com.chaoxing.mobile.fanya.view.SelectTaskAdapter.InterfaceC13250g
        /* renamed from: c */
        public void mo39208c() {
            if (C10254v.this.f34799e != null) {
                C10254v.this.f34799e.mo36508c();
            }
            C10254v.this.m39198e();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.v$c */
    public class c implements PopupWindow.OnDismissListener {
        public c() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            C10254v.this.f34795a.setAnimationStyle(C25727R.anim.slide_alpha_out_top);
            C10254v.this.m39198e();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.v$d */
    public class d implements CToolbar.InterfaceC8173c {
        public d() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == toolbar.getLeftAction()) {
                C10254v.this.m39198e();
                C10254v.this.f34795a.setAnimationStyle(C25727R.anim.slide_alpha_out_top);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.v$e */
    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C10254v.this.m39198e();
            C10254v.this.f34795a.setAnimationStyle(C25727R.anim.slide_alpha_out_top);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.v$f */
    public interface f {
        /* renamed from: a */
        void mo36506a();

        /* renamed from: b */
        void mo36507b(TaskItem item);

        /* renamed from: c */
        void mo36508c();

        void onDismiss();
    }

    /* renamed from: d */
    public final Bitmap m39197d() {
        Bitmap bitmap = this.f34801g;
        if (bitmap != null && !bitmap.isRecycled()) {
            return this.f34801g;
        }
        Bitmap bitmapM47325c = C12266e.m47325c(this.f34800f);
        this.f34801g = Bitmap.createBitmap((int) (bitmapM47325c.getWidth() / 15.0f), (int) (bitmapM47325c.getHeight() / 15.0f), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(this.f34801g);
        canvas.scale(0.06666667f, 0.06666667f);
        Paint paint = new Paint();
        paint.setFlags(2);
        canvas.drawBitmap(bitmapM47325c, 0.0f, 0.0f, paint);
        try {
            this.f34801g = C12266e.m47323a(this.f34801g, (int) 60.0f, true);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return this.f34801g;
    }

    /* renamed from: e */
    public void m39198e() {
        PopupWindow popupWindow = this.f34795a;
        if (popupWindow == null || !popupWindow.isShowing()) {
            f fVar = this.f34799e;
            if (fVar != null) {
                fVar.onDismiss();
                return;
            }
            return;
        }
        f fVar2 = this.f34799e;
        if (fVar2 != null) {
            fVar2.onDismiss();
        }
        this.f34795a.dismiss();
    }

    /* renamed from: f */
    public boolean m39199f() {
        PopupWindow popupWindow = this.f34795a;
        if (popupWindow == null) {
            return false;
        }
        return popupWindow.isShowing();
    }

    /* renamed from: g */
    public void m39200g() {
        SelectTaskAdapter selectTaskAdapter = this.f34798d;
        if (selectTaskAdapter != null) {
            selectTaskAdapter.notifyDataSetChanged();
        }
    }

    /* renamed from: h */
    public void m39201h(Context context, int resId) {
        PopupWindow popupWindow = this.f34795a;
        if (popupWindow != null) {
            popupWindow.setBackgroundDrawable(context.getResources().getDrawable(resId));
        }
    }

    /* renamed from: i */
    public void m39202i(f onOptionsListener) {
        this.f34799e = onOptionsListener;
    }

    /* renamed from: j */
    public void m39203j(Activity context, View v11) {
        C39620a.m160853a(this.f34795a, v11);
    }

    /* renamed from: k */
    public void m39204k(Activity context, List<TaskItem> items, View v11) {
        this.f34800f = context;
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.pw_chat_clazz_select_task, (ViewGroup) null);
        viewInflate.findViewById(C8207R.id.contentLayout);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1, true);
        this.f34795a = popupWindow;
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        this.f34795a.setFocusable(true);
        this.f34795a.setOutsideTouchable(false);
        this.f34796b = (SwipeRecyclerView) viewInflate.findViewById(C8207R.id.rv_task);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(context, 4);
        this.f34798d = new SelectTaskAdapter(context, this.f34797c);
        gridLayoutManager.setSpanSizeLookup(new a());
        this.f34796b.setLayoutManager(gridLayoutManager);
        this.f34798d.m50945t(new b(items));
        this.f34795a.setOnDismissListener(new c());
        CToolbar cToolbar = (CToolbar) viewInflate.findViewById(C8207R.id.toolBar);
        cToolbar.getBottomLine().setVisibility(8);
        cToolbar.setOnActionClickListener(new d());
        ((ImageView) viewInflate.findViewById(C8207R.id.iv_close)).setOnClickListener(new e());
        this.f34796b.setAdapter(this.f34798d);
        if (items != null && !items.isEmpty()) {
            this.f34797c.clear();
            this.f34797c.addAll(items);
            this.f34798d.notifyDataSetChanged();
        }
        this.f34795a.showAtLocation(v11, 80, 0, 0);
        this.f34795a.setAnimationStyle(C8207R.anim.slide_alpha_in_bottom);
    }

    /* renamed from: l */
    public void m39205l(List<TaskItem> list) {
        this.f34797c.clear();
        this.f34797c.addAll(list);
        this.f34798d.notifyDataSetChanged();
    }
}
