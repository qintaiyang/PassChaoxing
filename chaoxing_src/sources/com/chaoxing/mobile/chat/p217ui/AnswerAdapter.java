package com.chaoxing.mobile.chat.p217ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.bean.AnswerInfoBean;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AnswerAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f29672a;

    /* renamed from: b */
    public List<AnswerInfoBean.AnswerItemBean> f29673b;

    /* renamed from: c */
    public boolean f29674c;

    /* renamed from: d */
    public boolean f29675d;

    /* renamed from: e */
    public int f29676e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.AnswerAdapter$a */
    public class C8825a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f29677a;

        public C8825a(View itemView) {
            super(itemView);
            this.f29677a = (TextView) itemView.findViewById(C8207R.id.tv_answer);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<AnswerInfoBean.AnswerItemBean> list = this.f29673b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: n */
    public List<AnswerInfoBean.AnswerItemBean> m34449n() {
        return this.f29673b;
    }

    /* renamed from: o */
    public void m34450o(List<AnswerInfoBean.AnswerItemBean> mData, boolean isFromUserInGroupNow, boolean isGroupChat) {
        this.f29673b = mData;
        this.f29674c = isFromUserInGroupNow;
        this.f29675d = isGroupChat;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C8825a(LayoutInflater.from(this.f29672a).inflate(C8207R.layout.view_answer_item, parent, false));
    }

    public AnswerAdapter(Context context, int maxWidth) {
        this.f29672a = context;
        this.f29676e = maxWidth;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        AnswerInfoBean.AnswerItemBean answerItemBean = this.f29673b.get(position);
        if (answerItemBean == null) {
            return;
        }
        C8825a c8825a = (C8825a) holder;
        c8825a.f29677a.setWidth(this.f29676e);
        C6784m.m24777m(c8825a.f29677a, answerItemBean.getContent());
        if (!this.f29674c && this.f29675d) {
            c8825a.f29677a.setTextColor(this.f29672a.getResources().getColor(C8207R.color.color_333333));
        } else {
            c8825a.f29677a.setTextColor(this.f29672a.getResources().getColor(C8207R.color.blue_0099ff));
        }
    }
}
