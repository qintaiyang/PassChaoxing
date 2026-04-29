package com.chaoxing.mobile.note.widget;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.util.C26117w;
import p645i4.AbstractC33827a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.widget.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18970a extends AbstractC33827a {

    /* renamed from: g */
    public String f69395g;

    /* renamed from: h */
    public String f69396h;

    /* renamed from: i */
    public String f69397i;

    /* renamed from: j */
    public String f69398j;

    /* renamed from: k */
    public View f69399k;

    /* renamed from: l */
    public int f69400l;

    @Override // p645i4.AbstractC33827a
    /* renamed from: d */
    public int mo74630d() {
        return 0;
    }

    /* renamed from: n */
    public void m74632n() {
        m136885j(1);
    }

    /* renamed from: q */
    public void m74635q() {
        m136885j(2);
    }

    @Override // p645i4.AbstractC33827a
    /* renamed from: a */
    public void mo74627a(BaseViewHolder holder) {
        this.f69399k = holder.m18688t(C8207R.id.rl_footer);
        TextView textView = (TextView) holder.m18688t(C8207R.id.tvLoadMore);
        TextView textView2 = (TextView) holder.m18688t(C8207R.id.tv_loading);
        textView.setVisibility(8);
        RelativeLayout relativeLayout = (RelativeLayout) holder.m18688t(C8207R.id.rlLoading);
        relativeLayout.setVisibility(8);
        TextView textView3 = (TextView) holder.m18688t(C8207R.id.tvNoMore);
        textView3.setVisibility(8);
        View view = this.f69399k;
        if (view != null) {
            view.setVisibility(this.f69400l);
        }
        if (!C26117w.m106867s(this.f69398j)) {
            textView2.setText(this.f69398j);
        }
        int iM136881e = m136881e();
        if (iM136881e == 2) {
            relativeLayout.setVisibility(0);
            return;
        }
        if (iM136881e == 4) {
            textView3.setVisibility(0);
            textView3.setText(this.f69396h);
        } else if (iM136881e == 3) {
            textView3.setVisibility(0);
            textView3.setText("加载更多失败");
        } else {
            textView.setVisibility(0);
            textView.setText(this.f69395g);
        }
    }

    @Override // p645i4.AbstractC33827a
    /* renamed from: b */
    public int mo74628b() {
        return C8207R.layout.topic_reply_list_footer;
    }

    @Override // p645i4.AbstractC33827a
    /* renamed from: c */
    public int mo74629c() {
        return C8207R.id.tvNoMore;
    }

    @Override // p645i4.AbstractC33827a
    /* renamed from: f */
    public int mo74631f() {
        return C8207R.id.rlLoading;
    }

    /* renamed from: p */
    public void m74634p(int visible) {
        View view = this.f69399k;
        if (view != null) {
            view.setVisibility(visible);
        } else {
            this.f69400l = visible;
        }
    }

    /* renamed from: r */
    public void m74636r(String hint) {
        this.f69396h = hint;
    }

    /* renamed from: s */
    public void m74637s(String str) {
        this.f69395g = str;
    }

    /* renamed from: t */
    public void m74638t(String str) {
        this.f69398j = str;
    }

    /* renamed from: o */
    public void m74633o(boolean enable) {
    }
}
