package com.umeng.socialize.media;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.chaoxing.mobile.clouddisk.p219ui.CategoryDocumentsListActivity;
import com.umeng.socialize.ShareContent;
import com.umeng.socialize.interfaces.CompressListener;
import com.umeng.socialize.p461c.p462a.C31354a;
import com.umeng.socialize.utils.ContextUtil;
import com.umeng.socialize.utils.DefaultClass;
import com.umeng.socialize.utils.SLog;
import com.umeng.socialize.utils.UmengText;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class SimpleShareContent {

    /* renamed from: a */
    private UMImage f120708a;

    /* renamed from: b */
    private UMImage[] f120709b;

    /* renamed from: c */
    private String f120710c;

    /* renamed from: d */
    private UMVideo f120711d;

    /* renamed from: e */
    private UMVideo[] f120712e;

    /* renamed from: f */
    private UMEmoji f120713f;

    /* renamed from: g */
    private UMusic f120714g;

    /* renamed from: h */
    private UMMin f120715h;

    /* renamed from: i */
    private UMQQMini f120716i;

    /* renamed from: j */
    private UMWeb f120717j;

    /* renamed from: k */
    private File f120718k;

    /* renamed from: l */
    private BaseMediaObject f120719l;

    /* renamed from: m */
    private int f120720m;

    /* renamed from: n */
    private String f120721n;

    /* renamed from: o */
    private String f120722o;

    /* renamed from: p */
    private CompressListener f120723p;
    public int THUMB_LIMIT = 24576;
    public int WX_THUMB_LIMIT = 18432;
    public int WX_MIN_LIMIT = 131072;
    public final int IMAGE_LIMIT = 491520;
    public final String DEFAULT_TITLE = "这里是标题";
    public final String DEFAULT_DESCRIPTION = "这里是描述";

    public String objectSetText(String str, int i11) {
        return TextUtils.isEmpty(str) ? "这里是描述" : str.length() > i11 ? str.substring(0, i11) : str;
    }

    /* renamed from: a */
    private String m127118a() {
        int i11 = this.f120720m;
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 8 ? i11 != 16 ? i11 != 32 ? i11 != 64 ? i11 != 128 ? i11 != 256 ? "error" : "qqMini" : "minapp" : "emoji" : "file" : "web" : "video" : CategoryDocumentsListActivity.f35260r : "textandimage" : "image" : "text";
    }

    public String getAssertSubject() {
        return TextUtils.isEmpty(this.f120722o) ? "umengshare" : this.f120722o;
    }

    public BaseMediaObject getBaseMediaObject() {
        return this.f120719l;
    }

    public File getFile() {
        return this.f120718k;
    }

    public UMImage getImage() {
        return this.f120708a;
    }

    public UMusic getMusic() {
        return this.f120714g;
    }

    public UMQQMini getQQMini() {
        return this.f120716i;
    }

    public String getStrStyle() {
        return this.f120721n;
    }

    public String getSubject() {
        return this.f120722o;
    }

    public String getText() {
        return this.f120710c;
    }

    public UMEmoji getUmEmoji() {
        return this.f120713f;
    }

    public UMMin getUmMin() {
        return this.f120715h;
    }

    public UMVideo[] getUmVideos() {
        return this.f120712e;
    }

    public UMWeb getUmWeb() {
        return this.f120717j;
    }

    public UMVideo getVideo() {
        return this.f120711d;
    }

    public UMImage[] getmImages() {
        return this.f120709b;
    }

    public int getmStyle() {
        return this.f120720m;
    }

    public void setCompressListener(CompressListener compressListener) {
        this.f120723p = compressListener;
    }

    public void setImage(UMImage uMImage) {
        this.f120708a = uMImage;
    }

    public void setMusic(UMusic uMusic) {
        this.f120714g = uMusic;
    }

    public void setText(String str) {
        this.f120710c = str;
    }

    public void setVideo(UMVideo uMVideo) {
        this.f120711d = uMVideo;
    }

    public SimpleShareContent(ShareContent shareContent) {
        UMVideo[] uMVideoArr;
        this.f120710c = shareContent.mText;
        UMediaObject uMediaObject = shareContent.mMedia;
        if (uMediaObject != null && (uMediaObject instanceof UMImage) && (uMVideoArr = shareContent.Video_mMedias) != null) {
            UMImage uMImage = (UMImage) uMediaObject;
            this.f120708a = uMImage;
            this.f120719l = uMImage;
            UMImage[] uMImageArr = shareContent.mMedias;
            if (uMImageArr != null && uMImageArr.length > 0) {
                this.f120709b = uMImageArr;
            }
            this.f120719l = this.f120711d;
            if (uMVideoArr != null && uMVideoArr.length > 0) {
                this.f120712e = uMVideoArr;
            }
        } else {
            if (uMediaObject != null && (uMediaObject instanceof UMImage)) {
                UMImage uMImage2 = (UMImage) uMediaObject;
                this.f120708a = uMImage2;
                this.f120719l = uMImage2;
                UMImage[] uMImageArr2 = shareContent.mMedias;
                if (uMImageArr2 != null && uMImageArr2.length > 0) {
                    this.f120709b = uMImageArr2;
                }
            }
            if (uMediaObject != null && (uMediaObject instanceof UMusic)) {
                UMusic uMusic = (UMusic) uMediaObject;
                this.f120714g = uMusic;
                this.f120719l = uMusic;
            }
            if (uMediaObject != null && (uMediaObject instanceof UMVideo)) {
                UMVideo uMVideo = (UMVideo) uMediaObject;
                this.f120711d = uMVideo;
                this.f120719l = uMVideo;
                UMVideo[] uMVideoArr2 = shareContent.Video_mMedias;
                if (uMVideoArr2 != null && uMVideoArr2.length > 0) {
                    this.f120712e = uMVideoArr2;
                }
            }
            if (uMediaObject != null && (uMediaObject instanceof UMEmoji)) {
                UMEmoji uMEmoji = (UMEmoji) uMediaObject;
                this.f120713f = uMEmoji;
                this.f120719l = uMEmoji;
            }
            if (uMediaObject != null && (uMediaObject instanceof UMWeb)) {
                UMWeb uMWeb = (UMWeb) uMediaObject;
                this.f120717j = uMWeb;
                this.f120719l = uMWeb;
            }
            if (uMediaObject != null && (uMediaObject instanceof UMMin)) {
                this.f120715h = (UMMin) uMediaObject;
                this.f120719l = this.f120717j;
            }
            if (uMediaObject != null && (uMediaObject instanceof UMQQMini)) {
                this.f120716i = (UMQQMini) uMediaObject;
                this.f120719l = this.f120717j;
            }
            File file = shareContent.file;
            if (file != null) {
                this.f120718k = file;
            }
        }
        this.f120722o = shareContent.subject;
        this.f120720m = shareContent.getShareType();
        this.f120721n = m127118a();
    }

    /* renamed from: b */
    private byte[] m127119b() {
        byte[] bytes = DefaultClass.getBytes();
        if (ContextUtil.getIcon() != 0) {
            bytes = C31354a.m127088a(new UMImage(ContextUtil.getContext(), ContextUtil.getIcon()), this.WX_THUMB_LIMIT);
            if (bytes != null && bytes.length > 0) {
                return bytes;
            }
            SLog.m127187E(UmengText.IMAGE.SHARECONTENT_THUMB_ERROR);
        }
        return bytes;
    }

    public boolean canFileValid(UMImage uMImage) {
        if (uMImage.asFileImage() != null) {
            return true;
        }
        return false;
    }

    public byte[] getImageData(UMImage uMImage) {
        return uMImage.asBinImage();
    }

    public byte[] getImageThumb(UMImage uMImage) {
        if (uMImage.getThumbImage() != null) {
            byte[] bArrM127088a = C31354a.m127088a(uMImage.getThumbImage(), this.WX_THUMB_LIMIT);
            if (bArrM127088a != null && bArrM127088a.length > 0) {
                return bArrM127088a;
            }
            SLog.m127187E(UmengText.IMAGE.SHARECONTENT_THUMB_ERROR);
            return m127119b();
        }
        return m127119b();
    }

    public String getMusicTargetUrl(UMusic uMusic) {
        if (TextUtils.isEmpty(uMusic.getmTargetUrl())) {
            return uMusic.toUrl();
        }
        return uMusic.getmTargetUrl();
    }

    public byte[] getStrictImageData(UMImage uMImage) {
        if (getUMImageScale(uMImage) > 491520) {
            byte[] bArrM127088a = C31354a.m127088a(getImage(), 491520);
            if (bArrM127088a != null && bArrM127088a.length > 0) {
                return bArrM127088a;
            }
            SLog.m127187E(UmengText.IMAGE.SHARECONTENT_THUMB_ERROR);
            return null;
        }
        return getImageData(uMImage);
    }

    public int getUMImageScale(UMImage uMImage) {
        return C31354a.m127081a(uMImage);
    }

    public String objectSetDescription(BaseMediaObject baseMediaObject) {
        if (TextUtils.isEmpty(baseMediaObject.getDescription())) {
            return "这里是描述";
        }
        String description = baseMediaObject.getDescription();
        if (description.length() > 1024) {
            return description.substring(0, 1024);
        }
        return description;
    }

    public byte[] objectSetMInAppThumb(BaseMediaObject baseMediaObject) {
        if (baseMediaObject.getThumbImage() != null) {
            if (this.f120723p != null) {
                UMImage thumbImage = baseMediaObject.getThumbImage();
                if (thumbImage == null) {
                    return DefaultClass.getBytes();
                }
                byte[] bArrAsBinImage = thumbImage.asBinImage();
                if (bArrAsBinImage != null && C31354a.m127081a(thumbImage) <= this.WX_MIN_LIMIT) {
                    return bArrAsBinImage;
                }
                return this.f120723p.compressThumb(bArrAsBinImage);
            }
            byte[] bArrM127091a = C31354a.m127091a(baseMediaObject.getThumbImage().asBinImage(), this.WX_MIN_LIMIT, Bitmap.CompressFormat.JPEG);
            if (bArrM127091a != null && bArrM127091a.length > 0) {
                return bArrM127091a;
            }
            SLog.m127187E(UmengText.IMAGE.SHARECONTENT_THUMB_ERROR);
            return bArrM127091a;
        }
        return DefaultClass.getBytes();
    }

    public byte[] objectSetThumb(BaseMediaObject baseMediaObject) {
        if (baseMediaObject.getThumbImage() != null) {
            if (this.f120723p != null) {
                UMImage thumbImage = baseMediaObject.getThumbImage();
                if (thumbImage == null) {
                    return DefaultClass.getBytes();
                }
                byte[] bArrAsBinImage = thumbImage.asBinImage();
                if (bArrAsBinImage != null && C31354a.m127081a(thumbImage) <= this.THUMB_LIMIT) {
                    return bArrAsBinImage;
                }
                return this.f120723p.compressThumb(bArrAsBinImage);
            }
            byte[] bArrM127088a = C31354a.m127088a(baseMediaObject.getThumbImage(), this.THUMB_LIMIT);
            if (bArrM127088a != null && bArrM127088a.length > 0) {
                return bArrM127088a;
            }
            SLog.m127187E(UmengText.IMAGE.SHARECONTENT_THUMB_ERROR);
            return m127119b();
        }
        return m127119b();
    }

    public String objectSetTitle(BaseMediaObject baseMediaObject) {
        if (TextUtils.isEmpty(baseMediaObject.getTitle())) {
            return "这里是标题";
        }
        String title = baseMediaObject.getTitle();
        if (title.length() > 512) {
            return title.substring(0, 512);
        }
        return title;
    }

    public String subString(String str, int i11) {
        if (TextUtils.isEmpty(str) && str.length() > i11) {
            return str.substring(0, i11);
        }
        return str;
    }

    public String objectSetText(String str) {
        return objectSetText(str, BmLocated.HALF_RIGHT_BOTTOM);
    }
}
