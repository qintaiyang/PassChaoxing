package com.chaoxing.mobile.exam.persistence;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.exam.bean.FaceData;
import com.fanzhou.loader.Result;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ge.C33346i;
import gh.InterfaceC33358c;
import ie.C33960f;
import ie.C33964j;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.NoSuchAlgorithmException;
import okhttp3.ResponseBody;
import org.json.JSONException;
import org.json.JSONObject;
import p1119yd.C41628a;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.exam.persistence.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12205a {

    /* renamed from: a */
    public static final String f42015a = "uWwjeEKsri";

    /* renamed from: b */
    public static volatile C12205a f42016b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.persistence.a$a */
    public class a extends AbstractC33340c<Result> {
        public a() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            String strString = responseBody.string();
            Result result = new Result();
            if (C33960f.m137137m(strString)) {
                try {
                    JSONObject jSONObject = new JSONObject(strString);
                    int iOptInt = jSONObject.optInt("result");
                    String strOptString = jSONObject.optString("errorMsg");
                    int i11 = 1;
                    if (iOptInt != 1) {
                        i11 = 0;
                    }
                    result.setStatus(i11);
                    result.setMessage(strOptString);
                    return result;
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.persistence.a$b */
    public class b implements InterfaceC39534f<ResponseBody> {

        /* renamed from: a */
        public final /* synthetic */ String f42018a;

        /* renamed from: b */
        public final /* synthetic */ MutableLiveData f42019b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.exam.persistence.a$b$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ C39533e0 val$response;

            public a(final C39533e0 val$response) {
                this.val$response = val$response;
            }

            @Override // java.lang.Runnable
            public void run() throws Throwable {
                NBSRunnableInstrumentation.preRunMethod(this);
                boolean zM47137f = C12205a.this.m47137f((ResponseBody) this.val$response.m160413a(), b.this.f42018a);
                Result result = new Result();
                result.setStatus(zM47137f ? 1 : 0);
                result.setData(b.this.f42018a);
                b.this.f42019b.postValue(result);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public b(final String val$destPath, final MutableLiveData val$downloadLiveData) {
            this.f42018a = val$destPath;
            this.f42019b = val$downloadLiveData;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<ResponseBody> call, Throwable t11) {
            String strM168537a = C41628a.m168537a(t11);
            Result result = new Result();
            result.setStatus(0);
            result.setMessage(strM168537a);
            this.f42019b.postValue(result);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<ResponseBody> call, C39533e0<ResponseBody> response) {
            if (response.m160417g() && response.m160413a() != null) {
                new Thread(new a(response)).start();
                return;
            }
            Result result = new Result();
            result.setStatus(0);
            result.setMessage("网络异常");
            this.f42019b.postValue(result);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0082 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x008c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m47137f(ResponseBody body, String filePath) throws Throwable {
        FileOutputStream fileOutputStream;
        InputStream inputStream = null;
        try {
            InputStream inputStreamByteStream = body.byteStream();
            try {
                File file = new File(filePath);
                if (!file.getParentFile().exists()) {
                    file.getParentFile().mkdirs();
                }
                if (!file.exists()) {
                    file.createNewFile();
                }
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i11 = inputStreamByteStream.read(bArr);
                        if (i11 != -1) {
                            fileOutputStream2.write(bArr, 0, i11);
                        } else {
                            try {
                                break;
                            } catch (IOException e11) {
                                e11.printStackTrace();
                            }
                        }
                    }
                    inputStreamByteStream.close();
                    try {
                        fileOutputStream2.close();
                        return true;
                    } catch (IOException e12) {
                        e12.printStackTrace();
                        return true;
                    }
                } catch (Exception e13) {
                    inputStream = inputStreamByteStream;
                    fileOutputStream = fileOutputStream2;
                    e = e13;
                    try {
                        e.printStackTrace();
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException e14) {
                                e14.printStackTrace();
                            }
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e15) {
                                e15.printStackTrace();
                            }
                        }
                        return false;
                    } catch (Throwable th2) {
                        th = th2;
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException e16) {
                                e16.printStackTrace();
                            }
                        }
                        if (fileOutputStream != null) {
                            throw th;
                        }
                        try {
                            fileOutputStream.close();
                            throw th;
                        } catch (IOException e17) {
                            e17.printStackTrace();
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    inputStream = inputStreamByteStream;
                    fileOutputStream = fileOutputStream2;
                    th = th3;
                    if (inputStream != null) {
                    }
                    if (fileOutputStream != null) {
                    }
                }
            } catch (Exception e18) {
                e = e18;
                inputStream = inputStreamByteStream;
                fileOutputStream = null;
            } catch (Throwable th4) {
                th = th4;
                inputStream = inputStreamByteStream;
                fileOutputStream = null;
            }
        } catch (Exception e19) {
            e = e19;
            fileOutputStream = null;
        } catch (Throwable th5) {
            th = th5;
            fileOutputStream = null;
        }
    }

    /* renamed from: d */
    public static C12205a m47133d() {
        if (f42016b == null) {
            synchronized (C12205a.class) {
                try {
                    if (f42016b == null) {
                        f42016b = new C12205a();
                    }
                } finally {
                }
            }
        }
        return f42016b;
    }

    /* renamed from: b */
    public LiveData<Result<String>> m47134b(String url, String destPath) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        ((InterfaceC33358c) C32535s.m132430b().m135168c("https://passport2-api.chaoxing.com/").m160426g(InterfaceC33358c.class)).m135193c(url).mo160392i(new b(destPath, mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: c */
    public LiveData<C32518b<DataModel<FaceData>>> m47135c(String uid) throws NoSuchAlgorithmException {
        return ((InterfaceC33358c) C32535s.m132434f("https://passport2-api.chaoxing.com/").m160426g(InterfaceC33358c.class)).m135191a(C33964j.m137169c(uid + "uWwjeEKsri"));
    }

    /* renamed from: g */
    public LiveData<C32518b<Result>> m47138g(String objectId) {
        return ((InterfaceC33358c) new C33346i().m135176k(new a()).m135169d(C32535s.a.f125886a, "https://passport2-api.chaoxing.com/").m160426g(InterfaceC33358c.class)).m135192b(objectId);
    }

    /* renamed from: e */
    public String m47136e(String parentDir, String faceId) throws NoSuchAlgorithmException {
        String strM137169c = C33964j.m137169c(faceId);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(parentDir);
        String str = File.separator;
        sb2.append(str);
        sb2.append("faceCollect");
        sb2.append(str);
        sb2.append(strM137169c);
        return sb2.toString();
    }
}
