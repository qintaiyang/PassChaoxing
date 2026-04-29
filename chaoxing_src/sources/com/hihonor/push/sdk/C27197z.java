package com.hihonor.push.sdk;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.hihonor.push.framework.aidl.DataBuffer;
import com.hihonor.push.framework.aidl.IMessageEntity;
import com.hihonor.push.framework.aidl.IPushInvoke;
import com.hihonor.push.framework.aidl.MessageCodec;
import com.hihonor.push.framework.aidl.entity.RequestHeader;
import com.hihonor.push.sdk.InterfaceC27142b0;
import com.hihonor.push.sdk.bean.RemoteServiceBean;
import com.hihonor.push.sdk.internal.HonorPushErrorEnum;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.hihonor.push.sdk.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27197z implements Handler.Callback {

    /* renamed from: c */
    public static final C27197z f102340c = new C27197z();

    /* renamed from: a */
    public final Handler f102341a;

    /* renamed from: b */
    public final Map<C27191w, a> f102342b = new ConcurrentHashMap(5, 0.75f, 1);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.hihonor.push.sdk.z$a */
    public class a implements InterfaceC27142b0.a {

        /* renamed from: a */
        public final Queue<AbstractC27156f1<?>> f102343a = new LinkedList();

        /* renamed from: b */
        public final Queue<AbstractC27156f1<?>> f102344b = new LinkedList();

        /* renamed from: c */
        public final InterfaceC27142b0 f102345c = new C27149d0(this);

        /* renamed from: d */
        public HonorPushErrorEnum f102346d = null;

        /* renamed from: e */
        public final C27191w f102347e;

        /* renamed from: a */
        public final synchronized void m109312a(HonorPushErrorEnum honorPushErrorEnum) {
            try {
                Log.i("HonorApiManager", "onConnectionFailed");
                C27141b.m109272a(C27197z.this.f102341a);
                Iterator<AbstractC27156f1<?>> it = this.f102343a.iterator();
                while (it.hasNext()) {
                    it.next().m109293b(honorPushErrorEnum.toApiException(), null);
                }
                this.f102343a.clear();
                this.f102346d = honorPushErrorEnum;
                m109310a();
                C27197z.this.f102342b.remove(this.f102347e);
            } catch (Throwable th2) {
                throw th2;
            }
        }

        /* renamed from: b */
        public final synchronized void m109313b() {
            try {
                Log.i("HonorApiManager", "onConnected");
                C27141b.m109272a(C27197z.this.f102341a);
                this.f102346d = null;
                Iterator<AbstractC27156f1<?>> it = this.f102343a.iterator();
                while (it.hasNext()) {
                    m109311a(it.next());
                }
                this.f102343a.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }

        public a(C27191w c27191w) {
            this.f102347e = c27191w;
        }

        /* renamed from: a */
        public final synchronized void m109311a(AbstractC27156f1<?> abstractC27156f1) {
            Type type;
            try {
                this.f102344b.add(abstractC27156f1);
                InterfaceC27142b0 interfaceC27142b0 = this.f102345c;
                b bVar = new b(abstractC27156f1);
                abstractC27156f1.getClass();
                Object objNewInstance = null;
                try {
                    Type genericSuperclass = abstractC27156f1.getClass().getGenericSuperclass();
                    Class cls = (genericSuperclass == null || (type = ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]) == null) ? null : (Class) type;
                    if (cls != null && !cls.isPrimitive()) {
                        objNewInstance = cls.newInstance();
                    }
                } catch (Exception e11) {
                    C27144c.m109282a("In newResponseInstance, instancing exception." + e11.getMessage());
                }
                BinderC27161h0 binderC27161h0 = new BinderC27161h0(objNewInstance, bVar);
                Log.i("IpcTransport", "start transport parse. " + abstractC27156f1.f102260b);
                IPushInvoke iPushInvoke = ((C27149d0) interfaceC27142b0).f102245b;
                String str = abstractC27156f1.f102260b;
                RequestHeader requestHeader = abstractC27156f1.f102263e;
                IMessageEntity iMessageEntity = abstractC27156f1.f102261c;
                Bundle bundle = new Bundle();
                Bundle bundle2 = new Bundle();
                MessageCodec.formMessageEntity(requestHeader, bundle);
                MessageCodec.formMessageEntity(iMessageEntity, bundle2);
                DataBuffer dataBuffer = new DataBuffer(str, bundle, bundle2);
                if (iPushInvoke != null) {
                    try {
                        iPushInvoke.call(dataBuffer, binderC27161h0);
                    } catch (Exception e12) {
                        e12.toString();
                    }
                }
                Log.i("IpcTransport", "end transport parse.");
            } catch (Throwable th2) {
                throw th2;
            }
        }

        /* renamed from: a */
        public void m109310a() {
            C27141b.m109272a(C27197z.this.f102341a);
            C27149d0 c27149d0 = (C27149d0) this.f102345c;
            int i11 = c27149d0.f102244a.get();
            Log.i("PushConnectionClient", "enter disconnect, connection Status: " + i11);
            if (i11 != 3) {
                if (i11 != 5) {
                    return;
                }
                c27149d0.f102244a.set(4);
            } else {
                ServiceConnectionC27155f0 serviceConnectionC27155f0 = c27149d0.f102247d;
                if (serviceConnectionC27155f0 != null) {
                    serviceConnectionC27155f0.m109292b();
                }
                c27149d0.f102244a.set(1);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.hihonor.push.sdk.z$b */
    public static class b implements InterfaceC27164i0 {

        /* renamed from: a */
        public AbstractC27156f1<?> f102349a;

        public b(AbstractC27156f1<?> abstractC27156f1) {
            this.f102349a = abstractC27156f1;
        }
    }

    /* renamed from: a */
    public <TResult> C27140a1<TResult> m109309a(AbstractC27156f1<TResult> abstractC27156f1) {
        C27174n0<TResult> c27174n0 = new C27174n0<>();
        abstractC27156f1.f102259a = c27174n0;
        Log.i("HonorApiManager", "sendRequest start");
        Handler handler = this.f102341a;
        handler.sendMessage(handler.obtainMessage(1, abstractC27156f1));
        return c27174n0.f102293a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0075, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x017e, code lost:
    
        throw r9;
     */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean handleMessage(Message message) {
        a aVar;
        int i11 = message.what;
        if (i11 != 1) {
            if (i11 != 2) {
                return false;
            }
            AbstractC27156f1 abstractC27156f1 = (AbstractC27156f1) message.obj;
            C27191w c27191w = abstractC27156f1.f102262d;
            if (c27191w != null && this.f102342b.containsKey(c27191w) && (aVar = this.f102342b.get(c27191w)) != null) {
                synchronized (aVar) {
                    try {
                        aVar.f102344b.remove(abstractC27156f1);
                        if (aVar.f102343a.peek() == null || aVar.f102344b.peek() == null) {
                            aVar.m109310a();
                            C27197z.this.f102342b.remove(aVar.f102347e);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return true;
        }
        AbstractC27156f1<?> abstractC27156f12 = (AbstractC27156f1) message.obj;
        C27191w c27191w2 = abstractC27156f12.f102262d;
        a aVar2 = this.f102342b.get(c27191w2);
        if (aVar2 == null) {
            Log.i("HonorApiManager", "connect and send request, create new connection manager.");
            aVar2 = new a(c27191w2);
            this.f102342b.put(c27191w2, aVar2);
        }
        synchronized (aVar2) {
            try {
                C27141b.m109272a(C27197z.this.f102341a);
                if (((C27149d0) aVar2.f102345c).m109289a()) {
                    aVar2.m109311a(abstractC27156f12);
                } else {
                    aVar2.f102343a.add(abstractC27156f12);
                    HonorPushErrorEnum honorPushErrorEnum = aVar2.f102346d;
                    if (honorPushErrorEnum == null || honorPushErrorEnum.getErrorCode() == 0) {
                        synchronized (aVar2) {
                            try {
                                C27141b.m109272a(C27197z.this.f102341a);
                                if (((C27149d0) aVar2.f102345c).m109289a()) {
                                    Log.i("HonorApiManager", "client is connected");
                                } else if (((C27149d0) aVar2.f102345c).f102244a.get() == 5) {
                                    Log.i("HonorApiManager", "client is isConnecting");
                                } else {
                                    C27149d0 c27149d0 = (C27149d0) aVar2.f102345c;
                                    c27149d0.getClass();
                                    Log.i("PushConnectionClient", " ==== PUSHSDK VERSION 70061303 ====");
                                    int i12 = c27149d0.f102244a.get();
                                    Log.i("PushConnectionClient", "enter connect, connection Status: " + i12);
                                    if (i12 != 3 && i12 != 5 && i12 != 4) {
                                        C27169l c27169l = C27169l.f102282e;
                                        int iM109277b = C27141b.m109277b(c27169l.m109299a());
                                        if (iM109277b == HonorPushErrorEnum.SUCCESS.getErrorCode()) {
                                            c27149d0.f102244a.set(5);
                                            RemoteServiceBean remoteServiceBeanM109267a = C27141b.m109267a(c27169l.m109299a());
                                            Log.i("PushConnectionClient", "enter bindCoreService.");
                                            ServiceConnectionC27155f0 serviceConnectionC27155f0 = new ServiceConnectionC27155f0(remoteServiceBeanM109267a);
                                            c27149d0.f102247d = serviceConnectionC27155f0;
                                            serviceConnectionC27155f0.f102256b = new C27145c0(c27149d0);
                                            if (remoteServiceBeanM109267a.checkServiceInfo()) {
                                                Intent intent = new Intent();
                                                String packageName = serviceConnectionC27155f0.f102255a.getPackageName();
                                                String packageAction = serviceConnectionC27155f0.f102255a.getPackageAction();
                                                String packageServiceName = serviceConnectionC27155f0.f102255a.getPackageServiceName();
                                                if (TextUtils.isEmpty(packageServiceName)) {
                                                    intent.setAction(packageAction);
                                                    intent.setPackage(packageName);
                                                } else {
                                                    intent.setComponent(new ComponentName(packageName, packageServiceName));
                                                }
                                                synchronized (ServiceConnectionC27155f0.f102254e) {
                                                    if (c27169l.m109299a().bindService(intent, serviceConnectionC27155f0, 1)) {
                                                        Handler handler = serviceConnectionC27155f0.f102257c;
                                                        if (handler != null) {
                                                            handler.removeMessages(1001);
                                                        } else {
                                                            serviceConnectionC27155f0.f102257c = new Handler(Looper.getMainLooper(), new C27152e0(serviceConnectionC27155f0));
                                                        }
                                                        serviceConnectionC27155f0.f102257c.sendEmptyMessageDelayed(1001, 10000L);
                                                    } else {
                                                        serviceConnectionC27155f0.f102258d = true;
                                                        serviceConnectionC27155f0.m109291a(8002001);
                                                    }
                                                }
                                            } else {
                                                Objects.toString(serviceConnectionC27155f0.f102255a);
                                                serviceConnectionC27155f0.m109291a(8002004);
                                            }
                                        } else {
                                            c27149d0.m109288a(iM109277b);
                                        }
                                    }
                                }
                            } finally {
                            }
                        }
                    } else {
                        aVar2.m109312a(aVar2.f102346d);
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return true;
    }

    public C27197z() {
        HandlerThread handlerThread = new HandlerThread("HonorApiManager");
        handlerThread.start();
        this.f102341a = new Handler(handlerThread.getLooper(), this);
    }
}
