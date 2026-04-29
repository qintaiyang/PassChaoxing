package com.chaoxing.reader.pdz.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.reader.C23502R;
import com.chaoxing.reader.util.C23881f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BookTopToolbarLayout extends LinearLayout implements CToolbar.InterfaceC8173c {

    /* renamed from: a */
    public CToolbar f89439a;

    /* renamed from: b */
    public View f89440b;

    /* renamed from: c */
    public InterfaceC23856a f89441c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.widget.BookTopToolbarLayout$a */
    public interface InterfaceC23856a {
        /* renamed from: a */
        void mo96430a();

        /* renamed from: b */
        void mo96431b(CToolbar cToolbar);

        /* renamed from: j */
        void mo96432j();
    }

    public BookTopToolbarLayout(Context context) {
        this(context, null);
    }

    public void setBookType(int bookType) {
        if (bookType == 2) {
            this.f89439a.getRightAction2().setActionIcon(C23502R.mipmap.lib_reader_toolbar_right_more);
        } else {
            this.f89439a.getRightAction2().setVisibility(8);
        }
    }

    public BookTopToolbarLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    private void m96730a() {
        this.f89439a.setOnActionClickListener(this);
    }

    /* renamed from: b */
    private void m96731b() {
        CToolbar cToolbar = (CToolbar) findViewById(C23502R.id.toolbar);
        this.f89439a = cToolbar;
        cToolbar.getLeftAction().setActionIcon(C23502R.drawable.lib_reader_pdz_read_back);
        this.f89439a.getRightAction().setActionIcon(C23502R.drawable.lib_reader_pdz_bookmark_add);
        this.f89440b = findViewById(C23502R.id.view_place_holder);
        if (C23881f.m97063v()) {
            int iM97052k = C23881f.m97052k(getContext());
            ViewGroup.LayoutParams layoutParams = this.f89440b.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(-1, iM97052k);
            }
            layoutParams.height = iM97052k;
            this.f89440b.setLayoutParams(layoutParams);
        }
    }

    @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
    public void onActionClick(CToolbar cToolbar, View view) {
        if (this.f89441c != null) {
            if (cToolbar.getLeftAction() == view) {
                this.f89441c.mo96432j();
            } else if (cToolbar.getRightAction() == view) {
                this.f89441c.mo96430a();
            } else if (cToolbar.getRightAction2() == view) {
                this.f89441c.mo96431b(this.f89439a);
            }
        }
    }

    public void setMarking(boolean isMark) {
        this.f89439a.getRightAction().setActionIcon(isMark ? C23502R.drawable.lib_reader_pdz_bookmark_added : C23502R.drawable.lib_reader_pdz_bookmark_add);
    }

    public void setOnPdgTopbarClickListener(InterfaceC23856a onPdgTopbarClickListener) {
        this.f89441c = onPdgTopbarClickListener;
    }

    public void setTitle(String title) {
        CToolbar cToolbar = this.f89439a;
        if (TextUtils.isEmpty(title)) {
            title = "";
        }
        cToolbar.setTitle(title);
    }

    public BookTopToolbarLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        m96731b();
        m96730a();
    }
}
