package hoodles.morphe.patches.shared.revenuecat

import app.morphe.patcher.Fingerprint

object EntitlementInfosCtorFingerprint : Fingerprint (
    definingClass = "Lcom/revenuecat/purchases/EntitlementInfos;",
    name = "<init>",
    parameters = listOf("Ljava/util/Map;", "Lcom/revenuecat/purchases/VerificationResult;")
)

object CustomerInfoCtorFingerprint : Fingerprint (
    definingClass = "Lcom/revenuecat/purchases/CustomerInfo;",
    name = "<init>",
    parameters = listOf(
        "Lcom/revenuecat/purchases/EntitlementInfos;",
        "Ljava/util/Map;",
        "Ljava/util/Map;",
        "Ljava/util/Date;",
        "I",
        "Ljava/util/Date;",
        "Ljava/lang/String;",
        "Landroid/net/Uri;",
        "Ljava/util/Date;",
        "Lorg/json/JSONObject;",
        "Lcom/revenuecat/purchases/CustomerInfoOriginalSource;",
        "Z"
    )
)

object ObfuscatedEntitlementInfosCtorFingerprint : Fingerprint(
    classFingerprint = Fingerprint(
        strings = listOf("null cannot be cast to non-null type com.revenuecat.purchases.EntitlementInfos")
    ),
    name = "<init>",
    parameters = listOf("Ljava/util/Map;", "L")
)

object ObfuscatedEntitlementInfoCtorFingerprint : Fingerprint(
    classFingerprint = Fingerprint(
        strings = listOf("null cannot be cast to non-null type com.revenuecat.purchases.EntitlementInfo")
    ),
    name = "<init>",
    parameters = listOf(
        "Ljava/lang/String;",
        "Z",
        "Z",
        "L",
        "Ljava/util/Date;",
        "Ljava/util/Date;",
        "Ljava/util/Date;",
        "L",
        "Ljava/lang/String;",
        "Ljava/lang/String;",
        "Z",
        "Ljava/util/Date;",
        "Ljava/util/Date;",
        "L",
        "Lorg/json/JSONObject;",
        "L"
    )
)