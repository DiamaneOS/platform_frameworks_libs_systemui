/*
 * SPDX-License-Identifier: Apache-2.0
 * Copyright 2026 The DiamaneOS Project
 */

package com.android.systemui.monet;

import com.google.ux.material.libmonet.dynamiccolor.DynamicColor;
import com.google.ux.material.libmonet.dynamiccolor.DynamicScheme;
import com.google.ux.material.libmonet.hct.Hct;

import java.util.List;
import java.util.function.Supplier;

/** Bridges host-compiled {@link DynamicColors} to the device-side Tally palette classes. */
final class TallyMonetBridge implements DynamicColors.TallyHook {
    TallyMonetBridge() {}

    @Override
    public List<Supplier<DynamicColor>> withTallyRoles(List<Supplier<DynamicColor>> colors) {
        return TallyDynamicColors.withTallyRoles(colors);
    }

    @Override
    public Hct stop(DynamicScheme scheme, String paletteName, double tone) {
        return scheme instanceof SchemeTally t ? t.stop(paletteName, tone) : null;
    }
}
