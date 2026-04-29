package com.chaoxing.reader.epub;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.reader.C23502R;
import com.chaoxing.reader.CReader;
import com.chaoxing.reader.epub.mark.BookMarks;
import com.chaoxing.reader.epub.mark.PageMark;
import com.chaoxing.reader.epub.nativeapi.Catalog;
import com.chaoxing.reader.util.C23883h;
import com.chaoxing.reader.util.C23893r;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p863pq.C39128d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class DashAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<PageMark> f87634a;

    /* renamed from: b */
    public InterfaceC23558d f87635b;

    /* renamed from: c */
    public final View.OnClickListener f87636c = new ViewOnClickListenerC23556b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.DashAdapter$a */
    public class C23555a implements InterfaceC23677r1 {

        /* renamed from: a */
        public final /* synthetic */ C23557c f87637a;

        /* renamed from: b */
        public final /* synthetic */ int f87638b;

        public C23555a(final C23557c val$noteHolder, final int val$position) {
            this.f87637a = val$noteHolder;
            this.f87638b = val$position;
        }

        @Override // com.chaoxing.reader.epub.InterfaceC23677r1
        /* renamed from: a */
        public void mo94982a(MarkNote note) {
            if (note == null) {
                this.f87637a.f87646f.setVisibility(8);
                return;
            }
            if (!TextUtils.isEmpty(note.getContent())) {
                this.f87637a.f87646f.setTag(Integer.valueOf(this.f87638b));
                this.f87637a.f87646f.setOnClickListener(DashAdapter.this.f87636c);
                this.f87637a.f87646f.setVisibility(0);
                this.f87637a.f87645e.setText(C39128d.m159341a(note.getContent()));
            }
            if (TextUtils.isEmpty(note.getTitle())) {
                this.f87637a.f87649i.setVisibility(8);
            } else {
                this.f87637a.f87649i.setVisibility(0);
                this.f87637a.f87649i.setText(C39128d.m159341a(note.getTitle()));
            }
        }

        @Override // com.chaoxing.reader.epub.InterfaceC23677r1
        /* renamed from: b */
        public void mo94983b(List<MarkNote> noteList) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.epub.DashAdapter$b */
    public class ViewOnClickListenerC23556b implements View.OnClickListener {
        public ViewOnClickListenerC23556b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (DashAdapter.this.f87635b != null) {
                if (view instanceof RelativeLayout) {
                    DashAdapter.this.f87635b.mo94995c((PageMark) DashAdapter.this.f87634a.get(((Integer) view.getTag()).intValue()));
                } else {
                    PageMark pageMark = (PageMark) DashAdapter.this.f87634a.get(((Integer) view.getTag()).intValue());
                    BookMarks bookMarks = new BookMarks();
                    bookMarks.setOffset(pageMark.getOffset());
                    bookMarks.setContentId(pageMark.getContentId());
                    bookMarks.setFileId(pageMark.getFileId());
                    DashAdapter.this.f87635b.mo94996d(bookMarks);
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.DashAdapter$c */
    public static class C23557c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final View f87641a;

        /* renamed from: b */
        public final TextView f87642b;

        /* renamed from: c */
        public final TextView f87643c;

        /* renamed from: d */
        public final TextView f87644d;

        /* renamed from: e */
        public final TextView f87645e;

        /* renamed from: f */
        public final RelativeLayout f87646f;

        /* renamed from: g */
        public final TextView f87647g;

        /* renamed from: h */
        public final ImageView f87648h;

        /* renamed from: i */
        public final TextView f87649i;

        public C23557c(View itemView) {
            super(itemView);
            this.f87641a = itemView;
            this.f87642b = (TextView) itemView.findViewById(C23502R.id.tv_fileId);
            this.f87643c = (TextView) itemView.findViewById(C23502R.id.tv_content);
            this.f87644d = (TextView) itemView.findViewById(C23502R.id.tv_pageNo);
            this.f87645e = (TextView) itemView.findViewById(C23502R.id.tv_mark_note);
            this.f87646f = (RelativeLayout) itemView.findViewById(C23502R.id.markNoteLayout);
            this.f87647g = (TextView) itemView.findViewById(C23502R.id.tv_create_time);
            this.f87648h = (ImageView) itemView.findViewById(C23502R.id.divider);
            this.f87649i = (TextView) itemView.findViewById(C23502R.id.tv_mark_title);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.DashAdapter$d */
    public interface InterfaceC23558d {
        /* renamed from: a */
        C23669p mo94993a();

        /* renamed from: b */
        Catalog mo94994b(BookMarks marks);

        /* renamed from: c */
        void mo94995c(PageMark pageMark);

        /* renamed from: d */
        void mo94996d(BookMarks marks);

        /* renamed from: e */
        int mo94997e(BookMarks marks);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f87634a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C23557c(LayoutInflater.from(parent.getContext()).inflate(C23502R.layout.lib_reader_epub_dash_list_item, parent, false));
    }

    /* renamed from: q */
    public PageMark m94980q(int position) {
        return this.f87634a.get(position);
    }

    /* renamed from: r */
    public void m94981r(InterfaceC23558d onItemClickListener) {
        this.f87635b = onItemClickListener;
    }

    public DashAdapter(List<PageMark> list) {
        this.f87634a = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, @SuppressLint({"RecyclerView"}) int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        C23557c c23557c = (C23557c) holder;
        if (!C23893r.m97227e(this.f87634a)) {
            Context context = c23557c.f87641a.getContext();
            int iM95359m = this.f87635b.mo94993a().m95578o().m95359m();
            if (iM95359m == 3) {
                c23557c.f87643c.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_catalog_title_night));
                c23557c.f87642b.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_catalog_title_night));
                c23557c.f87644d.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_catalog_page_number_night));
                c23557c.f87645e.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_catalog_page_number_night));
                c23557c.f87649i.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_catalog_page_number_night));
                c23557c.f87647g.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_catalog_page_number_night));
            } else {
                c23557c.f87643c.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_catalog_title));
                c23557c.f87642b.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_color_333333));
                c23557c.f87644d.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_catalog_page_number));
                c23557c.f87645e.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_catalog_page_number));
                c23557c.f87649i.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_catalog_page_number));
                c23557c.f87647g.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_catalog_page_number));
            }
            if (iM95359m != 3 && iM95359m != 2) {
                c23557c.f87648h.setBackgroundColor(context.getResources().getColor(C23502R.color.lib_reader_dash_divider_color));
            } else {
                c23557c.f87648h.setBackgroundColor(context.getResources().getColor(C23502R.color.lib_reader_dash_divider_color_night));
            }
            PageMark pageMark = this.f87634a.get(position);
            String content = pageMark.getContent();
            if (!TextUtils.isEmpty(content)) {
                c23557c.f87643c.setVisibility(0);
                c23557c.f87643c.setText(C39128d.m159341a(content));
            } else {
                c23557c.f87643c.setVisibility(4);
            }
            c23557c.f87642b.setVisibility(8);
            c23557c.f87646f.setVisibility(8);
            c23557c.f87647g.setText(C23883h.m97080a(pageMark.getCreateTime()));
            BookMarks bookMarks = new BookMarks();
            bookMarks.setFileId(pageMark.getFileId());
            bookMarks.setContentId(pageMark.getContentId());
            bookMarks.setOffset(pageMark.getOffset());
            String str = null;
            if (CReader.get().isShowNote()) {
                CReader.get().loadNote((Activity) context, null, pageMark, new C23555a(c23557c, position));
            }
            int iMo94997e = this.f87635b.mo94997e(bookMarks);
            String str2 = "";
            if (iMo94997e > 0) {
                str2 = iMo94997e + "";
            }
            Catalog catalogMo94994b = this.f87635b.mo94994b(bookMarks);
            if (catalogMo94994b != null) {
                str = catalogMo94994b.title;
            }
            c23557c.f87642b.setText(str);
            c23557c.f87644d.setText(str2);
            if (position == 0) {
                c23557c.f87642b.setVisibility(0);
            } else if (position <= this.f87634a.size() - 1) {
                if (this.f87634a.get(position - 1).getFileId() == pageMark.getFileId()) {
                    c23557c.f87642b.setVisibility(8);
                } else {
                    c23557c.f87642b.setVisibility(0);
                }
            }
        }
        c23557c.f87641a.setOnClickListener(this.f87636c);
        c23557c.f87641a.setTag(Integer.valueOf(position));
    }
}
