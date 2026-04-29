package com.chaoxing.document;

import p1161zl.C41948a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudSetsParam {
    public String p_dlshare;
    public String p_md5;
    public String p_notetype;
    public String p_querytype;
    public String p_revison;
    public String p_share;
    public String p_ssId;
    public String p_uptype;
    public String p_userId;
    public String svr_down;
    public String svr_query;
    public String svr_update;
    public String svr_upload;

    public CloudSetsParam() {
        init(false);
    }

    public void init(boolean isGyCloud) {
        if (isGyCloud) {
            this.svr_query = "queryApk.jspx";
            this.svr_down = "downloadApk.jspx";
            this.svr_upload = "upLoadFileApk.jspx";
            this.svr_update = "updateApk.jspx";
            this.p_userId = "userid";
            this.p_ssId = C41948a.c.f152355i;
            this.p_md5 = "file_md5";
            this.p_notetype = "note_type";
            this.p_uptype = "up_type";
            this.p_dlshare = "share";
            this.p_share = "share";
            this.p_revison = "version";
            this.p_querytype = "query_type";
            return;
        }
        this.svr_query = "query.php";
        this.svr_down = "download.php";
        this.svr_upload = "upload.php";
        this.svr_update = "update.php";
        this.p_userId = "user_name";
        this.p_ssId = "ssid";
        this.p_md5 = "file_md5";
        this.p_notetype = "note_type";
        this.p_uptype = "up_type";
        this.p_dlshare = "share";
        this.p_share = "dl_share";
        this.p_revison = "local_revison";
        this.p_querytype = "query_type";
    }

    public CloudSetsParam(boolean isGyCloud) {
        init(isGyCloud);
    }
}
