package com.chaoxing.reader.epub;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.utils.C3734b;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.reader.C23502R;
import com.chaoxing.reader.C23522d;
import com.chaoxing.reader.epub.BookFont;
import com.chaoxing.reader.util.C23882g;
import com.chaoxing.reader.util.C23883h;
import com.chaoxing.reader.util.C23893r;
import com.chaoxing.reader.util.FontUtil;
import com.chaoxing.reader.util.InterfaceC23877b0;
import com.liulishuo.okdownload.C28854g;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import io.noties.markwon.image.C34306j;
import java.io.File;
import java.util.List;
import p789nq.C37993e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class FontDownloadAdapter extends RecyclerView.Adapter<C23601b> {

    /* renamed from: a */
    public final List<BookFont> f87814a;

    /* renamed from: b */
    public final float f87815b;

    /* renamed from: c */
    public int f87816c;

    /* renamed from: d */
    public InterfaceC23602c f87817d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.FontDownloadAdapter$a */
    public class C23600a implements InterfaceC23877b0 {

        /* renamed from: a */
        public final /* synthetic */ int f87818a;

        /* renamed from: b */
        public final /* synthetic */ C23601b f87819b;

        public C23600a(final int val$position, final C23601b val$holder) {
            this.f87818a = val$position;
            this.f87819b = val$holder;
        }

        @Override // com.chaoxing.reader.util.InterfaceC23877b0
        /* renamed from: a */
        public void mo95297a(C28854g task, int progress) {
            if (((BookFont) FontDownloadAdapter.this.f87814a.get(this.f87818a)).getDownLoadState() == BookFont.DownLoadState.DownLoading.ordinal()) {
                this.f87819b.f87824d.setText(String.format(this.f87819b.f87821a.getContext().getResources().getString(C23502R.string.lib_reader_font_downloading), Integer.valueOf(progress)) + C34306j.f129810a);
            }
        }

        @Override // com.chaoxing.reader.util.InterfaceC23877b0
        /* renamed from: b */
        public void mo95298b(C28854g task) {
            BookFont bookFont = (BookFont) FontDownloadAdapter.this.f87814a.get(((Integer) task.m115274M()).intValue());
            String str = C23522d.m94841b(this.f87819b.f87821a.getContext()) + File.separator + bookFont.getObjectId() + C3734b.f7400h + bookFont.getSuffix();
            bookFont.setFontPath(str);
            File file = new File(str);
            if (file.exists()) {
                if (file.length() == bookFont.getFileSize()) {
                    this.f87819b.f87824d.setVisibility(8);
                    this.f87819b.f87825e.setVisibility(8);
                    ((BookFont) FontDownloadAdapter.this.f87814a.get(this.f87818a)).setDownLoadState(BookFont.DownLoadState.Complete.ordinal());
                    C37993e.m156477g(this.f87819b.f87821a.getContext()).m156488l(bookFont);
                    return;
                }
                ((BookFont) FontDownloadAdapter.this.f87814a.get(this.f87818a)).setDownLoadState(BookFont.DownLoadState.Normal.ordinal());
                this.f87819b.f87824d.setVisibility(0);
                this.f87819b.f87824d.setText(C23883h.m97092m(bookFont.getSize(), 2));
                this.f87819b.f87825e.setVisibility(0);
                file.delete();
            }
        }

        @Override // com.chaoxing.reader.util.InterfaceC23877b0
        /* renamed from: c */
        public void mo95299c(C28854g task) {
            FontDownloadAdapter.this.m95291r(this.f87818a, this.f87819b);
        }

        @Override // com.chaoxing.reader.util.InterfaceC23877b0
        /* renamed from: d */
        public void mo95300d(C28854g task) {
            FontDownloadAdapter.this.m95291r(this.f87818a, this.f87819b);
        }

        @Override // com.chaoxing.reader.util.InterfaceC23877b0
        /* renamed from: e */
        public void mo95301e(C28854g task, String cause) {
            C6518a.m23606k(this.f87819b.itemView.getContext(), "下载失败:" + cause).m23623s();
            FontDownloadAdapter.this.m95291r(this.f87818a, this.f87819b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.FontDownloadAdapter$b */
    public static class C23601b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final View f87821a;

        /* renamed from: b */
        public final AppCompatImageView f87822b;

        /* renamed from: c */
        public final TextView f87823c;

        /* renamed from: d */
        public final TextView f87824d;

        /* renamed from: e */
        public final ImageView f87825e;

        /* renamed from: f */
        public final ImageView f87826f;

        public C23601b(View itemView) {
            super(itemView);
            this.f87821a = itemView;
            this.f87824d = (TextView) itemView.findViewById(C23502R.id.fontSizeTv);
            this.f87823c = (TextView) itemView.findViewById(C23502R.id.fontNameTv);
            this.f87825e = (ImageView) itemView.findViewById(C23502R.id.downloadIv);
            this.f87826f = (ImageView) itemView.findViewById(C23502R.id.selectIv);
            this.f87822b = (AppCompatImageView) itemView.findViewById(C23502R.id.fontNameIv);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.FontDownloadAdapter$c */
    public interface InterfaceC23602c {
        /* renamed from: a */
        void mo95308a(int position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f87814a.size();
    }

    /* renamed from: s */
    public void m95292s(@NonNull final C23601b holder, final int position) {
        if (C23893r.m97227e(this.f87814a)) {
            return;
        }
        BookFont bookFont = this.f87814a.get(position);
        holder.f87823c.setText(bookFont.getName());
        holder.f87824d.setText(C23883h.m97092m(bookFont.getSize(), 2));
        if (position == 0) {
            holder.f87822b.setVisibility(8);
            holder.f87823c.setVisibility(0);
        } else {
            holder.f87822b.setVisibility(0);
            holder.f87823c.setVisibility(8);
        }
        if (position == this.f87816c) {
            holder.f87823c.setTextColor(holder.f87821a.getContext().getResources().getColor(C23502R.color.lib_reader_colorPrimary));
            holder.f87826f.setVisibility(0);
            holder.f87822b.setImageTintList(ColorStateList.valueOf(ContextCompat.getColor(holder.f87821a.getContext(), C23502R.color.lib_reader_colorPrimary)));
            holder.f87822b.setImageTintMode(PorterDuff.Mode.SRC_IN);
            holder.f87824d.setVisibility(8);
            holder.f87825e.setVisibility(8);
        } else {
            if (position != 0) {
                holder.f87824d.setVisibility(0);
                holder.f87825e.setVisibility(0);
            } else {
                holder.f87824d.setVisibility(8);
                holder.f87825e.setVisibility(8);
            }
            holder.f87826f.setVisibility(8);
            holder.f87823c.setTextColor(holder.f87821a.getContext().getResources().getColor(C23502R.color.lib_reader_color_333333));
        }
        if (position > 0) {
            ComponentCallbacks2C5403c.m17354E(holder.itemView.getContext()).load(C23883h.m97091l(this.f87815b <= 2.0f ? bookFont.getImage_2x() : bookFont.getImage_3x())).m17547m1(holder.f87822b);
            holder.f87825e.setTag(Integer.valueOf(position));
            BookFont bookFontM156482e = C37993e.m156477g(holder.itemView.getContext()).m156482e(bookFont.getObjectId());
            if (bookFontM156482e != null) {
                File fileM96837b = FontUtil.m96837b(holder.itemView.getContext(), bookFontM156482e.getObjectId() + C3734b.f7400h + bookFontM156482e.getSuffix());
                if (fileM96837b == null || !fileM96837b.exists() || fileM96837b.length() < bookFontM156482e.getFileSize()) {
                    holder.f87825e.setVisibility(0);
                    holder.f87824d.setVisibility(0);
                } else {
                    holder.f87825e.setVisibility(8);
                    holder.f87824d.setVisibility(8);
                }
            } else {
                holder.f87825e.setVisibility(0);
                holder.f87824d.setVisibility(0);
            }
        }
        holder.f87825e.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.reader.epub.l1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FontDownloadAdapter.m95288o(this.f88057a, holder, position, view);
            }
        });
        holder.f87821a.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.reader.epub.m1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FontDownloadAdapter.m95287n(this.f88062a, position, holder, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public C23601b onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C23601b(LayoutInflater.from(parent.getContext()).inflate(C23502R.layout.lib_reader_item_font_download, parent, false));
    }

    /* renamed from: u */
    public void m95294u(int position) {
        this.f87816c = position;
    }

    /* renamed from: v */
    public void m95295v(InterfaceC23602c onFontAdapterItemClickListener) {
        this.f87817d = onFontAdapterItemClickListener;
    }

    /* renamed from: w */
    public final void m95296w(int position, C23601b holder) {
        if (this.f87814a.get(position).getDownLoadState() == BookFont.DownLoadState.Normal.ordinal()) {
            this.f87814a.get(position).setDownLoadState(BookFont.DownLoadState.DownLoading.ordinal());
            holder.f87825e.setImageResource(C23502R.mipmap.lib_reader_font_pause);
            holder.f87824d.setText(String.format(holder.f87821a.getContext().getResources().getString(C23502R.string.lib_reader_font_downloading), 0) + C34306j.f129810a);
            C23882g.m97070j().m97077i(holder.f87821a.getContext(), position, this.f87814a.get(position), new C23600a(position, holder));
        }
    }

    public FontDownloadAdapter(List<BookFont> list, float density) {
        this.f87814a = list;
        this.f87815b = density;
    }

    /* renamed from: n */
    public static /* synthetic */ void m95287n(FontDownloadAdapter fontDownloadAdapter, int i11, C23601b c23601b, View view) {
        InterfaceC23602c interfaceC23602c;
        fontDownloadAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (i11 != fontDownloadAdapter.f87816c && c23601b.f87825e.getVisibility() != 0 && (interfaceC23602c = fontDownloadAdapter.f87817d) != null) {
            interfaceC23602c.mo95308a(i11);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: o */
    public static /* synthetic */ void m95288o(FontDownloadAdapter fontDownloadAdapter, C23601b c23601b, int i11, View view) {
        fontDownloadAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (C23883h.m97086g(c23601b.itemView.getContext())) {
            int downLoadState = fontDownloadAdapter.f87814a.get(i11).getDownLoadState();
            if (downLoadState == BookFont.DownLoadState.Normal.ordinal()) {
                fontDownloadAdapter.m95296w(i11, c23601b);
            } else if (downLoadState == BookFont.DownLoadState.DownLoading.ordinal()) {
                fontDownloadAdapter.m95291r(i11, c23601b);
            }
        } else {
            C6518a.m23606k(c23601b.itemView.getContext(), c23601b.itemView.getContext().getResources().getString(C23502R.string.lib_reader_network_unconnected)).m23623s();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        m95292s((C23601b) holder, position);
    }

    /* renamed from: r */
    public final void m95291r(int position, C23601b holder) {
        holder.f87825e.setImageResource(C23502R.mipmap.lib_reader_font_download);
        holder.f87824d.setVisibility(0);
        holder.f87824d.setText(C23883h.m97092m(this.f87814a.get(position).getSize(), 2));
        this.f87814a.get(position).setDownLoadState(BookFont.DownLoadState.Normal.ordinal());
        C23882g.m97070j().m97071c(position);
    }
}
