package com.chaoxing.mobile.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import bw.C3030c;
import com.android.common.utils.StringUtils;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.image.loader.LoadingException;
import com.fanzhou.util.C26119y;
import p1135yv.C41778e;
import p1135yv.C41783j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class UserInfoHeaderView extends FrameLayout {

    /* renamed from: a */
    public ImageView f86477a;

    /* renamed from: b */
    public TextView f86478b;

    /* renamed from: c */
    public TextView f86479c;

    /* renamed from: d */
    public C25836a f86480d;

    /* renamed from: e */
    public C41778e f86481e;

    /* renamed from: f */
    public Context f86482f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.UserInfoHeaderView$a */
    public class C23399a extends C41783j {

        /* renamed from: a */
        public final /* synthetic */ String f86483a;

        public C23399a(final String val$imagePath) {
            this.f86483a = val$imagePath;
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String arg0, View arg1, Bitmap bitmap) {
            if (bitmap == null) {
                return;
            }
            UserInfoHeaderView.this.f86477a.setImageBitmap(bitmap);
            C26119y.m106935m0(bitmap, this.f86483a);
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onFailed(String arg0, View arg1, LoadingException arg2) {
            UserInfoHeaderView.this.f86477a.setImageResource(C25727R.drawable.icon_user_head_portrait);
        }
    }

    public UserInfoHeaderView(Context context) {
        this(context, null);
    }

    public UserInfoHeaderView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f86482f = context;
        this.f86481e = new C41778e(getResources().getInteger(C8207R.integer.avatar_width), getResources().getInteger(C8207R.integer.avatar_height));
        m93838b(context);
        this.f86480d = C25836a.m105597h();
        m93842f();
    }

    /* renamed from: b */
    public final void m93838b(Context context) {
        View.inflate(context, C8207R.layout.user_info_header, this);
        this.f86477a = (ImageView) findViewById(C8207R.id.ivPhoto);
        this.f86478b = (TextView) findViewById(C8207R.id.tvName);
        this.f86479c = (TextView) findViewById(C8207R.id.tvAccount);
    }

    /* renamed from: c */
    public final void m93839c() {
        if (!AccountManager.m97946E().m98012c0()) {
            if (!StringUtils.isEmpty(AccountManager.m97946E().m97969F().getNick())) {
                this.f86478b.setText(AccountManager.m97946E().m97969F().getNick());
            } else {
                this.f86478b.setText(AccountManager.m97946E().m97969F().getName());
            }
            if (AccountManager.m97946E().m97969F().getMaintype() == 1) {
                this.f86479c.setText(AccountManager.m97946E().m97969F().getEmail());
                return;
            } else {
                this.f86479c.setText(AccountManager.m97946E().m97969F().getPhone());
                return;
            }
        }
        this.f86478b.setText(C8207R.string.unlogin);
        this.f86479c.setText("");
    }

    /* renamed from: d */
    public void m93840d() {
        if (AccountManager.m97946E().m98012c0()) {
            this.f86477a.setImageResource(C25727R.drawable.icon_user_head_portrait);
            return;
        }
        String pic = AccountManager.m97946E().m97969F().getPic();
        if (pic != null && !pic.trim().equals("")) {
            String strM98171b = ImageUrlBuilder.m98169l(pic).m98180k(120).m98171b();
            String strM4697f = C3030c.m4697f(strM98171b);
            Bitmap bitmapM105614s = this.f86480d.m105614s(strM4697f, this.f86481e);
            if (bitmapM105614s != null) {
                this.f86477a.setImageBitmap(bitmapM105614s);
                return;
            } else {
                this.f86480d.m105606k(strM98171b, this.f86481e, null, new C23399a(strM4697f), null);
                return;
            }
        }
        this.f86477a.setImageResource(C25727R.drawable.icon_user_head_portrait);
    }

    /* renamed from: e */
    public void m93841e() {
        m93842f();
    }

    /* renamed from: f */
    public void m93842f() {
        m93840d();
        m93839c();
    }
}
