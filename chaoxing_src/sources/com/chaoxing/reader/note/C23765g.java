package com.chaoxing.reader.note;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import com.chaoxing.reader.util.C23887l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.note.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23765g {

    /* renamed from: h */
    public static final int f88899h = 0;

    /* renamed from: i */
    public static final int f88900i = 1;

    /* renamed from: j */
    public static final int f88901j = 2;

    /* renamed from: k */
    public static final int f88902k = 3;

    /* renamed from: a */
    public Context f88903a;

    /* renamed from: b */
    public String f88904b;

    /* renamed from: c */
    public String f88905c;

    /* renamed from: d */
    public int f88906d;

    /* renamed from: e */
    public int f88907e;

    /* renamed from: f */
    public int f88908f;

    /* renamed from: g */
    public Handler f88909g;

    public C23765g(Context context) {
        this.f88903a = context;
    }

    /* renamed from: a */
    public void m96173a() {
        int i11 = this.f88906d;
        if (i11 == 0) {
            Intent intentM96175c = m96175c(this.f88904b);
            if (!Activity.class.isInstance(this.f88903a)) {
                intentM96175c.addFlags(268435456);
            }
            this.f88903a.startActivity(intentM96175c);
            return;
        }
        if (i11 == 1) {
            Intent intentM96174b = m96174b(this.f88904b);
            if (!Activity.class.isInstance(this.f88903a)) {
                intentM96174b.addFlags(268435456);
            }
            this.f88903a.startActivity(intentM96174b);
            return;
        }
        if (i11 != 2 && i11 == 3) {
            Message messageObtainMessage = this.f88909g.obtainMessage(1);
            messageObtainMessage.arg1 = this.f88908f;
            messageObtainMessage.arg2 = this.f88907e;
            messageObtainMessage.sendToTarget();
        }
    }

    /* renamed from: b */
    public final Intent m96174b(String url) {
        Intent intent = new Intent();
        intent.addFlags(268435456);
        intent.setAction("android.intent.action.VIEW");
        intent.setDataAndType(Uri.parse(url), C23887l.m97107a(url));
        return intent;
    }

    /* renamed from: c */
    public final Intent m96175c(String url) {
        if (url == null || url.length() <= 0) {
            return null;
        }
        return new Intent("android.intent.action.VIEW", Uri.parse(url));
    }

    /* renamed from: d */
    public Handler m96176d() {
        return this.f88909g;
    }

    /* renamed from: e */
    public int m96177e() {
        return this.f88907e;
    }

    /* renamed from: f */
    public int m96178f() {
        return this.f88908f;
    }

    /* renamed from: g */
    public String m96179g() {
        return this.f88905c;
    }

    /* renamed from: h */
    public int m96180h() {
        return this.f88906d;
    }

    /* renamed from: i */
    public String m96181i() {
        return this.f88904b;
    }

    /* renamed from: j */
    public void m96182j(String url, int pageType, int pageNum) {
        if (url == null || url.equals("")) {
            this.f88906d = 3;
            this.f88907e = pageNum;
            this.f88908f = pageType;
        } else if (url.startsWith("http://")) {
            this.f88904b = url;
            this.f88906d = 0;
        } else if (url.startsWith("file:///")) {
            this.f88904b = url;
            this.f88906d = 1;
        }
    }

    /* renamed from: k */
    public void m96183k(Handler mNoteHandler) {
        this.f88909g = mNoteHandler;
    }

    /* renamed from: l */
    public void m96184l(int mPageNum) {
        this.f88907e = mPageNum;
    }

    /* renamed from: m */
    public void m96185m(int mPageType) {
        this.f88908f = mPageType;
    }

    /* renamed from: n */
    public void m96186n(String mTitle) {
        this.f88905c = mTitle;
    }

    /* renamed from: o */
    public void m96187o(int mType) {
        this.f88906d = mType;
    }

    /* renamed from: p */
    public void m96188p(String mURL) {
        this.f88904b = mURL;
    }

    public C23765g(Context context, String mURL, int mType) {
        this.f88904b = mURL;
        this.f88906d = mType;
        this.f88903a = context;
    }

    public C23765g(Context context, int pageType, int pageNum, int type) {
        this.f88903a = context;
        this.f88907e = pageNum;
        this.f88908f = pageType;
        this.f88906d = type;
    }
}
