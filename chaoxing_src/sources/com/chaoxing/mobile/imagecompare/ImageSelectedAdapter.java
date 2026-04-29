package com.chaoxing.mobile.imagecompare;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.imagecompare.model.ImageItem;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ImageSelectedAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: d */
    public static final int f57549d = 2;

    /* renamed from: a */
    public Context f57550a;

    /* renamed from: b */
    public List<ImageItem> f57551b;

    /* renamed from: c */
    public InterfaceC16081c f57552c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.imagecompare.ImageSelectedAdapter$a */
    public class ViewOnClickListenerC16079a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ImageItem f57553a;

        /* renamed from: b */
        public final /* synthetic */ C16080b f57554b;

        /* renamed from: c */
        public final /* synthetic */ int f57555c;

        public ViewOnClickListenerC16079a(final ImageItem val$item, final C16080b val$imageHolder, final int val$position) {
            this.f57553a = val$item;
            this.f57554b = val$imageHolder;
            this.f57555c = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            int i11;
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ImageSelectedAdapter.this.f57552c == null) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (ImageSelectedAdapter.this.f57552c.mo62263a() != 2 || this.f57553a.isSelected()) {
                TextView textView = this.f57554b.f57558b;
                int i12 = 0;
                if (this.f57553a.isSelected()) {
                    i11 = 8;
                } else {
                    i11 = 0;
                }
                textView.setVisibility(i11);
                ImageView imageView = this.f57554b.f57559c;
                if (this.f57553a.isSelected()) {
                    i12 = 8;
                }
                imageView.setVisibility(i12);
                ImageSelectedAdapter.this.f57552c.mo62264b(this.f57555c, this.f57553a);
                this.f57553a.setSelected(!r4.isSelected());
                ImageSelectedAdapter.this.notifyDataSetChanged();
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.imagecompare.ImageSelectedAdapter$b */
    public static class C16080b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ImageView f57557a;

        /* renamed from: b */
        public TextView f57558b;

        /* renamed from: c */
        public ImageView f57559c;

        public C16080b(View itemView) {
            super(itemView);
            this.f57557a = (ImageView) itemView.findViewById(C8207R.id.iv_item);
            this.f57558b = (TextView) itemView.findViewById(C8207R.id.tv_cancel);
            this.f57559c = (ImageView) itemView.findViewById(C8207R.id.iv_selected);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.imagecompare.ImageSelectedAdapter$c */
    public interface InterfaceC16081c {
        /* renamed from: a */
        int mo62263a();

        /* renamed from: b */
        void mo62264b(int position, ImageItem item);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f57551b.size();
    }

    /* renamed from: o */
    public void m62268o(InterfaceC16081c itemListener) {
        this.f57552c = itemListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C16080b(LayoutInflater.from(this.f57550a).inflate(C8207R.layout.item_image_compare_pic, (ViewGroup) null));
    }

    public ImageSelectedAdapter(Context context, List<ImageItem> images) {
        this.f57550a = context;
        this.f57551b = images;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        C16080b c16080b = (C16080b) holder;
        ImageItem imageItem = this.f57551b.get(position);
        String imageUrl = imageItem.getImageUrl();
        if (C33960f.m137139o(imageUrl) && !imageUrl.startsWith("http://") && !imageUrl.startsWith("https://")) {
            if (imageItem.getImageUrl().startsWith("file://")) {
                imageUrl = imageItem.getImageUrl();
            } else {
                imageUrl = "file://" + imageItem.getImageUrl();
            }
        }
        C26119y.m106942q(this.f57550a, imageUrl, c16080b.f57557a, C8207R.drawable.bg_img_default);
        c16080b.f57558b.setVisibility(8);
        c16080b.f57559c.setVisibility(8);
        if (imageItem.isSelected()) {
            c16080b.f57558b.setVisibility(0);
            c16080b.f57559c.setVisibility(0);
        }
        c16080b.itemView.setOnClickListener(new ViewOnClickListenerC16079a(imageItem, c16080b, position));
    }
}
