package com.umeng.socialize.media;

import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.connect.share.QQShare;
import com.umeng.socialize.ShareContent;
import com.umeng.socialize.utils.UmengText;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class QQShareContent extends SimpleShareContent {
    public int mShareType;

    public QQShareContent(ShareContent shareContent) {
        super(shareContent);
        this.mShareType = 1;
        UMediaObject uMediaObject = shareContent.mMedia;
        if (uMediaObject instanceof UMusic) {
            setMusic((UMusic) uMediaObject);
        } else if (uMediaObject instanceof UMVideo) {
            setVideo((UMVideo) uMediaObject);
        }
    }

    private void buildAudioParams(Bundle bundle) {
        UMusic music = getMusic();
        bundle.putString("title", objectSetTitle(music));
        bundle.putString("summary", objectSetDescription(music));
        bundle.putString("audio_url", music.toUrl());
        if (!TextUtils.isEmpty(music.getmTargetUrl())) {
            bundle.putString("targetUrl", music.getmTargetUrl());
        } else {
            bundle.putString("targetUrl", music.toUrl());
        }
        UMImage thumbImage = music.getThumbImage();
        if (thumbImage == null) {
            return;
        }
        if (thumbImage.isUrlMedia()) {
            bundle.putString("imageUrl", thumbImage.toUrl());
            return;
        }
        File fileAsFileImage = thumbImage.asFileImage();
        if (fileAsFileImage == null) {
            bundle.putString("error", UmengText.C31468QQ.QQ_PERMISSION);
        } else {
            bundle.putString("imageUrl", fileAsFileImage.getPath());
        }
    }

    private void buildImageParams(Bundle bundle) {
        UMImage image = getImage();
        if (image == null) {
            return;
        }
        File fileAsFileImage = image.asFileImage();
        if (fileAsFileImage == null) {
            bundle.putString("error", UmengText.C31468QQ.QQ_PERMISSION);
        } else {
            bundle.putString("imageLocalUrl", fileAsFileImage.getPath());
        }
    }

    private void buildMiniApp(Bundle bundle) {
        UMQQMini qQMini = getQQMini();
        if (!TextUtils.isEmpty(qQMini.toUrl())) {
            bundle.putString("targetUrl", qQMini.toUrl());
        }
        String miniAppId = qQMini.getMiniAppId();
        if (!TextUtils.isEmpty(miniAppId)) {
            bundle.putString(QQShare.SHARE_TO_QQ_MINI_PROGRAM_APPID, miniAppId);
            String path = qQMini.getPath();
            if (!TextUtils.isEmpty(path)) {
                bundle.putString(QQShare.SHARE_TO_QQ_MINI_PROGRAM_PATH, path);
            }
            String type = qQMini.getType();
            if (!TextUtils.isEmpty(type)) {
                bundle.putString(QQShare.SHARE_TO_QQ_MINI_PROGRAM_TYPE, type);
            }
        }
        bundle.putString("title", objectSetTitle(qQMini));
        bundle.putString("summary", objectSetDescription(qQMini));
        UMImage thumbImage = qQMini.getThumbImage();
        if (thumbImage == null) {
            return;
        }
        if (thumbImage.isUrlMedia()) {
            bundle.putString("imageUrl", thumbImage.toUrl());
            return;
        }
        File fileAsFileImage = thumbImage.asFileImage();
        if (fileAsFileImage == null) {
            bundle.putString("error", UmengText.C31468QQ.QQ_PERMISSION);
        } else {
            bundle.putString("imageUrl", fileAsFileImage.getPath());
        }
    }

    private void buildVideoParams(Bundle bundle) {
        UMVideo video = getVideo();
        bundle.putString("title", objectSetTitle(video));
        bundle.putString("summary", objectSetDescription(video));
        bundle.putString("targetUrl", video.toUrl());
        UMImage thumbImage = video.getThumbImage();
        if (thumbImage == null) {
            return;
        }
        if (thumbImage.isUrlMedia()) {
            bundle.putString("imageUrl", thumbImage.toUrl());
            return;
        }
        File fileAsFileImage = thumbImage.asFileImage();
        if (fileAsFileImage == null) {
            bundle.putString("error", UmengText.C31468QQ.QQ_PERMISSION);
        } else {
            bundle.putString("imageUrl", fileAsFileImage.getPath());
        }
    }

    private void buildWebParams(Bundle bundle) {
        UMWeb umWeb = getUmWeb();
        bundle.putString("title", objectSetTitle(umWeb));
        bundle.putString("summary", objectSetDescription(umWeb));
        if (TextUtils.isEmpty(umWeb.toUrl())) {
            bundle.putString("error", UmengText.SHARE.EMPTY_WEB_URL);
        } else {
            bundle.putString("targetUrl", umWeb.toUrl());
        }
        UMImage thumbImage = umWeb.getThumbImage();
        if (thumbImage == null) {
            return;
        }
        if (thumbImage.isUrlMedia()) {
            bundle.putString("imageUrl", thumbImage.toUrl());
            return;
        }
        File fileAsFileImage = thumbImage.asFileImage();
        if (fileAsFileImage == null) {
            bundle.putString("error", UmengText.C31468QQ.QQ_PERMISSION);
        } else {
            bundle.putString("imageUrl", fileAsFileImage.getPath());
        }
    }

    public Bundle buildParams(boolean z11, String str) {
        int i11 = getmStyle();
        Bundle bundle = new Bundle();
        if (i11 != 2 && i11 != 3) {
            if (i11 == 4 && getMusic() != null) {
                this.mShareType = 2;
                buildAudioParams(bundle);
            } else if (i11 == 16) {
                buildWebParams(bundle);
            } else if (i11 == 8) {
                buildVideoParams(bundle);
            } else if (i11 == 256) {
                buildMiniApp(bundle);
            } else {
                bundle.putString("error", UmengText.supportStyle(false, "text"));
            }
        } else {
            this.mShareType = 5;
            buildImageParams(bundle);
        }
        bundle.putInt("req_type", this.mShareType);
        if (z11) {
            bundle.putInt("cflag", 2);
        } else {
            bundle.putInt("cflag", 1);
        }
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("appName", str);
        }
        return bundle;
    }
}
