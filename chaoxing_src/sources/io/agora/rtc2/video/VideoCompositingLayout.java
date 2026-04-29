package io.agora.rtc2.video;

import android.graphics.Color;
import io.agora.rtc2.internal.Logging;
import java.util.ArrayList;
import java.util.List;

@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class VideoCompositingLayout {
    public String backgroundColor;
    public int canvasHeight;
    public int canvasWidth;
    public Region[] regions = null;
    public byte[] appData = null;

    public static class Builder {
        public String appData;
        public Canvas canvas = new Canvas();
        public List<Region> regionsList;

        public Builder setCanvas(int w11, int h11) {
            Canvas canvas = this.canvas;
            canvas.width = w11;
            canvas.height = h11;
            return this;
        }

        public Builder addWindow(Region region) {
            if (this.regionsList == null) {
                this.regionsList = new ArrayList();
            }
            this.regionsList.add(region);
            return this;
        }

        public VideoCompositingLayout create() {
            VideoCompositingLayout videoCompositingLayout = new VideoCompositingLayout();
            Canvas canvas = this.canvas;
            videoCompositingLayout.canvasWidth = canvas.width;
            videoCompositingLayout.canvasHeight = canvas.height;
            videoCompositingLayout.backgroundColor = canvas.bgColor;
            List<Region> list = this.regionsList;
            if (list != null && list.size() > 0) {
                List<Region> list2 = this.regionsList;
                videoCompositingLayout.regions = (Region[]) list2.toArray(new Region[list2.size()]);
            }
            String str = this.appData;
            if (str != null) {
                videoCompositingLayout.appData = str.getBytes();
            }
            return videoCompositingLayout;
        }

        public final int regionCount() {
            List<Region> list = this.regionsList;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        public Builder removeWindowForUid(int uid) {
            if (this.regionsList == null) {
                return this;
            }
            ArrayList arrayList = new ArrayList();
            for (Region region : this.regionsList) {
                if (region.uid == uid) {
                    arrayList.add(region);
                }
            }
            this.regionsList.removeAll(arrayList);
            return this;
        }

        public Builder resetWindows(List<Region> regions) {
            this.regionsList = new ArrayList(regions);
            return this;
        }

        public Builder setCanvas(int w11, int h11, String bgColor) {
            if (VideoCompositingLayout.isValidColor(bgColor)) {
                this.canvas.bgColor = bgColor;
            } else {
                Logging.m137362w("VideoCompositingLayout", "unknown color " + bgColor + ", using default bgColor");
            }
            return setCanvas(w11, h11);
        }

        public Builder updateAppData(String appData) {
            this.appData = appData;
            return this;
        }
    }

    public static class Canvas {
        public int width = 320;
        public int height = 640;
        public String bgColor = "#FF0000";
    }

    public static class Region {
        public double alpha;
        public double height;
        public int renderMode;
        public int uid;
        public String userId;
        public double width;

        /* renamed from: x */
        public double f129552x;

        /* renamed from: y */
        public double f129553y;
        public int zOrder;

        public Region alpha(double a11) {
            this.alpha = a11;
            return this;
        }

        public Region position(double x11, double y11) {
            this.f129552x = x11;
            this.f129553y = y11;
            return this;
        }

        public Region renderMode(int mode) {
            this.renderMode = mode;
            return this;
        }

        public Region size(double width, double height) {
            this.width = width;
            this.height = height;
            return this;
        }

        public Region uid(int uid) {
            this.uid = uid;
            return this;
        }

        public Region userId(String userId) {
            this.userId = userId;
            return this;
        }

        public Region zOrder(int z11) {
            this.zOrder = z11;
            return this;
        }
    }

    public static boolean isValidColor(String color) {
        try {
            Color.parseColor(color);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
