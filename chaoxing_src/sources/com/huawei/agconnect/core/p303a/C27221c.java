package com.huawei.agconnect.core.p303a;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import com.huawei.agconnect.core.Service;
import com.huawei.agconnect.core.ServiceDiscovery;
import com.huawei.agconnect.core.ServiceRegistrar;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: com.huawei.agconnect.core.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27221c {

    /* renamed from: a */
    private final Context f102456a;

    /* renamed from: a */
    private <T extends ServiceRegistrar> T m109367a(String str) throws ClassNotFoundException {
        StringBuilder sb2;
        String string;
        try {
            Class<?> cls = Class.forName(str);
            if (ServiceRegistrar.class.isAssignableFrom(cls)) {
                return (T) Class.forName(str).newInstance();
            }
            Log.e("AGC_Registrar", cls + " must extends from ServiceRegistrar.");
            return null;
        } catch (ClassNotFoundException e11) {
            string = "Can not found service class, " + e11.getMessage();
            Log.e("AGC_Registrar", string);
            return null;
        } catch (IllegalAccessException e12) {
            e = e12;
            sb2 = new StringBuilder();
            sb2.append("instantiate service class exception ");
            sb2.append(e.getLocalizedMessage());
            string = sb2.toString();
            Log.e("AGC_Registrar", string);
            return null;
        } catch (InstantiationException e13) {
            e = e13;
            sb2 = new StringBuilder();
            sb2.append("instantiate service class exception ");
            sb2.append(e.getLocalizedMessage());
            string = sb2.toString();
            Log.e("AGC_Registrar", string);
            return null;
        }
    }

    /* renamed from: com.huawei.agconnect.core.a.c$a */
    public static class a implements Serializable, Comparator<Map.Entry<String, Integer>> {
        private a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Map.Entry<String, Integer> entry, Map.Entry<String, Integer> entry2) {
            return entry.getValue().intValue() - entry2.getValue().intValue();
        }
    }

    /* renamed from: b */
    private List<String> m109368b() throws PackageManager.NameNotFoundException {
        StringBuilder sb2;
        ArrayList arrayList = new ArrayList();
        Bundle bundleM109369c = m109369c();
        if (bundleM109369c != null) {
            HashMap map = new HashMap(10);
            for (String message : bundleM109369c.keySet()) {
                if ("com.huawei.agconnect.core.ServiceRegistrar".equals(bundleM109369c.getString(message))) {
                    String[] strArrSplit = message.split(Constants.COLON_SEPARATOR);
                    if (strArrSplit.length == 2) {
                        try {
                            map.put(strArrSplit[0], Integer.valueOf(strArrSplit[1]));
                        } catch (NumberFormatException e11) {
                            sb2 = new StringBuilder();
                            sb2.append("registrar configuration format error:");
                            message = e11.getMessage();
                        }
                    } else if (strArrSplit.length == 1) {
                        map.put(strArrSplit[0], 1000);
                    } else {
                        sb2 = new StringBuilder();
                        sb2.append("registrar configuration error, ");
                        sb2.append(message);
                        Log.e("AGC_Registrar", sb2.toString());
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList(map.entrySet());
            Collections.sort(arrayList2, new a());
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(((Map.Entry) it.next()).getKey());
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    private Bundle m109369c() throws PackageManager.NameNotFoundException {
        ServiceInfo serviceInfo;
        PackageManager packageManager = this.f102456a.getPackageManager();
        if (packageManager == null) {
            return null;
        }
        try {
            serviceInfo = packageManager.getServiceInfo(new ComponentName(this.f102456a, (Class<?>) ServiceDiscovery.class), 128);
        } catch (PackageManager.NameNotFoundException e11) {
            Log.e("AGC_Registrar", "get ServiceDiscovery exception." + e11.getLocalizedMessage());
        }
        if (serviceInfo != null) {
            return serviceInfo.metaData;
        }
        Log.e("AGC_Registrar", "Can not found ServiceDiscovery service.");
        return null;
    }

    /* renamed from: a */
    public List<Service> m109370a() throws PackageManager.NameNotFoundException, ClassNotFoundException {
        Log.i("AGC_Registrar", "getServices");
        List<String> listM109368b = m109368b();
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = listM109368b.iterator();
        while (it.hasNext()) {
            ServiceRegistrar serviceRegistrarM109367a = m109367a(it.next());
            if (serviceRegistrarM109367a != null) {
                serviceRegistrarM109367a.initialize(this.f102456a);
                List<Service> services = serviceRegistrarM109367a.getServices(this.f102456a);
                if (services != null) {
                    arrayList.addAll(services);
                }
            }
        }
        Log.i("AGC_Registrar", "services:" + arrayList.size());
        return arrayList;
    }

    public C27221c(Context context) {
        this.f102456a = context;
    }
}
