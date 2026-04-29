package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C31918bw;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.bq */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31912bq extends C31914bs {
    /* renamed from: a */
    public static C31912bq m128826a(Context context, String str, int i11) {
        AbstractC31818b.m128236b("delete  messages when db size is too bigger");
        String strM128841a = C31918bw.m128838a(context).m128841a(str);
        if (TextUtils.isEmpty(strM128841a)) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("rowDataId in (select ");
        sb2.append("rowDataId from " + strM128841a);
        sb2.append(" order by createTimeStamp asc");
        sb2.append(" limit ?)");
        return new C31912bq(str, sb2.toString(), new String[]{String.valueOf(i11)}, "a job build to delete history message");
    }

    public C31912bq(String str, String str2, String[] strArr, String str3) {
        super(str, str2, strArr, str3);
    }

    /* renamed from: a */
    private void m128827a(long j11) {
        String[] strArr = ((C31918bw.d) this).f122111a;
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        strArr[0] = String.valueOf(j11);
    }

    @Override // com.xiaomi.push.C31918bw.a
    /* renamed from: a */
    public void mo128828a(Context context, Object obj) {
        if (obj instanceof Long) {
            long jLongValue = ((Long) obj).longValue();
            long jM128908a = C31923ca.m128908a(m128847a());
            long j11 = C31910bo.f122077a;
            if (jM128908a > j11) {
                long j12 = (long) ((((jM128908a - j11) * 1.2d) / j11) * jLongValue);
                m128827a(j12);
                C31909bn.m128813a(context).m128823a("begin delete " + j12 + "noUpload messages , because db size is " + jM128908a + NBSSpanMetricUnit.Byte);
                super.mo128828a(context, obj);
                return;
            }
            AbstractC31818b.m128236b("db size is suitable");
        }
    }
}
