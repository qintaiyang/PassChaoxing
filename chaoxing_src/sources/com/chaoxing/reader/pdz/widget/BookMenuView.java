package com.chaoxing.reader.pdz.widget;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.viewpager.widget.PagerAdapter;
import com.chaoxing.reader.C23502R;
import com.chaoxing.reader.pdz.bean.BookNote;
import com.chaoxing.reader.util.C23881f;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import p929rq.C39594b;
import p929rq.C39595c;
import p929rq.C39596d;
import p929rq.C39601i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BookMenuView extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public BookSlidingTabLayout f89368a;

    /* renamed from: b */
    public NoScrollViewPager f89369b;

    /* renamed from: c */
    public ImageView f89370c;

    /* renamed from: d */
    public C23851a f89371d;

    /* renamed from: e */
    public BookMenuCatalogView f89372e;

    /* renamed from: f */
    public BookMenuNoteView f89373f;

    /* renamed from: g */
    public BookMenuMarkView f89374g;

    /* renamed from: h */
    public List<View> f89375h;

    /* renamed from: i */
    public View f89376i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.widget.BookMenuView$a */
    public class C23851a extends PagerAdapter {

        /* renamed from: a */
        public List<View> f89377a;

        /* renamed from: b */
        public final String[] f89378b = {"目录", "标记", "书签"};

        public C23851a(List<View> list) {
            this.f89377a = list;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(@NonNull ViewGroup container, int position, @NonNull Object object) {
            container.removeView((View) object);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            List<View> list = this.f89377a;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @Nullable
        public CharSequence getPageTitle(int position) {
            return this.f89378b[position];
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NonNull
        public Object instantiateItem(@NonNull ViewGroup container, int position) {
            View view = this.f89377a.get(position);
            container.addView(view);
            return view;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(@NonNull View view, @NonNull Object object) {
            return view == object;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.widget.BookMenuView$b */
    public interface InterfaceC23852b {
        /* renamed from: a */
        void mo96437a(BookNote note);

        /* renamed from: b */
        void mo96438b(BookNote note);

        /* renamed from: c */
        void mo96439c(C39594b catalog);

        /* renamed from: d */
        void mo96440d(C39596d mark);

        /* renamed from: e */
        void mo96441e(C39596d mark);
    }

    public BookMenuView(Context context) {
        this(context, null);
    }

    public BookMenuView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public void m96700a(int position) {
        BookMenuNoteView bookMenuNoteView = this.f89373f;
        if (bookMenuNoteView != null) {
            bookMenuNoteView.m96697c(position);
        }
    }

    /* renamed from: c */
    public final void m96702c() {
        this.f89370c.setOnClickListener(this);
    }

    /* renamed from: d */
    public final void m96703d() throws Resources.NotFoundException {
        this.f89376i = findViewById(C23502R.id.view_place_holder);
        if (C23881f.m97063v()) {
            int iM97052k = C23881f.m97052k(getContext());
            ViewGroup.LayoutParams layoutParams = this.f89376i.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(-1, iM97052k);
            }
            layoutParams.height = iM97052k;
            this.f89376i.setLayoutParams(layoutParams);
        }
        this.f89370c = (ImageView) findViewById(C23502R.id.iv_menu_close);
        this.f89368a = (BookSlidingTabLayout) findViewById(C23502R.id.pdg_tab);
        NoScrollViewPager noScrollViewPager = (NoScrollViewPager) findViewById(C23502R.id.vp_menu);
        this.f89369b = noScrollViewPager;
        noScrollViewPager.setNoScroll(true);
        C23851a c23851a = new C23851a(this.f89375h);
        this.f89371d = c23851a;
        this.f89369b.setAdapter(c23851a);
        this.f89368a.setViewPager(this.f89369b);
    }

    /* renamed from: e */
    public void m96704e(List<C39596d> list) {
        BookMenuMarkView bookMenuMarkView = this.f89374g;
        if (bookMenuMarkView != null) {
            bookMenuMarkView.m96691f(list);
        }
    }

    /* renamed from: f */
    public void m96705f(int currentPageType, int currentPageNo) {
        BookMenuCatalogView bookMenuCatalogView = this.f89372e;
        if (bookMenuCatalogView != null) {
            bookMenuCatalogView.m96684f(currentPageType, currentPageNo);
        }
    }

    /* renamed from: g */
    public void m96706g(C39595c list) {
        BookMenuCatalogView bookMenuCatalogView = this.f89372e;
        if (bookMenuCatalogView != null) {
            bookMenuCatalogView.m96683e(list);
        }
    }

    /* renamed from: h */
    public void m96707h(List<BookNote> list) {
        BookMenuNoteView bookMenuNoteView = this.f89373f;
        if (bookMenuNoteView != null) {
            bookMenuNoteView.m96698g(list);
        }
    }

    public void setOnMenuItemClickListener(InterfaceC23852b onMenuItemClickListener) {
        this.f89372e.setListener(onMenuItemClickListener);
        this.f89373f.setListener(onMenuItemClickListener);
        this.f89374g.setListener(onMenuItemClickListener);
    }

    public BookMenuView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f89375h = new ArrayList();
        m96701b();
    }

    /* renamed from: b */
    public final void m96701b() {
        this.f89372e = (BookMenuCatalogView) LayoutInflater.from(getContext()).inflate(C23502R.layout.lib_reader_pdz_view_book_catalog_list, (ViewGroup) null);
        this.f89373f = (BookMenuNoteView) LayoutInflater.from(getContext()).inflate(C23502R.layout.lib_reader_pdz_view_book_note_list, (ViewGroup) null);
        this.f89374g = (BookMenuMarkView) LayoutInflater.from(getContext()).inflate(C23502R.layout.lib_reader_pdz_view_book_mark_list, (ViewGroup) null);
        this.f89375h.add(this.f89372e);
        this.f89375h.add(this.f89373f);
        this.f89375h.add(this.f89374g);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C23502R.id.iv_menu_close) {
            ViewParent parent = getParent();
            if (parent instanceof DrawerLayout) {
                ((DrawerLayout) parent).closeDrawer((View) this, true);
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.View
    public void onFinishInflate() throws Resources.NotFoundException {
        super.onFinishInflate();
        m96703d();
        m96702c();
    }

    @Override // android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
    }

    public void setOrientation(int orientation) {
        DrawerLayout.LayoutParams layoutParams = (DrawerLayout.LayoutParams) getLayoutParams();
        if (orientation != 0) {
            ((ViewGroup.MarginLayoutParams) layoutParams).width = C39601i.m160753b().m160763j();
        } else {
            ((ViewGroup.MarginLayoutParams) layoutParams).width = C39601i.m160753b().m160762h() - (C39601i.m160753b().m160760f() / 2);
        }
        setLayoutParams(layoutParams);
    }
}
