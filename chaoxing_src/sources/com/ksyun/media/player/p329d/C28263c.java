package com.ksyun.media.player.p329d;

import android.content.Context;
import android.os.Handler;
import com.ksy.statlibrary.log.LogClient;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.ksyun.media.player.d.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28263c {

    /* renamed from: a */
    private static C28263c f106553a;

    /* renamed from: c */
    private Context f106555c;

    /* renamed from: e */
    private String f106557e;

    /* renamed from: b */
    private ExecutorService f106554b = Executors.newFixedThreadPool(2);

    /* renamed from: d */
    private boolean f106556d = false;

    /* renamed from: a */
    public static C28263c m113633a() {
        C28263c c28263c;
        synchronized (C28263c.class) {
            try {
                if (f106553a == null) {
                    f106553a = new C28263c();
                }
                c28263c = f106553a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c28263c;
    }

    /* renamed from: b */
    private String m113634b(String str) {
        if (str == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        String[] strArrSplit = str.split("\\.");
        stringBuffer.append("ksyplayer_android_");
        for (String str2 : strArrSplit) {
            stringBuffer.append(str2);
        }
        return stringBuffer.toString();
    }

    private C28263c() {
    }

    /* renamed from: a */
    public void m113635a(Context context, Handler handler, String str) {
        if (this.f106556d) {
            LogClient.getInstance().start();
            return;
        }
        this.f106555c = context;
        this.f106557e = m113634b(str);
        this.f106554b.execute(new RunnableC28261a(handler, this.f106555c));
        this.f106556d = true;
    }

    /* renamed from: a */
    public void m113636a(Handler handler) {
        ExecutorService executorService = this.f106554b;
        if (executorService != null) {
            executorService.execute(new RunnableC28262b(handler));
        }
    }

    /* renamed from: a */
    public void m113637a(String str) {
        if (str == null) {
            return;
        }
        try {
            LogClient.getInstance().put(str, this.f106557e);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m113638a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            LogClient.getInstance().put(jSONObject.toString(), this.f106557e);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m113639a(JSONObject jSONObject, boolean z11) {
        if (jSONObject == null) {
            return;
        }
        try {
            LogClient.getInstance().put(jSONObject.toString(), this.f106557e, z11);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
