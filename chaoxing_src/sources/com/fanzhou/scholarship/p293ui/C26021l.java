package com.fanzhou.scholarship.p293ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.fanzhou.C25727R;
import com.fanzhou.scholarship.document.C25894b;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.scholarship.ui.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26021l extends BaseAdapter {

    /* renamed from: a */
    public List<C25894b> f99812a;

    /* renamed from: b */
    public LayoutInflater f99813b;

    /* renamed from: c */
    public c f99814c = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.l$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ C25894b f99815a;

        public a(final C25894b val$searchHistory) {
            this.f99815a = val$searchHistory;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C26021l.this.f99814c != null) {
                C26021l.this.f99814c.mo105801x7(this.f99815a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.l$b */
    public final class b {

        /* renamed from: a */
        public TextView f99817a;

        /* renamed from: b */
        public ImageView f99818b = null;

        /* renamed from: c */
        public ImageView f99819c = null;

        public b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.l$c */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
    public interface c {
        /* renamed from: x7 */
        void mo105801x7(C25894b searchHistory);
    }

    /* renamed from: b */
    public void m106250b(c mOnDeletaItemListener) {
        this.f99814c = mOnDeletaItemListener;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f99812a.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f99812a.get(position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        View viewInflate;
        b bVar;
        if (convertView == null) {
            bVar = new b();
            viewInflate = this.f99813b.inflate(C25727R.layout.search_history_keyword_item, (ViewGroup) null);
            bVar.f99817a = (TextView) viewInflate.findViewById(C25727R.id.text);
            bVar.f99819c = (ImageView) viewInflate.findViewById(C25727R.id.img_delete);
            bVar.f99818b = (ImageView) viewInflate.findViewById(C25727R.id.image);
            viewInflate.setTag(bVar);
        } else {
            viewInflate = convertView;
            bVar = (b) convertView.getTag();
        }
        C25894b c25894b = this.f99812a.get(position);
        bVar.f99819c.setOnClickListener(new a(c25894b));
        bVar.f99817a.setText(c25894b.m105752c());
        return viewInflate;
    }

    public C26021l(Context context, List<C25894b> searchHistoryList) {
        this.f99813b = LayoutInflater.from(context);
        this.f99812a = searchHistoryList;
    }
}
