package com.chaoxing.camera;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.camera.JCameraView;
import com.chaoxing.camera.listener.CaptureListener;
import com.chaoxing.camera.listener.ReturnListener;
import com.chaoxing.camera.listener.TypeListener;
import com.chaoxing.camera.util.Utils;
import com.chaoxing.camera.view.ScrollerSelectIndication;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CaptureLayout extends RelativeLayout {
    public static final int CAPTURE_OCR = 2;
    private static final int FLING_MIN_DISTANCE_SWITCH_MODE = 20;
    public static final int TAKE_MULTIPLE_PICTURES = 0;
    public static final int TAKE_PICTURE = 1;
    private ImageView btnBack;
    private ImageView btnCancel;
    private ImageView btnConfim;
    private View btnEdit;
    private CaptureButton btn_capture;
    private int button_size;
    private CaptureListener captureLisenter;
    private boolean isFirst;
    private int layout_height;
    private int layout_width;
    private ScrollerSelectIndication mIndicator;
    private int mRecordMode;
    private View mRecordModeView;
    private TextView mTvMultiPicture;
    private TextView mTvOcr;
    private TextView mTvRecordVideo;
    private TextView mTvTakePicture;
    private ScrollerSelectIndication.OnScrollerListener onScrollListener;
    private int originalButtonState;
    private ReturnListener returnListener;
    private View rlCancel;
    private View rlEdit;
    private boolean showEditBtn;
    private int showMode;
    boolean showTips;
    private TextView txt_tip;
    private TypeListener typeLisenter;

    public CaptureLayout(Context context) {
        this(context, null);
    }

    private void initView(Context context) {
        setWillNotDraw(false);
        View viewInflate = LayoutInflater.from(context).inflate(C6738R.layout.study_jcamera_layout_capture, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(C6738R.id.record_mode_layout);
        this.mRecordModeView = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.mIndicator = (ScrollerSelectIndication) viewInflate.findViewById(C6738R.id.indicator);
        this.mTvMultiPicture = (TextView) viewInflate.findViewById(C6738R.id.record_multiple_picture);
        this.mTvTakePicture = (TextView) viewInflate.findViewById(C6738R.id.record_mode_take_picture);
        this.mTvRecordVideo = (TextView) viewInflate.findViewById(C6738R.id.record_mode_video_recorde);
        this.mTvOcr = (TextView) viewInflate.findViewById(C6738R.id.record_mode_capture_ocr);
        this.mIndicator.setOnPageSelectListener(this.onScrollListener);
        this.btn_capture = (CaptureButton) viewInflate.findViewById(C6738R.id.captureBtn);
        setButtonCancelStyle(this.showMode);
        this.btn_capture.setCaptureLisenter(new CaptureListener() { // from class: com.chaoxing.camera.CaptureLayout.1
            @Override // com.chaoxing.camera.listener.CaptureListener
            public boolean hasAudioPermission() {
                if (CaptureLayout.this.captureLisenter != null) {
                    return CaptureLayout.this.captureLisenter.hasAudioPermission();
                }
                return false;
            }

            @Override // com.chaoxing.camera.listener.CaptureListener
            public void onCaptureModeChange(int i11) {
                if (CaptureLayout.this.captureLisenter != null) {
                    CaptureLayout.this.captureLisenter.onCaptureModeChange(i11);
                }
            }

            @Override // com.chaoxing.camera.listener.CaptureListener
            public void onRecordTimeChange(long j11) {
                if (CaptureLayout.this.captureLisenter != null) {
                    CaptureLayout.this.captureLisenter.onRecordTimeChange(j11);
                }
            }

            @Override // com.chaoxing.camera.listener.CaptureListener
            public void onlyRecordToast() {
                if (CaptureLayout.this.captureLisenter != null) {
                    CaptureLayout.this.captureLisenter.onlyRecordToast();
                }
            }

            @Override // com.chaoxing.camera.listener.CaptureListener
            public void onlyTakePicturesToast() {
                if (CaptureLayout.this.captureLisenter != null) {
                    CaptureLayout.this.captureLisenter.onlyTakePicturesToast();
                }
            }

            @Override // com.chaoxing.camera.listener.CaptureListener
            public void recordEnd(long j11) {
                if (CaptureLayout.this.captureLisenter != null) {
                    CaptureLayout.this.captureLisenter.recordEnd(j11);
                }
                CaptureLayout.this.startAlphaAnimation();
                CaptureLayout.this.startTypeBtnAnimator(false);
            }

            @Override // com.chaoxing.camera.listener.CaptureListener
            public void recordError(String str) {
                if (CaptureLayout.this.captureLisenter != null) {
                    CaptureLayout.this.captureLisenter.recordError(str);
                }
            }

            @Override // com.chaoxing.camera.listener.CaptureListener
            public void recordShort(long j11) {
                if (CaptureLayout.this.captureLisenter != null) {
                    CaptureLayout.this.captureLisenter.recordShort(j11);
                }
                CaptureLayout.this.startAlphaAnimation();
            }

            @Override // com.chaoxing.camera.listener.CaptureListener
            public void recordStart() {
                if (CaptureLayout.this.captureLisenter != null) {
                    CaptureLayout.this.captureLisenter.recordStart();
                }
                CaptureLayout.this.startAlphaAnimation();
            }

            @Override // com.chaoxing.camera.listener.CaptureListener
            public void recordZoom(float f11) {
                if (CaptureLayout.this.captureLisenter != null) {
                    CaptureLayout.this.captureLisenter.recordZoom(f11);
                }
            }

            @Override // com.chaoxing.camera.listener.CaptureListener
            public void takePictures() {
                if (CaptureLayout.this.captureLisenter != null) {
                    CaptureLayout.this.captureLisenter.takePictures();
                }
            }
        });
        this.btnCancel = (ImageView) viewInflate.findViewById(C6738R.id.btnCancle);
        this.rlCancel = viewInflate.findViewById(C6738R.id.rlCancel);
        this.rlEdit = viewInflate.findViewById(C6738R.id.rlEdit);
        ImageView imageView = (ImageView) viewInflate.findViewById(C6738R.id.btnBack);
        this.btnBack = imageView;
        imageView.setImageResource(C6738R.drawable.study_jcamera_icon_camera_back);
        this.btnBack.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.camera.CaptureLayout.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                if (Utils.isFastClick(300L)) {
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                if (CaptureLayout.this.captureLisenter != null && CaptureLayout.this.returnListener != null) {
                    CaptureLayout.this.returnListener.onReturn();
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        });
        setButtonCancelStyle(JCameraView.CameraSupportType.SHOW_MODE_DEFAULT.ordinal());
        this.rlCancel.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.camera.CaptureLayout.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                if (Utils.isFastClick(300L)) {
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                if (CaptureLayout.this.typeLisenter != null) {
                    CaptureLayout.this.typeLisenter.cancel();
                }
                CaptureLayout.this.startAlphaAnimation();
                NBSActionInstrumentation.onClickEventExit();
            }
        });
        ImageView imageView2 = (ImageView) viewInflate.findViewById(C6738R.id.btnSure);
        this.btnConfim = imageView2;
        imageView2.setImageResource(C6738R.drawable.study_jcamera_icon_camera_sure);
        this.btnConfim.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.camera.CaptureLayout.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                if (Utils.isFastClick(300L)) {
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                if (CaptureLayout.this.typeLisenter != null) {
                    CaptureLayout.this.typeLisenter.confirm();
                }
                CaptureLayout.this.startAlphaAnimation();
                NBSActionInstrumentation.onClickEventExit();
            }
        });
        this.btnEdit = viewInflate.findViewById(C6738R.id.btnEdit);
        this.rlEdit.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.camera.CaptureLayout.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                if (Utils.isFastClick(300L)) {
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                if (CaptureLayout.this.typeLisenter != null) {
                    CaptureLayout.this.typeLisenter.edit();
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        });
        this.txt_tip = (TextView) viewInflate.findViewById(C6738R.id.tvTag);
        addView(viewInflate);
    }

    public CaptureLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void compactMode() {
        if (this.showMode == JCameraView.CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR.ordinal()) {
            this.mIndicator.setVisibility(0);
            this.mIndicator.setCurrentPosition(0);
            this.mTvMultiPicture.setVisibility(8);
            this.mTvTakePicture.setVisibility(0);
            this.mTvRecordVideo.setVisibility(8);
            this.mTvOcr.setVisibility(0);
            return;
        }
        if (this.showMode == JCameraView.CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_SCAN.ordinal() || this.showMode == JCameraView.CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_ERASE.ordinal()) {
            this.mIndicator.setVisibility(8);
            this.mTvMultiPicture.setVisibility(8);
            this.mTvTakePicture.setVisibility(0);
            this.mTvRecordVideo.setVisibility(8);
            this.mTvOcr.setVisibility(8);
            this.mRecordMode = 0;
            return;
        }
        if (this.showMode == JCameraView.CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_ONLY.ordinal()) {
            this.mIndicator.setVisibility(8);
            this.mTvMultiPicture.setVisibility(8);
            this.mTvTakePicture.setVisibility(0);
            this.mTvRecordVideo.setVisibility(8);
            this.mTvOcr.setVisibility(0);
            this.mRecordMode = 2;
            return;
        }
        if (this.showMode == JCameraView.CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_MULTI_IMAGES.ordinal()) {
            this.mIndicator.setCurrentPosition(1);
            this.mIndicator.setVisibility(0);
            this.mTvMultiPicture.setVisibility(0);
            this.mTvTakePicture.setVisibility(0);
            this.mTvRecordVideo.setVisibility(8);
            this.mTvOcr.setVisibility(0);
            return;
        }
        if (this.showMode == JCameraView.CameraSupportType.SHOW_MODE_WITH_CLICK_CAPTURE.ordinal()) {
            this.mIndicator.setCurrentPosition(0);
            this.mIndicator.setVisibility(0);
            this.mTvMultiPicture.setVisibility(8);
            this.mTvTakePicture.setVisibility(0);
            this.mTvRecordVideo.setVisibility(0);
            this.mTvOcr.setVisibility(8);
            return;
        }
        if (this.showMode == JCameraView.CameraSupportType.SHOW_MODE_WITH_MULTI_IMAGES.ordinal()) {
            this.mRecordMode = 0;
            this.mTvMultiPicture.setVisibility(8);
            this.mTvTakePicture.setVisibility(8);
            this.mTvOcr.setVisibility(8);
            this.mTvRecordVideo.setVisibility(8);
            this.mIndicator.setVisibility(8);
            return;
        }
        setButtonFeatures(this.originalButtonState);
        this.mTvMultiPicture.setVisibility(8);
        this.mTvTakePicture.setVisibility(8);
        this.mTvOcr.setVisibility(8);
        this.mTvRecordVideo.setVisibility(8);
        this.mIndicator.setVisibility(8);
    }

    private void setButtonCancelStyle(int i11) {
        if (this.btnCancel == null) {
            return;
        }
        if (i11 == JCameraView.CameraSupportType.SHOW_MODE_WITH_CLICK_CAPTURE.ordinal() || i11 == JCameraView.CameraSupportType.SHOW_MODE_DEFAULT.ordinal()) {
            this.rlCancel.setVisibility(0);
            this.btnBack.setVisibility(0);
            this.mRecordModeView.setVisibility(8);
            this.btnCancel.setImageResource(C6738R.drawable.study_jcamera_icon_camera_cancle_default);
            return;
        }
        if (i11 == JCameraView.CameraSupportType.SHOW_MODE_DEFAULT_ID_CARD_FRONT.ordinal() || i11 == JCameraView.CameraSupportType.SHOW_MODE_HORIZONTAL_ID_CARD_FRONT.ordinal() || i11 == JCameraView.CameraSupportType.SHOW_MODE_DEFAULT_ID_CARD_HAND_HOLD.ordinal()) {
            this.rlCancel.setVisibility(8);
            this.btnBack.setVisibility(8);
            this.mRecordModeView.setVisibility(8);
            this.btnCancel.setImageResource(C6738R.drawable.study_jcamera_icon_camera_cancle_default);
            return;
        }
        if (i11 == JCameraView.CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR.ordinal() || i11 == JCameraView.CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_MULTI_IMAGES.ordinal() || i11 == JCameraView.CameraSupportType.SHOW_MODE_WITH_MULTI_IMAGES.ordinal()) {
            this.rlCancel.setVisibility(0);
            this.btnBack.setVisibility(8);
            this.mRecordModeView.setVisibility(0);
        } else if (i11 == JCameraView.CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_ONLY.ordinal() || i11 == JCameraView.CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_SCAN.ordinal() || i11 == JCameraView.CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_ERASE.ordinal()) {
            this.rlCancel.setVisibility(8);
            this.btnBack.setVisibility(8);
            this.mRecordModeView.setVisibility(4);
        } else {
            this.rlCancel.setVisibility(0);
            this.mRecordModeView.setVisibility(8);
            this.btnBack.setVisibility(0);
            this.btnCancel.setImageResource(C6738R.drawable.study_jcamera_icon_camera_cancle);
        }
    }

    public int getRecordMode() {
        return this.mRecordMode;
    }

    public void hideIndicator() {
        this.mRecordModeView.setVisibility(4);
    }

    public void initEvent() {
        this.rlCancel.setVisibility(4);
        this.btnConfim.setVisibility(4);
        this.rlEdit.setVisibility(4);
    }

    public void resetCaptureLayout() {
        this.btn_capture.resetState();
        this.rlCancel.setVisibility(4);
        this.btnConfim.setVisibility(4);
        this.rlEdit.setVisibility(4);
        this.btn_capture.setVisibility(0);
        if (this.showMode == JCameraView.CameraSupportType.SHOW_MODE_DEFAULT.ordinal()) {
            this.rlCancel.setVisibility(4);
            this.btnBack.setVisibility(0);
            this.mRecordModeView.setVisibility(4);
            return;
        }
        if (this.showMode == JCameraView.CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR.ordinal() || this.showMode == JCameraView.CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_MULTI_IMAGES.ordinal() || this.showMode == JCameraView.CameraSupportType.SHOW_MODE_WITH_CLICK_CAPTURE.ordinal()) {
            this.rlCancel.setVisibility(4);
            this.btnBack.setVisibility(8);
            this.mRecordModeView.setVisibility(0);
            return;
        }
        if (this.showMode == JCameraView.CameraSupportType.SHOW_MODE_DEFAULT_ID_CARD_FRONT.ordinal() || this.showMode == JCameraView.CameraSupportType.SHOW_MODE_HORIZONTAL_ID_CARD_FRONT.ordinal() || this.showMode == JCameraView.CameraSupportType.SHOW_MODE_DEFAULT_ID_CARD_HAND_HOLD.ordinal()) {
            this.rlCancel.setVisibility(4);
            this.btnBack.setVisibility(8);
            this.mRecordModeView.setVisibility(4);
            return;
        }
        if (this.showMode == JCameraView.CameraSupportType.SHOW_MODE_WITH_MULTI_IMAGES.ordinal()) {
            this.rlCancel.setVisibility(4);
            this.btnBack.setVisibility(8);
            this.mRecordModeView.setVisibility(8);
            return;
        }
        if (this.showMode == JCameraView.CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_ONLY.ordinal()) {
            this.rlCancel.setVisibility(4);
            this.btnBack.setVisibility(8);
            this.mRecordModeView.setVisibility(4);
            this.mRecordMode = 2;
            return;
        }
        if (this.showMode != JCameraView.CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_SCAN.ordinal() && this.showMode != JCameraView.CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_ERASE.ordinal()) {
            this.rlCancel.setVisibility(4);
            this.btnBack.setVisibility(0);
            this.mRecordModeView.setVisibility(4);
        } else {
            this.rlCancel.setVisibility(4);
            this.btnBack.setVisibility(8);
            this.mRecordModeView.setVisibility(4);
            this.mRecordMode = 0;
        }
    }

    public void resetCaptureState() {
        this.btn_capture.resetCaptureState();
    }

    public void setButtonFeatures(int i11) {
        this.originalButtonState = i11;
        Log.d("buttonState", this.originalButtonState + "");
        Log.d("buttonState_both", "260");
        Log.d("buttonState_picture", "257");
        Log.d("buttonState_video", "258");
        this.btn_capture.setButtonFeatures(i11);
    }

    public void setCaptureLisenter(CaptureListener captureListener) {
        this.captureLisenter = captureListener;
    }

    public void setDuration(int i11) {
        this.btn_capture.setDuration(i11);
    }

    public void setReturnLisenter(ReturnListener returnListener) {
        this.returnListener = returnListener;
    }

    public void setShowMode(int i11) {
        this.showMode = i11;
        setButtonCancelStyle(i11);
        compactMode();
    }

    public void setTextWithAnimation(String str, boolean z11) {
        this.txt_tip.setText(str);
        if (z11) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.txt_tip, "alpha", 0.0f, 1.0f, 1.0f, 0.0f);
            objectAnimatorOfFloat.setDuration(2500L);
            objectAnimatorOfFloat.start();
        }
    }

    public void setTip(String str) {
        this.txt_tip.setText(str);
    }

    public void setTypeLisenter(TypeListener typeListener) {
        this.typeLisenter = typeListener;
    }

    public void showIndicator() {
        this.mRecordModeView.setVisibility(0);
    }

    public void showTip() {
        this.txt_tip.setVisibility(0);
    }

    public void startAlphaAnimation() {
        if (this.isFirst) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.txt_tip, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat.setDuration(500L);
            objectAnimatorOfFloat.start();
            this.isFirst = false;
        }
    }

    public void startTypeBtnAnimator(boolean z11) {
        this.btn_capture.setVisibility(4);
        this.btnBack.setVisibility(4);
        this.rlCancel.setVisibility(0);
        this.btnConfim.setVisibility(0);
        this.mRecordModeView.setVisibility(8);
        this.rlCancel.setClickable(true);
        this.btnConfim.setClickable(true);
        if (z11) {
            this.rlEdit.setVisibility(0);
        } else {
            this.rlEdit.setVisibility(4);
        }
    }

    public CaptureLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.showMode = JCameraView.CameraSupportType.SHOW_MODE_DEFAULT.ordinal();
        this.isFirst = true;
        this.showEditBtn = true;
        this.mRecordMode = 1;
        this.originalButtonState = 257;
        this.showTips = false;
        this.onScrollListener = new ScrollerSelectIndication.OnScrollerListener() { // from class: com.chaoxing.camera.CaptureLayout.6
            @Override // com.chaoxing.camera.view.ScrollerSelectIndication.OnScrollerListener
            public void onPageSelect(String str) {
                if (Objects.equals(CaptureLayout.this.getContext().getString(C6738R.string.study_jcamera_multiple_picture), str)) {
                    CaptureLayout.this.btn_capture.setButtonFeatures(257);
                    CaptureLayout.this.mRecordMode = 0;
                } else if (Objects.equals(CaptureLayout.this.getContext().getString(C6738R.string.study_jcamera_take_picture), str)) {
                    if (CaptureLayout.this.showMode == JCameraView.CameraSupportType.SHOW_MODE_WITH_CLICK_CAPTURE.ordinal()) {
                        CaptureLayout.this.btn_capture.setButtonFeatures(257);
                        CaptureLayout.this.btn_capture.resetCaptureState();
                    } else {
                        CaptureLayout.this.btn_capture.setButtonFeatures(CaptureLayout.this.originalButtonState);
                    }
                    CaptureLayout.this.mRecordMode = 1;
                } else if (Objects.equals(CaptureLayout.this.getContext().getString(C6738R.string.study_jcamera_capture_ocr), str)) {
                    CaptureLayout.this.btn_capture.setButtonFeatures(257);
                    CaptureLayout.this.mRecordMode = 2;
                } else if (Objects.equals(CaptureLayout.this.getContext().getString(C6738R.string.study_jcamera_video_recorde), str)) {
                    CaptureLayout.this.btn_capture.setButtonFeatures(259);
                    CaptureLayout captureLayout = CaptureLayout.this;
                    if (!captureLayout.showTips) {
                        captureLayout.setTextWithAnimation(captureLayout.getResources().getString(C6738R.string.study_jcamera_video_click), true);
                        CaptureLayout.this.showTips = true;
                    }
                }
                CaptureLayout.this.compactMode();
                if (CaptureLayout.this.captureLisenter != null) {
                    CaptureLayout.this.captureLisenter.onCaptureModeChange(CaptureLayout.this.mRecordMode);
                }
            }
        };
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        if (getResources().getConfiguration().orientation == 1) {
            this.layout_width = displayMetrics.widthPixels;
        } else {
            this.layout_width = displayMetrics.widthPixels / 2;
        }
        int i12 = (int) (this.layout_width / 4.5f);
        this.button_size = i12;
        this.layout_height = i12 + ((i12 / 5) * 2) + 100;
        initView(context);
        initEvent();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
    }
}
