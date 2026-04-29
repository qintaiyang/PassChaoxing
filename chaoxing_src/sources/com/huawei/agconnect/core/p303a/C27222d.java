package com.huawei.agconnect.core.p303a;

import android.content.Context;
import android.util.Log;
import com.huawei.agconnect.AGConnectInstance;
import com.huawei.agconnect.core.Service;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.huawei.agconnect.core.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27222d {

    /* renamed from: a */
    private static Map<Class<?>, Service> f102457a = new HashMap();

    /* renamed from: b */
    private static Map<Class<?>, Object> f102458b = new HashMap();

    /* renamed from: c */
    private Map<Class<?>, Service> f102459c = new HashMap();

    /* renamed from: d */
    private Map<Class<?>, Object> f102460d = new HashMap();

    /* renamed from: a */
    private Object m109372a(AGConnectInstance aGConnectInstance, Service service) throws SecurityException {
        StringBuilder sb2;
        if (service.getInstance() != null) {
            return service.getInstance();
        }
        Class<?> type = service.getType();
        if (type == null) {
            return null;
        }
        try {
            Constructor constructorM109373a = m109373a(type, Context.class, AGConnectInstance.class);
            if (constructorM109373a != null) {
                return constructorM109373a.newInstance(aGConnectInstance.getContext(), aGConnectInstance);
            }
            Constructor constructorM109373a2 = m109373a(type, Context.class);
            return constructorM109373a2 != null ? constructorM109373a2.newInstance(aGConnectInstance.getContext()) : type.newInstance();
        } catch (IllegalAccessException e11) {
            e = e11;
            sb2 = new StringBuilder();
            sb2.append("Instantiate service exception ");
            sb2.append(e.getLocalizedMessage());
            Log.e("AGC_ServiceRepository", sb2.toString());
            return null;
        } catch (InstantiationException e12) {
            e = e12;
            sb2 = new StringBuilder();
            sb2.append("Instantiate service exception ");
            sb2.append(e.getLocalizedMessage());
            Log.e("AGC_ServiceRepository", sb2.toString());
            return null;
        } catch (InvocationTargetException e13) {
            e = e13;
            sb2 = new StringBuilder();
            sb2.append("Instantiate service exception ");
            sb2.append(e.getLocalizedMessage());
            Log.e("AGC_ServiceRepository", sb2.toString());
            return null;
        }
    }

    /* renamed from: a */
    public <T> T m109375a(AGConnectInstance aGConnectInstance, Class<?> cls) {
        T t11;
        Service service = this.f102459c.get(cls);
        if (service == null && (service = f102457a.get(cls)) != null) {
            return (T) f102458b.get(cls);
        }
        if (service == null) {
            return null;
        }
        if (service.isSingleton() && (t11 = (T) this.f102460d.get(cls)) != null) {
            return t11;
        }
        T t12 = (T) m109372a(aGConnectInstance, service);
        if (t12 != null && service.isSingleton()) {
            this.f102460d.put(cls, t12);
        }
        return t12;
    }

    public C27222d(List<Service> list, Context context) {
        m109376a(list, context);
    }

    /* renamed from: a */
    private static Constructor m109373a(Class cls, Class... clsArr) throws SecurityException {
        boolean z11 = false;
        for (Constructor<?> constructor : cls.getDeclaredConstructors()) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            if (parameterTypes.length == clsArr.length) {
                for (int i11 = 0; i11 < clsArr.length; i11++) {
                    z11 = parameterTypes[i11] == clsArr[i11];
                }
                if (z11) {
                    return constructor;
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    private void m109374a(String str, Exception exc) {
        Log.e("AGC_ServiceRepository", "Instantiate shared service " + str + exc.getLocalizedMessage());
        StringBuilder sb2 = new StringBuilder();
        sb2.append("cause message:");
        sb2.append(exc.getCause() != null ? exc.getCause().getMessage() : "");
        Log.e("AGC_ServiceRepository", sb2.toString());
    }

    /* renamed from: a */
    public void m109376a(List<Service> list, Context context) {
        Map<Class<?>, Service> map;
        String str;
        Log.d("AGC_ServiceRepository", "addService start");
        if (list == null) {
            return;
        }
        for (Service service : list) {
            if (service.isSharedInstance()) {
                if (!f102457a.containsKey(service.getInterface())) {
                    map = f102457a;
                }
                if (!service.isAutoCreated() && service.getType() != null && !f102458b.containsKey(service.getInterface())) {
                    try {
                        Constructor constructorM109373a = m109373a(service.getType(), Context.class);
                        f102458b.put(service.getInterface(), constructorM109373a != null ? constructorM109373a.newInstance(context) : service.getType().newInstance());
                    } catch (IllegalAccessException e11) {
                        e = e11;
                        str = "AccessException";
                        m109374a(str, e);
                    } catch (InstantiationException e12) {
                        e = e12;
                        str = "InstantiationException";
                        m109374a(str, e);
                    } catch (InvocationTargetException e13) {
                        e = e13;
                        str = "TargetException";
                        m109374a(str, e);
                    }
                }
            } else {
                map = this.f102459c;
            }
            map.put(service.getInterface(), service);
            if (!service.isAutoCreated()) {
            }
        }
        Log.d("AGC_ServiceRepository", "addService end");
    }
}
