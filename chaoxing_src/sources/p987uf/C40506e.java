package p987uf;

import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.android.file.UriFile;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.io.File;
import java.io.InputStream;
import java.util.List;
import p878q9.C39261d;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: uf.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40506e {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: uf.e$a */
    public class a implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f147856a;

        public a(final MutableLiveData val$copyLiveData) {
            this.f147856a = val$copyLiveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean complete) {
            this.f147856a.postValue(complete);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            this.f147856a.postValue(Boolean.FALSE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: uf.e$b */
    public class b implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ List f147857a;

        /* renamed from: b */
        public final /* synthetic */ Context f147858b;

        /* renamed from: c */
        public final /* synthetic */ List f147859c;

        public b(final List val$srcList, final Context val$appContext, final List val$destList) {
            this.f147857a = val$srcList;
            this.f147858b = val$appContext;
            this.f147859c = val$destList;
        }

        /* renamed from: a */
        public Boolean m164897a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            for (int i11 = 0; i11 < this.f147857a.size(); i11++) {
                try {
                    C39261d.m159725b(this.f147858b, (Uri) this.f147857a.get(i11), new File((String) this.f147859c.get(i11)));
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            Boolean bool = Boolean.TRUE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM164897a = m164897a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM164897a;
        }
    }

    /* renamed from: a */
    public static LiveData<Boolean> m164892a(Context context, List<Uri> srcList, List<String> destList) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        if (srcList.isEmpty() || srcList.size() != destList.size()) {
            mutableLiveData.postValue(Boolean.FALSE);
            return mutableLiveData;
        }
        C40496a.m164886b().mo31222a(new b(srcList, context.getApplicationContext(), destList)).mo31205b(new a(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: b */
    public static boolean m164893b(Uri fileUri) {
        String path = fileUri.getPath();
        if (C33960f.m137137m(path)) {
            return new File(path).exists();
        }
        return false;
    }

    /* renamed from: c */
    public static boolean m164894c(Context context, Uri mediaUri) {
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(mediaUri);
            if (inputStreamOpenInputStream != null) {
                inputStreamOpenInputStream.close();
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: d */
    public static boolean m164895d(Context context, Uri uri) {
        if (UriFile.isFileUri(uri)) {
            return m164893b(uri);
        }
        if (UriFile.isMediaUri(uri)) {
            return m164894c(context, uri);
        }
        return false;
    }
}
