package com.chaoxing.reader.pdz.widget;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.reader.C23502R;
import com.chaoxing.reader.pdz.widget.BaseRvAdapter;
import com.chaoxing.reader.pdz.widget.BookMenuView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import gr.C33381a;
import java.util.List;
import p929rq.C39594b;
import p929rq.C39595c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BookMenuCatalogView extends RelativeLayout implements BaseRvAdapter.InterfaceC23839a {

    /* renamed from: a */
    public RecyclerView f89336a;

    /* renamed from: b */
    public C23843a f89337b;

    /* renamed from: c */
    public LinearLayoutManager f89338c;

    /* renamed from: d */
    public BookMenuView.InterfaceC23852b f89339d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.widget.BookMenuCatalogView$a */
    public class C23843a extends BaseRvAdapter<C39594b> {

        /* renamed from: c */
        public Context f89340c;

        public C23843a(Context context) {
            this.f89340c = context;
        }

        @Override // com.chaoxing.reader.pdz.widget.BaseRvAdapter
        /* renamed from: q */
        public BaseRvViewHolder<C39594b> mo96667q(@NonNull ViewGroup parent, int viewType) {
            return BookMenuCatalogView.this.new C23844b(LayoutInflater.from(this.f89340c).inflate(C23502R.layout.lib_reader_pdz_item_book_catalog, parent, false));
        }

        @Override // com.chaoxing.reader.pdz.widget.BaseRvAdapter
        /* renamed from: o */
        public void mo96665o(@NonNull BaseRvViewHolder<C39594b> holder, int position) {
            holder.mo96672j(m96664n().get(position));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.pdz.widget.BookMenuCatalogView$b */
    public class C23844b extends BaseRvViewHolder<C39594b> {

        /* renamed from: b */
        public TextView f89342b;

        /* renamed from: c */
        public TextView f89343c;

        public C23844b(View itemView) {
            super(itemView);
        }

        @Override // com.chaoxing.reader.pdz.widget.BaseRvViewHolder
        /* renamed from: m */
        public void mo96675m(View itemView) {
            this.f89342b = (TextView) itemView.findViewById(C23502R.id.tv_catalog_title);
            this.f89343c = (TextView) itemView.findViewById(C23502R.id.tv_catalog_page_num);
        }

        /* renamed from: o */
        public final String m96686o(int level) {
            StringBuilder sb2 = new StringBuilder("");
            for (int i11 = 0; i11 < level; i11++) {
                sb2.append("  ");
            }
            return sb2.toString();
        }

        @Override // com.chaoxing.reader.pdz.widget.BaseRvViewHolder
        /* renamed from: n, reason: merged with bridge method [inline-methods] */
        public void mo96672j(C39594b data) {
            int i11;
            int i12;
            int i13;
            String strM160632d = data.m160632d();
            if (TextUtils.isEmpty(strM160632d)) {
                strM160632d = C33381a.m135252h(data.m160634f());
            }
            this.f89342b.setText(m96686o(data.m160631c()) + strM160632d);
            TextView textView = this.f89342b;
            Resources resources = BookMenuCatalogView.this.getContext().getResources();
            if (data.m160639k()) {
                i11 = C23502R.color.lib_reader_color_pdz_item_text_selected;
            } else {
                i11 = C23502R.color.lib_reader_color_pdz_item_text_normal;
            }
            textView.setTextColor(resources.getColor(i11));
            TextView textView2 = this.f89343c;
            if (data.m160634f() == 6) {
                i12 = 0;
            } else {
                i12 = 4;
            }
            textView2.setVisibility(i12);
            this.f89343c.setText(String.valueOf(data.m160633e()));
            TextView textView3 = this.f89343c;
            Resources resources2 = BookMenuCatalogView.this.getContext().getResources();
            if (data.m160639k()) {
                i13 = C23502R.color.lib_reader_color_pdz_item_text_selected;
            } else {
                i13 = C23502R.color.lib_reader_color_pdz_item_text_normal;
            }
            textView3.setTextColor(resources2.getColor(i13));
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

    public BookMenuCatalogView(Context context) {
        super(context);
    }

    public BookMenuCatalogView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    /* renamed from: c */
    private void m96680c() {
        this.f89337b.m96670t(this);
    }

    /* renamed from: d */
    private void m96681d() {
        this.f89336a = (RecyclerView) findViewById(C23502R.id.rv_read_catalog);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 1, false);
        this.f89338c = linearLayoutManager;
        this.f89336a.setLayoutManager(linearLayoutManager);
        this.f89336a.addItemDecoration(new RvDividerItemDecoration(C23502R.color.lib_reader_color_pdz_item_divider, 1));
        C23843a c23843a = new C23843a(getContext());
        this.f89337b = c23843a;
        this.f89336a.setAdapter(c23843a);
    }

    @Override // com.chaoxing.reader.pdz.widget.BaseRvAdapter.InterfaceC23839a
    /* renamed from: a */
    public void mo96671a(View view, int position) {
        BookMenuView.InterfaceC23852b interfaceC23852b = this.f89339d;
        if (interfaceC23852b != null) {
            interfaceC23852b.mo96439c(this.f89337b.m96664n().get(position));
        }
    }

    /* renamed from: b */
    public final int m96682b(int currentPageType, int currentPageNo) {
        List<C39594b> listM96664n = this.f89337b.m96664n();
        int i11 = -1;
        if (listM96664n == null) {
            return -1;
        }
        for (int i12 = 0; i12 < listM96664n.size(); i12++) {
            C39594b c39594b = listM96664n.get(i12);
            int iM160634f = c39594b.m160634f();
            int iM160633e = c39594b.m160633e();
            if (currentPageType == 6) {
                if (i12 < listM96664n.size() - 1) {
                    int iM160633e2 = listM96664n.get(i12 + 1).m160633e();
                    if (currentPageNo >= iM160633e && currentPageNo < iM160633e2 && currentPageType == iM160634f) {
                        c39594b.m160649u(true);
                        i11 = i12;
                    }
                }
                c39594b.m160649u(false);
            } else {
                if (currentPageType == iM160634f) {
                    c39594b.m160649u(true);
                    i11 = i12;
                }
                c39594b.m160649u(false);
            }
        }
        return i11;
    }

    /* renamed from: e */
    public void m96683e(C39595c bookCatalogList) {
        this.f89337b.m96669s(bookCatalogList.f143700b);
    }

    public void setListener(BookMenuView.InterfaceC23852b onMenuItemClickListener) {
        this.f89339d = onMenuItemClickListener;
    }

    public BookMenuCatalogView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    /* renamed from: f */
    public void m96684f(int currentPageType, int currentPageNo) {
        int iM96682b = m96682b(currentPageType, currentPageNo);
        if (iM96682b != -1) {
            this.f89338c.scrollToPositionWithOffset(iM96682b, 0);
            this.f89337b.notifyDataSetChanged();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        m96681d();
        m96680c();
    }
}
