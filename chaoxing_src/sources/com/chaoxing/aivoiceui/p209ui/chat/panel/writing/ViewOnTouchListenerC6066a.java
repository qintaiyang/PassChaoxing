package com.chaoxing.aivoiceui.p209ui.chat.panel.writing;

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
import com.chaoxing.aicore.data.AiWritingRequire;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.chat.panel.writing.ViewOnTouchListenerC6066a;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.writing.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ViewOnTouchListenerC6066a implements View.OnTouchListener {

    /* renamed from: a */
    public View f18282a;

    /* renamed from: b */
    public b f18283b;

    /* renamed from: c */
    public PopupWindow f18284c;

    /* renamed from: d */
    public final int f18285d;

    /* renamed from: e */
    public final int f18286e;

    /* renamed from: f */
    public final int f18287f;

    /* renamed from: g */
    public final Rect f18288g = new Rect();

    /* renamed from: h */
    public AiWritingRequire f18289h;

    /* renamed from: i */
    public d f18290i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.writing.a$b */
    public class b extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

        /* renamed from: a */
        public final List<String> f18291a;

        /* renamed from: b */
        public int f18292b;

        public b() {
            this.f18291a = new ArrayList();
            this.f18292b = -1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f18291a.size();
        }

        /* renamed from: o */
        public final void m21386o(c cVar, int i11) {
            final String str = this.f18291a.get(i11);
            cVar.f18294a.setText(str);
            cVar.f18294a.setTextColor(this.f18292b == i11 ? -16737793 : -13421773);
            cVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: y7.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewOnTouchListenerC6066a.b.m21385n(this.f151023a, str, view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
            return new c(LayoutInflater.from(viewGroup.getContext()).inflate(C5947R.layout.cxai_item_writing_option, viewGroup, false));
        }

        /* renamed from: p */
        public void m21387p(List<String> list) {
            this.f18291a.clear();
            if (list != null) {
                this.f18291a.addAll(list);
            }
            notifyDataSetChanged();
        }

        /* renamed from: q */
        public void m21388q(int i11) {
            this.f18292b = i11;
        }

        /* renamed from: n */
        public static /* synthetic */ void m21385n(b bVar, String str, View view) {
            bVar.getClass();
            NBSActionInstrumentation.onClickEventEnter(view);
            ViewOnTouchListenerC6066a.this.m21381g(str);
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
            NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
            if (viewHolder instanceof c) {
                m21386o((c) viewHolder, i11);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.writing.a$d */
    public interface d {
        /* renamed from: a */
        void mo21389a(AiWritingRequire aiWritingRequire, String str);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.writing.a$c */
    public static class c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f18294a;

        public c(@NonNull View view) {
            super(view);
            this.f18294a = (TextView) view.findViewById(C5947R.id.tv_option);
        }
    }

    /* renamed from: b */
    public final int[] m21376b(View view) {
        this.f18282a.measure(0, 0);
        int measuredWidth = this.f18282a.getMeasuredWidth();
        int measuredHeight = this.f18282a.getMeasuredHeight();
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i11 = iArr[0];
        int i12 = iArr[1];
        int measuredWidth2 = i11 - ((measuredWidth / 2) - (view.getMeasuredWidth() / 2));
        int i13 = this.f18285d;
        if (measuredWidth2 < i13) {
            measuredWidth2 = i13;
        } else {
            int i14 = measuredWidth2 + measuredWidth;
            int i15 = this.f18286e;
            if (i14 > i15) {
                measuredWidth2 = i15 - measuredWidth;
            }
        }
        return new int[]{measuredWidth2, (i12 - this.f18287f) - measuredHeight};
    }

    /* renamed from: c */
    public void m21377c() {
        this.f18284c.dismiss();
    }

    /* renamed from: e */
    public final void m21379e(Context context) {
        PopupWindow popupWindow = new PopupWindow(context);
        this.f18284c = popupWindow;
        popupWindow.setContentView(this.f18282a);
        this.f18284c.setAnimationStyle(C5947R.style.cxai_anim_pop_writing_option);
        this.f18284c.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#00000000")));
        this.f18284c.setFocusable(false);
        this.f18284c.setOutsideTouchable(true);
        this.f18284c.setWidth(-2);
        this.f18284c.setHeight(-2);
        this.f18284c.setTouchInterceptor(this);
    }

    /* renamed from: f */
    public boolean m21380f() {
        return this.f18284c.isShowing();
    }

    /* renamed from: g */
    public final void m21381g(String str) {
        AiWritingRequire aiWritingRequire = this.f18289h;
        if (aiWritingRequire != null && aiWritingRequire.getOptions() != null) {
            int iIndexOf = this.f18289h.getOptions().indexOf(str);
            this.f18289h.setSelectedPos(iIndexOf);
            this.f18283b.m21388q(iIndexOf);
            this.f18283b.notifyDataSetChanged();
        }
        d dVar = this.f18290i;
        if (dVar != null) {
            dVar.mo21389a(this.f18289h, str);
        }
    }

    /* renamed from: h */
    public final void m21382h(View view) {
        view.getDrawingRect(this.f18288g);
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        Rect rect = this.f18288g;
        int i11 = iArr[0];
        rect.left = i11;
        int i12 = iArr[1];
        rect.top = i12;
        rect.right += i11;
        rect.bottom += i12;
    }

    /* renamed from: i */
    public void m21383i(d dVar) {
        this.f18290i = dVar;
    }

    public ViewOnTouchListenerC6066a(Context context) {
        Size sizeM18815b = C5660e.m18815b(C5660e.m18818e(context));
        int iM18810a = (int) C5659d.m18810a(context, 15.0f);
        this.f18285d = iM18810a;
        this.f18286e = sizeM18815b.getWidth() - iM18810a;
        this.f18287f = (int) C5659d.m18810a(context, 4.0f);
        m21378d(context);
        m21379e(context);
    }

    /* renamed from: d */
    public final void m21378d(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C5947R.layout.cxai_window_writing_option, (ViewGroup) null);
        this.f18282a = viewInflate;
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(C5947R.id.rv_option);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        b bVar = new b();
        this.f18283b = bVar;
        recyclerView.setAdapter(bVar);
    }

    /* renamed from: j */
    public void m21384j(View view, AiWritingRequire aiWritingRequire) {
        m21382h(view);
        this.f18289h = aiWritingRequire;
        this.f18283b.m21388q(aiWritingRequire.getSelectedPos());
        this.f18283b.m21387p(aiWritingRequire.getOptions());
        int[] iArrM21376b = m21376b(view);
        this.f18284c.showAtLocation(view, 0, iArrM21376b[0], iArrM21376b[1]);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 4 && !this.f18284c.isFocusable()) {
            return this.f18288g.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
        }
        return false;
    }
}
