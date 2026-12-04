/*
 * Copyright (C) 2026 AxionOS
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.android.settings.deviceinfo.firmwareversion

import android.content.Context
import android.os.SystemProperties
import androidx.preference.Preference
import com.android.settings.R
import com.android.settings.contract.TAG_DEVICE_STATE_PREFERENCE
import com.android.settingslib.metadata.PreferenceAvailabilityProvider
import com.android.settingslib.metadata.PreferenceMetadata
import com.android.settingslib.metadata.PreferenceSummaryProvider
import com.android.settingslib.metadata.preferencesapi.Stability
import com.android.settingslib.preference.PreferenceBinding

class AxionVersionPreference :
    PreferenceMetadata, PreferenceAvailabilityProvider, PreferenceSummaryProvider, PreferenceBinding {

    override val key: String
        get() = "axion_version"


    override val purpose: Int
        get() = R.string.axion_version
    override val title: Int
        get() = R.string.axion_version

    override val indexable: Boolean
        get() = false

    override fun tags(context: Context) = arrayOf(TAG_DEVICE_STATE_PREFERENCE)


    override val availabilityDescription =
        "Available when ro.lineage.display.version is set."

    override fun getAvailabilityStability() = Stability.STABLE_UNTIL_APK_UPDATE
    override fun isAvailable(context: Context): Boolean =
        SystemProperties.get(KEY_AXION_VERSION_PROP).isNotEmpty()

    override fun getSummary(context: Context): CharSequence =
        SystemProperties.get(
            KEY_AXION_VERSION_PROP,
            context.getString(R.string.axion_version_default),
        )

    override fun bind(preference: Preference, metadata: PreferenceMetadata) {
        super.bind(preference, metadata)
        preference.isSelectable = false
        preference.isCopyingEnabled = true
    }

    companion object {
        private const val KEY_AXION_VERSION_PROP = "ro.lineage.display.version"
    }
}
