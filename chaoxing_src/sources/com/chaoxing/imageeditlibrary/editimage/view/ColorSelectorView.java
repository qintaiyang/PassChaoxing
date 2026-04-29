package com.chaoxing.imageeditlibrary.editimage.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.imageeditlibrary.C7489R;
import com.chaoxing.imageeditlibrary.editimage.view.ColorSelectorView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ColorSelectorView extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public RecyclerView f24176a;

    /* renamed from: b */
    public C7555a f24177b;

    /* renamed from: c */
    public ImageView f24178c;

    /* renamed from: d */
    public boolean f24179d;

    /* renamed from: e */
    public List<C7556b> f24180e;

    /* renamed from: f */
    public InterfaceC7558d f24181f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.view.ColorSelectorView$a */
    public static class C7555a extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

        /* renamed from: a */
        public List<C7556b> f24182a;

        /* renamed from: b */
        public InterfaceC7558d f24183b;

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            List<C7556b> list = this.f24182a;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        /* renamed from: o */
        public final void m28280o(C7556b c7556b) {
            Iterator<C7556b> it = this.f24182a.iterator();
            while (it.hasNext()) {
                C7556b next = it.next();
                if (next.f24184a == 0) {
                    next.f24186c = next == c7556b;
                }
            }
            notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
            return new C7557c(LayoutInflater.from(viewGroup.getContext()).inflate(C7489R.layout.image_edit_item_add_text_color, viewGroup, false));
        }

        /* renamed from: p */
        public final GradientDrawable m28281p(Context context, @ColorInt int i11) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(i11);
            gradientDrawable.setStroke((int) C6514d.m23592a(context, 1.0f), Color.parseColor("#FFFFFFFF"));
            gradientDrawable.setCornerRadius(C6514d.m23592a(context, 3.0f));
            return gradientDrawable;
        }

        /* renamed from: q */
        public final void m28282q(C7557c c7557c, final C7556b c7556b) {
            View view = c7557c.f24188b;
            view.setBackground(m28281p(view.getContext(), c7556b.f24185b));
            c7557c.f24187a.setBackgroundResource(c7556b.f24186c ? C7489R.drawable.image_edit_shape_range_bg : 0);
            c7557c.f24187a.setOnClickListener(new View.OnClickListener() { // from class: oc.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ColorSelectorView.C7555a.m28279n(this.f140781a, c7556b, view2);
                }
            });
        }

        /* renamed from: r */
        public void m28283r(InterfaceC7558d interfaceC7558d) {
            this.f24183b = interfaceC7558d;
        }

        public C7555a(List<C7556b> list) {
            this.f24182a = list;
        }

        /* renamed from: n */
        public static /* synthetic */ void m28279n(C7555a c7555a, C7556b c7556b, View view) {
            c7555a.getClass();
            NBSActionInstrumentation.onClickEventEnter(view);
            c7555a.m28280o(c7556b);
            InterfaceC7558d interfaceC7558d = c7555a.f24183b;
            if (interfaceC7558d != null) {
                interfaceC7558d.mo28205a(c7556b.f24185b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
            NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
            C7556b c7556b = this.f24182a.get(i11);
            if (viewHolder instanceof C7557c) {
                m28282q((C7557c) viewHolder, c7556b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.view.ColorSelectorView$b */
    public static class C7556b {

        /* renamed from: a */
        public int f24184a;

        /* renamed from: b */
        @ColorInt
        public int f24185b;

        /* renamed from: c */
        public boolean f24186c;

        /* renamed from: a */
        public static C7556b m28284a(@ColorInt int i11) {
            return m28285b(i11, false);
        }

        /* renamed from: b */
        public static C7556b m28285b(@ColorInt int i11, boolean z11) {
            C7556b c7556b = new C7556b(i11);
            c7556b.f24186c = z11;
            return c7556b;
        }

        public C7556b(@ColorInt int i11) {
            this.f24185b = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.view.ColorSelectorView$d */
    public interface InterfaceC7558d {
        /* renamed from: a */
        void mo28205a(@ColorInt int i11);

        /* renamed from: b */
        void mo28206b(boolean z11);
    }

    public ColorSelectorView(Context context) {
        this(context, null);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.view.ColorSelectorView$c */
    public static class C7557c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f24187a;

        /* renamed from: b */
        public View f24188b;

        public C7557c(@NonNull View view) {
            super(view);
            this.f24187a = view.findViewById(C7489R.id.color_container);
            this.f24188b = view.findViewById(C7489R.id.view_color);
        }
    }

    public ColorSelectorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public final void m28275a() {
        boolean z11 = this.f24179d;
        this.f24179d = !z11;
        this.f24178c.setImageResource(!z11 ? C7489R.drawable.image_edit_icon_add_text_bg_selected : C7489R.drawable.image_edit_icon_add_text_bg);
        InterfaceC7558d interfaceC7558d = this.f24181f;
        if (interfaceC7558d != null) {
            interfaceC7558d.mo28206b(this.f24179d);
        }
    }

    /* renamed from: b */
    public final void m28276b() {
        this.f24180e.add(C7556b.m28284a(getResources().getColor(C7489R.color.image_edit_white)));
        this.f24180e.add(C7556b.m28284a(getResources().getColor(C7489R.color.image_edit_black)));
        this.f24180e.add(C7556b.m28285b(getResources().getColor(C7489R.color.image_edit_red), true));
        this.f24180e.add(C7556b.m28284a(getResources().getColor(C7489R.color.image_edit_yellow)));
        this.f24180e.add(C7556b.m28284a(getResources().getColor(C7489R.color.image_edit_green)));
        this.f24180e.add(C7556b.m28284a(getResources().getColor(C7489R.color.image_edit_blue)));
        this.f24180e.add(C7556b.m28284a(getResources().getColor(C7489R.color.image_edit_magenta)));
        this.f24180e.add(C7556b.m28284a(getResources().getColor(C7489R.color.image_edit_materialcolorpicker__dribble)));
    }

    /* renamed from: d */
    public void m28278d(int i11, boolean z11) {
        this.f24179d = z11;
        this.f24178c.setImageResource(z11 ? C7489R.drawable.image_edit_icon_add_text_bg_selected : C7489R.drawable.image_edit_icon_add_text_bg);
        for (C7556b c7556b : this.f24180e) {
            c7556b.f24186c = c7556b.f24185b == i11;
        }
        this.f24177b.notifyDataSetChanged();
    }

    public void setOnColorSelectCallback(InterfaceC7558d interfaceC7558d) {
        this.f24181f = interfaceC7558d;
        this.f24177b.m28283r(interfaceC7558d);
    }

    public ColorSelectorView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f24180e = new ArrayList();
        m28276b();
        m28277c();
    }

    /* renamed from: c */
    public final void m28277c() {
        View.inflate(getContext(), C7489R.layout.image_edit_view_add_text_color, this);
        RecyclerView recyclerView = (RecyclerView) findViewById(C7489R.id.rv_color);
        this.f24176a = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        C7555a c7555a = new C7555a(this.f24180e);
        this.f24177b = c7555a;
        this.f24176a.setAdapter(c7555a);
        ImageView imageView = (ImageView) findViewById(C7489R.id.iv_bg);
        this.f24178c = imageView;
        imageView.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f24178c) {
            m28275a();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
