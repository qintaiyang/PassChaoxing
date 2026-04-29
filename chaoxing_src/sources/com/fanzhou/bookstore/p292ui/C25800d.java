package com.fanzhou.bookstore.p292ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.fanzhou.C25727R;
import com.fanzhou.bookstore.document.OpdsLibraryInfo;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p1000uv.C40578f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.bookstore.ui.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25800d extends BaseAdapter {

    /* renamed from: a */
    public List<OpdsLibraryInfo> f98756a;

    /* renamed from: b */
    public boolean f98757b = false;

    /* renamed from: c */
    public Context f98758c;

    /* renamed from: d */
    public LayoutInflater f98759d;

    /* renamed from: e */
    public c f98760e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.bookstore.ui.d$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ OpdsLibraryInfo f98761a;

        public a(final OpdsLibraryInfo val$opdsLibraryInfo) {
            this.f98761a = val$opdsLibraryInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View arg0) {
            NBSActionInstrumentation.onClickEventEnter(arg0);
            C25800d.this.f98760e.mo105260K8(this.f98761a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.d$b */
    public class b {

        /* renamed from: a */
        public TextView f98763a;

        /* renamed from: b */
        public ImageView f98764b;

        /* renamed from: c */
        public ImageView f98765c;

        public b() {
        }

        public /* synthetic */ b(C25800d c25800d, a aVar) {
            this();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.d$c */
    public interface c {
        /* renamed from: K8 */
        void mo105260K8(OpdsLibraryInfo libraryInfo);
    }

    @Override // android.widget.Adapter
    public long getItemId(int arg0) {
        return arg0;
    }

    /* renamed from: b */
    public void m105344b(OpdsLibraryInfo libraryInfo) {
        this.f98756a.add(r0.size() - 1, libraryInfo);
        notifyDataSetChanged();
    }

    /* renamed from: c */
    public void m105345c() {
        this.f98756a.clear();
        notifyDataSetChanged();
    }

    /* renamed from: d */
    public boolean m105346d() {
        return this.f98757b;
    }

    /* renamed from: e */
    public void m105347e(OpdsLibraryInfo libraryInfo) {
        this.f98756a.remove(libraryInfo);
    }

    /* renamed from: f */
    public void m105348f(boolean inEditeMode) {
        this.f98757b = inEditeMode;
    }

    /* renamed from: g */
    public void m105349g(List<OpdsLibraryInfo> libraryList) {
        this.f98756a = libraryList;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f98756a.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int arg0) {
        return this.f98756a.get(arg0);
    }

    @Override // android.widget.Adapter
    public View getView(int arg0, View arg1, ViewGroup arg2) {
        View viewInflate;
        b bVar;
        if (arg1 == null) {
            bVar = new b(this, null);
            viewInflate = this.f98759d.inflate(C25727R.layout.other_source_content_item, (ViewGroup) null);
            bVar.f98763a = (TextView) viewInflate.findViewById(C25727R.id.tvLibTitle);
            bVar.f98764b = (ImageView) viewInflate.findViewById(C25727R.id.ibtnLibDelete);
            bVar.f98765c = (ImageView) viewInflate.findViewById(C25727R.id.ivRightArrow);
            viewInflate.setTag(bVar);
        } else {
            viewInflate = arg1;
            bVar = (b) arg1.getTag();
        }
        OpdsLibraryInfo opdsLibraryInfo = this.f98756a.get(arg0);
        if (opdsLibraryInfo != null) {
            bVar.f98763a.setVisibility(0);
            bVar.f98763a.setText(this.f98756a.get(arg0).getTitle());
            if (!this.f98757b || C40578f.m165114b(opdsLibraryInfo) >= 0) {
                bVar.f98765c.setVisibility(0);
                bVar.f98764b.setVisibility(8);
            } else {
                bVar.f98764b.setVisibility(0);
                bVar.f98765c.setVisibility(8);
            }
        }
        bVar.f98764b.setOnClickListener(new a(opdsLibraryInfo));
        return viewInflate;
    }

    /* renamed from: h */
    public void m105350h(c opdsListener) {
        this.f98760e = opdsListener;
    }

    public C25800d(Context context, List<OpdsLibraryInfo> libraryList) {
        this.f98756a = libraryList;
        this.f98758c = context;
        this.f98759d = (LayoutInflater) context.getSystemService("layout_inflater");
    }
}
