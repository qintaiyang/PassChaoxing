package com.hihonor.push.sdk;

import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.hihonor.push.sdk.q0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CallableC27180q0 implements Callable<HonorPushDataMsg> {

    /* renamed from: a */
    public final Intent f102301a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public CallableC27180q0(Intent intent) {
        this.f102301a = intent;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0096  */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HonorPushDataMsg call() throws Exception {
        byte[] byteArrayExtra;
        String string;
        NBSRunnableInstrumentation.preRunMethod(this);
        Intent intent = this.f102301a;
        HonorPushDataMsg honorPushDataMsg = null;
        if (intent != null) {
            long longExtra = 0;
            try {
                longExtra = intent.getLongExtra("msg_id", 0L);
            } catch (Exception e11) {
                C27144c.m109283a("PassByMsgIntentParser", "parserMsgId", e11);
            }
            try {
                byteArrayExtra = this.f102301a.getByteArrayExtra("msg_content");
            } catch (Exception e12) {
                C27144c.m109283a("PassByMsgIntentParser", "parseMsgContent", e12);
                byteArrayExtra = null;
            }
            if (byteArrayExtra == null || byteArrayExtra.length == 0) {
                Log.w("DeflateUtil", "un zip data is empty");
            } else {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayExtra);
                InflaterInputStream inflaterInputStream = new InflaterInputStream(byteArrayInputStream, new Inflater());
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    try {
                        byte[] bArr = new byte[256];
                        while (true) {
                            int i11 = inflaterInputStream.read(bArr);
                            if (i11 <= 0) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i11);
                        }
                        string = byteArrayOutputStream.toString("UTF-8");
                        C27141b.m109273a(byteArrayInputStream);
                        C27141b.m109273a(inflaterInputStream);
                        C27141b.m109273a(byteArrayOutputStream);
                    } catch (Throwable th2) {
                        C27141b.m109273a(byteArrayInputStream);
                        C27141b.m109273a(inflaterInputStream);
                        C27141b.m109273a(byteArrayOutputStream);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        throw th2;
                    }
                } catch (IOException e13) {
                    C27144c.m109283a("DeflateUtil", "unZipString", e13);
                    C27141b.m109273a(byteArrayInputStream);
                    C27141b.m109273a(inflaterInputStream);
                    C27141b.m109273a(byteArrayOutputStream);
                }
                if (string != null) {
                    String strOptString = new JSONObject(string).optString("data");
                    if (!TextUtils.isEmpty(strOptString)) {
                        honorPushDataMsg = new HonorPushDataMsg();
                        honorPushDataMsg.setMsgId(longExtra);
                        honorPushDataMsg.setData(strOptString);
                    }
                }
            }
            string = null;
            if (string != null) {
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
        return honorPushDataMsg;
    }
}
