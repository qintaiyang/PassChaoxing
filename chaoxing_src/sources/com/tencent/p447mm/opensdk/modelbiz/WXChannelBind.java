package com.tencent.p447mm.opensdk.modelbiz;

import android.os.Bundle;
import com.tencent.p447mm.opensdk.modelbase.BaseReq;
import com.tencent.p447mm.opensdk.modelbase.BaseResp;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class WXChannelBind {

    public static class Req extends BaseReq {
        private static final String TAG = "MicroMsg.SDK.WXChannelBind.Req";

        @Override // com.tencent.p447mm.opensdk.modelbase.BaseReq
        public boolean checkArgs() {
            return true;
        }

        @Override // com.tencent.p447mm.opensdk.modelbase.BaseReq
        public int getType() {
            return 42;
        }
    }

    public static class Resp extends BaseResp {
        private static final String KEY_AUTH_BUFFER = "_wxapi_finder_authBuffer";
        private static final String KEY_EXT_MSG = "_wxapi_finder_extMsg";
        private static final String TAG = "MicroMsg.SDK.WXChannelBind.Resp";
        public byte[] authBuffer;
        public String extMsg;

        public Resp() {
        }

        @Override // com.tencent.p447mm.opensdk.modelbase.BaseResp
        public boolean checkArgs() {
            return true;
        }

        public Resp(Bundle bundle) {
            if (bundle != null) {
                fromBundle(bundle);
            }
        }

        @Override // com.tencent.p447mm.opensdk.modelbase.BaseResp
        public int getType() {
            return 42;
        }

        @Override // com.tencent.p447mm.opensdk.modelbase.BaseResp
        public void fromBundle(Bundle bundle) {
            super.fromBundle(bundle);
            this.authBuffer = bundle.getByteArray(KEY_AUTH_BUFFER);
            this.extMsg = bundle.getString(KEY_EXT_MSG);
        }

        @Override // com.tencent.p447mm.opensdk.modelbase.BaseResp
        public void toBundle(Bundle bundle) {
            super.toBundle(bundle);
            bundle.putByteArray(KEY_AUTH_BUFFER, this.authBuffer);
            bundle.putString(KEY_EXT_MSG, this.extMsg);
        }
    }
}
