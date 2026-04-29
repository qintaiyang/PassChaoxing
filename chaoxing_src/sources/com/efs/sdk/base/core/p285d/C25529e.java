package com.efs.sdk.base.core.p285d;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.efs.sdk.base.core.model.LogDto;
import com.efs.sdk.base.core.p281b.InterfaceC25495d;
import com.efs.sdk.base.core.p285d.C25530f;
import com.efs.sdk.base.core.util.FileUtil;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.p286a.C25539d;
import com.efs.sdk.base.core.util.secure.EncodeUtil;
import com.efs.sdk.base.http.HttpResponse;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.base.core.d.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25529e implements InterfaceC25495d {
    /* renamed from: a */
    private static void m104342a(HttpResponse httpResponse) {
        if (httpResponse == null || TextUtils.isEmpty(httpResponse.data)) {
            return;
        }
        for (String str : httpResponse.data.split("`")) {
            String[] strArrSplit = str.split("=");
            if (strArrSplit.length >= 2) {
                if (strArrSplit[0].equalsIgnoreCase("retcode")) {
                    httpResponse.setBizCode(strArrSplit[1]);
                } else {
                    ((Map) httpResponse.extra).put(strArrSplit[0], strArrSplit[1]);
                }
            }
        }
    }

    @Override // com.efs.sdk.base.core.p281b.InterfaceC25495d
    @NonNull
    /* renamed from: a */
    public final HttpResponse mo104258a(LogDto logDto, boolean z11) {
        try {
            C25527c c25527c = C25530f.a.f97237a.f97233a;
            String strValueOf = String.valueOf(System.currentTimeMillis());
            String strMd5 = EncodeUtil.md5(c25527c.f97226b + c25527c.f97227c + strValueOf + "AppChk#2014");
            StringBuilder sb2 = new StringBuilder();
            String str = c25527c.f97225a;
            if (str.startsWith("http")) {
                sb2.append(str);
                sb2.append("?chk=");
            } else {
                sb2.append(str);
                sb2.append("?chk=");
            }
            sb2.append(strMd5.substring(strMd5.length() - 8));
            sb2.append("&vno=");
            sb2.append(strValueOf);
            sb2.append("&uuid=");
            sb2.append(c25527c.f97227c);
            sb2.append("&app=");
            sb2.append(c25527c.f97226b);
            sb2.append("&zip=gzip");
            String string = sb2.toString();
            int length = 0;
            byte[] data = new byte[0];
            if (logDto.getLogBodyType() == 0) {
                data = logDto.getData();
                length = data.length;
            } else if (1 == logDto.getLogBodyType()) {
                data = FileUtil.read(logDto.getFile().getPath());
                length = data.length;
            }
            HashMap map = new HashMap();
            map.put("Content-Type", "application/x-www-form-urlencoded");
            map.put("Content-Length", String.valueOf(length));
            C25539d c25539dM104393a = new C25539d(string).m104393a(map);
            c25539dM104393a.f97276a.f97270c = data;
            HttpResponse httpResponseM104389b = c25539dM104393a.m104390a().m104389b();
            m104342a(httpResponseM104389b);
            if (httpResponseM104389b.succ) {
                Log.m104359i("efs.base", "wa upload succ, " + httpResponseM104389b.toString());
                FileUtil.delete(logDto.getFile());
                return httpResponseM104389b;
            }
            Log.m104359i("efs.base", "wa upload fail, resp is " + httpResponseM104389b.toString());
            return httpResponseM104389b;
        } catch (Throwable th2) {
            HttpResponse httpResponse = 0 == 0 ? new HttpResponse() : null;
            Log.m104356e("efs.wa.send", "get file size error", th2);
            return httpResponse;
        }
    }
}
