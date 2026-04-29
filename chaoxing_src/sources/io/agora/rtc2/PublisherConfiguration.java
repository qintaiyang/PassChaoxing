package io.agora.rtc2;

import com.ksyun.media.streamer.logstats.StatsConstant;
import io.agora.rtc2.internal.Logging;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PublisherConfiguration {
    private JSONObject jsonObject;

    public static class Builder {
        private PublisherParameters params = new PublisherParameters();

        public Builder bitRate(int bitrate) {
            this.params.bitrate = bitrate;
            return this;
        }

        public PublisherConfiguration build() {
            return new PublisherConfiguration(this);
        }

        public Builder defaultLayout(int layoutStyle) {
            this.params.defaultLayout = layoutStyle;
            return this;
        }

        public Builder extraInfo(String optionalInfo) {
            this.params.extraInfo = optionalInfo;
            return this;
        }

        public Builder frameRate(int framerate) {
            this.params.framerate = framerate;
            return this;
        }

        public Builder injectStream(String url, int width, int height) {
            if (url != null && width != 0 && height != 0) {
                PublisherParameters publisherParameters = this.params;
                publisherParameters.injectStreamUrl = url;
                publisherParameters.injectStreamWidth = width;
                publisherParameters.injectStreamHeight = height;
            }
            return this;
        }

        public Builder owner(boolean isRoomOwner) {
            this.params.owner = isRoomOwner;
            return this;
        }

        public Builder publishUrl(String url) {
            this.params.publishUrl = url;
            return this;
        }

        public Builder rawStreamUrl(String url) {
            this.params.rawStreamUrl = url;
            return this;
        }

        public Builder size(int width, int height) {
            PublisherParameters publisherParameters = this.params;
            publisherParameters.width = width;
            publisherParameters.height = height;
            return this;
        }

        public Builder streamLifeCycle(int lifecycle) {
            this.params.lifecycle = lifecycle;
            return this;
        }
    }

    private PublisherConfiguration(Builder builder) {
        try {
            this.jsonObject = new JSONObject().put("owner", builder.params.owner).put("lifecycle", builder.params.lifecycle).put("defaultLayout", builder.params.defaultLayout).put("width", builder.params.width).put("height", builder.params.height).put(StatsConstant.FRAME_RATE, builder.params.framerate).put("bitrate", builder.params.bitrate).put("mosaicStream", builder.params.publishUrl).put("rawStream", builder.params.rawStreamUrl).put("extraInfo", builder.params.extraInfo);
            if (builder.params.injectStreamUrl == null || builder.params.injectStreamWidth == 0 || builder.params.injectStreamHeight == 0) {
                return;
            }
            this.jsonObject.put("injectInfo", new JSONObject().put("injectStream", builder.params.injectStreamUrl).put("width", builder.params.injectStreamWidth).put("height", builder.params.injectStreamHeight));
        } catch (JSONException unused) {
            this.jsonObject = null;
            Logging.m137356e("failed to create PublisherConfiguration");
        }
    }

    public boolean validate() {
        return this.jsonObject != null;
    }

    public String toJsonString() {
        if (validate()) {
            return this.jsonObject.toString();
        }
        return null;
    }
}
