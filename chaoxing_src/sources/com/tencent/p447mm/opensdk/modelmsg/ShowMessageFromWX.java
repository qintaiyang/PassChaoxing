package com.tencent.p447mm.opensdk.modelmsg;

import android.os.Bundle;
import com.tencent.p447mm.opensdk.modelbase.BaseReq;
import com.tencent.p447mm.opensdk.modelbase.BaseResp;
import com.tencent.p447mm.opensdk.modelmsg.WXMediaMessage;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ShowMessageFromWX {

    public static class Req extends BaseReq {
        public String country;
        public String lang;
        public WXMediaMessage message;

        public Req() {
        }

        @Override // com.tencent.p447mm.opensdk.modelbase.BaseReq
        public int getType() {
            return 4;
        }

        public Req(Bundle bundle) {
            fromBundle(bundle);
        }

        @Override // com.tencent.p447mm.opensdk.modelbase.BaseReq
        public boolean checkArgs() {
            WXMediaMessage wXMediaMessage = this.message;
            if (wXMediaMessage == null) {
                return false;
            }
            return wXMediaMessage.checkArgs();
        }

        @Override // com.tencent.p447mm.opensdk.modelbase.BaseReq
        public void toBundle(Bundle bundle) {
            Bundle bundle2 = WXMediaMessage.Builder.toBundle(this.message);
            super.toBundle(bundle2);
            bundle.putString("_wxapi_showmessage_req_lang", this.lang);
            bundle.putString("_wxapi_showmessage_req_country", this.country);
            bundle.putAll(bundle2);
        }

        @Override // com.tencent.p447mm.opensdk.modelbase.BaseReq
        public void fromBundle(Bundle bundle) {
            super.fromBundle(bundle);
            this.lang = bundle.getString("_wxapi_showmessage_req_lang");
            this.country = bundle.getString("_wxapi_showmessage_req_country");
            this.message = WXMediaMessage.Builder.fromBundle(bundle);
        }
    }

    public static class Resp extends BaseResp {
        public Resp() {
        }

        @Override // com.tencent.p447mm.opensdk.modelbase.BaseResp
        public boolean checkArgs() {
            return true;
        }

        @Override // com.tencent.p447mm.opensdk.modelbase.BaseResp
        public int getType() {
            return 4;
        }

        public Resp(Bundle bundle) {
            fromBundle(bundle);
        }
    }

    private ShowMessageFromWX() {
    }
}
