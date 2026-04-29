package com.umeng.socialize.net;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.socialize.Config;
import com.umeng.socialize.net.base.SocializeRequest;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.umeng.socialize.net.utils.URequest;
import com.umeng.socialize.utils.SocializeUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ActionBarRequest extends SocializeRequest {

    /* renamed from: a */
    private static final String f120758a = "/bar/get/";

    /* renamed from: b */
    private static final int f120759b = 1;

    /* renamed from: c */
    private int f120760c;

    /* JADX WARN: Illegal instructions before constructor call */
    public ActionBarRequest(Context context, boolean z11) {
        URequest.RequestMethod requestMethod = URequest.RequestMethod.GET;
        super(context, "", ActionBarResponse.class, 1, requestMethod);
        this.mContext = context;
        this.f120760c = z11 ? 1 : 0;
        this.mMethod = requestMethod;
    }

    @Override // com.umeng.socialize.net.base.SocializeRequest
    public String getPath() {
        return f120758a + SocializeUtils.getAppkey(this.mContext) + "/android";
    }

    @Override // com.umeng.socialize.net.base.SocializeRequest, com.umeng.socialize.net.utils.URequest
    public void onPrepareRequest() {
        addStringParams(SocializeProtocolConstants.PROTOCOL_KEY_DESCRIPTOR, Config.Descriptor);
        addStringParams(SocializeProtocolConstants.PROTOCOL_KEY_NEW_INSTALL, String.valueOf(this.f120760c));
        if (TextUtils.isEmpty(Config.EntityName)) {
            return;
        }
        addStringParams(SocializeProtocolConstants.PROTOCOL_KEY_ENTITY_NAME, Config.EntityName);
    }

    @Override // com.umeng.socialize.net.utils.URequest
    public String getEcryptString(String str) {
        return Base64.encodeToString(str.getBytes(), 2);
    }
}
