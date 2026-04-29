package cn.fly.tools.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import cn.fly.tools.proguard.PublicMemberKeeper;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class UIHandler implements PublicMemberKeeper {

    /* renamed from: a */
    private static Handler f6095a;

    /* renamed from: b */
    private static void m8202b() {
        f6095a = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: cn.fly.tools.utils.UIHandler.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                UIHandler.m8203b(message);
                return false;
            }
        });
    }

    /* renamed from: cn.fly.tools.utils.UIHandler$a */
    public static final class C3515a {

        /* renamed from: a */
        public final Message f6096a;

        /* renamed from: b */
        public final Handler.Callback f6097b;

        public C3515a(Message message, Handler.Callback callback) {
            this.f6096a = message;
            this.f6097b = callback;
        }
    }

    /* renamed from: a */
    private static synchronized void m8200a() {
        if (f6095a == null) {
            m8202b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m8203b(Message message) {
        C3515a c3515a = (C3515a) message.obj;
        Message message2 = c3515a.f6096a;
        Handler.Callback callback = c3515a.f6097b;
        if (callback != null) {
            callback.handleMessage(message2);
        }
    }

    public static boolean sendEmptyMessage(int i11, Handler.Callback callback) {
        m8200a();
        return f6095a.sendMessage(m8198a(i11, callback));
    }

    public static boolean sendEmptyMessageDelayed(int i11, long j11, Handler.Callback callback) {
        m8200a();
        return f6095a.sendMessageDelayed(m8198a(i11, callback), j11);
    }

    public static boolean sendMessage(Message message, Handler.Callback callback) {
        m8200a();
        return f6095a.sendMessage(m8199a(message, callback));
    }

    public static boolean sendMessageDelayed(Message message, long j11, Handler.Callback callback) {
        m8200a();
        return f6095a.sendMessageDelayed(m8199a(message, callback), j11);
    }

    /* renamed from: a */
    private static Message m8199a(Message message, Handler.Callback callback) {
        Message message2 = new Message();
        message2.obj = new C3515a(message, callback);
        return message2;
    }

    /* renamed from: a */
    private static Message m8198a(int i11, Handler.Callback callback) {
        Message message = new Message();
        message.what = i11;
        return m8199a(message, callback);
    }
}
