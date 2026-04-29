package com.chaoxing.mobile.note.widget;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.chaoxing.mobile.C8207R;
import p051bu.C3021d;
import p051bu.C3023f;
import p051bu.InterfaceC3024g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteDetailHeaderView extends FrameLayout {

    /* renamed from: a */
    public C3023f f68703a;

    public NoteDetailHeaderView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public void m74330a(InterfaceC3024g templateGetter) {
        m74331b(templateGetter, true);
    }

    public NoteDetailHeaderView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public C3023f getPreloadWebView() {
        return this.f68703a;
    }

    public NoteDetailHeaderView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    /* renamed from: b */
    public void m74331b(InterfaceC3024g templateGetter, boolean cache) {
        View.inflate(getContext(), C8207R.layout.header_news_detail, this);
        this.f68703a = C3023f.m4652i((Activity) getContext(), NoteDetailWebView.class, C3021d.m4600a("javaJs"), templateGetter, cache);
        View viewFindViewById = findViewById(C8207R.id.placeholder_web_view);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById.getParent();
        int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById);
        viewGroup.removeView(viewFindViewById);
        C3023f c3023f = this.f68703a;
        if (c3023f != null && c3023f.m4671t() != null) {
            ViewGroup viewGroup2 = (ViewGroup) this.f68703a.m4671t().getParent();
            if (viewGroup2 != null) {
                try {
                    viewGroup2.removeView(this.f68703a.m4671t());
                } catch (Exception unused) {
                }
            }
            this.f68703a.m4671t().setHorizontalScrollBarEnabled(false);
            this.f68703a.m4671t().setVerticalScrollBarEnabled(false);
            this.f68703a.m4671t().setBackgroundColor(0);
            viewGroup.addView(this.f68703a.m4671t(), iIndexOfChild, new ViewGroup.LayoutParams(-1, -2));
            return;
        }
        C3023f c3023f2 = this.f68703a;
        if (c3023f2 == null) {
            this.f68703a = new C3023f((Activity) getContext(), new NoteDetailWebView(getContext()), C3021d.m4600a("javaJs"), templateGetter);
        } else if (c3023f2.m4671t() == null) {
            this.f68703a.m4665l();
            this.f68703a = new C3023f((Activity) getContext(), new NoteDetailWebView(getContext()), C3021d.m4600a("javaJs"), templateGetter);
        }
        this.f68703a.m4675y();
        ViewGroup viewGroup3 = (ViewGroup) this.f68703a.m4671t().getParent();
        if (viewGroup3 != null) {
            try {
                viewGroup3.removeView(this.f68703a.m4671t());
            } catch (Exception unused2) {
            }
        }
        this.f68703a.m4671t().setHorizontalScrollBarEnabled(false);
        this.f68703a.m4671t().setVerticalScrollBarEnabled(false);
        this.f68703a.m4671t().setBackgroundColor(0);
        viewGroup.addView(this.f68703a.m4671t(), iIndexOfChild, new ViewGroup.LayoutParams(-1, -2));
    }
}
