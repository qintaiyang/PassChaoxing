package com.heytap.mcssdk.p300e;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.heytap.mcssdk.constant.C27108b;
import com.heytap.mcssdk.constant.C27109c;
import com.heytap.mcssdk.p302g.C27120a;
import com.heytap.mcssdk.utils.C27122b;
import com.heytap.mcssdk.utils.C27124d;
import com.heytap.msp.push.mode.BaseMode;
import com.heytap.msp.push.mode.DataMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.heytap.mcssdk.e.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27114b extends AbstractC27115c {
    @Override // com.heytap.mcssdk.p300e.InterfaceC27116d
    /* renamed from: a */
    public BaseMode mo109150a(Context context, int i11, Intent intent) throws NumberFormatException {
        if (4103 != i11 && 4098 != i11 && 4108 != i11) {
            return null;
        }
        BaseMode baseModeMo109151a = mo109151a(intent, i11);
        C27120a.m109161a(context, C27109c.a.f102121b, (DataMessage) baseModeMo109151a);
        return baseModeMo109151a;
    }

    @Override // com.heytap.mcssdk.p300e.AbstractC27115c
    /* renamed from: a */
    public BaseMode mo109151a(Intent intent, int i11) throws NumberFormatException {
        try {
            DataMessage dataMessage = new DataMessage();
            dataMessage.setMessageID(C27122b.m109170d(intent.getStringExtra(C27108b.f102096c)));
            dataMessage.setTaskID(C27122b.m109170d(intent.getStringExtra(C27108b.f102097d)));
            dataMessage.setGlobalId(C27122b.m109170d(intent.getStringExtra(C27108b.f102101h)));
            dataMessage.setAppPackage(C27122b.m109170d(intent.getStringExtra(C27108b.f102098e)));
            dataMessage.setTitle(C27122b.m109170d(intent.getStringExtra("title")));
            dataMessage.setContent(C27122b.m109170d(intent.getStringExtra("content")));
            dataMessage.setDescription(C27122b.m109170d(intent.getStringExtra("description")));
            String strM109170d = C27122b.m109170d(intent.getStringExtra(C27108b.f102103j));
            int i12 = 0;
            dataMessage.setNotifyID(TextUtils.isEmpty(strM109170d) ? 0 : Integer.parseInt(strM109170d));
            dataMessage.setMiniProgramPkg(C27122b.m109170d(intent.getStringExtra("miniProgramPkg")));
            dataMessage.setMessageType(i11);
            dataMessage.setEventId(C27122b.m109170d(intent.getStringExtra(C27108b.f102104k)));
            dataMessage.setStatisticsExtra(C27122b.m109170d(intent.getStringExtra(C27108b.f102105l)));
            String strM109170d2 = C27122b.m109170d(intent.getStringExtra(C27108b.f102106m));
            dataMessage.setDataExtra(strM109170d2);
            String strM109152a = m109152a(strM109170d2);
            if (!TextUtils.isEmpty(strM109152a)) {
                i12 = Integer.parseInt(strM109152a);
            }
            dataMessage.setMsgCommand(i12);
            dataMessage.setBalanceTime(C27122b.m109170d(intent.getStringExtra(C27108b.f102107n)));
            dataMessage.setStartDate(C27122b.m109170d(intent.getStringExtra(C27108b.f102112s)));
            dataMessage.setEndDate(C27122b.m109170d(intent.getStringExtra(C27108b.f102113t)));
            dataMessage.setTimeRanges(C27122b.m109170d(intent.getStringExtra(C27108b.f102108o)));
            dataMessage.setRule(C27122b.m109170d(intent.getStringExtra(C27108b.f102109p)));
            dataMessage.setForcedDelivery(C27122b.m109170d(intent.getStringExtra(C27108b.f102110q)));
            dataMessage.setDistinctContent(C27122b.m109170d(intent.getStringExtra(C27108b.f102111r)));
            dataMessage.setAppId(C27122b.m109170d(intent.getStringExtra(C27108b.f102114u)));
            return dataMessage;
        } catch (Exception e11) {
            C27124d.m109179b("OnHandleIntent--" + e11.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public String m109152a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return new JSONObject(str).optString(C27108b.f102115v);
        } catch (JSONException e11) {
            C27124d.m109179b(e11.getMessage());
            return "";
        }
    }
}
