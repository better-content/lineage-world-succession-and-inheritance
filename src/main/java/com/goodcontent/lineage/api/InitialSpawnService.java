package com.goodcontent.lineage.api;

import com.goodcontent.lineage.PrestigeCoordinator;
import net.minecraft.server.MinecraftServer;

/** Read-only onboarding bridge for the fresh world's shared-spawn preparation state. */
public final class InitialSpawnService {
    public enum Status { NOT_APPLICABLE, PENDING, RESOLVED, FALLBACK, FAILED }

    private InitialSpawnService() {}

    public static Status status(MinecraftServer server) {
        return PrestigeCoordinator.initialSpawnStatus(server);
    }
}
