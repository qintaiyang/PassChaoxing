package com.chaoxing.mobile.clouddisk;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.res.C6447R;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import java.util.Objects;
import p878q9.C39260c;
import p878q9.C39261d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class FileListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public List<UploadFile> f34918a;

    /* renamed from: b */
    public Context f34919b;

    /* renamed from: c */
    public LayoutInflater f34920c;

    /* renamed from: d */
    public InterfaceC10286f f34921d;

    /* renamed from: e */
    public InterfaceC10287g f34922e;

    /* renamed from: f */
    public UploadFile f34923f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.FileListAdapter$a */
    public class ViewOnClickListenerC10281a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ UploadFile f34924a;

        public ViewOnClickListenerC10281a(final UploadFile val$file) {
            this.f34924a = val$file;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (FileListAdapter.this.f34921d != null) {
                FileListAdapter.this.f34921d.mo39270b(this.f34924a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.FileListAdapter$b */
    public class ViewOnClickListenerC10282b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ UploadFile f34926a;

        public ViewOnClickListenerC10282b(final UploadFile val$file) {
            this.f34926a = val$file;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (FileListAdapter.this.f34921d != null) {
                FileListAdapter.this.f34921d.mo39269a(this.f34926a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.FileListAdapter$c */
    public class ViewOnClickListenerC10283c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ UploadFile f34928a;

        public ViewOnClickListenerC10283c(final UploadFile val$file) {
            this.f34928a = val$file;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (FileListAdapter.this.f34921d != null) {
                FileListAdapter.this.f34921d.mo39269a(this.f34928a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.FileListAdapter$d */
    public class ViewOnClickListenerC10284d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ UploadFile f34930a;

        public ViewOnClickListenerC10284d(final UploadFile val$file) {
            this.f34930a = val$file;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (FileListAdapter.this.f34921d != null) {
                FileListAdapter.this.f34921d.mo39271c(this.f34930a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.FileListAdapter$f */
    public interface InterfaceC10286f {
        /* renamed from: a */
        void mo39269a(UploadFile file);

        /* renamed from: b */
        void mo39270b(UploadFile file);

        /* renamed from: c */
        void mo39271c(UploadFile file);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.FileListAdapter$g */
    public interface InterfaceC10287g {
        /* renamed from: a */
        String mo39272a(UploadFile file);

        /* renamed from: b */
        String mo39273b(UploadFile file);

        /* renamed from: c */
        int mo39274c(UploadFile file);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.FileListAdapter$e */
    public static class C10285e extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final View f34932a;

        /* renamed from: b */
        public CircleImageView f34933b;

        /* renamed from: c */
        public TextView f34934c;

        /* renamed from: d */
        public View f34935d;

        /* renamed from: e */
        public ProgressBar f34936e;

        /* renamed from: f */
        public TextView f34937f;

        /* renamed from: g */
        public TextView f34938g;

        /* renamed from: h */
        public TextView f34939h;

        public C10285e(View view) {
            super(view);
            this.f34932a = view;
            this.f34933b = (CircleImageView) view.findViewById(C8207R.id.iv_icon);
            this.f34934c = (TextView) view.findViewById(C8207R.id.tv_name);
            this.f34935d = view.findViewById(C8207R.id.up_detail);
            this.f34936e = (ProgressBar) view.findViewById(C8207R.id.process_bar);
            this.f34937f = (TextView) view.findViewById(C8207R.id.tv_upload);
            this.f34938g = (TextView) view.findViewById(C8207R.id.tv_speed);
            this.f34939h = (TextView) view.findViewById(C8207R.id.tvOptioin);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<UploadFile> list = this.f34918a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: o */
    public void m39265o(UploadFile mUploadFile) {
        this.f34923f = mUploadFile;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new C10285e(this.f34920c.inflate(C8207R.layout.item_cloud_file_upload, parent, false));
    }

    /* renamed from: q */
    public void m39267q(InterfaceC10286f onItemClickListener) {
        this.f34921d = onItemClickListener;
    }

    /* renamed from: r */
    public void m39268r(InterfaceC10287g onProgressUpdateListener) {
        this.f34922e = onProgressUpdateListener;
    }

    public FileListAdapter(Context context, List<UploadFile> fileList) {
        this.f34918a = fileList;
        this.f34919b = context;
        this.f34920c = LayoutInflater.from(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof C10285e) {
            C10285e c10285e = (C10285e) holder;
            UploadFile uploadFile = this.f34918a.get(position);
            c10285e.f34932a.setOnClickListener(new ViewOnClickListenerC10281a(uploadFile));
            m39266p(c10285e, uploadFile);
        }
    }

    /* renamed from: p */
    public final void m39266p(C10285e holder, final UploadFile file) {
        int iMo39274c;
        String strMo39273b;
        int iM159730g = C39261d.m159730g(C39260c.m159710c(file.getFile().getName()));
        if (iM159730g == C6447R.mipmap.cx_ic_file_image_75dp) {
            C26119y.m106957z(this.f34919b, file.getFile().getUri().toString(), holder.f34933b, iM159730g, iM159730g, 100, 100);
        } else {
            holder.f34933b.setImageResource(iM159730g);
        }
        holder.f34934c.setText(file.getFile().getName());
        InterfaceC10287g interfaceC10287g = this.f34922e;
        if (interfaceC10287g == null) {
            iMo39274c = 0;
        } else {
            iMo39274c = interfaceC10287g.mo39274c(file);
        }
        InterfaceC10287g interfaceC10287g2 = this.f34922e;
        String strMo39272a = "";
        if (interfaceC10287g2 == null) {
            strMo39273b = "";
        } else {
            strMo39273b = interfaceC10287g2.mo39273b(file);
        }
        InterfaceC10287g interfaceC10287g3 = this.f34922e;
        if (interfaceC10287g3 != null) {
            strMo39272a = interfaceC10287g3.mo39272a(file);
        }
        if (this.f34923f != null && Objects.equals(file.getFile().getUri(), this.f34923f.getFile().getUri())) {
            holder.f34936e.setProgress(iMo39274c);
            holder.f34937f.setText(strMo39273b);
            holder.f34938g.setText(strMo39272a);
            holder.f34938g.setVisibility(0);
        } else {
            holder.f34937f.setText("0/" + C10849w.m41364a(file.getFile().length()));
            holder.f34938g.setVisibility(8);
        }
        if (file.getUpload() == 1) {
            holder.f34935d.setVisibility(8);
            holder.f34939h.setBackgroundDrawable(null);
            holder.f34939h.setText(C10849w.m41364a(file.getFile().length()));
            holder.f34939h.setTextColor(this.f34919b.getResources().getColor(C8207R.color.gray_999999));
            return;
        }
        if (file.getUpload() == 0) {
            holder.f34935d.setVisibility(0);
            holder.f34939h.setBackgroundResource(C8207R.drawable.border_radius_blue);
            holder.f34939h.setText("删除");
            holder.f34939h.setTextColor(this.f34919b.getResources().getColor(C8207R.color.blue_0099ff));
            holder.f34939h.setOnClickListener(new ViewOnClickListenerC10282b(file));
            return;
        }
        if (file.getUpload() == 3) {
            holder.f34935d.setVisibility(0);
            holder.f34939h.setBackgroundResource(C8207R.drawable.border_radius_blue);
            holder.f34939h.setText("删除");
            holder.f34939h.setTextColor(this.f34919b.getResources().getColor(C8207R.color.blue_0099ff));
            holder.f34939h.setOnClickListener(new ViewOnClickListenerC10283c(file));
            holder.f34937f.setText("0K/" + C10849w.m41364a(file.getFile().length()));
            holder.f34938g.setVisibility(0);
            holder.f34938g.setText("文件大小超过2G，上传失败");
            holder.f34938g.setTextColor(this.f34919b.getResources().getColor(C8207R.color.color_commen_del));
            return;
        }
        holder.f34935d.setVisibility(0);
        holder.f34939h.setBackgroundResource(C8207R.drawable.border_radius_blue);
        holder.f34939h.setText("重试");
        holder.f34939h.setTextColor(this.f34919b.getResources().getColor(C8207R.color.blue_0099ff));
        holder.f34939h.setOnClickListener(new ViewOnClickListenerC10284d(file));
    }
}
