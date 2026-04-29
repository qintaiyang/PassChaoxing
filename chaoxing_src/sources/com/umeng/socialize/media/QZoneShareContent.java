package com.umeng.socialize.media;

import android.os.Bundle;
import android.text.TextUtils;
import com.umeng.socialize.ShareContent;
import java.io.File;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class QZoneShareContent extends SimpleShareContent {
    private boolean isPublish;
    public int mShareType;
    private UMediaObject uMedia;

    public Bundle buildParamsQzone() {
        Bundle bundle = new Bundle();
        this.isPublish = false;
        int i11 = 3;
        if (getmStyle() == 2 || getmStyle() == 3) {
            this.mShareType = 5;
            buildImageParams(bundle);
            this.isPublish = true;
        } else {
            if (getmStyle() == 4) {
                this.mShareType = 2;
                buildAudioParams(bundle);
            } else if (getmStyle() == 16) {
                buildWebParams(bundle);
            } else if (getmStyle() == 8) {
                buildAudioParams(bundle);
            } else {
                this.isPublish = true;
                bundle.putString("summary", getText());
            }
            i11 = 1;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        if (getmImages() == null || getmImages().length <= 0) {
            String string = bundle.getString("imageUrl");
            bundle.remove("imageUrl");
            if (!TextUtils.isEmpty(string)) {
                arrayList.add(string);
            }
            bundle.putStringArrayList("imageUrl", arrayList);
            String string2 = bundle.getString("imageLocalUrl");
            bundle.remove("imageLocalUrl");
            if (!TextUtils.isEmpty(string2)) {
                arrayList.add(string2);
            }
            bundle.putStringArrayList("imageLocalUrl", arrayList);
        } else {
            for (UMImage uMImage : getmImages()) {
                File fileAsFileImage = uMImage.asFileImage();
                if (fileAsFileImage != null) {
                    arrayList.add(fileAsFileImage.toString());
                }
            }
            bundle.remove("imageLocalUrl");
            bundle.putStringArrayList("imageUrl", arrayList);
        }
        bundle.putInt("req_type", i11);
        return bundle;
    }

    public UMediaObject getMedia() {
        return this.uMedia;
    }

    public boolean getisPublish() {
        return this.isPublish;
    }

    public QZoneShareContent(ShareContent shareContent) {
        super(shareContent);
        this.isPublish = false;
        this.mShareType = 1;
        this.uMedia = shareContent.mMedia;
    }

    private void buildAudioParams(Bundle bundle) {
        UMImage thumbImage = getBaseMediaObject().getThumbImage();
        if (thumbImage != null) {
            if (thumbImage.isUrlMedia()) {
                bundle.putString("imageUrl", thumbImage.toUrl());
            } else {
                bundle.putString("imageLocalUrl", thumbImage.asFileImage().toString());
            }
        }
        bundle.putString("targetUrl", getBaseMediaObject().toUrl());
        if (getMusic() != null) {
            bundle.putString("targetUrl", getMusic().getmTargetUrl());
        }
        bundle.putString("title", objectSetTitle(getBaseMediaObject()));
        bundle.putString("summary", objectSetDescription(getBaseMediaObject()));
        bundle.putString("audio_url", getBaseMediaObject().toUrl());
    }

    private void buildImageParams(Bundle bundle) {
        if (getImage() != null && getImage().asFileImage() != null) {
            bundle.putString("imageUrl", getImage().asFileImage().toString());
        }
    }

    private void buildWebParams(Bundle bundle) {
        UMImage thumbImage = getUmWeb().getThumbImage();
        if (thumbImage != null) {
            if (thumbImage.isUrlMedia()) {
                bundle.putString("imageUrl", thumbImage.toUrl());
            } else {
                bundle.putString("imageLocalUrl", thumbImage.asFileImage().toString());
            }
        }
        bundle.putString("targetUrl", getUmWeb().toUrl());
        bundle.putString("title", objectSetTitle(getUmWeb()));
        bundle.putString("summary", objectSetDescription(getUmWeb()));
    }
}
