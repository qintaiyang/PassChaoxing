package io.agora.rtc2.video;

import io.agora.base.internal.CalledByNative;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class CameraCapturerConfiguration {
    public CAMERA_DIRECTION cameraDirection;
    public CaptureFormat captureFormat;
    public boolean followEncodeDimensionRatio;

    public enum CAMERA_DIRECTION {
        CAMERA_REAR(0),
        CAMERA_FRONT(1);

        private int value;

        public int getValue() {
            return this.value;
        }

        CAMERA_DIRECTION(int v11) {
            this.value = v11;
        }
    }

    public static class CaptureFormat {
        public int fps;
        public int height;
        public int width;

        public CaptureFormat() {
            this.width = 640;
            this.height = 480;
            this.fps = 15;
        }

        public CaptureFormat(int width, int height, int fps) {
            this.width = width;
            this.height = height;
            this.fps = fps;
        }

        @CalledByNative("CaptureFormat")
        public int getFps() {
            return this.fps;
        }

        @CalledByNative("CaptureFormat")
        public int getHeight() {
            return this.height;
        }

        @CalledByNative("CaptureFormat")
        public int getWidth() {
            return this.width;
        }

        public String toString() {
            return "CaptureFormat{width=" + this.width + ", height=" + this.height + ", fps=" + this.fps + '}';
        }
    }

    public CameraCapturerConfiguration(CAMERA_DIRECTION cameraDirection) {
        this.cameraDirection = cameraDirection;
        this.captureFormat = new CaptureFormat();
        this.followEncodeDimensionRatio = true;
    }

    public CameraCapturerConfiguration(CAMERA_DIRECTION cameraDirection, CaptureFormat captureFormat) {
        this.cameraDirection = cameraDirection;
        this.captureFormat = captureFormat;
        this.followEncodeDimensionRatio = true;
    }

    @CalledByNative
    public int getCameraDirection() {
        return this.cameraDirection.value;
    }

    @CalledByNative
    public CaptureFormat getCaptureFormat() {
        return this.captureFormat;
    }

    @CalledByNative
    public boolean isFollowEncodeDimensionRatio() {
        return this.followEncodeDimensionRatio;
    }

    public String toString() {
        return "CameraCapturerConfiguration{cameraDirection=" + this.cameraDirection + ", captureDimensions=" + this.captureFormat + ", followEncodeDimensionRatio=" + this.followEncodeDimensionRatio + '}';
    }

    public CameraCapturerConfiguration(CaptureFormat captureFormat) {
        this.captureFormat = captureFormat;
        this.cameraDirection = CAMERA_DIRECTION.CAMERA_FRONT;
        this.followEncodeDimensionRatio = true;
    }
}
