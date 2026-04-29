package com.chaoxing.imageeditlibrary.watermark.p214ui.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.imageeditlibrary.C7489R;
import com.chaoxing.imageeditlibrary.watermark.bean.WatermarkFont;
import com.chaoxing.imageeditlibrary.watermark.p214ui.view.WatermarkFontView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class WatermarkFontView extends FrameLayout {

    /* renamed from: a */
    public RecyclerView f24513a;

    /* renamed from: b */
    public C7601a f24514b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.imageeditlibrary.watermark.ui.view.WatermarkFontView$a */
    public static class C7601a extends RecyclerView.Adapter<a> {

        /* renamed from: a */
        public Context f24515a;

        /* renamed from: b */
        public List<WatermarkFont> f24516b = new ArrayList();

        /* renamed from: c */
        public InterfaceC7603c f24517c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.imageeditlibrary.watermark.ui.view.WatermarkFontView$a$a */
        public static class a extends RecyclerView.ViewHolder {

            /* renamed from: a */
            public ImageView f24518a;

            /* renamed from: b */
            public ImageView f24519b;

            /* renamed from: c */
            public CircleProgressView f24520c;

            public a(@NonNull View view) {
                super(view);
                this.f24518a = (ImageView) view.findViewById(C7489R.id.iv_font);
                this.f24519b = (ImageView) view.findViewById(C7489R.id.iv_download);
                this.f24520c = (CircleProgressView) view.findViewById(C7489R.id.progress_view);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            List<WatermarkFont> list = this.f24516b;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        /* renamed from: o */
        public void m28591o(@NonNull a aVar, int i11) {
            aVar.f24519b.setVisibility(8);
            aVar.f24520c.setVisibility(8);
            final WatermarkFont watermarkFont = this.f24516b.get(i11);
            aVar.itemView.setSelected(watermarkFont != null && watermarkFont.isSelected());
            aVar.f24518a.setImageBitmap(null);
            if (watermarkFont != null) {
                ComponentCallbacks2C5403c.m17354E(this.f24515a).mo17592t().load(watermarkFont.getImgUrl()).m17547m1(aVar.f24518a);
                if (watermarkFont.getProgress() < 0) {
                    aVar.f24519b.setVisibility(0);
                } else if (watermarkFont.getProgress() < 100) {
                    aVar.f24520c.setVisibility(0);
                    aVar.f24520c.setProgress(watermarkFont.getProgress());
                }
            }
            aVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: xc.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WatermarkFontView.C7601a.m28590n(this.f150348a, watermarkFont, view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
            return new a(LayoutInflater.from(viewGroup.getContext()).inflate(C7489R.layout.image_edit_watermark_item_font, viewGroup, false));
        }

        /* renamed from: q */
        public void m28593q(WatermarkFont watermarkFont) {
            List<WatermarkFont> list;
            int iIndexOf;
            if (watermarkFont == null || (list = this.f24516b) == null || (iIndexOf = list.indexOf(watermarkFont)) == -1) {
                return;
            }
            notifyItemChanged(iIndexOf);
        }

        /* renamed from: r */
        public void m28594r(List<WatermarkFont> list) {
            this.f24516b.clear();
            if (list != null) {
                this.f24516b.addAll(list);
            }
            notifyDataSetChanged();
        }

        /* renamed from: s */
        public void m28595s(InterfaceC7603c interfaceC7603c) {
            this.f24517c = interfaceC7603c;
        }

        /* renamed from: t */
        public final void m28596t(WatermarkFont watermarkFont) {
            if (watermarkFont != null) {
                int i11 = -1;
                int i12 = -1;
                for (int i13 = 0; i13 < this.f24516b.size(); i13++) {
                    WatermarkFont watermarkFont2 = this.f24516b.get(i13);
                    if (watermarkFont2.isSelected()) {
                        i11 = i13;
                    }
                    if (watermarkFont2 == watermarkFont) {
                        watermarkFont2.setSelected(true);
                        i12 = i13;
                    } else {
                        watermarkFont2.setSelected(false);
                    }
                }
                if (i11 > -1) {
                    notifyItemChanged(i11);
                }
                if (i12 > -1) {
                    notifyItemChanged(i12);
                }
            }
        }

        public C7601a(Context context) {
            this.f24515a = context;
        }

        /* renamed from: n */
        public static /* synthetic */ void m28590n(C7601a c7601a, WatermarkFont watermarkFont, View view) {
            c7601a.getClass();
            NBSActionInstrumentation.onClickEventEnter(view);
            c7601a.m28596t(watermarkFont);
            InterfaceC7603c interfaceC7603c = c7601a.f24517c;
            if (interfaceC7603c != null) {
                interfaceC7603c.mo28597a(watermarkFont);
            }
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
            NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
            m28591o((a) viewHolder, i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.watermark.ui.view.WatermarkFontView$c */
    public interface InterfaceC7603c {
        /* renamed from: a */
        void mo28597a(WatermarkFont watermarkFont);
    }

    public WatermarkFontView(Context context) {
        this(context, null);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.watermark.ui.view.WatermarkFontView$b */
    public static class C7602b extends RecyclerView.ItemDecoration {

        /* renamed from: a */
        public int f24521a;

        /* renamed from: b */
        public int f24522b;

        /* renamed from: c */
        public int f24523c;

        /* renamed from: d */
        public int f24524d;

        /* renamed from: e */
        public int f24525e;

        public C7602b(Context context, int i11) {
            this.f24521a = i11;
            this.f24522b = (int) C6514d.m23592a(context, 15.0f);
            this.f24523c = (int) C6514d.m23592a(context, 20.0f);
            this.f24524d = (int) C6514d.m23592a(context, 20.0f);
            this.f24525e = (int) C6514d.m23592a(context, 15.0f);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            int i11;
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            int i12 = this.f24521a;
            int i13 = childAdapterPosition % i12;
            int i14 = this.f24525e;
            rect.left = (i13 * i14) / i12;
            rect.right = i14 - (((i13 + 1) * i14) / i12);
            if (childAdapterPosition < i12) {
                rect.top = this.f24523c;
            } else {
                rect.top = this.f24522b;
            }
            if (recyclerView.getAdapter() != null) {
                int itemCount = recyclerView.getAdapter().getItemCount() / this.f24521a;
                int itemCount2 = recyclerView.getAdapter().getItemCount();
                int i15 = this.f24521a;
                if (itemCount2 % i15 > 0) {
                    i11 = 1;
                } else {
                    i11 = 0;
                }
                if (childAdapterPosition >= i15 * ((itemCount + i11) - 1)) {
                    rect.bottom = this.f24524d;
                }
            }
        }
    }

    public WatermarkFontView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public final void m28588a() {
        RecyclerView recyclerView = new RecyclerView(getContext());
        this.f24513a = recyclerView;
        RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
        if (itemAnimator instanceof SimpleItemAnimator) {
            itemAnimator.setChangeDuration(0L);
            itemAnimator.setAddDuration(0L);
            itemAnimator.setMoveDuration(0L);
            itemAnimator.setRemoveDuration(0L);
            ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
        }
        int iM23592a = (int) C6514d.m23592a(getContext(), 15.0f);
        this.f24513a.setPadding(iM23592a, 0, iM23592a, 0);
        addView(this.f24513a, new ViewGroup.LayoutParams(-1, -1));
        this.f24513a.setLayoutManager(new GridLayoutManager(getContext(), 4));
        this.f24513a.addItemDecoration(new C7602b(getContext(), 4));
        C7601a c7601a = new C7601a(getContext());
        this.f24514b = c7601a;
        this.f24513a.setAdapter(c7601a);
    }

    /* renamed from: b */
    public void m28589b(WatermarkFont watermarkFont) {
        this.f24514b.m28593q(watermarkFont);
    }

    public void setFonts(List<WatermarkFont> list) {
        this.f24514b.m28594r(list);
    }

    public void setOnItemClickListener(InterfaceC7603c interfaceC7603c) {
        this.f24514b.m28595s(interfaceC7603c);
    }

    public WatermarkFontView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m28588a();
    }
}
