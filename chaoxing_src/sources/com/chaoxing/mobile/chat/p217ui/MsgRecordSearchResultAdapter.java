package com.chaoxing.mobile.chat.p217ui;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.bean.MsgRecordDetail;
import com.chaoxing.mobile.chat.util.C10025l;
import com.chaoxing.mobile.chat.widget.ConversationAvatar2;
import com.chaoxing.mobile.common.InterfaceC10884f;
import com.chaoxing.mobile.util.C22796u;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import junit.framework.C35212b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MsgRecordSearchResultAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public Context f32523a;

    /* renamed from: b */
    public List<MsgRecordDetail> f32524b;

    /* renamed from: c */
    public InterfaceC9738a f32525c;

    /* renamed from: d */
    public int f32526d;

    /* renamed from: e */
    public String f32527e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MsgRecordSearchResultAdapter$a */
    public interface InterfaceC9738a {
        /* renamed from: a4 */
        void mo37438a4(MsgRecordDetail msgRecordDetail);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MsgRecordSearchResultAdapter$b */
    public class C9739b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f32528a;

        /* renamed from: b */
        public ConversationAvatar2 f32529b;

        /* renamed from: c */
        public TextView f32530c;

        /* renamed from: d */
        public TextView f32531d;

        /* renamed from: e */
        public TextView f32532e;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.MsgRecordSearchResultAdapter$b$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ MsgRecordDetail f32534a;

            public a(final MsgRecordDetail val$msgRecordDetail) {
                this.f32534a = val$msgRecordDetail;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (MsgRecordSearchResultAdapter.this.f32525c != null) {
                    MsgRecordSearchResultAdapter.this.f32525c.mo37438a4(this.f32534a);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C9739b(View itemView) {
            super(itemView);
            this.f32528a = itemView;
            this.f32529b = (ConversationAvatar2) itemView.findViewById(C8207R.id.iv_icon);
            this.f32530c = (TextView) itemView.findViewById(C8207R.id.tvTime);
            this.f32531d = (TextView) itemView.findViewById(C8207R.id.tvTitle);
            this.f32532e = (TextView) itemView.findViewById(C8207R.id.tvContent);
        }

        /* renamed from: j */
        public void m37446j(MsgRecordDetail msgRecordDetail) {
            this.f32529b.setImage(msgRecordDetail.getPic());
            this.f32531d.setText(msgRecordDetail.getName());
            String strM38270c = C10025l.m38270c(msgRecordDetail.getLastMsgTime(), this.f32528a.getContext());
            if (TextUtils.isEmpty(strM38270c)) {
                this.f32530c.setVisibility(8);
            } else {
                this.f32530c.setText(strM38270c);
                this.f32530c.setVisibility(0);
            }
            MsgRecordSearchResultAdapter.this.m37444p(this.f32532e, msgRecordDetail.getContent());
            this.f32528a.setOnClickListener(new a(msgRecordDetail));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<MsgRecordDetail> list = this.f32524b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C9739b(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_msg_record_search_result, parent, false));
    }

    /* renamed from: p */
    public final void m37444p(TextView textView, String content) {
        Paint paint = new Paint();
        paint.setTextSize(C6514d.m23595d(this.f32523a, 16.0f));
        Rect rect = new Rect();
        paint.getTextBounds(content, 0, content.length(), rect);
        int iWidth = rect.width();
        int iIndexOf = content.indexOf(this.f32527e);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (this.f32526d >= iWidth || iIndexOf <= 2) {
            C22796u.m91479f(textView, content);
            return;
        }
        String str = C35212b.f133044f + content.substring(iIndexOf - 2);
        paint.getTextBounds(str, 0, str.length(), rect);
        if (rect.width() >= this.f32526d) {
            C22796u.m91479f(textView, str);
        } else {
            textView.setEllipsize(TextUtils.TruncateAt.START);
            C22796u.m91479f(textView, content);
        }
    }

    /* renamed from: q */
    public void m37445q(InterfaceC9738a itemClickListener) {
        this.f32525c = itemClickListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MsgRecordSearchResultAdapter(Context context, List<MsgRecordDetail> listRecordDetail) {
        this.f32523a = context;
        this.f32524b = listRecordDetail;
        this.f32526d = (int) (C6515e.m23597b(C6515e.m23600e(context)).getWidth() - C6514d.m23592a(context, 70.0f));
        if (context instanceof InterfaceC10884f) {
            this.f32527e = ((InterfaceC10884f) context).mo31697D5();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        ((C9739b) holder).m37446j(this.f32524b.get(position));
    }
}
