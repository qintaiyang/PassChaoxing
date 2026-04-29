package com.chaoxing.reader.pdz.bookcatalog;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.artifex.mupdf.MuPDFCore;
import com.chaoxing.reader.pdz.bean.Book;
import com.chaoxing.util.Security;
import java.io.File;
import java.util.Objects;
import okhttp3.Request;
import org.apache.http.HttpHeaders;
import p894qq.C39312c;
import p894qq.C39314e;
import p894qq.C39315f;
import p929rq.C39595c;
import p929rq.C39599g;
import p949sq.AbstractC40082a;
import p949sq.C40084c;
import p949sq.C40085d;
import p949sq.C40086e;
import sd.C40046c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.pdz.bookcatalog.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23802a extends AbstractC40082a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.bookcatalog.a$a */
    public class a extends C40084c.e<C40086e<?>> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f89144a;

        public a(final MutableLiveData val$liveData) {
            this.f89144a = val$liveData;
        }

        @Override // p949sq.C40084c.e
        /* renamed from: c */
        public void mo96467c(Throwable e11) {
            this.f89144a.setValue(C40086e.m162957c(e11.getMessage()));
        }

        @Override // p949sq.C40084c.e
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public C40086e<?> mo96465a() throws Exception {
            C39595c c39595cM96475a = new C23804c(C23802a.this.f146078a).m96475a();
            return c39595cM96475a == null ? C40086e.m162957c("解析图书目录失败") : C40086e.m162960f(c39595cM96475a);
        }

        @Override // p949sq.C40084c.e
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo96466b(C40086e<?> resource) {
            this.f89144a.setValue(resource);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.bookcatalog.a$b */
    public class b extends C40084c.e<C40086e<?>> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f89146a;

        public b(final MutableLiveData val$liveData) {
            this.f89146a = val$liveData;
        }

        @Override // p949sq.C40084c.e
        /* renamed from: c */
        public void mo96467c(Throwable e11) {
            this.f89146a.setValue(C40086e.m162957c(e11.getMessage()));
        }

        @Override // p949sq.C40084c.e
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public C40086e<?> mo96465a() throws Exception {
            Book bookM160721c = C23802a.this.f146078a.m160721c();
            MuPDFCore muPDFCoreM162950b = C40085d.m162949a().m162950b(bookM160721c.getBookPath());
            String str = C23802a.this.f146078a.m160722d() + File.separator + bookM160721c.getSsId() + "_cat.xml";
            if (muPDFCoreM162950b == null || !muPDFCoreM162950b.creatCatxml(str)) {
                return C40086e.m162957c("获取图书目录失败");
            }
            muPDFCoreM162950b.addCatxml(str);
            C39595c c39595cM96475a = new C23804c(C23802a.this.f146078a).m96475a();
            return c39595cM96475a == null ? C40086e.m162957c("解析图书目录失败") : C40086e.m162960f(c39595cM96475a);
        }

        @Override // p949sq.C40084c.e
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo96466b(C40086e<?> resource) {
            this.f89146a.setValue(resource);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.bookcatalog.a$c */
    public class c extends AbstractC23805d {

        /* renamed from: e */
        public final /* synthetic */ MediatorLiveData f89148e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String dstDir, String fileName, final MediatorLiveData val$liveData) {
            super(dstDir, fileName);
            this.f89148e = val$liveData;
        }

        @Override // com.chaoxing.reader.pdz.bookcatalog.AbstractC23805d
        /* renamed from: b */
        public void mo96472b(Exception e11) {
            this.f89148e.setValue(C40086e.m162957c(e11.getMessage()));
        }

        @Override // com.chaoxing.reader.pdz.bookcatalog.AbstractC23805d
        /* renamed from: c */
        public void mo96473c(File file) {
            MediatorLiveData mediatorLiveData = this.f89148e;
            LiveData liveDataM96462k = C23802a.this.m96462k();
            final MediatorLiveData mediatorLiveData2 = this.f89148e;
            Objects.requireNonNull(mediatorLiveData2);
            mediatorLiveData.addSource(liveDataM96462k, new Observer() { // from class: com.chaoxing.reader.pdz.bookcatalog.b
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    mediatorLiveData2.postValue((C40086e) obj);
                }
            });
        }

        @Override // com.chaoxing.reader.pdz.bookcatalog.AbstractC23805d
        /* renamed from: d */
        public void mo96474d(int progress) {
        }
    }

    /* renamed from: i */
    public final String m96460i(String ssId) {
        Security security = new Security();
        String strEncodeSSId = security.EncodeSSId(ssId.substring(0, 3) + "\\" + ssId.substring(3, 6) + "\\" + ssId.substring(6, 8));
        StringBuilder sb2 = new StringBuilder();
        sb2.append(ssId);
        sb2.append("f0^u94*#cD1k");
        return "https://path.sslibrary.com/cat/cat2xml.dll?kid=" + strEncodeSSId + "&a=" + security.MakeAuthCodeV1(sb2.toString());
    }

    /* renamed from: j */
    public LiveData<C40086e<?>> m96461j() {
        File file = new File(this.f146078a.m160722d());
        if (!file.exists()) {
            file.mkdirs();
        }
        String str = this.f146078a.m160736r() + "_cat.xml";
        File file2 = new File(file, str);
        try {
            if (file2.exists() && file2.length() > 0) {
                return m96462k();
            }
            Book bookM160721c = this.f146078a.m160721c();
            return (bookM160721c == null || bookM160721c.getBookType() != 2) ? m96464m(file, str) : m96463l();
        } catch (Exception unused) {
            return new MutableLiveData();
        }
    }

    /* renamed from: k */
    public final LiveData<C40086e<?>> m96462k() {
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f146079b.m162946d(new a(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: l */
    public final LiveData<C40086e<?>> m96463l() {
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f146079b.m162946d(new b(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: m */
    public final LiveData<C40086e<?>> m96464m(File dstDir, String name) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C39315f.m160028b().m160031d(new C39312c(), new C40046c().mo132436a()).m160029a().newCall(new Request.Builder().addHeader("User-Agent", C39314e.m160027b()).addHeader(HttpHeaders.ACCEPT_LANGUAGE, C39314e.m160026a()).url(m96460i(this.f146078a.m160736r())).build()).enqueue(new c(dstDir.getAbsolutePath(), name, mediatorLiveData));
        return mediatorLiveData;
    }

    public C23802a(C39599g bookStorage) {
        super(bookStorage);
    }
}
