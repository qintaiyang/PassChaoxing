package com.chaoxing.mobile.robot;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.robot.bean.HelpEntity;
import com.chaoxing.mobile.robot.bean.HelpSubTitleEntity;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RobotHelpAdapter extends RecyclerView.Adapter<C21788a> {

    /* renamed from: a */
    public Context f80354a;

    /* renamed from: b */
    public final List<HelpEntity> f80355b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.RobotHelpAdapter$a */
    public static class C21788a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ImageView f80356a;

        /* renamed from: b */
        public TextView f80357b;

        /* renamed from: c */
        public TextView f80358c;

        public C21788a(View itemView) {
            super(itemView);
            this.f80356a = (ImageView) itemView.findViewById(C8207R.id.image);
            this.f80357b = (TextView) itemView.findViewById(C8207R.id.title);
            this.f80358c = (TextView) itemView.findViewById(C8207R.id.sub_title);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<HelpEntity> list = this.f80355b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: n */
    public void m86168n(@NonNull C21788a holder, int position) {
        HelpEntity helpEntity = this.f80355b.get(position);
        C26119y.m106942q(this.f80354a, helpEntity.getImgUlr(), holder.f80356a, C8207R.drawable.ic_default_image);
        holder.f80357b.setText(helpEntity.getFirstLevelTitle());
        List<HelpSubTitleEntity> subTitle = helpEntity.getSubTitle();
        if (subTitle == null) {
            holder.f80358c.setText("");
            return;
        }
        int size = subTitle.size();
        if (size <= 0) {
            holder.f80358c.setText("");
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < size; i11++) {
            HelpSubTitleEntity helpSubTitleEntity = subTitle.get(i11);
            if (i11 == size - 1) {
                sb2.append(helpSubTitleEntity.getTitle());
            } else {
                sb2.append(helpSubTitleEntity.getTitle());
                sb2.append("\n");
            }
        }
        holder.f80358c.setText(sb2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public C21788a onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C21788a(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_robot_help, parent, false));
    }

    public RobotHelpAdapter(Context context, List<HelpEntity> datas) {
        this.f80354a = context;
        this.f80355b = datas;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        m86168n((C21788a) holder, position);
    }
}
