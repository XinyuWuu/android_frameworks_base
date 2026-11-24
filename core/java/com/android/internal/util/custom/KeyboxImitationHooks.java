/*
 * SPDX-FileCopyrightText: 2024 Paranoid Android
 * SPDX-FileCopyrightText: 2025 Neoteric OS
 * SPDX-License-Identifier: Apache-2.0
 */
package com.android.internal.util.custom;

import android.hardware.security.keymint.KeyParameter;
import android.system.keystore2.IKeystoreSecurityLevel;
import android.system.keystore2.KeyDescriptor;
import android.system.keystore2.KeyEntryResponse;
import android.system.keystore2.KeyMetadata;

import java.util.Collection;

/**
 * @hide
 *
 * Play Integrity is left to whatever module the user installs. These hooks no longer
 * mint or substitute an attestation chain; keystore itself handles the request.
 */
public class KeyboxImitationHooks {

    public static KeyEntryResponse onGetKeyEntry(KeyDescriptor descriptor) {
        return null;
    }

    public static KeyMetadata generateKey(IKeystoreSecurityLevel level, KeyDescriptor descriptor,
            Collection<KeyParameter> args) {
        return null;
    }

    public static void setSuccessFlag(boolean flag) {
    }
}
