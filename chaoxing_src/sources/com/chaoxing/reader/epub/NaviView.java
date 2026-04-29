package com.chaoxing.reader.epub;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.drawerlayout.widget.DrawerLayout;
import com.chaoxing.reader.C23502R;
import com.chaoxing.reader.util.C23881f;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class NaviView extends FrameLayout {

    /* renamed from: a */
    public View f87839a;

    /* renamed from: b */
    public View f87840b;

    /* renamed from: c */
    public TextView f87841c;

    /* renamed from: d */
    public View f87842d;

    /* renamed from: e */
    public View f87843e;

    /* renamed from: f */
    public TextView f87844f;

    /* renamed from: g */
    public TextView f87845g;

    /* renamed from: h */
    public ViewFlipper f87846h;

    /* renamed from: i */
    public CatalogView f87847i;

    /* renamed from: j */
    public BookmarkView f87848j;

    /* renamed from: k */
    public DashView f87849k;

    /* renamed from: l */
    public InterfaceC23608c f87850l;

    /* renamed from: m */
    public final View.OnClickListener f87851m;

    /* renamed from: n */
    public final InterfaceC23686u1 f87852n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.epub.NaviView$a */
    public class ViewOnClickListenerC23606a implements View.OnClickListener {
        public ViewOnClickListenerC23606a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C23502R.id.tab_catalog) {
                NaviView.this.f87846h.setDisplayedChild(0);
                NaviView.this.m95334d();
            } else if (id2 == C23502R.id.tab_bookmark) {
                NaviView.this.f87846h.setDisplayedChild(1);
                NaviView.this.m95334d();
            } else if (id2 == C23502R.id.tab_booknote) {
                NaviView.this.f87846h.setDisplayedChild(2);
                NaviView.this.m95334d();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.NaviView$b */
    public class C23607b implements InterfaceC23686u1 {
        public C23607b() {
        }

        @Override // com.chaoxing.reader.epub.InterfaceC23686u1
        /* renamed from: a */
        public void mo94894a(C23612a2 newSettings) {
            NaviView naviView = NaviView.this;
            naviView.setBackgroundColor(naviView.f87850l.mo95153a().m95578o().m95350b());
            NaviView.this.m95334d();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.NaviView$c */
    public interface InterfaceC23608c {
        /* renamed from: a */
        C23669p mo95153a();

        /* renamed from: b */
        DrawerLayout mo95154b();
    }

    public NaviView(@NonNull Context context) {
        this(context, null);
    }

    public NaviView(@NonNull Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: d */
    public void m95334d() {
        int displayedChild = this.f87846h.getDisplayedChild();
        if (displayedChild == 0) {
            if (this.f87850l.mo95153a().m95578o().m95359m() == 3) {
                this.f87841c.setTextColor(getContext().getResources().getColor(C23502R.color.lib_reader_navigation_tab_selected_night));
                this.f87845g.setTextColor(getContext().getResources().getColor(C23502R.color.lib_reader_navigation_tab_night));
                this.f87844f.setTextColor(getContext().getResources().getColor(C23502R.color.lib_reader_navigation_tab_night));
            } else {
                this.f87841c.setTextColor(getContext().getResources().getColor(C23502R.color.lib_reader_navigation_tab_selected));
                this.f87845g.setTextColor(getContext().getResources().getColor(C23502R.color.lib_reader_navigation_tab));
                this.f87844f.setTextColor(getContext().getResources().getColor(C23502R.color.lib_reader_navigation_tab));
            }
            this.f87841c.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, C23502R.drawable.lib_reader_navigation_tab_selected);
            this.f87845g.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, C23502R.drawable.lib_reader_navigation_tab_normal);
            this.f87844f.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, C23502R.drawable.lib_reader_navigation_tab_normal);
            return;
        }
        if (displayedChild == 1) {
            if (this.f87850l.mo95153a().m95578o().m95359m() == 3) {
                this.f87841c.setTextColor(getContext().getResources().getColor(C23502R.color.lib_reader_navigation_tab_night));
                this.f87845g.setTextColor(getContext().getResources().getColor(C23502R.color.lib_reader_navigation_tab_night));
                this.f87844f.setTextColor(getContext().getResources().getColor(C23502R.color.lib_reader_navigation_tab_selected_night));
            } else {
                this.f87841c.setTextColor(getContext().getResources().getColor(C23502R.color.lib_reader_navigation_tab));
                this.f87845g.setTextColor(getContext().getResources().getColor(C23502R.color.lib_reader_navigation_tab));
                this.f87844f.setTextColor(getContext().getResources().getColor(C23502R.color.lib_reader_navigation_tab_selected));
            }
            this.f87841c.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, C23502R.drawable.lib_reader_navigation_tab_normal);
            this.f87845g.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, C23502R.drawable.lib_reader_navigation_tab_normal);
            this.f87844f.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, C23502R.drawable.lib_reader_navigation_tab_selected);
            return;
        }
        if (displayedChild == 2) {
            if (this.f87850l.mo95153a().m95578o().m95359m() == 3) {
                this.f87841c.setTextColor(getContext().getResources().getColor(C23502R.color.lib_reader_navigation_tab_night));
                this.f87844f.setTextColor(getContext().getResources().getColor(C23502R.color.lib_reader_navigation_tab_night));
                this.f87845g.setTextColor(getContext().getResources().getColor(C23502R.color.lib_reader_navigation_tab_selected_night));
            } else {
                this.f87841c.setTextColor(getContext().getResources().getColor(C23502R.color.lib_reader_navigation_tab));
                this.f87844f.setTextColor(getContext().getResources().getColor(C23502R.color.lib_reader_navigation_tab));
                this.f87845g.setTextColor(getContext().getResources().getColor(C23502R.color.lib_reader_navigation_tab_selected));
            }
            this.f87845g.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, C23502R.drawable.lib_reader_navigation_tab_selected);
            this.f87841c.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, C23502R.drawable.lib_reader_navigation_tab_normal);
            this.f87844f.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, C23502R.drawable.lib_reader_navigation_tab_normal);
        }
    }

    public BookmarkView getBookmarkView() {
        return this.f87848j;
    }

    public CatalogView getCatalogView() {
        return this.f87847i;
    }

    public DashView getDashView() {
        return this.f87849k;
    }

    public InterfaceC23686u1 getOnSettingsChangedListener() {
        return this.f87852n;
    }

    public void setNavigationViewCallback(InterfaceC23608c callback) {
        this.f87850l = callback;
    }

    public NaviView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f87851m = new ViewOnClickListenerC23606a();
        this.f87852n = new C23607b();
        m95333c();
    }

    /* renamed from: c */
    public void m95333c() {
        View.inflate(getContext(), C23502R.layout.lib_reader_activity_epub_navigation, this);
        this.f87839a = findViewById(C23502R.id.place_holder_view);
        if (C23881f.m97063v()) {
            int iM97052k = C23881f.m97052k(getContext());
            ViewGroup.LayoutParams layoutParams = this.f87839a.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(-1, iM97052k);
            }
            layoutParams.height = iM97052k;
            this.f87839a.setLayoutParams(layoutParams);
        }
        View viewFindViewById = findViewById(C23502R.id.tab_catalog);
        this.f87840b = viewFindViewById;
        viewFindViewById.setOnClickListener(this.f87851m);
        View viewFindViewById2 = findViewById(C23502R.id.tab_bookmark);
        this.f87842d = viewFindViewById2;
        viewFindViewById2.setOnClickListener(this.f87851m);
        View viewFindViewById3 = findViewById(C23502R.id.tab_booknote);
        this.f87843e = viewFindViewById3;
        viewFindViewById3.setOnClickListener(this.f87851m);
        this.f87841c = (TextView) findViewById(C23502R.id.tv_catalog);
        this.f87844f = (TextView) findViewById(C23502R.id.tv_bookmark);
        this.f87845g = (TextView) findViewById(C23502R.id.tv_booknote);
        this.f87846h = (ViewFlipper) findViewById(C23502R.id.navi_content);
        this.f87847i = new CatalogView(getContext());
        this.f87848j = new BookmarkView(getContext());
        this.f87849k = new DashView(getContext());
        this.f87846h.addView(this.f87847i);
        this.f87846h.addView(this.f87848j);
        this.f87846h.addView(this.f87849k);
    }
}
