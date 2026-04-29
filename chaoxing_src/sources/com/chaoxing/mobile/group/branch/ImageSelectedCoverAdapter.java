package com.chaoxing.mobile.group.branch;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.bean.ImageCloudItem;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ImageSelectedCoverAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: e */
    public static final int f47462e = 2;

    /* renamed from: a */
    public Context f47463a;

    /* renamed from: b */
    public List<ImageCloudItem> f47464b;

    /* renamed from: c */
    public InterfaceC13859c f47465c;

    /* renamed from: d */
    public int f47466d = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.ImageSelectedCoverAdapter$a */
    public class ViewOnClickListenerC13857a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f47467a;

        /* renamed from: b */
        public final /* synthetic */ ImageCloudItem f47468b;

        public ViewOnClickListenerC13857a(final int val$position, final ImageCloudItem val$item) {
            this.f47467a = val$position;
            this.f47468b = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ImageSelectedCoverAdapter.this.f47465c == null) {
                NBSActionInstrumentation.onClickEventExit();
            } else {
                ImageSelectedCoverAdapter.this.f47465c.mo53337b(this.f47467a, this.f47468b);
                NBSActionInstrumentation.onClickEventExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ImageSelectedCoverAdapter$b */
    public static class C13858b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ImageView f47470a;

        /* renamed from: b */
        public ImageView f47471b;

        public C13858b(View itemView) {
            super(itemView);
            this.f47470a = (ImageView) itemView.findViewById(C8207R.id.iv_item);
            this.f47471b = (ImageView) itemView.findViewById(C8207R.id.tv_border_bg);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ImageSelectedCoverAdapter$c */
    public interface InterfaceC13859c {
        /* renamed from: a */
        int mo53336a();

        /* renamed from: b */
        void mo53337b(int position, ImageCloudItem item);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f47464b.size();
    }

    /* renamed from: o */
    public void m53332o(InterfaceC13859c itemListener) {
        this.f47465c = itemListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C13858b(LayoutInflater.from(this.f47463a).inflate(C8207R.layout.item_image_cover, (ViewGroup) null));
    }

    /* renamed from: p */
    public void m53333p(int pSelectPosition) {
        this.f47466d = pSelectPosition;
    }

    public ImageSelectedCoverAdapter(Context context, List<ImageCloudItem> images) {
        this.f47463a = context;
        this.f47464b = images;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, @SuppressLint({"RecyclerView"}) int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        C13858b c13858b = (C13858b) holder;
        ImageCloudItem imageCloudItem = this.f47464b.get(position);
        String thumbnails = imageCloudItem.getThumbnails();
        if (C33960f.m137139o(thumbnails) && !thumbnails.startsWith("http://") && !thumbnails.startsWith("https://")) {
            if (imageCloudItem.getThumbnails().startsWith("file://")) {
                thumbnails = imageCloudItem.getThumbnails();
            } else {
                thumbnails = "file://" + imageCloudItem.getThumbnails();
            }
        }
        C26119y.m106942q(this.f47463a, thumbnails, c13858b.f47470a, C8207R.drawable.bg_img_default);
        c13858b.f47471b.setVisibility(8);
        if (this.f47466d == position) {
            c13858b.f47471b.setVisibility(0);
        } else {
            c13858b.f47471b.setVisibility(8);
        }
        c13858b.itemView.setOnClickListener(new ViewOnClickListenerC13857a(position, imageCloudItem));
    }
}
