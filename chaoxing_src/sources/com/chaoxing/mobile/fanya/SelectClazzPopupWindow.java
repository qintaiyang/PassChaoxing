package com.chaoxing.mobile.fanya;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.view.ClazzItem;
import com.chaoxing.mobile.fanya.view.SelectClazzAdapter;
import com.chaoxing.mobile.widget.StiffSearchBar;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.List;
import m30.InterfaceC37621c;
import rw.C39620a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SelectClazzPopupWindow {

    /* renamed from: a */
    public PopupWindow f42103a;

    /* renamed from: b */
    public SwipeRecyclerView f42104b;

    /* renamed from: c */
    public View f42105c;

    /* renamed from: d */
    public TextView f42106d;

    /* renamed from: e */
    public List<ClazzItem> f42107e = new ArrayList();

    /* renamed from: f */
    public SelectClazzAdapter f42108f;

    /* renamed from: g */
    public InterfaceC12254f f42109g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ListType {
        TYPE_LIST,
        TYPE_GRID_LIST,
        TYPE_ADD_CLAZZ
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.SelectClazzPopupWindow$a */
    public class ViewOnClickListenerC12249a implements View.OnClickListener {
        public ViewOnClickListenerC12249a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (SelectClazzPopupWindow.this.f42109g != null) {
                SelectClazzPopupWindow.this.f42109g.mo47270a();
            }
            SelectClazzPopupWindow.this.m47263e();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.SelectClazzPopupWindow$b */
    public class C12250b implements InterfaceC37621c {

        /* renamed from: a */
        public final /* synthetic */ List f42111a;

        public C12250b(final List val$items) {
            this.f42111a = val$items;
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View view, int adapterPosition) {
            ClazzItem clazzItem = (ClazzItem) this.f42111a.get(adapterPosition);
            clazzItem.setSelect(true);
            SelectClazzPopupWindow.this.f42108f.notifyDataSetChanged();
            if (SelectClazzPopupWindow.this.f42109g != null) {
                SelectClazzPopupWindow.this.f42109g.mo47272c(clazzItem);
            }
            SelectClazzPopupWindow.this.m47263e();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.SelectClazzPopupWindow$c */
    public class ViewOnClickListenerC12251c implements View.OnClickListener {
        public ViewOnClickListenerC12251c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (SelectClazzPopupWindow.this.f42109g != null) {
                SelectClazzPopupWindow.this.f42109g.mo47271b();
            }
            SelectClazzPopupWindow.this.m47263e();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.SelectClazzPopupWindow$d */
    public class ViewOnClickListenerC12252d implements View.OnClickListener {
        public ViewOnClickListenerC12252d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            SelectClazzPopupWindow.this.m47263e();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.SelectClazzPopupWindow$e */
    public class C12253e implements PopupWindow.OnDismissListener {
        public C12253e() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            SelectClazzPopupWindow.this.m47263e();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.SelectClazzPopupWindow$f */
    public interface InterfaceC12254f {
        /* renamed from: a */
        void mo47270a();

        /* renamed from: b */
        void mo47271b();

        /* renamed from: c */
        void mo47272c(ClazzItem item);

        void onDismiss();
    }

    /* renamed from: c */
    public void m47261c(Context context, List<ClazzItem> items) throws Resources.NotFoundException {
        m47262d(context, items, -1, ListType.TYPE_LIST.ordinal());
    }

    /* renamed from: d */
    public void m47262d(Context context, List<ClazzItem> items, int width, int listType) throws Resources.NotFoundException {
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.pw_course_select_clazz, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, width, -2, true);
        this.f42103a = popupWindow;
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        this.f42103a.setFocusable(true);
        this.f42103a.setOutsideTouchable(false);
        this.f42104b = (SwipeRecyclerView) viewInflate.findViewById(C8207R.id.rv_clazz);
        View viewFindViewById = viewInflate.findViewById(C8207R.id.rl_new_clazz);
        this.f42105c = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f42106d = (TextView) viewInflate.findViewById(C8207R.id.create_course);
        SpannableString spannableString = new SpannableString("  " + context.getResources().getString(C8207R.string.create_class_title));
        Drawable drawable = context.getResources().getDrawable(C8207R.drawable.ic_course_new_clazz);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        spannableString.setSpan(new ImageSpan(drawable, 1), 0, 1, 17);
        this.f42106d.setText(spannableString);
        this.f42105c.setOnClickListener(new ViewOnClickListenerC12249a());
        View viewFindViewById2 = viewInflate.findViewById(C8207R.id.view);
        StiffSearchBar stiffSearchBar = new StiffSearchBar(context);
        this.f42104b.m131410c(stiffSearchBar);
        if (items.isEmpty()) {
            stiffSearchBar.m93833a();
        } else {
            stiffSearchBar.m93833a();
        }
        if (listType == ListType.TYPE_LIST.ordinal()) {
            this.f42104b.setLayoutManager(new LinearLayoutManager(context));
            this.f42105c.setVisibility(0);
        } else if (listType == ListType.TYPE_GRID_LIST.ordinal()) {
            this.f42104b.setLayoutManager(new GridLayoutManager(context, 3));
            this.f42105c.setVisibility(8);
        }
        this.f42108f = new SelectClazzAdapter(context, this.f42107e, listType);
        this.f42104b.setOnItemClickListener(new C12250b(items));
        stiffSearchBar.setOnClickListener(new ViewOnClickListenerC12251c());
        viewFindViewById2.setOnClickListener(new ViewOnClickListenerC12252d());
        this.f42103a.setOnDismissListener(new C12253e());
        this.f42104b.setAdapter(this.f42108f);
        if (items.isEmpty()) {
            return;
        }
        this.f42107e.clear();
        this.f42107e.addAll(items);
        this.f42108f.notifyDataSetChanged();
    }

    /* renamed from: e */
    public void m47263e() {
        PopupWindow popupWindow = this.f42103a;
        if (popupWindow == null || !popupWindow.isShowing()) {
            InterfaceC12254f interfaceC12254f = this.f42109g;
            if (interfaceC12254f != null) {
                interfaceC12254f.onDismiss();
                return;
            }
            return;
        }
        InterfaceC12254f interfaceC12254f2 = this.f42109g;
        if (interfaceC12254f2 != null) {
            interfaceC12254f2.onDismiss();
        }
        this.f42103a.dismiss();
    }

    /* renamed from: f */
    public boolean m47264f() {
        PopupWindow popupWindow = this.f42103a;
        if (popupWindow == null) {
            return false;
        }
        return popupWindow.isShowing();
    }

    /* renamed from: g */
    public void m47265g() {
        SelectClazzAdapter selectClazzAdapter = this.f42108f;
        if (selectClazzAdapter != null) {
            selectClazzAdapter.notifyDataSetChanged();
        }
    }

    /* renamed from: h */
    public void m47266h(List<ClazzItem> items) {
        if (items != null) {
            this.f42107e.clear();
            this.f42107e.addAll(items);
            SelectClazzAdapter selectClazzAdapter = this.f42108f;
            if (selectClazzAdapter != null) {
                selectClazzAdapter.notifyDataSetChanged();
            }
        }
    }

    /* renamed from: i */
    public void m47267i(Context context, int resId) {
        PopupWindow popupWindow = this.f42103a;
        if (popupWindow != null) {
            popupWindow.setBackgroundDrawable(context.getResources().getDrawable(resId));
        }
    }

    /* renamed from: j */
    public void m47268j(InterfaceC12254f onItemOptionsListener) {
        this.f42109g = onItemOptionsListener;
    }

    /* renamed from: k */
    public void m47269k(Activity context, View v11) {
        C39620a.m160853a(this.f42103a, v11);
    }
}
