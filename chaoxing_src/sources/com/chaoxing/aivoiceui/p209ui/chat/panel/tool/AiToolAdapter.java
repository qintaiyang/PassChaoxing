package com.chaoxing.aivoiceui.p209ui.chat.panel.tool;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicore.config.AiToolItem;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.chat.panel.tool.AiToolAdapter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiToolAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<AiToolItem> f18193a = new ArrayList();

    /* renamed from: b */
    public InterfaceC6056b f18194b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.tool.AiToolAdapter$b */
    public interface InterfaceC6056b {
        /* renamed from: Z3 */
        void mo21249Z3(AiToolItem aiToolItem);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.tool.AiToolAdapter$a */
    public static /* synthetic */ class C6055a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f18195a;

        static {
            int[] iArr = new int[AiToolItem.values().length];
            f18195a = iArr;
            try {
                iArr[AiToolItem.camera.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18195a[AiToolItem.image.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18195a[AiToolItem.file.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18195a[AiToolItem.cloud.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f18195a[AiToolItem.call.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.tool.AiToolAdapter$c */
    public static class C6057c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ImageView f18196a;

        /* renamed from: b */
        public TextView f18197b;

        public C6057c(@NonNull View view) {
            super(view);
            this.f18196a = (ImageView) view.findViewById(C5947R.id.iv_tool);
            this.f18197b = (TextView) view.findViewById(C5947R.id.tv_tool);
        }
    }

    @DrawableRes
    /* renamed from: p */
    public static int m21244p(AiToolItem aiToolItem) {
        int i11 = C6055a.f18195a[aiToolItem.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? C5947R.drawable.cxai_ic_panel_file : C5947R.drawable.cxai_ic_panel_call : C5947R.drawable.cxai_ic_panel_cloud : C5947R.drawable.cxai_ic_panel_file : C5947R.drawable.cxai_ic_panel_image : C5947R.drawable.cxai_ic_panel_camera;
    }

    @StringRes
    /* renamed from: q */
    public static int m21245q(AiToolItem aiToolItem) {
        int i11 = C6055a.f18195a[aiToolItem.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? C5947R.string.cxai_file : C5947R.string.cxai_call : C5947R.string.cxai_study_cloud : C5947R.string.cxai_file : C5947R.string.cxai_image : C5947R.string.cxai_camera;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f18193a.size();
    }

    /* renamed from: o */
    public final void m21246o(C6057c c6057c, final AiToolItem aiToolItem) {
        c6057c.f18196a.setImageResource(m21244p(aiToolItem));
        c6057c.f18197b.setText(m21245q(aiToolItem));
        c6057c.itemView.setOnClickListener(new View.OnClickListener() { // from class: v7.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AiToolAdapter.m21243n(this.f148290a, aiToolItem, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new C6057c(LayoutInflater.from(viewGroup.getContext()).inflate(C5947R.layout.cxai_item_tool_panel, viewGroup, false));
    }

    /* renamed from: r */
    public void m21247r(InterfaceC6056b interfaceC6056b) {
        this.f18194b = interfaceC6056b;
    }

    /* renamed from: s */
    public void m21248s(List<AiToolItem> list) {
        this.f18193a.clear();
        this.f18193a.addAll(list);
        notifyDataSetChanged();
    }

    /* renamed from: n */
    public static /* synthetic */ void m21243n(AiToolAdapter aiToolAdapter, AiToolItem aiToolItem, View view) {
        aiToolAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC6056b interfaceC6056b = aiToolAdapter.f18194b;
        if (interfaceC6056b != null) {
            interfaceC6056b.mo21249Z3(aiToolItem);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        if (viewHolder instanceof C6057c) {
            m21246o((C6057c) viewHolder, this.f18193a.get(i11));
        }
    }
}
