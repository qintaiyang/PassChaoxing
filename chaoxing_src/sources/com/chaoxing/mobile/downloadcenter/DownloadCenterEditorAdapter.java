package com.chaoxing.mobile.downloadcenter;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bw.C3030c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.downloadcenter.download.DownloadTask;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import p1135yv.C41774a;
import p1135yv.C41783j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DownloadCenterEditorAdapter extends RecyclerView.Adapter<EditorHolder> {

    /* renamed from: a */
    public final List<DownloadTask> f41405a;

    /* renamed from: b */
    public Context f41406b;

    /* renamed from: c */
    public InterfaceC12041d f41407c;

    /* renamed from: d */
    public int f41408d = C25727R.drawable.ic_chaoxing_default;

    /* renamed from: e */
    public int f41409e;

    /* renamed from: f */
    public int f41410f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class EditorHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f41411a;

        /* renamed from: b */
        public CheckBox f41412b;

        /* renamed from: c */
        public CircleImageView f41413c;

        /* renamed from: d */
        public TextView f41414d;

        /* renamed from: e */
        public View f41415e;

        /* renamed from: f */
        public SparseArray<View> f41416f;

        public EditorHolder(View itemView) {
            super(itemView);
            this.f41416f = new SparseArray<>();
            this.f41415e = itemView;
            this.f41412b = (CheckBox) itemView.findViewById(C8207R.id.cb_check);
            this.f41413c = (CircleImageView) itemView.findViewById(C8207R.id.img_icon);
            this.f41414d = (TextView) itemView.findViewById(C8207R.id.tvTitle);
            this.f41411a = itemView.findViewById(C8207R.id.llContainer);
        }

        /* renamed from: j */
        public <T extends View> T m46402j(int i11) {
            T t11 = (T) this.f41416f.get(i11);
            if (t11 != null) {
                return t11;
            }
            T t12 = (T) this.f41415e.findViewById(i11);
            this.f41416f.put(i11, t12);
            return t12;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.downloadcenter.DownloadCenterEditorAdapter$a */
    public class ViewOnClickListenerC12038a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EditorHolder f41418a;

        /* renamed from: b */
        public final /* synthetic */ DownloadTask f41419b;

        public ViewOnClickListenerC12038a(final EditorHolder val$holder, final DownloadTask val$task) {
            this.f41418a = val$holder;
            this.f41419b = val$task;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (DownloadCenterEditorAdapter.this.f41407c != null) {
                this.f41418a.f41412b.setChecked(!DownloadCenterEditorAdapter.this.f41407c.mo46405c(this.f41419b));
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadcenter.DownloadCenterEditorAdapter$b */
    public class C12039b implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ DownloadTask f41421a;

        public C12039b(final DownloadTask val$task) {
            this.f41421a = val$task;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (DownloadCenterEditorAdapter.this.f41407c != null) {
                if (isChecked) {
                    DownloadCenterEditorAdapter.this.f41407c.mo46404b(this.f41421a);
                } else {
                    DownloadCenterEditorAdapter.this.f41407c.mo46403a(this.f41421a);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadcenter.DownloadCenterEditorAdapter$c */
    public class C12040c extends C41783j {

        /* renamed from: a */
        public final /* synthetic */ boolean f41423a;

        /* renamed from: b */
        public final /* synthetic */ String f41424b;

        public C12040c(final boolean val$isLocalExit, final String val$localImgPath) {
            this.f41423a = val$isLocalExit;
            this.f41424b = val$localImgPath;
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            if (loadedImage == null || this.f41423a) {
                return;
            }
            C26119y.m106935m0(loadedImage, this.f41424b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadcenter.DownloadCenterEditorAdapter$d */
    public interface InterfaceC12041d {
        /* renamed from: a */
        void mo46403a(DownloadTask task);

        /* renamed from: b */
        void mo46404b(DownloadTask task);

        /* renamed from: c */
        boolean mo46405c(DownloadTask task);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<DownloadTask> list = this.f41405a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: o */
    public final void m46398o(final ImageView ivLogo, String url) {
        boolean z11;
        ivLogo.setImageResource(this.f41408d);
        if (C26117w.m106867s(url)) {
            return;
        }
        String strReplace = url.replace("{WIDTH}", "" + this.f41409e).replace("{HEIGHT}", "" + this.f41410f);
        String strM4697f = C3030c.m4697f(strReplace);
        File file = new File(strM4697f);
        if (file.exists()) {
            strReplace = Uri.fromFile(file).toString();
            z11 = true;
        } else {
            z11 = false;
        }
        String str = strReplace;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        C25836a.m105597h().m105600d(str, ivLogo, new C41774a.b().m169020o(options).m169018m(true).m169017l(), new C12040c(z11, strM4697f), null);
    }

    /* renamed from: p */
    public void m46399p(final EditorHolder holder, final int position) {
        DownloadTask downloadTask = this.f41405a.get(position);
        holder.f41414d.setText(downloadTask.getTitle());
        m46398o(holder.f41413c, downloadTask.getThumbnail());
        InterfaceC12041d interfaceC12041d = this.f41407c;
        if (interfaceC12041d != null) {
            holder.f41412b.setChecked(interfaceC12041d.mo46405c(downloadTask));
        }
        holder.f41411a.setOnClickListener(new ViewOnClickListenerC12038a(holder, downloadTask));
        holder.f41412b.setOnCheckedChangeListener(new C12039b(downloadTask));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public EditorHolder onCreateViewHolder(final ViewGroup parent, int viewType) {
        return new EditorHolder(LayoutInflater.from(this.f41406b).inflate(C8207R.layout.item_downloadcenter_editor, (ViewGroup) null));
    }

    /* renamed from: r */
    public void m46401r(InterfaceC12041d onItemClickListener) {
        this.f41407c = onItemClickListener;
    }

    public DownloadCenterEditorAdapter(Context context, ArrayList<DownloadTask> tasks) {
        this.f41406b = context;
        this.f41405a = tasks;
        this.f41409e = context.getResources().getDimensionPixelSize(C8207R.dimen.downloadcenter_itemicon_width);
        this.f41410f = context.getResources().getDimensionPixelSize(C8207R.dimen.downloadcenter_itemicon_height);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(final RecyclerView.ViewHolder holder, final int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        m46399p((EditorHolder) holder, position);
    }
}
