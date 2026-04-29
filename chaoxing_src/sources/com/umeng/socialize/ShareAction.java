package com.umeng.socialize;

import android.app.Activity;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.media.UMEmoji;
import com.umeng.socialize.media.UMImage;
import com.umeng.socialize.media.UMMin;
import com.umeng.socialize.media.UMQQMini;
import com.umeng.socialize.media.UMVideo;
import com.umeng.socialize.media.UMWeb;
import com.umeng.socialize.media.UMediaObject;
import com.umeng.socialize.media.UMusic;
import com.umeng.socialize.shareboard.ShareBoard;
import com.umeng.socialize.shareboard.ShareBoardConfig;
import com.umeng.socialize.shareboard.SnsPlatform;
import com.umeng.socialize.utils.CommonUtil;
import com.umeng.socialize.utils.SLog;
import com.umeng.socialize.utils.ShareBoardlistener;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p064cb.C3171b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ShareAction {

    /* renamed from: b */
    private SHARE_MEDIA f120489b;

    /* renamed from: c */
    private UMShareListener f120490c;

    /* renamed from: d */
    private ShareBoardlistener f120491d;

    /* renamed from: e */
    private Activity f120492e;

    /* renamed from: f */
    private List<SHARE_MEDIA> f120493f;

    /* renamed from: k */
    private View f120498k;

    /* renamed from: l */
    private boolean f120499l;

    /* renamed from: m */
    private ShareBoard f120500m;

    /* renamed from: a */
    private ShareContent f120488a = new ShareContent();

    /* renamed from: g */
    private final List<SnsPlatform> f120494g = new ArrayList();

    /* renamed from: h */
    private List<ShareContent> f120495h = new ArrayList();

    /* renamed from: i */
    private List<UMShareListener> f120496i = new ArrayList();

    /* renamed from: j */
    private int f120497j = 80;

    /* renamed from: n */
    private ShareBoardlistener f120501n = new ShareBoardlistener() { // from class: com.umeng.socialize.ShareAction.1
        @Override // com.umeng.socialize.utils.ShareBoardlistener
        public void onclick(SnsPlatform snsPlatform, SHARE_MEDIA share_media) {
            ShareAction.this.setPlatform(share_media);
            ShareAction.this.share();
        }
    };

    /* renamed from: o */
    private ShareBoardlistener f120502o = new ShareBoardlistener() { // from class: com.umeng.socialize.ShareAction.2
        @Override // com.umeng.socialize.utils.ShareBoardlistener
        public void onclick(SnsPlatform snsPlatform, SHARE_MEDIA share_media) {
            int iIndexOf = ShareAction.this.f120493f.indexOf(share_media);
            int size = ShareAction.this.f120495h.size();
            if (size != 0) {
                ShareAction.this.f120488a = iIndexOf < size ? (ShareContent) ShareAction.this.f120495h.get(iIndexOf) : (ShareContent) ShareAction.this.f120495h.get(size - 1);
            }
            int size2 = ShareAction.this.f120496i.size();
            if (size2 != 0) {
                if (iIndexOf < size2) {
                    ShareAction shareAction = ShareAction.this;
                    shareAction.f120490c = (UMShareListener) shareAction.f120496i.get(iIndexOf);
                } else {
                    ShareAction shareAction2 = ShareAction.this;
                    shareAction2.f120490c = (UMShareListener) shareAction2.f120496i.get(size2 - 1);
                }
            }
            ShareAction.this.setPlatform(share_media);
            ShareAction.this.share();
        }
    };

    public static Rect locateView(View view) {
        int[] iArr = new int[2];
        if (view == null) {
            return null;
        }
        try {
            view.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            int i11 = iArr[0];
            rect.left = i11;
            rect.top = iArr[1];
            rect.right = i11 + view.getWidth();
            rect.bottom = rect.top + view.getHeight();
            return rect;
        } catch (NullPointerException e11) {
            SLog.error(e11);
            return null;
        }
    }

    public ShareAction bySystem() {
        this.f120499l = true;
        return this;
    }

    public void open(ShareBoardConfig shareBoardConfig) {
        if (CommonUtil.isSilentMode(this.f120492e)) {
            return;
        }
        if (this.f120494g.size() != 0) {
            HashMap map = new HashMap();
            map.put(C3171b.f3830i, this.f120490c);
            map.put("content", this.f120488a);
            try {
                ShareBoard shareBoard = new ShareBoard(this.f120492e, this.f120494g, shareBoardConfig);
                this.f120500m = shareBoard;
                ShareBoardlistener shareBoardlistener = this.f120491d;
                if (shareBoardlistener == null) {
                    shareBoard.setShareBoardlistener(this.f120502o);
                } else {
                    shareBoard.setShareBoardlistener(shareBoardlistener);
                }
                this.f120500m.setFocusable(true);
                this.f120500m.setBackgroundDrawable(new BitmapDrawable());
                if (this.f120498k == null) {
                    this.f120498k = this.f120492e.getWindow().getDecorView();
                }
                this.f120500m.showAtLocation(this.f120498k, this.f120497j, 0, 0);
                return;
            } catch (Exception e11) {
                SLog.error(e11);
                return;
            }
        }
        this.f120494g.add(SHARE_MEDIA.WEIXIN.toSnsPlatform());
        this.f120494g.add(SHARE_MEDIA.WEIXIN_CIRCLE.toSnsPlatform());
        this.f120494g.add(SHARE_MEDIA.SINA.toSnsPlatform());
        this.f120494g.add(SHARE_MEDIA.QQ.toSnsPlatform());
        this.f120494g.add(SHARE_MEDIA.DINGTALK.toSnsPlatform());
        HashMap map2 = new HashMap();
        map2.put(C3171b.f3830i, this.f120490c);
        map2.put("content", this.f120488a);
        ShareBoard shareBoard2 = new ShareBoard(this.f120492e, this.f120494g, shareBoardConfig);
        this.f120500m = shareBoard2;
        ShareBoardlistener shareBoardlistener2 = this.f120491d;
        if (shareBoardlistener2 == null) {
            shareBoard2.setShareBoardlistener(this.f120501n);
        } else {
            shareBoard2.setShareBoardlistener(shareBoardlistener2);
        }
        this.f120500m.setFocusable(true);
        this.f120500m.setBackgroundDrawable(new BitmapDrawable());
        if (this.f120498k == null) {
            this.f120498k = this.f120492e.getWindow().getDecorView();
        }
        this.f120500m.showAtLocation(this.f120498k, 80, 0, 0);
    }

    public ShareAction withMedia(UMImage uMImage) {
        this.f120488a.mMedia = uMImage;
        return this;
    }

    public ShareAction withMedias(UMImage... uMImageArr) {
        if (uMImageArr != null && uMImageArr.length > 0) {
            this.f120488a.mMedia = uMImageArr[0];
        }
        this.f120488a.mMedias = uMImageArr;
        return this;
    }

    public ShareAction addButton(String str, String str2, String str3, String str4) {
        this.f120494g.add(SHARE_MEDIA.createSnsPlatform(str, str2, str3, str4, 0));
        return this;
    }

    public void close() {
        ShareBoard shareBoard = this.f120500m;
        if (shareBoard != null) {
            shareBoard.dismiss();
            this.f120500m = null;
        }
    }

    public SHARE_MEDIA getPlatform() {
        return this.f120489b;
    }

    public ShareContent getShareContent() {
        return this.f120488a;
    }

    public boolean getUrlValid() {
        UMediaObject uMediaObject;
        ShareContent shareContent = this.f120488a;
        return shareContent == null || (uMediaObject = shareContent.mMedia) == null || !(uMediaObject instanceof UMWeb) || uMediaObject.toUrl() == null || this.f120488a.mMedia.toUrl().startsWith("http");
    }

    public ShareAction setCallback(UMShareListener uMShareListener) {
        this.f120490c = uMShareListener;
        return this;
    }

    @Deprecated
    public ShareAction setContentList(ShareContent... shareContentArr) {
        if (shareContentArr != null && Arrays.asList(shareContentArr).size() != 0) {
            this.f120495h = Arrays.asList(shareContentArr);
            return this;
        }
        ShareContent shareContent = new ShareContent();
        shareContent.mText = "empty";
        this.f120495h.add(shareContent);
        return this;
    }

    public ShareAction setPlatform(SHARE_MEDIA share_media) {
        this.f120489b = share_media;
        return this;
    }

    public ShareAction setShareContent(ShareContent shareContent) {
        this.f120488a = shareContent;
        return this;
    }

    public ShareAction setShareboardclickCallback(ShareBoardlistener shareBoardlistener) {
        this.f120491d = shareBoardlistener;
        return this;
    }

    public void share() {
        UMShareAPI uMShareAPI = UMShareAPI.get(this.f120492e);
        if (uMShareAPI != null) {
            ShareContent shareContent = getShareContent();
            if (shareContent != null) {
                shareContent.bySystem = this.f120499l;
            }
            uMShareAPI.doShare(this.f120492e, this, this.f120490c);
        }
    }

    public ShareAction withApp(File file) {
        this.f120488a.app = file;
        return this;
    }

    public ShareAction withExtra(UMImage uMImage) {
        this.f120488a.mExtra = uMImage;
        return this;
    }

    public ShareAction withFile(File file) {
        this.f120488a.file = file;
        return this;
    }

    public ShareAction withFollow(String str) {
        this.f120488a.mFollow = str;
        return this;
    }

    public ShareAction withMedia(UMMin uMMin) {
        this.f120488a.mMedia = uMMin;
        return this;
    }

    public ShareAction withShareBoardDirection(View view, int i11) {
        this.f120497j = i11;
        this.f120498k = view;
        return this;
    }

    public ShareAction withSubject(String str) {
        this.f120488a.subject = str;
        return this;
    }

    public ShareAction withText(String str) {
        this.f120488a.mText = str;
        return this;
    }

    public ShareAction(Activity activity) {
        if (activity != null) {
            this.f120492e = (Activity) new WeakReference(activity).get();
        }
    }

    public ShareAction setDisplayList(SHARE_MEDIA... share_mediaArr) {
        this.f120493f = Arrays.asList(share_mediaArr);
        this.f120494g.clear();
        Iterator<SHARE_MEDIA> it = this.f120493f.iterator();
        while (it.hasNext()) {
            this.f120494g.add(it.next().toSnsPlatform());
        }
        return this;
    }

    @Deprecated
    public ShareAction setListenerList(UMShareListener... uMShareListenerArr) {
        this.f120496i = Arrays.asList(uMShareListenerArr);
        return this;
    }

    public ShareAction withMedia(UMQQMini uMQQMini) {
        this.f120488a.mMedia = uMQQMini;
        return this;
    }

    public ShareAction withMedia(UMEmoji uMEmoji) {
        this.f120488a.mMedia = uMEmoji;
        return this;
    }

    public ShareAction withMedias(UMVideo... uMVideoArr) {
        if (uMVideoArr != null && uMVideoArr.length > 0) {
            this.f120488a.mMedia = uMVideoArr[0];
        }
        this.f120488a.Video_mMedias = uMVideoArr;
        return this;
    }

    public ShareAction withMedia(UMWeb uMWeb) {
        this.f120488a.mMedia = uMWeb;
        return this;
    }

    public ShareAction withMedia(UMusic uMusic) {
        this.f120488a.mMedia = uMusic;
        return this;
    }

    public ShareAction withMedia(UMVideo uMVideo) {
        this.f120488a.mMedia = uMVideo;
        return this;
    }

    public void open() {
        open(null);
    }
}
