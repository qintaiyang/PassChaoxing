package cn.fly.verify.datatype;

import android.text.TextUtils;
import cn.fly.verify.C3556a;
import cn.fly.verify.C3634v;
import cn.fly.verify.EnumC3588m;
import cn.fly.verify.util.C3623l;
import com.taobao.agoo.p442a.p443a.AbstractC30272b;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: cn.fly.verify.datatype.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3573a extends C3556a {

    /* renamed from: a */
    private int f6519a;

    /* renamed from: b */
    private a f6520b;

    /* renamed from: cn.fly.verify.datatype.a$a */
    public class a extends C3575c {

        /* renamed from: b */
        private String f6522b;

        /* renamed from: c */
        private boolean f6523c;

        /* renamed from: d */
        private int f6524d;

        /* renamed from: e */
        private String f6525e;

        private a() {
        }
    }

    private C3573a() {
        this.f6519a = -1;
    }

    public C3573a(int i11, JSONObject jSONObject) {
        a aVar;
        String str;
        this.f6519a = i11;
        a aVar2 = new a();
        this.f6520b = aVar2;
        if (jSONObject != null) {
            aVar2.f6522b = jSONObject.optString(AbstractC30272b.JSON_ERRORCODE);
            this.f6520b.f6523c = jSONObject.optBoolean("resultDesc");
            this.f6520b.f6524d = jSONObject.optInt("SDKRequestCode");
            String strOptString = jSONObject.optString("operatorType");
            if (!TextUtils.isEmpty(strOptString)) {
                try {
                    if (strOptString.equals(C3623l.m9081a("fly_verify_op_cm", "移动"))) {
                        aVar = this.f6520b;
                        str = "CMCC";
                    } else if (strOptString.equals(C3623l.m9081a("fly_verify_op_cu", "联通"))) {
                        aVar = this.f6520b;
                        str = "CUCC";
                    } else if (strOptString.equals(C3623l.m9081a("fly_verify_op_ct", "电信"))) {
                        aVar = this.f6520b;
                        str = "CTCC";
                    }
                    aVar.f6525e = str;
                } catch (Throwable th2) {
                    C3634v.m9148a(th2);
                }
            }
        }
        super.m8365a("103000".equals(this.f6520b.f6522b));
        HashMap map = new HashMap();
        map.put("result", Integer.valueOf(i11));
        map.put("jsonObject", jSONObject);
        super.m8367b(new JSONObject((Map) map).toString());
        super.m8363a(System.currentTimeMillis() + 3600000);
    }

    /* renamed from: i */
    public int m8774i() {
        int iM8920a = EnumC3588m.INNER_OTHER_EXCEPTION_ERR.m8920a();
        a aVar = this.f6520b;
        if (aVar == null) {
            return iM8920a;
        }
        try {
            return Integer.parseInt(aVar.f6522b);
        } catch (Throwable unused) {
            return EnumC3588m.INNER_OTHER_EXCEPTION_ERR.m8920a();
        }
    }

    /* renamed from: j */
    public String m8775j() {
        a aVar = this.f6520b;
        if (aVar != null) {
            return aVar.f6525e;
        }
        return null;
    }
}
