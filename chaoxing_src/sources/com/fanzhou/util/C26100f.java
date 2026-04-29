package com.fanzhou.util;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.fanzhou.p294to.TData;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32535s;
import java.io.IOException;
import java.util.regex.Pattern;
import okhttp3.ResponseBody;
import p1063wv.InterfaceC41242c;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.util.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26100f {

    /* renamed from: a */
    public static final String f100203a = "<[\\s]*?script[^>]*?>[\\s\\S]*?<[\\s]*?\\/[\\s]*?script[\\s]*?>";

    /* renamed from: b */
    public static final String f100204b = "<[\\s]*?style[^>]*?>[\\s\\S]*?<[\\s]*?\\/[\\s]*?style[\\s]*?>";

    /* renamed from: c */
    public static final String f100205c = "<[^>]+>";

    /* renamed from: d */
    public static final String f100206d = "&[\\w]*;";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.util.f$a */
    public class a implements InterfaceC39534f<ResponseBody> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f100207a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.fanzhou.util.f$a$a, reason: collision with other inner class name */
        public class RunnableC42201a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ C39533e0 val$response;

            public RunnableC42201a(final C39533e0 val$response) {
                this.val$response = val$response;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    String strString = ((ResponseBody) this.val$response.m160413a()).string();
                    TData tData = new TData();
                    tData.setResult(1);
                    tData.setData(strString);
                    a.this.f100207a.postValue(tData);
                } catch (IOException e11) {
                    e11.printStackTrace();
                    a.this.m106622d(-1);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<ResponseBody> call, Throwable t11) {
            m106622d(-1);
        }

        public a(final MutableLiveData val$liveData) {
            this.f100207a = val$liveData;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public void m106622d(int errorCode) {
            TData tData = new TData();
            tData.setResult(errorCode);
            this.f100207a.postValue(tData);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<ResponseBody> call, C39533e0<ResponseBody> response) {
            if (response.m160417g()) {
                new Thread(new RunnableC42201a(response)).start();
            } else {
                m106622d(response.m160414b());
            }
        }
    }

    /* renamed from: b */
    public static String m106619b(String inputString) {
        try {
            return Pattern.compile(f100206d, 2).matcher(Pattern.compile(f100205c, 2).matcher(Pattern.compile(f100204b, 2).matcher(Pattern.compile(f100203a, 2).matcher(inputString).replaceAll("")).replaceAll("")).replaceAll("")).replaceAll("");
        } catch (Exception e11) {
            System.err.println("Html2Text: " + e11.getMessage());
            return "";
        }
    }

    /* renamed from: c */
    public static String m106620c(String inputString) {
        try {
            return Pattern.compile(f100205c, 2).matcher(inputString).replaceAll("");
        } catch (Exception e11) {
            System.err.println("Html2Text: " + e11.getMessage());
            return "";
        }
    }

    /* renamed from: a */
    public static LiveData<TData<String>> m106618a(String url) {
        if (TextUtils.isEmpty(url)) {
            return null;
        }
        int iIndexOf = url.indexOf("/", 9);
        String strSubstring = url.substring(0, iIndexOf + 1);
        String strSubstring2 = url.substring(iIndexOf);
        MutableLiveData mutableLiveData = new MutableLiveData();
        ((InterfaceC41242c) C32535s.m132429a().m135168c(strSubstring).m160426g(InterfaceC41242c.class)).m166797a(strSubstring2).mo160392i(new a(mutableLiveData));
        return mutableLiveData;
    }
}
