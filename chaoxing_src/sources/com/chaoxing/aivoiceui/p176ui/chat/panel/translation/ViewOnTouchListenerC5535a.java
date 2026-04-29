package com.chaoxing.aivoiceui.p176ui.chat.panel.translation;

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
import com.chaoxing.aicommon.utils.C5133d;
import com.chaoxing.aicommon.utils.C5134e;
import com.chaoxing.aicore.data.AiTranslationData;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.chat.panel.translation.ViewOnTouchListenerC5535a;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.translation.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ViewOnTouchListenerC5535a implements View.OnTouchListener {

    /* renamed from: a */
    public View f16529a;

    /* renamed from: b */
    public c f16530b;

    /* renamed from: c */
    public PopupWindow f16531c;

    /* renamed from: d */
    public final int f16532d;

    /* renamed from: e */
    public final int f16533e;

    /* renamed from: f */
    public final int f16534f;

    /* renamed from: g */
    public final Rect f16535g = new Rect();

    /* renamed from: h */
    public boolean f16536h;

    /* renamed from: i */
    public b f16537i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.translation.a$b */
    public interface b {
        /* renamed from: a */
        void mo18091a(String str, boolean z9);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.translation.a$c */
    public class c extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

        /* renamed from: a */
        public final List<String> f16538a;

        /* renamed from: b */
        public int f16539b;

        public c() {
            this.f16538a = new ArrayList();
            this.f16539b = -1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f16538a.size();
        }

        /* renamed from: o */
        public final void m18093o(d dVar, int i9) {
            final String str = this.f16538a.get(i9);
            dVar.f16541a.setText(str);
            dVar.f16541a.setTextColor(this.f16539b == i9 ? -16737793 : -13421773);
            dVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: x7.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewOnTouchListenerC5535a.c.m18092n(this.f23826a, str, view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i9) {
            return new d(LayoutInflater.from(viewGroup.getContext()).inflate(C5421R.layout.cxai_item_writing_option, viewGroup, false));
        }

        /* renamed from: p */
        public void m18094p(List<String> list) {
            this.f16538a.clear();
            if (list != null) {
                this.f16538a.addAll(list);
            }
            notifyDataSetChanged();
        }

        /* renamed from: q */
        public void m18095q(int i9) {
            this.f16539b = i9;
        }

        /* renamed from: n */
        public static /* synthetic */ void m18092n(c cVar, String str, View view) {
            cVar.getClass();
            NBSActionInstrumentation.onClickEventEnter(view);
            ViewOnTouchListenerC5535a.this.m18087g(str);
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i9) {
            NBSActionInstrumentation.setRowTagForList(viewHolder, i9);
            if (viewHolder instanceof d) {
                m18093o((d) viewHolder, i9);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.translation.a$d */
    public static class d extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f16541a;

        public d(@NonNull View view) {
            super(view);
            this.f16541a = (TextView) view.findViewById(C5421R.id.tv_option);
        }
    }

    /* renamed from: b */
    public final int[] m18082b(View view) {
        this.f16529a.measure(0, 0);
        int measuredWidth = this.f16529a.getMeasuredWidth();
        int measuredHeight = this.f16529a.getMeasuredHeight();
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i9 = iArr[0];
        int i10 = iArr[1];
        int measuredWidth2 = i9 - ((measuredWidth / 2) - (view.getMeasuredWidth() / 2));
        int i11 = this.f16532d;
        if (measuredWidth2 < i11) {
            measuredWidth2 = i11;
        } else {
            int i12 = measuredWidth2 + measuredWidth;
            int i13 = this.f16533e;
            if (i12 > i13) {
                measuredWidth2 = i13 - measuredWidth;
            }
        }
        return new int[]{measuredWidth2, (i10 - this.f16534f) - measuredHeight};
    }

    /* renamed from: c */
    public void m18083c() {
        this.f16531c.dismiss();
    }

    /* renamed from: e */
    public final void m18085e(Context context) {
        PopupWindow popupWindow = new PopupWindow(context);
        this.f16531c = popupWindow;
        popupWindow.setContentView(this.f16529a);
        this.f16531c.setAnimationStyle(C5421R.style.cxai_anim_pop_writing_option);
        this.f16531c.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#00000000")));
        this.f16531c.setFocusable(false);
        this.f16531c.setOutsideTouchable(true);
        this.f16531c.setWidth(-2);
        this.f16531c.setHeight(-2);
        this.f16531c.setTouchInterceptor(this);
    }

    /* renamed from: f */
    public boolean m18086f() {
        return this.f16531c.isShowing();
    }

    /* renamed from: g */
    public final void m18087g(String str) {
        b bVar = this.f16537i;
        if (bVar != null) {
            bVar.mo18091a(str, this.f16536h);
        }
    }

    /* renamed from: h */
    public final void m18088h(View view) {
        view.getDrawingRect(this.f16535g);
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        Rect rect = this.f16535g;
        int i9 = iArr[0];
        rect.left = i9;
        int i10 = iArr[1];
        rect.top = i10;
        rect.right += i9;
        rect.bottom += i10;
    }

    /* renamed from: i */
    public void m18089i(b bVar) {
        this.f16537i = bVar;
    }

    /* renamed from: j */
    public void m18090j(View view, AiTranslationData aiTranslationData, boolean z9) {
        this.f16536h = z9;
        m18088h(view);
        if (z9) {
            this.f16530b.m18095q(aiTranslationData.getFromPos());
            this.f16530b.m18094p(aiTranslationData.getTrans_from());
        } else {
            this.f16530b.m18095q(aiTranslationData.getToPos());
            this.f16530b.m18094p(aiTranslationData.getTrans_to());
        }
        int[] iArrM18082b = m18082b(view);
        this.f16531c.showAtLocation(view, 0, iArrM18082b[0], iArrM18082b[1]);
    }

    public ViewOnTouchListenerC5535a(Context context) {
        Size sizeM15545b = C5134e.m15545b(C5134e.m15548e(context));
        int iM15540a = (int) C5133d.m15540a(context, 15.0f);
        this.f16532d = iM15540a;
        this.f16533e = sizeM15545b.getWidth() - iM15540a;
        this.f16534f = (int) C5133d.m15540a(context, 4.0f);
        m18084d(context);
        m18085e(context);
    }

    /* renamed from: d */
    public final void m18084d(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C5421R.layout.cxai_window_writing_option, (ViewGroup) null);
        this.f16529a = viewInflate;
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(C5421R.id.rv_option);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        c cVar = new c();
        this.f16530b = cVar;
        recyclerView.setAdapter(cVar);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 4 && !this.f16531c.isFocusable()) {
            return this.f16535g.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
        }
        return false;
    }
}
