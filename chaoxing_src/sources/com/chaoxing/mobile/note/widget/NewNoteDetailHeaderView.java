package com.chaoxing.mobile.note.widget;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.chaoxing.mobile.C8207R;
import p051bu.C3021d;
import p051bu.C3022e;
import p051bu.InterfaceC3024g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NewNoteDetailHeaderView extends FrameLayout {

    /* renamed from: a */
    public C3022e f68494a;

    public NewNoteDetailHeaderView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public void m74214a(InterfaceC3024g templateGetter) {
        m74215b(templateGetter, true);
    }

    public NewNoteDetailHeaderView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public C3022e getPreloadWebView() {
        return this.f68494a;
    }

    public NewNoteDetailHeaderView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    /* renamed from: b */
    public void m74215b(InterfaceC3024g templateGetter, boolean cache) {
        View.inflate(getContext(), C8207R.layout.header_news_detail, this);
        this.f68494a = C3022e.m4614i((Activity) getContext(), NewNoteDetailWebView.class, C3021d.m4601b("javaJs"), templateGetter, cache);
        View viewFindViewById = findViewById(C8207R.id.placeholder_web_view);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById.getParent();
        int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById);
        viewGroup.removeView(viewFindViewById);
        C3022e c3022e = this.f68494a;
        if (c3022e != null && c3022e.m4633s() != null) {
            ViewGroup viewGroup2 = (ViewGroup) this.f68494a.m4633s().getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(this.f68494a.m4633s());
            }
            this.f68494a.m4633s().setHorizontalScrollBarEnabled(false);
            this.f68494a.m4633s().setVerticalScrollBarEnabled(false);
            this.f68494a.m4633s().setBackgroundColor(0);
            viewGroup.addView(this.f68494a.m4633s(), iIndexOfChild, new ViewGroup.LayoutParams(-1, -2));
            return;
        }
        C3022e c3022e2 = this.f68494a;
        if (c3022e2 == null) {
            this.f68494a = new C3022e((Activity) getContext(), new NewNoteDetailWebView(getContext()), C3021d.m4601b("javaJs"), templateGetter);
        } else if (c3022e2.m4633s() == null) {
            this.f68494a.m4627l();
            this.f68494a = new C3022e((Activity) getContext(), new NewNoteDetailWebView(getContext()), C3021d.m4601b("javaJs"), templateGetter);
        }
        this.f68494a.m4638y();
        ViewGroup viewGroup3 = (ViewGroup) this.f68494a.m4633s().getParent();
        if (viewGroup3 != null) {
            viewGroup3.removeView(this.f68494a.m4633s());
        }
        this.f68494a.m4633s().setHorizontalScrollBarEnabled(false);
        this.f68494a.m4633s().setVerticalScrollBarEnabled(false);
        this.f68494a.m4633s().setBackgroundColor(0);
        viewGroup.addView(this.f68494a.m4633s(), iIndexOfChild, new ViewGroup.LayoutParams(-1, -2));
    }
}
