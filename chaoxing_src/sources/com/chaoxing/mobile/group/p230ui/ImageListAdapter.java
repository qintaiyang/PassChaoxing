package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ImageListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f53038a;

    /* renamed from: b */
    public List<AlbumItem> f53039b;

    /* renamed from: c */
    public InterfaceC15203c f53040c;

    /* renamed from: d */
    public SparseBooleanArray f53041d = new SparseBooleanArray();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ImageListAdapter$a */
    public class ViewOnClickListenerC15201a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f53042a;

        /* renamed from: b */
        public final /* synthetic */ C15202b f53043b;

        /* renamed from: c */
        public final /* synthetic */ AlbumItem f53044c;

        public ViewOnClickListenerC15201a(final int val$position, final C15202b val$imageHolder, final AlbumItem val$item) {
            this.f53042a = val$position;
            this.f53043b = val$imageHolder;
            this.f53044c = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ImageListAdapter.this.f53040c == null) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            ImageListAdapter.this.f53041d.clear();
            ImageListAdapter.this.f53041d.put(this.f53042a, true);
            if (ImageListAdapter.this.f53041d.get(this.f53042a)) {
                this.f53043b.f53046a.setBorderColor(ContextCompat.getColor(ImageListAdapter.this.f53038a, C8207R.color.chaoxing_blue));
            } else {
                this.f53043b.f53046a.setBorderColor(ContextCompat.getColor(ImageListAdapter.this.f53038a, C8207R.color.transparent));
            }
            this.f53043b.f53046a.setBorderWidth(C6514d.m23592a(ImageListAdapter.this.f53038a, 2.0f) + 0.0f);
            ImageListAdapter.this.f53040c.mo56239a(this.f53042a, this.f53044c);
            ImageListAdapter.this.notifyDataSetChanged();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ImageListAdapter$b */
    public static class C15202b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public RoundedImageView f53046a;

        public C15202b(View itemView) {
            super(itemView);
            this.f53046a = (RoundedImageView) itemView.findViewById(C8207R.id.iv_item);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ImageListAdapter$c */
    public interface InterfaceC15203c {
        /* renamed from: a */
        void mo56239a(int position, AlbumItem item);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f53039b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C15202b(LayoutInflater.from(this.f53038a).inflate(C8207R.layout.item_image_preview_pic, (ViewGroup) null));
    }

    /* renamed from: q */
    public void m58675q(InterfaceC15203c itemListener) {
        this.f53040c = itemListener;
    }

    /* renamed from: r */
    public void m58676r(int startShowPosition) {
        this.f53041d.clear();
        this.f53041d.put(startShowPosition, true);
        notifyDataSetChanged();
    }

    public ImageListAdapter(Context context, List<AlbumItem> images) {
        this.f53038a = context;
        this.f53039b = images;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        C15202b c15202b = (C15202b) holder;
        AlbumItem albumItem = this.f53039b.get(position);
        C26119y.m106942q(this.f53038a, albumItem.getMediaPath(), c15202b.f53046a, C8207R.drawable.ic_default_image);
        if (this.f53041d.get(position)) {
            c15202b.f53046a.setBorderColor(ContextCompat.getColor(this.f53038a, C8207R.color.chaoxing_blue));
        } else {
            c15202b.f53046a.setBorderColor(ContextCompat.getColor(this.f53038a, C8207R.color.transparent));
        }
        c15202b.f53046a.setBorderWidth(C6514d.m23592a(this.f53038a, 2.0f) + 0.0f);
        c15202b.itemView.setOnClickListener(new ViewOnClickListenerC15201a(position, c15202b, albumItem));
    }
}
