package a;

import android.accessibilityservice.AccessibilityService;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.omarea.Scene;
import java.util.List;

/* loaded from: classes.dex */
public final class wq extends ga1 {
    public final String[] b;
    public final String[] c;
    public final String[] d;

    public wq() {
        super(9);
        this.b = new String[]{"始终允许", "仅在使用中允许", "允许访问全部", "允许", "Allow"};
        this.c = new String[]{"发送通知", "获取已安装的应用", "获取位置信息", "访问设备上的照片", "访问照片和视频", "访问设备上的音乐和视频", "通话状态和移动网络信息", "发现并连接到附近的设备"};
        this.d = new String[]{"Don't", "商店", "安全", "删除", "退出", "取消"};
    }

    public static CharSequence y(wq wqVar, String[] strArr, AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityService accessibilityService) {
        wqVar.getClass();
        for (String str : strArr) {
            List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText = accessibilityNodeInfo.findAccessibilityNodeInfosByText(str);
            if (findAccessibilityNodeInfosByText != null && !findAccessibilityNodeInfosByText.isEmpty()) {
                int size = findAccessibilityNodeInfosByText.size();
                for (int i = 0; i < size; i++) {
                    CharSequence text = findAccessibilityNodeInfosByText.get(i).getText();
                    xk1.x(text);
                    String obj = text.toString();
                    String[] strArr2 = wqVar.d;
                    int length = strArr2.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            AccessibilityNodeInfo accessibilityNodeInfo2 = findAccessibilityNodeInfosByText.get(i);
                            xk1.z(accessibilityNodeInfo2, "nodes[i]");
                            AccessibilityNodeInfo d = ga1.d(accessibilityNodeInfo2);
                            if (d != null) {
                                if (!d.isEnabled()) {
                                    d.setEnabled(true);
                                }
                                if (!ga1.c(d)) {
                                    ga1.u(d, accessibilityService);
                                }
                                CharSequence text2 = findAccessibilityNodeInfosByText.get(i).getText();
                                xk1.x(text2);
                                return text2;
                            }
                        } else {
                            if (am1.d2(obj, strArr2[i2])) {
                                break;
                            }
                            i2++;
                        }
                    }
                }
            }
        }
        return null;
    }

    public final void x(AccessibilityService accessibilityService, AccessibilityEvent accessibilityEvent) {
        String str;
        CharSequence y;
        xk1.A(accessibilityService, "service");
        xk1.A(accessibilityEvent, "event");
        fq fqVar = Scene.e;
        if (!nv1.t("is_auto_allow", false) || accessibilityEvent.getSource() == null) {
            return;
        }
        try {
            AccessibilityNodeInfo source = accessibilityEvent.getSource();
            xk1.x(source);
            String[] strArr = this.c;
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    str = null;
                    break;
                }
                str = strArr[i];
                xk1.z(source.findAccessibilityNodeInfosByText(str), "view.findAccessibilityNodeInfosByText(text)");
                if (!r5.isEmpty()) {
                    break;
                } else {
                    i++;
                }
            }
            if (str == null || (y = y(this, this.b, source, accessibilityService)) == null) {
                return;
            }
            fq fqVar2 = Scene.e;
            nv1.Y("Scene为“" + str + "”请求选择了“" + ((Object) y) + "”", 0);
        } catch (Exception unused) {
        }
    }
}
