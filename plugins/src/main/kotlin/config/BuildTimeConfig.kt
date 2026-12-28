/*
 * Copyright (c) 2025 Element Creations Ltd.
 * Copyright 2025 New Vector Ltd.
 *
 * SPDX-License-Identifier: AGPL-3.0-only OR LicenseRef-Element-Commercial.
 * Please see LICENSE files in the repository root for full details.
 */

package config

object BuildTimeConfig {
    const val APPLICATION_ID = "me.hkai.lingxi"
    const val APPLICATION_NAME = "灵犀"
    // OAuth redirect scheme; must match the reversed client_uri host (chat.hkai.me),
    // otherwise MAS rejects dynamic client registration.
    val METADATA_HOST_REVERSED: String? = "me.hkai.chat"
    val OAUTH_CLIENT_URL_PATH: String? = "apps/android"
    val URL_WEBSITE: String? = "https://chat.hkai.me/lingxi"
    val URL_LOGO: String? = "https://chat.hkai.me/lingxi/lingxi-icon.png"
    val URL_COPYRIGHT: String? = "https://chat.hkai.me/lingxi/copyright"
    val URL_ACCEPTABLE_USE: String? = "https://chat.hkai.me/lingxi/terms"
    val URL_PRIVACY: String? = "https://chat.hkai.me/lingxi/privacy"
    val URL_POLICY: String? = "https://chat.hkai.me/lingxi/privacy"
    val SERVICES_MAPTILER_BASE_URL: String? = null
    val SERVICES_MAPTILER_APIKEY: String? = null
    val SERVICES_MAPTILER_LIGHT_MAPID: String? = null
    val SERVICES_MAPTILER_DARK_MAPID: String? = null
    val SERVICES_POSTHOG_HOST: String? = null
    val SERVICES_POSTHOG_APIKEY: String? = null
    val SERVICES_SENTRY_DSN: String? = null
    val SERVICES_SENTRY_DSN_RUST: String? = null
    val BUG_REPORT_URL: String? = null
    val BUG_REPORT_APP_NAME: String? = null
    const val PUSH_CONFIG_INCLUDE_FIREBASE: Boolean = false
    const val PUSH_CONFIG_INCLUDE_UNIFIED_PUSH: Boolean = true
    val PUSHER_APP_ID_RELEASE: String? = null
    val PUSHER_APP_ID_DEBUG: String? = null
    val PUSHER_APP_ID_NIGHTLY: String? = null
    const val ELEMENT_LINKS_ENABLED: Boolean = false
    const val ELEMENT_MOBILE_LINK_PATH: String = "/element/"
    const val MATRIX_SCHEME_LINKS_ENABLED: Boolean = false
}
