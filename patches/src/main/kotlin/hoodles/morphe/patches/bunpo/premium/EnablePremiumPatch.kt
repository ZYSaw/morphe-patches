/**
 * Copyright 2026 Hoo-dles
 * https://github.com/hoo-dles/morphe-patches
 */

package hoodles.morphe.patches.bunpo.premium

import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patches.all.misc.extension.activityOnCreateExtensionHook
import hoodles.morphe.compatibility.Compat
import hoodles.morphe.patches.shared.revenuecat.getAddObfuscatedEntitlementPatch

val addEntitlementPatch = getAddObfuscatedEntitlementPatch("platinum",
    activityOnCreateExtensionHook("/SplashActivity;")
)

val enablePremiumPatch = bytecodePatch(
    name = "Enable Platinum",
    description = "Enables app features locked behind the subscription paywall. Requirements: strict apk version"
) {
    compatibleWith(Compat.BUNPO)

    // Bunpo 3.32.1+ no longer ships Pairip, so stripPairipPatch and the arm64-only requirement were dropped.
    dependsOn(addEntitlementPatch)
}
