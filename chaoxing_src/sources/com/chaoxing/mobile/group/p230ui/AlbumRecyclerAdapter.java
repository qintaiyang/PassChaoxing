package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.request.C5576h;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.common.AlbumItem;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.util.ArrayList;
import yt.C41763a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class AlbumRecyclerAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: g */
    public static final int f50434g = 0;

    /* renamed from: h */
    public static final int f50435h = 1;

    /* renamed from: a */
    public Context f50436a;

    /* renamed from: b */
    public ArrayList<AlbumItem> f50437b;

    /* renamed from: c */
    public int f50438c;

    /* renamed from: d */
    public LayoutInflater f50439d;

    /* renamed from: e */
    public boolean f50440e = true;

    /* renamed from: f */
    public InterfaceC14574c f50441f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.AlbumRecyclerAdapter$a */
    public class C14572a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f50442a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.AlbumRecyclerAdapter$a$a */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (AlbumRecyclerAdapter.this.f50441f != null) {
                    AlbumRecyclerAdapter.this.f50441f.mo56174c();
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C14572a(View itemView) {
            super(itemView);
            this.f50442a = itemView;
        }

        /* renamed from: j */
        public void m56252j() {
            this.f50442a.setLayoutParams(new AbsListView.LayoutParams(-1, AlbumRecyclerAdapter.this.f50438c));
            this.f50442a.setTag(null);
            this.f50442a.setOnClickListener(new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.AlbumRecyclerAdapter$b */
    public class C14573b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f50445a;

        /* renamed from: b */
        public ImageView f50446b;

        /* renamed from: c */
        public View f50447c;

        /* renamed from: d */
        public View f50448d;

        /* renamed from: e */
        public CheckBox f50449e;

        /* renamed from: f */
        public TextView f50450f;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.AlbumRecyclerAdapter$b$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ int f50452a;

            public a(final int val$position) {
                this.f50452a = val$position;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (AlbumRecyclerAdapter.this.f50441f != null) {
                    AlbumRecyclerAdapter.this.f50441f.mo56172a(this.f50452a);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.AlbumRecyclerAdapter$b$b */
        public class b implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ int f50454a;

            public b(final int val$position) {
                this.f50454a = val$position;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                C14573b.this.f50449e.setChecked(!r5.isChecked());
                if (AlbumRecyclerAdapter.this.f50441f != null) {
                    InterfaceC14574c interfaceC14574c = AlbumRecyclerAdapter.this.f50441f;
                    C14573b c14573b = C14573b.this;
                    CheckBox checkBox = c14573b.f50449e;
                    interfaceC14574c.mo56176e(checkBox, c14573b.f50447c, this.f50454a, checkBox.isChecked());
                }
                AlbumRecyclerAdapter.this.notifyDataSetChanged();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C14573b(View itemView) {
            super(itemView);
            this.f50445a = itemView;
            this.f50446b = (ImageView) itemView.findViewById(C8207R.id.iv_thumb);
            this.f50447c = itemView.findViewById(C8207R.id.mask);
            this.f50448d = itemView.findViewById(C8207R.id.rlCbSelect);
            this.f50449e = (CheckBox) itemView.findViewById(C8207R.id.cbSelect);
            this.f50450f = (TextView) itemView.findViewById(C8207R.id.tvSelPosition);
            itemView.setLayoutParams(new AbsListView.LayoutParams(-1, AlbumRecyclerAdapter.this.f50438c));
        }

        /* renamed from: j */
        public void m56253j(final int position) {
            String thumbPath;
            this.f50448d.setVisibility(8);
            this.f50450f.setText("");
            AlbumItem albumItemM56248s = AlbumRecyclerAdapter.this.m56248s(position);
            this.f50446b.setOnClickListener(new a(position));
            if (!AlbumRecyclerAdapter.this.f50440e) {
                this.f50448d.setOnClickListener(new b(position));
                if (AlbumRecyclerAdapter.this.f50441f != null ? AlbumRecyclerAdapter.this.f50441f.mo56175d(albumItemM56248s) : false) {
                    this.f50449e.setChecked(true);
                    if (AlbumRecyclerAdapter.this.f50441f != null) {
                        int iMo56173b = AlbumRecyclerAdapter.this.f50441f.mo56173b(albumItemM56248s);
                        this.f50450f.setText(iMo56173b + "");
                    }
                } else {
                    this.f50449e.setChecked(false);
                }
                this.f50448d.setVisibility(0);
            }
            if (AlbumRecyclerAdapter.this.f50437b == null || AlbumRecyclerAdapter.this.f50437b.size() <= position) {
                thumbPath = "camera_default";
            } else {
                thumbPath = albumItemM56248s.getThumbPath();
                if (C6782k.m24737l(thumbPath) || !new File(thumbPath).exists()) {
                    thumbPath = albumItemM56248s.getMediaPath();
                }
            }
            ComponentCallbacks2C5403c.m17354E(AlbumRecyclerAdapter.this.f50436a).mo17582U(C5576h.m18372m1(C8207R.drawable.ic_default_image).mo18334w0(AlbumRecyclerAdapter.this.f50438c, AlbumRecyclerAdapter.this.f50438c)).load(thumbPath).m17547m1(this.f50446b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.AlbumRecyclerAdapter$c */
    public interface InterfaceC14574c {
        /* renamed from: a */
        void mo56172a(int position);

        /* renamed from: b */
        int mo56173b(AlbumItem item);

        /* renamed from: c */
        void mo56174c();

        /* renamed from: d */
        boolean mo56175d(AlbumItem imageItem);

        /* renamed from: e */
        void mo56176e(CheckBox view, View mask, int position, boolean isChecked);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.AlbumRecyclerAdapter$d */
    public class C14575d extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ImageView f50456a;

        /* renamed from: b */
        public View f50457b;

        /* renamed from: c */
        public CheckBox f50458c;

        /* renamed from: d */
        public TextView f50459d;

        /* renamed from: e */
        public TextView f50460e;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.AlbumRecyclerAdapter$d$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ int f50462a;

            public a(final int val$position) {
                this.f50462a = val$position;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (AlbumRecyclerAdapter.this.f50441f != null) {
                    AlbumRecyclerAdapter.this.f50441f.mo56172a(this.f50462a);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.AlbumRecyclerAdapter$d$b */
        public class b implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ int f50464a;

            public b(final int val$position) {
                this.f50464a = val$position;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                C14575d.this.f50458c.setChecked(!r5.isChecked());
                if (AlbumRecyclerAdapter.this.f50441f != null) {
                    InterfaceC14574c interfaceC14574c = AlbumRecyclerAdapter.this.f50441f;
                    CheckBox checkBox = C14575d.this.f50458c;
                    interfaceC14574c.mo56176e(checkBox, null, this.f50464a, checkBox.isChecked());
                }
                AlbumRecyclerAdapter.this.notifyDataSetChanged();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C14575d(View itemView) {
            super(itemView);
            this.f50456a = (ImageView) itemView.findViewById(C8207R.id.iv_video_thumb);
            this.f50457b = itemView.findViewById(C8207R.id.rlVideoSelect);
            this.f50458c = (CheckBox) itemView.findViewById(C8207R.id.cbSelect);
            this.f50459d = (TextView) itemView.findViewById(C8207R.id.tvDuration);
            this.f50460e = (TextView) itemView.findViewById(C8207R.id.tvSelPosition);
            itemView.setLayoutParams(new AbsListView.LayoutParams(-1, AlbumRecyclerAdapter.this.f50438c));
        }

        /* renamed from: j */
        public void m56254j(int position) {
            AlbumItem albumItemM56248s = AlbumRecyclerAdapter.this.m56248s(position);
            ComponentCallbacks2C5403c.m17354E(AlbumRecyclerAdapter.this.f50436a).mo17592t().mo17509k(Uri.fromFile(new File(albumItemM56248s.getMediaPath()))).m17547m1(this.f50456a);
            this.f50457b.setVisibility(8);
            this.f50460e.setText("");
            this.f50456a.setOnClickListener(new a(position));
            if (!AlbumRecyclerAdapter.this.f50440e) {
                this.f50457b.setOnClickListener(new b(position));
                if (AlbumRecyclerAdapter.this.f50441f != null ? AlbumRecyclerAdapter.this.f50441f.mo56175d(albumItemM56248s) : false) {
                    this.f50458c.setChecked(true);
                    if (AlbumRecyclerAdapter.this.f50441f != null) {
                        int iMo56173b = AlbumRecyclerAdapter.this.f50441f.mo56173b(albumItemM56248s);
                        this.f50460e.setText(iMo56173b + "");
                    }
                } else {
                    this.f50458c.setChecked(false);
                }
                this.f50457b.setVisibility(0);
            }
            this.f50459d.setText(C41763a.m168895u((int) albumItemM56248s.getDuration()));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        ArrayList<AlbumItem> arrayList = this.f50437b;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return viewType == AlbumItem.MEDIATYPE.TYPE_CAMERA.ordinal() ? new C14572a(this.f50439d.inflate(C8207R.layout.adapter_camera_item, parent, false)) : viewType == AlbumItem.MEDIATYPE.TYPE_VIDEO.ordinal() ? new C14575d(this.f50439d.inflate(C8207R.layout.adapter_video_list_item, parent, false)) : new C14573b(this.f50439d.inflate(C8207R.layout.adapter_image_list_item, parent, false));
    }

    /* renamed from: s */
    public AlbumItem m56248s(int position) {
        return this.f50437b.get(position);
    }

    /* renamed from: t */
    public void m56249t() {
        ArrayList<AlbumItem> arrayList = this.f50437b;
        if (arrayList == null || arrayList.size() == 0) {
            this.f50437b = new ArrayList<>();
        }
        notifyDataSetChanged();
    }

    /* renamed from: u */
    public void m56250u(InterfaceC14574c listener) {
        this.f50441f = listener;
    }

    /* renamed from: v */
    public void m56251v(boolean singleChooseModel) {
        this.f50440e = singleChooseModel;
    }

    public AlbumRecyclerAdapter(Context context, ArrayList<AlbumItem> images) {
        this.f50436a = context;
        this.f50437b = images;
        this.f50438c = C6515e.m23597b(C6515e.m23600e(context)).getWidth() / 3;
        this.f50439d = LayoutInflater.from(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return m56248s(position).getMediaType();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof C14572a) {
            ((C14572a) holder).m56252j();
        } else if (holder instanceof C14573b) {
            ((C14573b) holder).m56253j(position);
        } else if (holder instanceof C14575d) {
            ((C14575d) holder).m56254j(position);
        }
    }
}
