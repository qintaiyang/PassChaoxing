package com.chaoxing.reader.epub;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.reader.C23502R;
import com.chaoxing.reader.epub.CatalogAdapter;
import com.chaoxing.reader.epub.nativeapi.Catalog;
import com.chaoxing.reader.util.C23893r;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CatalogView extends FrameLayout {

    /* renamed from: a */
    public RecyclerView f87626a;

    /* renamed from: b */
    public CatalogAdapter f87627b;

    /* renamed from: c */
    public InterfaceC23554c f87628c;

    /* renamed from: d */
    public Catalog f87629d;

    /* renamed from: e */
    public final CatalogAdapter.InterfaceC23550b f87630e;

    /* renamed from: f */
    public final InterfaceC23686u1 f87631f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.CatalogView$a */
    public class C23552a implements CatalogAdapter.InterfaceC23550b {
        public C23552a() {
        }

        @Override // com.chaoxing.reader.epub.CatalogAdapter.InterfaceC23550b
        /* renamed from: a */
        public C23669p mo94962a() {
            return CatalogView.this.f87628c.mo94975a();
        }

        @Override // com.chaoxing.reader.epub.CatalogAdapter.InterfaceC23550b
        /* renamed from: b */
        public Catalog mo94963b() {
            return CatalogView.this.f87629d;
        }

        @Override // com.chaoxing.reader.epub.CatalogAdapter.InterfaceC23550b
        /* renamed from: c */
        public void mo94964c(Catalog catalog) {
            CatalogView.this.f87628c.mo94976b(catalog);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.CatalogView$b */
    public class C23553b implements InterfaceC23686u1 {
        public C23553b() {
        }

        @Override // com.chaoxing.reader.epub.InterfaceC23686u1
        /* renamed from: a */
        public void mo94894a(C23612a2 newSettings) {
            if (CatalogView.this.f87626a.isComputingLayout()) {
                CatalogView.this.post(new Runnable() { // from class: com.chaoxing.reader.epub.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        CatalogView.this.f87627b.notifyDataSetChanged();
                    }
                });
            } else {
                CatalogView.this.f87627b.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.CatalogView$c */
    public interface InterfaceC23554c {
        /* renamed from: a */
        C23669p mo94975a();

        /* renamed from: b */
        void mo94976b(Catalog catalog);
    }

    public CatalogView(@NonNull Context context) {
        this(context, null);
    }

    public CatalogView(@NonNull Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: f */
    public void m94970f() {
        C23669p c23669pMo94975a = this.f87628c.mo94975a();
        this.f87629d = c23669pMo94975a.m95570g(c23669pMo94975a.m95572i());
        m94972h();
    }

    public InterfaceC23686u1 getOnSettingsChangedListener() {
        return this.f87631f;
    }

    /* renamed from: h */
    public void m94972h() {
        if (this.f87626a.isComputingLayout()) {
            post(new Runnable() { // from class: com.chaoxing.reader.epub.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f88032a.f87627b.notifyDataSetChanged();
                }
            });
        } else {
            this.f87627b.notifyDataSetChanged();
        }
    }

    /* renamed from: i */
    public void m94973i() {
        ArrayList arrayList = new ArrayList();
        if (!C23893r.m97227e(this.f87628c.mo94975a().m95571h().m95593d())) {
            arrayList.addAll(this.f87628c.mo94975a().m95571h().m95593d());
        }
        this.f87627b.m94961r(arrayList);
        m94972h();
    }

    public void setCatalogViewCallback(InterfaceC23554c callback) {
        this.f87628c = callback;
    }

    public CatalogView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f87630e = new C23552a();
        this.f87631f = new C23553b();
        m94971g();
    }

    /* renamed from: g */
    public void m94971g() {
        LayoutInflater.from(getContext()).inflate(C23502R.layout.lib_reader_catelog_view, this);
        RecyclerView recyclerView = (RecyclerView) findViewById(C23502R.id.rv_catalog);
        this.f87626a = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        this.f87626a.setHasFixedSize(true);
        CatalogAdapter catalogAdapter = new CatalogAdapter();
        this.f87627b = catalogAdapter;
        catalogAdapter.m94960q(this.f87630e);
        this.f87626a.setAdapter(this.f87627b);
    }
}
