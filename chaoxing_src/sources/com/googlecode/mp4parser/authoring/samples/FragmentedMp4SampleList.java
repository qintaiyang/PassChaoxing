package com.googlecode.mp4parser.authoring.samples;

import com.coremedia.iso.IsoFile;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.Container;
import com.coremedia.iso.boxes.TrackBox;
import com.coremedia.iso.boxes.fragment.MovieFragmentBox;
import com.coremedia.iso.boxes.fragment.TrackExtendsBox;
import com.coremedia.iso.boxes.fragment.TrackFragmentBox;
import com.coremedia.iso.boxes.fragment.TrackFragmentHeaderBox;
import com.coremedia.iso.boxes.fragment.TrackRunBox;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.util.CastUtils;
import com.googlecode.mp4parser.util.Path;
import java.io.IOException;
import java.lang.ref.SoftReference;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class FragmentedMp4SampleList extends AbstractList<Sample> {
    private List<TrackFragmentBox> allTrafs;
    private int[] firstSamples;
    IsoFile[] fragments;
    private SoftReference<Sample>[] sampleCache;
    Container topLevel;
    TrackBox trackBox;
    TrackExtendsBox trex;
    private Map<TrackRunBox, SoftReference<ByteBuffer>> trunDataCache = new HashMap();
    private int size_ = -1;

    private List<TrackFragmentBox> initAllFragments() {
        List<TrackFragmentBox> list = this.allTrafs;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = this.topLevel.getBoxes(MovieFragmentBox.class).iterator();
        while (it.hasNext()) {
            for (TrackFragmentBox trackFragmentBox : ((MovieFragmentBox) it.next()).getBoxes(TrackFragmentBox.class)) {
                if (trackFragmentBox.getTrackFragmentHeaderBox().getTrackId() == this.trackBox.getTrackHeaderBox().getTrackId()) {
                    arrayList.add(trackFragmentBox);
                }
            }
        }
        IsoFile[] isoFileArr = this.fragments;
        if (isoFileArr != null) {
            for (IsoFile isoFile : isoFileArr) {
                Iterator it2 = isoFile.getBoxes(MovieFragmentBox.class).iterator();
                while (it2.hasNext()) {
                    for (TrackFragmentBox trackFragmentBox2 : ((MovieFragmentBox) it2.next()).getBoxes(TrackFragmentBox.class)) {
                        if (trackFragmentBox2.getTrackFragmentHeaderBox().getTrackId() == this.trackBox.getTrackHeaderBox().getTrackId()) {
                            arrayList.add(trackFragmentBox2);
                        }
                    }
                }
            }
        }
        this.allTrafs = arrayList;
        this.firstSamples = new int[arrayList.size()];
        int trafSize = 1;
        for (int i11 = 0; i11 < this.allTrafs.size(); i11++) {
            this.firstSamples[i11] = trafSize;
            trafSize += getTrafSize(this.allTrafs.get(i11));
        }
        return arrayList;
    }

    @Override // java.util.AbstractList, java.util.List
    public Sample get(int i11) {
        long sampleSize;
        long defaultSampleSize;
        Sample sample;
        SoftReference<Sample> softReference = this.sampleCache[i11];
        if (softReference != null && (sample = softReference.get()) != null) {
            return sample;
        }
        int i12 = i11 + 1;
        int length = this.firstSamples.length;
        do {
            length--;
        } while (i12 - this.firstSamples[length] < 0);
        TrackFragmentBox trackFragmentBox = this.allTrafs.get(length);
        int i13 = i12 - this.firstSamples[length];
        MovieFragmentBox movieFragmentBox = (MovieFragmentBox) trackFragmentBox.getParent();
        int size = 0;
        for (Box box : trackFragmentBox.getBoxes()) {
            if (box instanceof TrackRunBox) {
                TrackRunBox trackRunBox = (TrackRunBox) box;
                int i14 = i13 - size;
                if (trackRunBox.getEntries().size() >= i14) {
                    List<TrackRunBox.Entry> entries = trackRunBox.getEntries();
                    TrackFragmentHeaderBox trackFragmentHeaderBox = trackFragmentBox.getTrackFragmentHeaderBox();
                    boolean zIsSampleSizePresent = trackRunBox.isSampleSizePresent();
                    boolean zHasDefaultSampleSize = trackFragmentHeaderBox.hasDefaultSampleSize();
                    long dataOffset = 0;
                    if (zIsSampleSizePresent) {
                        sampleSize = 0;
                    } else {
                        if (zHasDefaultSampleSize) {
                            defaultSampleSize = trackFragmentHeaderBox.getDefaultSampleSize();
                        } else {
                            TrackExtendsBox trackExtendsBox = this.trex;
                            if (trackExtendsBox == null) {
                                throw new RuntimeException("File doesn't contain trex box but track fragments aren't fully self contained. Cannot determine sample size.");
                            }
                            defaultSampleSize = trackExtendsBox.getDefaultSampleSize();
                        }
                        sampleSize = defaultSampleSize;
                    }
                    SoftReference<ByteBuffer> softReference2 = this.trunDataCache.get(trackRunBox);
                    ByteBuffer byteBuffer = softReference2 != null ? softReference2.get() : null;
                    if (byteBuffer == null) {
                        Container parent = movieFragmentBox;
                        if (trackFragmentHeaderBox.hasBaseDataOffset()) {
                            dataOffset = trackFragmentHeaderBox.getBaseDataOffset();
                            parent = movieFragmentBox.getParent();
                        }
                        if (trackRunBox.isDataOffsetPresent()) {
                            dataOffset += trackRunBox.getDataOffset();
                        }
                        Iterator<TrackRunBox.Entry> it = entries.iterator();
                        int sampleSize2 = 0;
                        while (it.hasNext()) {
                            sampleSize2 = zIsSampleSizePresent ? (int) (sampleSize2 + it.next().getSampleSize()) : (int) (sampleSize2 + sampleSize);
                        }
                        try {
                            byteBuffer = parent.getByteBuffer(dataOffset, sampleSize2);
                            this.trunDataCache.put(trackRunBox, new SoftReference<>(byteBuffer));
                        } catch (IOException e11) {
                            throw new RuntimeException(e11);
                        }
                    }
                    final ByteBuffer byteBuffer2 = byteBuffer;
                    int i15 = 0;
                    int sampleSize3 = 0;
                    while (i15 < i14) {
                        ByteBuffer byteBuffer3 = byteBuffer2;
                        sampleSize3 = (int) (zIsSampleSizePresent ? sampleSize3 + entries.get(i15).getSampleSize() : sampleSize3 + sampleSize);
                        i15++;
                        byteBuffer2 = byteBuffer3;
                    }
                    if (zIsSampleSizePresent) {
                        sampleSize = entries.get(i14).getSampleSize();
                    }
                    final long j11 = sampleSize;
                    final int i16 = sampleSize3;
                    Sample sample2 = new Sample() { // from class: com.googlecode.mp4parser.authoring.samples.FragmentedMp4SampleList.1
                        @Override // com.googlecode.mp4parser.authoring.Sample
                        public ByteBuffer asByteBuffer() {
                            return (ByteBuffer) ((ByteBuffer) byteBuffer2.position(i16)).slice().limit(CastUtils.l2i(j11));
                        }

                        @Override // com.googlecode.mp4parser.authoring.Sample
                        public long getSize() {
                            return j11;
                        }

                        @Override // com.googlecode.mp4parser.authoring.Sample
                        public void writeTo(WritableByteChannel writableByteChannel) throws IOException {
                            writableByteChannel.write(asByteBuffer());
                        }
                    };
                    this.sampleCache[i11] = new SoftReference<>(sample2);
                    return sample2;
                }
                size += trackRunBox.getEntries().size();
            }
        }
        throw new RuntimeException("Couldn't find sample in the traf I was looking");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        int i11 = this.size_;
        if (i11 != -1) {
            return i11;
        }
        Iterator it = this.topLevel.getBoxes(MovieFragmentBox.class).iterator();
        int sampleCount = 0;
        while (it.hasNext()) {
            for (TrackFragmentBox trackFragmentBox : ((MovieFragmentBox) it.next()).getBoxes(TrackFragmentBox.class)) {
                if (trackFragmentBox.getTrackFragmentHeaderBox().getTrackId() == this.trackBox.getTrackHeaderBox().getTrackId()) {
                    sampleCount = (int) (sampleCount + ((TrackRunBox) trackFragmentBox.getBoxes(TrackRunBox.class).get(0)).getSampleCount());
                }
            }
        }
        for (IsoFile isoFile : this.fragments) {
            Iterator it2 = isoFile.getBoxes(MovieFragmentBox.class).iterator();
            while (it2.hasNext()) {
                for (TrackFragmentBox trackFragmentBox2 : ((MovieFragmentBox) it2.next()).getBoxes(TrackFragmentBox.class)) {
                    if (trackFragmentBox2.getTrackFragmentHeaderBox().getTrackId() == this.trackBox.getTrackHeaderBox().getTrackId()) {
                        sampleCount = (int) (sampleCount + ((TrackRunBox) trackFragmentBox2.getBoxes(TrackRunBox.class).get(0)).getSampleCount());
                    }
                }
            }
        }
        this.size_ = sampleCount;
        return sampleCount;
    }

    public FragmentedMp4SampleList(long j11, Container container, IsoFile... isoFileArr) {
        this.trackBox = null;
        this.trex = null;
        this.topLevel = container;
        this.fragments = isoFileArr;
        for (TrackBox trackBox : Path.getPaths(container, "moov[0]/trak")) {
            if (trackBox.getTrackHeaderBox().getTrackId() == j11) {
                this.trackBox = trackBox;
            }
        }
        if (this.trackBox != null) {
            for (TrackExtendsBox trackExtendsBox : Path.getPaths(container, "moov[0]/mvex[0]/trex")) {
                if (trackExtendsBox.getTrackId() == this.trackBox.getTrackHeaderBox().getTrackId()) {
                    this.trex = trackExtendsBox;
                }
            }
            this.sampleCache = (SoftReference[]) Array.newInstance((Class<?>) SoftReference.class, size());
            initAllFragments();
            return;
        }
        throw new RuntimeException("This MP4 does not contain track " + j11);
    }

    private int getTrafSize(TrackFragmentBox trackFragmentBox) {
        List<Box> boxes = trackFragmentBox.getBoxes();
        int iL2i = 0;
        for (int i11 = 0; i11 < boxes.size(); i11++) {
            Box box = boxes.get(i11);
            if (box instanceof TrackRunBox) {
                iL2i += CastUtils.l2i(((TrackRunBox) box).getSampleCount());
            }
        }
        return iL2i;
    }
}
