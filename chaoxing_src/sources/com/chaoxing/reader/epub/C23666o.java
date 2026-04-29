package com.chaoxing.reader.epub;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import com.chaoxing.reader.epub.mark.BookMarks;
import com.chaoxing.reader.epub.mark.PageMark;
import java.util.List;
import p789nq.C37993e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.epub.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23666o extends C23609a {

    /* renamed from: c */
    public static final String f88100c = "EPUB_READER";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.o$a */
    public class a extends AbstractC23652k1<String, C23691w0> {

        /* renamed from: e */
        public final /* synthetic */ Context f88101e;

        /* renamed from: f */
        public final /* synthetic */ String f88102f;

        public a(final Context val$context, final String val$bookId) {
            this.f88101e = val$context;
            this.f88102f = val$bookId;
        }

        @Override // com.chaoxing.reader.epub.AbstractC23652k1
        @NonNull
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public C23717z1<C23691w0> mo94836d(String s11) {
            try {
                List<PageMark> listM156486j = C37993e.m156477g(this.f88101e.getApplicationContext()).m156486j(this.f88102f);
                C23691w0 c23691w0 = new C23691w0();
                c23691w0.m95654d(listM156486j);
                return C23717z1.m95811k(c23691w0);
            } catch (Throwable th2) {
                Log.e("EPUB_READER", Log.getStackTraceString(th2));
                return C23717z1.m95808a(th2.getMessage(), null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.o$b */
    public class b extends AbstractC23652k1<String[], C23691w0> {

        /* renamed from: e */
        public final /* synthetic */ Context f88104e;

        /* renamed from: f */
        public final /* synthetic */ String[] f88105f;

        public b(final Context val$context, final String[] val$bookId) {
            this.f88104e = val$context;
            this.f88105f = val$bookId;
        }

        @Override // com.chaoxing.reader.epub.AbstractC23652k1
        @NonNull
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public C23717z1<C23691w0> mo94836d(String[] s11) {
            try {
                C37993e c37993eM156477g = C37993e.m156477g(this.f88104e.getApplicationContext());
                String[] strArr = this.f88105f;
                List<PageMark> listM156487k = c37993eM156477g.m156487k(strArr[0], Integer.parseInt(strArr[1]));
                C23691w0 c23691w0 = new C23691w0();
                c23691w0.m95654d(listM156487k);
                return C23717z1.m95811k(c23691w0);
            } catch (Throwable th2) {
                Log.e("EPUB_READER", Log.getStackTraceString(th2));
                return C23717z1.m95808a(th2.getMessage(), null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.o$c */
    public class c extends AbstractC23652k1<String, C23691w0> {

        /* renamed from: e */
        public final /* synthetic */ Context f88107e;

        /* renamed from: f */
        public final /* synthetic */ String f88108f;

        public c(final Context val$context, final String val$bookId) {
            this.f88107e = val$context;
            this.f88108f = val$bookId;
        }

        @Override // com.chaoxing.reader.epub.AbstractC23652k1
        @NonNull
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public C23717z1<C23691w0> mo94836d(String s11) {
            try {
                List<BookMarks> listM156483f = C37993e.m156477g(this.f88107e.getApplicationContext()).m156483f(this.f88108f);
                C23691w0 c23691w0 = new C23691w0();
                c23691w0.m95653c(listM156483f);
                return C23717z1.m95811k(c23691w0);
            } catch (Throwable th2) {
                Log.e("EPUB_READER", Log.getStackTraceString(th2));
                return C23717z1.m95808a(th2.getMessage(), null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.o$d */
    public class d extends AbstractC23652k1<String, C23691w0> {

        /* renamed from: e */
        public final /* synthetic */ Context f88110e;

        /* renamed from: f */
        public final /* synthetic */ String f88111f;

        public d(final Context val$context, final String val$bookId) {
            this.f88110e = val$context;
            this.f88111f = val$bookId;
        }

        @Override // com.chaoxing.reader.epub.AbstractC23652k1
        @NonNull
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public C23717z1<C23691w0> mo94836d(String s11) {
            try {
                List<PageMark> listM156496t = C37993e.m156477g(this.f88110e.getApplicationContext()).m156496t(this.f88111f);
                C23691w0 c23691w0 = new C23691w0();
                c23691w0.m95654d(listM156496t);
                return C23717z1.m95811k(c23691w0);
            } catch (Throwable th2) {
                Log.e("EPUB_READER", Log.getStackTraceString(th2));
                return C23717z1.m95808a(th2.getMessage(), null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.o$e */
    public class e extends AbstractC23652k1<String, C23691w0> {

        /* renamed from: e */
        public final /* synthetic */ Context f88113e;

        /* renamed from: f */
        public final /* synthetic */ String f88114f;

        public e(final Context val$context, final String val$bookId) {
            this.f88113e = val$context;
            this.f88114f = val$bookId;
        }

        @Override // com.chaoxing.reader.epub.AbstractC23652k1
        @NonNull
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public C23717z1<C23691w0> mo94836d(String s11) {
            try {
                List<BookMarks> listM156495s = C37993e.m156477g(this.f88113e.getApplicationContext()).m156495s(this.f88114f);
                C23691w0 c23691w0 = new C23691w0();
                c23691w0.m95653c(listM156495s);
                return C23717z1.m95811k(c23691w0);
            } catch (Throwable th2) {
                Log.e("EPUB_READER", Log.getStackTraceString(th2));
                return C23717z1.m95808a(th2.getMessage(), null);
            }
        }
    }

    /* renamed from: g */
    public LiveData<C23717z1<C23691w0>> m95545g(Context context, String bookId) {
        c cVar = new c(context, bookId);
        m95337a(cVar);
        return cVar.m95501b(bookId);
    }

    /* renamed from: h */
    public LiveData<C23717z1<C23691w0>> m95546h(Context context, String[] bookId) {
        b bVar = new b(context, bookId);
        m95337a(bVar);
        return bVar.m95501b(bookId);
    }

    /* renamed from: i */
    public LiveData<C23717z1<C23691w0>> m95547i(Context context, String bookId) {
        a aVar = new a(context, bookId);
        m95337a(aVar);
        return aVar.m95501b(bookId);
    }

    /* renamed from: j */
    public LiveData<C23717z1<C23691w0>> m95548j(Context context, String bookId) {
        e eVar = new e(context, bookId);
        m95337a(eVar);
        return eVar.m95501b(bookId);
    }

    /* renamed from: k */
    public LiveData<C23717z1<C23691w0>> m95549k(Context context, String bookId) {
        d dVar = new d(context, bookId);
        m95337a(dVar);
        return dVar.m95501b(bookId);
    }
}
