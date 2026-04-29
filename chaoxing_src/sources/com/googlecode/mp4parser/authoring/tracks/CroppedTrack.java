package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.SampleDependencyTypeBox;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.SubSampleInformationBox;
import com.coremedia.iso.boxes.TimeToSampleBox;
import com.googlecode.mp4parser.authoring.AbstractTrack;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CroppedTrack extends AbstractTrack {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private int fromSample;
    Track origTrack;
    private int toSample;

    @Override // com.googlecode.mp4parser.authoring.AbstractTrack, com.googlecode.mp4parser.authoring.Track
    public List<CompositionTimeToSample.Entry> getCompositionTimeEntries() {
        return getCompositionTimeEntries(this.origTrack.getCompositionTimeEntries(), this.fromSample, this.toSample);
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public synchronized long[] getSampleDurations() {
        long[] jArr;
        int i11 = this.toSample - this.fromSample;
        jArr = new long[i11];
        System.arraycopy(this.origTrack.getSampleDurations(), this.fromSample, jArr, 0, i11);
        return jArr;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractTrack, com.googlecode.mp4parser.authoring.Track
    public synchronized long[] getSyncSamples() {
        try {
            if (this.origTrack.getSyncSamples() == null) {
                return null;
            }
            long[] syncSamples = this.origTrack.getSyncSamples();
            int length = syncSamples.length;
            int i11 = 0;
            while (i11 < syncSamples.length && syncSamples[i11] < this.fromSample) {
                i11++;
            }
            while (length > 0 && this.toSample < syncSamples[length - 1]) {
                length--;
            }
            long[] jArrCopyOfRange = Arrays.copyOfRange(this.origTrack.getSyncSamples(), i11, length);
            for (int i12 = 0; i12 < jArrCopyOfRange.length; i12++) {
                jArrCopyOfRange[i12] = jArrCopyOfRange[i12] - this.fromSample;
            }
            return jArrCopyOfRange;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public CroppedTrack(Track track, long j11, long j12) {
        super("crop(" + track.getName() + ")");
        this.origTrack = track;
        this.fromSample = (int) j11;
        this.toSample = (int) j12;
    }

    public static List<CompositionTimeToSample.Entry> getCompositionTimeEntries(List<CompositionTimeToSample.Entry> list, long j11, long j12) {
        CompositionTimeToSample.Entry next;
        if (list == null || list.isEmpty()) {
            return null;
        }
        ListIterator<CompositionTimeToSample.Entry> listIterator = list.listIterator();
        ArrayList arrayList = new ArrayList();
        long count = 0;
        while (true) {
            next = listIterator.next();
            if (next.getCount() + count > j11) {
                break;
            }
            count += next.getCount();
        }
        if (next.getCount() + count >= j12) {
            arrayList.add(new CompositionTimeToSample.Entry((int) (j12 - j11), next.getOffset()));
            return arrayList;
        }
        arrayList.add(new CompositionTimeToSample.Entry((int) ((next.getCount() + count) - j11), next.getOffset()));
        int count2 = next.getCount();
        while (true) {
            count += count2;
            if (!listIterator.hasNext()) {
                break;
            }
            next = listIterator.next();
            if (next.getCount() + count >= j12) {
                break;
            }
            arrayList.add(next);
            count2 = next.getCount();
        }
        arrayList.add(new CompositionTimeToSample.Entry((int) (j12 - count), next.getOffset()));
        return arrayList;
    }

    public static List<TimeToSampleBox.Entry> getDecodingTimeEntries(List<TimeToSampleBox.Entry> list, long j11, long j12) {
        TimeToSampleBox.Entry next;
        if (list == null || list.isEmpty()) {
            return null;
        }
        ListIterator<TimeToSampleBox.Entry> listIterator = list.listIterator();
        LinkedList linkedList = new LinkedList();
        long count = 0;
        while (true) {
            next = listIterator.next();
            if (next.getCount() + count > j11) {
                break;
            }
            count += next.getCount();
        }
        if (next.getCount() + count >= j12) {
            linkedList.add(new TimeToSampleBox.Entry(j12 - j11, next.getDelta()));
            return linkedList;
        }
        linkedList.add(new TimeToSampleBox.Entry((next.getCount() + count) - j11, next.getDelta()));
        long count2 = next.getCount();
        while (true) {
            count += count2;
            if (!listIterator.hasNext()) {
                break;
            }
            next = listIterator.next();
            if (next.getCount() + count >= j12) {
                break;
            }
            linkedList.add(next);
            count2 = next.getCount();
        }
        linkedList.add(new TimeToSampleBox.Entry(j12 - count, next.getDelta()));
        return linkedList;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.origTrack.close();
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public String getHandler() {
        return this.origTrack.getHandler();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractTrack, com.googlecode.mp4parser.authoring.Track
    public List<SampleDependencyTypeBox.Entry> getSampleDependencies() {
        if (this.origTrack.getSampleDependencies() == null || this.origTrack.getSampleDependencies().isEmpty()) {
            return null;
        }
        return this.origTrack.getSampleDependencies().subList(this.fromSample, this.toSample);
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public SampleDescriptionBox getSampleDescriptionBox() {
        return this.origTrack.getSampleDescriptionBox();
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public List<Sample> getSamples() {
        return this.origTrack.getSamples().subList(this.fromSample, this.toSample);
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractTrack, com.googlecode.mp4parser.authoring.Track
    public SubSampleInformationBox getSubsampleInformationBox() {
        return this.origTrack.getSubsampleInformationBox();
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public TrackMetaData getTrackMetaData() {
        return this.origTrack.getTrackMetaData();
    }
}
