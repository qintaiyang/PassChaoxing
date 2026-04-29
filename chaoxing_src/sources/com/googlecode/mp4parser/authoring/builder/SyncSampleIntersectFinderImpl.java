package com.googlecode.mp4parser.authoring.builder;

import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.OriginalFormatBox;
import com.coremedia.iso.boxes.sampleentry.AbstractSampleEntry;
import com.coremedia.iso.boxes.sampleentry.AudioSampleEntry;
import com.coremedia.iso.boxes.sampleentry.VisualSampleEntry;
import com.googlecode.mp4parser.authoring.Movie;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.util.Math;
import com.googlecode.mp4parser.util.Path;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Logger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SyncSampleIntersectFinderImpl implements FragmentIntersectionFinder {
    private static Logger LOG = Logger.getLogger(SyncSampleIntersectFinderImpl.class.getName());
    private final int minFragmentDurationSeconds;
    private Movie movie;
    private Track referenceTrack;

    public static List<long[]> getSyncSamplesTimestamps(Movie movie, Track track) {
        long[] syncSamples;
        LinkedList linkedList = new LinkedList();
        for (Track track2 : movie.getTracks()) {
            if (track2.getHandler().equals(track.getHandler()) && (syncSamples = track2.getSyncSamples()) != null && syncSamples.length > 0) {
                linkedList.add(getTimes(track2, movie));
            }
        }
        return linkedList;
    }

    public long[] getCommonIndices(long[] jArr, long[] jArr2, long j11, long[]... jArr3) {
        LinkedList linkedList;
        LinkedList<Long> linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        for (int i11 = 0; i11 < jArr2.length; i11++) {
            boolean z11 = true;
            for (long[] jArr4 : jArr3) {
                z11 &= Arrays.binarySearch(jArr4, jArr2[i11]) >= 0;
            }
            if (z11) {
                linkedList2.add(Long.valueOf(jArr[i11]));
                linkedList3.add(Long.valueOf(jArr2[i11]));
            }
        }
        if (linkedList2.size() < jArr.length * 0.25d) {
            String str = "" + String.format("%5d - Common:  [", Integer.valueOf(linkedList2.size()));
            for (Long l11 : linkedList2) {
                l11.longValue();
                str = String.valueOf(str) + String.format("%10d,", l11);
            }
            LOG.warning(String.valueOf(str) + "]");
            String str2 = "" + String.format("%5d - In    :  [", Integer.valueOf(jArr.length));
            for (long j12 : jArr) {
                str2 = String.valueOf(str2) + String.format("%10d,", Long.valueOf(j12));
            }
            LOG.warning(String.valueOf(str2) + "]");
            LOG.warning("There are less than 25% of common sync samples in the given track.");
            throw new RuntimeException("There are less than 25% of common sync samples in the given track.");
        }
        if (linkedList2.size() < jArr.length * 0.5d) {
            LOG.fine("There are less than 50% of common sync samples in the given track. This is implausible but I'm ok to continue.");
        } else if (linkedList2.size() < jArr.length) {
            LOG.finest("Common SyncSample positions vs. this tracks SyncSample positions: " + linkedList2.size() + " vs. " + jArr.length);
        }
        LinkedList linkedList4 = new LinkedList();
        if (this.minFragmentDurationSeconds > 0) {
            Iterator it = linkedList2.iterator();
            Iterator it2 = linkedList3.iterator();
            long j13 = -1;
            while (it.hasNext() && it2.hasNext()) {
                Long l12 = (Long) it.next();
                l12.longValue();
                long jLongValue = ((Long) it2.next()).longValue();
                if (j13 == -1 || (jLongValue - j13) / j11 >= this.minFragmentDurationSeconds) {
                    linkedList4.add(l12);
                    j13 = jLongValue;
                }
            }
            linkedList = linkedList4;
        } else {
            linkedList = linkedList2;
        }
        int size = linkedList.size();
        long[] jArr5 = new long[size];
        for (int i12 = 0; i12 < size; i12++) {
            jArr5[i12] = ((Long) linkedList.get(i12)).longValue();
        }
        return jArr5;
    }

    @Override // com.googlecode.mp4parser.authoring.builder.FragmentIntersectionFinder
    public long[] sampleNumbers(Track track) {
        long sampleRate;
        if ("vide".equals(track.getHandler())) {
            if (track.getSyncSamples() == null || track.getSyncSamples().length <= 0) {
                throw new RuntimeException("Video Tracks need sync samples. Only tracks other than video may have no sync samples.");
            }
            List<long[]> syncSamplesTimestamps = getSyncSamplesTimestamps(this.movie, track);
            return getCommonIndices(track.getSyncSamples(), getTimes(track, this.movie), track.getTrackMetaData().getTimescale(), (long[][]) syncSamplesTimestamps.toArray(new long[syncSamplesTimestamps.size()][]));
        }
        int i11 = 0;
        if (!"soun".equals(track.getHandler())) {
            for (Track track2 : this.movie.getTracks()) {
                if (track2.getSyncSamples() != null && track2.getSyncSamples().length > 0) {
                    long[] jArrSampleNumbers = sampleNumbers(track2);
                    int size = track2.getSamples().size();
                    int length = jArrSampleNumbers.length;
                    long[] jArr = new long[length];
                    double size2 = track.getSamples().size() / size;
                    for (int i12 = 0; i12 < length; i12++) {
                        jArr[i12] = ((long) Math.ceil((jArrSampleNumbers[i12] - 1) * size2)) + 1;
                    }
                    return jArr;
                }
            }
            throw new RuntimeException("There was absolutely no Track with sync samples. I can't work with that!");
        }
        if (this.referenceTrack == null) {
            for (Track track3 : this.movie.getTracks()) {
                if (track3.getSyncSamples() != null && "vide".equals(track3.getHandler()) && track3.getSyncSamples().length > 0) {
                    this.referenceTrack = track3;
                }
            }
        }
        Track track4 = this.referenceTrack;
        if (track4 == null) {
            throw new RuntimeException("There was absolutely no Track with sync samples. I can't work with that!");
        }
        long[] jArrSampleNumbers2 = sampleNumbers(track4);
        int size3 = this.referenceTrack.getSamples().size();
        int length2 = jArrSampleNumbers2.length;
        long[] jArr2 = new long[length2];
        Iterator<Track> it = this.movie.getTracks().iterator();
        while (true) {
            sampleRate = 192000;
            if (!it.hasNext()) {
                break;
            }
            Track next = it.next();
            if (getFormat(track).equals(getFormat(next))) {
                AudioSampleEntry audioSampleEntry = (AudioSampleEntry) next.getSampleDescriptionBox().getSampleEntry();
                if (audioSampleEntry.getSampleRate() < 192000) {
                    sampleRate = audioSampleEntry.getSampleRate();
                    double size4 = next.getSamples().size() / size3;
                    long j11 = next.getSampleDurations()[0];
                    int i13 = 0;
                    while (i13 < length2) {
                        jArr2[i13] = (long) Math.ceil((jArrSampleNumbers2[i13] - 1) * size4 * j11);
                        i13++;
                        length2 = length2;
                        i11 = 0;
                    }
                }
            }
        }
        AudioSampleEntry audioSampleEntry2 = (AudioSampleEntry) track.getSampleDescriptionBox().getSampleEntry();
        long j12 = track.getSampleDurations()[i11];
        double sampleRate2 = audioSampleEntry2.getSampleRate() / sampleRate;
        if (sampleRate2 != Math.rint(sampleRate2)) {
            throw new RuntimeException("Sample rates must be a multiple of the lowest sample rate to create a correct file!");
        }
        while (i11 < length2) {
            jArr2[i11] = (long) (((jArr2[i11] * sampleRate2) / j12) + 1.0d);
            i11++;
        }
        return jArr2;
    }

    public SyncSampleIntersectFinderImpl(Movie movie, Track track, int i11) {
        this.movie = movie;
        this.referenceTrack = track;
        this.minFragmentDurationSeconds = i11;
    }

    private static long calculateTracktimesScalingFactor(Movie movie, Track track) {
        long jLcm = 1;
        for (Track track2 : movie.getTracks()) {
            if (track2.getHandler().equals(track.getHandler()) && track2.getTrackMetaData().getTimescale() != track.getTrackMetaData().getTimescale()) {
                jLcm = Math.lcm(jLcm, track2.getTrackMetaData().getTimescale());
            }
        }
        return jLcm;
    }

    public static String getFormat(Track track) {
        AbstractSampleEntry sampleEntry = track.getSampleDescriptionBox().getSampleEntry();
        String type = sampleEntry.getType();
        if (!type.equals(VisualSampleEntry.TYPE_ENCRYPTED) && !type.equals(AudioSampleEntry.TYPE_ENCRYPTED) && !type.equals(VisualSampleEntry.TYPE_ENCRYPTED)) {
            return type;
        }
        return ((OriginalFormatBox) Path.getPath((Box) sampleEntry, "sinf/frma")).getDataFormat();
    }

    private static long[] getTimes(Track track, Movie movie) {
        long[] syncSamples = track.getSyncSamples();
        long[] jArr = new long[syncSamples.length];
        long jCalculateTracktimesScalingFactor = calculateTracktimesScalingFactor(movie, track);
        long j11 = 0;
        int i11 = 0;
        int i12 = 1;
        while (true) {
            long j12 = i12;
            if (j12 > syncSamples[syncSamples.length - 1]) {
                return jArr;
            }
            if (j12 == syncSamples[i11]) {
                jArr[i11] = j11 * jCalculateTracktimesScalingFactor;
                i11++;
            }
            j11 += track.getSampleDurations()[i12 - 1];
            i12++;
        }
    }
}
