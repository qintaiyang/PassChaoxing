package com.chaoxing.gallery.album.adapter;

import ac.C0121a;
import android.os.Build;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.gallery.C7441R;
import com.chaoxing.gallery.album.adapter.AlbumAdapter;
import com.chaoxing.gallery.album.bean.Album;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import p573fc.C33040b;
import p573fc.InterfaceC33039a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AlbumAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: g */
    public static final int f23662g = 0;

    /* renamed from: h */
    public static final int f23663h = 1;

    /* renamed from: a */
    public List<Album> f23664a = new ArrayList();

    /* renamed from: b */
    public InterfaceC33039a f23665b = new C33040b();

    /* renamed from: c */
    public boolean f23666c;

    /* renamed from: d */
    public boolean f23667d;

    /* renamed from: e */
    public Size f23668e;

    /* renamed from: f */
    public InterfaceC7461a f23669f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.album.adapter.AlbumAdapter$a */
    public interface InterfaceC7461a {
        /* renamed from: a */
        void mo27656a(Album album);

        /* renamed from: b */
        void mo27657b();

        /* renamed from: c */
        Size mo27658c();

        /* renamed from: d */
        void mo27659d(Album album);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return i11 == 1 ? new C7463c(LayoutInflater.from(viewGroup.getContext()).inflate(C7441R.layout.cx_gallery_item_album_camera, viewGroup, false)) : new C7462b(LayoutInflater.from(viewGroup.getContext()).inflate(C7441R.layout.cx_gallery_item_album, viewGroup, false));
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.album.adapter.AlbumAdapter$b */
    public static class C7462b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ImageView f23670a;

        /* renamed from: b */
        public CheckBox f23671b;

        /* renamed from: c */
        public TextView f23672c;

        /* renamed from: d */
        public View f23673d;

        /* renamed from: e */
        public View f23674e;

        /* renamed from: f */
        public TextView f23675f;

        public C7462b(@NonNull View view) {
            super(view);
            this.f23670a = (ImageView) view.findViewById(C7441R.id.iv_album);
            this.f23673d = view.findViewById(C7441R.id.rl_select_container);
            this.f23671b = (CheckBox) view.findViewById(C7441R.id.cb_select);
            this.f23672c = (TextView) view.findViewById(C7441R.id.tv_select_num);
            this.f23674e = view.findViewById(C7441R.id.container_video_desc);
            this.f23675f = (TextView) view.findViewById(C7441R.id.tv_duration);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.album.adapter.AlbumAdapter$c */
    public static class C7463c extends RecyclerView.ViewHolder {
        public C7463c(@NonNull View view) {
            super(view);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Album> list = this.f23664a;
        return (list == null ? 0 : list.size()) + (this.f23666c ? 1 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        return (i11 == 0 && this.f23666c) ? 1 : 0;
    }

    /* renamed from: q */
    public final void m27698q(C7462b c7462b, final Album album, int i11) {
        c7462b.f23673d.setVisibility(this.f23667d ? 8 : 0);
        c7462b.f23671b.setSelected(album.isSelected());
        TextView textView = c7462b.f23672c;
        String str = "";
        if (album.isSelected()) {
            str = album.getSelectedNum() + "";
        }
        textView.setText(str);
        Size sizeM27700s = m27700s();
        if (Build.VERSION.SDK_INT >= 29) {
            c7462b.f23670a.setForceDarkAllowed(false);
        }
        this.f23665b.mo134257a(c7462b.f23670a.getContext(), c7462b.f23670a, album.getUri(), sizeM27700s.getWidth(), sizeM27700s.getHeight(), C7441R.drawable.cx_gallery_ic_album_default_image);
        if (album.getMediaMineType().isVideo()) {
            c7462b.f23674e.setVisibility(0);
            c7462b.f23675f.setText(C0121a.m614f(album.getDuration()));
        } else {
            c7462b.f23674e.setVisibility(8);
        }
        c7462b.f23673d.setOnClickListener(new View.OnClickListener() { // from class: xb.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AlbumAdapter.m27696o(this.f150338a, album, view);
            }
        });
        c7462b.itemView.setOnClickListener(new View.OnClickListener() { // from class: xb.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AlbumAdapter.m27697p(this.f150340a, album, view);
            }
        });
    }

    /* renamed from: r */
    public final void m27699r(C7463c c7463c) {
        c7463c.itemView.setOnClickListener(new View.OnClickListener() { // from class: xb.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AlbumAdapter.m27695n(this.f150342a, view);
            }
        });
    }

    /* renamed from: s */
    public final Size m27700s() {
        if (this.f23668e == null) {
            this.f23668e = this.f23669f.mo27658c();
        }
        return this.f23668e;
    }

    /* renamed from: t */
    public void m27701t(InterfaceC7461a interfaceC7461a) {
        this.f23669f = interfaceC7461a;
    }

    /* renamed from: u */
    public void m27702u(List<Album> list, boolean z11) {
        this.f23666c = z11;
        this.f23664a.clear();
        if (list != null) {
            this.f23664a.addAll(list);
        }
        notifyDataSetChanged();
    }

    public AlbumAdapter(boolean z11) {
        this.f23667d = z11;
    }

    /* renamed from: n */
    public static /* synthetic */ void m27695n(AlbumAdapter albumAdapter, View view) {
        albumAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC7461a interfaceC7461a = albumAdapter.f23669f;
        if (interfaceC7461a != null) {
            interfaceC7461a.mo27657b();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: o */
    public static /* synthetic */ void m27696o(AlbumAdapter albumAdapter, Album album, View view) {
        albumAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC7461a interfaceC7461a = albumAdapter.f23669f;
        if (interfaceC7461a != null) {
            interfaceC7461a.mo27659d(album);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: p */
    public static /* synthetic */ void m27697p(AlbumAdapter albumAdapter, Album album, View view) {
        albumAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC7461a interfaceC7461a = albumAdapter.f23669f;
        if (interfaceC7461a != null) {
            interfaceC7461a.mo27656a(album);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        if (viewHolder instanceof C7462b) {
            C7462b c7462b = (C7462b) viewHolder;
            if (this.f23666c) {
                i11--;
            }
            m27698q(c7462b, this.f23664a.get(i11), i11);
            return;
        }
        if (viewHolder instanceof C7463c) {
            m27699r((C7463c) viewHolder);
        }
    }
}
