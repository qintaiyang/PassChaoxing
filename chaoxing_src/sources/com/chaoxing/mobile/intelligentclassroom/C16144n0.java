package com.chaoxing.mobile.intelligentclassroom;

import com.chaoxing.study.account.AccountManager;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Iterator;
import li.C37464a;
import org.json.JSONArray;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.intelligentclassroom.n0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16144n0 {

    /* renamed from: a */
    public static final int f57744a = 10;

    /* renamed from: b */
    public static final int f57745b = 11;

    /* renamed from: c */
    public static final int f57746c = 21;

    /* renamed from: d */
    public static final int f57747d = 22;

    /* renamed from: e */
    public static final int f57748e = 16;

    /* renamed from: f */
    public static final int f57749f = 4;

    /* renamed from: g */
    public static final int f57750g = 5;

    /* renamed from: h */
    public static final int f57751h = 4;

    /* renamed from: i */
    public static final int f57752i = 13;

    /* renamed from: j */
    public static final int f57753j = 14;

    /* renamed from: k */
    public static final int f57754k = 16;

    /* renamed from: a */
    public static int m62487a(byte[] res) {
        return (res[3] << 24) | (res[0] & 255) | ((res[1] << 8) & 65280) | ((res[2] << 24) >>> 8);
    }

    /* renamed from: e */
    public static byte[] m62491e(byte[] cmd, byte[] content) {
        byte[] bArr = new byte[cmd.length + content.length];
        System.arraycopy(cmd, 0, bArr, 0, cmd.length);
        System.arraycopy(content, 0, bArr, cmd.length, content.length);
        return bArr;
    }

    /* renamed from: h */
    public static int[] m62494h(byte[] buf) {
        if (buf.length != 8) {
            throw new RuntimeException("数据长度不为8");
        }
        return new int[]{m62487a(Arrays.copyOfRange(buf, 0, 4)), m62487a(Arrays.copyOfRange(buf, 4, buf.length))};
    }

    /* renamed from: b */
    public static byte[] m62488b(int command, int contentLength) {
        byte[] bArr = new byte[8];
        byte[] bArrM62495i = m62495i(command);
        System.arraycopy(bArrM62495i, 0, bArr, 0, bArrM62495i.length);
        byte[] bArrM62495i2 = m62495i(contentLength);
        System.arraycopy(bArrM62495i2, 0, bArr, 4, bArrM62495i2.length);
        return bArr;
    }

    /* renamed from: c */
    public static byte[] m62489c(int command, String connectCode) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", connectCode);
            jSONObject.put("devicetype", 1);
            JSONArray jSONArray = new JSONArray();
            Iterator<C37464a.b> it = C37464a.m153939d().iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().m153945c());
            }
            jSONObject.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, jSONArray);
            byte[] bytes = jSONObject.toString().getBytes(StandardCharsets.UTF_8);
            return m62491e(m62488b(command, bytes.length), bytes);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: d */
    public static byte[] m62490d(int command, String rtspUrl) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("uid", AccountManager.m97946E().m97969F().getPuid());
            jSONObject.put("username", AccountManager.m97946E().m97969F().getName());
            jSONObject.put("rtsp", rtspUrl);
            JSONArray jSONArray = new JSONArray();
            Iterator<C37464a.b> it = C37464a.m153939d().iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().m153945c());
            }
            jSONObject.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, jSONArray);
            jSONObject.put("devicetype", 1);
            byte[] bytes = jSONObject.toString().getBytes(StandardCharsets.UTF_8);
            return m62491e(m62488b(command, bytes.length), bytes);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: f */
    public static byte[] m62492f(int command) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("uid", AccountManager.m97946E().m97969F().getPuid());
            byte[] bytes = jSONObject.toString().getBytes(StandardCharsets.UTF_8);
            return m62491e(m62488b(command, bytes.length), bytes);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: g */
    public static byte[] m62493g(int command) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("uid", AccountManager.m97946E().m97969F().getPuid());
            jSONObject.put("username", AccountManager.m97946E().m97969F().getName());
            byte[] bytes = jSONObject.toString().getBytes(StandardCharsets.UTF_8);
            return m62491e(m62488b(command, bytes.length), bytes);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: i */
    public static byte[] m62495i(int n11) {
        return new byte[]{(byte) (n11 & 255), (byte) ((n11 >> 8) & 255), (byte) ((n11 >> 16) & 255), (byte) ((n11 >> 24) & 255)};
    }
}
