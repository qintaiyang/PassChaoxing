package com.chaoxing.mobile.note.p238ui;

import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.note.bean.VideoFileBean;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AllVideoItemAdapter extends RecyclerView.Adapter<C17404b> {

    /* renamed from: a */
    public List<VideoFileBean> f62417a;

    /* renamed from: b */
    public DateFormat f62418b = new SimpleDateFormat("H:mm:ss");

    /* renamed from: c */
    public DateFormat f62419c = new SimpleDateFormat("mm:ss");

    /* renamed from: d */
    public InterfaceC17405c f62420d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.AllVideoItemAdapter$a */
    public class ViewOnClickListenerC17403a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ VideoFileBean f62421a;

        public ViewOnClickListenerC17403a(final VideoFileBean val$videoFileBean) {
            this.f62421a = val$videoFileBean;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            AllVideoItemAdapter.this.f62420d.mo67807J2(this.f62421a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AllVideoItemAdapter$b */
    public class C17404b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ImageView f62423a;

        /* renamed from: b */
        public TextView f62424b;

        public C17404b(View itemView) {
            super(itemView);
            this.f62423a = (ImageView) itemView.findViewById(C8207R.id.ivCover);
            this.f62424b = (TextView) itemView.findViewById(C8207R.id.tvVideoTime);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AllVideoItemAdapter$c */
    public interface InterfaceC17405c {
        /* renamed from: J2 */
        void mo67807J2(VideoFileBean videoFileBean);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<VideoFileBean> list = this.f62417a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: q */
    public void m67804q(@NonNull C17404b holder, int position) {
        VideoFileBean videoFileBean = this.f62417a.get(position);
        holder.f62424b.setText(m67802o(videoFileBean.getVideoLength()));
        m67803p(holder.f62423a, videoFileBean);
        if (this.f62420d != null) {
            holder.itemView.setOnClickListener(new ViewOnClickListenerC17403a(videoFileBean));
        }
    }

    /* renamed from: s */
    public void m67806s(InterfaceC17405c onItemClickListener) {
        this.f62420d = onItemClickListener;
    }

    public AllVideoItemAdapter(List<VideoFileBean> listData) {
        this.f62417a = listData;
        this.f62418b.setTimeZone(TimeZone.getTimeZone("GMT+00:00"));
    }

    /* renamed from: o */
    public final String m67802o(long time) {
        if (time < 3600000) {
            return this.f62419c.format(new Date(time));
        }
        return this.f62418b.format(new Date(time));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        m67804q((C17404b) holder, position);
    }

    /* renamed from: p */
    public final void m67803p(ImageView ivCover, File video) {
        ComponentCallbacks2C5403c.m17354E(ivCover.getContext()).mo17592t().mo17509k(Uri.fromFile(new File(video.getPath()))).m17547m1(ivCover);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public C17404b onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C17404b(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_video, (ViewGroup) null));
    }
}
