package com.chaoxing.reader.pdz.widget;

import android.content.Context;
import android.text.format.DateFormat;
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
import com.chaoxing.reader.pdz.widget.BaseRvAdapter;
import com.chaoxing.reader.pdz.widget.BookMenuView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import gr.C33381a;
import java.util.List;
import l30.C37317b;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import p929rq.C39596d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BookMenuMarkView extends RelativeLayout implements BaseRvAdapter.InterfaceC23839a, View.OnClickListener, InterfaceC37623e {

    /* renamed from: a */
    public LinearLayout f89345a;

    /* renamed from: b */
    public SwipeRecyclerView f89346b;

    /* renamed from: c */
    public C23846b f89347c;

    /* renamed from: d */
    public InterfaceC37626h f89348d;

    /* renamed from: e */
    public BookMenuView.InterfaceC23852b f89349e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.widget.BookMenuMarkView$a */
    public class C23845a implements InterfaceC37626h {
        public C23845a() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f swipeLeftMenu, C37624f swipeRightMenu, int viewType) {
            BookMenuMarkView.this.m96690b(swipeRightMenu);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.widget.BookMenuMarkView$b */
    public class C23846b extends BaseRvAdapter<C39596d> {

        /* renamed from: c */
        public Context f89351c;

        public C23846b(Context context) {
            this.f89351c = context;
        }

        @Override // com.chaoxing.reader.pdz.widget.BaseRvAdapter
        /* renamed from: q */
        public BaseRvViewHolder<C39596d> mo96667q(@NonNull ViewGroup parent, int viewType) {
            return BookMenuMarkView.this.new C23847c(LayoutInflater.from(this.f89351c).inflate(C23502R.layout.lib_reader_pdz_item_book_mark, parent, false));
        }

        @Override // com.chaoxing.reader.pdz.widget.BaseRvAdapter
        /* renamed from: o */
        public void mo96665o(@NonNull BaseRvViewHolder<C39596d> holder, int position) {
            holder.mo96672j(m96664n().get(position));
            holder.mo96673k(this.f89325b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.pdz.widget.BookMenuMarkView$c */
    public class C23847c extends BaseRvViewHolder<C39596d> {

        /* renamed from: b */
        public TextView f89353b;

        /* renamed from: c */
        public TextView f89354c;

        /* renamed from: d */
        public TextView f89355d;

        public C23847c(View itemView) {
            super(itemView);
        }

        @Override // com.chaoxing.reader.pdz.widget.BaseRvViewHolder
        /* renamed from: m */
        public void mo96675m(View itemView) {
            this.f89353b = (TextView) itemView.findViewById(C23502R.id.tv_mark_pageType);
            this.f89354c = (TextView) itemView.findViewById(C23502R.id.tv_mark_pageNum);
            this.f89355d = (TextView) itemView.findViewById(C23502R.id.tv_mark_time);
        }

        @Override // com.chaoxing.reader.pdz.widget.BaseRvViewHolder
        /* renamed from: n, reason: merged with bridge method [inline-methods] */
        public void mo96672j(C39596d data) {
            this.f89353b.setText(C33381a.m135253i(data.m160654c()));
            String string = DateFormat.format(C37317b.f137893b, data.m160658g()).toString();
            String string2 = DateFormat.format(C37317b.f137893b, System.currentTimeMillis()).toString();
            TextView textView = this.f89355d;
            if (string2.equals(string)) {
                string = "今天";
            }
            textView.setText(string);
            this.f89354c.setText(String.format("第%d页", Integer.valueOf(data.m160653b())));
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

    public BookMenuMarkView(Context context) {
        this(context, null);
    }

    public BookMenuMarkView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: c */
    private void m96687c() {
        this.f89348d = new C23845a();
    }

    /* renamed from: d */
    private void m96688d() {
        this.f89347c.m96670t(this);
    }

    /* renamed from: e */
    private void m96689e() {
        this.f89345a = (LinearLayout) findViewById(C23502R.id.ll_book_mark_empty);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C23502R.id.rv_book_mark);
        this.f89346b = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        this.f89346b.addItemDecoration(new RvDividerItemDecoration(C23502R.color.lib_reader_color_pdz_item_divider, 1, true));
        this.f89346b.setSwipeMenuCreator(this.f89348d);
        this.f89346b.setOnItemMenuClickListener(this);
        C23846b c23846b = new C23846b(getContext());
        this.f89347c = c23846b;
        this.f89346b.setAdapter(c23846b);
    }

    @Override // com.chaoxing.reader.pdz.widget.BaseRvAdapter.InterfaceC23839a
    /* renamed from: a */
    public void mo96671a(View view, int position) {
        BookMenuView.InterfaceC23852b interfaceC23852b = this.f89349e;
        if (interfaceC23852b != null) {
            interfaceC23852b.mo96440d(this.f89347c.m96664n().get(position));
        }
    }

    /* renamed from: b */
    public void m96690b(C37624f menu) {
        C37627i c37627i = new C37627i(getContext());
        c37627i.m154664m(getContext().getResources().getColor(C23502R.color.lib_reader_color_pdz_item_delete_color));
        c37627i.m154677z((int) C6514d.m23592a(getContext(), 50.0f));
        c37627i.m154666o((int) C6514d.m23592a(getContext(), 50.0f));
        c37627i.m154674w(14);
        c37627i.m154672u(getContext().getResources().getColor(C23502R.color.lib_reader_color_pdz_white));
        c37627i.m154670s("删除");
        menu.m154641a(c37627i);
    }

    /* renamed from: f */
    public void m96691f(List<C39596d> list) {
        this.f89345a.setVisibility(list.isEmpty() ? 0 : 8);
        this.f89347c.m96669s(list);
    }

    public void setListener(BookMenuView.InterfaceC23852b onMenuItemClickListener) {
        this.f89349e = onMenuItemClickListener;
    }

    public BookMenuMarkView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m96687c();
    }

    @Override // m30.InterfaceC37623e
    /* renamed from: a7 */
    public void mo23861a7(C37625g menuBridge, int position) {
        int i11;
        menuBridge.m154649a();
        this.f89349e.mo96441e(this.f89347c.m96664n().get(position));
        this.f89347c.notifyItemRemoved(position);
        LinearLayout linearLayout = this.f89345a;
        if (this.f89347c.m96664n().isEmpty()) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        linearLayout.setVisibility(i11);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        m96689e();
        m96688d();
    }
}
