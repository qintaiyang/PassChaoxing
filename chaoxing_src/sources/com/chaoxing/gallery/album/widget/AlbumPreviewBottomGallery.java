package com.chaoxing.gallery.album.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.gallery.C7441R;
import com.chaoxing.gallery.album.bean.Album;
import com.chaoxing.gallery.album.widget.AlbumPreviewBottomGallery;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import java.util.Objects;
import p573fc.C33040b;
import p573fc.InterfaceC33039a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AlbumPreviewBottomGallery extends FrameLayout {

    /* renamed from: a */
    public C7471a f23717a;

    /* renamed from: b */
    public LinearLayoutManager f23718b;

    /* renamed from: c */
    public InterfaceC7473c f23719c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.gallery.album.widget.AlbumPreviewBottomGallery$a */
    public class C7471a extends RecyclerView.Adapter<C7472b> {

        /* renamed from: a */
        public List<Album> f23720a;

        /* renamed from: b */
        public int f23721b = -1;

        /* renamed from: c */
        public InterfaceC33039a f23722c = new C33040b();

        public C7471a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            List<Album> list = this.f23720a;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        /* renamed from: o */
        public int m27786o() {
            return this.f23721b;
        }

        /* renamed from: p */
        public void m27787p(@NonNull C7472b c7472b, int i11) {
            final Album album = this.f23720a.get(i11);
            this.f23722c.mo134258b(c7472b.f23724a.getContext(), c7472b.f23724a, album.getUri(), C7441R.drawable.cx_gallery_ic_album_default_image);
            if (this.f23721b == i11) {
                c7472b.f23724a.setBorderColor(-16737793);
            } else {
                c7472b.f23724a.setBorderColor(0);
            }
            RoundedImageView roundedImageView = c7472b.f23724a;
            roundedImageView.setBorderWidth(C6514d.m23592a(roundedImageView.getContext(), 2.0f) * 1.0f);
            c7472b.f23724a.setOnClickListener(new View.OnClickListener() { // from class: cc.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AlbumPreviewBottomGallery.C7471a.m27785n(this.f3864a, album, view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public C7472b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
            return new C7472b(LayoutInflater.from(viewGroup.getContext()).inflate(C7441R.layout.cx_gallery_item_album_preview_bottom_gallery, viewGroup, false));
        }

        /* renamed from: r */
        public void m27789r(Album album) {
            int i11;
            if (album == null || this.f23720a == null) {
                i11 = -1;
            } else {
                i11 = 0;
                while (i11 < this.f23720a.size()) {
                    if (Objects.equals(album.getUri(), this.f23720a.get(i11).getUri())) {
                        break;
                    } else {
                        i11++;
                    }
                }
                i11 = -1;
            }
            if (this.f23721b != i11) {
                this.f23721b = i11;
                notifyDataSetChanged();
            }
        }

        /* renamed from: s */
        public void m27790s(List<Album> list) {
            this.f23720a = list;
            this.f23721b = -1;
            notifyDataSetChanged();
        }

        /* renamed from: n */
        public static /* synthetic */ void m27785n(C7471a c7471a, Album album, View view) {
            c7471a.getClass();
            NBSActionInstrumentation.onClickEventEnter(view);
            if (AlbumPreviewBottomGallery.this.f23719c != null) {
                AlbumPreviewBottomGallery.this.f23719c.mo27680a(album);
            }
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
            NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
            m27787p((C7472b) viewHolder, i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.album.widget.AlbumPreviewBottomGallery$c */
    public interface InterfaceC7473c {
        /* renamed from: a */
        void mo27680a(Album album);
    }

    public AlbumPreviewBottomGallery(@NonNull Context context) {
        this(context, null);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.album.widget.AlbumPreviewBottomGallery$b */
    public static class C7472b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public RoundedImageView f23724a;

        public C7472b(@NonNull View view) {
            super(view);
            this.f23724a = (RoundedImageView) view.findViewById(C7441R.id.iv_item);
        }
    }

    public AlbumPreviewBottomGallery(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setChooseAlbum(Album album) {
        this.f23717a.m27789r(album);
        int iM27786o = this.f23717a.m27786o();
        if (iM27786o != -1) {
            this.f23718b.scrollToPosition(iM27786o);
        }
    }

    public void setData(List<Album> list) {
        this.f23717a.m27790s(list);
    }

    public void setOnItemClickListener(InterfaceC7473c interfaceC7473c) {
        this.f23719c = interfaceC7473c;
    }

    public AlbumPreviewBottomGallery(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m27784b();
    }

    /* renamed from: b */
    public final void m27784b() {
        View.inflate(getContext(), C7441R.layout.cx_gallery_view_album_preview_bottom_gallery, this);
        RecyclerView recyclerView = (RecyclerView) findViewById(C7441R.id.rv_image);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 0, false);
        this.f23718b = linearLayoutManager;
        recyclerView.setLayoutManager(linearLayoutManager);
        C7471a c7471a = new C7471a();
        this.f23717a = c7471a;
        recyclerView.setAdapter(c7471a);
    }
}
