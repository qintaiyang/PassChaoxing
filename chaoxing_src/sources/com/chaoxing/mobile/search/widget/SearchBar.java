package com.chaoxing.mobile.search.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26118x;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SearchBar extends FrameLayout {

    /* renamed from: a */
    public TextView f80876a;

    /* renamed from: b */
    public View f80877b;

    /* renamed from: c */
    public View f80878c;

    /* renamed from: d */
    public int f80879d;

    /* renamed from: e */
    public int f80880e;

    public SearchBar(@NonNull Context context) {
        super(context);
        m87453c(context);
    }

    public void setSearchText(int resId) {
        TextView textView = this.f80876a;
        if (textView == null) {
            return;
        }
        textView.setText(resId);
    }

    /* renamed from: a */
    public void m87451a(int mode) {
        this.f80879d = mode;
        this.f80876a.setTextColor(C26118x.m106876b(getContext(), C25727R.color.CommentSearchTextColor, mode));
        if (this.f80880e == 1) {
            this.f80877b.setBackgroundColor(-394759);
            this.f80878c.setBackgroundResource(C26118x.m106879e(getContext(), C25727R.drawable.search_bg_white, mode));
        } else {
            this.f80877b.setBackgroundResource(C26118x.m106879e(getContext(), C25727R.drawable.search_bar_rect_bg_1, mode));
            this.f80878c.setBackgroundResource(C26118x.m106879e(getContext(), C25727R.drawable.search_bg_night, mode));
        }
    }

    /* renamed from: b */
    public void m87452b() {
        this.f80877b.setVisibility(8);
    }

    /* renamed from: c */
    public final void m87453c(Context context) {
        View.inflate(context, C25727R.layout.widget_search_bar, this);
        this.f80876a = (TextView) findViewById(C25727R.id.tvSearchText);
        this.f80877b = findViewById(C25727R.id.container);
        this.f80878c = findViewById(C25727R.id.cneterContainer);
        m87451a(this.f80879d);
    }

    /* renamed from: d */
    public void m87454d(int top2, int right, int bottom, int left) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f80878c.getLayoutParams();
        if (marginLayoutParams == null) {
            marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        }
        marginLayoutParams.topMargin = top2;
        marginLayoutParams.rightMargin = right;
        marginLayoutParams.bottomMargin = bottom;
        marginLayoutParams.leftMargin = left;
        this.f80878c.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: e */
    public void m87455e() {
        this.f80877b.setVisibility(0);
    }

    public void setCenterContainerColor(int color) {
        this.f80878c.setBackgroundColor(color);
    }

    public void setCenterContainerResource(int resId) {
        this.f80878c.setBackgroundResource(resId);
    }

    public void setContainerColor(int color) {
        this.f80877b.setBackgroundColor(color);
    }

    public void setMode(int mode) {
        this.f80879d = mode;
    }

    public void setStyle(int style) {
        this.f80880e = style;
        m87451a(this.f80879d);
    }

    public SearchBar(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        m87453c(context);
    }

    public void setSearchText(CharSequence text) {
        TextView textView = this.f80876a;
        if (textView == null) {
            return;
        }
        textView.setText(text);
    }

    public SearchBar(@NonNull Context context, @Nullable AttributeSet attrs, @AttrRes int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m87453c(context);
    }

    public void setViewlineVisible(int visible) {
    }
}
