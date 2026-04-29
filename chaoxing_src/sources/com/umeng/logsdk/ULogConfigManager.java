package com.umeng.logsdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.observer.IConfigCallback;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ULogConfigManager {

    /* renamed from: b */
    private Context f119564b;

    /* renamed from: c */
    private EfsReporter f119565c;

    /* renamed from: a */
    private final String f119563a = "ULogConfigManager";

    /* renamed from: d */
    private Vector<C30989b> f119566d = new Vector<>();

    public List<C30989b> getTaskList() {
        return this.f119566d;
    }

    public void reMoveTaskFroSP(String str) {
        String[] strArrSplit;
        try {
            Log.m104359i("ULogConfigManager", "[log remove] remove sp. delete task id is ".concat(String.valueOf(str)));
            if (TextUtils.isEmpty(str)) {
                return;
            }
            SharedPreferences sharedPreferences = this.f119564b.getSharedPreferences("efs_ulog", 0);
            if (sharedPreferences == null || sharedPreferences.edit() == null) {
                return;
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            String string = sharedPreferences.getString(C30988a.f119591d, "");
            String string2 = sharedPreferences.getString(C30988a.f119590c, "");
            String string3 = sharedPreferences.getString(C30988a.f119592e, "");
            if (!string2.equals(ULogManager.getUserID()) || !string.equals(ULogManager.getDeviceID()) || TextUtils.isEmpty(string3) || (strArrSplit = string3.split("_")) == null) {
                return;
            }
            for (int i11 = 0; i11 < strArrSplit.length; i11++) {
                String str2 = strArrSplit[i11];
                if (!TextUtils.isEmpty(str2) && str2.equals(str)) {
                    Log.m104359i("ULogConfigManager", "[log remove] taskId is ".concat(str2));
                    if (string3.equals(str2)) {
                        string3 = "";
                    } else {
                        string3 = string3.replaceFirst(i11 == strArrSplit.length - 1 ? "_".concat(str2) : str2 + "_", "");
                    }
                    Log.m104359i("ULogConfigManager", "[log remove] put id set is ".concat(String.valueOf(string3)));
                    editorEdit.putString(C30988a.f119592e, string3);
                    editorEdit.remove(str2);
                    editorEdit.commit();
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public void removeTask(C30989b c30989b) {
        Vector<C30989b> vector = this.f119566d;
        if (vector == null || !vector.contains(c30989b)) {
            return;
        }
        Log.m104359i("ULogConfigManager", "[log remove] remove mem. task id is " + c30989b.f119605a);
        this.f119566d.remove(c30989b);
    }

    public ULogConfigManager(Context context, EfsReporter efsReporter) {
        this.f119564b = context.getApplicationContext();
        this.f119565c = efsReporter;
        if (efsReporter != null) {
            Log.m104359i("ULogConfigManager", "[log register] begin.");
            this.f119565c.getAllSdkConfig(new String[]{C30988a.f119591d, C30988a.f119590c, C30988a.f119594g}, new IConfigCallback() { // from class: com.umeng.logsdk.ULogConfigManager.1
                @Override // com.efs.sdk.base.observer.IConfigCallback
                public final void onChange(Map<String, Object> map) {
                    SharedPreferences.Editor editorEdit;
                    String string;
                    String strM126607a;
                    StringBuilder sb2;
                    if (map != null) {
                        try {
                            Log.m104359i("ULogConfigManager", "[log register] call back config.");
                            SharedPreferences sharedPreferences = ULogConfigManager.this.f119564b.getSharedPreferences("efs_ulog", 0);
                            if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null) {
                                return;
                            }
                            Object obj = map.get(C30988a.f119591d);
                            String string2 = "";
                            if (obj != null) {
                                string = obj.toString();
                                editorEdit.putString(C30988a.f119591d, string);
                                Log.m104359i("ULogConfigManager", "[log register] save did is ".concat(String.valueOf(string)));
                            } else {
                                string = "";
                            }
                            Object obj2 = map.get(C30988a.f119590c);
                            if (obj2 != null) {
                                String string3 = obj2.toString();
                                Log.m104359i("ULogConfigManager", "[log register] save uid before base64 is ".concat(String.valueOf(string3)));
                                strM126607a = C30990c.m126607a(string3.getBytes());
                                editorEdit.putString(C30988a.f119590c, strM126607a);
                                Log.m104359i("ULogConfigManager", "[log register] save uid after base64 is ".concat(String.valueOf(strM126607a)));
                            } else {
                                strM126607a = "";
                            }
                            Object obj3 = map.get(C30988a.f119594g);
                            if (obj3 != null && strM126607a.equals(ULogManager.getUserID()) && string.equals(ULogManager.getDeviceID())) {
                                String string4 = obj3.toString();
                                if (!TextUtils.isEmpty(string4)) {
                                    JSONArray jSONArray = new JSONArray(string4);
                                    for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                                        JSONObject jSONObject = jSONArray.getJSONObject(i11);
                                        if (jSONObject != null) {
                                            String strOptString = jSONObject.optString(C30988a.f119595h, C30988a.f119603p);
                                            if (!TextUtils.isEmpty(strOptString)) {
                                                if (TextUtils.isEmpty(string2)) {
                                                    sb2 = new StringBuilder();
                                                    sb2.append(string2);
                                                } else {
                                                    sb2 = new StringBuilder();
                                                    sb2.append(string2);
                                                    sb2.append("_");
                                                }
                                                sb2.append(strOptString);
                                                string2 = sb2.toString();
                                                editorEdit.putString(strOptString, jSONObject.toString());
                                                Log.m104359i("ULogConfigManager", "[log register] save task id is " + strOptString + ", task is " + jSONObject.toString());
                                                C30989b c30989b = new C30989b();
                                                int iOptInt = jSONObject.optInt(C30988a.f119596i, -1);
                                                int iOptInt2 = jSONObject.optInt(C30988a.f119597j, -1);
                                                if (iOptInt == 0) {
                                                    String str = iOptInt2 == 0 ? strM126607a : iOptInt2 == 1 ? string : null;
                                                    if (!TextUtils.isEmpty(str)) {
                                                        c30989b.f119605a = strOptString;
                                                        c30989b.f119606b = iOptInt;
                                                        c30989b.f119607c = iOptInt2;
                                                        c30989b.f119608d = str;
                                                        c30989b.f119609e = jSONObject.optLong(C30988a.f119599l, 0L);
                                                        c30989b.f119610f = jSONObject.optLong(C30988a.f119600m, 0L);
                                                        Log.m104359i("ULogConfigManager", "[log register] add mem task id is ".concat(String.valueOf(strOptString)));
                                                        ULogConfigManager.this.f119566d.add(c30989b);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            if (!TextUtils.isEmpty(string2)) {
                                editorEdit.putString(C30988a.f119592e, string2);
                                Log.m104359i("ULogConfigManager", "[log register] save task id set is ".concat(String.valueOf(string2)));
                            }
                            editorEdit.commit();
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                    }
                }
            });
        }
    }
}
