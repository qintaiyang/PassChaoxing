package com.umeng.socialize.weixin.net;

import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.socialize.utils.SLog;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import l70.AbstractC37394d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class WXAuthUtils {
    public static String convertStreamToString(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            try {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        sb2.append(line);
                        sb2.append(AbstractC37394d.f137973M);
                    }
                } catch (IOException e11) {
                    SLog.error(e11);
                }
                try {
                    break;
                } catch (IOException e12) {
                }
            } finally {
                try {
                    inputStream.close();
                } catch (IOException e122) {
                    SLog.error(e122);
                }
            }
        }
        return sb2.toString();
    }

    public static String request(String str) {
        try {
            URLConnection uRLConnectionOpenConnection = NBSInstrumentation.openConnection(new URL(str).openConnection());
            if (uRLConnectionOpenConnection != null) {
                uRLConnectionOpenConnection.connect();
                InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
                if (inputStream != null) {
                    return convertStreamToString(inputStream);
                }
            }
            return "";
        } catch (Exception e11) {
            SLog.error(e11);
            return "";
        }
    }
}
