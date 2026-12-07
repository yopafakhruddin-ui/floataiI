package app.floatai;

import android.accessibilityservice.AccessibilityService;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

public class GeminiAccessibilityService extends AccessibilityService {

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        if (event.getPackageName() == null) return;
        
        // Memastikan event berasal dari aplikasi Gemini
        if (event.getPackageName().toString().contains("google.android.apps.bard")) {
            AccessibilityNodeInfo rootNode = getRootInActiveWindow();
            if (rootNode != null) {
                traverseAndExtract(rootNode);
                rootNode.recycle();
            }
        }
    }

    private void traverseAndExtract(AccessibilityNodeInfo node) {
        if (node == null) return;

        if (node.getText() != null) {
            String nodeText = node.getText().toString();
            // Proses teks jawaban dari Gemini di sini
        }

        for (int i = 0; i < node.getChildCount(); i++) {
            AccessibilityNodeInfo child = node.getChild(i);
            traverseAndExtract(child);
            if (child != null) {
                child.recycle();
            }
        }
    }

    @Override
    public void onInterrupt() {
        // Dipanggil saat sistem menghentikan service
    }
}
