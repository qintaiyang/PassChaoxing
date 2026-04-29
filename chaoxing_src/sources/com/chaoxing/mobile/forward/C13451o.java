package com.chaoxing.mobile.forward;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.widget.TopicGridView;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.forward.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C13451o implements TopicGridView.InterfaceC15991c {

    /* renamed from: a */
    public Context f46224a;

    /* renamed from: b */
    public List<AlbumItem> f46225b;

    /* renamed from: c */
    public c f46226c;

    /* renamed from: d */
    public LayoutInflater f46227d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.o$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f46228a;

        public a(final int val$position) {
            this.f46228a = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C13451o.this.f46226c != null) {
                C13451o.this.f46226c.mo51569a(this.f46228a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.o$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f46230a;

        public b(final int val$position) {
            this.f46230a = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C13451o.this.f46226c != null) {
                C13451o.this.f46226c.mo51570b(this.f46230a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.o$c */
    public interface c {
        /* renamed from: a */
        void mo51569a(int position);

        /* renamed from: b */
        void mo51570b(int position);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.o$d */
    public class d {

        /* renamed from: a */
        public ImageView f46232a;

        /* renamed from: b */
        public ImageView f46233b;

        public d() {
        }
    }

    @Override // com.chaoxing.mobile.group.widget.TopicGridView.InterfaceC15991c
    /* renamed from: a */
    public View mo50708a(View contentView, int position) {
        View viewInflate;
        d dVar;
        String mediaUrl;
        if (contentView == null) {
            dVar = new d();
            viewInflate = this.f46227d.inflate(C8207R.layout.item_topicimg_grid, (ViewGroup) null);
            dVar.f46232a = (ImageView) viewInflate.findViewById(C8207R.id.item_grid_image);
            dVar.f46233b = (ImageView) viewInflate.findViewById(C8207R.id.ivDelete);
            viewInflate.setTag(dVar);
        } else {
            viewInflate = contentView;
            dVar = (d) contentView.getTag();
        }
        AlbumItem albumItem = this.f46225b.get(position);
        dVar.f46233b.setOnClickListener(new a(position));
        dVar.f46232a.setOnClickListener(new b(position));
        if (albumItem.isFromServer()) {
            mediaUrl = albumItem.getMediaUrl();
        } else {
            mediaUrl = "file://" + albumItem.getMediaPath();
        }
        if (mediaUrl.startsWith("file://")) {
            ComponentCallbacks2C5403c.m17354E(this.f46224a).load(mediaUrl).m17547m1(dVar.f46232a);
            return viewInflate;
        }
        C26119y.m106942q(this.f46224a, mediaUrl, dVar.f46232a, C8207R.drawable.ic_default_image);
        return viewInflate;
    }

    /* renamed from: b */
    public void m51867b(c onImgOptionListener) {
        this.f46226c = onImgOptionListener;
    }

    @Override // com.chaoxing.mobile.group.widget.TopicGridView.InterfaceC15991c
    public int getCount() {
        return this.f46225b.size();
    }

    public C13451o(Context context, List<AlbumItem> imageList) {
        this.f46224a = context;
        this.f46225b = imageList;
        this.f46227d = LayoutInflater.from(context);
    }
}
