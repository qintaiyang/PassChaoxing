package com.fanzhou.scholarship.p293ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import bw.C3030c;
import com.chaoxing.core.util.C6782k;
import com.fanzhou.C25727R;
import com.fanzhou.document.SearchResultInfo;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.scholarship.ui.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26022m extends BaseAdapter {

    /* renamed from: a */
    public ArrayList<Map<String, Object>> f99821a;

    /* renamed from: b */
    public LayoutInflater f99822b;

    /* renamed from: c */
    public int f99823c;

    /* renamed from: d */
    public final int f99824d;

    /* renamed from: e */
    public final int f99825e;

    /* renamed from: f */
    public final int f99826f;

    /* renamed from: g */
    public final int f99827g;

    /* renamed from: h */
    public final int f99828h;

    /* renamed from: i */
    public final int f99829i;

    /* renamed from: j */
    public final int f99830j;

    /* renamed from: k */
    public int f99831k;

    /* renamed from: l */
    public b f99832l;

    /* renamed from: m */
    public ListView f99833m;

    /* renamed from: n */
    public Map<String, String> f99834n;

    /* renamed from: o */
    public boolean f99835o;

    /* renamed from: p */
    public int f99836p;

    /* renamed from: q */
    public int f99837q;

    /* renamed from: r */
    public d f99838r;

    /* renamed from: s */
    public C25836a f99839s;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.m$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f99840a;

        public a(final int val$position) {
            this.f99840a = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C26022m.this.f99838r != null) {
                C26022m.this.f99838r.onDelete(this.f99840a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.m$b */
    public interface b {
        /* renamed from: a */
        void mo106138a(String pdfUrl);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.m$c */
    public final class c {

        /* renamed from: a */
        public ImageView f99842a;

        /* renamed from: b */
        public TextView f99843b;

        /* renamed from: c */
        public TextView f99844c;

        /* renamed from: d */
        public TextView f99845d;

        /* renamed from: e */
        public ImageView f99846e;

        public c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.m$d */
    public interface d {
        void onDelete(int position);
    }

    public C26022m(Context context, ArrayList<Map<String, Object>> list) {
        this.f99824d = 0;
        this.f99825e = 1;
        this.f99826f = 2;
        this.f99827g = 3;
        this.f99828h = 5;
        this.f99829i = 8;
        this.f99830j = 9;
        this.f99835o = false;
        this.f99836p = -1;
        this.f99839s = C25836a.m105597h();
        this.f99822b = LayoutInflater.from(context);
        this.f99821a = list;
        this.f99823c = C25727R.layout.search_results_book_list_item;
    }

    /* renamed from: h */
    public void m106258h() {
        this.f99834n = null;
    }

    /* renamed from: b */
    public b m106252b() {
        return this.f99832l;
    }

    /* renamed from: c */
    public int m106253c() {
        return this.f99831k;
    }

    /* renamed from: d */
    public ListView m106254d() {
        return this.f99833m;
    }

    /* renamed from: e */
    public boolean m106255e() {
        return this.f99835o;
    }

    /* renamed from: f */
    public void m106256f(b bookDownloadHandler) {
        this.f99832l = bookDownloadHandler;
    }

    /* renamed from: g */
    public void m106257g(int clickItem) {
        this.f99836p = clickItem;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f99821a.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int arg0) {
        return this.f99821a.get(arg0);
    }

    @Override // android.widget.Adapter
    public long getItemId(int arg0) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertview, ViewGroup parent) {
        View viewInflate;
        c cVar;
        if (convertview == null) {
            cVar = new c();
            viewInflate = this.f99822b.inflate(this.f99823c, (ViewGroup) null);
            cVar.f99842a = (ImageView) viewInflate.findViewById(C25727R.id.ivCover);
            cVar.f99843b = (TextView) viewInflate.findViewById(C25727R.id.tvTitle);
            cVar.f99844c = (TextView) viewInflate.findViewById(C25727R.id.tvAuthor);
            cVar.f99845d = (TextView) viewInflate.findViewById(C25727R.id.tvYear);
            cVar.f99846e = (ImageView) viewInflate.findViewById(C25727R.id.ivDelete);
            viewInflate.setTag(cVar);
        } else {
            viewInflate = convertview;
            cVar = (c) convertview.getTag();
        }
        m106262l(cVar, position);
        return viewInflate;
    }

    /* renamed from: i */
    public void m106259i(boolean isEdit) {
        this.f99835o = isEdit;
    }

    /* renamed from: j */
    public void m106260j(d onDeleteListener) {
        this.f99838r = onDeleteListener;
    }

    /* renamed from: k */
    public void m106261k(int type) {
        this.f99831k = type;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x020a  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m106262l(final c listItemView, final int position) {
        Bitmap bitmapM105608m;
        if (this.f99821a.size() > 0) {
            SearchResultInfo searchResultInfo = (SearchResultInfo) this.f99821a.get(position).get("resultInfo");
            int iM106253c = m106253c();
            if (iM106253c == 0) {
                listItemView.f99843b.setText(searchResultInfo.getTitle());
                listItemView.f99842a.setImageResource(C25727R.drawable.iv_favorite_chapter);
                String content = searchResultInfo.getContent();
                String pagenum = searchResultInfo.getPagenum();
                if (content.contains("&nbsp;")) {
                    content = content.replaceAll("&nbsp;", " ");
                }
                String str = "";
                if (pagenum != null && !pagenum.equals("")) {
                    str = " -第" + searchResultInfo.getPagenum() + "页";
                }
                listItemView.f99844c.setText(content + str);
                listItemView.f99845d.setVisibility(8);
                return;
            }
            if (iM106253c == 1) {
                listItemView.f99843b.setText(searchResultInfo.getTitle());
                listItemView.f99844c.setText(searchResultInfo.getAuthor());
                listItemView.f99845d.setText(searchResultInfo.getYear());
                String strM4701j = C3030c.m4701j(searchResultInfo.getDxid());
                if (!C26117w.m106865q(strM4701j)) {
                    File file = new File(strM4701j);
                    bitmapM105608m = file.exists() ? this.f99839s.m105608m(Uri.fromFile(file).toString()) : null;
                }
                if (bitmapM105608m != null) {
                    listItemView.f99842a.setImageBitmap(bitmapM105608m);
                    listItemView.f99842a.setBackgroundResource(C25727R.drawable.book_cover_bg);
                    return;
                } else {
                    listItemView.f99842a.setBackgroundResource(C25727R.drawable.book_loading_cover);
                    listItemView.f99842a.setImageDrawable(null);
                    return;
                }
            }
            if (iM106253c == 2) {
                listItemView.f99843b.setText(searchResultInfo.getTitle());
                listItemView.f99842a.setImageResource(C25727R.drawable.iv_favorite_jour);
                String kname = searchResultInfo.getKname();
                String year = searchResultInfo.getYear();
                String qiHao = searchResultInfo.getQiHao();
                if (C6782k.m24737l(qiHao)) {
                    listItemView.f99844c.setText(kname + "\t" + year + "年 ");
                } else {
                    listItemView.f99844c.setText(kname + "\t" + year + "年 - " + qiHao);
                }
                listItemView.f99845d.setVisibility(8);
                return;
            }
            if (iM106253c == 3) {
                listItemView.f99843b.setText(searchResultInfo.getTitle());
                listItemView.f99842a.setImageResource(C25727R.drawable.iv_favorite_np);
                listItemView.f99844c.setText(searchResultInfo.getFrom() + "\t" + searchResultInfo.getYear());
                listItemView.f99845d.setVisibility(8);
                return;
            }
            if (iM106253c == 5) {
                listItemView.f99843b.setText(searchResultInfo.getTitle());
                listItemView.f99842a.setImageResource(C25727R.drawable.iv_favorite_thesis);
                listItemView.f99844c.setText(searchResultInfo.getAuthor() + " - " + searchResultInfo.getYear());
                listItemView.f99845d.setVisibility(8);
                return;
            }
            if (iM106253c == 8) {
                listItemView.f99843b.setText(searchResultInfo.getTitle());
                listItemView.f99843b.setPadding(10, 0, 0, 0);
                listItemView.f99844c.setVisibility(8);
                listItemView.f99845d.setVisibility(8);
                listItemView.f99842a.setVisibility(8);
                return;
            }
            if (iM106253c != 9) {
                return;
            }
            listItemView.f99843b.setText(searchResultInfo.getTitle());
            listItemView.f99844c.setText("作者：" + searchResultInfo.getAuthor());
            listItemView.f99845d.setText("ISBN：" + searchResultInfo.getIsbn());
            String strM4701j2 = C3030c.m4701j(searchResultInfo.getDxid());
            Bitmap bitmapM105608m2 = !C26117w.m106865q(strM4701j2) ? this.f99839s.m105608m(Uri.fromFile(new File(strM4701j2)).toString()) : null;
            if (bitmapM105608m2 != null) {
                listItemView.f99842a.setImageBitmap(bitmapM105608m2);
                listItemView.f99842a.setBackgroundResource(C25727R.drawable.book_cover_bg);
            } else {
                listItemView.f99842a.setBackgroundResource(C25727R.drawable.book_loading_cover);
                listItemView.f99842a.setImageDrawable(null);
            }
            if (m106255e()) {
                listItemView.f99846e.setVisibility(0);
            } else {
                listItemView.f99846e.setVisibility(4);
            }
            listItemView.f99846e.setOnClickListener(new a(position));
        }
    }

    /* renamed from: m */
    public void m106263m(ListView mListView) {
        this.f99833m = mListView;
    }

    public C26022m(Context context, ArrayList<Map<String, Object>> list, int layout) {
        this.f99824d = 0;
        this.f99825e = 1;
        this.f99826f = 2;
        this.f99827g = 3;
        this.f99828h = 5;
        this.f99829i = 8;
        this.f99830j = 9;
        this.f99835o = false;
        this.f99836p = -1;
        this.f99839s = C25836a.m105597h();
        this.f99822b = LayoutInflater.from(context);
        this.f99821a = list;
        this.f99823c = layout;
    }
}
