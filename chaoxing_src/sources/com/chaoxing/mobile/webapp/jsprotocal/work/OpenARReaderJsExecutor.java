package com.chaoxing.mobile.webapp.jsprotocal.work;

import android.app.Activity;
import android.widget.Toast;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.fanzhou.p295ui.WebClient;
import java.io.Serializable;
import p584ft.C33147g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_AR_READER")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class OpenARReaderJsExecutor extends AbstractC22898a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ARBookJsDataExecutorValue implements Serializable {
        public int appId;
        public int appModuleId;
        public String bookNo;
        public String enc;
        public String url;
        public int version;

        public ARBookJsDataExecutorValue() {
        }

        public int getAppId() {
            return this.appId;
        }

        public int getAppModuleId() {
            return this.appModuleId;
        }

        public String getBookNo() {
            return this.bookNo;
        }

        public String getEnc() {
            return this.enc;
        }

        public String getUrl() {
            return this.url;
        }

        public int getVersion() {
            return this.version;
        }

        public void setAppId(int appId) {
            this.appId = appId;
        }

        public void setAppModuleId(int appModuleId) {
            this.appModuleId = appModuleId;
        }

        public void setBookNo(String bookNo) {
            this.bookNo = bookNo;
        }

        public void setEnc(String enc) {
            this.enc = enc;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public void setVersion(int version) {
            this.version = version;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ARBookJsExecutorValue implements Serializable {
        public ARBookJsDataExecutorValue data;
        public String origin;

        public ARBookJsExecutorValue() {
        }

        public ARBookJsDataExecutorValue getData() {
            return this.data;
        }

        public String getOrigin() {
            return this.origin;
        }

        public void setData(ARBookJsDataExecutorValue data) {
            this.data = data;
        }

        public void setOrigin(String origin) {
            this.origin = origin;
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C33147g.m134601b(C23470c.f86893b)) {
            return;
        }
        Toast.makeText(this.f84530a, "此功能正式版暂未开放！", 0).show();
    }

    public OpenARReaderJsExecutor(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }
}
