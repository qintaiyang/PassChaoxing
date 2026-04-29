package com.chaoxing.imageeditlibrary.editimage.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.chaoxing.imageeditlibrary.C7489R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MainColorSelectorView extends RelativeLayout {

    /* renamed from: a */
    public View f24229a;

    /* renamed from: b */
    public View f24230b;

    /* renamed from: c */
    public View f24231c;

    /* renamed from: d */
    public View f24232d;

    /* renamed from: e */
    public View f24233e;

    /* renamed from: f */
    public View f24234f;

    /* renamed from: g */
    public View f24235g;

    /* renamed from: h */
    public Map<Integer, Integer> f24236h;

    /* renamed from: i */
    public View f24237i;

    /* renamed from: j */
    public InterfaceC7561c f24238j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.view.MainColorSelectorView$c */
    public interface InterfaceC7561c {
        /* renamed from: a */
        void mo28248a(int i11);
    }

    public MainColorSelectorView(Context context) {
        this(context, null);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.view.MainColorSelectorView$b */
    public class ViewOnClickListenerC7560b implements View.OnClickListener {
        public ViewOnClickListenerC7560b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (MainColorSelectorView.this.f24238j != null) {
                MainColorSelectorView.this.m28308d();
                int id2 = view.getId();
                view.setBackgroundResource(C7489R.drawable.image_edit_shape_range_bg);
                MainColorSelectorView.this.f24238j.mo28248a(((Integer) MainColorSelectorView.this.f24236h.get(Integer.valueOf(id2))).intValue());
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public MainColorSelectorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: d */
    public final void m28308d() {
        this.f24229a.setBackgroundResource(C7489R.color.image_edit_transparent);
        this.f24230b.setBackgroundResource(C7489R.color.image_edit_transparent);
        this.f24231c.setBackgroundResource(C7489R.color.image_edit_transparent);
        this.f24232d.setBackgroundResource(C7489R.color.image_edit_transparent);
        this.f24233e.setBackgroundResource(C7489R.color.image_edit_transparent);
        this.f24234f.setBackgroundResource(C7489R.color.image_edit_transparent);
        this.f24235g.setBackgroundResource(C7489R.color.image_edit_transparent);
        this.f24237i.setBackgroundResource(C7489R.color.image_edit_transparent);
    }

    /* renamed from: f */
    public final void m28310f() {
        this.f24236h.put(Integer.valueOf(C7489R.id.rlWhite), Integer.valueOf(getResources().getColor(C7489R.color.image_edit_white)));
        this.f24236h.put(Integer.valueOf(C7489R.id.rlBlack), Integer.valueOf(getResources().getColor(C7489R.color.image_edit_black)));
        this.f24236h.put(Integer.valueOf(C7489R.id.rlRed), Integer.valueOf(getResources().getColor(C7489R.color.image_edit_red)));
        this.f24236h.put(Integer.valueOf(C7489R.id.rlYellow), Integer.valueOf(getResources().getColor(C7489R.color.image_edit_yellow)));
        this.f24236h.put(Integer.valueOf(C7489R.id.rlGreen), Integer.valueOf(getResources().getColor(C7489R.color.image_edit_green)));
        this.f24236h.put(Integer.valueOf(C7489R.id.rlBlue), Integer.valueOf(getResources().getColor(C7489R.color.image_edit_blue)));
        this.f24236h.put(Integer.valueOf(C7489R.id.rlPurple), Integer.valueOf(getResources().getColor(C7489R.color.image_edit_magenta)));
        this.f24236h.put(Integer.valueOf(C7489R.id.rlPink), Integer.valueOf(getResources().getColor(C7489R.color.image_edit_materialcolorpicker__dribble)));
    }

    /* renamed from: g */
    public final void m28311g() {
        this.f24229a.setOnClickListener(new ViewOnClickListenerC7560b());
        this.f24231c.setOnClickListener(new ViewOnClickListenerC7560b());
        this.f24230b.setOnClickListener(new ViewOnClickListenerC7560b());
        this.f24232d.setOnClickListener(new ViewOnClickListenerC7560b());
        this.f24233e.setOnClickListener(new ViewOnClickListenerC7560b());
        this.f24234f.setOnClickListener(new ViewOnClickListenerC7560b());
        this.f24235g.setOnClickListener(new ViewOnClickListenerC7560b());
        this.f24237i.setOnClickListener(new ViewOnClickListenerC7560b());
    }

    /* renamed from: h */
    public final void m28312h() {
        this.f24229a = findViewById(C7489R.id.rlWhite);
        this.f24230b = findViewById(C7489R.id.rlBlack);
        this.f24231c = findViewById(C7489R.id.rlRed);
        this.f24232d = findViewById(C7489R.id.rlYellow);
        this.f24233e = findViewById(C7489R.id.rlGreen);
        this.f24234f = findViewById(C7489R.id.rlBlue);
        this.f24235g = findViewById(C7489R.id.rlPurple);
        this.f24237i = findViewById(C7489R.id.rlPink);
    }

    public void setOnColorSelector(InterfaceC7561c interfaceC7561c) {
        this.f24238j = interfaceC7561c;
    }

    public MainColorSelectorView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f24236h = new HashMap();
        m28309e();
    }

    /* renamed from: e */
    public final void m28309e() {
        LayoutInflater.from(getContext()).inflate(C7489R.layout.image_edit_view_main_color_selector, (ViewGroup) this, true);
        m28312h();
        m28311g();
        m28310f();
    }
}
