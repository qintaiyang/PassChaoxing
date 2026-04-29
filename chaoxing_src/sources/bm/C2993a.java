package bm;

import am.C0163c;
import android.content.Context;
import android.database.Cursor;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: bm.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C2993a {

    /* renamed from: a */
    public C2994b f3205a;

    /* renamed from: b */
    public int f3206b;

    /* renamed from: a */
    public synchronized boolean m4520a() {
        return this.f3205a.m4530g(this.f3206b);
    }

    /* renamed from: b */
    public synchronized boolean m4521b(String keyword) {
        return this.f3205a.m4531h(this.f3206b, keyword);
    }

    /* renamed from: h */
    public synchronized boolean m4527h(C0163c searchHistory) {
        searchHistory.m924j(this.f3206b);
        return this.f3205a.m4536n(searchHistory);
    }

    /* renamed from: i */
    public synchronized boolean m4528i(C0163c searchHistory) {
        return this.f3205a.m4538p(searchHistory);
    }

    /* renamed from: c */
    public boolean m4522c(String keyWord) {
        return this.f3205a.m4532i(this.f3206b, keyWord);
    }

    /* renamed from: d */
    public List<C0163c> m4523d() {
        return this.f3205a.m4534k(this.f3206b);
    }

    /* renamed from: e */
    public C0163c m4524e(Cursor cursor) {
        return this.f3205a.m4535m(cursor);
    }

    /* renamed from: f */
    public int m4525f() {
        return this.f3206b;
    }

    /* renamed from: g */
    public C2994b m4526g() {
        return this.f3205a;
    }

    public C2993a(Context context, int type) {
        this.f3205a = C2994b.m4529l(context);
        this.f3206b = type;
    }
}
