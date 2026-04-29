package p782nb;

import android.media.MediaMetadataRetriever;
import android.text.TextUtils;
import android.util.Log;
import com.coremedia.iso.boxes.Container;
import com.googlecode.mp4parser.authoring.Movie;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.authoring.builder.DefaultMp4Builder;
import com.googlecode.mp4parser.authoring.container.mp4.MovieCreator;
import com.googlecode.mp4parser.authoring.tracks.CroppedTrack;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: nb.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37901c {

    /* renamed from: a */
    public static final String f139932a = "c";

    /* renamed from: a */
    public static void m155888a(String str, String str2, double d11, double d12) throws IOException, IllegalArgumentException {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            throw new IllegalArgumentException("file path can't be null!");
        }
        if (!new File(str).exists()) {
            throw new IllegalArgumentException("the source file is not exist!");
        }
        if (d11 >= d12) {
            throw new IllegalArgumentException("the startTime is larger than endTime!");
        }
        Movie movieBuild = MovieCreator.build(str);
        List<Track> tracks = movieBuild.getTracks();
        movieBuild.setTracks(new LinkedList());
        double dM155889b = d11 / 1000.0d;
        double dM155889b2 = d12 / 1000.0d;
        Log.d(f139932a, "--->>>>startTimeMs = " + d11 + "\n endTimeMs = " + d12 + "\n tracks.size = " + tracks.size());
        for (Track track : tracks) {
            if (track.getSyncSamples() != null && track.getSyncSamples().length > 0) {
                dM155889b = m155889b(track, dM155889b, false);
                dM155889b2 = m155889b(track, dM155889b2, true);
                if (track.getHandler().equals("vide")) {
                    break;
                }
            }
        }
        Log.d(f139932a, "--->>>>startTime = " + dM155889b + "\n endTime = " + dM155889b2);
        Iterator<Track> it = tracks.iterator();
        while (it.hasNext()) {
            Track next = it.next();
            long j11 = -1;
            double timescale = 0.0d;
            double d13 = -1.0d;
            long j12 = 0;
            int i11 = 0;
            long j13 = -1;
            while (i11 < next.getSampleDurations().length) {
                long j14 = next.getSampleDurations()[i11];
                if (timescale > d13 && timescale <= dM155889b) {
                    j11 = j12;
                }
                if (timescale > d13 && timescale <= dM155889b2) {
                    j13 = j12;
                }
                j12++;
                d13 = timescale;
                timescale += j14 / next.getTrackMetaData().getTimescale();
                i11++;
                it = it;
            }
            Iterator<Track> it2 = it;
            Log.d(f139932a, "track.getHandler() = " + next.getHandler() + "\n startSample1 = " + j11 + "\n endSample1 = " + j13);
            if (j11 <= 0 && j13 <= 0) {
                throw new RuntimeException("clip failed !!");
            }
            movieBuild.addTrack(new CroppedTrack(next, j11, j13));
            it = it2;
        }
        Container containerBuild = new DefaultMp4Builder().build(movieBuild);
        FileOutputStream fileOutputStream = new FileOutputStream(str2);
        FileChannel channel = fileOutputStream.getChannel();
        containerBuild.writeContainer(channel);
        channel.close();
        fileOutputStream.close();
    }

    /* renamed from: c */
    public static long m155890c(String str) throws IOException {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(str);
                long jLongValue = Long.valueOf(mediaMetadataRetriever.extractMetadata(9)).longValue();
                try {
                    mediaMetadataRetriever.release();
                    return jLongValue;
                } catch (IOException e11) {
                    e11.printStackTrace();
                    return jLongValue;
                }
            } catch (Exception e12) {
                e12.printStackTrace();
                return -1L;
            }
        } finally {
            try {
                mediaMetadataRetriever.release();
            } catch (IOException e13) {
                e13.printStackTrace();
            }
        }
    }

    /* renamed from: b */
    public static double m155889b(Track track, double d11, boolean z11) {
        int length = track.getSyncSamples().length;
        double[] dArr = new double[length];
        long j11 = 0;
        double d12 = 0.0d;
        int i11 = 0;
        double timescale = 0.0d;
        for (int i12 = 0; i12 < track.getSampleDurations().length; i12++) {
            long j12 = track.getSampleDurations()[i12];
            j11++;
            int iBinarySearch = Arrays.binarySearch(track.getSyncSamples(), j11);
            if (iBinarySearch >= 0) {
                dArr[iBinarySearch] = timescale;
            }
            timescale += j12 / track.getTrackMetaData().getTimescale();
        }
        while (i11 < length) {
            double d13 = dArr[i11];
            if (d13 > d11) {
                if (z11) {
                    return d13;
                }
                return d12;
            }
            i11++;
            d12 = d13;
        }
        return dArr[length - 1];
    }
}
