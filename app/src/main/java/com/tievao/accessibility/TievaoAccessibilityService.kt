package com.tievao.accessibility

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent

class TievaoAccessibilityService : AccessibilityService() {
    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // Intentionally passive: future vision modules can consume approved events here.
    }

    override fun onInterrupt() = Unit
}
