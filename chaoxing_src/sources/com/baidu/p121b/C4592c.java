package com.baidu.p121b;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.p121b.p124c.p128d.C4607a;
import com.baidu.p121b.p124c.p128d.C4611e;
import com.baidu.p121b.p124c.p128d.InterfaceC4610d;
import com.baidu.p121b.p129d.C4614a;
import com.baidu.p121b.p129d.C4616c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.baidu.b.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4592c {

    /* renamed from: a */
    private InterfaceC4610d f10062a;

    /* renamed from: b */
    private List f10063b;

    /* renamed from: a */
    private static String m12460a(byte[] bArr) {
        StringBuilder sb2;
        if (bArr == null) {
            throw new IllegalArgumentException("Argument b ( byte array ) is null! ");
        }
        String string = "";
        for (byte b11 : bArr) {
            String hexString = Integer.toHexString(b11 & 255);
            if (hexString.length() == 1) {
                sb2 = new StringBuilder();
                sb2.append(string);
                string = "0";
            } else {
                sb2 = new StringBuilder();
            }
            sb2.append(string);
            sb2.append(hexString);
            string = sb2.toString();
        }
        return string.toLowerCase();
    }

    /* renamed from: a */
    public List m12465a(Context context, Intent intent, boolean z11) throws PackageManager.NameNotFoundException {
        ArrayList arrayList = new ArrayList();
        PackageManager packageManager = context.getPackageManager();
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
        if (listQueryBroadcastReceivers != null) {
            for (ResolveInfo resolveInfo : listQueryBroadcastReceivers) {
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                if (activityInfo != null && activityInfo.applicationInfo != null) {
                    try {
                        ActivityInfo activityInfo2 = resolveInfo.activityInfo;
                        Bundle bundle = packageManager.getReceiverInfo(new ComponentName(activityInfo2.packageName, activityInfo2.name), 128).metaData;
                        if (bundle != null) {
                            String string = bundle.getString("galaxy_data");
                            if (!TextUtils.isEmpty(string)) {
                                byte[] bArrM12547a = C4614a.m12547a(string.getBytes("utf-8"));
                                JSONObject jSONObject = new JSONObject(new String(bArrM12547a));
                                C4584b c4584b = new C4584b();
                                c4584b.f10003b = jSONObject.getInt("priority");
                                c4584b.f10002a = resolveInfo.activityInfo.applicationInfo;
                                if (context.getPackageName().equals(resolveInfo.activityInfo.applicationInfo.packageName)) {
                                    c4584b.f10005d = true;
                                }
                                if (z11) {
                                    String string2 = bundle.getString("galaxy_sf");
                                    if (!TextUtils.isEmpty(string2)) {
                                        PackageInfo packageInfo = packageManager.getPackageInfo(resolveInfo.activityInfo.applicationInfo.packageName, 64);
                                        JSONArray jSONArray = jSONObject.getJSONArray("sigs");
                                        int length = jSONArray.length();
                                        String[] strArr = new String[length];
                                        for (int i11 = 0; i11 < length; i11++) {
                                            strArr[i11] = jSONArray.getString(i11);
                                        }
                                        if (m12462a(strArr, m12464a(packageInfo.signatures))) {
                                            byte[] bArrM12463a = m12463a(C4614a.m12547a(string2.getBytes()), this.f10062a);
                                            byte[] bArrM12551a = C4616c.m12551a(bArrM12547a);
                                            if (bArrM12463a != null && Arrays.equals(bArrM12463a, bArrM12551a)) {
                                                c4584b.f10004c = true;
                                            }
                                        }
                                    }
                                }
                                arrayList.add(c4584b);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        Collections.sort(arrayList, new C4613d(this));
        return arrayList;
    }

    /* renamed from: b */
    public List m12467b(Context context) {
        List list = this.f10063b;
        if (list != null) {
            return list;
        }
        m12466a(context);
        List listM12465a = m12465a(context, new Intent("com.baidu.intent.action.GALAXY"), true);
        this.f10063b = listM12465a;
        return listM12465a;
    }

    public C4592c() {
        m12461a();
    }

    /* renamed from: a */
    private void m12461a() {
        this.f10062a = new C4611e(C4617e.m12552a(), C4617e.m12553b());
    }

    /* renamed from: a */
    public boolean m12466a(Context context) throws PackageManager.NameNotFoundException {
        List listM12465a = m12465a(context, new Intent("com.baidu.intent.action.GALAXY").setPackage(context.getPackageName()), true);
        if (listM12465a == null || listM12465a.size() == 0) {
            for (int i11 = 0; i11 < 3; i11++) {
                Log.w("CuidBuddyInfoManager", "galaxy lib host missing meta-data,make sure you know the right way to integrate galaxy");
            }
            return false;
        }
        boolean z11 = ((C4584b) listM12465a.get(0)).f10004c;
        if (!z11) {
            for (int i12 = 0; i12 < 3; i12++) {
                Log.w("CuidBuddyInfoManager", "galaxy config err, In the release version of the signature should be matched");
            }
        }
        return z11;
    }

    /* renamed from: a */
    private boolean m12462a(String[] strArr, String[] strArr2) {
        if (strArr == null || strArr2 == null || strArr.length != strArr2.length) {
            return false;
        }
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            hashSet.add(str);
        }
        HashSet hashSet2 = new HashSet();
        for (String str2 : strArr2) {
            hashSet2.add(str2);
        }
        return hashSet.equals(hashSet2);
    }

    /* renamed from: a */
    private static byte[] m12463a(byte[] bArr, InterfaceC4610d interfaceC4610d) throws Exception {
        C4607a c4607aM12517a = C4607a.m12517a();
        c4607aM12517a.m12518a(2, interfaceC4610d);
        return c4607aM12517a.m12519a(bArr);
    }

    /* renamed from: a */
    private String[] m12464a(Signature[] signatureArr) {
        int length = signatureArr.length;
        String[] strArr = new String[length];
        for (int i11 = 0; i11 < length; i11++) {
            strArr[i11] = m12460a(C4616c.m12551a(signatureArr[i11].toByteArray()));
        }
        return strArr;
    }
}
