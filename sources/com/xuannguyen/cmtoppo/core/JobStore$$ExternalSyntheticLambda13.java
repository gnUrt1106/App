package com.xuannguyen.cmtoppo.core;

import androidx.compose.material3.SheetState;
import androidx.compose.material3.SheetValue;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.platform.DelegatingSoftwareKeyboardController;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import com.xuannguyen.cmtoppo.ui.UiAction;
import java.io.File;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.EmptySet;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class JobStore$$ExternalSyntheticLambda13 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ Object f$3;
    public /* synthetic */ boolean f$4;

    public /* synthetic */ JobStore$$ExternalSyntheticLambda13(byte b) {
        this.$r8$classId = b;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0148 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x014a  */
    /* JADX WARN: Code duplicated, block: B:53:0x014d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0150  */
    /* JADX WARN: Code duplicated, block: B:57:0x0159  */
    /* JADX WARN: Code duplicated, block: B:58:0x015b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:60:0x015f  */
    /* JADX WARN: Code duplicated, block: B:64:0x0179  */
    /* JADX WARN: Code duplicated, block: B:66:0x0194  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:79:0x0231  */
    /* JADX WARN: Code duplicated, block: B:82:0x0241  */
    /* JADX WARN: Code duplicated, block: B:83:0x0244  */
    /* JADX WARN: Code duplicated, block: B:85:0x0247  */
    /* JADX WARN: Code duplicated, block: B:88:0x0253  */
    /* JADX WARN: Code duplicated, block: B:89:0x0256  */
    /* JADX WARN: Code duplicated, block: B:91:0x0259  */
    /* JADX WARN: Code duplicated, block: B:93:0x026e  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws JSONException {
        File file;
        Object obj;
        String str;
        RuntimePackage runtimePackage;
        String str2;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                JobStore jobStore = (JobStore) this.f$0;
                RomProfile romProfile = (RomProfile) this.f$1;
                File file2 = (File) this.f$2;
                JSONObject jSONObject = (JSONObject) this.f$3;
                boolean z = this.f$4;
                SimUpgrade simUpgrade = JobStore.Companion;
                RomProfile romProfile2 = jobStore.profile;
                boolean zPreloadOnlyChange = SimUpgrade.preloadOnlyChange(romProfile2, romProfile);
                RuntimePackage runtimePackage2 = romProfile.runtime;
                JSONObject jSONObject2 = romProfile.dormantSecondaryTrial;
                if (zPreloadOnlyChange) {
                    HistoricalSessionPolicy historicalSessionPolicy = HistoricalSessionPolicy.INSTANCE;
                    String str3 = romProfile2.hash;
                    HistoricalSessionPolicy.validateParentProfileForTrialUpgrade(romProfile, str3);
                    if (jSONObject2 == null || Intrinsics.areEqual(file2.getName(), jSONObject2.getString("session"))) {
                        Set set = runtimePackage2 != null ? runtimePackage2.repairs : null;
                        if (set == null) {
                            set = EmptySet.INSTANCE;
                        }
                        simUpgrade.requirePreloadUpgradeReady(file2, set.contains(str3), jSONObject2);
                        File file3 = new File(file2, "profile.sha");
                        Charset charset = Charsets.UTF_8;
                        if (FilesKt.readText(file3, charset).equals(str3)) {
                            SimUpgrade.requestHash(romProfile2, file2);
                            if (!jobStore.packageReady(file2, false)) {
                                Util$$ExternalSyntheticLambda2.m("The prepared ROM must be verified before changing Preload");
                            } else if (!romProfile2.getKeepLab() || (Intrinsics.areEqual(StringsKt.trim(FilesKt.readText(new File(file2, "executor.protocol"), charset)).toString(), "2") && FilesKt.readText(new File(file2, "effective-contract.json"), charset).equals(romProfile2.effectiveContract) && FilesKt.readText(new File(file2, "effective-contract.sha"), charset).equals(romProfile2.effectiveContractHash))) {
                                boolean z2 = romProfile2.getApprovalOnlyKeep() && romProfile.getQrKeep();
                                File file4 = new File(file2, "service.json");
                                boolean zCurrentCn105BeforeOrder = SimUpgrade.currentCn105BeforeOrder(romProfile2, romProfile);
                                if (zCurrentCn105BeforeOrder) {
                                    if (jSONObject == null) {
                                        SimUpgrade.requireNoOrder(file2);
                                        if (z) {
                                            if (jSONObject == null) {
                                                SimUpgrade.requireRejectedDraft(file2, romProfile2, romProfile);
                                                if (jSONObject != null) {
                                                    if (z2) {
                                                        file = new File(file2, "preload-upgrade.json");
                                                        if (!file.exists()) {
                                                            JSONObject jSONObjectPut = ErrorCode$EnumUnboxingLocalUtility.m724m("from", str3).put("to", romProfile.hash).put("profile", new String(romProfile2.raw, charset)).put("session", new JSONObject(FilesKt.readText(new File(file2, "session.json"), charset))).put("slot", FilesKt.readText(new File(file2, "source.slot"), charset)).put("policy", FilesKt.readText(new File(file2, "data.policy"), charset)).put("ready", jobStore.packageReady(file2, false));
                                                            if (jSONObject == null) {
                                                                obj = jSONObject;
                                                                obj = JSONObject.NULL;
                                                            }
                                                            obj = jSONObject;
                                                            JSONObject jSONObjectPut2 = jSONObjectPut.put("approval", obj).put("serverRejectedDraft", z);
                                                            if (runtimePackage2 != null) {
                                                                str = runtimePackage2.envelope;
                                                            } else {
                                                                str = null;
                                                            }
                                                            if (str == null) {
                                                                str = "";
                                                            }
                                                            JSONObject jSONObjectPut3 = jSONObjectPut2.put("runtime", str);
                                                            runtimePackage = romProfile2.runtime;
                                                            if (runtimePackage != null) {
                                                                str2 = runtimePackage.envelope;
                                                            } else {
                                                                str2 = null;
                                                            }
                                                            if (str2 == null) {
                                                                str2 = "";
                                                            }
                                                            String string = jSONObjectPut3.put("previousRuntime", str2).toString();
                                                            string.getClass();
                                                            SimUpgrade.atomic(file, string);
                                                            return unit;
                                                        }
                                                        Util$$ExternalSyntheticLambda2.m("Preload update already pending");
                                                    } else {
                                                        file = new File(file2, "preload-upgrade.json");
                                                        if (!file.exists()) {
                                                            JSONObject jSONObjectPut4 = ErrorCode$EnumUnboxingLocalUtility.m724m("from", str3).put("to", romProfile.hash).put("profile", new String(romProfile2.raw, charset)).put("session", new JSONObject(FilesKt.readText(new File(file2, "session.json"), charset))).put("slot", FilesKt.readText(new File(file2, "source.slot"), charset)).put("policy", FilesKt.readText(new File(file2, "data.policy"), charset)).put("ready", jobStore.packageReady(file2, false));
                                                            if (jSONObject == null) {
                                                                obj = jSONObject;
                                                                obj = JSONObject.NULL;
                                                            }
                                                            obj = jSONObject;
                                                            JSONObject jSONObjectPut5 = jSONObjectPut4.put("approval", obj).put("serverRejectedDraft", z);
                                                            if (runtimePackage2 != null) {
                                                                str = runtimePackage2.envelope;
                                                            } else {
                                                                str = null;
                                                            }
                                                            if (str == null) {
                                                                str = "";
                                                            }
                                                            JSONObject jSONObjectPut6 = jSONObjectPut5.put("runtime", str);
                                                            runtimePackage = romProfile2.runtime;
                                                            if (runtimePackage != null) {
                                                                str2 = runtimePackage.envelope;
                                                            } else {
                                                                str2 = null;
                                                            }
                                                            if (str2 == null) {
                                                                str2 = "";
                                                            }
                                                            String string2 = jSONObjectPut6.put("previousRuntime", str2).toString();
                                                            string2.getClass();
                                                            SimUpgrade.atomic(file, string2);
                                                            return unit;
                                                        }
                                                        Util$$ExternalSyntheticLambda2.m("Preload update already pending");
                                                    }
                                                    Util$$ExternalSyntheticLambda2.m("Existing access receipt must be preserved");
                                                } else {
                                                    if (!Intrinsics.areEqual(jSONObject.getString("orderId"), new JSONObject(FilesKt.readText(file4, charset)).getString("orderId"))) {
                                                    }
                                                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                                                }
                                            } else {
                                                Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                                            }
                                        } else if (jSONObject != null) {
                                            if (z2) {
                                                file = new File(file2, "preload-upgrade.json");
                                                if (!file.exists()) {
                                                    JSONObject jSONObjectPut7 = ErrorCode$EnumUnboxingLocalUtility.m724m("from", str3).put("to", romProfile.hash).put("profile", new String(romProfile2.raw, charset)).put("session", new JSONObject(FilesKt.readText(new File(file2, "session.json"), charset))).put("slot", FilesKt.readText(new File(file2, "source.slot"), charset)).put("policy", FilesKt.readText(new File(file2, "data.policy"), charset)).put("ready", jobStore.packageReady(file2, false));
                                                    if (jSONObject == null) {
                                                        obj = jSONObject;
                                                        obj = JSONObject.NULL;
                                                    }
                                                    obj = jSONObject;
                                                    JSONObject jSONObjectPut8 = jSONObjectPut7.put("approval", obj).put("serverRejectedDraft", z);
                                                    if (runtimePackage2 != null) {
                                                        str = runtimePackage2.envelope;
                                                    } else {
                                                        str = null;
                                                    }
                                                    if (str == null) {
                                                        str = "";
                                                    }
                                                    JSONObject jSONObjectPut9 = jSONObjectPut8.put("runtime", str);
                                                    runtimePackage = romProfile2.runtime;
                                                    if (runtimePackage != null) {
                                                        str2 = runtimePackage.envelope;
                                                    } else {
                                                        str2 = null;
                                                    }
                                                    if (str2 == null) {
                                                        str2 = "";
                                                    }
                                                    String string3 = jSONObjectPut9.put("previousRuntime", str2).toString();
                                                    string3.getClass();
                                                    SimUpgrade.atomic(file, string3);
                                                    return unit;
                                                }
                                                Util$$ExternalSyntheticLambda2.m("Preload update already pending");
                                            } else {
                                                file = new File(file2, "preload-upgrade.json");
                                                if (!file.exists()) {
                                                    JSONObject jSONObjectPut10 = ErrorCode$EnumUnboxingLocalUtility.m724m("from", str3).put("to", romProfile.hash).put("profile", new String(romProfile2.raw, charset)).put("session", new JSONObject(FilesKt.readText(new File(file2, "session.json"), charset))).put("slot", FilesKt.readText(new File(file2, "source.slot"), charset)).put("policy", FilesKt.readText(new File(file2, "data.policy"), charset)).put("ready", jobStore.packageReady(file2, false));
                                                    if (jSONObject == null) {
                                                        obj = jSONObject;
                                                        obj = JSONObject.NULL;
                                                    }
                                                    obj = jSONObject;
                                                    JSONObject jSONObjectPut11 = jSONObjectPut10.put("approval", obj).put("serverRejectedDraft", z);
                                                    if (runtimePackage2 != null) {
                                                        str = runtimePackage2.envelope;
                                                    } else {
                                                        str = null;
                                                    }
                                                    if (str == null) {
                                                        str = "";
                                                    }
                                                    JSONObject jSONObjectPut12 = jSONObjectPut11.put("runtime", str);
                                                    runtimePackage = romProfile2.runtime;
                                                    if (runtimePackage != null) {
                                                        str2 = runtimePackage.envelope;
                                                    } else {
                                                        str2 = null;
                                                    }
                                                    if (str2 == null) {
                                                        str2 = "";
                                                    }
                                                    String string4 = jSONObjectPut12.put("previousRuntime", str2).toString();
                                                    string4.getClass();
                                                    SimUpgrade.atomic(file, string4);
                                                    return unit;
                                                }
                                                Util$$ExternalSyntheticLambda2.m("Preload update already pending");
                                            }
                                            Util$$ExternalSyntheticLambda2.m("Existing access receipt must be preserved");
                                        } else {
                                            if (!Intrinsics.areEqual(jSONObject.getString("orderId"), new JSONObject(FilesKt.readText(file4, charset)).getString("orderId"))) {
                                            }
                                            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                                        }
                                    } else {
                                        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                                    }
                                } else if (z) {
                                    if (jSONObject != null) {
                                        if (!Intrinsics.areEqual(jSONObject.getString("orderId"), new JSONObject(FilesKt.readText(file4, charset)).getString("orderId")) && Intrinsics.areEqual(jSONObject.getString("profile"), romProfile.id) && ((Intrinsics.areEqual(jSONObject.getString("state"), "ACTIVE") || (z2 && jSONObject.optBoolean("activationPending"))) && Intrinsics.areEqual(jSONObject.getString("sessionId"), file2.getName()))) {
                                            file = new File(file2, "preload-upgrade.json");
                                            if (!file.exists()) {
                                                JSONObject jSONObjectPut13 = ErrorCode$EnumUnboxingLocalUtility.m724m("from", str3).put("to", romProfile.hash).put("profile", new String(romProfile2.raw, charset)).put("session", new JSONObject(FilesKt.readText(new File(file2, "session.json"), charset))).put("slot", FilesKt.readText(new File(file2, "source.slot"), charset)).put("policy", FilesKt.readText(new File(file2, "data.policy"), charset)).put("ready", jobStore.packageReady(file2, false));
                                                if (jSONObject == null) {
                                                    obj = jSONObject;
                                                    obj = JSONObject.NULL;
                                                }
                                                obj = jSONObject;
                                                JSONObject jSONObjectPut14 = jSONObjectPut13.put("approval", obj).put("serverRejectedDraft", z);
                                                if (runtimePackage2 != null) {
                                                    str = runtimePackage2.envelope;
                                                } else {
                                                    str = null;
                                                }
                                                if (str == null) {
                                                    str = "";
                                                }
                                                JSONObject jSONObjectPut15 = jSONObjectPut14.put("runtime", str);
                                                runtimePackage = romProfile2.runtime;
                                                if (runtimePackage != null) {
                                                    str2 = runtimePackage.envelope;
                                                } else {
                                                    str2 = null;
                                                }
                                                if (str2 == null) {
                                                    str2 = "";
                                                }
                                                String string5 = jSONObjectPut15.put("previousRuntime", str2).toString();
                                                string5.getClass();
                                                SimUpgrade.atomic(file, string5);
                                                return unit;
                                            }
                                            Util$$ExternalSyntheticLambda2.m("Preload update already pending");
                                        } else {
                                            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                                        }
                                    } else if ((z2 || zCurrentCn105BeforeOrder || z) && Files.notExists(file4.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                                        file = new File(file2, "preload-upgrade.json");
                                        if (!file.exists()) {
                                            JSONObject jSONObjectPut16 = ErrorCode$EnumUnboxingLocalUtility.m724m("from", str3).put("to", romProfile.hash).put("profile", new String(romProfile2.raw, charset)).put("session", new JSONObject(FilesKt.readText(new File(file2, "session.json"), charset))).put("slot", FilesKt.readText(new File(file2, "source.slot"), charset)).put("policy", FilesKt.readText(new File(file2, "data.policy"), charset)).put("ready", jobStore.packageReady(file2, false));
                                            if (jSONObject == null) {
                                                obj = jSONObject;
                                                obj = JSONObject.NULL;
                                            }
                                            obj = jSONObject;
                                            JSONObject jSONObjectPut17 = jSONObjectPut16.put("approval", obj).put("serverRejectedDraft", z);
                                            if (runtimePackage2 != null) {
                                                str = runtimePackage2.envelope;
                                            } else {
                                                str = null;
                                            }
                                            if (str == null) {
                                                str = "";
                                            }
                                            JSONObject jSONObjectPut18 = jSONObjectPut17.put("runtime", str);
                                            runtimePackage = romProfile2.runtime;
                                            if (runtimePackage != null) {
                                                str2 = runtimePackage.envelope;
                                            } else {
                                                str2 = null;
                                            }
                                            if (str2 == null) {
                                                str2 = "";
                                            }
                                            String string6 = jSONObjectPut18.put("previousRuntime", str2).toString();
                                            string6.getClass();
                                            SimUpgrade.atomic(file, string6);
                                            return unit;
                                        }
                                        Util$$ExternalSyntheticLambda2.m("Preload update already pending");
                                    } else {
                                        Util$$ExternalSyntheticLambda2.m("Existing access receipt must be preserved");
                                    }
                                } else if (jSONObject == null) {
                                    SimUpgrade.requireRejectedDraft(file2, romProfile2, romProfile);
                                    if (jSONObject != null) {
                                        if (z2) {
                                            file = new File(file2, "preload-upgrade.json");
                                            if (!file.exists()) {
                                                JSONObject jSONObjectPut19 = ErrorCode$EnumUnboxingLocalUtility.m724m("from", str3).put("to", romProfile.hash).put("profile", new String(romProfile2.raw, charset)).put("session", new JSONObject(FilesKt.readText(new File(file2, "session.json"), charset))).put("slot", FilesKt.readText(new File(file2, "source.slot"), charset)).put("policy", FilesKt.readText(new File(file2, "data.policy"), charset)).put("ready", jobStore.packageReady(file2, false));
                                                if (jSONObject == null) {
                                                    obj = jSONObject;
                                                    obj = JSONObject.NULL;
                                                }
                                                obj = jSONObject;
                                                JSONObject jSONObjectPut110 = jSONObjectPut19.put("approval", obj).put("serverRejectedDraft", z);
                                                if (runtimePackage2 != null) {
                                                    str = runtimePackage2.envelope;
                                                } else {
                                                    str = null;
                                                }
                                                if (str == null) {
                                                    str = "";
                                                }
                                                JSONObject jSONObjectPut111 = jSONObjectPut110.put("runtime", str);
                                                runtimePackage = romProfile2.runtime;
                                                if (runtimePackage != null) {
                                                    str2 = runtimePackage.envelope;
                                                } else {
                                                    str2 = null;
                                                }
                                                if (str2 == null) {
                                                    str2 = "";
                                                }
                                                String string7 = jSONObjectPut111.put("previousRuntime", str2).toString();
                                                string7.getClass();
                                                SimUpgrade.atomic(file, string7);
                                                return unit;
                                            }
                                            Util$$ExternalSyntheticLambda2.m("Preload update already pending");
                                        } else {
                                            file = new File(file2, "preload-upgrade.json");
                                            if (!file.exists()) {
                                                JSONObject jSONObjectPut112 = ErrorCode$EnumUnboxingLocalUtility.m724m("from", str3).put("to", romProfile.hash).put("profile", new String(romProfile2.raw, charset)).put("session", new JSONObject(FilesKt.readText(new File(file2, "session.json"), charset))).put("slot", FilesKt.readText(new File(file2, "source.slot"), charset)).put("policy", FilesKt.readText(new File(file2, "data.policy"), charset)).put("ready", jobStore.packageReady(file2, false));
                                                if (jSONObject == null) {
                                                    obj = jSONObject;
                                                    obj = JSONObject.NULL;
                                                }
                                                obj = jSONObject;
                                                JSONObject jSONObjectPut113 = jSONObjectPut112.put("approval", obj).put("serverRejectedDraft", z);
                                                if (runtimePackage2 != null) {
                                                    str = runtimePackage2.envelope;
                                                } else {
                                                    str = null;
                                                }
                                                if (str == null) {
                                                    str = "";
                                                }
                                                JSONObject jSONObjectPut114 = jSONObjectPut113.put("runtime", str);
                                                runtimePackage = romProfile2.runtime;
                                                if (runtimePackage != null) {
                                                    str2 = runtimePackage.envelope;
                                                } else {
                                                    str2 = null;
                                                }
                                                if (str2 == null) {
                                                    str2 = "";
                                                }
                                                String string8 = jSONObjectPut114.put("previousRuntime", str2).toString();
                                                string8.getClass();
                                                SimUpgrade.atomic(file, string8);
                                                return unit;
                                            }
                                            Util$$ExternalSyntheticLambda2.m("Preload update already pending");
                                        }
                                        Util$$ExternalSyntheticLambda2.m("Existing access receipt must be preserved");
                                    } else {
                                        if (!Intrinsics.areEqual(jSONObject.getString("orderId"), new JSONObject(FilesKt.readText(file4, charset)).getString("orderId"))) {
                                        }
                                        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                                    }
                                } else {
                                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                                }
                            } else {
                                Util$$ExternalSyntheticLambda2.m("Saved execution contract changed");
                            }
                        } else {
                            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                        }
                    } else {
                        Util$$ExternalSyntheticLambda2.m("CMT_DORMANT_WRONG_SESSION");
                    }
                } else {
                    Util$$ExternalSyntheticLambda2.m("Preload update changed the ROM profile");
                }
                return null;
            case 1:
                return new SheetState(this.f$4, (Function0) this.f$0, (Function0) this.f$1, (SheetValue) this.f$2, (Function1) this.f$3);
            default:
                SoftwareKeyboardController softwareKeyboardController = (SoftwareKeyboardController) this.f$0;
                Function1 function1 = (Function1) this.f$1;
                VivoRfPromptOptionUi vivoRfPromptOptionUi = (VivoRfPromptOptionUi) this.f$2;
                boolean z3 = this.f$4;
                MutableState mutableState = (MutableState) this.f$3;
                if (softwareKeyboardController != null) {
                    ((DelegatingSoftwareKeyboardController) softwareKeyboardController).hide();
                }
                String string9 = StringsKt.trim((String) mutableState.getValue()).toString();
                mutableState.setValue("");
                function1.invoke(new UiAction.SubmitVivoRfUserReply(vivoRfPromptOptionUi.id, string9, z3, vivoRfPromptOptionUi.grantsVoiceCallTest));
                return unit;
        }
    }
}
