package com.goodcontent.lineage.worldshaping.inheritance;

import com.goodcontent.seednurseries.CultivarCatalog;

/** Typed optional-mod boundary; loaded only after the cultivar mod is present. */
final class CultivarInheritance {
    private CultivarInheritance() {}
    static boolean allowed(String id) {
        var cultivar = CultivarCatalog.bySeed(id);
        return cultivar != null && CultivarCatalog.resolves(cultivar);
    }
}
