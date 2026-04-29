package com.chaoxing.aivoiceui.p176ui.chat.panel.tool;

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
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.chat.panel.tool.AiToolAdapter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiToolAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<AiToolItem> f16466a = new ArrayList();

    /* renamed from: b */
    public InterfaceC5530b f16467b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.tool.AiToolAdapter$b */
    public interface InterfaceC5530b {
        /* renamed from: Z3 */
        void mo17998Z3(AiToolItem aiToolItem);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.tool.AiToolAdapter$a */
    public static /* synthetic */ class C5529a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f16468a;

        static {
            int[] iArr = new int[AiToolItem.values().length];
            f16468a = iArr;
            try {
                iArr[AiToolItem.camera.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16468a[AiToolItem.image.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16468a[AiToolItem.file.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f16468a[AiToolItem.cloud.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f16468a[AiToolItem.call.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.tool.AiToolAdapter$c */
    public static class C5531c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ImageView f16469a;

        /* renamed from: b */
        public TextView f16470b;

        public C5531c(@NonNull View view) {
            super(view);
            this.f16469a = (ImageView) view.findViewById(C5421R.id.iv_tool);
            this.f16470b = (TextView) view.findViewById(C5421R.id.tv_tool);
        }
    }

    @DrawableRes
    /* renamed from: p */
    public static int m17993p(AiToolItem aiToolItem) {
        int i9 = C5529a.f16468a[aiToolItem.ordinal()];
        return i9 != 1 ? i9 != 2 ? i9 != 3 ? i9 != 4 ? i9 != 5 ? C5421R.drawable.cxai_ic_panel_file : C5421R.drawable.cxai_ic_panel_call : C5421R.drawable.cxai_ic_panel_cloud : C5421R.drawable.cxai_ic_panel_file : C5421R.drawable.cxai_ic_panel_image : C5421R.drawable.cxai_ic_panel_camera;
    }

    @StringRes
    /* renamed from: q */
    public static int m17994q(AiToolItem aiToolItem) {
        int i9 = C5529a.f16468a[aiToolItem.ordinal()];
        return i9 != 1 ? i9 != 2 ? i9 != 3 ? i9 != 4 ? i9 != 5 ? C5421R.string.cxai_file : C5421R.string.cxai_call : C5421R.string.cxai_study_cloud : C5421R.string.cxai_file : C5421R.string.cxai_image : C5421R.string.cxai_camera;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f16466a.size();
    }

    /* renamed from: o */
    public final void m17995o(C5531c c5531c, final AiToolItem aiToolItem) {
        c5531c.f16469a.setImageResource(m17993p(aiToolItem));
        c5531c.f16470b.setText(m17994q(aiToolItem));
        c5531c.itemView.setOnClickListener(new View.OnClickListener() { // from class: v7.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AiToolAdapter.m17992n(this.f23143a, aiToolItem, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i9) {
        return new C5531c(LayoutInflater.from(viewGroup.getContext()).inflate(C5421R.layout.cxai_item_tool_panel, viewGroup, false));
    }

    /* renamed from: r */
    public void m17996r(InterfaceC5530b interfaceC5530b) {
        this.f16467b = interfaceC5530b;
    }

    /* renamed from: s */
    public void m17997s(List<AiToolItem> list) {
        this.f16466a.clear();
        this.f16466a.addAll(list);
        notifyDataSetChanged();
    }

    /* renamed from: n */
    public static /* synthetic */ void m17992n(AiToolAdapter aiToolAdapter, AiToolItem aiToolItem, View view) {
        aiToolAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC5530b interfaceC5530b = aiToolAdapter.f16467b;
        if (interfaceC5530b != null) {
            interfaceC5530b.mo17998Z3(aiToolItem);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i9) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i9);
        if (viewHolder instanceof C5531c) {
            m17995o((C5531c) viewHolder, this.f16466a.get(i9));
        }
    }
}
