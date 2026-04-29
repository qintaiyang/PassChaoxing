package com.chaoxing.reader.pdz.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.reader.C23502R;
import com.chaoxing.reader.pdz.bean.BookNote;
import com.chaoxing.reader.pdz.widget.BaseRvAdapter;
import com.chaoxing.reader.pdz.widget.BookMenuView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import gr.C33381a;
import java.util.List;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BookMenuNoteView extends RelativeLayout implements BaseRvAdapter.InterfaceC23839a, InterfaceC37623e {

    /* renamed from: a */
    public LinearLayout f89357a;

    /* renamed from: b */
    public SwipeRecyclerView f89358b;

    /* renamed from: c */
    public C23849b f89359c;

    /* renamed from: d */
    public InterfaceC37626h f89360d;

    /* renamed from: e */
    public BookMenuView.InterfaceC23852b f89361e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.widget.BookMenuNoteView$a */
    public class C23848a implements InterfaceC37626h {
        public C23848a() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f swipeLeftMenu, C37624f swipeRightMenu, int viewType) {
            BookMenuNoteView.this.m96696b(swipeRightMenu);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.widget.BookMenuNoteView$b */
    public class C23849b extends BaseRvAdapter<BookNote> {

        /* renamed from: c */
        public Context f89363c;

        public C23849b(Context context) {
            this.f89363c = context;
        }

        @Override // com.chaoxing.reader.pdz.widget.BaseRvAdapter
        /* renamed from: q */
        public BaseRvViewHolder<BookNote> mo96667q(@NonNull ViewGroup parent, int viewType) {
            return BookMenuNoteView.this.new C23850c(LayoutInflater.from(this.f89363c).inflate(C23502R.layout.lib_reader_pdz_item_book_note, parent, false));
        }

        @Override // com.chaoxing.reader.pdz.widget.BaseRvAdapter
        /* renamed from: o */
        public void mo96665o(@NonNull BaseRvViewHolder<BookNote> holder, int position) {
            holder.mo96672j(m96664n().get(position));
            holder.mo96673k(this.f89325b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.pdz.widget.BookMenuNoteView$c */
    public class C23850c extends BaseRvViewHolder<BookNote> {

        /* renamed from: b */
        public TextView f89365b;

        /* renamed from: c */
        public TextView f89366c;

        public C23850c(View itemView) {
            super(itemView);
        }

        @Override // com.chaoxing.reader.pdz.widget.BaseRvViewHolder
        /* renamed from: m */
        public void mo96675m(View itemView) {
            this.f89365b = (TextView) itemView.findViewById(C23502R.id.tv_note_pageType);
            this.f89366c = (TextView) itemView.findViewById(C23502R.id.tv_note_pageNum);
        }

        @Override // com.chaoxing.reader.pdz.widget.BaseRvViewHolder
        /* renamed from: n, reason: merged with bridge method [inline-methods] */
        public void mo96672j(BookNote data) {
            this.f89365b.setText(C33381a.m135253i(data.getPageType()));
            this.f89366c.setText(String.format("第%d页", Integer.valueOf(data.getPageNo())));
        }

        @Override // com.chaoxing.reader.pdz.widget.BaseRvViewHolder, android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // com.chaoxing.reader.pdz.widget.BaseRvViewHolder
        /* renamed from: k */
        public void mo96673k(BaseRvAdapter.InterfaceC23839a onItemClickListener) {
        }

        @Override // com.chaoxing.reader.pdz.widget.BaseRvViewHolder
        /* renamed from: l */
        public void mo96674l() {
        }
    }

    public BookMenuNoteView(Context context) {
        this(context, null);
    }

    public BookMenuNoteView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: d */
    private void m96693d() {
        this.f89360d = new C23848a();
    }

    /* renamed from: e */
    private void m96694e() {
        this.f89359c.m96670t(this);
    }

    /* renamed from: f */
    private void m96695f() {
        this.f89357a = (LinearLayout) findViewById(C23502R.id.ll_book_note_empty);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C23502R.id.rv_book_note);
        this.f89358b = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        this.f89358b.addItemDecoration(new RvDividerItemDecoration(C23502R.color.lib_reader_color_pdz_item_divider, 1, true));
        this.f89358b.setSwipeMenuCreator(this.f89360d);
        this.f89358b.setOnItemMenuClickListener(this);
        C23849b c23849b = new C23849b(getContext());
        this.f89359c = c23849b;
        this.f89358b.setAdapter(c23849b);
    }

    @Override // com.chaoxing.reader.pdz.widget.BaseRvAdapter.InterfaceC23839a
    /* renamed from: a */
    public void mo96671a(View view, int position) {
        BookMenuView.InterfaceC23852b interfaceC23852b = this.f89361e;
        if (interfaceC23852b != null) {
            interfaceC23852b.mo96438b(this.f89359c.m96664n().get(position));
        }
    }

    @Override // m30.InterfaceC37623e
    /* renamed from: a7 */
    public void mo23861a7(C37625g menuBridge, int position) {
        if (this.f89361e != null) {
            menuBridge.m154649a();
            this.f89361e.mo96437a(this.f89359c.m96664n().get(position));
        }
    }

    /* renamed from: b */
    public void m96696b(C37624f menu) {
        C37627i c37627i = new C37627i(getContext());
        c37627i.m154664m(getContext().getResources().getColor(C23502R.color.lib_reader_color_pdz_item_delete_color));
        c37627i.m154677z((int) C6514d.m23592a(getContext(), 50.0f));
        c37627i.m154666o((int) C6514d.m23592a(getContext(), 50.0f));
        c37627i.m154674w(14);
        c37627i.m154672u(getContext().getResources().getColor(C23502R.color.lib_reader_color_pdz_white));
        c37627i.m154670s("删除");
        menu.m154641a(c37627i);
    }

    /* renamed from: c */
    public void m96697c(int position) {
        this.f89359c.notifyItemRemoved(position);
        this.f89357a.setVisibility(this.f89359c.m96664n().isEmpty() ? 0 : 8);
    }

    /* renamed from: g */
    public void m96698g(List<BookNote> list) {
        this.f89359c.m96669s(list);
        this.f89357a.setVisibility(list.isEmpty() ? 0 : 8);
    }

    public void setListener(BookMenuView.InterfaceC23852b onMenuItemClickListener) {
        this.f89361e = onMenuItemClickListener;
    }

    public BookMenuNoteView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m96693d();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        m96695f();
        m96694e();
    }
}
