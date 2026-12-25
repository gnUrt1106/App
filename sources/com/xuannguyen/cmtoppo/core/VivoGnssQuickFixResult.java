package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.util.Collection;
import java.util.List;
import kotlin.collections.ArraysKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoGnssQuickFixResult {
    public final String androidAutoBucket;
    public final boolean androidAutoInstalled;
    public final int androidAutoWhitelistHits;
    public final String assistedGps;
    public final String bgThrottleWhitelist;
    public final String bleScan;
    public final String blocklist;
    public final boolean carGpsIsolated;
    public final String carrierLocationState;
    public final List gnssKpiSummary;
    public final String locationMode;
    public final String mapsBucket;
    public final boolean mapsInstalled;
    public final int mapsWhitelistHits;
    public final List navBgGrantedPackages;
    public final String ntpServer;
    public final String rawMeasTracking;
    public final boolean satelliteL1CutSuspected;
    public final String staleCnSlpAddr;
    public final String suplHost;
    public final String suplPort;
    public final List whitelistedPackages;
    public final String wifiScan;

    public VivoGnssQuickFixResult(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z, String str11, int i, List list, List list2, boolean z2, boolean z3, String str12, int i2, boolean z4, String str13, String str14, List list3) {
        this.locationMode = str;
        this.assistedGps = str2;
        this.suplHost = str3;
        this.suplPort = str4;
        this.staleCnSlpAddr = str5;
        this.carrierLocationState = str6;
        this.wifiScan = str7;
        this.bleScan = str8;
        this.ntpServer = str9;
        this.blocklist = str10;
        this.mapsInstalled = z;
        this.mapsBucket = str11;
        this.mapsWhitelistHits = i;
        this.whitelistedPackages = list;
        this.gnssKpiSummary = list2;
        this.satelliteL1CutSuspected = z2;
        this.androidAutoInstalled = z3;
        this.androidAutoBucket = str12;
        this.androidAutoWhitelistHits = i2;
        this.carGpsIsolated = z4;
        this.rawMeasTracking = str13;
        this.bgThrottleWhitelist = str14;
        this.navBgGrantedPackages = list3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoGnssQuickFixResult)) {
            return false;
        }
        VivoGnssQuickFixResult vivoGnssQuickFixResult = (VivoGnssQuickFixResult) obj;
        return this.locationMode.equals(vivoGnssQuickFixResult.locationMode) && this.assistedGps.equals(vivoGnssQuickFixResult.assistedGps) && this.suplHost.equals(vivoGnssQuickFixResult.suplHost) && this.suplPort.equals(vivoGnssQuickFixResult.suplPort) && this.staleCnSlpAddr.equals(vivoGnssQuickFixResult.staleCnSlpAddr) && this.carrierLocationState.equals(vivoGnssQuickFixResult.carrierLocationState) && this.wifiScan.equals(vivoGnssQuickFixResult.wifiScan) && this.bleScan.equals(vivoGnssQuickFixResult.bleScan) && this.ntpServer.equals(vivoGnssQuickFixResult.ntpServer) && this.blocklist.equals(vivoGnssQuickFixResult.blocklist) && this.mapsInstalled == vivoGnssQuickFixResult.mapsInstalled && this.mapsBucket.equals(vivoGnssQuickFixResult.mapsBucket) && this.mapsWhitelistHits == vivoGnssQuickFixResult.mapsWhitelistHits && this.whitelistedPackages.equals(vivoGnssQuickFixResult.whitelistedPackages) && this.gnssKpiSummary.equals(vivoGnssQuickFixResult.gnssKpiSummary) && this.satelliteL1CutSuspected == vivoGnssQuickFixResult.satelliteL1CutSuspected && this.androidAutoInstalled == vivoGnssQuickFixResult.androidAutoInstalled && this.androidAutoBucket.equals(vivoGnssQuickFixResult.androidAutoBucket) && this.androidAutoWhitelistHits == vivoGnssQuickFixResult.androidAutoWhitelistHits && this.carGpsIsolated == vivoGnssQuickFixResult.carGpsIsolated && this.rawMeasTracking.equals(vivoGnssQuickFixResult.rawMeasTracking) && this.bgThrottleWhitelist.equals(vivoGnssQuickFixResult.bgThrottleWhitelist) && this.navBgGrantedPackages.equals(vivoGnssQuickFixResult.navBgGrantedPackages);
    }

    public final boolean getAllPassed() {
        return this.locationMode.equals("3") && this.assistedGps.equals("1") && getSuplOk() && getNfwProxyOk() && getScanAssistOk() && this.ntpServer.equals("0.pool.ntp.org") && getBlocklistClean() && getMapsExemptOk() && getAndroidAutoExemptOk() && getRawMeasTrackingOk() && !this.satelliteL1CutSuspected;
    }

    public final boolean getAndroidAutoExemptOk() {
        return !this.androidAutoInstalled || (ArraysKt.toSet(new String[]{"5", "10", "active"}).contains(this.androidAutoBucket) && this.androidAutoWhitelistHits >= 1);
    }

    public final boolean getBlocklistClean() {
        String str = this.blocklist;
        return str.length() == 0 || str.equalsIgnoreCase("null");
    }

    public final boolean getMapsExemptOk() {
        return !this.mapsInstalled || (ArraysKt.toSet(new String[]{"5", "10", "active"}).contains(this.mapsBucket) && this.mapsWhitelistHits >= 1);
    }

    public final boolean getNfwProxyOk() {
        String str = this.carrierLocationState;
        return str.length() == 0 || str.equals("granted") || str.equals("absent");
    }

    public final boolean getRawMeasTrackingOk() {
        String str = this.rawMeasTracking;
        return str.length() == 0 || str.equalsIgnoreCase("null") || str.equals("0");
    }

    public final boolean getScanAssistOk() {
        return this.wifiScan.equals("1") && this.bleScan.equals("1");
    }

    public final boolean getSuplOk() {
        String str = this.suplHost;
        if (str.length() != 0 && !str.equalsIgnoreCase("null") && !str.equals("supl.google.com")) {
            return false;
        }
        String str2 = this.suplPort;
        if (str2.length() != 0 && !str2.equalsIgnoreCase("null") && !str2.equals("7275")) {
            return false;
        }
        String str3 = this.staleCnSlpAddr;
        return str3.length() == 0 || str3.equalsIgnoreCase("null");
    }

    public final int hashCode() {
        return this.navBgGrantedPackages.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.androidAutoWhitelistHits, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.gnssKpiSummary, ObjectListKt$$ExternalSyntheticOutline0.m(this.whitelistedPackages, ObjectListKt$$ExternalSyntheticOutline0.m(this.mapsWhitelistHits, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.locationMode.hashCode() * 31, 31, this.assistedGps), 31, this.suplHost), 31, this.suplPort), 31, this.staleCnSlpAddr), 31, this.carrierLocationState), 31, this.wifiScan), 31, this.bleScan), 31, this.ntpServer), 31, this.blocklist), 31, this.mapsInstalled), 31, this.mapsBucket), 31), 31), 31), 31, this.satelliteL1CutSuspected), 31, this.androidAutoInstalled), 31, this.androidAutoBucket), 31), 31, this.carGpsIsolated), 31, this.rawMeasTracking), 31, this.bgThrottleWhitelist);
    }

    public final String toJson() {
        String string = ErrorCode$EnumUnboxingLocalUtility.m(3, "schema").put("allPassed", getAllPassed()).put("locationMode", this.locationMode).put("assistedGps", this.assistedGps).put("suplHost", this.suplHost).put("suplPort", this.suplPort).put("staleCnSlpAddr", this.staleCnSlpAddr).put("carrierLocationState", this.carrierLocationState).put("wifiScan", this.wifiScan).put("bleScan", this.bleScan).put("ntpServer", this.ntpServer).put("blocklist", this.blocklist).put("mapsInstalled", this.mapsInstalled).put("mapsBucket", this.mapsBucket).put("mapsWhitelistHits", this.mapsWhitelistHits).put("whitelistedPackages", new JSONArray((Collection) this.whitelistedPackages)).put("gnssKpiSummary", new JSONArray((Collection) this.gnssKpiSummary)).put("satelliteL1CutSuspected", this.satelliteL1CutSuspected).put("androidAutoInstalled", this.androidAutoInstalled).put("androidAutoBucket", this.androidAutoBucket).put("androidAutoWhitelistHits", this.androidAutoWhitelistHits).put("carGpsIsolated", this.carGpsIsolated).put("rawMeasTracking", this.rawMeasTracking).put("bgThrottleWhitelist", this.bgThrottleWhitelist).put("navBgGrantedPackages", new JSONArray((Collection) this.navBgGrantedPackages)).toString();
        string.getClass();
        return string;
    }

    public final String toString() {
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("VivoGnssQuickFixResult(locationMode=", this.locationMode, ", assistedGps=", this.assistedGps, ", suplHost=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, this.suplHost, ", suplPort=", this.suplPort, ", staleCnSlpAddr=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, this.staleCnSlpAddr, ", carrierLocationState=", this.carrierLocationState, ", wifiScan=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, this.wifiScan, ", bleScan=", this.bleScan, ", ntpServer=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, this.ntpServer, ", blocklist=", this.blocklist, ", mapsInstalled=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, this.mapsInstalled, ", mapsBucket=", this.mapsBucket, ", mapsWhitelistHits=");
        sbM3m.append(this.mapsWhitelistHits);
        sbM3m.append(", whitelistedPackages=");
        sbM3m.append(this.whitelistedPackages);
        sbM3m.append(", gnssKpiSummary=");
        sbM3m.append(this.gnssKpiSummary);
        sbM3m.append(", satelliteL1CutSuspected=");
        sbM3m.append(this.satelliteL1CutSuspected);
        sbM3m.append(", androidAutoInstalled=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, this.androidAutoInstalled, ", androidAutoBucket=", this.androidAutoBucket, ", androidAutoWhitelistHits=");
        sbM3m.append(this.androidAutoWhitelistHits);
        sbM3m.append(", carGpsIsolated=");
        sbM3m.append(this.carGpsIsolated);
        sbM3m.append(", rawMeasTracking=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, this.rawMeasTracking, ", bgThrottleWhitelist=", this.bgThrottleWhitelist, ", navBgGrantedPackages=");
        sbM3m.append(this.navBgGrantedPackages);
        sbM3m.append(")");
        return sbM3m.toString();
    }
}
