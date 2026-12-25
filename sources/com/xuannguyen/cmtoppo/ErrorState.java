package com.xuannguyen.cmtoppo;

import android.graphics.Paint;
import android.text.Spannable;
import android.text.SpannableString;
import androidx.compose.runtime.ParcelableSnapshotMutableLongState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.Recomposer$join$2;
import androidx.emoji2.text.EmojiProcessor;
import androidx.emoji2.text.TypefaceEmojiRasterizer;
import androidx.emoji2.text.TypefaceEmojiSpan;
import androidx.emoji2.text.UnprecomputeTextOnModificationSpannable;
import com.xuannguyen.cmtoppo.core.JobStore;
import com.xuannguyen.cmtoppo.core.LedgerQuery;
import com.xuannguyen.cmtoppo.core.RawJobDiskFacts;
import com.xuannguyen.cmtoppo.core.RomProfileKt;
import com.xuannguyen.cmtoppo.core.SimUpgrade;
import com.xuannguyen.cmtoppo.core.UeCatalog;
import com.xuannguyen.cmtoppo.core.UeCatalog$Store$CachedEnvelope;
import java.io.File;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.time.Instant;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;
import okhttp3.Cache;
import okhttp3.Headers;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RealConnection$newWebSocketStreams$1;
import okhttp3.internal.ws.RealWebSocket;
import okhttp3.internal.ws.WebSocketExtensions;
import okio.ByteString;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class ErrorState implements EmojiProcessor.EmojiProcessCallback, Flow {
    public Object active$delegate;
    public Object revision$delegate;

    public ErrorState(File file) {
        this.active$delegate = file;
        this.revision$delegate = new HashMap(4);
    }

    public synchronized UeCatalog.Accepted cached(String str, byte[] bArr, Instant instant) {
        Object objCreateFailure;
        Object obj = null;
        try {
            File file = new File((File) this.active$delegate, str.concat(".json"));
            if (!file.isFile()) {
                return null;
            }
            long jLastModified = file.lastModified();
            long length = file.length();
            String strSha256 = RomProfileKt.sha256(bArr);
            UeCatalog$Store$CachedEnvelope ueCatalog$Store$CachedEnvelope = (UeCatalog$Store$CachedEnvelope) ((HashMap) this.revision$delegate).get(str);
            if (ueCatalog$Store$CachedEnvelope != null) {
                if (ueCatalog$Store$CachedEnvelope.mtime != jLastModified || ueCatalog$Store$CachedEnvelope.length != length || !ueCatalog$Store$CachedEnvelope.keySha256.equals(strSha256)) {
                    ueCatalog$Store$CachedEnvelope = null;
                }
                if (ueCatalog$Store$CachedEnvelope != null) {
                    return ueCatalog$Store$CachedEnvelope.accepted.expiresAt.isAfter(instant) ? ueCatalog$Store$CachedEnvelope.accepted : null;
                }
            }
            byte[] bytes = FilesKt.readBytes(file);
            String strSha257 = RomProfileKt.sha256(bytes);
            UeCatalog$Store$CachedEnvelope ueCatalog$Store$CachedEnvelope2 = (UeCatalog$Store$CachedEnvelope) ((HashMap) this.revision$delegate).get(str);
            if (ueCatalog$Store$CachedEnvelope2 != null) {
                if (ueCatalog$Store$CachedEnvelope2.mtime != jLastModified || ueCatalog$Store$CachedEnvelope2.length != bytes.length || !ueCatalog$Store$CachedEnvelope2.sha256.equals(strSha257) || !ueCatalog$Store$CachedEnvelope2.keySha256.equals(strSha256)) {
                    ueCatalog$Store$CachedEnvelope2 = null;
                }
                if (ueCatalog$Store$CachedEnvelope2 != null) {
                    return ueCatalog$Store$CachedEnvelope2.accepted.expiresAt.isAfter(instant) ? ueCatalog$Store$CachedEnvelope2.accepted : null;
                }
            }
            Regex regex = UeCatalog.HEX64;
            UeCatalog.Accepted acceptedOpen = UeCatalog.open(new String(bytes, Charsets.UTF_8), bArr, str, instant, 0L);
            ((HashMap) this.revision$delegate).put(str, new UeCatalog$Store$CachedEnvelope(jLastModified, bytes.length, strSha257, strSha256, acceptedOpen));
            objCreateFailure = acceptedOpen;
            Object obj2 = objCreateFailure;
            if (!(obj2 instanceof Result.Failure)) {
                obj = obj2;
            }
            return (UeCatalog.Accepted) obj;
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public Object collect(FlowCollector flowCollector, Continuation continuation) {
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ChannelFlowTransformLatest channelFlowTransformLatest = (ChannelFlowTransformLatest) this.active$delegate;
        Recomposer$join$2 recomposer$join$2 = (Recomposer$join$2) this.revision$delegate;
        MainActivityKt$App$2$1$1$2 mainActivityKt$App$2$1$1$2 = new MainActivityKt$App$2$1$1$2((byte) 3);
        mainActivityKt$App$2$1$1$2.$installConfirmation = ref$BooleanRef;
        mainActivityKt$App$2$1$1$2.$context = flowCollector;
        mainActivityKt$App$2$1$1$2.$vm = recomposer$join$2;
        VarHandle.storeStoreFence();
        Object objCollect = channelFlowTransformLatest.collect(mainActivityKt$App$2$1$1$2, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }

    public byte[] decodeStrict(int i, String str) throws IOException {
        byte[] bArr = (byte[]) this.revision$delegate;
        if (i < 0 || str.length() - i < 0) {
            Util$$ExternalSyntheticLambda2.m$2("invalid offset and/or length specified");
            return null;
        }
        if ((i & 1) != 0) {
            Util$$ExternalSyntheticLambda2.m$3("a hexadecimal encoding must have an even number of characters");
            return null;
        }
        int i2 = i >>> 1;
        byte[] bArr2 = new byte[i2];
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = i3 + 1;
            byte b = bArr[str.charAt(i3)];
            i3 += 2;
            int i6 = bArr[str.charAt(i5)] | (b << 4);
            if (i6 < 0) {
                Util$$ExternalSyntheticLambda2.m$3("invalid characters encountered in Hex string");
                return null;
            }
            bArr2[i4] = (byte) i6;
        }
        return bArr2;
    }

    public synchronized String etag(String str, String str2) {
        Object obj;
        Object objCreateFailure;
        String strOptString;
        str2.getClass();
        obj = null;
        try {
            JSONObject jSONObject = new JSONObject(FilesKt.readText(new File((File) this.active$delegate, str.concat(".etag")), Charsets.UTF_8));
            strOptString = jSONObject.optString("etag");
            strOptString.getClass();
            if (StringsKt.isBlank(strOptString) || !Intrinsics.areEqual(jSONObject.optString("scope"), str2)) {
                objCreateFailure = strOptString;
                objCreateFailure = null;
            }
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        objCreateFailure = strOptString;
        if (!(objCreateFailure instanceof Result.Failure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UiText get(ErrorSource errorSource) {
        UiText uiText;
        AppError appError = (AppError) ((Map) ((ParcelableSnapshotMutableState) this.active$delegate).getValue()).get(errorSource);
        return (appError == null || (uiText = appError.text) == null) ? new UiText(0, (List) null, (String) (0 == true ? 1 : 0), 15) : uiText;
    }

    public AppError getCurrent() {
        Collection collectionValues = ((Map) ((ParcelableSnapshotMutableState) this.active$delegate).getValue()).values();
        collectionValues.getClass();
        Object next = null;
        if (collectionValues instanceof List) {
            List list = (List) collectionValues;
            if (!list.isEmpty()) {
                next = list.get(list.size() - 1);
            }
        } else {
            Iterator it = collectionValues.iterator();
            if (it.hasNext()) {
                next = it.next();
                while (it.hasNext()) {
                    next = it.next();
                }
            }
        }
        return (AppError) next;
    }

    @Override // androidx.emoji2.text.EmojiProcessor.EmojiProcessCallback
    public Object getResult() {
        return (UnprecomputeTextOnModificationSpannable) this.active$delegate;
    }

    @Override // androidx.emoji2.text.EmojiProcessor.EmojiProcessCallback
    public boolean handleEmoji(CharSequence charSequence, int i, int i2, TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
        if ((typefaceEmojiRasterizer.mCache & 4) > 0) {
            return true;
        }
        if (((UnprecomputeTextOnModificationSpannable) this.active$delegate) == null) {
            this.active$delegate = new UnprecomputeTextOnModificationSpannable(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((ByteString.Companion) this.revision$delegate).getClass();
        TypefaceEmojiSpan typefaceEmojiSpan = new TypefaceEmojiSpan();
        typefaceEmojiSpan.mTmpFontMetrics = new Paint.FontMetricsInt();
        typefaceEmojiSpan.mWidth = (short) -1;
        typefaceEmojiSpan.mRatio = 1.0f;
        typefaceEmojiSpan.mRasterizer = typefaceEmojiRasterizer;
        VarHandle.storeStoreFence();
        ((UnprecomputeTextOnModificationSpannable) this.active$delegate).setSpan(typefaceEmojiSpan, i, i2, 33);
        return true;
    }

    public synchronized long highest(String str) {
        Object objCreateFailure;
        File fileHighestFile = highestFile(str);
        long jLegacyHighest = 0;
        if (!fileHighestFile.isFile()) {
            if (!str.equals("cmtopus-ue-offers")) {
                jLegacyHighest = legacyHighest();
            }
            return jLegacyHighest;
        }
        try {
            objCreateFailure = Long.valueOf(Long.parseLong(StringsKt.trim(FilesKt.readText(fileHighestFile, Charsets.UTF_8)).toString()));
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = 0L;
        }
        return ((Number) objCreateFailure).longValue();
    }

    public File highestFile(String str) {
        return new File((File) this.active$delegate, str.equals("cmtopus-ue-offers") ? "highest.offers" : "highest.runtime");
    }

    public long legacyHighest() {
        Object objCreateFailure;
        try {
            objCreateFailure = Long.valueOf(Long.parseLong(StringsKt.trim(FilesKt.readText(new File((File) this.active$delegate, "highest"), Charsets.UTF_8)).toString()));
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = 0L;
        }
        return ((Number) objCreateFailure).longValue();
    }

    public void multiplyH(byte[] bArr) {
        long[] jArr = ((long[][]) this.revision$delegate)[bArr[15] & 255];
        long j = jArr[0];
        long j2 = jArr[1];
        for (int i = 14; i >= 0; i--) {
            long[] jArr2 = ((long[][]) this.revision$delegate)[bArr[i] & 255];
            long j3 = j2 << 56;
            j2 = ((j2 >>> 8) | (j << 56)) ^ jArr2[1];
            j = (((((j >>> 8) ^ jArr2[0]) ^ j3) ^ (j3 >>> 1)) ^ (j3 >>> 2)) ^ (j3 >>> 7);
        }
        ResultKt.longToBigEndian(j, bArr, 0);
        ResultKt.longToBigEndian(j2, bArr, 8);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00de A[PHI: r10 r12 r14
      0x00de: PHI (r10v4 java.lang.Integer) = (r10v3 java.lang.Integer), (r10v8 java.lang.Integer) binds: [B:53:0x010b, B:35:0x00d4] A[DONT_GENERATE, DONT_INLINE]
      0x00de: PHI (r12v7 java.lang.Integer) = (r12v5 java.lang.Integer), (r12v3 java.lang.Integer) binds: [B:53:0x010b, B:35:0x00d4] A[DONT_GENERATE, DONT_INLINE]
      0x00de: PHI (r14v15 boolean) = (r14v9 boolean), (r14v18 boolean) binds: [B:53:0x010b, B:35:0x00d4] A[DONT_GENERATE, DONT_INLINE]] */
    public void onResponse(RealCall realCall, Response response) {
        String strSubstring;
        Cache.RealCacheRequest realCacheRequest = response.exchange;
        try {
            ((RealWebSocket) this.active$delegate).checkUpgradeSuccess$okhttp(response, realCacheRequest);
            RealConnection$newWebSocketStreams$1 realConnection$newWebSocketStreams$1NewWebSocketStreams = realCacheRequest.newWebSocketStreams();
            Headers headers = response.headers;
            int size = headers.size();
            int i = 0;
            int i2 = 0;
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = false;
            Integer intOrNull = null;
            Integer intOrNull2 = null;
            while (i2 < size) {
                if (StringsKt__StringsJVMKt.equals(headers.name(i2), "Sec-WebSocket-Extensions")) {
                    String strValue = headers.value(i2);
                    int i3 = i;
                    while (true) {
                        int i4 = 1;
                        if (i3 >= strValue.length()) {
                            break;
                        }
                        headers = headers;
                        int iDelimiterOffset$default = Util.delimiterOffset$default(strValue, ',', i3, i, 4);
                        int iDelimiterOffset = Util.delimiterOffset(strValue, ';', i3, iDelimiterOffset$default);
                        int iIndexOfFirstNonAsciiWhitespace = Util.indexOfFirstNonAsciiWhitespace(i3, iDelimiterOffset, strValue);
                        String strSubstring2 = strValue.substring(iIndexOfFirstNonAsciiWhitespace, Util.indexOfLastNonAsciiWhitespace(iIndexOfFirstNonAsciiWhitespace, iDelimiterOffset, strValue));
                        i3 = iDelimiterOffset + 1;
                        if (strSubstring2.equalsIgnoreCase("permessage-deflate")) {
                            if (z) {
                                z4 = true;
                            }
                            while (i3 < iDelimiterOffset$default) {
                                int iDelimiterOffset2 = Util.delimiterOffset(strValue, ';', i3, iDelimiterOffset$default);
                                int iDelimiterOffset3 = Util.delimiterOffset(strValue, '=', i3, iDelimiterOffset2);
                                int iIndexOfFirstNonAsciiWhitespace2 = Util.indexOfFirstNonAsciiWhitespace(i3, iDelimiterOffset3, strValue);
                                String strSubstring3 = strValue.substring(iIndexOfFirstNonAsciiWhitespace2, Util.indexOfLastNonAsciiWhitespace(iIndexOfFirstNonAsciiWhitespace2, iDelimiterOffset3, strValue));
                                if (iDelimiterOffset3 < iDelimiterOffset2) {
                                    int iIndexOfFirstNonAsciiWhitespace3 = Util.indexOfFirstNonAsciiWhitespace(iDelimiterOffset3 + 1, iDelimiterOffset2, strValue);
                                    String strSubstring4 = strValue.substring(iIndexOfFirstNonAsciiWhitespace3, Util.indexOfLastNonAsciiWhitespace(iIndexOfFirstNonAsciiWhitespace3, iDelimiterOffset2, strValue));
                                    iDelimiterOffset$default = iDelimiterOffset$default;
                                    strValue = strValue;
                                    if (strSubstring4.length() >= 2 && StringsKt.startsWith$default((CharSequence) "\"", strSubstring4) && StringsKt.endsWith$default((CharSequence) strSubstring4, "\"")) {
                                        strSubstring = strSubstring4.substring(i4, strSubstring4.length() - 1);
                                    } else {
                                        strSubstring = strSubstring4;
                                    }
                                } else {
                                    iDelimiterOffset$default = iDelimiterOffset$default;
                                    strValue = strValue;
                                    strSubstring = null;
                                }
                                i3 = iDelimiterOffset2 + 1;
                                if (strSubstring3.equalsIgnoreCase("client_max_window_bits")) {
                                    if (intOrNull != null) {
                                        z4 = true;
                                    }
                                    intOrNull = strSubstring != null ? StringsKt__StringsJVMKt.toIntOrNull(strSubstring) : null;
                                    if (intOrNull == null) {
                                        z4 = true;
                                    }
                                } else if (strSubstring3.equalsIgnoreCase("client_no_context_takeover")) {
                                    if (z2) {
                                        z4 = true;
                                    }
                                    if (strSubstring != null) {
                                        z4 = true;
                                    }
                                    z2 = true;
                                } else {
                                    if (strSubstring3.equalsIgnoreCase("server_max_window_bits")) {
                                        if (intOrNull2 != null) {
                                            z4 = true;
                                        }
                                        intOrNull2 = strSubstring != null ? StringsKt__StringsJVMKt.toIntOrNull(strSubstring) : null;
                                        if (intOrNull2 == null) {
                                        }
                                    } else if (strSubstring3.equalsIgnoreCase("server_no_context_takeover")) {
                                        if (z3) {
                                            z4 = true;
                                        }
                                        if (strSubstring != null) {
                                            z4 = true;
                                        }
                                        z3 = true;
                                    }
                                    z4 = true;
                                }
                                i4 = 1;
                            }
                            i = 0;
                            z = true;
                        } else {
                            i = 0;
                            z4 = true;
                        }
                    }
                }
                i2++;
                headers = headers;
                i = 0;
            }
            WebSocketExtensions webSocketExtensions = new WebSocketExtensions();
            webSocketExtensions.perMessageDeflate = z;
            webSocketExtensions.clientMaxWindowBits = intOrNull;
            webSocketExtensions.clientNoContextTakeover = z2;
            webSocketExtensions.serverMaxWindowBits = intOrNull2;
            webSocketExtensions.serverNoContextTakeover = z3;
            webSocketExtensions.unknownValues = z4;
            VarHandle.storeStoreFence();
            ((RealWebSocket) this.active$delegate).extensions = webSocketExtensions;
            if (z4 || intOrNull != null || (intOrNull2 != null && !new IntRange(8, 15, 1).contains(intOrNull2.intValue()))) {
                RealWebSocket realWebSocket = (RealWebSocket) this.active$delegate;
                synchronized (realWebSocket) {
                    realWebSocket.messageAndCloseQueue.clear();
                    realWebSocket.close(1010, "unexpected Sec-WebSocket-Extensions in response header");
                }
            }
            try {
                ((RealWebSocket) this.active$delegate).initReaderAndWriter(Util.okHttpName + " WebSocket " + ((Request) this.revision$delegate).url.redact(), realConnection$newWebSocketStreams$1NewWebSocketStreams);
                RealWebSocket realWebSocket2 = (RealWebSocket) this.active$delegate;
                realWebSocket2.listener.onOpen(realWebSocket2, response);
                ((RealWebSocket) this.active$delegate).loopReader();
            } catch (Exception e) {
                ((RealWebSocket) this.active$delegate).failWebSocket(e, null);
            }
        } catch (IOException e2) {
            ((RealWebSocket) this.active$delegate).failWebSocket(e2, response);
            Util.closeQuietly(response);
            if (realCacheRequest != null) {
                realCacheRequest.bodyComplete(true, true, null);
            }
        }
    }

    public Pair openWithLegacySelfHeal(String str, String str2, byte[] bArr, Instant instant) {
        try {
            return new Pair(UeCatalog.open(str2, bArr, str, instant, highest(str)), Boolean.FALSE);
        } catch (UeCatalog.Rejected e) {
            if (!e.code.equals("VERSION") || str.equals("cmtopus-ue-offers") || highestFile(str).isFile() || !new File((File) this.active$delegate, "highest").isFile()) {
                throw e;
            }
            return new Pair(UeCatalog.open(str2, bArr, str, instant, 0L), Boolean.TRUE);
        }
    }

    public void persistHighest(String str, long j, boolean z) {
        File fileHighestFile = highestFile(str);
        if (z || !fileHighestFile.isFile() || j > highest(str)) {
            SimUpgrade simUpgrade = JobStore.Companion;
            SimUpgrade.atomic(fileHighestFile, String.valueOf(j));
        }
        if (str.equals("cmtopus-ue-offers") || j <= legacyHighest()) {
            return;
        }
        SimUpgrade simUpgrade2 = JobStore.Companion;
        SimUpgrade.atomic(new File((File) this.active$delegate, "highest"), String.valueOf(j));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0077  */
    public synchronized String rawCachedRuntime(byte[] bArr, Instant instant) {
        String str;
        Object objCreateFailure;
        byte[] bArr2;
        Instant instant2;
        Object objCreateFailure2;
        long j = -1;
        str = null;
        for (Pair pair : UnsignedKt.listOf((Object[]) new Pair[]{new Pair("cmtopus-ue-runtime-lite", "cmtopus-ue-runtime-lite"), new Pair("cmtopus-ue-runtime-single", "cmtopus-ue-runtime"), new Pair("cmtopus-ue-runtime", "cmtopus-ue-runtime")})) {
            String str2 = (String) pair.first;
            String str3 = (String) pair.second;
            File file = new File((File) this.active$delegate, str2 + ".json");
            if (file.isFile()) {
                try {
                    objCreateFailure = FilesKt.readText(file, Charsets.UTF_8);
                } catch (Throwable th) {
                    objCreateFailure = ResultKt.createFailure(th);
                }
                if (objCreateFailure instanceof Result.Failure) {
                    objCreateFailure = null;
                }
                String str4 = (String) objCreateFailure;
                if (str4 == null) {
                    bArr2 = bArr;
                    instant2 = instant;
                } else {
                    bArr2 = bArr;
                    instant2 = instant;
                    try {
                        objCreateFailure2 = UeCatalog.open(str4, bArr2, str3, instant2, 0L);
                    } catch (Throwable th2) {
                        objCreateFailure2 = ResultKt.createFailure(th2);
                    }
                    if (objCreateFailure2 instanceof Result.Failure) {
                        objCreateFailure2 = null;
                    }
                    UeCatalog.Accepted accepted = (UeCatalog.Accepted) objCreateFailure2;
                    if (accepted != null) {
                        long j2 = accepted.version;
                        if (j2 > j) {
                            j = j2;
                            str = str4;
                        }
                    }
                }
            } else {
                bArr2 = bArr;
                instant2 = instant;
            }
            bArr = bArr2;
            instant = instant2;
        }
        return str;
    }

    public synchronized UeCatalog.Accepted receive(String str, String str2, byte[] bArr, Instant instant) {
        UeCatalog.Accepted accepted;
        str2.getClass();
        Pair pairOpenWithLegacySelfHeal = openWithLegacySelfHeal(str, str2, bArr, instant);
        accepted = (UeCatalog.Accepted) pairOpenWithLegacySelfHeal.first;
        boolean zBooleanValue = ((Boolean) pairOpenWithLegacySelfHeal.second).booleanValue();
        File file = new File((File) this.active$delegate, str.concat(".json"));
        byte[] bytes = str2.getBytes(Charsets.UTF_8);
        bytes.getClass();
        SimUpgrade simUpgrade = JobStore.Companion;
        SimUpgrade.atomic(file, bytes);
        ((HashMap) this.revision$delegate).put(str, new UeCatalog$Store$CachedEnvelope(file.lastModified(), bytes.length, RomProfileKt.sha256(bytes), RomProfileKt.sha256(bArr), accepted));
        persistHighest(str, accepted.version, zBooleanValue);
        return accepted;
    }

    public synchronized void saveEtag(String str, String str2, String str3) {
        str2.getClass();
        File file = new File((File) this.active$delegate, str.concat(".etag"));
        if (str3 != null && !StringsKt.isBlank(str3)) {
            SimUpgrade simUpgrade = JobStore.Companion;
            String string = new JSONObject().put("scope", str2).put("etag", str3).toString();
            string.getClass();
            SimUpgrade.atomic(file, string);
            return;
        }
        file.delete();
    }

    public synchronized Pair snapshot() {
        return new Pair(Long.valueOf(((ParcelableSnapshotMutableLongState) this.revision$delegate).getLongValue()), getCurrent());
    }

    public synchronized UeCatalog.Accepted verifyOnly(String str, byte[] bArr, Instant instant) {
        UeCatalog.Accepted accepted;
        str.getClass();
        Pair pairOpenWithLegacySelfHeal = openWithLegacySelfHeal("cmtopus-ue-runtime", str, bArr, instant);
        accepted = (UeCatalog.Accepted) pairOpenWithLegacySelfHeal.first;
        boolean zBooleanValue = ((Boolean) pairOpenWithLegacySelfHeal.second).booleanValue();
        SimUpgrade simUpgrade = JobStore.Companion;
        File file = new File((File) this.active$delegate, "cmtopus-ue-runtime-single.json");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        bytes.getClass();
        SimUpgrade.atomic(file, bytes);
        persistHighest("cmtopus-ue-runtime", accepted.version, zBooleanValue);
        return accepted;
    }

    public ErrorState(RawJobDiskFacts rawJobDiskFacts, LedgerQuery ledgerQuery) {
        rawJobDiskFacts.getClass();
        this.active$delegate = rawJobDiskFacts;
        this.revision$delegate = ledgerQuery;
    }

    public /* synthetic */ ErrorState(Object obj, Object obj2) {
        this.active$delegate = obj;
        this.revision$delegate = obj2;
    }
}
