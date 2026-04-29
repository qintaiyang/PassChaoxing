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
import com.mobeta.android.dslv.DragSortListView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class LoadSortListView extends LinearLayout {

    /* renamed from: a */
    public DragSortListView f34195a;

    /* renamed from: b */
    public RelativeLayout f34196b;

    /* renamed from: c */
    public TextView f34197c;

    /* renamed from: d */
    public TextView f34198d;

    /* renamed from: e */
    public View f34199e;

    /* renamed from: f */
    public View f34200f;

    /* renamed from: g */
    public TextView f34201g;

    /* renamed from: h */
    public String f34202h;

    /* renamed from: i */
    public View f34203i;

    public LoadSortListView(Context context) {
        super(context);
        m38805c();
    }

    /* renamed from: e */
    public void m38807e() {
        m38808f(null);
    }

    /* renamed from: g */
    public void m38809g(BaseAdapter adapter) {
        int count;
        if (adapter != null) {
            adapter.notifyDataSetChanged();
            count = adapter.getCount();
        } else {
            count = 0;
        }
        if (count == 0) {
            this.f34196b.setVisibility(0);
        } else {
            this.f34196b.setVisibility(8);
        }
    }

    /* renamed from: a */
    public void m38803a() {
        this.f34195a.addHeaderView(this.f34203i);
    }

    /* renamed from: b */
    public final void m38804b() {
        this.f34195a = (DragSortListView) findViewById(C8207R.id.listView);
        this.f34196b = (RelativeLayout) findViewById(C8207R.id.vg_no_list_tip);
        this.f34197c = (TextView) findViewById(C8207R.id.v_no_data_arrow);
        this.f34198d = (TextView) findViewById(C8207R.id.tv_no_data_tip);
        this.f34199e = findViewById(C8207R.id.viewLoading);
        this.f34200f = findViewById(C8207R.id.viewReload);
        TextView textView = (TextView) findViewById(C8207R.id.tvLoading);
        this.f34201g = textView;
        this.f34202h = textView.getText().toString();
        this.f34203i = LayoutInflater.from(getContext()).inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
    }

    /* renamed from: d */
    public void m38806d(boolean showArrow, String text) {
        if (showArrow) {
            this.f34197c.setVisibility(0);
        } else {
            this.f34197c.setVisibility(8);
        }
        if (TextUtils.isEmpty(text)) {
            this.f34198d.setText(C8207R.string.has_no_data);
        } else {
            this.f34198d.setText(text);
        }
    }

    /* renamed from: f */
    public void m38808f(String text) {
        this.f34199e.setVisibility(0);
        if (TextUtils.isEmpty(text)) {
            this.f34201g.setText(this.f34202h);
        } else {
            this.f34201g.setText(text);
        }
    }

    public DragSortListView getListView() {
        return this.f34195a;
    }

    public LoadSortListView(Context context, AttributeSet attrs) {
        super(context, attrs);
        m38805c();
    }

    /* renamed from: c */
    public final void m38805c() {
        LayoutInflater.from(getContext()).inflate(C8207R.layout.view_load_sort_list, this);
        m38804b();
    }
}
