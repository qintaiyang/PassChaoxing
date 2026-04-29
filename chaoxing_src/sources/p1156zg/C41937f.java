package p1156zg;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.chaoxing.library.async2.CallData;
import com.chaoxing.securitylib.cert.OnlineCert;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import de.C32522f;
import ie.C33964j;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.http.HttpHeaders;
import p1015vd.C40729a;
import p1015vd.InterfaceC40731c;
import p1060wr.C41228b;
import p1060wr.C41229c;
import p1060wr.InterfaceC41230d;
import p1156zg.C41937f;
import p639hz.AbstractC33723a;
import p667iz.C34992a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: zg.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C41937f implements InterfaceC41230d {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: zg.f$a */
    public class a extends AbstractC33723a {

        /* renamed from: b */
        public final /* synthetic */ MutableLiveData f152274b;

        /* renamed from: c */
        public final /* synthetic */ File f152275c;

        /* renamed from: d */
        public final /* synthetic */ String f152276d;

        /* renamed from: e */
        public final /* synthetic */ Context f152277e;

        /* renamed from: f */
        public final /* synthetic */ OnlineCert f152278f;

        public a(final MutableLiveData val$downloadLiveData, final File val$certParent, final String val$downloadFileName, final Context val$context, final OnlineCert val$newCert) {
            this.f152274b = val$downloadLiveData;
            this.f152275c = val$certParent;
            this.f152276d = val$downloadFileName;
            this.f152277e = val$context;
            this.f152278f = val$newCert;
        }

        @Override // p667iz.C34992a.a
        /* renamed from: a */
        public void mo85607a(@NonNull C28854g task, @NonNull EndCause cause, @Nullable Exception realCause, @NonNull C34992a.b model) {
            if (cause == EndCause.COMPLETED) {
                File file = new File(this.f152275c, this.f152276d);
                if (file.exists()) {
                    final File file2 = new File(this.f152275c, C41228b.m166726e(this.f152277e));
                    if (file2.exists()) {
                        file2.delete();
                    }
                    file.renameTo(file2);
                    final OnlineCert onlineCert = this.f152278f;
                    final MutableLiveData mutableLiveData = this.f152274b;
                    new Thread(new Runnable() { // from class: zg.e
                        @Override // java.lang.Runnable
                        public final void run() {
                            C41937f.a.m169688g(this.f152270a, file2, onlineCert, mutableLiveData);
                        }
                    }).start();
                    return;
                }
            }
            this.f152274b.postValue(C41937f.this.m169684g(realCause != null ? realCause.getMessage() : "oaid cert download fail"));
        }

        @Override // p667iz.C34992a.a
        /* renamed from: c */
        public void mo85609c(@NonNull C28854g task, @NonNull ResumeFailedCause cause) {
            this.f152274b.postValue(C41937f.this.m169684g(cause.name()));
        }

        /* renamed from: g */
        public static /* synthetic */ void m169688g(a aVar, File file, OnlineCert onlineCert, MutableLiveData mutableLiveData) {
            aVar.getClass();
            if (TextUtils.equals(C33964j.m137167a(file), onlineCert.getCertificateMd5())) {
                C41229c c41229c = new C41229c();
                c41229c.m166741j(1);
                c41229c.m166739h(onlineCert.getCertificateVersion());
                c41229c.m166738g(file.getAbsolutePath());
                c41229c.m166737f(onlineCert.getCertificateMd5());
                mutableLiveData.postValue(c41229c);
                return;
            }
            mutableLiveData.postValue(C41937f.this.m169684g("md5 check fail"));
        }

        @Override // p667iz.C34992a.a
        /* renamed from: e */
        public void mo85610e(@NonNull C28854g task, @NonNull C34992a.b model) {
        }

        @Override // p667iz.C34992a.a
        /* renamed from: f */
        public void mo85611f(@NonNull C28854g task, long currentOffset, long totalLength) {
        }

        @Override // p667iz.C34992a.a
        /* renamed from: b */
        public void mo85608b(@NonNull C28854g task, int blockCount, long currentOffset, long totalLength) {
        }
    }

    /* renamed from: f */
    public final LiveData<Boolean> m169683f(final Context context, final OnlineCert newCert, final OnlineCert oldCert) {
        return Transformations.map(C40729a.m165576b(new InterfaceC40731c() { // from class: zg.c
            @Override // p1015vd.InterfaceC40731c
            public final Object doInBackground() {
                return C41937f.m169679b(newCert, oldCert, context);
            }
        }).execute(), new InterfaceC39210l() { // from class: zg.d
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C41937f.m169681d((CallData) obj);
            }
        });
    }

    /* renamed from: g */
    public final C41229c m169684g(String msg) {
        C41229c c41229c = new C41229c();
        c41229c.m166741j(0);
        c41229c.m166740i(msg);
        return c41229c;
    }

    /* renamed from: h */
    public final C41229c m169685h() {
        C41229c c41229c = new C41229c();
        c41229c.m166741j(-1);
        return c41229c;
    }

    /* renamed from: i */
    public final LiveData<C41229c> m169686i(Context context, OnlineCert newCert) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        File fileM166727f = C41228b.m166727f(context, newCert.getCertificateVersion());
        if (!fileM166727f.exists()) {
            fileM166727f.mkdirs();
        }
        String str = C41228b.m166726e(context) + ".temp";
        File file = new File(fileM166727f, str);
        if (file.exists()) {
            file.delete();
        }
        new C28854g.a(newCert.getCertificateUrl(), fileM166727f).m115309e(str).m115312h(m169687j()).m115313i(20).m115308d(1).m115314j(false).m115306b().m115295p(new a(mutableLiveData, fileM166727f, str, context, newCert));
        return mutableLiveData;
    }

    /* renamed from: j */
    public final Map<String, List<String>> m169687j() {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        arrayList.add(C32522f.m132401h());
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(C32522f.m132397d());
        map.put("User-Agent", arrayList);
        map.put(HttpHeaders.ACCEPT_LANGUAGE, arrayList2);
        return map;
    }

    /* renamed from: b */
    public static /* synthetic */ Boolean m169679b(OnlineCert onlineCert, OnlineCert onlineCert2, Context context) {
        boolean z11;
        if (onlineCert.getCertificateVersion() < onlineCert2.getCertificateVersion()) {
            return Boolean.TRUE;
        }
        if (onlineCert.getCertificateVersion() == onlineCert2.getCertificateVersion()) {
            File fileM166725d = C41228b.m166725d(context, onlineCert2.getCertificateVersion());
            if (fileM166725d.exists() && (TextUtils.isEmpty(onlineCert.getCertificateMd5()) || TextUtils.equals(C33964j.m137167a(fileM166725d), onlineCert.getCertificateMd5()))) {
                z11 = true;
            } else {
                z11 = false;
            }
            return Boolean.valueOf(z11);
        }
        return Boolean.FALSE;
    }

    /* renamed from: c */
    public static /* synthetic */ LiveData m169680c(C41937f c41937f, Context context, OnlineCert onlineCert, Boolean bool) {
        c41937f.getClass();
        if (bool.booleanValue()) {
            MutableLiveData mutableLiveData = new MutableLiveData();
            mutableLiveData.postValue(c41937f.m169685h());
            return mutableLiveData;
        }
        return c41937f.m169686i(context, onlineCert);
    }

    /* renamed from: d */
    public static /* synthetic */ Boolean m169681d(CallData callData) {
        boolean z11;
        if (callData.isSuccess() && ((Boolean) callData.getData()).booleanValue()) {
            z11 = true;
        } else {
            z11 = false;
        }
        return Boolean.valueOf(z11);
    }

    @Override // p1060wr.InterfaceC41230d
    /* renamed from: a */
    public LiveData<C41229c> mo166742a(final Context context, final OnlineCert newCert, OnlineCert oldCert) {
        return Transformations.switchMap(m169683f(context, newCert, oldCert), new InterfaceC39210l() { // from class: zg.b
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C41937f.m169680c(this.f152264a, context, newCert, (Boolean) obj);
            }
        });
    }
}
