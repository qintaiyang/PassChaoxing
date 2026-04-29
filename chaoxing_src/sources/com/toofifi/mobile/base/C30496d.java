package com.toofifi.mobile.base;

import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
import com.alibaba.android.arouter.utils.C3734b;
import com.toofifi.mobile.utils.C30685a;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.base.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30496d {

    /* renamed from: c */
    public static final String f116079c = "HandlerManager";

    /* renamed from: a */
    public SparseArray<Handler> f116080a;

    /* renamed from: b */
    public HashMap<String, Integer> f116081b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.base.d$b */
    public interface b {

        /* renamed from: a */
        public static final C30496d f116082a = new C30496d();
    }

    public C30496d() {
        this.f116080a = new SparseArray<>();
        this.f116081b = new HashMap<>();
    }

    /* renamed from: f */
    public void m123645f(int i11) {
        for (int i12 = 0; i12 < this.f116080a.size(); i12++) {
            Handler handlerValueAt = this.f116080a.valueAt(i12);
            if (handlerValueAt != null) {
                handlerValueAt.removeMessages(i11);
            }
        }
    }

    /* renamed from: j */
    public void m123649j(int i11, long j11) {
        for (int i12 = 0; i12 < this.f116080a.size(); i12++) {
            Handler handlerValueAt = this.f116080a.valueAt(i12);
            if (handlerValueAt != null) {
                handlerValueAt.sendEmptyMessageDelayed(i11, j11);
            }
        }
    }

    /* renamed from: d */
    public static C30496d m123640d() {
        return b.f116082a;
    }

    /* renamed from: a */
    public void m123641a(int i11, Handler handler) throws IOException {
        this.f116080a.put(i11, handler);
        C30685a.m124434d("Holder=" + m123643c(i11));
    }

    /* renamed from: b */
    public int m123642b(int i11) throws IOException {
        int iHashCode;
        String className = new Throwable().getStackTrace()[i11].getClassName();
        int i12 = 0;
        try {
            iHashCode = Class.forName(className).hashCode();
        } catch (ClassNotFoundException e11) {
            e = e11;
        }
        try {
            int iLastIndexOf = className.lastIndexOf(C3734b.f7400h);
            String strSubstring = className.substring(iLastIndexOf < 0 ? 0 : iLastIndexOf + 1);
            this.f116081b.put(strSubstring, Integer.valueOf(iHashCode));
            C30685a.m124436f("className=%s,hashCode=%s", strSubstring, Integer.valueOf(iHashCode));
            return iHashCode;
        } catch (ClassNotFoundException e12) {
            e = e12;
            i12 = iHashCode;
            e.printStackTrace();
            return i12;
        }
    }

    /* renamed from: c */
    public String m123643c(int i11) {
        for (Map.Entry<String, Integer> entry : this.f116081b.entrySet()) {
            if (i11 == entry.getValue().intValue()) {
                return entry.getKey();
            }
        }
        return i11 + "";
    }

    /* renamed from: g */
    public void m123646g(int i11) {
        m123649j(i11, 0L);
    }

    /* renamed from: h */
    public void m123647h(int i11, int i12) {
        m123648i(i11, i12, 0L);
    }

    /* renamed from: i */
    public void m123648i(int i11, int i12, long j11) {
        if (this.f116080a.indexOfKey(i11) >= 0) {
            Log.d(f116079c, "sendEmptyMessageDelayed : clsHashCode = " + i11 + ", what = " + i12);
            Handler handler = this.f116080a.get(i11);
            if (handler != null) {
                handler.sendEmptyMessageDelayed(i12, j11);
            }
        }
    }

    /* renamed from: l */
    public void m123651l(int i11, Message message) {
        m123654o(i11, message, 0L);
    }

    /* renamed from: n */
    public void m123653n(Message message) {
        m123655p(message, 0L);
    }

    /* renamed from: o */
    public void m123654o(int i11, Message message, long j11) {
        if (this.f116080a.indexOfKey(i11) >= 0) {
            Log.d(f116079c, "sendMessageDelayed : clsHashCode = " + i11 + ", message.what = " + message.what);
            Handler handler = this.f116080a.get(i11);
            if (handler != null) {
                handler.sendMessageDelayed(message, j11);
            }
        }
    }

    /* renamed from: p */
    public void m123655p(Message message, long j11) {
        Log.d(f116079c, "sendMessageDelayed : message.what = " + message.what);
        for (int i11 = 0; i11 < this.f116080a.size(); i11++) {
            Handler handlerValueAt = this.f116080a.valueAt(i11);
            if (handlerValueAt != null) {
                handlerValueAt.sendMessageDelayed(Message.obtain(message), j11);
            }
        }
    }

    /* renamed from: e */
    public void m123644e(Handler handler) throws IOException {
        C30685a.m124432b();
        int iIndexOfValue = this.f116080a.indexOfValue(handler);
        if (iIndexOfValue >= 0) {
            this.f116080a.removeAt(iIndexOfValue);
        }
    }

    /* renamed from: k */
    public void m123650k(int i11, int i12, Object obj) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i12;
        messageObtain.obj = obj;
        m123651l(i11, messageObtain);
    }

    /* renamed from: m */
    public void m123652m(int i11, Object obj) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i11;
        messageObtain.obj = obj;
        m123653n(messageObtain);
    }
}
