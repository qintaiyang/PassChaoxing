package com.chaoxing.mobile.group;

import android.app.Dialog;
import android.content.Context;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.p230ui.DialogC15889j2;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import p624he.C33627c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14177i {

    /* renamed from: a */
    public Dialog f48847a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.i$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$applicationContext;
        final /* synthetic */ c val$callBack;
        final /* synthetic */ String val$url;

        public a(final String val$url, final c val$callBack, final Context val$applicationContext) {
            this.val$url = val$url;
            this.val$callBack = val$callBack;
            this.val$applicationContext = val$applicationContext;
        }

        @Override // java.lang.Runnable
        public void run() {
            String strM135959g;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                strM135959g = C33627c.m135959g(this.val$url);
            } catch (Exception e11) {
                e11.printStackTrace();
                this.val$callBack.onError("未知异常！");
            }
            if (C26117w.m106867s(strM135959g)) {
                this.val$callBack.onError("获取网络数据异常！");
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            Result result = new Result();
            result.setRawData(strM135959g);
            DataParser.parseObject(this.val$applicationContext, result, Group.class);
            if (result.getStatus() == 1) {
                Group group = (Group) result.getData();
                if (group == null) {
                    this.val$callBack.onError("解析数据异常！");
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                GroupAuth groupAuth = group.getGroupAuth();
                if (groupAuth != null && !C26117w.m106867s(groupAuth.getExamEnc())) {
                    this.val$callBack.onSuccess(groupAuth.getExamEnc());
                }
                this.val$callBack.onError("获取网络数据异常！");
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            this.val$callBack.onError(result.getMessage());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.i$b */
    public class b implements ParameterizedType {

        /* renamed from: a */
        public final /* synthetic */ Type[] f48848a;

        /* renamed from: b */
        public final /* synthetic */ Class f48849b;

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return null;
        }

        public b(final Type[] val$args, final Class val$raw) {
            this.f48848a = val$args;
            this.f48849b = val$raw;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return this.f48848a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f48849b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.i$c */
    public interface c {
        void onError(String error);

        void onStart();

        void onSuccess(String enc);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.i$d */
    public static class d {

        /* renamed from: a */
        public static final C14177i f48850a = new C14177i(null);
    }

    public /* synthetic */ C14177i(a aVar) {
        this();
    }

    public C14177i() {
    }

    /* renamed from: f */
    public static ParameterizedType m54702f(final Class raw, final Type... args) {
        return new b(args, raw);
    }

    /* renamed from: a */
    public void m54703a() {
        Dialog dialog = this.f48847a;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        this.f48847a.dismiss();
        this.f48847a = null;
    }

    /* renamed from: b */
    public final String m54704b(String url) {
        String[] strArrSplit = url.split("\\?");
        if (strArrSplit.length != 2 || C26117w.m106867s(strArrSplit[1])) {
            return null;
        }
        String[] strArrSplit2 = strArrSplit[1].split("&");
        for (int i11 = 0; i11 < strArrSplit2.length; i11++) {
            int iIndexOf = strArrSplit2[i11].indexOf("bbsid=");
            if (iIndexOf != -1) {
                return strArrSplit2[i11].substring(iIndexOf + 6);
            }
        }
        return null;
    }

    /* renamed from: c */
    public void m54705c(Context context, String urlStr, final c callBack) {
        if (context == null || C26117w.m106867s(urlStr) || callBack == null) {
            return;
        }
        String strM54704b = m54704b(urlStr);
        if (strM54704b == null || C26117w.m106867s(strM54704b)) {
            callBack.onError("参数异常!!");
            return;
        }
        callBack.onStart();
        new Thread(new a(C21883s.m86630C4(null, strM54704b, AccountManager.m97946E().m97969F().getPuid(), 256), callBack, context.getApplicationContext())).start();
    }

    /* renamed from: e */
    public void m54706e(Context context) {
        DialogC15889j2 dialogC15889j2 = new DialogC15889j2(context, C8207R.style.DialogTransparentWindowBg);
        this.f48847a = dialogC15889j2;
        dialogC15889j2.show();
    }

    /* renamed from: d */
    public static C14177i m54701d() {
        return d.f48850a;
    }
}
