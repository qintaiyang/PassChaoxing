package com.baidu.speech.asr;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import anet.channel.util.HttpConstant;
import com.alibaba.android.arouter.utils.C3734b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.taobao.accs.common.Constants;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLDecoder;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class EventContext extends ContextWrapper {
    private static final String TAG = "EventContext";
    private static final Logger logger = Logger.getLogger(TAG);

    public static class SmartLogger {
        private static final String TAG = "baidu_speech";
        private static final Logger logger;

        public static <T> T wrap(Object obj, String[] strArr) {
            return (T) wrap(TAG, obj, strArr);
        }

        static {
            Logger logger2 = Logger.getLogger(TAG);
            logger = logger2;
            logger2.setLevel(Level.OFF);
        }

        public static <T> T wrap(String str, final Object obj, final String... strArr) throws SecurityException {
            final boolean zIsLoggable = Log.isLoggable(TAG, 3);
            if (Log.isLoggable(TAG, 3)) {
                logger.setLevel(Level.ALL);
            }
            ArrayList arrayList = new ArrayList();
            Class<?> superclass = obj.getClass();
            do {
                arrayList.addAll(Arrays.asList(superclass.getInterfaces()));
                superclass = superclass.getSuperclass();
            } while (superclass != Object.class);
            return (T) Proxy.newProxyInstance(obj.getClass().getClassLoader(), (Class[]) arrayList.toArray(new Class[0]), new InvocationHandler() { // from class: com.baidu.speech.asr.EventContext.SmartLogger.1
                @Override // java.lang.reflect.InvocationHandler
                public Object invoke(Object obj2, Method method, Object[] objArr) throws Throwable {
                    Object objInvoke = method.invoke(obj, objArr);
                    StringBuffer stringBuffer = new StringBuffer();
                    String[] strArr2 = strArr;
                    stringBuffer.append(((strArr2 == null || strArr2.length <= 0) ? obj.getClass().getName() : strArr2[0]) + "@" + Integer.toHexString(obj.hashCode()));
                    stringBuffer.append(C3734b.f7400h + method.getName() + "(");
                    if (objArr != null) {
                        for (Object obj3 : objArr) {
                            String strSubstring = obj3 + "";
                            if (!zIsLoggable) {
                                String strReplaceAll = strSubstring.replaceAll("[\r\n]]", "");
                                strSubstring = strReplaceAll.substring(0, Math.min(50, strReplaceAll.length()));
                            }
                            stringBuffer.append(strSubstring + ", ");
                        }
                    }
                    stringBuffer.append(") : " + objInvoke);
                    SmartLogger.logger.info(stringBuffer.toString());
                    return objInvoke;
                }
            });
        }

        private SmartLogger() {
        }
    }

    public long computePower(byte[] bArr, int i11) {
        int i12 = i11 / 2;
        short[] sArr = new short[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = i13 * 2;
            sArr[i13] = (short) ((bArr[i14] & 255) | (bArr[i14 + 1] << 8));
        }
        return computePower(sArr, i12);
    }

    public JSONObject loadJsonFromUri(String str) {
        return loadJsonFromUri(str, false, false);
    }

    public JSONObject loadJsonFromUriOrThrow(String str) throws JSONException, IOException {
        return loadJsonFromUriOrThrow(str, false, false);
    }

    public String loadStringFromUri(String str) throws IOException {
        return loadStringFromUri(str, false);
    }

    public Object searchItemFromJson(JSONObject jSONObject, String str) throws JSONException {
        Object objSearchItemFromJson;
        if (jSONObject == null || TextUtils.isEmpty(str)) {
            return null;
        }
        Iterator itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String str2 = (String) itKeys.next();
            if (str2.equals(str)) {
                return jSONObject.get(str);
            }
            Object obj = jSONObject.get(str2);
            if ((obj instanceof JSONObject) && (objSearchItemFromJson = searchItemFromJson((JSONObject) obj, str)) != null) {
                return objSearchItemFromJson;
            }
        }
        return null;
    }

    public static short[] byteToShortArray(byte[] bArr, int i11, int i12) {
        if (i12 == 0) {
            return new short[0];
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i12);
        byteBufferAllocate.order(ByteOrder.nativeOrder());
        byteBufferAllocate.put(bArr, i11, i12);
        byteBufferAllocate.clear();
        short[] sArr = new short[i12 / 2];
        byteBufferAllocate.asShortBuffer().get(sArr);
        return sArr;
    }

    public static long computePower(short[] sArr, int i11) {
        long j11 = 0;
        if (sArr == null) {
            return 0L;
        }
        System.currentTimeMillis();
        int iMin = Math.min(i11 / 2, 512);
        if (iMin <= 0) {
            return 0L;
        }
        for (int i12 = 0; i12 < iMin; i12++) {
            short s11 = sArr[i12 * 2];
            j11 += s11 * s11;
        }
        return (long) Math.sqrt(j11 / iMin);
    }

    public SharedPreferences getSdkSharedPreferences() {
        return super.getSharedPreferences("bds", 0);
    }

    public String httpRequest(String str, Map<String, String> map, byte[] bArr, boolean z11) throws Exception {
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2 = null;
        try {
            try {
                if (Log.isLoggable(TAG, 3) || logger.isLoggable(Level.ALL)) {
                    logger.info("cur time: " + (System.currentTimeMillis() % 1000000) + ", http req: " + str);
                }
                httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(str).openConnection());
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e11) {
            e = e11;
        }
        try {
            httpURLConnection.setConnectTimeout(8000);
            httpURLConnection.setReadTimeout(8000);
            httpURLConnection.setInstanceFollowRedirects(false);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
            if (bArr != null || z11) {
                httpURLConnection.setRequestMethod("POST");
            }
            httpURLConnection.connect();
            if (bArr != null) {
                httpURLConnection.getOutputStream().write(bArr);
            }
            String next = new Scanner(httpURLConnection.getInputStream()).useDelimiter("\\A").next();
            if (Log.isLoggable(TAG, 3) || logger.isLoggable(Level.ALL)) {
                logger.info("http res: " + next);
            }
            httpURLConnection.disconnect();
            return next;
        } catch (Exception e12) {
            e = e12;
            if (Log.isLoggable(TAG, 3) || logger.isLoggable(Level.ALL)) {
                logger.log(Level.WARNING, "", (Throwable) e);
            }
            throw e;
        } catch (Throwable th3) {
            httpURLConnection2 = httpURLConnection;
            th = th3;
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
            }
            throw th;
        }
    }

    public String join(List<String> list, String str) {
        StringBuilder sb2 = new StringBuilder();
        boolean z11 = true;
        for (String str2 : list) {
            if (z11) {
                z11 = false;
            } else {
                sb2.append(str);
            }
            sb2.append(str2);
        }
        return sb2.toString();
    }

    public byte[] loadBytesFromUri(String str) throws IOException {
        InputStream resourceAsStream = null;
        try {
            if (!str.contains(HttpConstant.SCHEME_SPLIT)) {
                str = "file://" + str;
            }
            Matcher matcher = Pattern.compile("(.*?)://(.*)").matcher(str);
            if (matcher.find()) {
                String strGroup = matcher.group(1);
                String strGroup2 = matcher.group(2);
                if (strGroup.equalsIgnoreCase("file")) {
                    resourceAsStream = new FileInputStream(strGroup2);
                } else {
                    if (strGroup.equalsIgnoreCase("asset") || strGroup.equalsIgnoreCase("assets")) {
                        strGroup2 = "/assets" + (strGroup2.startsWith("/") ? "" : "/") + strGroup2;
                    } else if (strGroup.equalsIgnoreCase(Constants.SEND_TYPE_RES)) {
                    }
                    resourceAsStream = EventContext.class.getResourceAsStream(strGroup2);
                }
            }
            if (resourceAsStream == null) {
                throw new IOException("bad data source");
            }
            byte[] bArr = new byte[1024];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                int i11 = resourceAsStream.read(bArr, 0, 1024);
                if (-1 == i11) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    resourceAsStream.close();
                    return byteArray;
                }
                byteArrayOutputStream.write(bArr, 0, i11);
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                resourceAsStream.close();
            }
            throw th2;
        }
    }

    public JSONObject loadJsonFromUri(String str, boolean z11, boolean z12) {
        try {
            return loadJsonFromUriOrThrow(str, z11, z12);
        } catch (Exception unused) {
            return null;
        }
    }

    public JSONObject loadJsonFromUriOrThrow(String str, boolean z11, boolean z12) throws JSONException, IOException {
        String strLoadStringFromUri = loadStringFromUri(str, z11);
        if (z12) {
            strLoadStringFromUri = URLDecoder.decode(strLoadStringFromUri, "UTF-8");
        }
        return new JSONObject(strLoadStringFromUri);
    }

    public String loadStringFromUri(String str, boolean z11) throws IOException {
        byte[] bArrLoadBytesFromUri = loadBytesFromUri(str);
        return z11 ? new String(Base64.decode(bArrLoadBytesFromUri, 0), "UTF-8") : new String(bArrLoadBytesFromUri, "UTF-8");
    }

    public EventContext(Context context) {
        super(context);
    }

    public <T> T loggerIt(Object obj, String... strArr) {
        return (T) SmartLogger.wrap(obj, strArr);
    }
}
