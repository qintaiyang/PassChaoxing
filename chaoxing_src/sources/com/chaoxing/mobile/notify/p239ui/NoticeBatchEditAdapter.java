package com.chaoxing.mobile.notify.p239ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10849w;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeBatchEditAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public Context f70300a;

    /* renamed from: b */
    public ArrayList<Attachment> f70301b;

    /* renamed from: c */
    public ArrayList<Attachment> f70302c;

    /* renamed from: d */
    public InterfaceC19215a f70303d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeBatchEditAdapter$a */
    public interface InterfaceC19215a {
        /* renamed from: a */
        void mo75681a(boolean selected, Attachment attachment);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeBatchEditAdapter$b */
    public class C19216b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public CheckBox f70304a;

        /* renamed from: b */
        public RoundedImageView f70305b;

        /* renamed from: c */
        public TextView f70306c;

        /* renamed from: d */
        public TextView f70307d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.notify.ui.NoticeBatchEditAdapter$b$a */
        public class a implements CompoundButton.OnCheckedChangeListener {

            /* renamed from: a */
            public final /* synthetic */ Attachment f70309a;

            public a(final Attachment val$attachment) {
                this.f70309a = val$attachment;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
                if (NoticeBatchEditAdapter.this.f70303d != null) {
                    NoticeBatchEditAdapter.this.f70303d.mo75681a(isChecked, this.f70309a);
                }
            }
        }

        public C19216b(@NonNull View itemView) {
            super(itemView);
            this.f70304a = (CheckBox) itemView.findViewById(C8207R.id.cb_selected);
            this.f70305b = (RoundedImageView) itemView.findViewById(C8207R.id.iv_icon);
            this.f70306c = (TextView) itemView.findViewById(C8207R.id.tv_name);
            this.f70307d = (TextView) itemView.findViewById(C8207R.id.tv_size);
        }

        /* renamed from: k */
        public boolean m75689k(Attachment attachment) {
            if (NoticeBatchEditAdapter.this.f70302c == null) {
                return false;
            }
            return NoticeBatchEditAdapter.this.f70302c.contains(attachment);
        }

        /* renamed from: l */
        public final void m75690l(int icon) {
            this.f70305b.setImageResource(icon);
        }

        /* renamed from: m */
        public final void m75691m(Attachment attachment) {
            this.f70304a.setChecked(m75689k(attachment));
            this.f70304a.setEnabled(true);
            this.f70304a.setOnCheckedChangeListener(new a(attachment));
        }

        /* renamed from: j */
        public final String m75688j(String size) {
            try {
                return C10849w.m41364a(Double.parseDouble(size));
            } catch (NumberFormatException e11) {
                throw new RuntimeException(e11);
            }
        }

        /* renamed from: n */
        public void m75692n(Attachment attachment) {
            m75691m(attachment);
            if (attachment.getAttachmentType() == 18 && attachment.getAtt_clouddisk() != null) {
                String name = attachment.getAtt_clouddisk().getName();
                m75690l(C10355f0.m39448H(NoticeBatchEditAdapter.this.f70300a, attachment.getAtt_clouddisk().getName()));
                if (!TextUtils.isEmpty(name)) {
                    this.f70306c.setText(attachment.getAtt_clouddisk().getName());
                }
                if (!TextUtils.isEmpty(attachment.getAtt_clouddisk().getSize())) {
                    this.f70307d.setText(m75688j(attachment.getAtt_clouddisk().getSize()));
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        ArrayList<Attachment> arrayList = this.f70301b;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C19216b(LayoutInflater.from(this.f70300a).inflate(C8207R.layout.item_notice_batch_edit, parent, false));
    }

    /* renamed from: q */
    public void m75686q(ArrayList<Attachment> listSelected) {
        this.f70302c = listSelected;
    }

    /* renamed from: r */
    public void m75687r(InterfaceC19215a onItemClickListener) {
        this.f70303d = onItemClickListener;
    }

    public NoticeBatchEditAdapter(Context mContext, ArrayList<Attachment> attachments) {
        this.f70300a = mContext;
        this.f70301b = attachments;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        ((C19216b) holder).m75692n(this.f70301b.get(position));
    }
}
