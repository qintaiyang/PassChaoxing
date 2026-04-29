package com.baidu.p088b;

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
import com.baidu.p088b.p091c.p095d.C4081a;
import com.baidu.p088b.p091c.p095d.C4085e;
import com.baidu.p088b.p091c.p095d.InterfaceC4084d;
import com.baidu.p088b.p096d.C4088a;
import com.baidu.p088b.p096d.C4090c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.baidu.b.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4066c {

    /* renamed from: a */
    private InterfaceC4084d f8335a;

    /* renamed from: b */
    private List f8336b;

    /* renamed from: a */
    private static String m9179a(byte[] bArr) {
        StringBuilder sb;
        if (bArr == null) {
            throw new IllegalArgumentException("Argument b ( byte array ) is null! ");
        }
        String string = "";
        for (byte b2 : bArr) {
            String hexString = Integer.toHexString(b2 & 255);
            if (hexString.length() == 1) {
                sb = new StringBuilder();
                sb.append(string);
                string = "0";
            } else {
                sb = new StringBuilder();
            }
            sb.append(string);
            sb.append(hexString);
            string = sb.toString();
        }
        return string.toLowerCase();
    }

    /* renamed from: a */
    public List m9184a(Context context, Intent intent, boolean z9) throws JSONException, PackageManager.NameNotFoundException {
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
                                byte[] bArrM9266a = C4088a.m9266a(string.getBytes("utf-8"));
                                JSONObject jSONObject = new JSONObject(new String(bArrM9266a));
                                C4058b c4058b = new C4058b();
                                c4058b.f8276b = jSONObject.getInt("priority");
                                c4058b.f8275a = resolveInfo.activityInfo.applicationInfo;
                                if (context.getPackageName().equals(resolveInfo.activityInfo.applicationInfo.packageName)) {
                                    c4058b.f8278d = true;
                                }
                                if (z9) {
                                    String string2 = bundle.getString("galaxy_sf");
                                    if (!TextUtils.isEmpty(string2)) {
                                        PackageInfo packageInfo = packageManager.getPackageInfo(resolveInfo.activityInfo.applicationInfo.packageName, 64);
                                        JSONArray jSONArray = jSONObject.getJSONArray("sigs");
                                        int length = jSONArray.length();
                                        String[] strArr = new String[length];
                                        for (int i9 = 0; i9 < length; i9++) {
                                            strArr[i9] = jSONArray.getString(i9);
                                        }
                                        if (m9181a(strArr, m9183a(packageInfo.signatures))) {
                                            byte[] bArrM9182a = m9182a(C4088a.m9266a(string2.getBytes()), this.f8335a);
                                            byte[] bArrM9270a = C4090c.m9270a(bArrM9266a);
                                            if (bArrM9182a != null && Arrays.equals(bArrM9182a, bArrM9270a)) {
                                                c4058b.f8277c = true;
                                            }
                                        }
                                    }
                                }
                                arrayList.add(c4058b);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        Collections.sort(arrayList, new C4087d(this));
        return arrayList;
    }

    /* renamed from: b */
    public List m9186b(Context context) {
        List list = this.f8336b;
        if (list != null) {
            return list;
        }
        m9185a(context);
        List listM9184a = m9184a(context, new Intent("com.baidu.intent.action.GALAXY"), true);
        this.f8336b = listM9184a;
        return listM9184a;
    }

    public C4066c() {
        m9180a();
    }

    /* renamed from: a */
    private void m9180a() {
        this.f8335a = new C4085e(C4091e.m9271a(), C4091e.m9272b());
    }

    /* renamed from: a */
    public boolean m9185a(Context context) throws JSONException, PackageManager.NameNotFoundException {
        List listM9184a = m9184a(context, new Intent("com.baidu.intent.action.GALAXY").setPackage(context.getPackageName()), true);
        if (listM9184a == null || listM9184a.size() == 0) {
            for (int i9 = 0; i9 < 3; i9++) {
                Log.w("CuidBuddyInfoManager", "galaxy lib host missing meta-data,make sure you know the right way to integrate galaxy");
            }
            return false;
        }
        boolean z9 = ((C4058b) listM9184a.get(0)).f8277c;
        if (!z9) {
            for (int i10 = 0; i10 < 3; i10++) {
                Log.w("CuidBuddyInfoManager", "galaxy config err, In the release version of the signature should be matched");
            }
        }
        return z9;
    }

    /* renamed from: a */
    private boolean m9181a(String[] strArr, String[] strArr2) {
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
    private static byte[] m9182a(byte[] bArr, InterfaceC4084d interfaceC4084d) throws Exception {
        C4081a c4081aM9236a = C4081a.m9236a();
        c4081aM9236a.m9237a(2, interfaceC4084d);
        return c4081aM9236a.m9238a(bArr);
    }

    /* renamed from: a */
    private String[] m9183a(Signature[] signatureArr) {
        int length = signatureArr.length;
        String[] strArr = new String[length];
        for (int i9 = 0; i9 < length; i9++) {
            strArr[i9] = m9179a(C4090c.m9270a(signatureArr[i9].toByteArray()));
        }
        return strArr;
    }
}
