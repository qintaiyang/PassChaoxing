package com.chaoxing.mobile.intelligentclassroomfeitu;

import com.chaoxing.mobile.intelligentclassroomfeitu.util.C16332b;
import com.chaoxing.study.account.AccountManager;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.d1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16246d1 {

    /* renamed from: a */
    public static final int f58147a = 10;

    /* renamed from: b */
    public static final int f58148b = 11;

    /* renamed from: c */
    public static final int f58149c = 21;

    /* renamed from: d */
    public static final int f58150d = 22;

    /* renamed from: e */
    public static final int f58151e = 16;

    /* renamed from: f */
    public static final int f58152f = 4;

    /* renamed from: g */
    public static final int f58153g = 5;

    /* renamed from: h */
    public static final int f58154h = 4;

    /* renamed from: i */
    public static final int f58155i = 13;

    /* renamed from: j */
    public static final int f58156j = 14;

    /* renamed from: k */
    public static final int f58157k = 16;

    /* renamed from: a */
    public static int m62868a(byte[] res) {
        return (res[3] << 24) | (res[0] & 255) | ((res[1] << 8) & 65280) | ((res[2] << 24) >>> 8);
    }

    /* renamed from: e */
    public static byte[] m62872e(byte[] cmd, byte[] content) {
        byte[] bArr = new byte[cmd.length + content.length];
        System.arraycopy(cmd, 0, bArr, 0, cmd.length);
        System.arraycopy(content, 0, bArr, cmd.length, content.length);
        return bArr;
    }

    /* renamed from: h */
    public static int[] m62875h(byte[] buf) {
        if (buf.length != 8) {
            throw new RuntimeException("数据长度不为8");
        }
        return new int[]{m62868a(Arrays.copyOfRange(buf, 0, 4)), m62868a(Arrays.copyOfRange(buf, 4, buf.length))};
    }

    /* renamed from: b */
    public static byte[] m62869b(int command, int contentLength) {
        byte[] bArr = new byte[8];
        byte[] bArrM62876i = m62876i(command);
        System.arraycopy(bArrM62876i, 0, bArr, 0, bArrM62876i.length);
        byte[] bArrM62876i2 = m62876i(contentLength);
        System.arraycopy(bArrM62876i2, 0, bArr, 4, bArrM62876i2.length);
        return bArr;
    }

    /* renamed from: c */
    public static byte[] m62870c(int command, String connectCode) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", connectCode);
            jSONObject.put("devicetype", 1);
            JSONArray jSONArray = new JSONArray();
            Iterator<C16332b.b> it = C16332b.m63096d().iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().m63102c());
            }
            jSONObject.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, jSONArray);
            byte[] bytes = jSONObject.toString().getBytes(StandardCharsets.UTF_8);
            return m62872e(m62869b(command, bytes.length), bytes);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: d */
    public static byte[] m62871d(int command, String rtspUrl) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("uid", AccountManager.m97946E().m97969F().getPuid());
            jSONObject.put("username", AccountManager.m97946E().m97969F().getName());
            jSONObject.put("rtsp", rtspUrl);
            JSONArray jSONArray = new JSONArray();
            Iterator<C16332b.b> it = C16332b.m63096d().iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().m63102c());
            }
            jSONObject.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, jSONArray);
            jSONObject.put("devicetype", 1);
            byte[] bytes = jSONObject.toString().getBytes(StandardCharsets.UTF_8);
            return m62872e(m62869b(command, bytes.length), bytes);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: f */
    public static byte[] m62873f(int command) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("uid", AccountManager.m97946E().m97969F().getPuid());
            byte[] bytes = jSONObject.toString().getBytes(StandardCharsets.UTF_8);
            return m62872e(m62869b(command, bytes.length), bytes);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: g */
    public static byte[] m62874g(int command) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("uid", AccountManager.m97946E().m97969F().getPuid());
            jSONObject.put("username", AccountManager.m97946E().m97969F().getName());
            byte[] bytes = jSONObject.toString().getBytes(StandardCharsets.UTF_8);
            return m62872e(m62869b(command, bytes.length), bytes);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: i */
    public static byte[] m62876i(int n11) {
        return new byte[]{(byte) (n11 & 255), (byte) ((n11 >> 8) & 255), (byte) ((n11 >> 16) & 255), (byte) ((n11 >> 24) & 255)};
    }
}
