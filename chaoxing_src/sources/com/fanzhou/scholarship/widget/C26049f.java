package com.fanzhou.scholarship.widget;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import com.chaoxing.core.util.C6778g;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.fanzhou.scholarship.widget.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26049f implements AdapterView.OnItemClickListener {

    /* renamed from: a */
    public PopupWindow f100053a;

    /* renamed from: b */
    public ListView f100054b;

    /* renamed from: c */
    public BaseAdapter f100055c;

    /* renamed from: d */
    public int f100056d;

    /* renamed from: e */
    public a f100057e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.widget.f$a */
    public interface a {
        /* renamed from: a */
        void mo106329a(int position);
    }

    /* renamed from: a */
    public void m106442a() {
        this.f100053a.dismiss();
    }

    /* renamed from: b */
    public a m106443b() {
        return this.f100057e;
    }

    /* renamed from: c */
    public BaseAdapter m106444c() {
        return this.f100055c;
    }

    /* renamed from: d */
    public void m106445d(a mListener) {
        this.f100057e = mListener;
    }

    /* renamed from: e */
    public void m106446e(int position) {
        this.f100056d = position;
        this.f100054b.setItemChecked(position, true);
    }

    /* renamed from: f */
    public void m106447f(BaseAdapter mAdapter) {
        this.f100055c = mAdapter;
        this.f100054b.setAdapter((ListAdapter) mAdapter);
    }

    /* renamed from: g */
    public void m106448g(View anchor) {
        this.f100053a.showAsDropDown(anchor);
        C6778g.m24682d().m24684b(this.f100053a);
        this.f100054b.setItemChecked(this.f100056d, true);
    }

    /* renamed from: h */
    public void m106449h(View parent, int gravity, int x11, int y11) {
        this.f100053a.showAtLocation(parent, gravity, x11, y11);
        C6778g.m24682d().m24684b(this.f100053a);
        this.f100054b.setItemChecked(this.f100056d, true);
    }

    public C26049f(ListView lvSelector) {
        this.f100054b = lvSelector;
        this.f100053a = new PopupWindow((View) lvSelector, -1, -2, true);
        lvSelector.setOnItemClickListener(this);
        lvSelector.setChoiceMode(1);
        this.f100053a.setOutsideTouchable(true);
        this.f100053a.setBackgroundDrawable(new ColorDrawable(0));
        this.f100053a.setAnimationStyle(C25727R.style.popupwindow_bottom_anmation);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        this.f100056d = position;
        this.f100054b.setItemChecked(position, true);
        m106442a();
        a aVar = this.f100057e;
        if (aVar != null) {
            aVar.mo106329a(position);
        }
        NBSActionInstrumentation.onItemClickExit();
    }
}
