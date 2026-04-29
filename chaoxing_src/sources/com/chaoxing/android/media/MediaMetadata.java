package com.chaoxing.android.media;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import ca.C3169b;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MediaMetadata implements Parcelable {
    public static final Parcelable.Creator<MediaMetadata> CREATOR = new C6356a();
    public final int bitrate;
    public final long duration;
    public final int metaVideoHeight;
    public final int metaVideoWidth;
    public final int videoHeight;
    public final int videoRotation;
    public final int videoWidth;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.MediaMetadata$a */
    public class C6356a implements Parcelable.Creator<MediaMetadata> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MediaMetadata createFromParcel(Parcel in2) {
            return new MediaMetadata(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MediaMetadata[] newArray(int size) {
            return new MediaMetadata[size];
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.MediaMetadata$b */
    public static class C6357b {

        /* renamed from: a */
        public int f19564a;

        /* renamed from: b */
        public int f19565b;

        /* renamed from: c */
        public int f19566c;

        /* renamed from: d */
        public int f19567d;

        /* renamed from: e */
        public int f19568e;

        /* renamed from: f */
        public long f19569f;

        /* renamed from: g */
        public int f19570g;

        /* renamed from: h */
        public MediaMetadata m23034h() {
            return new MediaMetadata(this, null);
        }

        /* renamed from: i */
        public C6357b m23035i(int bitrate) {
            this.f19570g = bitrate;
            return this;
        }

        /* renamed from: j */
        public C6357b m23036j(long duration) {
            this.f19569f = duration;
            return this;
        }

        /* renamed from: k */
        public C6357b m23037k(int metaVideoHeight) {
            this.f19567d = metaVideoHeight;
            return this;
        }

        /* renamed from: l */
        public C6357b m23038l(int metaVideoWidth) {
            this.f19566c = metaVideoWidth;
            return this;
        }

        /* renamed from: m */
        public C6357b m23039m(int videoHeight) {
            this.f19565b = videoHeight;
            return this;
        }

        /* renamed from: n */
        public C6357b m23040n(int videoRotation) {
            this.f19568e = videoRotation;
            return this;
        }

        /* renamed from: o */
        public C6357b m23041o(int videoWidth) {
            this.f19564a = videoWidth;
            return this;
        }
    }

    public /* synthetic */ MediaMetadata(C6357b c6357b, C6356a c6356a) {
        this(c6357b);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private MediaMetadata(C6357b builder) {
        this.videoWidth = builder.f19564a;
        this.videoHeight = builder.f19565b;
        this.metaVideoWidth = builder.f19566c;
        this.metaVideoHeight = builder.f19567d;
        this.videoRotation = builder.f19568e;
        this.duration = builder.f19569f;
        this.bitrate = builder.f19570g;
    }

    @NonNull
    @WorkerThread
    public static MediaMetadata extract(@NonNull Context context, @NonNull Uri uri) {
        C6357b c6357b = new C6357b();
        try {
            C3169b c3169b = new C3169b();
            try {
                c3169b.setDataSource(context, uri);
                String strExtractMetadata = c3169b.extractMetadata(18);
                int i11 = strExtractMetadata != null ? Integer.parseInt(strExtractMetadata) : 0;
                c6357b.m23038l(i11);
                String strExtractMetadata2 = c3169b.extractMetadata(19);
                int i12 = strExtractMetadata2 != null ? Integer.parseInt(strExtractMetadata2) : 0;
                c6357b.m23037k(i12);
                String strExtractMetadata3 = c3169b.extractMetadata(24);
                int i13 = strExtractMetadata3 != null ? Integer.parseInt(strExtractMetadata3) : 0;
                if (i13 == 90 || i13 == 270) {
                    int i14 = i12;
                    i12 = i11;
                    i11 = i14;
                }
                c6357b.m23041o(i11);
                c6357b.m23039m(i12);
                String strExtractMetadata4 = c3169b.extractMetadata(9);
                c6357b.m23036j(strExtractMetadata4 != null ? Long.parseLong(strExtractMetadata4) : 0L);
                String strExtractMetadata5 = c3169b.extractMetadata(20);
                c6357b.m23035i(strExtractMetadata5 != null ? Integer.parseInt(strExtractMetadata5) : 0);
                c3169b.close();
            } finally {
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return c6357b.m23034h();
    }

    @Nullable
    @WorkerThread
    public static Bitmap getVideoFrameAtTime(@NonNull Context context, @NonNull Uri uri) throws IOException {
        Bitmap frameAtTime;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(context, uri);
                frameAtTime = mediaMetadataRetriever.getFrameAtTime();
            } catch (Exception e11) {
                e11.printStackTrace();
                try {
                    mediaMetadataRetriever.release();
                } catch (IOException e12) {
                    e12.printStackTrace();
                }
                frameAtTime = null;
            }
            return frameAtTime;
        } finally {
            try {
                mediaMetadataRetriever.release();
            } catch (IOException e13) {
                e13.printStackTrace();
            }
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.videoWidth);
        dest.writeInt(this.videoHeight);
        dest.writeInt(this.videoRotation);
        dest.writeInt(this.metaVideoWidth);
        dest.writeInt(this.metaVideoHeight);
        dest.writeLong(this.duration);
        dest.writeInt(this.bitrate);
    }

    public MediaMetadata(Parcel in2) {
        this.videoWidth = in2.readInt();
        this.videoHeight = in2.readInt();
        this.videoRotation = in2.readInt();
        this.metaVideoWidth = in2.readInt();
        this.metaVideoHeight = in2.readInt();
        this.duration = in2.readLong();
        this.bitrate = in2.readInt();
    }
}
