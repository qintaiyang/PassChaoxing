package com.chaoxing.mobile.clouddisk.upload;

import ae.C0133a;
import android.content.Context;
import android.graphics.BitmapFactory;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.media.MediaMetadata;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.ThirdCloudData;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32535s;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import okhttp3.MultipartBody;
import org.json.JSONException;
import org.json.JSONObject;
import p047bk.C2986a;
import p716kf.InterfaceC35306b;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.clouddisk.upload.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10813h {

    /* renamed from: d */
    public static final String f36462d = "h";

    /* renamed from: e */
    public static C10813h f36463e;

    /* renamed from: a */
    public List<UriFile> f36464a = null;

    /* renamed from: b */
    public List<JSONObject> f36465b = null;

    /* renamed from: c */
    public InterfaceC39530d<String> f36466c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.h$a */
    public class a implements InterfaceC10812g {

        /* renamed from: a */
        public final /* synthetic */ c f36467a;

        public a(final c val$progressListener) {
            this.f36467a = val$progressListener;
        }

        @Override // com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g
        /* renamed from: a */
        public void mo39433a(long bytesWritten, long contentLength, boolean done) {
            c cVar = this.f36467a;
            if (cVar != null) {
                cVar.mo41180a(bytesWritten, contentLength, done);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.h$b */
    public class b implements InterfaceC39534f<String> {

        /* renamed from: a */
        public final /* synthetic */ LifecycleOwner f36469a;

        /* renamed from: b */
        public final /* synthetic */ UriFile f36470b;

        /* renamed from: c */
        public final /* synthetic */ Observer f36471c;

        /* renamed from: d */
        public final /* synthetic */ c f36472d;

        /* renamed from: e */
        public final /* synthetic */ Result f36473e;

        public b(final LifecycleOwner val$context, final UriFile val$file, final Observer val$observer, final c val$progressListener, final Result val$result) {
            this.f36469a = val$context;
            this.f36470b = val$file;
            this.f36471c = val$observer;
            this.f36472d = val$progressListener;
            this.f36473e = val$result;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> apiResponse, Throwable t11) {
            C10813h.this.m41177i(this.f36471c, new Result());
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            if (!response.m160417g()) {
                C10813h.this.m41177i(this.f36471c, this.f36473e);
            } else if (!C26117w.m106867s(response.m160413a())) {
                C10813h.this.m41175g(this.f36469a, response, this.f36470b, this.f36471c, this.f36472d);
            } else {
                C10813h.this.m41177i(this.f36471c, this.f36473e);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.h$c */
    public interface c {
        /* renamed from: a */
        void mo41180a(long bytesWritten, long contentLength, boolean done);

        void onStart();
    }

    /* renamed from: e */
    public final long[] m41174e(UriFile file) {
        long[] jArr = new long[2];
        if (file == null) {
            return jArr;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        try {
            NBSBitmapFactoryInstrumentation.decodeStream(C8104e.m30969l().m30979m().getContentResolver().openInputStream(file.getUri()), null, options);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        jArr[0] = options.outWidth;
        jArr[1] = options.outHeight;
        return jArr;
    }

    /* renamed from: g */
    public final void m41175g(LifecycleOwner context, C39533e0<String> data, UriFile file, Observer observer, c uploadListener) {
        Observer observer2;
        Exception exc;
        ThirdCloudData thirdCloudData;
        try {
            JSONObject jSONObject = new JSONObject(data.m160413a());
            Result result = new Result();
            try {
                if (jSONObject.optBoolean("succ")) {
                    try {
                        result.setStatus(1);
                        ThirdCloudData thirdCloudData2 = (ThirdCloudData) C0133a.m637b(jSONObject.toString(), ThirdCloudData.class);
                        if (thirdCloudData2 == null) {
                            thirdCloudData2 = new ThirdCloudData();
                        }
                        thirdCloudData2.setSize(file.length());
                        thirdCloudData = thirdCloudData2;
                    } catch (Exception e11) {
                        exc = e11;
                        observer2 = observer;
                        try {
                            exc.printStackTrace();
                            m41177i(observer2, result);
                        } catch (JSONException e12) {
                            e = e12;
                            C6335d.m22919d().mo22908e(f36462d, (String) null, e);
                            m41177i(observer2, new Result());
                            return;
                        }
                    }
                } else {
                    result.setStatus(0);
                    thirdCloudData = null;
                }
                observer2 = observer;
                try {
                    m41176h(context, result, thirdCloudData, file, observer2);
                } catch (Exception e13) {
                    e = e13;
                    exc = e;
                    exc.printStackTrace();
                    m41177i(observer2, result);
                }
            } catch (Exception e14) {
                e = e14;
                observer2 = observer;
            }
        } catch (JSONException e15) {
            e = e15;
            observer2 = observer;
        }
    }

    /* renamed from: f */
    public static C10813h m41171f() {
        if (f36463e == null) {
            synchronized (C10813h.class) {
                try {
                    if (f36463e == null) {
                        f36463e = new C10813h();
                    }
                } finally {
                }
            }
        }
        return f36463e;
    }

    /* renamed from: c */
    public void m41172c(LifecycleOwner context, String url, c progressListener, List<UriFile> list, Observer<Result> observer) {
        this.f36465b = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.f36464a = arrayList;
        arrayList.addAll(list);
        if (list.size() > 0) {
            Iterator<UriFile> it = list.iterator();
            while (it.hasNext()) {
                m41178j(context, url, progressListener, it.next(), observer);
            }
        }
    }

    /* renamed from: d */
    public void m41173d() {
        InterfaceC39530d<String> interfaceC39530d = this.f36466c;
        if (interfaceC39530d == null || !interfaceC39530d.isExecuted()) {
            return;
        }
        this.f36466c.cancel();
        this.f36466c = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: h */
    public final void m41176h(LifecycleOwner context, Result result, ThirdCloudData cloudData, UriFile file, Observer observer) {
        if (this.f36464a == null) {
            result.setData(cloudData);
            observer.onChanged(result);
            return;
        }
        try {
            long[] jArrM41174e = m41174e(file);
            if (C10355f0.m39519z0(file.getName())) {
                try {
                    cloudData.setDuration(MediaMetadata.extract((Context) context, file.getUri()).duration);
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("html", cloudData.getHtml());
            jSONObject.put("duration", cloudData.getDuration());
            jSONObject.put("size", file.length());
            jSONObject.put("width", jArrM41174e[0]);
            jSONObject.put("height", jArrM41174e[1]);
            this.f36465b.add(jSONObject);
            result.setData(this.f36465b);
            if (this.f36465b.size() == this.f36464a.size()) {
                observer.onChanged(result);
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    /* renamed from: i */
    public final void m41177i(Observer observer, Result result) {
        this.f36465b.add(new JSONObject());
        result.setStatus(1);
        result.setMessage("访问接口异常");
        result.setData(this.f36465b);
        if (this.f36465b.size() == this.f36464a.size()) {
            observer.onChanged(result);
        }
    }

    /* renamed from: j */
    public final void m41178j(LifecycleOwner context, String url, c progressListener, UriFile file, Observer observer) {
        C10818m c10818m;
        Result result = new Result();
        try {
            c10818m = new C10818m(file, new a(progressListener));
        } catch (Exception e11) {
            e11.printStackTrace();
            c10818m = null;
        }
        if (c10818m == null) {
            m41177i(observer, result);
            return;
        }
        MultipartBody.Builder type = new MultipartBody.Builder().setType(MultipartBody.FORM);
        HashMap map = new HashMap();
        type.addFormDataPart("qqfile", file.getName(), c10818m).addFormDataPart("puid", AccountManager.m97946E().m97969F().getPuid()).addFormDataPart("bucketName", "smallfiles").addFormDataPart("source", "SOOC");
        InterfaceC39530d<String> interfaceC39530dM140540W0 = ((InterfaceC35306b) C32535s.m132429a().m135177l(2147483647L).m135180o(2147483647L).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140540W0(url, map, type.build());
        this.f36466c = interfaceC39530dM140540W0;
        interfaceC39530dM140540W0.mo160392i(new b(context, file, observer, progressListener, result));
    }

    /* renamed from: k */
    public void m41179k(LifecycleOwner context, String url, c progressListener, UriFile file, Observer<Result> observer) {
        if (file != null) {
            if (progressListener != null) {
                progressListener.onStart();
            }
            m41178j(context, url, progressListener, file, observer);
        }
    }
}
