package com.chaoxing.mobile.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.flower.StatisUserDataView;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import p1135yv.C41778e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class NewUserInfoHeaderView extends FrameLayout {

    /* renamed from: a */
    public ImageView f86372a;

    /* renamed from: b */
    public TextView f86373b;

    /* renamed from: c */
    public TextView f86374c;

    /* renamed from: d */
    public StatisUserDataView f86375d;

    /* renamed from: e */
    public C41778e f86376e;

    /* renamed from: f */
    public Context f86377f;

    public NewUserInfoHeaderView(Context context) {
        this(context, null);
    }

    public NewUserInfoHeaderView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f86377f = context;
        m93784a(context);
        m93788e();
    }

    /* renamed from: a */
    public final void m93784a(Context context) {
        View.inflate(context, C8207R.layout.new_user_info_header, this);
        this.f86372a = (ImageView) findViewById(C8207R.id.ivPhoto);
        this.f86373b = (TextView) findViewById(C8207R.id.tvName);
        this.f86374c = (TextView) findViewById(C8207R.id.tvAccount);
        this.f86375d = (StatisUserDataView) findViewById(C8207R.id.statisView);
    }

    /* renamed from: b */
    public final void m93785b() {
        if (!AccountManager.m97946E().m98012c0()) {
            this.f86374c.setVisibility(8);
            this.f86373b.setText(AccountManager.m97946E().m97969F().getName());
        } else {
            this.f86373b.setText(C8207R.string.unlogin);
            this.f86374c.setText("");
            this.f86374c.setVisibility(8);
        }
    }

    /* renamed from: c */
    public void m93786c() {
        if (AccountManager.m97946E().m98012c0()) {
            this.f86372a.setImageResource(C25727R.drawable.icon_user_head_portrait);
            return;
        }
        String pic = AccountManager.m97946E().m97969F().getPic();
        if (pic != null && !pic.trim().equals("")) {
            C26119y.m106942q(this.f86377f, ImageUrlBuilder.m98169l(pic).m98180k(120).m98171b(), this.f86372a, C25727R.drawable.icon_user_head_portrait);
        } else {
            this.f86372a.setImageResource(C25727R.drawable.icon_user_head_portrait);
        }
    }

    /* renamed from: d */
    public void m93787d() {
        m93788e();
    }

    /* renamed from: e */
    public void m93788e() {
        m93786c();
        m93785b();
    }
}
