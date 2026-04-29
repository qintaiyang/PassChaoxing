package com.chaoxing.reader.epub;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.reader.C23502R;
import com.chaoxing.reader.epub.EpubPage;
import com.chaoxing.reader.epub.mark.BookMarks;
import com.chaoxing.reader.epub.mark.PageMark;
import com.chaoxing.reader.epub.widget.PageView;
import com.chaoxing.reader.util.C23893r;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import io.noties.markwon.image.C34306j;
import java.util.ArrayList;
import java.util.List;
import p863pq.C39126b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class EpubPagerAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public List<C23717z1<EpubPage>> f87760a;

    /* renamed from: e */
    public C23669p f87764e;

    /* renamed from: g */
    public InterfaceC23711x1 f87766g;

    /* renamed from: b */
    public List<PageMark> f87761b = new ArrayList();

    /* renamed from: c */
    public List<PageMark> f87762c = new ArrayList();

    /* renamed from: d */
    public List<BookMarks> f87763d = new ArrayList();

    /* renamed from: f */
    public final ColorDrawable f87765f = new ColorDrawable(0);

    /* renamed from: h */
    public boolean f87767h = true;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(@NonNull RecyclerView.ViewHolder holder) {
        C23594a c23594a = (C23594a) holder;
        InterfaceC23711x1 interfaceC23711x1 = this.f87766g;
        if (interfaceC23711x1 != null) {
            interfaceC23711x1.mo95165i(c23594a.f87768a.m95812b());
        }
        super.onViewRecycled(holder);
    }

    /* renamed from: s */
    public void m95204s() {
        for (int i11 = 0; i11 < getItemCount(); i11++) {
            EpubPage epubPageM95812b = m95201p(i11).m95812b();
            if (epubPageM95812b != null) {
                Bitmap bitmapM95181a = epubPageM95812b.m95181a();
                epubPageM95812b.m95189i(null);
                if (bitmapM95181a != null && !bitmapM95181a.isRecycled()) {
                    bitmapM95181a.recycle();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.EpubPagerAdapter$a */
    public static class C23594a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public C23717z1<EpubPage> f87768a;

        /* renamed from: b */
        public View f87769b;

        /* renamed from: c */
        public TextView f87770c;

        /* renamed from: d */
        public PageView f87771d;

        /* renamed from: e */
        public View f87772e;

        /* renamed from: f */
        public View f87773f;

        /* renamed from: g */
        public TextView f87774g;

        /* renamed from: h */
        public TextView f87775h;

        /* renamed from: i */
        public ImageView f87776i;

        public C23594a(View itemView) {
            super(itemView);
            this.f87769b = itemView;
            this.f87771d = (PageView) itemView.findViewById(C23502R.id.page_view);
            this.f87770c = (TextView) itemView.findViewById(C23502R.id.tv_chapter);
            this.f87772e = itemView.findViewById(C23502R.id.loading_status);
            this.f87773f = itemView.findViewById(C23502R.id.pb_loading);
            this.f87774g = (TextView) itemView.findViewById(C23502R.id.tv_message);
            this.f87775h = (TextView) itemView.findViewById(C23502R.id.tv_page_number);
            this.f87776i = (ImageView) itemView.findViewById(C23502R.id.bookMarkIconIv);
        }
    }

    /* renamed from: A */
    public final void m95195A(C23594a viewHolder, Context context) {
        if (this.f87764e.m95578o().m95359m() == 3) {
            viewHolder.f87770c.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_chapter_night));
            viewHolder.f87775h.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_paging_night));
            viewHolder.f87774g.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_page_text_night));
        } else {
            viewHolder.f87770c.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_chapter));
            viewHolder.f87775h.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_paging));
            viewHolder.f87774g.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_page_text));
        }
    }

    /* renamed from: B */
    public void m95196B(boolean show) {
        this.f87767h = show;
    }

    /* renamed from: C */
    public void m95197C(int position, boolean addBookMark) {
        C23717z1<EpubPage> c23717z1;
        List<C23717z1<EpubPage>> list = this.f87760a;
        if (list == null || list.size() <= 0 || position < 0 || position > this.f87760a.size() - 1 || (c23717z1 = this.f87760a.get(position)) == null || c23717z1.m95812b() == null) {
            return;
        }
        c23717z1.m95812b().m95188h(addBookMark);
        this.f87760a.set(position, c23717z1);
    }

    /* renamed from: D */
    public void m95198D(int position, C23717z1<EpubPage> newItem) {
        if (position < 0 || position >= getItemCount()) {
            return;
        }
        this.f87760a.set(position, newItem);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<C23717z1<EpubPage>> list = this.f87760a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: n */
    public List<BookMarks> m95199n() {
        return this.f87763d;
    }

    /* renamed from: o */
    public List<PageMark> m95200o() {
        return this.f87762c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C23594a(LayoutInflater.from(parent.getContext()).inflate(C23502R.layout.lib_reader_item_page, parent, false));
    }

    /* renamed from: p */
    public C23717z1<EpubPage> m95201p(int position) {
        if (!C23893r.m97227e(this.f87760a) && position >= 0 && position <= this.f87760a.size() - 1) {
            return this.f87760a.get(position);
        }
        return null;
    }

    /* renamed from: q */
    public List<C23717z1<EpubPage>> m95202q() {
        return this.f87760a;
    }

    /* renamed from: r */
    public List<PageMark> m95203r() {
        return this.f87761b;
    }

    /* renamed from: t */
    public void m95205t(List<BookMarks> bookMarkList) {
        this.f87763d = bookMarkList;
    }

    /* renamed from: u */
    public void m95206u(C23669p documentBinding) {
        this.f87764e = documentBinding;
    }

    /* renamed from: v */
    public void m95207v(List<PageMark> markList) {
        this.f87762c = markList;
    }

    /* renamed from: w */
    public void m95208w(List<C23717z1<EpubPage>> pageList) {
        this.f87760a = pageList;
    }

    /* renamed from: x */
    public void m95209x(InterfaceC23711x1 pageListener) {
        this.f87766g = pageListener;
    }

    /* renamed from: y */
    public void m95210y(List<PageMark> markList) {
        this.f87761b = markList;
    }

    /* renamed from: z */
    public final void m95211z(C23594a holder, int position) {
        InterfaceC23711x1 interfaceC23711x1 = this.f87766g;
        holder.f87775h.setText(interfaceC23711x1 != null ? interfaceC23711x1.mo95166j() ? String.format("%d/%d", Integer.valueOf(position + 1), Integer.valueOf(getItemCount())) : this.f87766g.mo95159c() >= 100.0f ? "100%" : String.format("分页中%.0f%s", Float.valueOf(this.f87766g.mo95159c()), C34306j.f129810a) : null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, @SuppressLint({"RecyclerView"}) int position) {
        int i11;
        NBSActionInstrumentation.setRowTagForList(holder, position);
        C23594a c23594a = (C23594a) holder;
        m95195A(c23594a, c23594a.f87769b.getContext());
        C23717z1<EpubPage> c23717z1 = this.f87760a.get(position);
        c23594a.f87768a = c23717z1;
        EpubPage epubPageM95812b = c23717z1.m95812b();
        c23594a.f87771d.setPageListener(this.f87766g);
        c23594a.f87771d.setDrawingCacheEnabled(false);
        c23594a.f87771d.setEpubPage(epubPageM95812b);
        c23594a.f87771d.setMarkList(this.f87761b);
        c23594a.f87771d.setFileIdMarkList(this.f87762c);
        c23594a.f87771d.setStyle(this.f87764e.m95578o().m95359m());
        Bitmap bitmapM95181a = null;
        c23594a.f87770c.setText((CharSequence) null);
        m95211z(c23594a, position);
        if (c23717z1.m95817h()) {
            if (epubPageM95812b != null && epubPageM95812b.m95185e() == EpubPage.PageType.FILE) {
                c23594a.f87773f.setVisibility(0);
            } else {
                c23594a.f87773f.setVisibility(8);
            }
            c23594a.f87774g.setVisibility(8);
            c23594a.f87772e.setVisibility(0);
            c23594a.f87771d.setImageDrawable(this.f87765f);
            return;
        }
        if (c23717z1.m95815f()) {
            c23594a.f87773f.setVisibility(8);
            c23594a.f87774g.setText(c23717z1.m95813c());
            c23594a.f87774g.setVisibility(0);
            c23594a.f87772e.setVisibility(0);
            c23594a.f87771d.setImageDrawable(this.f87765f);
            return;
        }
        c23594a.f87772e.setVisibility(8);
        c23594a.f87773f.setVisibility(8);
        c23594a.f87774g.setVisibility(8);
        if (epubPageM95812b != null && epubPageM95812b.m95183c() != null) {
            BookMarks bookMarksM159290a = C39126b.m159289b().m159290a(epubPageM95812b, this.f87763d);
            ImageView imageView = c23594a.f87776i;
            if (bookMarksM159290a != null && this.f87767h) {
                i11 = 0;
            } else {
                i11 = 4;
            }
            imageView.setVisibility(i11);
        }
        if (epubPageM95812b != null && epubPageM95812b.m95185e() == EpubPage.PageType.FILE) {
            if (this.f87766g != null) {
                c23594a.f87771d.setImageDrawable(this.f87765f);
                this.f87766g.mo95169m(epubPageM95812b);
                m95198D(position, C23717z1.m95810j(epubPageM95812b));
                c23594a.f87773f.setVisibility(0);
                return;
            }
            return;
        }
        if (epubPageM95812b != null && epubPageM95812b.m95183c() != null) {
            bitmapM95181a = epubPageM95812b.m95181a();
        }
        if (bitmapM95181a != null && !bitmapM95181a.isRecycled()) {
            c23594a.f87771d.setImageBitmap(bitmapM95181a);
            InterfaceC23711x1 interfaceC23711x1 = this.f87766g;
            if (interfaceC23711x1 != null) {
                c23594a.f87770c.setText(interfaceC23711x1.mo95167k(epubPageM95812b));
                return;
            }
            return;
        }
        if (epubPageM95812b != null && epubPageM95812b.m95186f() == -1) {
            c23594a.f87771d.setImageDrawable(this.f87765f);
            InterfaceC23711x1 interfaceC23711x12 = this.f87766g;
            if (interfaceC23711x12 != null) {
                c23594a.f87770c.setText(interfaceC23711x12.mo95167k(epubPageM95812b));
                return;
            }
            return;
        }
        c23594a.f87771d.setImageDrawable(this.f87765f);
        this.f87766g.mo95169m(epubPageM95812b);
    }
}
