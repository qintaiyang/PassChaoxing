package com.chaoxing.document;

import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudSetsEx extends CloudSets {
    private static CloudSetsEx sInstance;
    public String cloudServer;
    private boolean isGyCloud;
    public CloudSetsParam param;

    private void init() {
        this.isGyCloud = false;
        this.param = new CloudSetsParam();
        this.cloudServer = "https://cloud.chaoxing.com/chaoxing_cloud";
    }

    public String getDownloadBookMarkUrl(String userId, String ssId, String md5, int revison) {
        return getDownloadUrl(userId, ssId, md5, revison, 0, 1);
    }

    public String getDownloadSharedNoteUrl(String userId, String ssId) {
        return getDownloadSharedNoteUrl(userId, ssId, 1, 0);
    }

    public String getDownloadSharedNoteUrlex(String userId, String ssId) {
        return getDownloadSharedNoteUrl(userId, ssId, 1, 1);
    }

    public String getDownloadUrl(String userId, String ssId, String md5, int revison) {
        return getDownloadUrl(userId, ssId, md5, revison, 0, 0);
    }

    public String getDownloadUrlex(String userId, String ssId, String md5, int revison) {
        return getDownloadUrl(userId, ssId, md5, revison, 1, 0);
    }

    public String getQueryBookMarkUrl(String userId, String ssId, String md5) {
        return getQueryUrl(userId, ssId, md5, 0, 1);
    }

    public String getQueryNoteUrl(String userId, String ssId, String md5) {
        return getQueryUrl(userId, ssId, md5, 0, 0);
    }

    public String getQueryNoteUrlex(String userId, String ssId, String md5) {
        return getQueryUrl(userId, ssId, md5, 1, 0);
    }

    public String getQuerySharedUrl(String ssId) {
        return getQuerySharedUrl("", ssId, 1);
    }

    public String getQueryUserSharedUrl(String userId, String ssId) {
        return getQuerySharedUrl(userId, ssId, 2);
    }

    public String getUploadBookMarkUrl(String userId, String ssId, String md5) {
        return getUploadUrl(userId, ssId, md5, 0, 1);
    }

    public String getUploadNoteUrl(String userId, String ssId, String md5) {
        return getUploadUrl(userId, ssId, md5, 0, 0);
    }

    public String getUploadNoteUrlex(String userId, String ssId, String md5) {
        return getUploadUrl(userId, ssId, md5, 1, 0);
    }

    public static CloudSetsEx get() {
        if (sInstance == null) {
            synchronized (CloudSetsEx.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new CloudSetsEx();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    private String getDownloadSharedNoteUrl(String userId, String ssId, int dlshare, int notetype) {
        String str = this.cloudServer + "/" + this.param.svr_down + "?" + this.param.p_userId + "=%s&" + this.param.p_ssId + "=%s&" + this.param.p_dlshare + "=%d";
        if (notetype <= 0) {
            return formatString(str, userId, ssId, Integer.valueOf(dlshare));
        }
        return formatString(str + "&" + this.param.p_notetype + "=%d", userId, ssId, Integer.valueOf(dlshare), Integer.valueOf(notetype));
    }

    private String getDownloadUrl(String userId, String ssId, String md5, int revison, int notetype, int uptype) {
        String str = this.cloudServer + "/" + this.param.svr_down + "?" + this.param.p_userId + "=%s&" + this.param.p_ssId + "=%s&" + this.param.p_md5 + "=%s&" + this.param.p_revison + "=%d";
        if (uptype > 0) {
            return formatString(str + "&" + this.param.p_uptype + "=%d", userId, ssId, md5, Integer.valueOf(revison), Integer.valueOf(uptype));
        }
        if (notetype <= 0) {
            return formatString(str, userId, ssId, md5, Integer.valueOf(revison));
        }
        return formatString(str + "&" + this.param.p_notetype + "=%d", userId, ssId, md5, Integer.valueOf(revison), Integer.valueOf(notetype));
    }

    private String getQuerySharedUrl(String userId, String ssId, int querytype) {
        String str = this.cloudServer + "/" + this.param.svr_query + "?" + this.param.p_ssId + "=%s";
        if (querytype > 0 && !userId.equals("")) {
            return formatString(str + "&" + this.param.p_userId + "=%s&" + this.param.p_querytype + "=%d", ssId, userId, Integer.valueOf(querytype));
        }
        if (querytype > 0 && userId.equals("")) {
            return formatString(str + "&" + this.param.p_querytype + "=%d", ssId, Integer.valueOf(querytype));
        }
        if (querytype > 0 || userId.equals("")) {
            return formatString(str, ssId);
        }
        return formatString(str + "&" + this.param.p_userId + "=%s", ssId, userId);
    }

    private String getQueryUrl(String userId, String ssId, String md5, int notetype, int uptype) {
        String str = this.cloudServer + "/" + this.param.svr_query + "?" + this.param.p_userId + "=%s&" + this.param.p_ssId + "=%s&" + this.param.p_md5 + "=%s";
        if (uptype > 0) {
            return formatString(str + "&" + this.param.p_uptype + "=%d", userId, ssId, md5, Integer.valueOf(uptype));
        }
        if (notetype <= 0) {
            return formatString(str, userId, ssId, md5);
        }
        return formatString(str + "&" + this.param.p_notetype + "=%d", userId, ssId, md5, Integer.valueOf(notetype));
    }

    private String getUploadUrl(String userId, String ssId, String md5, int notetype, int uptype) {
        String str = this.cloudServer + "/" + this.param.svr_upload + "?" + this.param.p_userId + "=%s&" + this.param.p_ssId + "=%s&" + this.param.p_md5 + "=%s";
        if (uptype > 0) {
            return formatString(str + "&" + this.param.p_uptype + "=%d", userId, ssId, md5, Integer.valueOf(uptype));
        }
        if (notetype <= 0) {
            return formatString(str, userId, ssId, md5);
        }
        return formatString(str + "&" + this.param.p_notetype + "=%d", userId, ssId, md5, Integer.valueOf(notetype));
    }

    public boolean getIsGyCloud() {
        return this.isGyCloud;
    }

    public String getUpdateSharedUrl(String userId, String ssId, int share) {
        return formatString(this.cloudServer + "/" + this.param.svr_update + "?" + this.param.p_userId + "=%s&" + this.param.p_ssId + "=%s&" + this.param.p_share + "=%d", userId, ssId, Integer.valueOf(share));
    }

    public void setParam(CloudSetsParam param) {
        this.param = param;
    }

    public void setServer(String server) {
        this.cloudServer = server;
    }

    public CloudSetsEx() {
        init();
    }

    public String formatString(String format, Object... args) {
        return String.format(Locale.getDefault(), format, args);
    }
}
