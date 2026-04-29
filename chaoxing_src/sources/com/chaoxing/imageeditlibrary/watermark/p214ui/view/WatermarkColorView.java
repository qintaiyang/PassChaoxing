package com.chaoxing.imageeditlibrary.watermark.p214ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.imageeditlibrary.C7489R;
import com.chaoxing.imageeditlibrary.watermark.bean.WatermarkColor;
import com.chaoxing.imageeditlibrary.watermark.p214ui.view.WatermarkColorView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class WatermarkColorView extends LinearLayout {

    /* renamed from: a */
    public RecyclerView f24507a;

    /* renamed from: b */
    public C7600b f24508b;

    /* renamed from: c */
    public List<WatermarkColor> f24509c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.watermark.ui.view.WatermarkColorView$a */
    public interface InterfaceC7599a {
        /* renamed from: b */
        void mo28579b(WatermarkColor watermarkColor);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.imageeditlibrary.watermark.ui.view.WatermarkColorView$b */
    public static class C7600b extends RecyclerView.Adapter<a> {

        /* renamed from: a */
        public List<WatermarkColor> f24510a = new ArrayList();

        /* renamed from: b */
        public InterfaceC7599a f24511b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.imageeditlibrary.watermark.ui.view.WatermarkColorView$b$a */
        public static class a extends RecyclerView.ViewHolder {

            /* renamed from: a */
            public CircleView f24512a;

            /* renamed from: j */
            public void m28587j(WatermarkColor watermarkColor) {
                this.f24512a.setSelected(watermarkColor.isSelected());
                this.f24512a.setColor(watermarkColor.getColor());
            }

            public a(@NonNull View view) {
                super(view);
                this.f24512a = (CircleView) view.findViewById(C7489R.id.view_circle);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            List<WatermarkColor> list = this.f24510a;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        /* renamed from: o */
        public void m28581o(@NonNull a aVar, int i11) {
            final WatermarkColor watermarkColor = this.f24510a.get(i11);
            aVar.m28587j(watermarkColor);
            aVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: xc.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WatermarkColorView.C7600b.m28580n(this.f150346a, watermarkColor, view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
            return new a(LayoutInflater.from(viewGroup.getContext()).inflate(C7489R.layout.image_edit_watermark_item_color, viewGroup, false));
        }

        /* renamed from: q */
        public void m28583q(List<WatermarkColor> list) {
            this.f24510a.clear();
            if (list != null) {
                this.f24510a.addAll(list);
            }
            notifyDataSetChanged();
        }

        /* renamed from: r */
        public void m28584r(InterfaceC7599a interfaceC7599a) {
            this.f24511b = interfaceC7599a;
        }

        /* renamed from: s */
        public void m28585s(WatermarkColor watermarkColor) {
            for (WatermarkColor watermarkColor2 : this.f24510a) {
                watermarkColor2.setSelected(watermarkColor2.getColor().equals(watermarkColor.getColor()));
            }
            notifyDataSetChanged();
        }

        /* renamed from: t */
        public void m28586t(String str) {
            for (WatermarkColor watermarkColor : this.f24510a) {
                watermarkColor.setSelected(watermarkColor.getColor().equals(str));
            }
            notifyDataSetChanged();
        }

        /* renamed from: n */
        public static /* synthetic */ void m28580n(C7600b c7600b, WatermarkColor watermarkColor, View view) {
            c7600b.getClass();
            NBSActionInstrumentation.onClickEventEnter(view);
            c7600b.m28585s(watermarkColor);
            InterfaceC7599a interfaceC7599a = c7600b.f24511b;
            if (interfaceC7599a != null) {
                interfaceC7599a.mo28579b(watermarkColor);
            }
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
            NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
            m28581o((a) viewHolder, i11);
        }
    }

    public WatermarkColorView(Context context) {
        this(context, null);
    }

    public WatermarkColorView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public final void m28577a() {
        this.f24509c.clear();
        this.f24509c.add(new WatermarkColor("#333333"));
        this.f24509c.add(new WatermarkColor("#666666"));
        this.f24509c.add(new WatermarkColor("#999999"));
        this.f24509c.add(new WatermarkColor("#FFFFFF"));
        this.f24509c.add(new WatermarkColor("#F34A50"));
        this.f24509c.add(new WatermarkColor("#EC9B4F"));
        this.f24509c.add(new WatermarkColor("#FFF7A2"));
        this.f24509c.add(new WatermarkColor("#69BD66"));
        this.f24509c.add(new WatermarkColor("#3A8BFF"));
        this.f24509c.add(new WatermarkColor("#5F65FF"));
        this.f24509c.add(new WatermarkColor("#DC4AF3"));
        this.f24508b.m28583q(this.f24509c);
    }

    /* renamed from: b */
    public final void m28578b() {
        RecyclerView recyclerView = new RecyclerView(getContext());
        this.f24507a = recyclerView;
        addView(recyclerView, new ViewGroup.LayoutParams(-1, -2));
        this.f24507a.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        C7600b c7600b = new C7600b();
        this.f24508b = c7600b;
        this.f24507a.setAdapter(c7600b);
    }

    public void setOnItemClickListener(InterfaceC7599a interfaceC7599a) {
        this.f24508b.m28584r(interfaceC7599a);
    }

    public void setSelectedColor(String str) {
        this.f24508b.m28586t(str);
    }

    public WatermarkColorView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f24509c = new ArrayList();
        setOrientation(1);
        m28578b();
        m28577a();
    }
}
