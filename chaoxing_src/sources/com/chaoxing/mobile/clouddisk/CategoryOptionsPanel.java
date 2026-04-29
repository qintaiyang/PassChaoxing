package com.chaoxing.mobile.clouddisk;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.bean.CategoryOption;
import com.chaoxing.mobile.clouddisk.p219ui.CloudFragment;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import ie.C33960f;
import java.util.ArrayList;
import m30.InterfaceC37621c;
import rw.C39620a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CategoryOptionsPanel implements View.OnClickListener, PopupWindow.OnDismissListener {

    /* renamed from: a */
    public PopupWindow f34856a;

    /* renamed from: b */
    public InterfaceC10270e f34857b;

    /* renamed from: c */
    public InterfaceC10271f f34858c;

    /* renamed from: d */
    public int f34859d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static class OptionsAdapter extends RecyclerView.Adapter {

        /* renamed from: a */
        public int f34860a = 100;

        /* renamed from: b */
        public int f34861b = 1;

        /* renamed from: c */
        public String f34862c;

        /* renamed from: d */
        public ArrayList<CategoryOption> f34863d;

        /* renamed from: e */
        public Context f34864e;

        /* renamed from: f */
        public LayoutInflater f34865f;

        /* renamed from: g */
        public int f34866g;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.clouddisk.CategoryOptionsPanel$OptionsAdapter$a */
        public class C10264a extends RecyclerView.ViewHolder {
            public C10264a(View convertView) {
                super(convertView);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.clouddisk.CategoryOptionsPanel$OptionsAdapter$b */
        public static class C10265b extends RecyclerView.ViewHolder {

            /* renamed from: a */
            public TextView f34868a;

            /* renamed from: b */
            public ImageView f34869b;

            public C10265b(View itemView) {
                super(itemView);
                this.f34868a = (TextView) itemView.findViewById(C8207R.id.tv_option);
                this.f34869b = (ImageView) itemView.findViewById(C8207R.id.iv_icon);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f34863d.size();
        }

        /* renamed from: o */
        public final CategoryOption m39221o(int position) {
            return this.f34863d.get(position);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            return viewType == this.f34861b ? new C10265b(this.f34865f.inflate(C8207R.layout.item_category_option, (ViewGroup) null)) : new C10264a(this.f34865f.inflate(C8207R.layout.item_category_option_divider, (ViewGroup) null));
        }

        /* renamed from: p */
        public final void m39222p(C10265b holder, CategoryOption item) {
            if (this.f34866g == CloudFragment.CLOUD_TYPE.TYPE_PERSONAL_CLOUD.ordinal() || this.f34866g == CloudFragment.CLOUD_TYPE.TYPE_MIRROR_PERSONAL_CLOUD.ordinal()) {
                holder.f34869b.setVisibility(0);
                if (C26117w.m106852d(item.getTitle(), this.f34864e.getString(C8207R.string.cloud_category_ppt))) {
                    holder.f34869b.setImageResource(C8207R.drawable.ic_category_ppt);
                } else if (C26117w.m106852d(item.getTitle(), this.f34864e.getString(C8207R.string.cloud_category_word))) {
                    holder.f34869b.setImageResource(C8207R.drawable.ic_category_word);
                } else if (C26117w.m106852d(item.getTitle(), this.f34864e.getString(C8207R.string.cloud_category_excel))) {
                    holder.f34869b.setImageResource(C8207R.drawable.ic_category_excel);
                } else if (C26117w.m106852d(item.getTitle(), this.f34864e.getString(C8207R.string.cloud_category_pdf))) {
                    holder.f34869b.setImageResource(C8207R.drawable.ic_category_pdf);
                } else if (C26117w.m106852d(item.getTitle(), this.f34864e.getString(C8207R.string.cloud_category_image))) {
                    holder.f34869b.setImageResource(C8207R.drawable.ic_category_imgage);
                } else if (C26117w.m106852d(item.getTitle(), this.f34864e.getString(C8207R.string.cloud_category_video))) {
                    holder.f34869b.setImageResource(C8207R.drawable.ic_category_video);
                } else if (C26117w.m106852d(item.getTitle(), this.f34864e.getString(C8207R.string.cloud_category_music))) {
                    holder.f34869b.setImageResource(C8207R.drawable.ic_category_music);
                } else if (C26117w.m106852d(item.getTitle(), this.f34864e.getString(C8207R.string.cloud_category_zip))) {
                    holder.f34869b.setImageResource(C8207R.drawable.ic_category_zip);
                } else if (C26117w.m106852d(item.getTitle(), this.f34864e.getString(C8207R.string.cloud_category_epub))) {
                    holder.f34869b.setImageResource(C8207R.drawable.ic_category_epub);
                } else if (C26117w.m106852d(item.getTitle(), this.f34864e.getString(C8207R.string.cloud_category_apk))) {
                    holder.f34869b.setImageResource(C8207R.drawable.ic_category_apk);
                } else if (C26117w.m106852d(item.getTitle(), this.f34864e.getString(C8207R.string.cloud_category_special))) {
                    holder.f34869b.setImageResource(C8207R.drawable.ic_category_special);
                } else if (C26117w.m106852d(item.getTitle(), this.f34864e.getString(C8207R.string.cloud_category_qikan))) {
                    holder.f34869b.setImageResource(C8207R.drawable.ic_category_qikan);
                } else if (C26117w.m106852d(item.getTitle(), this.f34864e.getString(C8207R.string.cloud_category_newspaper))) {
                    holder.f34869b.setImageResource(C8207R.drawable.ic_category_newspaper);
                } else if (C26117w.m106852d(item.getTitle(), this.f34864e.getString(C8207R.string.cloud_category_note))) {
                    holder.f34869b.setImageResource(C8207R.drawable.ic_category_note);
                } else if (C26117w.m106852d(item.getTitle(), this.f34864e.getString(C8207R.string.cloud_category_topic))) {
                    holder.f34869b.setImageResource(C8207R.drawable.ic_category_topic);
                } else if (C26117w.m106852d(item.getTitle(), this.f34864e.getString(C8207R.string.cloud_category_tiku))) {
                    holder.f34869b.setImageResource(C8207R.drawable.ic_category_tiku);
                } else if (C26117w.m106852d(item.getTitle(), this.f34864e.getString(C8207R.string.cloud_category_other))) {
                    holder.f34869b.setImageResource(C8207R.drawable.ic_category_other);
                } else {
                    holder.f34869b.setVisibility(8);
                }
            } else {
                holder.f34869b.setVisibility(8);
                holder.f34868a.setBackgroundResource(C8207R.drawable.bg_cccccc_circle_6_select_style);
            }
            holder.f34868a.setText(item.getTitle());
        }

        public OptionsAdapter(Context context, String selectItem, ArrayList<CategoryOption> options, int yunPanType) {
            this.f34862c = selectItem;
            this.f34863d = options;
            this.f34864e = context;
            this.f34866g = yunPanType;
            this.f34865f = LayoutInflater.from(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int position) {
            if (m39221o(position).getOptionId() == 100) {
                return this.f34860a;
            }
            return this.f34861b;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
            NBSActionInstrumentation.setRowTagForList(holder, position);
            if (holder instanceof C10265b) {
                m39222p((C10265b) holder, m39221o(position));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.CategoryOptionsPanel$a */
    public class ViewOnClickListenerC10266a implements View.OnClickListener {
        public ViewOnClickListenerC10266a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CategoryOptionsPanel.this.f34856a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.CategoryOptionsPanel$b */
    public class C10267b extends GridLayoutManager.SpanSizeLookup {
        public C10267b() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int position) {
            if (CategoryOptionsPanel.this.f34859d == CloudFragment.CLOUD_TYPE.TYPE_PERSONAL_CLOUD.ordinal() || CategoryOptionsPanel.this.f34859d == CloudFragment.CLOUD_TYPE.TYPE_MIRROR_PERSONAL_CLOUD.ordinal()) {
                return (position == 4 || position == 13) ? 4 : 1;
            }
            return 1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.CategoryOptionsPanel$c */
    public class C10268c implements InterfaceC37621c {

        /* renamed from: a */
        public final /* synthetic */ OptionsAdapter f34872a;

        public C10268c(final OptionsAdapter val$optionsAdapter) {
            this.f34872a = val$optionsAdapter;
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View view, int position) {
            CategoryOption categoryOptionM39221o = this.f34872a.m39221o(position);
            if (CategoryOptionsPanel.this.f34857b == null || !C33960f.m137137m(categoryOptionM39221o.getTitle())) {
                return;
            }
            CategoryOptionsPanel.this.f34857b.mo39224a(categoryOptionM39221o.getTitle(), this.f34872a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.CategoryOptionsPanel$d */
    public interface InterfaceC10269d {
        /* renamed from: a */
        void m39223a(View view, int position);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.CategoryOptionsPanel$e */
    public interface InterfaceC10270e {
        /* renamed from: a */
        void mo39224a(String item, OptionsAdapter adapter);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.CategoryOptionsPanel$f */
    public interface InterfaceC10271f {
        /* renamed from: a */
        void mo39225a();
    }

    /* renamed from: d */
    public void m39215d() {
        PopupWindow popupWindow = this.f34856a;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.f34856a.dismiss();
    }

    /* renamed from: e */
    public boolean m39216e() {
        PopupWindow popupWindow = this.f34856a;
        if (popupWindow != null) {
            return popupWindow.isShowing();
        }
        return false;
    }

    /* renamed from: f */
    public void m39217f(InterfaceC10270e onItemOperateListener) {
        this.f34857b = onItemOperateListener;
    }

    /* renamed from: g */
    public void m39218g(InterfaceC10271f onWindowDismissListener) {
        this.f34858c = onWindowDismissListener;
    }

    /* renamed from: h */
    public void m39219h(Activity context, View parent, ArrayList<CategoryOption> items, String selectItem) {
        if (items == null || items.isEmpty()) {
            return;
        }
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.pw_category_options_panel, (ViewGroup) null);
        viewInflate.setOnClickListener(new ViewOnClickListenerC10266a());
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) viewInflate.findViewById(C8207R.id.gv_panel);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(context, 4);
        gridLayoutManager.setSpanSizeLookup(new C10267b());
        swipeRecyclerView.setLayoutManager(gridLayoutManager);
        OptionsAdapter optionsAdapter = new OptionsAdapter(context, selectItem, items, this.f34859d);
        swipeRecyclerView.setOnItemClickListener(new C10268c(optionsAdapter));
        swipeRecyclerView.setAdapter(optionsAdapter);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -2, true);
        this.f34856a = popupWindow;
        popupWindow.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#66000000")));
        this.f34856a.setOutsideTouchable(true);
        this.f34856a.setOnDismissListener(this);
        C39620a.m160853a(this.f34856a, parent);
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        InterfaceC10271f interfaceC10271f = this.f34858c;
        if (interfaceC10271f != null) {
            interfaceC10271f.mo39225a();
        }
    }

    public CategoryOptionsPanel(int yunPanType) {
        this.f34859d = yunPanType;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.btn_dismiss) {
            this.f34856a.dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
