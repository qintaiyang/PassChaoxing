package com.chaoxing.aivoiceui.p176ui.chat.panel.writing;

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
import com.chaoxing.aicore.data.AiWritingRequire;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.chat.panel.writing.ViewOnTouchListenerC5540a;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.writing.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ViewOnTouchListenerC5540a implements View.OnTouchListener {

    /* renamed from: a */
    public View f16555a;

    /* renamed from: b */
    public b f16556b;

    /* renamed from: c */
    public PopupWindow f16557c;

    /* renamed from: d */
    public final int f16558d;

    /* renamed from: e */
    public final int f16559e;

    /* renamed from: f */
    public final int f16560f;

    /* renamed from: g */
    public final Rect f16561g = new Rect();

    /* renamed from: h */
    public AiWritingRequire f16562h;

    /* renamed from: i */
    public d f16563i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.writing.a$b */
    public class b extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

        /* renamed from: a */
        public final List<String> f16564a;

        /* renamed from: b */
        public int f16565b;

        public b() {
            this.f16564a = new ArrayList();
            this.f16565b = -1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f16564a.size();
        }

        /* renamed from: o */
        public final void m18136o(c cVar, int i9) {
            final String str = this.f16564a.get(i9);
            cVar.f16567a.setText(str);
            cVar.f16567a.setTextColor(this.f16565b == i9 ? -16737793 : -13421773);
            cVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: y7.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewOnTouchListenerC5540a.b.m18135n(this.f24278a, str, view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i9) {
            return new c(LayoutInflater.from(viewGroup.getContext()).inflate(C5421R.layout.cxai_item_writing_option, viewGroup, false));
        }

        /* renamed from: p */
        public void m18137p(List<String> list) {
            this.f16564a.clear();
            if (list != null) {
                this.f16564a.addAll(list);
            }
            notifyDataSetChanged();
        }

        /* renamed from: q */
        public void m18138q(int i9) {
            this.f16565b = i9;
        }

        /* renamed from: n */
        public static /* synthetic */ void m18135n(b bVar, String str, View view) {
            bVar.getClass();
            NBSActionInstrumentation.onClickEventEnter(view);
            ViewOnTouchListenerC5540a.this.m18131g(str);
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i9) {
            NBSActionInstrumentation.setRowTagForList(viewHolder, i9);
            if (viewHolder instanceof c) {
                m18136o((c) viewHolder, i9);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.writing.a$d */
    public interface d {
        /* renamed from: a */
        void mo18139a(AiWritingRequire aiWritingRequire, String str);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.writing.a$c */
    public static class c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f16567a;

        public c(@NonNull View view) {
            super(view);
            this.f16567a = (TextView) view.findViewById(C5421R.id.tv_option);
        }
    }

    /* renamed from: b */
    public final int[] m18126b(View view) {
        this.f16555a.measure(0, 0);
        int measuredWidth = this.f16555a.getMeasuredWidth();
        int measuredHeight = this.f16555a.getMeasuredHeight();
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i9 = iArr[0];
        int i10 = iArr[1];
        int measuredWidth2 = i9 - ((measuredWidth / 2) - (view.getMeasuredWidth() / 2));
        int i11 = this.f16558d;
        if (measuredWidth2 < i11) {
            measuredWidth2 = i11;
        } else {
            int i12 = measuredWidth2 + measuredWidth;
            int i13 = this.f16559e;
            if (i12 > i13) {
                measuredWidth2 = i13 - measuredWidth;
            }
        }
        return new int[]{measuredWidth2, (i10 - this.f16560f) - measuredHeight};
    }

    /* renamed from: c */
    public void m18127c() {
        this.f16557c.dismiss();
    }

    /* renamed from: e */
    public final void m18129e(Context context) {
        PopupWindow popupWindow = new PopupWindow(context);
        this.f16557c = popupWindow;
        popupWindow.setContentView(this.f16555a);
        this.f16557c.setAnimationStyle(C5421R.style.cxai_anim_pop_writing_option);
        this.f16557c.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#00000000")));
        this.f16557c.setFocusable(false);
        this.f16557c.setOutsideTouchable(true);
        this.f16557c.setWidth(-2);
        this.f16557c.setHeight(-2);
        this.f16557c.setTouchInterceptor(this);
    }

    /* renamed from: f */
    public boolean m18130f() {
        return this.f16557c.isShowing();
    }

    /* renamed from: g */
    public final void m18131g(String str) {
        AiWritingRequire aiWritingRequire = this.f16562h;
        if (aiWritingRequire != null && aiWritingRequire.getOptions() != null) {
            int iIndexOf = this.f16562h.getOptions().indexOf(str);
            this.f16562h.setSelectedPos(iIndexOf);
            this.f16556b.m18138q(iIndexOf);
            this.f16556b.notifyDataSetChanged();
        }
        d dVar = this.f16563i;
        if (dVar != null) {
            dVar.mo18139a(this.f16562h, str);
        }
    }

    /* renamed from: h */
    public final void m18132h(View view) {
        view.getDrawingRect(this.f16561g);
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        Rect rect = this.f16561g;
        int i9 = iArr[0];
        rect.left = i9;
        int i10 = iArr[1];
        rect.top = i10;
        rect.right += i9;
        rect.bottom += i10;
    }

    /* renamed from: i */
    public void m18133i(d dVar) {
        this.f16563i = dVar;
    }

    public ViewOnTouchListenerC5540a(Context context) {
        Size sizeM15545b = C5134e.m15545b(C5134e.m15548e(context));
        int iM15540a = (int) C5133d.m15540a(context, 15.0f);
        this.f16558d = iM15540a;
        this.f16559e = sizeM15545b.getWidth() - iM15540a;
        this.f16560f = (int) C5133d.m15540a(context, 4.0f);
        m18128d(context);
        m18129e(context);
    }

    /* renamed from: d */
    public final void m18128d(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C5421R.layout.cxai_window_writing_option, (ViewGroup) null);
        this.f16555a = viewInflate;
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(C5421R.id.rv_option);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        b bVar = new b();
        this.f16556b = bVar;
        recyclerView.setAdapter(bVar);
    }

    /* renamed from: j */
    public void m18134j(View view, AiWritingRequire aiWritingRequire) {
        m18132h(view);
        this.f16562h = aiWritingRequire;
        this.f16556b.m18138q(aiWritingRequire.getSelectedPos());
        this.f16556b.m18137p(aiWritingRequire.getOptions());
        int[] iArrM18126b = m18126b(view);
        this.f16557c.showAtLocation(view, 0, iArrM18126b[0], iArrM18126b[1]);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 4 && !this.f16557c.isFocusable()) {
            return this.f16561g.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
        }
        return false;
    }
}
