package com.xiaomi.clientreport.data;

import com.heytap.mcssdk.constant.C27108b;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class EventClientReport extends C31820a {
    public String eventContent;
    public String eventId;
    public long eventTime;
    public int eventType;

    @Override // com.xiaomi.clientreport.data.C31820a
    public JSONObject toJson() {
        try {
            JSONObject json = super.toJson();
            if (json == null) {
                return null;
            }
            json.put(C27108b.f102104k, this.eventId);
            json.put("eventType", this.eventType);
            json.put("eventTime", this.eventTime);
            String str = this.eventContent;
            if (str == null) {
                str = "";
            }
            json.put("eventContent", str);
            return json;
        } catch (JSONException e11) {
            AbstractC31818b.m128231a(e11);
            return null;
        }
    }

    public static EventClientReport getBlankInstance() {
        return new EventClientReport();
    }

    @Override // com.xiaomi.clientreport.data.C31820a
    public String toJsonString() {
        return super.toJsonString();
    }
}
