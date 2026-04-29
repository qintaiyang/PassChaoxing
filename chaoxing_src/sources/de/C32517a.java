package de;

import ee.InterfaceC32806a;
import ie.C33960f;
import ie.C33968n;
import ie.InterfaceC33958d;
import ie.InterfaceC33966l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okhttp3.Cookie;
import okhttp3.HttpUrl;
import p624he.C33625a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: de.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C32517a implements InterfaceC32806a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: de.a$a */
    public class a implements InterfaceC33958d {

        /* renamed from: a */
        public final /* synthetic */ HttpUrl f125847a;

        /* renamed from: b */
        public final /* synthetic */ List f125848b;

        public a(final HttpUrl val$url, final List val$cookies) {
            this.f125847a = val$url;
            this.f125848b = val$cookies;
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            if (this.f125847a == null || this.f125848b == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = this.f125848b.iterator();
            while (it.hasNext()) {
                arrayList.add(((Cookie) it.next()).toString());
            }
            C33625a.m135947e(this.f125847a.toString(), arrayList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: de.a$b */
    public class b implements InterfaceC33966l<List<Cookie>> {

        /* renamed from: a */
        public final /* synthetic */ HttpUrl f125850a;

        public b(final HttpUrl val$url) {
            this.f125850a = val$url;
        }

        @Override // ie.InterfaceC33966l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<Cookie> run() throws Throwable {
            ArrayList arrayList = new ArrayList();
            String strM135943a = C33625a.m135943a(this.f125850a.toString());
            if (C33960f.m137137m(strM135943a)) {
                for (String str : strM135943a.split(";")) {
                    Cookie cookie = Cookie.parse(this.f125850a, str);
                    if (cookie != null) {
                        arrayList.add(cookie);
                    }
                }
            }
            return arrayList;
        }
    }

    @Override // ee.InterfaceC32806a
    /* renamed from: a */
    public void mo132363a(final HttpUrl url, final List<Cookie> cookies) {
        C33968n.m137221b(new a(url, cookies));
    }

    @Override // ee.InterfaceC32806a
    /* renamed from: b */
    public List<Cookie> mo132364b(final HttpUrl url) {
        return (List) C33968n.m137220a(new ArrayList(), new b(url));
    }
}
