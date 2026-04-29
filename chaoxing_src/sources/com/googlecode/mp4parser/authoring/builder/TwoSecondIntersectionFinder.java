package com.googlecode.mp4parser.authoring.builder;

import com.googlecode.mp4parser.authoring.Movie;
import com.googlecode.mp4parser.authoring.Track;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class TwoSecondIntersectionFinder implements FragmentIntersectionFinder {
    private int fragmentLength;
    private Movie movie;

    @Override // com.googlecode.mp4parser.authoring.builder.FragmentIntersectionFinder
    public long[] sampleNumbers(Track track) {
        long j11;
        double d11 = 0.0d;
        for (Track track2 : this.movie.getTracks()) {
            double duration = track2.getDuration() / track2.getTrackMetaData().getTimescale();
            if (d11 < duration) {
                d11 = duration;
            }
        }
        int iMin = Math.min(((int) Math.ceil(d11 / this.fragmentLength)) - 1, track.getSamples().size());
        int i11 = iMin < 1 ? 1 : iMin;
        long[] jArr = new long[i11];
        long j12 = -1;
        Arrays.fill(jArr, -1L);
        jArr[0] = 1;
        long[] sampleDurations = track.getSampleDurations();
        int length = sampleDurations.length;
        long j13 = 0;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            if (i12 >= length) {
                j11 = j12;
                break;
            }
            long j14 = sampleDurations[i12];
            j11 = j12;
            int timescale = ((int) ((j13 / track.getTrackMetaData().getTimescale()) / this.fragmentLength)) + 1;
            if (timescale >= i11) {
                break;
            }
            i13++;
            jArr[timescale] = i13;
            j13 += j14;
            i12++;
            j12 = j11;
        }
        long j15 = i13 + 1;
        for (int i14 = i11 - 1; i14 >= 0; i14--) {
            if (jArr[i14] == j11) {
                jArr[i14] = j15;
            }
            j15 = jArr[i14];
        }
        long[] jArrCopyOf = new long[0];
        for (int i15 = 0; i15 < i11; i15++) {
            long j16 = jArr[i15];
            if (jArrCopyOf.length == 0 || jArrCopyOf[jArrCopyOf.length - 1] != j16) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, jArrCopyOf.length + 1);
                jArrCopyOf[jArrCopyOf.length - 1] = j16;
            }
        }
        return jArrCopyOf;
    }

    public TwoSecondIntersectionFinder(Movie movie, int i11) {
        this.movie = movie;
        this.fragmentLength = i11;
    }
}
