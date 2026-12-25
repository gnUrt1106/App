package com.xuannguyen.cmtoppo.download;

import androidx.compose.ui.graphics.vector.DrawCache;
import androidx.emoji2.text.EmojiProcessor;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.MainViewModel$$ExternalSyntheticLambda3;
import com.xuannguyen.cmtoppo.UiText;
import com.xuannguyen.cmtoppo.UiTextKt;
import com.xuannguyen.cmtoppo.core.JobStore;
import com.xuannguyen.cmtoppo.core.SimUpgrade;
import com.xuannguyen.cmtoppo.service.PayloadDelivery;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.VarHandle;
import java.net.HttpURLConnection;
import java.net.URLConnection;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.ReversedListReadOnly;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatcherMatchResult;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RomStagingPipeline {
    private static final Pattern CONTENT_RANGE_PATTERN = Pattern.compile("bytes (\\d+)-(\\d+)/(\\d+)");
    public volatile boolean aborted;
    public volatile DrawCache activeScheduler;
    public final int connectMs;
    public final int connections;
    public final Object etagLock;
    public final int maxChunkRetries;
    public final ConcurrentHashMap mirrorEtags;
    public final Function0 nowMs;
    public final ConcurrentHashMap.KeySetView open;
    public volatile String primaryEtag;
    public final int readMs;

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class Changed extends IOException {
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class ChunkTransientFailure extends IOException {
        public final Long retryAfterMs;
        public final RomDownload.Retryable retryable;

        public ChunkTransientFailure(RomDownload.Retryable retryable, Long l) {
            super(retryable.getMessage(), retryable);
            this.retryable = retryable;
            this.retryAfterMs = l;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class LoadedState {
        public final List chunks;
        public final Map mirrorEtags;
        public final String primaryEtag;

        public LoadedState(String str, Map map, List list) {
            this.primaryEtag = str;
            this.mirrorEtags = map;
            this.chunks = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LoadedState)) {
                return false;
            }
            LoadedState loadedState = (LoadedState) obj;
            return this.primaryEtag.equals(loadedState.primaryEtag) && this.mirrorEtags.equals(loadedState.mirrorEtags) && this.chunks.equals(loadedState.chunks);
        }

        public final int hashCode() {
            return this.chunks.hashCode() + ((this.mirrorEtags.hashCode() + (this.primaryEtag.hashCode() * 31)) * 31);
        }

        public final String toString() {
            return "LoadedState(primaryEtag=" + this.primaryEtag + ", mirrorEtags=" + this.mirrorEtags + ", chunks=" + this.chunks + ")";
        }
    }

    public RomStagingPipeline(int i, int i2, int i3, int i4) {
        int i5 = (i4 & 16) != 0 ? 4 : 0;
        MainViewModel$$ExternalSyntheticLambda3 mainViewModel$$ExternalSyntheticLambda3 = new MainViewModel$$ExternalSyntheticLambda3((byte) 27);
        this.connections = i;
        this.maxChunkRetries = i5;
        this.connectMs = i2;
        this.readMs = i3;
        this.nowMs = mainViewModel$$ExternalSyntheticLambda3;
        this.open = ConcurrentHashMap.newKeySet();
        this.etagLock = new Object();
        this.mirrorEtags = new ConcurrentHashMap();
    }

    /* JADX WARN: Code duplicated, block: B:199:0x0472 A[Catch: all -> 0x0308, LOOP:8: B:198:0x0470->B:199:0x0472, LOOP_END, TryCatch #3 {all -> 0x0308, blocks: (B:110:0x02d6, B:164:0x03ac, B:166:0x03b6, B:167:0x03c2, B:169:0x03ca, B:172:0x03d7, B:197:0x0469, B:199:0x0472, B:200:0x047e, B:202:0x0486, B:203:0x048c, B:204:0x048f, B:207:0x0492, B:208:0x0493, B:98:0x0279), top: B:223:0x0279, inners: #9 }] */
    /* JADX WARN: Code duplicated, block: B:202:0x0486 A[Catch: all -> 0x0308, TryCatch #3 {all -> 0x0308, blocks: (B:110:0x02d6, B:164:0x03ac, B:166:0x03b6, B:167:0x03c2, B:169:0x03ca, B:172:0x03d7, B:197:0x0469, B:199:0x0472, B:200:0x047e, B:202:0x0486, B:203:0x048c, B:204:0x048f, B:207:0x0492, B:208:0x0493, B:98:0x0279), top: B:223:0x0279, inners: #9 }] */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0343, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0344, code lost:
    
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0349, code lost:
    
        if (r11.compareAndSet(null, r0) != false) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x034b, code lost:
    
        r24.disconnect();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v11, types: [java.util.concurrent.atomic.AtomicReference] */
    /* JADX WARN: Type inference failed for: r16v1, types: [androidx.compose.ui.graphics.vector.DrawCache, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.util.concurrent.atomic.AtomicReference] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.concurrent.atomic.AtomicReference] */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.xuannguyen.cmtoppo.download.TransferResult download$default(com.xuannguyen.cmtoppo.download.RomStagingPipeline r24, java.util.List r25, java.io.File r26, final long r27, final java.io.File r29, kotlin.jvm.functions.Function0 r30, kotlin.jvm.functions.Function1 r31, final kotlin.jvm.functions.Function1 r32, kotlin.collections.builders.SetBuilder r33, java.lang.String r34, int r35) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1194
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.download.RomStagingPipeline.download$default(com.xuannguyen.cmtoppo.download.RomStagingPipeline, java.util.List, java.io.File, long, java.io.File, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.collections.builders.SetBuilder, java.lang.String, int):com.xuannguyen.cmtoppo.download.TransferResult");
    }

    public static final void download$lambda$18$checkpoint(Object obj, RomStagingPipeline romStagingPipeline, DrawCache drawCache, AtomicLong atomicLong, AtomicLong atomicLong2, FileChannel fileChannel, AtomicInteger atomicInteger, File file, boolean z) {
        Object next;
        synchronized (obj) {
            try {
                String str = romStagingPipeline.primaryEtag;
                if (str == null) {
                    Collection collectionValues = romStagingPipeline.mirrorEtags.values();
                    collectionValues.getClass();
                    Iterator it = collectionValues.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        String str2 = (String) next;
                        str2.getClass();
                        if (!StringsKt.isBlank(str2) && !StringsKt__StringsJVMKt.startsWith(str2, "W/", false)) {
                            break;
                        }
                    }
                    str = (String) next;
                }
                if (str != null) {
                    long jNanoTime = System.nanoTime();
                    long jDownloadedBytes = drawCache.downloadedBytes();
                    long j = jDownloadedBytes - atomicLong.get();
                    if (j < 0) {
                        j = 0;
                    }
                    long j2 = (jNanoTime - atomicLong2.get()) / 1000000;
                    if (z || j >= 16777216 || j2 >= 15000) {
                        ArrayList arrayListSnapshotPositions = drawCache.snapshotPositions();
                        fileChannel.force(false);
                        atomicInteger.incrementAndGet();
                        download$saveState(romStagingPipeline, file, arrayListSnapshotPositions);
                        atomicLong.set(jDownloadedBytes);
                        atomicLong2.set(jNanoTime);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final void download$lambda$18$sleepInterruptible(RomStagingPipeline romStagingPipeline, AtomicReference atomicReference, long j) {
        long jLongValue = ((Number) romStagingPipeline.nowMs.invoke()).longValue() + j;
        while (!romStagingPipeline.aborted && atomicReference.get() == null) {
            long jLongValue2 = jLongValue - ((Number) romStagingPipeline.nowMs.invoke()).longValue();
            if (jLongValue2 <= 0) {
                return;
            }
            try {
                Thread.sleep(Math.min(jLongValue2, 50L));
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    public static final void download$saveState(RomStagingPipeline romStagingPipeline, File file, ArrayList arrayList) throws JSONException {
        Object next;
        String str = romStagingPipeline.primaryEtag;
        if (str == null) {
            Collection collectionValues = romStagingPipeline.mirrorEtags.values();
            collectionValues.getClass();
            Iterator it = collectionValues.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                String str2 = (String) next;
                str2.getClass();
                if (!StringsKt.isBlank(str2) && !StringsKt__StringsJVMKt.startsWith(str2, "W/", false)) {
                    break;
                }
            }
            str = (String) next;
            if (str == null) {
                return;
            }
        }
        JSONObject jSONObjectM724m = ErrorCode$EnumUnboxingLocalUtility.m724m("etag", str);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Pair pair = (Pair) obj;
            arrayList2.add(new JSONArray().put(((Number) pair.first).longValue()).put(((Number) pair.second).longValue()));
        }
        JSONObject jSONObjectPut = jSONObjectM724m.put("segments", new JSONArray((Collection) arrayList2));
        if (!romStagingPipeline.mirrorEtags.isEmpty()) {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : romStagingPipeline.mirrorEtags.entrySet()) {
                String str3 = (String) entry.getKey();
                String str4 = (String) entry.getValue();
                if (!StringsKt.isBlank(str4) && !StringsKt__StringsJVMKt.startsWith(str4, "W/", false)) {
                    jSONObject.put(str3, str4);
                }
            }
            if (jSONObject.length() > 0) {
                jSONObjectPut.put("mirrorEtags", jSONObject);
            }
        }
        SimUpgrade simUpgrade = JobStore.Companion;
        ErrorCode$EnumUnboxingLocalUtility.m(file, jSONObjectPut);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0040  */
    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    public static StageResult verifyAndStage(File file, File file2, long j, String str, Function0 function0, RomDownloadService$Companion$$ExternalSyntheticLambda4 romDownloadService$Companion$$ExternalSyntheticLambda4, RomDownloadService$Companion$runStagingSession$staged$2 romDownloadService$Companion$runStagingSession$staged$2, File file3) throws RomDownload.Rejected, NoSuchAlgorithmException, IOException {
        Object objCreateFailure;
        str.getClass();
        try {
            String strVerify = ResultKt.verify(file, j, str, function0, romDownloadService$Companion$$ExternalSyntheticLambda4);
            function0.invoke();
            romDownloadService$Companion$runStagingSession$staged$2.invoke(file);
            function0.invoke();
            boolean z = false;
            if (file3 != null) {
                try {
                    objCreateFailure = Boolean.valueOf(!Intrinsics.areEqual(file.getCanonicalFile(), file3.getCanonicalFile()));
                } catch (Throwable th) {
                    objCreateFailure = ResultKt.createFailure(th);
                }
                Object obj = Boolean.TRUE;
                if (objCreateFailure instanceof Result.Failure) {
                    objCreateFailure = obj;
                }
                if (((Boolean) objCreateFailure).booleanValue()) {
                    boolean zExists = file.exists();
                    if (file.delete() || !zExists) {
                        z = true;
                    }
                }
            } else {
                boolean zExists2 = file.exists();
                if (file.delete()) {
                    z = true;
                } else {
                    z = true;
                }
            }
            file2.delete();
            StageResult stageResult = new StageResult();
            stageResult.sha256 = strVerify;
            stageResult.bytesVerified = j;
            stageResult.partPurged = z;
            VarHandle.storeStoreFence();
            return stageResult;
        } catch (RomDownload.Rejected e) {
            file.delete();
            file2.delete();
            throw e;
        }
    }

    public final void disconnect() {
        this.aborted = true;
        ConcurrentHashMap.KeySetView keySetView = this.open;
        keySetView.getClass();
        Iterator it = keySetView.iterator();
        while (it.hasNext()) {
            try {
                ((HttpURLConnection) it.next()).disconnect();
            } catch (Throwable th) {
                ResultKt.createFailure(th);
            }
        }
        DrawCache drawCache = this.activeScheduler;
        if (drawCache != null) {
            synchronized (drawCache.mCachedImage) {
                drawCache.mCachedImage.notifyAll();
            }
        }
    }

    public final void fetchChunk(MirrorSelection mirrorSelection, RangeChunk rangeChunk, long j, FileChannel fileChannel, byte[] bArr, EmojiProcessor emojiProcessor, Function1 function1) throws Throwable {
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2;
        long jFullJitterDelayMs$default;
        long j2;
        j = j;
        String string = mirrorSelection.url.toString();
        string.getClass();
        boolean z = false;
        int i = 0;
        while (!this.aborted && rangeChunk.next.get() <= rangeChunk.end) {
            long j3 = rangeChunk.next.get();
            URLConnection uRLConnectionOpenConnection = mirrorSelection.url.openConnection();
            uRLConnectionOpenConnection.getClass();
            HttpURLConnection httpURLConnection3 = (HttpURLConnection) uRLConnectionOpenConnection;
            ConcurrentHashMap.KeySetView keySetView = this.open;
            keySetView.getClass();
            keySetView.add(httpURLConnection3);
            try {
                httpURLConnection3.setConnectTimeout(this.connectMs);
                httpURLConnection3.setReadTimeout(this.readMs);
                httpURLConnection3.setInstanceFollowRedirects(z);
                httpURLConnection3.setRequestProperty("Accept-Encoding", "identity");
                long j4 = rangeChunk.end;
                StringBuilder sb = new StringBuilder();
                int i2 = i;
                sb.append("bytes=");
                sb.append(j3);
                sb.append("-");
                sb.append(j4);
                httpURLConnection3.setRequestProperty("Range", sb.toString());
                String str = (String) this.mirrorEtags.get(string);
                if (str != null) {
                    if (StringsKt.isBlank(str) || StringsKt__StringsJVMKt.startsWith(str, "W/", false)) {
                        str = null;
                    }
                    if (str != null) {
                        httpURLConnection3.setRequestProperty("If-Range", str);
                    }
                }
                if (this.aborted) {
                    httpURLConnection3.disconnect();
                    ConcurrentHashMap.KeySetView keySetView2 = this.open;
                    keySetView2.getClass();
                    keySetView2.remove(httpURLConnection3);
                    return;
                }
                int responseCode = httpURLConnection3.getResponseCode();
                int i3 = mirrorSelection.index;
                int i4 = rangeChunk.id;
                long j5 = rangeChunk.end;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("DOWNLOAD_HTTP mirror=");
                sb2.append(i3);
                sb2.append(" chunk=");
                sb2.append(i4);
                sb2.append(" status=");
                sb2.append(responseCode);
                sb2.append(" offset=");
                long jWrite = j3;
                sb2.append(jWrite);
                sb2.append(" end=");
                sb2.append(j5);
                sb2.append(" expected=");
                sb2.append(j);
                function1.invoke(sb2.toString());
                if ((500 > responseCode || responseCode >= 600) && responseCode != 408 && responseCode != 429) {
                    if (responseCode != 200 && responseCode != 206) {
                        UiText uiTextText = UiTextKt.text(R.string.error_download_http, Integer.valueOf(responseCode));
                        RomDownload.Rejected rejected = new RomDownload.Rejected(uiTextText.toString());
                        rejected.text = uiTextText;
                        throw rejected;
                    }
                    String headerField = httpURLConnection3.getHeaderField("ETag");
                    if (headerField == null) {
                        headerField = "";
                    }
                    synchronized (this.etagLock) {
                        try {
                            String str2 = (String) this.mirrorEtags.get(string);
                            if (str2 == null) {
                                this.mirrorEtags.put(string, headerField);
                                if (this.primaryEtag == null && !StringsKt.isBlank(headerField) && !StringsKt__StringsJVMKt.startsWith(headerField, "W/", false)) {
                                    this.primaryEtag = headerField;
                                }
                            } else if (!str2.equals(headerField)) {
                                try {
                                    throw new Changed();
                                } catch (Throwable th) {
                                    th = th;
                                    throw th;
                                }
                            }
                            boolean z2 = true;
                            if (responseCode == 200) {
                                Long retryAfterMs$default = PayloadDelivery.parseRetryAfterMs$default(httpURLConnection3.getHeaderField("Retry-After"));
                                if (((ArrayList) emojiProcessor.mGlyphChecker).size() <= 1) {
                                    z2 = false;
                                }
                                if (z2) {
                                    emojiProcessor.recordFailure(mirrorSelection.index, retryAfterMs$default, "range_ignored_200");
                                    throw new ChunkTransientFailure(new RomDownload.Retryable(UiTextKt.text(R.string.error_download_range, new Object[0]), retryAfterMs$default), retryAfterMs$default);
                                }
                                int i5 = i2 + 1;
                                if (i5 > 5) {
                                    httpURLConnection2 = httpURLConnection3;
                                    throw new ChunkTransientFailure(new RomDownload.Retryable(UiTextKt.text(R.string.error_download_range, new Object[0]), null), null);
                                }
                                if (retryAfterMs$default != null) {
                                    jFullJitterDelayMs$default = retryAfterMs$default.longValue();
                                    httpURLConnection2 = httpURLConnection3;
                                } else {
                                    httpURLConnection2 = httpURLConnection3;
                                    jFullJitterDelayMs$default = PayloadDelivery.fullJitterDelayMs$default(i2, 1000L, 15000L, null, 250L, 8);
                                }
                                try {
                                    httpURLConnection2.disconnect();
                                    download$lambda$18$sleepInterruptible(this, new AtomicReference(null), jFullJitterDelayMs$default);
                                    httpURLConnection2.disconnect();
                                    ConcurrentHashMap.KeySetView keySetView3 = this.open;
                                    keySetView3.getClass();
                                    keySetView3.remove(httpURLConnection2);
                                    i = i5;
                                    z = false;
                                } catch (Throwable th2) {
                                    th = th2;
                                    httpURLConnection = httpURLConnection2;
                                }
                                th = th2;
                                httpURLConnection = httpURLConnection2;
                                httpURLConnection.disconnect();
                                ConcurrentHashMap.KeySetView keySetView4 = this.open;
                                keySetView4.getClass();
                                keySetView4.remove(httpURLConnection);
                                throw th;
                            }
                            i = i2;
                            String headerField2 = httpURLConnection3.getHeaderField("Content-Encoding");
                            if (headerField2 != null && !headerField2.equalsIgnoreCase("identity")) {
                                UiText uiTextText2 = UiTextKt.text(R.string.error_download_encoding, new Object[0]);
                                RomDownload.Rejected rejected2 = new RomDownload.Rejected(uiTextText2.toString());
                                rejected2.text = uiTextText2;
                                throw rejected2;
                            }
                            String headerField3 = httpURLConnection3.getHeaderField("Content-Range");
                            if (headerField3 == null) {
                                headerField3 = "";
                            }
                            Matcher matcher = CONTENT_RANGE_PATTERN.matcher(headerField3);
                            matcher.getClass();
                            MatcherMatchResult matcherMatchResult = !matcher.matches() ? null : new MatcherMatchResult(matcher, headerField3);
                            if (matcherMatchResult == null) {
                                UiText uiTextText3 = UiTextKt.text(R.string.error_download_range, new Object[0]);
                                RomDownload.Rejected rejected3 = new RomDownload.Rejected(uiTextText3.toString());
                                rejected3.text = uiTextText3;
                                throw rejected3;
                            }
                            String str3 = (String) ((ReversedListReadOnly) matcherMatchResult.getGroupValues()).get(1);
                            String str4 = (String) ((ReversedListReadOnly) matcherMatchResult.getGroupValues()).get(2);
                            String str5 = (String) ((ReversedListReadOnly) matcherMatchResult.getGroupValues()).get(3);
                            if (Long.parseLong(str3) == jWrite) {
                                httpURLConnection = httpURLConnection3;
                                try {
                                    if (Long.parseLong(str4) == rangeChunk.end && Long.parseLong(str5) == j) {
                                        long headerFieldLong = httpURLConnection.getHeaderFieldLong("Content-Length", -1L);
                                        if (headerFieldLong != -1) {
                                            j2 = 1;
                                            if (headerFieldLong != (rangeChunk.end + 1) - jWrite) {
                                                UiText uiTextText4 = UiTextKt.text(R.string.error_download_size, new Object[0]);
                                                RomDownload.Rejected rejected4 = new RomDownload.Rejected(uiTextText4.toString());
                                                rejected4.text = uiTextText4;
                                                throw rejected4;
                                            }
                                        } else {
                                            j2 = 1;
                                        }
                                        InputStream inputStream = httpURLConnection.getInputStream();
                                        while (true) {
                                            try {
                                                int i6 = inputStream.read(bArr);
                                                if (i6 < 0) {
                                                    String str6 = string;
                                                    inputStream.close();
                                                    if (jWrite != rangeChunk.end + j2) {
                                                        emojiProcessor.recordFailure(mirrorSelection.index, null, "truncated_stream");
                                                        throw new ChunkTransientFailure(new RomDownload.Retryable(UiTextKt.text(R.string.error_download_cut, new Object[0]), null), null);
                                                    }
                                                    httpURLConnection.disconnect();
                                                    ConcurrentHashMap.KeySetView keySetView5 = this.open;
                                                    keySetView5.getClass();
                                                    keySetView5.remove(httpURLConnection);
                                                    string = str6;
                                                    z = false;
                                                    break;
                                                }
                                                String str7 = string;
                                                if (((long) i6) + jWrite > rangeChunk.end + j2) {
                                                    UiText uiTextText5 = UiTextKt.text(R.string.error_download_excess, new Object[0]);
                                                    RomDownload.Rejected rejected5 = new RomDownload.Rejected(uiTextText5.toString());
                                                    rejected5.text = uiTextText5;
                                                    throw rejected5;
                                                }
                                                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, 0, i6);
                                                while (byteBufferWrap.hasRemaining()) {
                                                    jWrite += (long) fileChannel.write(byteBufferWrap, jWrite);
                                                }
                                                rangeChunk.next.set(jWrite);
                                                string = str7;
                                            } catch (Throwable th3) {
                                                try {
                                                    throw th3;
                                                } catch (Throwable th4) {
                                                    ResultKt.closeFinally(inputStream, th3);
                                                    throw th4;
                                                }
                                            }
                                            th = th;
                                            httpURLConnection.disconnect();
                                            ConcurrentHashMap.KeySetView keySetView6 = this.open;
                                            keySetView6.getClass();
                                            keySetView6.remove(httpURLConnection);
                                            throw th;
                                        }
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                }
                            }
                            UiText uiTextText6 = UiTextKt.text(R.string.error_download_offset, new Object[0]);
                            RomDownload.Rejected rejected6 = new RomDownload.Rejected(uiTextText6.toString());
                            rejected6.text = uiTextText6;
                            throw rejected6;
                        } catch (Throwable th6) {
                            th = th6;
                        }
                    }
                }
                Long retryAfterMs$default2 = (responseCode == 429 || responseCode == 503) ? PayloadDelivery.parseRetryAfterMs$default(httpURLConnection3.getHeaderField("Retry-After")) : null;
                emojiProcessor.recordFailure(mirrorSelection.index, retryAfterMs$default2, "http_" + responseCode);
                throw new ChunkTransientFailure(new RomDownload.Retryable(UiTextKt.text(R.string.error_download_http_retry, Integer.valueOf(responseCode)), retryAfterMs$default2), retryAfterMs$default2);
            } catch (Throwable th7) {
                th = th7;
                httpURLConnection = httpURLConnection3;
            }
        }
    }
}
