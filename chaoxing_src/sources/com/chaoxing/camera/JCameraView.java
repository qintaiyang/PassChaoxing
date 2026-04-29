package com.chaoxing.camera;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Size;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.RequiresApi;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.camera.CameraInterface;
import com.chaoxing.camera.listener.CaptureListener;
import com.chaoxing.camera.listener.ErrorListener;
import com.chaoxing.camera.listener.JCameraListener;
import com.chaoxing.camera.listener.ReturnListener;
import com.chaoxing.camera.listener.TypeListener;
import com.chaoxing.camera.state.CameraMachine;
import com.chaoxing.camera.util.FileUtil;
import com.chaoxing.camera.util.LogUtil;
import com.chaoxing.camera.util.ScreenUtils;
import com.chaoxing.camera.util.Utils;
import com.chaoxing.camera.view.CameraView;
import com.chaoxing.camera.view.GalleryRecyclerView;
import com.chaoxing.camera.view.GlanceAndSelectImageView;
import com.chaoxing.library.util.TimeFormatter;
import com.chaoxing.mobile.C19747o;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.connect.common.Constants;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class JCameraView extends FrameLayout implements CameraInterface.CameraOpenOverCallback, SurfaceHolder.Callback, CameraView {
    public static final int BACK_CAMERA = 0;
    public static final int BUTTON_STATE_BOTH = 260;
    public static final int BUTTON_STATE_ONLY_CAPTURE = 257;
    public static final int BUTTON_STATE_ONLY_CLICK_RECORDER = 259;
    public static final int BUTTON_STATE_ONLY_RECORDER = 258;
    public static final int FRONT_CAMERA = 1;
    public static final int MEDIA_QUALITY_DESPAIR = 200000;
    public static final int MEDIA_QUALITY_FUNNY = 400000;
    public static final int MEDIA_QUALITY_HIGH = 2000000;
    public static final int MEDIA_QUALITY_LOW = 1200000;
    public static final int MEDIA_QUALITY_MIDDLE = 1600000;
    public static final int MEDIA_QUALITY_POOR = 800000;
    public static final int MEDIA_QUALITY_SORRY = 80000;
    private static final String TAG = "JCameraView";
    public static final int TYPE_DEFAULT = 4;
    public static final int TYPE_PICTURE = 1;
    public static final int TYPE_SHORT = 3;
    public static final int TYPE_VIDEO = 2;
    public static int ZOOM_CLASS = 1;
    public static int ZOOM_GRADIENT = 1;
    private int cameraId;
    private Bitmap captureBitmap;
    private int captureType;
    private String defaultFilePath;
    private int duration;
    private ErrorListener errorLisenter;
    private Bitmap firstFrame;
    private boolean firstTips;
    private boolean firstTouch;
    private float firstTouchLength;
    private int iconSize;
    private int iconSrc;
    private boolean isEditing;
    private JCameraListener jCameraLisenter;
    private int layout_width;
    private CaptureLayout mCaptureLayout;
    private ImageView mCloseButton;
    private Context mContext;
    private FoucsView mFoucsView;
    private ImageView mIdCardCover;
    private ImageView mIdCardCoverHand;
    private ImageView mIdCardHorizontalCover;
    private View mIdCardHorizontalOverlayView;
    private View mIdCardOverlayView;
    private ImageView mIvGallery;
    private ImageView mIvHistoryView;
    private int mMaxMultiImageSize;
    private MediaPlayer mMediaPlayer;
    private GalleryRecyclerView mMultiView;
    private ImageView mPhoto;
    private ImageView mSwitchCamera;
    private View mSwitchView;
    private TextView mTvDuration;
    private TextView mTvMultiConfirm;
    private SurfaceView mVideoView;
    private CameraMachine machine;
    private int maxPreviewWith;
    private int previewHeight;
    private int previewWidth;
    private int recordType;
    private boolean resumeCamera;
    private View rlBottonRoom;
    private String saveImageTempPath;
    private float screenProp;
    private GlanceAndSelectImageView selectImageView;
    private boolean shouldStopVideo;
    private boolean showEditButton;
    private int showMode;
    private int statusBarHeight;
    private int topMargin;
    private RelativeLayout topView;
    private String videoUrl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum CameraSupportType {
        SHOW_MODE_DEFAULT,
        SHOW_MODE_DEFAULT_ID_CARD_FRONT,
        SHOW_MODE_DEFAULT_ID_CARD_HAND_HOLD,
        SHOW_MODE_HORIZONTAL_ID_CARD_FRONT,
        SHOW_MODE_WITH_CAPTURE_MULTI_IMAGES,
        SHOW_MODE_WITH_CAPTURE_OCR,
        SHOW_MODE_WITH_CAPTURE_OCR_ONLY,
        SHOW_MODE_WITH_CAPTURE_OCR_SCAN,
        SHOW_MODE_WITH_CAPTURE_OCR_ERASE,
        SHOW_MODE_WITH_CAPTURE_OCR_MULTI_IMAGES,
        SHOW_MODE_WITH_MULTI_IMAGES,
        SHOW_MODE_WITH_CLICK_CAPTURE
    }

    public JCameraView(Context context) {
        this(context, null);
    }

    private void initView() {
        setWillNotDraw(false);
        View viewInflate = LayoutInflater.from(this.mContext).inflate(C6738R.layout.study_jcamera_camera_view, this);
        SurfaceView surfaceView = (SurfaceView) viewInflate.findViewById(C6738R.id.video_preview);
        this.mVideoView = surfaceView;
        surfaceView.setZOrderOnTop(true);
        this.mVideoView.setZOrderMediaOverlay(true);
        this.topView = (RelativeLayout) viewInflate.findViewById(C6738R.id.top_view);
        this.mIdCardOverlayView = viewInflate.findViewById(C6738R.id.id_card_overlay_view);
        this.mIdCardHorizontalOverlayView = viewInflate.findViewById(C6738R.id.id_card_overlay_view_horizontal);
        this.mIdCardOverlayView.setVisibility(4);
        this.mIdCardHorizontalOverlayView.setVisibility(4);
        this.mIdCardCover = (ImageView) viewInflate.findViewById(C6738R.id.iv_id_card_cover);
        this.mIdCardHorizontalCover = (ImageView) viewInflate.findViewById(C6738R.id.iv_id_card_cover_horizontal);
        this.mIdCardCoverHand = (ImageView) viewInflate.findViewById(C6738R.id.iv_id_card_cover_hand);
        this.mPhoto = (ImageView) viewInflate.findViewById(C6738R.id.image_photo);
        this.mSwitchCamera = (ImageView) viewInflate.findViewById(C6738R.id.image_switch);
        this.mSwitchView = viewInflate.findViewById(C6738R.id.switch_view);
        this.mIvHistoryView = (ImageView) viewInflate.findViewById(C6738R.id.image_history);
        this.mIvGallery = (ImageView) viewInflate.findViewById(C6738R.id.image_gallery);
        ImageView imageView = (ImageView) viewInflate.findViewById(C6738R.id.button_close);
        this.mCloseButton = imageView;
        imageView.setVisibility(8);
        this.mCloseButton.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.camera.JCameraView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                if (JCameraView.this.jCameraLisenter != null) {
                    JCameraView.this.jCameraLisenter.quit();
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        });
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = (int) (C6514d.m23592a(getContext(), this.topMargin) + this.statusBarHeight);
        this.topView.setLayoutParams(layoutParams);
        this.mSwitchCamera.setImageResource(this.iconSrc);
        CaptureLayout captureLayout = (CaptureLayout) viewInflate.findViewById(C6738R.id.capture_layout);
        this.mCaptureLayout = captureLayout;
        captureLayout.setDuration(this.duration);
        this.mFoucsView = (FoucsView) viewInflate.findViewById(C6738R.id.fouce_view);
        this.mVideoView.getHolder().addCallback(this);
        this.mVideoView.setZOrderOnTop(true);
        this.mVideoView.setZOrderMediaOverlay(true);
        this.mVideoView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.chaoxing.camera.JCameraView.2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                JCameraView.this.mVideoView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                JCameraView jCameraView = JCameraView.this;
                jCameraView.previewWidth = jCameraView.mVideoView.getWidth();
                JCameraView jCameraView2 = JCameraView.this;
                jCameraView2.previewHeight = jCameraView2.mVideoView.getHeight();
                C6335d.m22919d().m22986L().m23008u().mo22935D("surfaceView size: " + JCameraView.this.previewWidth + "x" + JCameraView.this.previewHeight);
                CameraInterface.getInstance().setPreviewWidth(JCameraView.this.previewWidth);
                CameraInterface.getInstance().setPreviewHeight(JCameraView.this.previewHeight);
            }
        });
        GlanceAndSelectImageView glanceAndSelectImageView = (GlanceAndSelectImageView) viewInflate.findViewById(C6738R.id.gsSelectView);
        this.selectImageView = glanceAndSelectImageView;
        glanceAndSelectImageView.setVisibility(8);
        GalleryRecyclerView galleryRecyclerView = (GalleryRecyclerView) viewInflate.findViewById(C6738R.id.multiple_views);
        this.mMultiView = galleryRecyclerView;
        galleryRecyclerView.setVisibility(8);
        TextView textView = (TextView) viewInflate.findViewById(C6738R.id.multiple_confirm);
        this.mTvMultiConfirm = textView;
        textView.setVisibility(8);
        this.rlBottonRoom = viewInflate.findViewById(C6738R.id.rlBottonRoom);
        this.mTvDuration = (TextView) viewInflate.findViewById(C6738R.id.tv_duration);
        this.mSwitchCamera.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.camera.JCameraView.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                if (JCameraView.this.mVideoView != null) {
                    JCameraView.this.machine.swtich(JCameraView.this.mVideoView.getHolder());
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        });
        this.mIvHistoryView.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.camera.JCameraView.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                if (JCameraView.this.jCameraLisenter != null) {
                    JCameraView.this.jCameraLisenter.openHistoryView();
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        });
        this.mIvGallery.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.camera.JCameraView.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                if (JCameraView.this.jCameraLisenter != null) {
                    JCameraView.this.jCameraLisenter.openGallery();
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        });
        this.mCaptureLayout.setCaptureLisenter(new CaptureListener() { // from class: com.chaoxing.camera.JCameraView.6
            @Override // com.chaoxing.camera.listener.CaptureListener
            public boolean hasAudioPermission() {
                if (JCameraView.this.jCameraLisenter != null) {
                    return JCameraView.this.jCameraLisenter.hasAudioPermission();
                }
                return false;
            }

            @Override // com.chaoxing.camera.listener.CaptureListener
            public void onCaptureModeChange(int i11) throws IllegalStateException {
                JCameraView.this.computeCaptureMode(i11);
            }

            @Override // com.chaoxing.camera.listener.CaptureListener
            public void onRecordTimeChange(long j11) {
                JCameraView.this.mTvDuration.setText(TimeFormatter.m31327f(j11, TimeFormatter.Format.TT, 3));
                JCameraView.this.mTvDuration.setVisibility(0);
            }

            @Override // com.chaoxing.camera.listener.CaptureListener
            public void onlyRecordToast() {
                if (JCameraView.this.errorLisenter != null) {
                    JCameraView.this.errorLisenter.singerOptartionToast();
                }
            }

            @Override // com.chaoxing.camera.listener.CaptureListener
            public void onlyTakePicturesToast() {
                if (JCameraView.this.errorLisenter != null) {
                    JCameraView.this.errorLisenter.singerOptartionToast();
                }
            }

            @Override // com.chaoxing.camera.listener.CaptureListener
            public void recordEnd(long j11) {
                JCameraView.this.machine.stopRecord(false, j11);
                if (JCameraView.this.showMode == CameraSupportType.SHOW_MODE_WITH_CLICK_CAPTURE.ordinal()) {
                    JCameraView.this.mCaptureLayout.showIndicator();
                    JCameraView.this.mTvDuration.setText("");
                    JCameraView.this.mCloseButton.setVisibility(0);
                }
            }

            @Override // com.chaoxing.camera.listener.CaptureListener
            public void recordError(final String str) {
                if (JCameraView.this.errorLisenter != null) {
                    JCameraView.this.post(new Runnable() { // from class: com.chaoxing.camera.JCameraView.6.1
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            JCameraView.this.errorLisenter.AudioPermissionError(str);
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    });
                }
            }

            @Override // com.chaoxing.camera.listener.CaptureListener
            public void recordShort(long j11) {
                JCameraView.this.machine.stopRecord(true, j11);
                JCameraView.this.mSwitchView.setVisibility(4);
                JCameraView.this.machine.capture();
            }

            @Override // com.chaoxing.camera.listener.CaptureListener
            public void recordStart() {
                JCameraView.this.mSwitchView.setVisibility(4);
                if (JCameraView.this.showMode == CameraSupportType.SHOW_MODE_WITH_CLICK_CAPTURE.ordinal()) {
                    JCameraView.this.mCaptureLayout.hideIndicator();
                    JCameraView.this.mCloseButton.setVisibility(8);
                }
                if (JCameraView.this.mVideoView != null) {
                    JCameraView.this.machine.record(JCameraView.this.mVideoView.getHolder().getSurface(), JCameraView.this.screenProp);
                }
            }

            @Override // com.chaoxing.camera.listener.CaptureListener
            public void recordZoom(float f11) {
                LogUtil.m24517i("recordZoom");
                JCameraView.this.machine.zoom(f11, 144);
            }

            @Override // com.chaoxing.camera.listener.CaptureListener
            public void takePictures() {
                if (!JCameraView.this.isMultiImagesMode() || JCameraView.this.mMultiView == null || JCameraView.this.mMultiView.getAllImage().size() < JCameraView.this.mMaxMultiImageSize) {
                    JCameraView.this.mSwitchView.setVisibility(4);
                    JCameraView.this.machine.capture();
                    return;
                }
                JCameraView.this.mCaptureLayout.resetCaptureLayout();
                C6518a.m23606k(JCameraView.this.getContext(), "最多连续拍摄" + JCameraView.this.mMaxMultiImageSize + "张").m23623s();
            }
        });
        this.mCaptureLayout.setTypeLisenter(new TypeListener() { // from class: com.chaoxing.camera.JCameraView.7
            @Override // com.chaoxing.camera.listener.TypeListener
            public void cancel() {
                JCameraView.this.isEditing = false;
                if (JCameraView.this.mVideoView != null) {
                    JCameraView.this.machine.cancle(JCameraView.this.mVideoView.getHolder());
                }
                JCameraView.this.selectImageView.setVisibility(8);
            }

            @Override // com.chaoxing.camera.listener.TypeListener
            public void confirm() {
                JCameraView.this.isEditing = false;
                JCameraView.this.machine.confirm();
            }

            @Override // com.chaoxing.camera.listener.TypeListener
            public void edit() {
                JCameraView.this.isEditing = true;
                if (JCameraView.this.jCameraLisenter != null) {
                    JCameraView.this.jCameraLisenter.editImage(JCameraView.this.captureBitmap);
                }
            }
        });
        this.mCaptureLayout.setReturnLisenter(new ReturnListener() { // from class: com.chaoxing.camera.JCameraView.8
            @Override // com.chaoxing.camera.listener.ReturnListener
            public void onReturn() {
                if (JCameraView.this.jCameraLisenter != null) {
                    JCameraView.this.jCameraLisenter.quit();
                }
            }
        });
        hideTagView();
    }

    @Override // com.chaoxing.camera.view.CameraView
    public void confirmState(int i11) throws IllegalStateException {
        if (i11 == 1) {
            this.mPhoto.setVisibility(4);
            if (this.jCameraLisenter != null) {
                if (this.showMode == CameraSupportType.SHOW_MODE_WITH_CAPTURE_MULTI_IMAGES.ordinal()) {
                    if (this.selectImageView.getAllImage().isEmpty()) {
                        this.jCameraLisenter.captureSuccess(this.captureBitmap);
                    } else {
                        this.jCameraLisenter.captureSuccess(this.selectImageView.getAllImage());
                    }
                } else if (this.showMode != CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_MULTI_IMAGES.ordinal() && this.showMode != CameraSupportType.SHOW_MODE_WITH_MULTI_IMAGES.ordinal() && this.showMode != CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_SCAN.ordinal() && this.showMode != CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_ERASE.ordinal()) {
                    this.jCameraLisenter.captureSuccess(this.captureBitmap);
                } else if (!this.mMultiView.getAllImage().isEmpty()) {
                    this.jCameraLisenter.captureSuccess((ArrayList<Uri>) this.mMultiView.getAllImage());
                }
            }
        } else if (i11 == 2) {
            if (this.shouldStopVideo) {
                stopVideo();
                SurfaceView surfaceView = this.mVideoView;
                if (surfaceView != null) {
                    surfaceView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                    this.machine.start(this.mVideoView.getHolder());
                }
            }
            JCameraListener jCameraListener = this.jCameraLisenter;
            if (jCameraListener != null) {
                jCameraListener.recordSuccess(this.videoUrl, this.firstFrame);
            }
        }
        this.mCaptureLayout.resetCaptureLayout();
    }

    @Override // com.chaoxing.camera.view.CameraView
    public boolean handlerFoucs(float f11, float f12) {
        try {
            if (this.rlBottonRoom == null || f12 > r1.getTop()) {
                return false;
            }
            this.mFoucsView.setVisibility(0);
            if (f11 < this.mFoucsView.getWidth() / 2) {
                f11 = this.mFoucsView.getWidth() / 2;
            }
            if (f11 > this.layout_width - (this.mFoucsView.getWidth() / 2)) {
                f11 = this.layout_width - (this.mFoucsView.getWidth() / 2);
            }
            if (f12 < this.mFoucsView.getWidth() / 2) {
                f12 = this.mFoucsView.getWidth() / 2;
            }
            if (f12 > this.rlBottonRoom.getTop() - (this.mFoucsView.getWidth() / 2)) {
                f12 = this.rlBottonRoom.getTop() - (this.mFoucsView.getWidth() / 2);
            }
            this.mFoucsView.setX(f11 - (r1.getWidth() / 2));
            this.mFoucsView.setY(f12 - (r5.getHeight() / 2));
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.mFoucsView, "scaleX", 1.0f, 0.6f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.mFoucsView, "scaleY", 1.0f, 0.6f);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.mFoucsView, "alpha", 1.0f, 0.3f, 1.0f, 0.3f, 1.0f, 0.3f, 1.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).before(objectAnimatorOfFloat3);
            animatorSet.setDuration(400L);
            animatorSet.start();
            return true;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return false;
        }
    }

    @Override // com.chaoxing.camera.view.CameraView
    public void resetState(int i11) throws IllegalStateException {
        SurfaceView surfaceView;
        if (i11 == 1) {
            CaptureLayout captureLayout = this.mCaptureLayout;
            if (captureLayout != null && captureLayout.getRecordMode() != 2) {
                this.mPhoto.setVisibility(4);
            }
        } else if (i11 == 2) {
            stopVideo();
            FileUtil.deleteFile(this.videoUrl);
            SurfaceView surfaceView2 = this.mVideoView;
            if (surfaceView2 != null) {
                surfaceView2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                this.machine.start(this.mVideoView.getHolder());
            }
        } else if (i11 == 4 && (surfaceView = this.mVideoView) != null) {
            surfaceView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        }
        this.mCaptureLayout.resetCaptureLayout();
        initMode();
        showSwitchButton();
    }

    public void setBitmap(Bitmap bitmap) {
        Bitmap bitmap2 = this.captureBitmap;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.captureBitmap = null;
        }
        this.captureBitmap = bitmap;
        this.mPhoto.setImageBitmap(bitmap);
        this.mPhoto.setBackgroundColor(-16777216);
        this.mPhoto.setVisibility(0);
        this.mPhoto.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.mCaptureLayout.startAlphaAnimation();
        this.mPhoto.postDelayed(new Runnable() { // from class: com.chaoxing.camera.JCameraView.11
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                JCameraView.this.mCaptureLayout.startTypeBtnAnimator(true);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, 200L);
    }

    public void setShowMode(int i11) {
        setShowMode(i11, 0);
    }

    public JCameraView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void changeShowStyleForState(int i11) {
        if (i11 == 257) {
            if (this.showMode == CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_MULTI_IMAGES.ordinal() || this.showMode == CameraSupportType.SHOW_MODE_WITH_MULTI_IMAGES.ordinal()) {
                this.mCaptureLayout.setTextWithAnimation(getResources().getString(C6738R.string.study_jcamera_multiple_photo), true);
            } else if (this.showMode == CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_ONLY.ordinal()) {
                this.mCaptureLayout.setTextWithAnimation(getResources().getString(C6738R.string.study_jcamera_photo_ocr), false);
            } else if (this.showMode == CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_SCAN.ordinal()) {
                this.mCaptureLayout.setTextWithAnimation(getResources().getString(C6738R.string.study_jcamera_photo_ocr_scan), false);
            } else if (this.showMode == CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_ERASE.ordinal()) {
                this.mCaptureLayout.setTextWithAnimation(getResources().getString(C6738R.string.study_jcamera_photo_ocr_erase), false);
            } else {
                this.mCaptureLayout.setTextWithAnimation(getResources().getString(C6738R.string.study_jcamera_photo_click), false);
            }
            this.mTvDuration.setVisibility(8);
            return;
        }
        if (i11 == 259) {
            this.mCaptureLayout.setTextWithAnimation(getResources().getString(C6738R.string.study_jcamera_photo_click), false);
            this.mTvDuration.setVisibility(0);
        } else if (i11 == 260) {
            this.mTvDuration.setVisibility(8);
            this.mCaptureLayout.setTextWithAnimation(getResources().getString(C6738R.string.study_jcamera_phone_video), false);
        } else if (i11 == 258) {
            this.mTvDuration.setVisibility(8);
            this.mCaptureLayout.setTextWithAnimation(getResources().getString(C6738R.string.study_jcamera_video), false);
        }
    }

    private String getImageFileNameByData() {
        return new SimpleDateFormat("yyyyMMdd HHmmss").format(new Date()) + C19747o.f72588d;
    }

    private void hideTagView() {
        new Thread(new Runnable() { // from class: com.chaoxing.camera.JCameraView.9
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                SystemClock.sleep(3000L);
                JCameraView.this.mCaptureLayout.post(new Runnable() { // from class: com.chaoxing.camera.JCameraView.9.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        JCameraView.this.mCaptureLayout.startAlphaAnimation();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }).start();
    }

    private void initData() {
        this.layout_width = ScreenUtils.getScreenWidth(this.mContext);
        this.machine = new CameraMachine(getContext(), this, this);
        this.statusBarHeight = C6515e.m23599d(this.mContext);
        CameraInterface.getInstance().setDisplayRotation(((Activity) getContext()).getWindowManager().getDefaultDisplay().getRotation());
    }

    private void initMode() {
        this.mPhoto.setVisibility(4);
        this.mTvDuration.setText("");
        this.mTvDuration.setVisibility(4);
        if (this.showMode == CameraSupportType.SHOW_MODE_WITH_CLICK_CAPTURE.ordinal() || this.showMode == CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_ONLY.ordinal() || this.showMode == CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR.ordinal() || this.showMode == CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_MULTI_IMAGES.ordinal() || this.showMode == CameraSupportType.SHOW_MODE_WITH_MULTI_IMAGES.ordinal() || this.showMode == CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_SCAN.ordinal() || this.showMode == CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_ERASE.ordinal()) {
            this.mCloseButton.setVisibility(0);
            this.mIdCardOverlayView.setVisibility(4);
            this.mIdCardHorizontalOverlayView.setVisibility(4);
            return;
        }
        if (this.showMode == CameraSupportType.SHOW_MODE_DEFAULT_ID_CARD_FRONT.ordinal()) {
            this.mCloseButton.setVisibility(0);
            this.mIdCardOverlayView.setVisibility(0);
            this.mIdCardCoverHand.setVisibility(8);
            this.mIdCardCover.setVisibility(0);
            this.mIdCardOverlayView.setBackgroundResource(C6738R.drawable.jcamera_shape_card_front);
            this.mIdCardCover.setImageResource(C6738R.drawable.jcamera_card_front);
            return;
        }
        if (this.showMode == CameraSupportType.SHOW_MODE_HORIZONTAL_ID_CARD_FRONT.ordinal()) {
            this.mCloseButton.setVisibility(0);
            this.mIdCardHorizontalOverlayView.setVisibility(0);
            this.mIdCardCoverHand.setVisibility(8);
            this.mIdCardHorizontalCover.setVisibility(0);
            this.mIdCardHorizontalOverlayView.setBackgroundResource(C6738R.drawable.jcamera_shape_card_front_horizontal);
            this.mIdCardHorizontalCover.setImageResource(C6738R.drawable.jcamera_card_front);
            return;
        }
        if (this.showMode != CameraSupportType.SHOW_MODE_DEFAULT_ID_CARD_HAND_HOLD.ordinal()) {
            this.mCloseButton.setVisibility(4);
            this.mIdCardOverlayView.setVisibility(4);
            this.mIdCardHorizontalOverlayView.setVisibility(4);
        } else {
            this.mCloseButton.setVisibility(0);
            this.mIdCardOverlayView.setVisibility(0);
            this.mIdCardCoverHand.setVisibility(0);
            this.mIdCardCover.setVisibility(8);
            this.mIdCardOverlayView.setBackgroundResource(C6738R.drawable.jcamera_shape_card_hand_hold);
            this.mIdCardCoverHand.setImageResource(C6738R.drawable.jcamera_card_hand_hold);
        }
    }

    private void initZoomGradient() {
        ZOOM_GRADIENT = (int) (Math.sqrt(Math.pow(ScreenUtils.getScreenHeight(this.mContext), 2.0d) + Math.pow(ScreenUtils.getScreenWidth(this.mContext), 2.0d)) / CameraInterface.getInstance().getMaxZoom());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isMultiImagesMode() {
        CaptureLayout captureLayout = this.mCaptureLayout;
        return captureLayout != null && captureLayout.getRecordMode() == 0;
    }

    private boolean modeIdCard() {
        return this.showMode == CameraSupportType.SHOW_MODE_DEFAULT_ID_CARD_FRONT.ordinal() || this.showMode == CameraSupportType.SHOW_MODE_HORIZONTAL_ID_CARD_FRONT.ordinal() || this.showMode == CameraSupportType.SHOW_MODE_DEFAULT_ID_CARD_HAND_HOLD.ordinal();
    }

    private void resetCamera() throws IllegalStateException {
        if (!this.isEditing) {
            resetState(4);
            this.mCaptureLayout.resetCaptureState();
        }
        CameraInterface.getInstance().registerSensorManager(this.mContext);
        CameraInterface.getInstance().setSwitchView(this.mSwitchCamera);
        if (this.isEditing || this.mVideoView == null) {
            return;
        }
        if (CameraInterface.getInstance().isCameraRelease() && this.mVideoView.getHolder().getSurface() != null) {
            CameraInterface.getInstance().doOpenCamera(this, this.cameraId == 1 ? CameraInterface.CAMERA_FRONT_POSITION : CameraInterface.CAMERA_POST_POSITION);
        }
        this.machine.start(this.mVideoView.getHolder());
    }

    private void setFocusViewWidthAnimation(float f11, float f12) {
        this.machine.foucs(f11, f12, new CameraInterface.FocusCallback() { // from class: com.chaoxing.camera.JCameraView.10
            @Override // com.chaoxing.camera.CameraInterface.FocusCallback
            public void focusSuccess() {
                JCameraView.this.mFoucsView.setVisibility(4);
            }
        });
    }

    private void updateConfirmText() {
        if (this.mMultiView.getAllImage().size() <= 0) {
            this.mTvMultiConfirm.setVisibility(8);
            return;
        }
        this.mTvMultiConfirm.setText("完成(" + this.mMultiView.getAllImage().size() + ")");
        this.mTvMultiConfirm.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateVideoViewSize(float f11, float f12) {
        if (f11 > f12) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) ((f12 / f11) * getWidth()));
            layoutParams.gravity = 17;
            SurfaceView surfaceView = this.mVideoView;
            if (surfaceView != null) {
                surfaceView.setLayoutParams(layoutParams);
            }
        }
    }

    @Override // com.chaoxing.camera.CameraInterface.CameraOpenOverCallback
    public void cameraHasOpened() {
        if (this.mVideoView != null) {
            CameraInterface.getInstance().doStartPreview(this.mVideoView.getHolder());
            initZoomGradient();
            setSuitableParams();
        }
    }

    public int getMaxMultiImageSize() {
        return this.mMaxMultiImageSize;
    }

    public int getMaxPreviewWith() {
        return this.maxPreviewWith;
    }

    public int getPreviewHeight() {
        return this.previewHeight;
    }

    public int getPreviewWidth() {
        return this.previewWidth;
    }

    public boolean isEditing() {
        return this.isEditing;
    }

    public void onPause() throws IllegalStateException {
        LogUtil.m24517i("JCameraView onPause");
        if (!this.isEditing) {
            stopVideo();
            resetState(1);
        }
        CameraInterface.getInstance().isPreview(false);
        CameraInterface.getInstance().unregisterSensorManager(this.mContext);
        CameraInterface.getInstance().doDestroyCamera();
        this.resumeCamera = false;
    }

    public void onResume() throws IllegalStateException {
        LogUtil.m24517i("JCameraView onResume");
        if (this.captureType == 1) {
            this.machine.onResume();
        }
        CaptureLayout captureLayout = this.mCaptureLayout;
        if (captureLayout != null && captureLayout.getRecordMode() == 2) {
            this.mPhoto.setVisibility(4);
        }
        resetCamera();
        this.resumeCamera = true;
    }

    @Override // com.chaoxing.camera.view.CameraView
    public void playVideo(Bitmap bitmap, final String str) {
        this.videoUrl = str;
        this.firstFrame = bitmap;
        if (this.recordType != 1) {
            new Thread(new Runnable() { // from class: com.chaoxing.camera.JCameraView.15
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                @RequiresApi(api = 16)
                public void run() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        if (JCameraView.this.mMediaPlayer == null) {
                            JCameraView.this.mMediaPlayer = new MediaPlayer();
                        } else {
                            JCameraView.this.mMediaPlayer.reset();
                        }
                        JCameraView.this.mMediaPlayer.setDataSource(str);
                        JCameraView.this.mMediaPlayer.setVideoScalingMode(1);
                        JCameraView.this.mMediaPlayer.setAudioStreamType(3);
                        JCameraView.this.mMediaPlayer.setOnVideoSizeChangedListener(new MediaPlayer.OnVideoSizeChangedListener() { // from class: com.chaoxing.camera.JCameraView.15.1
                            @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
                            public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i11, int i12) {
                                JCameraView.this.updateVideoViewSize(r1.mMediaPlayer.getVideoWidth(), JCameraView.this.mMediaPlayer.getVideoHeight());
                            }
                        });
                        JCameraView.this.mMediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.chaoxing.camera.JCameraView.15.2
                            @Override // android.media.MediaPlayer.OnPreparedListener
                            public void onPrepared(MediaPlayer mediaPlayer) throws IllegalStateException {
                                try {
                                    if (JCameraView.this.mVideoView != null) {
                                        JCameraView.this.mMediaPlayer.setSurface(JCameraView.this.mVideoView.getHolder().getSurface());
                                        JCameraView.this.mMediaPlayer.start();
                                    }
                                } catch (Exception e11) {
                                    e11.printStackTrace();
                                }
                            }
                        });
                        JCameraView.this.mMediaPlayer.setLooping(true);
                        JCameraView.this.mMediaPlayer.prepare();
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }).start();
            return;
        }
        JCameraListener jCameraListener = this.jCameraLisenter;
        if (jCameraListener != null) {
            jCameraListener.recordSuccess(str, bitmap);
        }
    }

    public void setCameraId(int i11) {
        this.cameraId = i11;
    }

    public void setCaptureType(int i11) {
        this.captureType = i11;
    }

    public void setDuration(int i11) {
        this.duration = i11;
        CaptureLayout captureLayout = this.mCaptureLayout;
        if (captureLayout != null) {
            captureLayout.setDuration(i11);
        }
    }

    public void setErrorLisenter(ErrorListener errorListener) {
        this.errorLisenter = errorListener;
        CameraInterface.getInstance().setErrorLinsenter(errorListener);
    }

    public void setIvHolderVisible(int i11) {
        this.mPhoto.setVisibility(i11);
    }

    public void setJCameraLisenter(JCameraListener jCameraListener) {
        this.jCameraLisenter = jCameraListener;
    }

    public void setMaxMultiImageSize(int i11) {
        this.mMaxMultiImageSize = i11;
    }

    public void setMaxPreviewWith(int i11) {
        this.maxPreviewWith = i11;
    }

    public void setRecordType(int i11) {
        this.recordType = i11;
    }

    public void setResumeCamera(boolean z11) {
        this.resumeCamera = z11;
    }

    public void setShouldStopVideo(boolean z11) {
        this.shouldStopVideo = z11;
    }

    public void setShowEditButton(boolean z11) {
        this.showEditButton = z11;
    }

    public void setShowMode(int i11, int i12) {
        setShowMode(i11, this.defaultFilePath, i12);
    }

    public void setSuitableParams() {
        if (this.previewWidth == 0 || this.previewHeight == 0 || CameraInterface.getInstance().getPreviewSize() == null) {
            return;
        }
        Size newRotatedPreviewSize = CameraInterface.getInstance().getNewRotatedPreviewSize();
        if (newRotatedPreviewSize != null && this.mVideoView.getWidth() == newRotatedPreviewSize.getWidth() && this.mVideoView.getHeight() == newRotatedPreviewSize.getHeight()) {
            return;
        }
        int i11 = this.previewWidth;
        int i12 = this.previewHeight;
        boolean zHasSwappedDimensions = CameraInterface.getInstance().hasSwappedDimensions(CameraInterface.getInstance().getCameraId(), ((Activity) getContext()).getWindowManager().getDefaultDisplay().getRotation());
        if (zHasSwappedDimensions) {
            i11 = this.previewHeight;
            i12 = this.previewWidth;
        }
        Size sizeCalcNewRotatedPreviewSize = CameraInterface.getInstance().calcNewRotatedPreviewSize(i11, i12, CameraInterface.getInstance().getPreviewSize());
        C6335d.m22919d().m22986L().m23008u().mo22935D("newRotatedPreviewSize: " + sizeCalcNewRotatedPreviewSize.getWidth() + "x" + sizeCalcNewRotatedPreviewSize.getHeight());
        CameraInterface.getInstance().setNewRotatedPreviewSize(sizeCalcNewRotatedPreviewSize);
        int width = sizeCalcNewRotatedPreviewSize.getWidth();
        int height = sizeCalcNewRotatedPreviewSize.getHeight();
        if (zHasSwappedDimensions) {
            width = sizeCalcNewRotatedPreviewSize.getHeight();
            height = sizeCalcNewRotatedPreviewSize.getWidth();
        }
        ViewGroup.LayoutParams layoutParams = this.mVideoView.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(width, height);
        } else {
            layoutParams.width = width;
            layoutParams.height = height;
        }
        this.mVideoView.setLayoutParams(layoutParams);
    }

    @Override // com.chaoxing.camera.view.CameraView
    public void setTip(String str) {
        this.mCaptureLayout.setTip(str);
    }

    @Override // com.chaoxing.camera.view.CameraView
    public void showPicture(Bitmap bitmap, boolean z11, int i11) throws IllegalStateException {
        CaptureLayout captureLayout = this.mCaptureLayout;
        if (captureLayout != null && captureLayout.getRecordMode() == 2) {
            this.jCameraLisenter.onCaptureOcr(bitmap, z11, i11);
            return;
        }
        if (this.captureType == 1 && this.mCaptureLayout.getRecordMode() == 1) {
            this.jCameraLisenter.onQuickCapture(bitmap);
            return;
        }
        if (this.captureType == 2 && this.mCaptureLayout.getRecordMode() == 1) {
            this.jCameraLisenter.captureSuccess(bitmap);
            return;
        }
        ImageView imageView = this.mPhoto;
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        imageView.setScaleType(scaleType);
        this.captureBitmap = bitmap;
        CameraInterface.getInstance().doStopPreview();
        this.mPhoto.setBackgroundColor(0);
        this.mPhoto.setVisibility(0);
        if (z11) {
            ImageView imageView2 = this.mPhoto;
            if (z11) {
                scaleType = ImageView.ScaleType.FIT_XY;
            }
            imageView2.setScaleType(scaleType);
        }
        this.mPhoto.setImageBitmap(null);
        if (this.showMode == CameraSupportType.SHOW_MODE_WITH_CAPTURE_MULTI_IMAGES.ordinal()) {
            this.mCaptureLayout.startAlphaAnimation();
            this.mCaptureLayout.startTypeBtnAnimator(this.showEditButton);
            String str = this.saveImageTempPath + getImageFileNameByData();
            if (!Utils.saveBitmap(bitmap, str, Bitmap.CompressFormat.JPEG, 80)) {
                C6518a.m23606k(this.mContext, Constants.MSG_UNKNOWN_ERROR).m23623s();
                return;
            } else {
                this.selectImageView.setVisibility(0);
                this.selectImageView.addImage(Uri.fromFile(new File(str)));
                return;
            }
        }
        CaptureLayout captureLayout2 = this.mCaptureLayout;
        if (captureLayout2 == null || captureLayout2.getRecordMode() != 0 || (this.showMode != CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_MULTI_IMAGES.ordinal() && this.showMode != CameraSupportType.SHOW_MODE_WITH_MULTI_IMAGES.ordinal() && this.showMode != CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_SCAN.ordinal() && this.showMode != CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_ERASE.ordinal())) {
            if (!modeIdCard()) {
                this.mCaptureLayout.startAlphaAnimation();
                this.mCaptureLayout.startTypeBtnAnimator(this.showEditButton);
                return;
            }
            this.mCaptureLayout.startAlphaAnimation();
            this.mCaptureLayout.startTypeBtnAnimator(this.showEditButton);
            this.selectImageView.setVisibility(8);
            this.mMultiView.setVisibility(8);
            this.mTvMultiConfirm.setVisibility(8);
            this.mIdCardOverlayView.setVisibility(4);
            this.mIdCardHorizontalOverlayView.setVisibility(4);
            return;
        }
        this.selectImageView.setVisibility(8);
        String str2 = this.saveImageTempPath + getImageFileNameByData();
        if (Utils.saveBitmap(bitmap, str2, Bitmap.CompressFormat.JPEG, 80)) {
            this.mMultiView.setVisibility(0);
            this.mTvMultiConfirm.setVisibility(0);
            this.mMultiView.setMaxPic(3);
            this.mMultiView.addImage(Uri.fromFile(new File(str2)));
            updateConfirmText();
            this.mTvMultiConfirm.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.camera.JCameraView.13
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    NBSActionInstrumentation.onClickEventEnter(view);
                    if (JCameraView.this.jCameraLisenter != null) {
                        JCameraView.this.jCameraLisenter.onCaptureMultipleImages(JCameraView.this.mMultiView.getAllImage());
                    }
                    NBSActionInstrumentation.onClickEventExit();
                }
            });
            this.mMultiView.setOnRvClickListener(new GalleryRecyclerView.OnRvClickListener() { // from class: com.chaoxing.camera.JCameraView.14
                @Override // com.chaoxing.camera.view.GalleryRecyclerView.OnRvClickListener
                public void onClick() {
                    if (JCameraView.this.jCameraLisenter != null) {
                        JCameraView.this.jCameraLisenter.openPreviewActivity(JCameraView.this.mMultiView.getAllImage());
                    }
                }
            });
        } else {
            C6518a.m23606k(this.mContext, Constants.MSG_UNKNOWN_ERROR).m23623s();
        }
        onResume();
    }

    @Override // com.chaoxing.camera.view.CameraView
    public void startPreviewCallback() {
        LogUtil.m24517i("startPreviewCallback");
        handlerFoucs(this.mFoucsView.getWidth() / 2, this.mFoucsView.getHeight() / 2);
    }

    @Override // com.chaoxing.camera.view.CameraView
    public void stopVideo() throws IllegalStateException {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
            return;
        }
        this.mMediaPlayer.stop();
        this.mMediaPlayer.release();
        this.mMediaPlayer = null;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i11, int i12, int i13) {
        LogUtil.m24517i("JCameraView SurfaceChange");
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        LogUtil.m24517i("JCameraView SurfaceCreated");
        CameraInterface.getInstance().doOpenCamera(this, this.cameraId == 1 ? CameraInterface.CAMERA_FRONT_POSITION : CameraInterface.CAMERA_POST_POSITION);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        LogUtil.m24517i("JCameraView SurfaceDestroyed");
    }

    @Override // com.chaoxing.camera.view.CameraView
    public void takePictureError() {
        ErrorListener errorListener = this.errorLisenter;
        if (errorListener != null) {
            errorListener.onError();
        }
    }

    public void updateImageList(List<Uri> list) {
        GalleryRecyclerView galleryRecyclerView = this.mMultiView;
        if (galleryRecyclerView != null) {
            galleryRecyclerView.updateImages(list);
            updateConfirmText();
        }
    }

    public JCameraView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.captureType = 0;
        this.recordType = 0;
        this.cameraId = 0;
        this.screenProp = 0.0f;
        this.iconSize = 0;
        this.topMargin = 0;
        this.iconSrc = 0;
        this.duration = 0;
        this.firstTouch = true;
        this.firstTouchLength = 0.0f;
        this.showMode = CameraSupportType.SHOW_MODE_DEFAULT.ordinal();
        this.mMaxMultiImageSize = 20;
        this.shouldStopVideo = true;
        this.isEditing = false;
        this.showEditButton = true;
        this.resumeCamera = true;
        this.firstTips = false;
        this.mContext = context;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.mContext.getExternalCacheDir().getAbsolutePath());
        String str = File.separator;
        sb2.append(str);
        sb2.append("tempImages");
        sb2.append(str);
        this.defaultFilePath = sb2.toString();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C6738R.styleable.study_jcamera_JCameraView, i11, 0);
        this.iconSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C6738R.styleable.study_jcamera_JCameraView_study_jcamera_iconSize, (int) TypedValue.applyDimension(2, 35.0f, getResources().getDisplayMetrics()));
        this.topMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(C6738R.styleable.study_jcamera_JCameraView_study_jcamera_topMargin, (int) TypedValue.applyDimension(2, 0.0f, getResources().getDisplayMetrics()));
        this.iconSrc = typedArrayObtainStyledAttributes.getResourceId(C6738R.styleable.study_jcamera_JCameraView_study_jcamera_iconSrc, C6738R.drawable.study_jcamera_ic_sync_black_24dp);
        this.duration = typedArrayObtainStyledAttributes.getInteger(C6738R.styleable.study_jcamera_JCameraView_study_jcamera_duration_max, 10000);
        typedArrayObtainStyledAttributes.recycle();
        initData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void computeCaptureMode(int i11) throws IllegalStateException {
        resetCamera();
        GalleryRecyclerView galleryRecyclerView = this.mMultiView;
        if (galleryRecyclerView != null) {
            galleryRecyclerView.clearImageList();
        }
        if (i11 == 1) {
            this.mTvMultiConfirm.setVisibility(8);
            this.mMultiView.setVisibility(8);
            this.selectImageView.setVisibility(8);
            initMode();
            return;
        }
        if (i11 == 2) {
            this.mTvMultiConfirm.setVisibility(8);
            this.mMultiView.setVisibility(8);
            this.selectImageView.setVisibility(8);
            this.mIdCardOverlayView.setVisibility(4);
            this.mIdCardHorizontalOverlayView.setVisibility(4);
            return;
        }
        if (i11 == 0) {
            if (!this.firstTips) {
                changeShowStyleForState(257);
                this.firstTips = true;
            }
            this.selectImageView.setVisibility(8);
            this.mIdCardOverlayView.setVisibility(4);
            this.mIdCardHorizontalOverlayView.setVisibility(4);
            GalleryRecyclerView galleryRecyclerView2 = this.mMultiView;
            if (galleryRecyclerView2 != null && galleryRecyclerView2.getAllImage().size() > 0) {
                this.mTvMultiConfirm.setVisibility(0);
                this.mMultiView.setVisibility(0);
            } else {
                this.mTvMultiConfirm.setVisibility(8);
                this.mMultiView.setVisibility(8);
            }
        }
    }

    public void doInitView() {
        initView();
        requestLayout();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        SurfaceView surfaceView = this.mVideoView;
        if (surfaceView != null) {
            float measuredWidth = surfaceView.getMeasuredWidth();
            float measuredHeight = this.mVideoView.getMeasuredHeight();
            this.screenProp = measuredHeight / measuredWidth;
            Log.i(TAG, "screenSize: width:" + measuredWidth + "    height:" + measuredHeight);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    if (motionEvent.getPointerCount() == 1) {
                        this.firstTouch = true;
                    }
                    if (motionEvent.getPointerCount() == 2) {
                        float x11 = motionEvent.getX(0);
                        float y11 = motionEvent.getY(0);
                        float fSqrt = (float) Math.sqrt(Math.pow(x11 - motionEvent.getX(1), 2.0d) + Math.pow(y11 - motionEvent.getY(1), 2.0d));
                        if (this.firstTouch) {
                            this.firstTouchLength = fSqrt;
                            this.firstTouch = false;
                        }
                        float f11 = this.firstTouchLength;
                        if (((int) (fSqrt - f11)) / ZOOM_GRADIENT != 0) {
                            this.firstTouch = true;
                            this.machine.zoom(fSqrt - f11, 145);
                        }
                    }
                }
            } else {
                this.firstTouch = true;
            }
        } else {
            if (motionEvent.getPointerCount() == 1) {
                setFocusViewWidthAnimation(motionEvent.getX(), motionEvent.getY());
            }
            if (motionEvent.getPointerCount() == 2) {
                Log.i("CJT", "ACTION_DOWN = 2");
            }
        }
        return true;
    }

    public void setFeatures(int i11) {
        changeShowStyleForState(i11);
        this.mCaptureLayout.setButtonFeatures(i11);
    }

    public void setMediaQuality(int i11) {
        CameraInterface.getInstance().setMediaQuality(i11);
    }

    public void setSaveVideoPath(String str) {
        CameraInterface.getInstance().setSaveVideoPath(str);
    }

    public void setShowMode(int i11, String str, int i12) {
        this.showMode = i11;
        this.saveImageTempPath = str;
        this.selectImageView.setMaxCount(i12);
        CaptureLayout captureLayout = this.mCaptureLayout;
        if (captureLayout != null) {
            captureLayout.setShowMode(i11);
        }
        initMode();
        showSwitchButton();
    }

    public void showSwitchButton() {
        if (modeIdCard()) {
            this.mSwitchView.setVisibility(4);
            return;
        }
        int i11 = this.showMode;
        CameraSupportType cameraSupportType = CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_ONLY;
        if (i11 != cameraSupportType.ordinal() && this.showMode != CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_SCAN.ordinal() && this.showMode != CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_ERASE.ordinal()) {
            this.mIvHistoryView.setVisibility(8);
            this.mIvGallery.setVisibility(8);
            this.mSwitchCamera.setVisibility(0);
            this.mSwitchView.setVisibility(0);
            return;
        }
        this.mSwitchView.setVisibility(0);
        this.mIvGallery.setVisibility(0);
        this.mSwitchCamera.setVisibility(0);
        if (this.showMode == cameraSupportType.ordinal()) {
            this.mIvHistoryView.setVisibility(8);
        } else {
            this.mIvHistoryView.setVisibility(0);
        }
    }

    public void setBitmap(Bitmap bitmap, ImageView.ScaleType scaleType) {
        Bitmap bitmap2 = this.captureBitmap;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.captureBitmap = null;
        }
        this.captureBitmap = bitmap;
        this.mPhoto.setImageBitmap(bitmap);
        this.mPhoto.setBackgroundColor(-16777216);
        this.mPhoto.setVisibility(0);
        this.mPhoto.setScaleType(scaleType);
        this.mCaptureLayout.startAlphaAnimation();
        this.mPhoto.postDelayed(new Runnable() { // from class: com.chaoxing.camera.JCameraView.12
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                JCameraView.this.mCaptureLayout.startTypeBtnAnimator(true);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, 200L);
    }

    public void onPhoneStateChange(boolean z11) {
    }
}
