package hoodles.morphe.extension.revenuecat;

import org.json.JSONObject;

import java.lang.reflect.Constructor;
import java.util.Date;
import java.util.Map;

public class ObfuscatedPurchaseHelper {
    private static final long YEAR_IN_MS = 31536000000L;
    private static final Date now;
    private static final Date expiry;

    static {
        now = new Date();
        expiry = new Date(now.getTime() + YEAR_IN_MS);
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    public static void addEntitlement(Map all, Object verification, String entitlementName, Class<?> entitlementInfoClass) {
        try {
            Constructor<?> targetCtor = null;
            for (Constructor<?> ctor : entitlementInfoClass.getDeclaredConstructors()) {
                if (ctor.getParameterTypes().length == 16) {
                    targetCtor = ctor;
                    break;
                }
            }
            if (targetCtor == null) {
                throw new IllegalStateException("EntitlementInfo 16-arg constructor not found");
            }
            targetCtor.setAccessible(true);
            Class<?>[] params = targetCtor.getParameterTypes();
            Object periodType = Enum.valueOf((Class<? extends Enum>) params[3], "NORMAL");
            Object store = Enum.valueOf((Class<? extends Enum>) params[7], "PLAY_STORE");
            Object ownershipType = Enum.valueOf((Class<? extends Enum>) params[13], "PURCHASED");

            Object entitlement = targetCtor.newInstance(
                "",
                Boolean.TRUE,
                Boolean.TRUE,
                periodType,
                now,
                now,
                expiry,
                store,
                "",
                "",
                Boolean.FALSE,
                null,
                null,
                ownershipType,
                new JSONObject(),
                verification
            );
            all.put(entitlementName, entitlement);
        } catch (Throwable t) {
            throw new RuntimeException(t);
        }
    }
}
