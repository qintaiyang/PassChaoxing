package com.chaoxing.reader.pdz;

import com.chaoxing.reader.epub.C23612a2;
import com.chaoxing.reader.epub.InterfaceC23641h;
import com.chaoxing.reader.epub.InterfaceC23686u1;
import com.chaoxing.reader.epub.nativeapi.Bookmark;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.pdz.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23823c {

    /* renamed from: a */
    public final List<InterfaceC23686u1> f89256a = new ArrayList();

    /* renamed from: b */
    public final List<InterfaceC23641h> f89257b = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.c$a */
    public static final class a {

        /* renamed from: a */
        public static final C23823c f89258a = new C23823c();
    }

    /* renamed from: c */
    public static C23823c m96575c() {
        return a.f89258a;
    }

    /* renamed from: a */
    public void m96576a(InterfaceC23641h calcPageNumberCallback) {
        if (this.f89257b.contains(calcPageNumberCallback)) {
            return;
        }
        this.f89257b.add(calcPageNumberCallback);
    }

    /* renamed from: b */
    public void m96577b(InterfaceC23686u1 listener) {
        if (this.f89256a.contains(listener)) {
            return;
        }
        this.f89256a.add(listener);
    }

    /* renamed from: d */
    public void m96578d(Bookmark bookmark) {
        for (InterfaceC23641h interfaceC23641h : this.f89257b) {
            if (interfaceC23641h != null) {
                interfaceC23641h.mo94897b(bookmark);
            }
        }
    }

    /* renamed from: e */
    public void m96579e(Bookmark bookmark) {
        for (InterfaceC23641h interfaceC23641h : this.f89257b) {
            if (interfaceC23641h != null) {
                interfaceC23641h.mo94896a(bookmark);
            }
        }
    }

    /* renamed from: f */
    public void m96580f(C23612a2 newSettings) {
        for (InterfaceC23686u1 interfaceC23686u1 : this.f89256a) {
            if (interfaceC23686u1 != null) {
                interfaceC23686u1.mo94894a(newSettings);
            }
        }
    }

    /* renamed from: g */
    public void m96581g() {
        this.f89257b.clear();
        this.f89256a.clear();
    }
}
