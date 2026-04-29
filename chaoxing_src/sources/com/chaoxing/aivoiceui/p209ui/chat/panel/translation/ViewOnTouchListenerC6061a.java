package com.chaoxing.aivoiceui.p209ui.chat.panel.translation;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aicommon.utils.C5660e;
import com.chaoxing.aicore.data.AiTranslationData;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.chat.panel.translation.ViewOnTouchListenerC6061a;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.translation.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ViewOnTouchListenerC6061a implements View.OnTouchListener {

    /* renamed from: a */
    public View f18256a;

    /* renamed from: b */
    public c f18257b;

    /* renamed from: c */
    public PopupWindow f18258c;

    /* renamed from: d */
    public final int f18259d;

    /* renamed from: e */
    public final int f18260e;

    /* renamed from: f */
    public final int f18261f;

    /* renamed from: g */
    public final Rect f18262g = new Rect();

    /* renamed from: h */
    public boolean f18263h;

    /* renamed from: i */
    public b f18264i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.translation.a$b */
    public interface b {
        /* renamed from: a */
        void mo21341a(String str, boolean z11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.translation.a$c */
    public class c extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

        /* renamed from: a */
        public final List<String> f18265a;

        /* renamed from: b */
        public int f18266b;

        public c() {
            this.f18265a = new ArrayList();
            this.f18266b = -1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f18265a.size();
        }

        /* renamed from: o */
        public final void m21343o(d dVar, int i11) {
            final String str = this.f18265a.get(i11);
            dVar.f18268a.setText(str);
            dVar.f18268a.setTextColor(this.f18266b == i11 ? -16737793 : -13421773);
            dVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: x7.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewOnTouchListenerC6061a.c.m21342n(this.f150055a, str, view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
            return new d(LayoutInflater.from(viewGroup.getContext()).inflate(C5947R.layout.cxai_item_writing_option, viewGroup, false));
        }

        /* renamed from: p */
        public void m21344p(List<String> list) {
            this.f18265a.clear();
            if (list != null) {
                this.f18265a.addAll(list);
            }
            notifyDataSetChanged();
        }

        /* renamed from: q */
        public void m21345q(int i11) {
            this.f18266b = i11;
        }

        /* renamed from: n */
        public static /* synthetic */ void m21342n(c cVar, String str, View view) {
            cVar.getClass();
            NBSActionInstrumentation.onClickEventEnter(view);
            ViewOnTouchListenerC6061a.this.m21337g(str);
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
            NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
            if (viewHolder instanceof d) {
                m21343o((d) viewHolder, i11);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.translation.a$d */
    public static class d extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f18268a;

        public d(@NonNull View view) {
            super(view);
            this.f18268a = (TextView) view.findViewById(C5947R.id.tv_option);
        }
    }

    /* renamed from: b */
    public final int[] m21332b(View view) {
        this.f18256a.measure(0, 0);
        int measuredWidth = this.f18256a.getMeasuredWidth();
        int measuredHeight = this.f18256a.getMeasuredHeight();
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i11 = iArr[0];
        int i12 = iArr[1];
        int measuredWidth2 = i11 - ((measuredWidth / 2) - (view.getMeasuredWidth() / 2));
        int i13 = this.f18259d;
        if (measuredWidth2 < i13) {
            measuredWidth2 = i13;
        } else {
            int i14 = measuredWidth2 + measuredWidth;
            int i15 = this.f18260e;
            if (i14 > i15) {
                measuredWidth2 = i15 - measuredWidth;
            }
        }
        return new int[]{measuredWidth2, (i12 - this.f18261f) - measuredHeight};
    }

    /* renamed from: c */
    public void m21333c() {
        this.f18258c.dismiss();
    }

    /* renamed from: e */
    public final void m21335e(Context context) {
        PopupWindow popupWindow = new PopupWindow(context);
        this.f18258c = popupWindow;
        popupWindow.setContentView(this.f18256a);
        this.f18258c.setAnimationStyle(C5947R.style.cxai_anim_pop_writing_option);
        this.f18258c.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#00000000")));
        this.f18258c.setFocusable(false);
        this.f18258c.setOutsideTouchable(true);
        this.f18258c.setWidth(-2);
        this.f18258c.setHeight(-2);
        this.f18258c.setTouchInterceptor(this);
    }

    /* renamed from: f */
    public boolean m21336f() {
        return this.f18258c.isShowing();
    }

    /* renamed from: g */
    public final void m21337g(String str) {
        b bVar = this.f18264i;
        if (bVar != null) {
            bVar.mo21341a(str, this.f18263h);
        }
    }

    /* renamed from: h */
    public final void m21338h(View view) {
        view.getDrawingRect(this.f18262g);
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        Rect rect = this.f18262g;
        int i11 = iArr[0];
        rect.left = i11;
        int i12 = iArr[1];
        rect.top = i12;
        rect.right += i11;
        rect.bottom += i12;
    }

    /* renamed from: i */
    public void m21339i(b bVar) {
        this.f18264i = bVar;
    }

    /* renamed from: j */
    public void m21340j(View view, AiTranslationData aiTranslationData, boolean z11) {
        this.f18263h = z11;
        m21338h(view);
        if (z11) {
            this.f18257b.m21345q(aiTranslationData.getFromPos());
            this.f18257b.m21344p(aiTranslationData.getTrans_from());
        } else {
            this.f18257b.m21345q(aiTranslationData.getToPos());
            this.f18257b.m21344p(aiTranslationData.getTrans_to());
        }
        int[] iArrM21332b = m21332b(view);
        this.f18258c.showAtLocation(view, 0, iArrM21332b[0], iArrM21332b[1]);
    }

    public ViewOnTouchListenerC6061a(Context context) {
        Size sizeM18815b = C5660e.m18815b(C5660e.m18818e(context));
        int iM18810a = (int) C5659d.m18810a(context, 15.0f);
        this.f18259d = iM18810a;
        this.f18260e = sizeM18815b.getWidth() - iM18810a;
        this.f18261f = (int) C5659d.m18810a(context, 4.0f);
        m21334d(context);
        m21335e(context);
    }

    /* renamed from: d */
    public final void m21334d(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C5947R.layout.cxai_window_writing_option, (ViewGroup) null);
        this.f18256a = viewInflate;
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(C5947R.id.rv_option);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        c cVar = new c();
        this.f18257b = cVar;
        recyclerView.setAdapter(cVar);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 4 && !this.f18258c.isFocusable()) {
            return this.f18262g.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
        }
        return false;
    }
}
