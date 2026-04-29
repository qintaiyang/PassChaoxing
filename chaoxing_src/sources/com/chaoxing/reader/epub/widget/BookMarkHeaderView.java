package com.chaoxing.reader.epub.widget;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.reader.C23502R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BookMarkHeaderView extends FrameLayout {

    /* renamed from: a */
    public final TextView f88194a;

    /* renamed from: b */
    public final ImageView f88195b;

    /* renamed from: c */
    public final LinearLayout f88196c;

    /* renamed from: c */
    public void m95661c() {
        m95668j(false);
    }

    /* renamed from: f */
    public void m95664f(int style) {
        if (style == 3) {
            m95662d();
        } else {
            m95663e();
        }
    }

    /* renamed from: a */
    public void m95659a() {
        this.f88195b.setVisibility(4);
        this.f88194a.setVisibility(4);
    }

    /* renamed from: b */
    public void m95660b() {
        this.f88195b.setVisibility(0);
        this.f88194a.setVisibility(0);
    }

    /* renamed from: g */
    public void m95665g(boolean add) {
        Resources resources;
        int i11;
        TextView textView = this.f88194a;
        if (add) {
            resources = getContext().getResources();
            i11 = C23502R.string.lib_reader_pull_down_delete_bookmark;
        } else {
            resources = getContext().getResources();
            i11 = C23502R.string.lib_reader_pull_down_add_bookmark;
        }
        textView.setText(resources.getString(i11));
    }

    /* renamed from: h */
    public void m95666h(boolean add) {
        Resources resources;
        int i11;
        TextView textView = this.f88194a;
        if (add) {
            resources = getContext().getResources();
            i11 = C23502R.string.lib_reader_release_delete_bookmark;
        } else {
            resources = getContext().getResources();
            i11 = C23502R.string.lib_reader_release_add_bookmark;
        }
        textView.setText(resources.getString(i11));
    }

    /* renamed from: i */
    public void m95667i(boolean add) {
        this.f88195b.setVisibility(add ? 4 : 0);
        this.f88195b.setImageResource(add ? C23502R.mipmap.lib_reader_header_bookmark_add_icon : C23502R.mipmap.lib_reader_header_bookmark_unadd_icon);
    }

    /* renamed from: j */
    public void m95668j(boolean add) {
        Resources resources;
        int i11;
        this.f88195b.setVisibility(add ? 4 : 0);
        this.f88195b.setImageResource(add ? C23502R.mipmap.lib_reader_header_bookmark_add_icon : C23502R.mipmap.lib_reader_header_bookmark_unadd_icon);
        TextView textView = this.f88194a;
        if (add) {
            resources = getContext().getResources();
            i11 = C23502R.string.lib_reader_pull_down_delete_bookmark;
        } else {
            resources = getContext().getResources();
            i11 = C23502R.string.lib_reader_pull_down_add_bookmark;
        }
        textView.setText(resources.getString(i11));
    }

    public void setHeaderVisible(int visible) {
        this.f88196c.setVisibility(visible);
    }

    public void setTextColor(int color) {
        this.f88194a.setTextColor(color);
    }

    public BookMarkHeaderView(Context context) {
        super(context);
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(C23502R.layout.lib_reader_bookmark_header, this);
        this.f88194a = (TextView) viewGroup.findViewById(C23502R.id.tipsTv);
        this.f88195b = (ImageView) viewGroup.findViewById(C23502R.id.bookmarkIconIv);
        this.f88196c = (LinearLayout) viewGroup.findViewById(C23502R.id.head_content_container);
    }

    /* renamed from: d */
    public final void m95662d() {
        setBackgroundColor(getContext().getResources().getColor(C23502R.color.lib_reader_pull_down_bookmark_background_color_night));
        this.f88194a.setTextColor(getContext().getResources().getColor(C23502R.color.lib_reader_pull_down_bookmark_text_color_night));
    }

    /* renamed from: e */
    public final void m95663e() {
        setBackgroundColor(getContext().getResources().getColor(C23502R.color.lib_reader_pull_down_bookmark_background_color));
        this.f88194a.setTextColor(getContext().getResources().getColor(C23502R.color.lib_reader_pull_down_bookmark_text_color));
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
    }
}
