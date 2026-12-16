package hoodles.morphe.patches.shared.revenuecat

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patches.all.misc.extension.ExtensionHook
import app.morphe.patches.all.misc.extension.activityOnCreateExtensionHook
import app.morphe.patches.all.misc.extension.sharedExtensionPatch


fun getAddEntitlementPatch(entitlementName: String = "premium", activityOnCreateExtensionHook: ExtensionHook = activityOnCreateExtensionHook()) = bytecodePatch {
    val sharedExtensionPatch = sharedExtensionPatch(
        "all/revenuecat",
        activityOnCreateExtensionHook
    )
    dependsOn(sharedExtensionPatch)

    execute {
        EntitlementInfosCtorFingerprint.method.addInstructions(0, """
            const-string v0, "$entitlementName"
            invoke-static {p1, p2, v0}, Lhoodles/morphe/extension/revenuecat/PurchaseHelper;->addEntitlement(Ljava/util/Map;Lcom/revenuecat/purchases/VerificationResult;Ljava/lang/String;)V
        """.trimIndent())
    }
}

fun getAddObfuscatedEntitlementPatch(
    entitlementName: String = "premium",
    activityOnCreateExtensionHook: ExtensionHook = activityOnCreateExtensionHook()
) = bytecodePatch {
    val sharedExtensionPatch = sharedExtensionPatch(
        "all/revenuecat",
        activityOnCreateExtensionHook
    )
    dependsOn(sharedExtensionPatch)

    execute {
        val entitlementInfoType = ObfuscatedEntitlementInfoCtorFingerprint.method.definingClass
        ObfuscatedEntitlementInfosCtorFingerprint.method.addInstructions(0, """
            const-string v0, "$entitlementName"
            const-class v1, $entitlementInfoType
            invoke-static {p1, p2, v0, v1}, Lhoodles/morphe/extension/revenuecat/ObfuscatedPurchaseHelper;->addEntitlement(Ljava/util/Map;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Class;)V
        """.trimIndent())
    }
}