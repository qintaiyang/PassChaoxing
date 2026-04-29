package cn.fly.verify.datatype;

import android.text.TextUtils;
import cn.fly.verify.C3040a;
import cn.fly.verify.C3118v;
import cn.fly.verify.EnumC3072m;
import cn.fly.verify.util.C3107l;
import java.util.HashMap;
import org.json.JSONObject;
import p284n2.C6276i;

/* renamed from: cn.fly.verify.datatype.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3057a extends C3040a {

    /* renamed from: a */
    private int f4812a;

    /* renamed from: b */
    private a f4813b;

    /* renamed from: cn.fly.verify.datatype.a$a */
    public class a extends C3059c {

        /* renamed from: b */
        private String f4815b;

        /* renamed from: c */
        private boolean f4816c;

        /* renamed from: d */
        private int f4817d;

        /* renamed from: e */
        private String f4818e;

        private a() {
        }
    }

    private C3057a() {
        this.f4812a = -1;
    }

    public C3057a(int i9, JSONObject jSONObject) {
        a aVar;
        String str;
        this.f4812a = i9;
        a aVar2 = new a();
        this.f4813b = aVar2;
        if (jSONObject != null) {
            aVar2.f4815b = jSONObject.optString("resultCode");
            this.f4813b.f4816c = jSONObject.optBoolean("resultDesc");
            this.f4813b.f4817d = jSONObject.optInt("SDKRequestCode");
            String strOptString = jSONObject.optString("operatorType");
            if (!TextUtils.isEmpty(strOptString)) {
                try {
                    if (strOptString.equals(C3107l.m5790a("fly_verify_op_cm", "移动"))) {
                        aVar = this.f4813b;
                        str = "CMCC";
                    } else if (strOptString.equals(C3107l.m5790a("fly_verify_op_cu", "联通"))) {
                        aVar = this.f4813b;
                        str = "CUCC";
                    } else if (strOptString.equals(C3107l.m5790a("fly_verify_op_ct", "电信"))) {
                        aVar = this.f4813b;
                        str = "CTCC";
                    }
                    aVar.f4818e = str;
                } catch (Throwable th) {
                    C3118v.m5857a(th);
                }
            }
        }
        super.m5074a("103000".equals(this.f4813b.f4815b));
        HashMap map = new HashMap();
        map.put(C6276i.f19320c, Integer.valueOf(i9));
        map.put("jsonObject", jSONObject);
        super.m5076b(new JSONObject(map).toString());
        super.m5072a(System.currentTimeMillis() + 3600000);
    }

    /* renamed from: i */
    public int m5483i() {
        int iM5629a = EnumC3072m.INNER_OTHER_EXCEPTION_ERR.m5629a();
        a aVar = this.f4813b;
        if (aVar == null) {
            return iM5629a;
        }
        try {
            return Integer.parseInt(aVar.f4815b);
        } catch (Throwable unused) {
            return EnumC3072m.INNER_OTHER_EXCEPTION_ERR.m5629a();
        }
    }

    /* renamed from: j */
    public String m5484j() {
        a aVar = this.f4813b;
        if (aVar != null) {
            return aVar.f4818e;
        }
        return null;
    }
}
