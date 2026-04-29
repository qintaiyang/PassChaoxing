package tt;

import android.view.View;
import com.chaoxing.videoplayer.cache2.CacheConfig;
import com.chaoxing.videoplayer.danmu.DanmuSetting;
import com.chaoxing.videoplayer.model.ClarityItem;
import com.chaoxing.videoplayer.model.VideoItem;
import com.chaoxing.videoplayer.player.AttachmentVideoPlayer;
import com.chaoxing.videoplayer.player.ExtendVideoPlayer;
import com.chaoxing.videoplayer.player.ListVideoPlayer;
import com.chaoxing.videoplayer.player.StandardVideoPlayer;
import java.util.List;
import java.util.Map;
import p791nt.InterfaceC38008a;
import p791nt.InterfaceC38010c;
import p791nt.InterfaceC38013f;
import p791nt.InterfaceC38015h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tt.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40351b {

    /* renamed from: D */
    public View.OnClickListener f147035D;

    /* renamed from: F */
    public View.OnClickListener f147037F;

    /* renamed from: K */
    public Map<String, String> f147042K;

    /* renamed from: L */
    public InterfaceC38013f f147043L;

    /* renamed from: M */
    public InterfaceC38010c f147044M;

    /* renamed from: N */
    public View f147045N;

    /* renamed from: O */
    public InterfaceC38015h f147046O;

    /* renamed from: P */
    public VideoItem f147047P;

    /* renamed from: R */
    public View f147049R;

    /* renamed from: S */
    public List<VideoItem> f147050S;

    /* renamed from: U */
    public View f147052U;

    /* renamed from: W */
    public View.OnClickListener f147054W;

    /* renamed from: X */
    public InterfaceC38008a f147055X;

    /* renamed from: a0 */
    public DanmuSetting f147059a0;

    /* renamed from: h */
    public boolean f147072h;

    /* renamed from: i0 */
    public View.OnClickListener f147075i0;

    /* renamed from: u */
    public boolean f147087u;

    /* renamed from: a */
    public int f147058a = -1;

    /* renamed from: b */
    public int f147060b = -1;

    /* renamed from: c */
    public int f147062c = -22;

    /* renamed from: d */
    public int f147064d = 3500;

    /* renamed from: e */
    public long f147066e = -1;

    /* renamed from: f */
    public float f147068f = 5.0f;

    /* renamed from: g */
    public float f147070g = 1.0f;

    /* renamed from: i */
    public boolean f147074i = true;

    /* renamed from: j */
    public boolean f147076j = true;

    /* renamed from: k */
    public boolean f147077k = false;

    /* renamed from: l */
    public boolean f147078l = true;

    /* renamed from: m */
    public boolean f147079m = true;

    /* renamed from: n */
    public boolean f147080n = false;

    /* renamed from: o */
    public boolean f147081o = false;

    /* renamed from: p */
    public boolean f147082p = true;

    /* renamed from: q */
    public boolean f147083q = true;

    /* renamed from: r */
    public boolean f147084r = true;

    /* renamed from: s */
    public boolean f147085s = true;

    /* renamed from: t */
    public boolean f147086t = false;

    /* renamed from: v */
    public boolean f147088v = true;

    /* renamed from: w */
    public boolean f147089w = true;

    /* renamed from: x */
    public boolean f147090x = false;

    /* renamed from: y */
    public boolean f147091y = false;

    /* renamed from: z */
    public boolean f147092z = false;

    /* renamed from: A */
    public boolean f147032A = true;

    /* renamed from: B */
    public boolean f147033B = true;

    /* renamed from: C */
    public boolean f147034C = false;

    /* renamed from: E */
    public boolean f147036E = true;

    /* renamed from: G */
    public boolean f147038G = false;

    /* renamed from: H */
    public boolean f147039H = true;

    /* renamed from: I */
    public String f147040I = "";

    /* renamed from: J */
    public String f147041J = null;

    /* renamed from: Q */
    public String f147048Q = ClarityItem.f95263HD;

    /* renamed from: T */
    public int f147051T = 0;

    /* renamed from: V */
    public boolean f147053V = false;

    /* renamed from: Y */
    public boolean f147056Y = false;

    /* renamed from: Z */
    public boolean f147057Z = false;

    /* renamed from: b0 */
    public boolean f147061b0 = false;

    /* renamed from: c0 */
    public boolean f147063c0 = true;

    /* renamed from: d0 */
    public boolean f147065d0 = true;

    /* renamed from: e0 */
    public boolean f147067e0 = false;

    /* renamed from: f0 */
    public boolean f147069f0 = false;

    /* renamed from: g0 */
    public boolean f147071g0 = false;

    /* renamed from: h0 */
    public boolean f147073h0 = false;

    /* renamed from: F */
    public C40351b m163862F(float seekRatio) {
        if (seekRatio < 0.0f) {
            return this;
        }
        this.f147068f = seekRatio;
        return this;
    }

    /* renamed from: A */
    public C40351b m163857A(boolean releaseWhenLossAudio) {
        this.f147089w = releaseWhenLossAudio;
        return this;
    }

    /* renamed from: B */
    public C40351b m163858B(boolean rotateViewAuto) {
        this.f147079m = rotateViewAuto;
        return this;
    }

    /* renamed from: C */
    public C40351b m163859C(boolean rotateWithSystem) {
        this.f147085s = rotateWithSystem;
        return this;
    }

    /* renamed from: D */
    public C40351b m163860D(boolean isSaveRecord) {
        this.f147069f0 = isSaveRecord;
        return this;
    }

    /* renamed from: E */
    public C40351b m163861E(long seekOnStart) {
        this.f147066e = seekOnStart;
        return this;
    }

    /* renamed from: G */
    public C40351b m163863G(View.OnClickListener listener) {
        this.f147054W = listener;
        return this;
    }

    /* renamed from: H */
    public C40351b m163864H(boolean shotScreenEnable) {
        this.f147092z = shotScreenEnable;
        return this;
    }

    /* renamed from: I */
    public C40351b m163865I(View.OnClickListener listener) {
        this.f147075i0 = listener;
        return this;
    }

    /* renamed from: J */
    public C40351b m163866J(boolean showBackButton) {
        this.f147036E = showBackButton;
        return this;
    }

    /* renamed from: K */
    public C40351b m163867K(boolean isShow) {
        this.f147065d0 = isShow;
        return this;
    }

    /* renamed from: L */
    public C40351b m163868L(boolean isShow) {
        this.f147038G = isShow;
        return this;
    }

    /* renamed from: M */
    public C40351b m163869M(boolean showClarity) {
        this.f147032A = showClarity;
        return this;
    }

    /* renamed from: N */
    public C40351b m163870N(boolean visible) {
        this.f147039H = visible;
        return this;
    }

    /* renamed from: O */
    public C40351b m163871O(boolean showFullAnimation) {
        this.f147076j = showFullAnimation;
        return this;
    }

    /* renamed from: P */
    public C40351b m163872P(boolean showFullButton) {
        this.f147034C = showFullButton;
        return this;
    }

    /* renamed from: Q */
    public C40351b m163873Q(boolean isShow) {
        this.f147067e0 = isShow;
        return this;
    }

    /* renamed from: R */
    public C40351b m163874R(boolean showPauseCover) {
        this.f147084r = showPauseCover;
        return this;
    }

    /* renamed from: S */
    public C40351b m163875S(boolean isShowReport) {
        this.f147073h0 = isShowReport;
        return this;
    }

    /* renamed from: T */
    public C40351b m163876T(boolean visible) {
        this.f147053V = visible;
        return this;
    }

    /* renamed from: U */
    public C40351b m163877U(boolean showSpeedButton) {
        this.f147033B = showSpeedButton;
        return this;
    }

    /* renamed from: V */
    public C40351b m163878V(boolean isShow) {
        this.f147063c0 = isShow;
        return this;
    }

    /* renamed from: W */
    public C40351b m163879W(boolean isShowTranslate) {
        this.f147071g0 = isShowTranslate;
        return this;
    }

    /* renamed from: X */
    public C40351b m163880X(int mShrinkImageRes) {
        this.f147058a = mShrinkImageRes;
        return this;
    }

    /* renamed from: Y */
    public C40351b m163881Y(boolean soundTouch) {
        this.f147072h = soundTouch;
        return this;
    }

    /* renamed from: Z */
    public C40351b m163882Z(float speed) {
        this.f147070g = speed;
        return this;
    }

    /* renamed from: a */
    public void m163883a(AttachmentVideoPlayer videoPlayer, CacheConfig cacheConfig) {
        videoPlayer.setShowMoreButton(this.f147067e0);
        m163885b(videoPlayer, cacheConfig);
    }

    /* renamed from: a0 */
    public C40351b m163884a0(boolean startAfterPrepared) {
        this.f147088v = startAfterPrepared;
        return this;
    }

    /* renamed from: b */
    public void m163885b(ExtendVideoPlayer videoPlayer, CacheConfig cacheConfig) {
        videoPlayer.m102482T2(this.f147056Y, this.f147057Z);
        videoPlayer.m102481S2(this.f147061b0);
        m163889d(videoPlayer, cacheConfig);
    }

    /* renamed from: b0 */
    public C40351b m163886b0(View view) {
        this.f147045N = view;
        return this;
    }

    /* renamed from: c */
    public void m163887c(ListVideoPlayer videoPlayer, CacheConfig cacheConfig) {
        List<VideoItem> list = this.f147050S;
        if (list != null) {
            videoPlayer.m102491d3(list, cacheConfig, this.f147051T);
        } else {
            videoPlayer.setPlayingPosition(this.f147051T);
        }
        videoPlayer.setCollectionButtonVisibility(this.f147039H);
        m163885b(videoPlayer, cacheConfig);
    }

    /* renamed from: c0 */
    public C40351b m163888c0(boolean thumbPlay) {
        this.f147087u = thumbPlay;
        return this;
    }

    /* renamed from: d */
    public void m163889d(StandardVideoPlayer baseVideoPlayer, CacheConfig cacheConfig) {
        VideoItem videoItem = this.f147047P;
        if (videoItem != null) {
            baseVideoPlayer.m102526M2(videoItem, cacheConfig, this.f147041J);
        }
        if (baseVideoPlayer.getBackButton() != null) {
            baseVideoPlayer.getBackButton().setVisibility(this.f147036E ? 0 : 8);
            if (this.f147037F != null) {
                baseVideoPlayer.getBackButton().setOnClickListener(this.f147037F);
            }
        }
        baseVideoPlayer.setPlayTag(this.f147040I);
        baseVideoPlayer.setPlayPositionTag(this.f147062c);
        baseVideoPlayer.setThumbPlay(this.f147087u);
        View view = this.f147045N;
        if (view != null) {
            baseVideoPlayer.setThumbImageView(view);
        }
        baseVideoPlayer.setNeedLockFull(this.f147086t);
        InterfaceC38010c interfaceC38010c = this.f147044M;
        if (interfaceC38010c != null) {
            baseVideoPlayer.setLockClickListener(interfaceC38010c);
        }
        baseVideoPlayer.setDismissControlTime(this.f147064d);
        long j11 = this.f147066e;
        if (j11 > 0) {
            baseVideoPlayer.setSeekOnStart(j11);
        }
        baseVideoPlayer.setShowFullAnimation(this.f147076j);
        baseVideoPlayer.setLooping(this.f147081o);
        InterfaceC38013f interfaceC38013f = this.f147043L;
        if (interfaceC38013f != null) {
            baseVideoPlayer.setVideoAllCallBack(interfaceC38013f);
        }
        InterfaceC38015h interfaceC38015h = this.f147046O;
        if (interfaceC38015h != null) {
            baseVideoPlayer.setVideoProgressListener(interfaceC38015h);
        }
        baseVideoPlayer.setAutoFullWithSize(this.f147077k);
        baseVideoPlayer.setRotateViewAuto(this.f147079m);
        baseVideoPlayer.setLockLand(this.f147080n);
        baseVideoPlayer.m102321d0(this.f147070g, this.f147072h);
        baseVideoPlayer.setHideKey(this.f147074i);
        baseVideoPlayer.setIsTouchWiget(this.f147082p);
        baseVideoPlayer.setIsTouchWigetFull(this.f147083q);
        baseVideoPlayer.setNeedShowWifiTip(this.f147078l);
        baseVideoPlayer.setStartAfterPrepared(this.f147088v);
        baseVideoPlayer.setReleaseWhenLossAudio(this.f147089w);
        baseVideoPlayer.setFullHideActionBar(this.f147090x);
        baseVideoPlayer.setFullHideStatusBar(this.f147091y);
        baseVideoPlayer.setShotscreenEnable(Boolean.valueOf(this.f147092z));
        int i11 = this.f147060b;
        if (i11 > 0) {
            baseVideoPlayer.setEnlargeImageRes(i11);
        }
        int i12 = this.f147058a;
        if (i12 > 0) {
            baseVideoPlayer.setShrinkImageRes(i12);
        }
        baseVideoPlayer.setShowPauseCover(this.f147084r);
        baseVideoPlayer.setSeekRatio(this.f147068f);
        baseVideoPlayer.setRotateWithSystem(this.f147085s);
        if (baseVideoPlayer.getSpeedButton() != null) {
            baseVideoPlayer.getSpeedButton().setVisibility(this.f147033B ? 0 : 8);
        }
        if (baseVideoPlayer.getTvClarity() != null) {
            baseVideoPlayer.getTvClarity().setVisibility(this.f147032A ? 0 : 8);
        }
        baseVideoPlayer.setFullscreenButtonVisibility(this.f147034C ? 0 : 8);
        View.OnClickListener onClickListener = this.f147035D;
        if (onClickListener != null) {
            baseVideoPlayer.setFullscreenButtonListener(onClickListener);
        }
        baseVideoPlayer.setShowCenterPlayButton(this.f147038G);
        baseVideoPlayer.setTopbarVisibility(this.f147063c0);
        baseVideoPlayer.setBottombarVisibility(this.f147065d0);
        View.OnClickListener onClickListener2 = this.f147075i0;
        if (onClickListener2 != null) {
            baseVideoPlayer.setShotScreenButtonListener(onClickListener2);
        }
        baseVideoPlayer.setDefaultClarity(this.f147048Q);
        View view2 = this.f147049R;
        if (view2 != null) {
            baseVideoPlayer.setClarityView(view2);
        }
        View view3 = this.f147052U;
        if (view3 != null) {
            baseVideoPlayer.setUpperView(view3);
        }
        if (baseVideoPlayer.getShareButton() != null) {
            baseVideoPlayer.getShareButton().setVisibility(this.f147053V ? 0 : 8);
            baseVideoPlayer.setShareButtonClickListener(this.f147054W);
        }
        InterfaceC38008a interfaceC38008a = this.f147055X;
        if (interfaceC38008a != null) {
            baseVideoPlayer.setClarityChangeListener(interfaceC38008a);
        }
        baseVideoPlayer.setSavePlayRecord(this.f147069f0);
        if (baseVideoPlayer.getTvTranslate() != null) {
            baseVideoPlayer.getTvTranslate().setVisibility(this.f147071g0 ? 0 : 8);
        }
        if (baseVideoPlayer.getReportButton() != null) {
            baseVideoPlayer.getReportButton().setVisibility(this.f147073h0 ? 0 : 8);
        }
    }

    /* renamed from: d0 */
    public C40351b m163890d0(View upperView) {
        this.f147052U = upperView;
        return this;
    }

    /* renamed from: e */
    public C40351b m163891e(boolean isNormalShow, boolean isFullShow, boolean open, DanmuSetting setting) {
        this.f147056Y = isNormalShow;
        this.f147057Z = isFullShow;
        this.f147061b0 = open;
        this.f147059a0 = setting;
        return this;
    }

    /* renamed from: e0 */
    public C40351b m163892e0(InterfaceC38013f mVideoAllCallBack) {
        this.f147043L = mVideoAllCallBack;
        return this;
    }

    /* renamed from: f */
    public C40351b m163893f(boolean autoFullWithSize) {
        this.f147077k = autoFullWithSize;
        return this;
    }

    /* renamed from: f0 */
    public C40351b m163894f0(VideoItem videoItem) {
        this.f147047P = videoItem;
        return this;
    }

    /* renamed from: g */
    public C40351b m163895g(View.OnClickListener backButtonClickListener) {
        this.f147037F = backButtonClickListener;
        return this;
    }

    /* renamed from: g0 */
    public C40351b m163896g0(int position) {
        this.f147051T = position;
        return this;
    }

    /* renamed from: h */
    public C40351b m163897h(InterfaceC38008a clarityChangeListener) {
        this.f147055X = clarityChangeListener;
        return this;
    }

    /* renamed from: h0 */
    public C40351b m163898h0(InterfaceC38015h videoProgressListener) {
        this.f147046O = videoProgressListener;
        return this;
    }

    /* renamed from: i */
    public C40351b m163899i(View clarityView) {
        this.f147049R = clarityView;
        return this;
    }

    /* renamed from: i0 */
    public C40351b m163900i0(String videoTitle) {
        this.f147041J = videoTitle;
        return this;
    }

    /* renamed from: j */
    public C40351b m163901j(int dismissControlTime) {
        this.f147064d = dismissControlTime;
        return this;
    }

    /* renamed from: j0 */
    public C40351b m163902j0(String type) {
        this.f147048Q = type;
        return this;
    }

    /* renamed from: k */
    public C40351b m163903k(int mEnlargeImageRes) {
        this.f147060b = mEnlargeImageRes;
        return this;
    }

    /* renamed from: k0 */
    public C40351b m163904k0(List<VideoItem> videoItems) {
        this.f147050S = videoItems;
        return this;
    }

    /* renamed from: l */
    public C40351b m163905l(View.OnClickListener fullButtonClickListener) {
        this.f147035D = fullButtonClickListener;
        return this;
    }

    /* renamed from: m */
    public C40351b m163906m(boolean showActionBar) {
        this.f147090x = showActionBar;
        return this;
    }

    /* renamed from: n */
    public C40351b m163907n(boolean showStatusBar) {
        this.f147091y = showStatusBar;
        return this;
    }

    /* renamed from: o */
    public C40351b m163908o(boolean hideKey) {
        this.f147074i = hideKey;
        return this;
    }

    /* renamed from: p */
    public C40351b m163909p(boolean TouchWigetEnable) {
        this.f147082p = TouchWigetEnable;
        return this;
    }

    /* renamed from: q */
    public C40351b m163910q(boolean TouchWigetFullEnable) {
        this.f147083q = TouchWigetFullEnable;
        return this;
    }

    /* renamed from: r */
    public C40351b m163911r(InterfaceC38010c lockClickListener) {
        this.f147044M = lockClickListener;
        return this;
    }

    /* renamed from: s */
    public C40351b m163912s(boolean lockLand) {
        this.f147080n = lockLand;
        return this;
    }

    /* renamed from: t */
    public C40351b m163913t(boolean looping) {
        this.f147081o = looping;
        return this;
    }

    /* renamed from: u */
    public C40351b m163914u(Map<String, String> mapHeadData) {
        this.f147042K = mapHeadData;
        return this;
    }

    /* renamed from: v */
    public C40351b m163915v(boolean needLoadFull) {
        this.f147086t = needLoadFull;
        return this;
    }

    /* renamed from: w */
    public C40351b m163916w(boolean needShowWifiTip) {
        this.f147078l = needShowWifiTip;
        return this;
    }

    /* renamed from: x */
    public C40351b m163917x(boolean isOpen) {
        this.f147061b0 = isOpen;
        return this;
    }

    /* renamed from: y */
    public C40351b m163918y(int playPosition) {
        this.f147062c = this.f147062c;
        return this;
    }

    /* renamed from: z */
    public C40351b m163919z(String playTag) {
        this.f147040I = playTag;
        return this;
    }
}
