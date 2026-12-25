package com.xuannguyen.cmtoppo.core;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.VarHandle;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileVisitOption;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.PosixFilePermissions;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class PrivateTreeBackup {
    public static final LinkOption NOFOLLOW = LinkOption.NOFOLLOW_LINKS;

    /* JADX WARN: Code duplicated, block: B:122:? A[Catch: all -> 0x01ca, SYNTHETIC, TRY_LEAVE, TryCatch #7 {all -> 0x01ca, blocks: (B:7:0x0069, B:39:0x0144, B:41:0x0159, B:44:0x0174, B:68:0x01d9, B:67:0x01d6, B:69:0x01da, B:70:0x01df, B:83:0x01f6, B:82:0x01f3, B:8:0x0073, B:38:0x0141, B:77:0x01eb, B:76:0x01e8, B:73:0x01e3, B:9:0x007c, B:10:0x0086, B:13:0x0090, B:19:0x00cd, B:21:0x00dc, B:24:0x00f8, B:35:0x0110, B:34:0x010d, B:36:0x0111, B:37:0x011e, B:79:0x01ee, B:64:0x01d1, B:43:0x0171), top: B:103:0x0069, inners: #0, #1, #3, #11 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static JSONObject create(List list, Path path, JSONObject jSONObject, JSONObject jSONObject2) throws Throwable {
        boolean z;
        if (!inspect(list).toString().equals(jSONObject2.toString())) {
            Util$$ExternalSyntheticLambda2.m$3("CMT_SPACE_BACKUP_TREE_CHANGED");
            return null;
        }
        Path pathResolveSibling = path.resolveSibling(path.getFileName() + ".pending");
        LinkOption linkOption = NOFOLLOW;
        if (!Files.notExists(path, linkOption)) {
            Util$$ExternalSyntheticLambda2.m$3("CMT_SPACE_BACKUP_ALREADY_EXISTS");
            return null;
        }
        Files.createFile(pathResolveSibling, PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rw-------")));
        JSONObject jSONObjectPut = new JSONObject().put("schema", 1).put("binding", jSONObject).put("tree", jSONObject2);
        int i = 0;
        try {
            FileChannel fileChannelOpen = FileChannel.open(pathResolveSibling, StandardOpenOption.WRITE, linkOption);
            try {
                ZipOutputStream zipOutputStream = new ZipOutputStream(Channels.newOutputStream(fileChannelOpen));
                try {
                    zipOutputStream.setLevel(1);
                    JSONArray jSONArray = jSONObject2.getJSONArray("entries");
                    int i2 = 0;
                    while (i2 < jSONArray.length()) {
                        JSONObject jSONObject3 = jSONArray.getJSONObject(i2);
                        Path path2 = Paths.get(jSONObject3.getString("path"), new String[i]);
                        boolean z2 = jSONObject3.getBoolean("directory");
                        StringBuilder sb = new StringBuilder();
                        JSONObject jSONObject4 = jSONObjectPut;
                        sb.append("tree/");
                        sb.append(path2.toString().substring(1));
                        sb.append(z2 ? "/" : "");
                        zipOutputStream.putNextEntry(new ZipEntry(sb.toString()));
                        if (!z2) {
                            InputStream inputStreamNewInputStream = Files.newInputStream(path2, StandardOpenOption.READ, linkOption);
                            try {
                                if (!digest(inputStreamNewInputStream, zipOutputStream, jSONObject3.getLong("bytes")).equals(jSONObject3.getString("sha256"))) {
                                    throw new IOException("CMT_SPACE_BACKUP_FILE_CHANGED");
                                }
                                inputStreamNewInputStream.close();
                            } catch (Throwable th) {
                                if (inputStreamNewInputStream == null) {
                                    throw th;
                                }
                                try {
                                    inputStreamNewInputStream.close();
                                    throw th;
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                    throw th;
                                }
                                if (fileChannelOpen != null) {
                                    throw th;
                                }
                                try {
                                    fileChannelOpen.close();
                                    throw th;
                                } catch (Throwable th3) {
                                    th.addSuppressed(th3);
                                    throw th;
                                }
                                if (!z) {
                                    Files.deleteIfExists(pathResolveSibling);
                                }
                                throw th;
                            }
                            try {
                                zipOutputStream.close();
                                throw th;
                            } catch (Throwable th4) {
                                th.addSuppressed(th4);
                                throw th;
                            }
                        }
                        zipOutputStream.closeEntry();
                        i2++;
                        jSONObjectPut = jSONObject4;
                        i = 0;
                    }
                    JSONObject jSONObject5 = jSONObjectPut;
                    zipOutputStream.putNextEntry(new ZipEntry("cmt-backup.json"));
                    zipOutputStream.write(jSONObject5.toString().getBytes(StandardCharsets.UTF_8));
                    zipOutputStream.closeEntry();
                    zipOutputStream.finish();
                    fileChannelOpen.force(true);
                    zipOutputStream.close();
                    fileChannelOpen.close();
                    if (!inspect(list).toString().equals(jSONObject2.toString())) {
                        throw new IOException("CMT_SPACE_BACKUP_TREE_CHANGED");
                    }
                    Files.move(pathResolveSibling, path, StandardCopyOption.ATOMIC_MOVE);
                    Path parent = path.getParent();
                    StandardOpenOption standardOpenOption = StandardOpenOption.READ;
                    FileChannel fileChannelOpen2 = FileChannel.open(parent, standardOpenOption);
                    z = true;
                    try {
                        fileChannelOpen2.force(true);
                        fileChannelOpen2.close();
                        try {
                            long size = Files.size(path);
                            InputStream inputStreamNewInputStream2 = Files.newInputStream(path, standardOpenOption, linkOption);
                            try {
                                JSONObject jSONObjectPut2 = new JSONObject().put("file", path.getFileName().toString()).put("bytes", size).put("sha256", digest(inputStreamNewInputStream2, null, size)).put("treeSha256", fingerprint(jSONObject2)).put("manifestSha256", fingerprint(jSONObject5));
                                inputStreamNewInputStream2.close();
                                return jSONObjectPut2;
                            } catch (Throwable th5) {
                                if (inputStreamNewInputStream2 == null) {
                                    throw th5;
                                }
                                try {
                                    inputStreamNewInputStream2.close();
                                    throw th5;
                                } catch (Throwable th6) {
                                    th5.addSuppressed(th6);
                                    throw th5;
                                }
                            }
                        } catch (Throwable th7) {
                            th = th7;
                        }
                    } catch (Throwable th8) {
                        if (fileChannelOpen2 == null) {
                            throw th8;
                        }
                        try {
                            fileChannelOpen2.close();
                            throw th8;
                        } catch (Throwable th9) {
                            th8.addSuppressed(th9);
                            throw th8;
                        }
                        if (!z) {
                            Files.deleteIfExists(pathResolveSibling);
                        }
                        throw th;
                    }
                } catch (Throwable th10) {
                    zipOutputStream.close();
                    throw th10;
                }
            } catch (Throwable th11) {
                if (fileChannelOpen != null) {
                    throw th11;
                }
                fileChannelOpen.close();
                throw th11;
                if (!z) {
                    Files.deleteIfExists(pathResolveSibling);
                }
                throw th;
            }
        } catch (Throwable th12) {
            th = th12;
            z = false;
        }
        if (!z) {
            Files.deleteIfExists(pathResolveSibling);
        }
        throw th;
    }

    public static JSONObject difference(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException, IOException {
        String str;
        TreeMap treeMapEntries = entries(jSONObject);
        TreeMap treeMapEntries2 = entries(jSONObject2);
        TreeSet<String> treeSet = new TreeSet(treeMapEntries.keySet());
        treeSet.addAll(treeMapEntries2.keySet());
        JSONArray jSONArray = new JSONArray();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        for (String str2 : treeSet) {
            JSONObject jSONObject3 = (JSONObject) treeMapEntries.get(str2);
            JSONObject jSONObject4 = (JSONObject) treeMapEntries2.get(str2);
            if (jSONObject3 == null) {
                i++;
                str = "ADDED";
            } else if (jSONObject4 == null) {
                i2++;
                str = "REMOVED";
            } else if (jSONObject3.getBoolean("directory") != jSONObject4.getBoolean("directory")) {
                i5++;
                str = "TYPE";
            } else if (!jSONObject3.getBoolean("directory") && (jSONObject3.getLong("bytes") != jSONObject4.getLong("bytes") || !jSONObject3.getString("sha256").equals(jSONObject4.getString("sha256")))) {
                i3++;
                str = "CONTENT";
            } else if (jSONObject3.getLong("mode") != jSONObject4.getLong("mode") || jSONObject3.getLong("uid") != jSONObject4.getLong("uid") || jSONObject3.getLong("gid") != jSONObject4.getLong("gid")) {
                i4++;
                str = "ATTRIBUTES";
            }
            boolean z = str2.equals("/data/system/users/10.xml") || str2.equals("/data/system/users/10") || str2.startsWith("/data/system/users/10/");
            if (z) {
                i6++;
            }
            if (jSONArray.length() < 8) {
                byte[] bytes = str2.getBytes(StandardCharsets.UTF_8);
                jSONArray.put(new JSONObject().put("pathSha256", digest(new ByteArrayInputStream(bytes), null, bytes.length)).put("scope", z ? "USER_METADATA" : "DE_TREE").put("change", str));
            }
            treeMapEntries = treeMapEntries;
            treeMapEntries2 = treeMapEntries2;
        }
        return new JSONObject().put("expected", fingerprint(jSONObject)).put("observed", fingerprint(jSONObject2)).put("added", i).put("removed", i2).put("contentChanged", i3).put("attributesChanged", i4).put("typeChanged", i5).put("userMetadataChanged", i6).put("samples", jSONArray);
    }

    public static String digest(InputStream inputStream, ZipOutputStream zipOutputStream, long j) throws NoSuchAlgorithmException, IOException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bArr = new byte[8192];
        long j2 = 0;
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                if (j2 != j) {
                    Util$$ExternalSyntheticLambda2.m$3("CMT_SPACE_BACKUP_FILE_CHANGED");
                    return null;
                }
                StringBuilder sb = new StringBuilder();
                for (byte b : messageDigest.digest()) {
                    sb.append(String.format(Locale.ROOT, "%02x", Integer.valueOf(b & 255)));
                }
                return sb.toString();
            }
            j2 += (long) i;
            if (j2 > j) {
                Util$$ExternalSyntheticLambda2.m$3("CMT_SPACE_BACKUP_FILE_CHANGED");
                return null;
            }
            messageDigest.update(bArr, 0, i);
            if (zipOutputStream != null) {
                zipOutputStream.write(bArr, 0, i);
            }
        }
    }

    public static TreeMap entries(JSONObject jSONObject) throws JSONException, IOException {
        JSONArray jSONArray = jSONObject.getJSONArray("entries");
        if (jSONArray.length() > 4096) {
            Util$$ExternalSyntheticLambda2.m$3("CMT_SPACE_BACKUP_TYPE_OR_LIMIT");
            return null;
        }
        TreeMap treeMap = new TreeMap();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
            if (treeMap.put(jSONObject2.getString("path"), jSONObject2) != null) {
                Util$$ExternalSyntheticLambda2.m$3("CMT_SPACE_BACKUP_DUPLICATE_ROOT");
                return null;
            }
        }
        return treeMap;
    }

    public static String fingerprint(JSONObject jSONObject) {
        byte[] bytes = jSONObject.toString().getBytes(StandardCharsets.UTF_8);
        return digest(new ByteArrayInputStream(bytes), null, bytes.length);
    }

    public static JSONObject inspect(List list) throws JSONException, IOException {
        final ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            JSONObject jSONObject = null;
            LinkOption linkOption = NOFOLLOW;
            if (!zHasNext) {
                arrayList.sort(Comparator.comparing(new DormantSecondaryReader$$ExternalSyntheticLambda5()));
                if (new HashSet(arrayList).size() != arrayList.size()) {
                    Util$$ExternalSyntheticLambda2.m$3("CMT_SPACE_BACKUP_DUPLICATE_ROOT");
                    return null;
                }
                JSONArray jSONArray = new JSONArray();
                int size = arrayList.size();
                long j = 0;
                int i = 0;
                while (true) {
                    if (i >= size) {
                        return new JSONObject().put("entries", jSONArray).put("bytes", j);
                    }
                    Object obj = arrayList.get(i);
                    int i2 = i + 1;
                    Path path = (Path) obj;
                    BasicFileAttributes attributes = Files.readAttributes(path, (Class<BasicFileAttributes>) BasicFileAttributes.class, linkOption);
                    if (attributes.isSymbolicLink() || !(attributes.isDirectory() || attributes.isRegularFile())) {
                        JSONObject jSONObject2 = jSONObject;
                        Util$$ExternalSyntheticLambda2.m$3("CMT_SPACE_BACKUP_TYPE_OR_LIMIT");
                        return jSONObject2;
                    }
                    Map<String, Object> attributes2 = Files.readAttributes(path, "unix:mode,uid,gid,nlink", linkOption);
                    ArrayList arrayList2 = arrayList;
                    JSONObject jSONObjectPut = new JSONObject().put("path", path.toString()).put("directory", attributes.isDirectory()).put("mode", attributes2.get("mode")).put("uid", attributes2.get("uid")).put("gid", attributes2.get("gid"));
                    if (attributes.isRegularFile()) {
                        if (((Number) attributes2.get("nlink")).longValue() != 1 || attributes.size() > 67108864 - j) {
                            break;
                        }
                        long size2 = attributes.size() + j;
                        InputStream inputStreamNewInputStream = Files.newInputStream(path, StandardOpenOption.READ, linkOption);
                        try {
                            jSONObjectPut.put("bytes", attributes.size()).put("sha256", digest(inputStreamNewInputStream, null, attributes.size()));
                            inputStreamNewInputStream.close();
                            j = size2;
                        } catch (Throwable th) {
                            if (inputStreamNewInputStream == null) {
                                throw th;
                            }
                            try {
                                inputStreamNewInputStream.close();
                                throw th;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                                throw th;
                            }
                        }
                    }
                    same(attributes, Files.readAttributes(path, BasicFileAttributes.class, linkOption));
                    if (!attributes2.equals(Files.readAttributes(path, "unix:mode,uid,gid,nlink", linkOption))) {
                        Util$$ExternalSyntheticLambda2.m$3("CMT_SPACE_BACKUP_TREE_CHANGED");
                        return null;
                    }
                    jSONArray.put(jSONObjectPut);
                    i = i2;
                    arrayList = arrayList2;
                    jSONObject = null;
                }
                Util$$ExternalSyntheticLambda2.m$3("CMT_SPACE_BACKUP_TYPE_OR_LIMIT");
                return null;
            }
            Path path2 = (Path) it.next();
            if (!path2.isAbsolute() || !path2.equals(path2.normalize())) {
                Util$$ExternalSyntheticLambda2.m$3("CMT_SPACE_BACKUP_PATH");
                return null;
            }
            if (!Files.notExists(path2, linkOption)) {
                Files.walkFileTree(path2, EnumSet.noneOf(FileVisitOption.class), 16, new SimpleFileVisitor() { // from class: com.xuannguyen.cmtoppo.core.PrivateTreeBackup.1
                    public final void add(Path path3, BasicFileAttributes basicFileAttributes) throws IOException {
                        if (!basicFileAttributes.isSymbolicLink() && (basicFileAttributes.isDirectory() || basicFileAttributes.isRegularFile())) {
                            ArrayList arrayList3 = arrayList;
                            if (arrayList3.size() < 4096) {
                                arrayList3.add(path3);
                                return;
                            }
                        }
                        Util$$ExternalSyntheticLambda2.m$3("CMT_SPACE_BACKUP_TYPE_OR_LIMIT");
                    }

                    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
                    public final FileVisitResult preVisitDirectory(Object obj2, BasicFileAttributes basicFileAttributes) throws IOException {
                        add((Path) obj2, basicFileAttributes);
                        return FileVisitResult.CONTINUE;
                    }

                    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
                    public final FileVisitResult visitFile(Object obj2, BasicFileAttributes basicFileAttributes) throws IOException {
                        add((Path) obj2, basicFileAttributes);
                        return FileVisitResult.CONTINUE;
                    }
                });
            }
        }
    }

    public static boolean matchesSecureSettingsIds(Path path, JSONObject jSONObject, JSONObject jSONObject2, Path path2) throws XmlPullParserException, JSONException, IOException {
        boolean z;
        TreeMap treeMapEntries = entries(jSONObject);
        TreeMap treeMapEntries2 = entries(jSONObject2);
        if (treeMapEntries.keySet().equals(treeMapEntries2.keySet())) {
            boolean z2 = false;
            for (String str : treeMapEntries.keySet()) {
                JSONObject jSONObject3 = (JSONObject) treeMapEntries.get(str);
                JSONObject jSONObject4 = (JSONObject) treeMapEntries2.get(str);
                HashSet hashSet = new HashSet();
                Iterator<String> itKeys = jSONObject3.keys();
                PrivateTreeBackup$$ExternalSyntheticLambda0 privateTreeBackup$$ExternalSyntheticLambda0 = new PrivateTreeBackup$$ExternalSyntheticLambda0();
                privateTreeBackup$$ExternalSyntheticLambda0.f$0 = hashSet;
                VarHandle.storeStoreFence();
                itKeys.forEachRemaining(privateTreeBackup$$ExternalSyntheticLambda0);
                HashSet hashSet2 = new HashSet();
                Iterator<String> itKeys2 = jSONObject4.keys();
                PrivateTreeBackup$$ExternalSyntheticLambda0 privateTreeBackup$$ExternalSyntheticLambda1 = new PrivateTreeBackup$$ExternalSyntheticLambda0();
                privateTreeBackup$$ExternalSyntheticLambda1.f$0 = hashSet2;
                VarHandle.storeStoreFence();
                itKeys2.forEachRemaining(privateTreeBackup$$ExternalSyntheticLambda1);
                if (hashSet.equals(hashSet2)) {
                    HashSet hashSet3 = new HashSet();
                    Iterator it = hashSet.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        String str2 = (String) it.next();
                        Object obj = jSONObject3.get(str2);
                        Object obj2 = jSONObject4.get(str2);
                        boolean zEquals = Objects.equals(obj, obj2);
                        if ((obj instanceof Number) && (obj2 instanceof Number)) {
                            zEquals = ((Number) obj).longValue() == ((Number) obj2).longValue();
                        }
                        if (!zEquals) {
                            hashSet3.add(str2);
                        }
                    }
                    if (!hashSet3.isEmpty()) {
                        if (str.equals(path2.toString()) && !jSONObject3.getBoolean("directory") && !jSONObject4.getBoolean("directory") && Set.of("bytes", "sha256").containsAll(hashSet3) && hashSet3.contains("sha256") && jSONObject3.getLong("bytes") <= 262144 && jSONObject4.getLong("bytes") <= 262144) {
                            ZipFile zipFile = new ZipFile(path.toFile());
                            try {
                                ZipEntry entry = zipFile.getEntry("tree" + str);
                                if (entry != null && entry.getSize() == jSONObject3.getLong("bytes")) {
                                    InputStream inputStream = zipFile.getInputStream(entry);
                                    try {
                                        byte[] nBytes = inputStream.readNBytes(262145);
                                        inputStream.close();
                                        zipFile.close();
                                        InputStream inputStreamNewInputStream = Files.newInputStream(path2, StandardOpenOption.READ, NOFOLLOW);
                                        try {
                                            byte[] nBytes2 = inputStreamNewInputStream.readNBytes(262145);
                                            inputStreamNewInputStream.close();
                                            if (nBytes.length == jSONObject3.getLong("bytes") && nBytes2.length == jSONObject4.getLong("bytes") && digest(new ByteArrayInputStream(nBytes), null, nBytes.length).equals(jSONObject3.getString("sha256")) && digest(new ByteArrayInputStream(nBytes2), null, nBytes2.length).equals(jSONObject4.getString("sha256"))) {
                                                XmlPullParser xmlPullParser = settingsXml(nBytes);
                                                XmlPullParser xmlPullParser2 = settingsXml(nBytes2);
                                                HashMap mapSecureSettingsRows = secureSettingsRows(xmlPullParser);
                                                HashMap mapSecureSettingsRows2 = secureSettingsRows(xmlPullParser2);
                                                if (!mapSecureSettingsRows.keySet().equals(mapSecureSettingsRows2.keySet())) {
                                                    z = false;
                                                    break;
                                                }
                                                z = false;
                                                for (String str3 : mapSecureSettingsRows.keySet()) {
                                                    Map map = (Map) mapSecureSettingsRows.get(str3);
                                                    Map map2 = (Map) mapSecureSettingsRows2.get(str3);
                                                    if (str3.startsWith("setting:")) {
                                                        z |= !((String) map.remove("id")).equals(map2.remove("id"));
                                                    }
                                                    if (!map.equals(map2)) {
                                                        z = false;
                                                        break;
                                                    }
                                                }
                                                if (z) {
                                                    z2 = true;
                                                }
                                            }
                                        } catch (Throwable th) {
                                            if (inputStreamNewInputStream == null) {
                                                throw th;
                                            }
                                            try {
                                                inputStreamNewInputStream.close();
                                                throw th;
                                            } catch (Throwable th2) {
                                                th.addSuppressed(th2);
                                                throw th;
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        if (inputStream == null) {
                                            throw th3;
                                        }
                                        try {
                                            inputStream.close();
                                            throw th3;
                                        } catch (Throwable th4) {
                                            th3.addSuppressed(th4);
                                            throw th3;
                                        }
                                    }
                                }
                                zipFile.close();
                                return false;
                            } catch (Throwable th5) {
                                try {
                                    zipFile.close();
                                    throw th5;
                                } catch (Throwable th6) {
                                    th5.addSuppressed(th6);
                                    throw th5;
                                }
                            }
                        } else {
                            return false;
                        }
                    }
                } else {
                    return false;
                }
            }
            return z2;
        }
        return false;
    }

    public static void same(BasicFileAttributes basicFileAttributes, BasicFileAttributes basicFileAttributes2) throws IOException {
        if (basicFileAttributes.fileKey() != null && basicFileAttributes.fileKey().equals(basicFileAttributes2.fileKey()) && basicFileAttributes.size() == basicFileAttributes2.size() && basicFileAttributes.lastModifiedTime().equals(basicFileAttributes2.lastModifiedTime())) {
            return;
        }
        Util$$ExternalSyntheticLambda2.m$3("CMT_SPACE_BACKUP_TREE_CHANGED");
    }

    public static HashMap secureSettingsRows(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String str;
        HashMap map = new HashMap();
        HashSet hashSet = new HashSet();
        ArrayDeque arrayDeque = new ArrayDeque();
        int iNextToken = xmlPullParser.nextToken();
        boolean z = false;
        boolean z2 = false;
        while (iNextToken != 1) {
            if ((iNextToken != 4 && iNextToken != 7) || !xmlPullParser.isWhitespace()) {
                String name = xmlPullParser.getName();
                if (iNextToken == 2 && Objects.toString(xmlPullParser.getNamespace(), "").isEmpty()) {
                    if (arrayDeque.isEmpty() && !z && "settings".equals(name)) {
                        z = true;
                    } else if (arrayDeque.isEmpty() && z && !z2 && "namespaceHashes".equals(name)) {
                        z2 = true;
                    } else if (arrayDeque.size() != 1 || ((!"settings".equals(arrayDeque.peek()) || !"setting".equals(name)) && (!"namespaceHashes".equals(arrayDeque.peek()) || !"namespaceHash".equals(name)))) {
                        Util$$ExternalSyntheticLambda2.m$3("CMT_SPACE_SETTINGS_XML");
                        return null;
                    }
                    HashMap map2 = new HashMap();
                    for (int i = 0; i < xmlPullParser.getAttributeCount(); i++) {
                        if (!Objects.toString(xmlPullParser.getAttributeNamespace(i), "").isEmpty() || map2.put(xmlPullParser.getAttributeName(i), xmlPullParser.getAttributeValue(i)) != null) {
                            Util$$ExternalSyntheticLambda2.m$3("CMT_SPACE_SETTINGS_XML");
                            return null;
                        }
                    }
                    String str2 = arrayDeque.isEmpty() ? "" : (String) map2.get("setting".equals(name) ? "name" : "namespace");
                    if (str2 != null && map.size() < 4096) {
                        if (map.put(name + ":" + str2, map2) == null) {
                            if ("setting".equals(name) && ((str = (String) map2.get("id")) == null || !str.matches("[0-9]{1,19}") || !hashSet.add(Long.valueOf(Long.parseLong(str))))) {
                                Util$$ExternalSyntheticLambda2.m$3("CMT_SPACE_SETTINGS_ID");
                                return null;
                            }
                            arrayDeque.push(name);
                        }
                    }
                    Util$$ExternalSyntheticLambda2.m$3("CMT_SPACE_SETTINGS_XML");
                    return null;
                }
                if (iNextToken != 3 || arrayDeque.isEmpty() || !((String) arrayDeque.peek()).equals(name) || !Objects.toString(xmlPullParser.getNamespace(), "").isEmpty()) {
                    Util$$ExternalSyntheticLambda2.m$3("CMT_SPACE_SETTINGS_XML");
                    return null;
                }
                arrayDeque.pop();
            }
            iNextToken = xmlPullParser.nextToken();
        }
        if (z && arrayDeque.isEmpty()) {
            return map;
        }
        Util$$ExternalSyntheticLambda2.m$3("CMT_SPACE_SETTINGS_XML");
        return null;
    }

    public static XmlPullParser settingsXml(byte[] bArr) {
        return (XmlPullParser) Class.forName("android.util.Xml").getMethod("resolvePullParser", InputStream.class).invoke(null, new ByteArrayInputStream(bArr));
    }

    public static JSONObject verify(Path path, JSONObject jSONObject, JSONObject jSONObject2) {
        LinkOption linkOption = NOFOLLOW;
        BasicFileAttributes attributes = Files.readAttributes(path, (Class<BasicFileAttributes>) BasicFileAttributes.class, linkOption);
        int iIntValue = ((Number) Files.getAttribute(path, "unix:mode", linkOption)).intValue();
        if (!attributes.isRegularFile() || attributes.size() != jSONObject.getLong("bytes") || (iIntValue & 63) != 0 || ((Number) Files.getAttribute(path, "unix:nlink", linkOption)).longValue() != 1) {
            Util$$ExternalSyntheticLambda2.m$3("CMT_SPACE_BACKUP_CHANGED");
            return null;
        }
        InputStream inputStreamNewInputStream = Files.newInputStream(path, StandardOpenOption.READ, linkOption);
        try {
            if (!digest(inputStreamNewInputStream, null, attributes.size()).equals(jSONObject.getString("sha256"))) {
                throw new IOException("CMT_SPACE_BACKUP_CHANGED");
            }
            inputStreamNewInputStream.close();
            ZipFile zipFile = new ZipFile(path.toFile());
            try {
                ZipEntry entry = zipFile.getEntry("cmt-backup.json");
                if (entry == null || entry.getSize() < 1 || entry.getSize() > 2097152) {
                    throw new IOException("CMT_SPACE_BACKUP_MANIFEST");
                }
                InputStream inputStream = zipFile.getInputStream(entry);
                try {
                    byte[] nBytes = inputStream.readNBytes(2097153);
                    if (nBytes.length != entry.getSize()) {
                        throw new IOException("CMT_SPACE_BACKUP_MANIFEST");
                    }
                    JSONObject jSONObject3 = new JSONObject(new String(nBytes, StandardCharsets.UTF_8));
                    inputStream.close();
                    if (!fingerprint(jSONObject3).equals(jSONObject.getString("manifestSha256")) || !jSONObject3.getJSONObject("binding").toString().equals(jSONObject2.toString()) || !fingerprint(jSONObject3.getJSONObject("tree")).equals(jSONObject.getString("treeSha256"))) {
                        throw new IOException("CMT_SPACE_BACKUP_BINDING_CHANGED");
                    }
                    zipFile.close();
                    same(attributes, Files.readAttributes(path, BasicFileAttributes.class, linkOption));
                    return jSONObject3.getJSONObject("tree");
                } catch (Throwable th) {
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    zipFile.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (Throwable th5) {
            if (inputStreamNewInputStream != null) {
                try {
                    inputStreamNewInputStream.close();
                } catch (Throwable th6) {
                    th5.addSuppressed(th6);
                }
            }
            throw th5;
        }
    }
}
