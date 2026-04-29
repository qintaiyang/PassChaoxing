package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;
import com.fanzhou.widget.SwipeListView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class LoadListView extends LinearLayout {

    /* renamed from: a */
    public SwipeListView f34186a;

    /* renamed from: b */
    public RelativeLayout f34187b;

    /* renamed from: c */
    public TextView f34188c;

    /* renamed from: d */
    public TextView f34189d;

    /* renamed from: e */
    public View f34190e;

    /* renamed from: f */
    public View f34191f;

    /* renamed from: g */
    public TextView f34192g;

    /* renamed from: h */
    public String f34193h;

    /* renamed from: i */
    public View f34194i;

    public LoadListView(Context context) {
        super(context);
        m38798c();
    }

    /* renamed from: e */
    public void m38800e() {
        m38801f(null);
    }

    /* renamed from: g */
    public void m38802g(BaseAdapter adapter) {
        int count;
        if (adapter != null) {
            adapter.notifyDataSetChanged();
            count = adapter.getCount();
        } else {
            count = 0;
        }
        if (count == 0) {
            this.f34187b.setVisibility(0);
        } else {
            this.f34187b.setVisibility(8);
        }
    }

    /* renamed from: a */
    public void m38796a() {
        this.f34186a.addHeaderView(this.f34194i);
    }

    /* renamed from: b */
    public final void m38797b() {
        this.f34186a = (SwipeListView) findViewById(C8207R.id.listView);
        this.f34187b = (RelativeLayout) findViewById(C8207R.id.vg_no_list_tip);
        this.f34188c = (TextView) findViewById(C8207R.id.v_no_data_arrow);
        this.f34189d = (TextView) findViewById(C8207R.id.tv_no_data_tip);
        this.f34190e = findViewById(C8207R.id.viewLoading);
        this.f34191f = findViewById(C8207R.id.viewReload);
        TextView textView = (TextView) findViewById(C8207R.id.tvLoading);
        this.f34192g = textView;
        this.f34193h = textView.getText().toString();
        this.f34194i = LayoutInflater.from(getContext()).inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
    }

    /* renamed from: d */
    public void m38799d(boolean showArrow, String text) {
        if (showArrow) {
            this.f34188c.setVisibility(0);
        } else {
            this.f34188c.setVisibility(8);
        }
        if (TextUtils.isEmpty(text)) {
            this.f34189d.setText(C8207R.string.has_no_data);
        } else {
            this.f34189d.setText(text);
        }
    }

    /* renamed from: f */
    public void m38801f(String text) {
        this.f34190e.setVisibility(0);
        if (TextUtils.isEmpty(text)) {
            this.f34192g.setText(this.f34193h);
        } else {
            this.f34192g.setText(text);
        }
    }

    public SwipeListView getListView() {
        return this.f34186a;
    }

    public LoadListView(Context context, AttributeSet attrs) {
        super(context, attrs);
        m38798c();
    }

    /* renamed from: c */
    public final void m38798c() {
        LayoutInflater.from(getContext()).inflate(C8207R.layout.view_load_list, this);
        m38797b();
    }
}
