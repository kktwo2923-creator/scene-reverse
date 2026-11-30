package a;

import android.accessibilityservice.AccessibilityService;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.omarea.Scene;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class yq extends ga1 {
    public final String[] b;
    public final String[] c;
    public final String[] d;
    public final String[] e;
    public final String[] f;
    public final String[] g;
    public final String[] h;
    public final String[] i;
    public final String[] j;

    public yq() {
        super(9);
        this.b = new String[]{"允许", "Allow"};
        this.c = new String[]{"installation…", "安装准备中", "检测中", "扫描中", "正在准备安装应用"};
        this.d = new String[]{"已了解应用的风险检测结果", "我已了解此应用的风险检测结果", "已了解此应用未经安全检查"};
        this.e = new String[]{"Update", "继续更新", "更新", "继续安装", "下一步", "下一步", "Next", "Next", "仍然安装"};
        this.f = new String[]{"允许本次安装", "安装", "Install", "安裝", "Install"};
        this.g = new String[]{"安装中", "Installing", "扫描中"};
        this.h = new String[]{"完成", "Done", "OK"};
        this.i = new String[]{"你喜欢", "推荐", "广告", "还下载", "还喜欢"};
        this.j = new String[]{"Don't", "商店", "安全", "删除", "退出", "取消"};
    }

    public static void A(AccessibilityService accessibilityService, AccessibilityEvent accessibilityEvent) {
        xk1.A(accessibilityService, "service");
        xk1.A(accessibilityEvent, "event");
        fq fqVar = Scene.e;
        if (!nv1.t("is_auto_install", false) || accessibilityEvent.getSource() == null) {
            return;
        }
        try {
            AccessibilityNodeInfo source = accessibilityEvent.getSource();
            xk1.x(source);
            String[] strArr = {"继续安装", "Install"};
            for (int i = 0; i < 2; i++) {
                List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText = source.findAccessibilityNodeInfosByText(strArr[i]);
                if (findAccessibilityNodeInfosByText != null && !findAccessibilityNodeInfosByText.isEmpty()) {
                    int size = findAccessibilityNodeInfosByText.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        AccessibilityNodeInfo accessibilityNodeInfo = findAccessibilityNodeInfosByText.get(i2);
                        xk1.z(accessibilityNodeInfo, "next2Nodes[i]");
                        AccessibilityNodeInfo accessibilityNodeInfo2 = accessibilityNodeInfo;
                        String obj = accessibilityNodeInfo2.getClassName().toString();
                        Locale locale = Locale.getDefault();
                        xk1.z(locale, "getDefault()");
                        String lowerCase = obj.toLowerCase(locale);
                        xk1.z(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                        if (am1.d2(lowerCase, "button")) {
                            if (!accessibilityNodeInfo2.isEnabled()) {
                                accessibilityNodeInfo2.setEnabled(true);
                            }
                            if (!ga1.c(accessibilityNodeInfo2)) {
                                ga1.u(accessibilityNodeInfo2, accessibilityService);
                            }
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    public static /* synthetic */ void y(yq yqVar, String[] strArr, AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityService accessibilityService, long j, int i) {
        if ((i & 8) != 0) {
            j = 0;
        }
        yqVar.x(strArr, accessibilityNodeInfo, accessibilityService, j, false);
    }

    public static void z(String[] strArr, AccessibilityNodeInfo accessibilityNodeInfo) {
        for (String str : strArr) {
            List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText = accessibilityNodeInfo.findAccessibilityNodeInfosByText(str);
            if (findAccessibilityNodeInfosByText != null && !findAccessibilityNodeInfosByText.isEmpty()) {
                int size = findAccessibilityNodeInfosByText.size();
                for (int i = 0; i < size; i++) {
                    AccessibilityNodeInfo accessibilityNodeInfo2 = findAccessibilityNodeInfosByText.get(i);
                    xk1.A(accessibilityNodeInfo2, "node");
                    if (accessibilityNodeInfo2.isCheckable() && !accessibilityNodeInfo2.isChecked()) {
                        try {
                            accessibilityNodeInfo2.setChecked(true);
                        } catch (Exception e) {
                            e.printStackTrace();
                            if (!accessibilityNodeInfo2.isChecked()) {
                                if (!ga1.c(accessibilityNodeInfo2)) {
                                }
                            }
                        }
                        Thread.sleep(200L);
                    }
                }
            }
        }
    }

    public final void B(AccessibilityService accessibilityService, AccessibilityEvent accessibilityEvent) {
        xk1.A(accessibilityService, "service");
        xk1.A(accessibilityEvent, "event");
        fq fqVar = Scene.e;
        if (!nv1.t("is_auto_install", false) || accessibilityEvent.getSource() == null) {
            return;
        }
        try {
            AccessibilityNodeInfo source = accessibilityEvent.getSource();
            xk1.x(source);
            AccessibilityNodeInfo root = source.getWindow().getRoot();
            String[] strArr = this.b;
            xk1.z(root, "view");
            y(this, strArr, root, accessibilityService, 0L, 24);
            for (String str : this.c) {
                while (true) {
                    List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText = root.findAccessibilityNodeInfosByText(str);
                    if (findAccessibilityNodeInfosByText != null && !findAccessibilityNodeInfosByText.isEmpty()) {
                        Thread.sleep(200L);
                    }
                }
            }
            z(this.d, root);
            y(this, this.e, root, accessibilityService, 200L, 16);
            x(this.f, root, accessibilityService, 200L, true);
            for (String str2 : this.g) {
                while (true) {
                    List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText2 = root.findAccessibilityNodeInfosByText(str2);
                    if (findAccessibilityNodeInfosByText2 != null && !findAccessibilityNodeInfosByText2.isEmpty()) {
                        Thread.sleep(200L);
                    }
                }
            }
            y(this, this.h, root, accessibilityService, 0L, 24);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a4 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x(String[] strArr, AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityService accessibilityService, long j, boolean z) {
        for (String str : strArr) {
            List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText = accessibilityNodeInfo.findAccessibilityNodeInfosByText(str);
            if (findAccessibilityNodeInfosByText != null && !findAccessibilityNodeInfosByText.isEmpty()) {
                int size = findAccessibilityNodeInfosByText.size();
                for (int i = 0; i < size; i++) {
                    CharSequence text = findAccessibilityNodeInfosByText.get(i).getText();
                    xk1.x(text);
                    String obj = text.toString();
                    String[] strArr2 = this.j;
                    int length = strArr2.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            AccessibilityNodeInfo accessibilityNodeInfo2 = findAccessibilityNodeInfosByText.get(i);
                            xk1.z(accessibilityNodeInfo2, "nodes[i]");
                            ga1.c(accessibilityNodeInfo2);
                            AccessibilityNodeInfo accessibilityNodeInfo3 = findAccessibilityNodeInfosByText.get(i);
                            xk1.z(accessibilityNodeInfo3, "nodes[i]");
                            AccessibilityNodeInfo d = ga1.d(accessibilityNodeInfo3);
                            if (d != null) {
                                if (!d.isEnabled()) {
                                    d.setEnabled(true);
                                }
                                if (z) {
                                    for (String str2 : this.i) {
                                        List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText2 = accessibilityNodeInfo.findAccessibilityNodeInfosByText(str2);
                                        if (findAccessibilityNodeInfosByText2 != null && !findAccessibilityNodeInfosByText2.isEmpty()) {
                                            fq fqVar = Scene.e;
                                            nv1.Y("界面上疑似存在广告，SCENE跳过自动点击[安装]！", 0);
                                            break;
                                        }
                                    }
                                }
                                if (!ga1.c(d)) {
                                    ga1.u(d, accessibilityService);
                                    if (j <= 0) {
                                        try {
                                            Thread.sleep(j);
                                        } catch (Exception unused) {
                                        }
                                    }
                                }
                                if (j <= 0) {
                                }
                            }
                        } else if (am1.d2(obj, strArr2[i2])) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
    }
}
