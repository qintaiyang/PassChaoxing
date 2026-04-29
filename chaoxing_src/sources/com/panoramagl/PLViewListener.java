package com.panoramagl;

import android.hardware.SensorEvent;
import android.view.MotionEvent;
import com.panoramagl.enumerations.PLCameraAnimationType;
import com.panoramagl.hotspots.PLIHotspot;
import com.panoramagl.ios.UITouch;
import com.panoramagl.ios.structs.CGPoint;
import com.panoramagl.ios.structs.UIAcceleration;
import com.panoramagl.loaders.PLILoader;
import com.panoramagl.structs.PLPosition;
import com.panoramagl.transitions.PLITransition;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class PLViewListener {
    public boolean onShouldAccelerate(PLIView pLIView, UIAcceleration uIAcceleration, SensorEvent sensorEvent) {
        return true;
    }

    public boolean onShouldBeginInertia(PLIView pLIView, CGPoint cGPoint, CGPoint cGPoint2) {
        return true;
    }

    public boolean onShouldBeginTouching(PLIView pLIView, List<UITouch> list, MotionEvent motionEvent) {
        return true;
    }

    public boolean onShouldBeginZooming(PLIView pLIView) {
        return true;
    }

    public boolean onShouldBeingScrolling(PLIView pLIView, CGPoint cGPoint, CGPoint cGPoint2) {
        return true;
    }

    public boolean onShouldEndTouching(PLIView pLIView, List<UITouch> list, MotionEvent motionEvent) {
        return true;
    }

    public boolean onShouldMoveTouching(PLIView pLIView, List<UITouch> list, MotionEvent motionEvent) {
        return true;
    }

    public boolean onShouldReset(PLIView pLIView) {
        return true;
    }

    public boolean onShouldRunInertia(PLIView pLIView, CGPoint cGPoint, CGPoint cGPoint2) {
        return true;
    }

    public boolean onShouldRunZooming(PLIView pLIView, float f11, boolean z11, boolean z12) {
        return true;
    }

    public void onDidEndZooming(PLIView pLIView) {
    }

    public void onDidReset(PLIView pLIView) {
    }

    public void onDidBeginLoader(PLIView pLIView, PLILoader pLILoader) {
    }

    public void onDidBeginTransition(PLIView pLIView, PLITransition pLITransition) {
    }

    public void onDidCompleteLoader(PLIView pLIView, PLILoader pLILoader) {
    }

    public void onDidEndTransition(PLIView pLIView, PLITransition pLITransition) {
    }

    public void onDidStopLoader(PLIView pLIView, PLILoader pLILoader) {
    }

    public void onDidAccelerate(PLIView pLIView, UIAcceleration uIAcceleration, SensorEvent sensorEvent) {
    }

    public void onDidBeginInertia(PLIView pLIView, CGPoint cGPoint, CGPoint cGPoint2) {
    }

    public void onDidBeginScrolling(PLIView pLIView, CGPoint cGPoint, CGPoint cGPoint2) {
    }

    public void onDidBeginTouching(PLIView pLIView, List<UITouch> list, MotionEvent motionEvent) {
    }

    public void onDidBeginZooming(PLIView pLIView, CGPoint cGPoint, CGPoint cGPoint2) {
    }

    public void onDidEndInertia(PLIView pLIView, CGPoint cGPoint, CGPoint cGPoint2) {
    }

    public void onDidEndScrolling(PLIView pLIView, CGPoint cGPoint, CGPoint cGPoint2) {
    }

    public void onDidEndTouching(PLIView pLIView, List<UITouch> list, MotionEvent motionEvent) {
    }

    public void onDidErrorLoader(PLIView pLIView, PLILoader pLILoader, String str) {
    }

    public void onDidMoveTouching(PLIView pLIView, List<UITouch> list, MotionEvent motionEvent) {
    }

    public void onDidProcessTransition(PLIView pLIView, PLITransition pLITransition, int i11) {
    }

    public void onDidResetCamera(PLIView pLIView, Object obj, PLICamera pLICamera) {
    }

    public void onDidRunInertia(PLIView pLIView, CGPoint cGPoint, CGPoint cGPoint2) {
    }

    public void onDidStopTransition(PLIView pLIView, PLITransition pLITransition, int i11) {
    }

    public void onTouchesBegan(PLIView pLIView, List<UITouch> list, MotionEvent motionEvent) {
    }

    public void onTouchesEnded(PLIView pLIView, List<UITouch> list, MotionEvent motionEvent) {
    }

    public void onTouchesMoved(PLIView pLIView, List<UITouch> list, MotionEvent motionEvent) {
    }

    public void onDidBeginCameraAnimation(PLIView pLIView, Object obj, PLICamera pLICamera, PLCameraAnimationType pLCameraAnimationType) {
    }

    public void onDidClickElement(PLIView pLIView, PLISceneElement pLISceneElement, CGPoint cGPoint, PLPosition pLPosition) {
    }

    public void onDidClickHotspot(PLIView pLIView, PLIHotspot pLIHotspot, CGPoint cGPoint, PLPosition pLPosition) {
    }

    public void onDidEndCameraAnimation(PLIView pLIView, Object obj, PLICamera pLICamera, PLCameraAnimationType pLCameraAnimationType) {
    }

    public void onDidOutElement(PLIView pLIView, PLISceneElement pLISceneElement, CGPoint cGPoint, PLPosition pLPosition) {
    }

    public void onDidOutHotspot(PLIView pLIView, PLIHotspot pLIHotspot, CGPoint cGPoint, PLPosition pLPosition) {
    }

    public void onDidOverElement(PLIView pLIView, PLISceneElement pLISceneElement, CGPoint cGPoint, PLPosition pLPosition) {
    }

    public void onDidOverHotspot(PLIView pLIView, PLIHotspot pLIHotspot, CGPoint cGPoint, PLPosition pLPosition) {
    }

    public void onDidRunZooming(PLIView pLIView, float f11, boolean z11, boolean z12) {
    }

    public void onDidFovCamera(PLIView pLIView, Object obj, PLICamera pLICamera, float f11, boolean z11) {
    }

    public void onDidLookAtCamera(PLIView pLIView, Object obj, PLICamera pLICamera, float f11, float f12, boolean z11) {
    }

    public void onDidRotateCamera(PLIView pLIView, Object obj, PLICamera pLICamera, float f11, float f12, float f13) {
    }
}
