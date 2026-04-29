package com.huawei.hms.framework.network.grs.p311g;

import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.taobao.accs.common.Constants;
import com.taobao.agoo.p442a.p443a.AbstractC30272b;
import java.nio.ByteBuffer;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.apache.http.HttpHeaders;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.framework.network.grs.g.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27380d {

    /* renamed from: o */
    private static final String f103114o = "d";

    /* renamed from: a */
    private Map<String, List<String>> f103115a;

    /* renamed from: b */
    private byte[] f103116b;

    /* renamed from: c */
    private int f103117c;

    /* renamed from: d */
    private long f103118d;

    /* renamed from: e */
    private long f103119e;

    /* renamed from: f */
    private long f103120f;

    /* renamed from: g */
    private String f103121g;

    /* renamed from: h */
    private int f103122h;

    /* renamed from: i */
    private int f103123i;

    /* renamed from: j */
    private String f103124j;

    /* renamed from: k */
    private long f103125k;

    /* renamed from: l */
    private String f103126l;

    /* renamed from: m */
    private Exception f103127m;

    /* renamed from: n */
    private String f103128n;

    public C27380d(int i11, Map<String, List<String>> map, byte[] bArr, long j11) throws NumberFormatException {
        this.f103122h = 2;
        this.f103123i = 9001;
        this.f103124j = "";
        this.f103125k = 0L;
        this.f103126l = "";
        this.f103117c = i11;
        this.f103115a = map;
        this.f103116b = ByteBuffer.wrap(bArr).array();
        this.f103118d = j11;
        m110011s();
    }

    /* renamed from: a */
    public String m110012a() {
        return this.f103124j;
    }

    /* renamed from: b */
    public int m110016b() {
        return this.f103117c;
    }

    /* renamed from: c */
    public int m110019c() {
        return this.f103123i;
    }

    /* renamed from: d */
    public Exception m110020d() {
        return this.f103127m;
    }

    /* renamed from: e */
    public String m110021e() {
        return this.f103126l;
    }

    /* renamed from: f */
    public int m110022f() {
        return this.f103122h;
    }

    public C27380d(Exception exc, long j11) {
        this.f103117c = 0;
        this.f103122h = 2;
        this.f103123i = 9001;
        this.f103124j = "";
        this.f103125k = 0L;
        this.f103126l = "";
        this.f103127m = exc;
        this.f103118d = j11;
    }

    /* renamed from: b */
    private void m109999b(int i11) {
        this.f103123i = i11;
    }

    /* renamed from: c */
    private void m110001c(int i11) {
        this.f103122h = i11;
    }

    /* renamed from: d */
    private void m110005d(String str) {
    }

    /* renamed from: e */
    private void m110006e(String str) {
    }

    /* renamed from: f */
    private void m110007f(String str) {
        this.f103121g = str;
    }

    /* renamed from: p */
    private void m110008p() {
        int i11;
        if (m110029m()) {
            Logger.m109878i(f103114o, "GRSSDK get httpcode{304} not any changed.");
            m110001c(1);
            return;
        }
        if (!m110031o()) {
            Logger.m109878i(f103114o, "GRSSDK parse server body all failed.");
            m110001c(2);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(StringUtils.byte2Str(this.f103116b));
            if (jSONObject.has("isSuccess")) {
                if (jSONObject.getInt("isSuccess") == 1) {
                }
            } else if (jSONObject.has(AbstractC30272b.JSON_ERRORCODE)) {
                i11 = jSONObject.getInt(AbstractC30272b.JSON_ERRORCODE) == 0 ? 1 : 2;
            } else {
                Logger.m109875e(f103114o, "sth. wrong because server errorcode's key.");
                i11 = -1;
            }
            if (i11 != 1 && jSONObject.has("services")) {
                i11 = 0;
            }
            m110001c(i11);
            if (i11 == 1 || i11 == 0) {
                m110007f(jSONObject.has("services") ? jSONObject.getJSONObject("services").toString() : "");
                m110006e(jSONObject.has("errorList") ? jSONObject.getJSONObject("errorList").toString() : "");
            } else {
                m109999b(jSONObject.has(Constants.KEY_ERROR_CODE) ? jSONObject.getInt(Constants.KEY_ERROR_CODE) : 9001);
                m110005d(jSONObject.has("errorDesc") ? jSONObject.getString("errorDesc") : "");
            }
        } catch (JSONException e11) {
            Logger.m109884w(f103114o, "GrsResponse GrsResponse(String result) JSONException: %s", StringUtils.anonymizeMessage(e11.getMessage()));
            m110001c(2);
        }
    }

    /* renamed from: r */
    private Map<String, String> m110010r() {
        HashMap map = new HashMap(16);
        Map<String, List<String>> map2 = this.f103115a;
        if (map2 == null || map2.size() <= 0) {
            Logger.m109880v(f103114o, "parseRespHeaders {respHeaders == null} or {respHeaders.size() <= 0}");
            return map;
        }
        for (Map.Entry<String, List<String>> entry : this.f103115a.entrySet()) {
            String key = entry.getKey();
            Iterator<String> it = entry.getValue().iterator();
            while (it.hasNext()) {
                map.put(key, it.next());
            }
        }
        return map;
    }

    /* renamed from: a */
    public void m110013a(int i11) {
    }

    /* renamed from: g */
    public long m110023g() {
        return this.f103120f;
    }

    /* renamed from: h */
    public long m110024h() {
        return this.f103119e;
    }

    /* renamed from: i */
    public long m110025i() {
        return this.f103118d;
    }

    /* renamed from: j */
    public String m110026j() {
        return this.f103121g;
    }

    /* renamed from: k */
    public long m110027k() {
        return this.f103125k;
    }

    /* renamed from: l */
    public String m110028l() {
        return this.f103128n;
    }

    /* renamed from: m */
    public boolean m110029m() {
        return this.f103117c == 304;
    }

    /* renamed from: n */
    public boolean m110030n() {
        return this.f103117c == 503;
    }

    /* renamed from: o */
    public boolean m110031o() {
        return this.f103117c == 200;
    }

    /* renamed from: c */
    private void m110002c(long j11) {
        this.f103125k = j11;
    }

    /* renamed from: q */
    private void m110009q() throws NumberFormatException {
        if (m110031o() || m110030n() || m110029m()) {
            Map<String, String> mapM110010r = m110010r();
            if (mapM110010r.size() <= 0) {
                Logger.m109882w(f103114o, "parseHeader {headers.size() <= 0}");
                return;
            }
            try {
                if (m110031o() || m110029m()) {
                    m110000b(mapM110010r);
                    m109998a(mapM110010r);
                }
                if (m110030n()) {
                    m110004c(mapM110010r);
                }
            } catch (JSONException e11) {
                Logger.m109884w(f103114o, "parseHeader catch JSONException: %s", StringUtils.anonymizeMessage(e11.getMessage()));
            }
        }
    }

    /* renamed from: s */
    private void m110011s() throws NumberFormatException {
        m110009q();
        m110008p();
    }

    /* renamed from: a */
    public void m110014a(long j11) {
        this.f103120f = j11;
    }

    /* renamed from: b */
    public void m110017b(long j11) {
        this.f103119e = j11;
    }

    /* renamed from: c */
    private void m110003c(String str) {
        this.f103124j = str;
    }

    /* renamed from: a */
    public void m110015a(String str) {
        this.f103126l = str;
    }

    /* renamed from: b */
    public void m110018b(String str) {
        this.f103128n = str;
    }

    /* renamed from: a */
    private void m109998a(Map<String, String> map) {
        if (!map.containsKey(HttpHeaders.ETAG)) {
            Logger.m109878i(f103114o, "Response Heads has not Etag");
            return;
        }
        String str = map.get(HttpHeaders.ETAG);
        if (TextUtils.isEmpty(str)) {
            Logger.m109878i(f103114o, "The Response Heads Etag is Empty");
        } else {
            Logger.m109878i(f103114o, "success get Etag from server");
            m110015a(str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00c5  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m110000b(Map<String, String> map) throws NumberFormatException {
        long time;
        if (map.containsKey("Cache-Control")) {
            String str = map.get("Cache-Control");
            if (TextUtils.isEmpty(str) || !str.contains("max-age=")) {
                time = 0;
            } else {
                try {
                    time = Long.parseLong(str.substring(str.indexOf("max-age=") + 8));
                } catch (NumberFormatException e11) {
                    e = e11;
                    time = 0;
                }
                try {
                    Logger.m109881v(f103114o, "Cache-Control value{%s}", Long.valueOf(time));
                } catch (NumberFormatException e12) {
                    e = e12;
                    Logger.m109883w(f103114o, "getExpireTime addHeadersToResult NumberFormatException", e);
                    if (time > 0) {
                        time = 86400;
                    }
                    long j11 = time * 1000;
                    Logger.m109879i(f103114o, "convert expireTime{%s}", Long.valueOf(j11));
                    m110003c(String.valueOf(j11 + System.currentTimeMillis()));
                }
            }
        } else {
            if (map.containsKey(HttpHeaders.EXPIRES)) {
                String str2 = map.get(HttpHeaders.EXPIRES);
                Logger.m109881v(f103114o, "expires is{%s}", str2);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, d MMM yyyy HH:mm:ss 'GMT'", Locale.ROOT);
                String str3 = map.containsKey("Date") ? map.get("Date") : null;
                try {
                    time = (simpleDateFormat.parse(str2).getTime() - (TextUtils.isEmpty(str3) ? new Date() : simpleDateFormat.parse(str3)).getTime()) / 1000;
                } catch (ParseException e13) {
                    Logger.m109883w(f103114o, "getExpireTime ParseException.", e13);
                }
            } else {
                Logger.m109878i(f103114o, "response headers neither contains Cache-Control nor Expires.");
            }
            time = 0;
        }
        if (time > 0 || time > 2592000) {
            time = 86400;
        }
        long j112 = time * 1000;
        Logger.m109879i(f103114o, "convert expireTime{%s}", Long.valueOf(j112));
        m110003c(String.valueOf(j112 + System.currentTimeMillis()));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m110004c(Map<String, String> map) throws NumberFormatException {
        long j11;
        if (map.containsKey(HttpHeaders.RETRY_AFTER)) {
            String str = map.get(HttpHeaders.RETRY_AFTER);
            if (TextUtils.isEmpty(str)) {
                j11 = 0;
            } else {
                try {
                    j11 = Long.parseLong(str);
                } catch (NumberFormatException e11) {
                    Logger.m109883w(f103114o, "getRetryAfter addHeadersToResult NumberFormatException", e11);
                }
            }
        }
        long j12 = j11 * 1000;
        Logger.m109881v(f103114o, "convert retry-afterTime{%s}", Long.valueOf(j12));
        m110002c(j12);
    }
}
