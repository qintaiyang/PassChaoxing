package com.chaoxing.reader.epub;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.reader.C23502R;
import com.chaoxing.reader.epub.mark.BookMarks;
import com.chaoxing.reader.epub.nativeapi.Catalog;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BookmarkAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public List<BookMarks> f87561a;

    /* renamed from: b */
    public InterfaceC23536a f87562b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.BookmarkAdapter$a */
    public interface InterfaceC23536a {
        /* renamed from: a */
        C23669p mo94881a();

        /* renamed from: b */
        Catalog mo94882b(BookMarks marks);

        /* renamed from: d */
        void mo94883d(BookMarks marks);

        /* renamed from: e */
        int mo94884e(BookMarks marks);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.BookmarkAdapter$b */
    public static class C23537b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f87563a;

        /* renamed from: b */
        public TextView f87564b;

        /* renamed from: c */
        public TextView f87565c;

        /* renamed from: d */
        public TextView f87566d;

        /* renamed from: e */
        public ImageView f87567e;

        public C23537b(View itemView) {
            super(itemView);
            this.f87563a = itemView;
            this.f87564b = (TextView) itemView.findViewById(C23502R.id.tv_content);
            this.f87565c = (TextView) itemView.findViewById(C23502R.id.tv_pageNo);
            this.f87566d = (TextView) itemView.findViewById(C23502R.id.tv_fileId);
            this.f87567e = (ImageView) itemView.findViewById(C23502R.id.divider);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<BookMarks> list = this.f87561a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: o */
    public BookMarks m94879o(int position) {
        return this.f87561a.get(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C23537b(LayoutInflater.from(parent.getContext()).inflate(C23502R.layout.lib_reader_epub_bookmark_list_item, parent, false));
    }

    /* renamed from: p */
    public void m94880p(InterfaceC23536a adapterCallback) {
        this.f87562b = adapterCallback;
    }

    public BookmarkAdapter(List<BookMarks> bookMarks) {
        new ArrayList();
        this.f87561a = bookMarks;
    }

    /* renamed from: n */
    public static /* synthetic */ void m94878n(BookmarkAdapter bookmarkAdapter, int i11, View view) {
        bookmarkAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC23536a interfaceC23536a = bookmarkAdapter.f87562b;
        if (interfaceC23536a != null) {
            interfaceC23536a.mo94883d(bookmarkAdapter.f87561a.get(i11));
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, @SuppressLint({"RecyclerView"}) final int position) {
        String str;
        NBSActionInstrumentation.setRowTagForList(holder, position);
        C23537b c23537b = (C23537b) holder;
        BookMarks bookMarks = this.f87561a.get(position);
        Context context = c23537b.f87563a.getContext();
        int iM95359m = this.f87562b.mo94881a().m95578o().m95359m();
        if (iM95359m == 3) {
            c23537b.f87564b.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_catalog_title_night));
            c23537b.f87566d.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_catalog_title_night));
            c23537b.f87565c.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_catalog_page_number_night));
        } else {
            c23537b.f87564b.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_catalog_title));
            c23537b.f87566d.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_catalog_page_number));
            c23537b.f87565c.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_catalog_page_number));
        }
        if (iM95359m != 3 && iM95359m != 2) {
            c23537b.f87567e.setBackgroundColor(context.getResources().getColor(C23502R.color.lib_reader_dash_divider_color));
        } else {
            c23537b.f87567e.setBackgroundColor(context.getResources().getColor(C23502R.color.lib_reader_dash_divider_color_night));
        }
        c23537b.f87564b.setText(bookMarks.getContent());
        int iMo94884e = this.f87562b.mo94884e(bookMarks);
        String str2 = "";
        if (iMo94884e > 0) {
            str2 = iMo94884e + "";
        }
        c23537b.f87565c.setText(str2);
        Catalog catalogMo94882b = this.f87562b.mo94882b(bookMarks);
        if (catalogMo94882b != null) {
            str = catalogMo94882b.title;
        } else {
            str = null;
        }
        c23537b.f87566d.setText(str);
        c23537b.f87563a.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.reader.epub.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BookmarkAdapter.m94878n(this.f87982a, position, view);
            }
        });
    }
}
