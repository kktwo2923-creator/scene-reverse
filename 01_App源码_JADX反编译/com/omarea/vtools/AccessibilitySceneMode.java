package com.omarea.vtools;

import a.a41;
import a.am1;
import a.ar;
import a.br;
import a.c00;
import a.f;
import a.f30;
import a.fq;
import a.ft0;
import a.g3;
import a.ga1;
import a.ge0;
import a.i81;
import a.j40;
import a.jt0;
import a.lx;
import a.ms;
import a.mz;
import a.ne0;
import a.nv1;
import a.o0;
import a.p0;
import a.q0;
import a.q30;
import a.ql;
import a.r0;
import a.s0;
import a.sd0;
import a.sl1;
import a.sq;
import a.t0;
import a.tu0;
import a.w31;
import a.wq;
import a.ww;
import a.xj0;
import a.xk1;
import a.xl1;
import a.y61;
import a.ym1;
import a.yq;
import a.za0;
import a.zl;
import a.zx0;
import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import android.util.LruCache;
import android.view.View;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import com.omarea.Scene;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class AccessibilitySceneMode extends AccessibilityService implements tu0 {
    public static long B = SystemClock.uptimeMillis();
    public static long C;
    public static final /* synthetic */ int D = 0;
    public boolean A;
    public boolean c;
    public final boolean d = true;
    public ArrayList e = new ArrayList();
    public int f = 1080;
    public int g = 2340;
    public boolean h;
    public w31 i;
    public final ArrayList j;
    public int k;
    public final int l;
    public final int m;
    public long n;
    public long o;
    public String p;
    public ar q;
    public final ArrayList r;
    public final Map s;
    public final Set t;
    public final LruCache u;
    public final ym1 v;
    public Timer w;
    public long x;
    public final long y;
    public final long z;

    public AccessibilitySceneMode() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("com.android.systemui");
        this.j = arrayList;
        this.l = 4194336;
        this.m = 4196384;
        this.r = xk1.h(4, 2, 5, 3, -1);
        xk1.h(4, 2, 5, -1);
        y61[] y61VarArr = {new y61("com.tencent.mm.plugin.appbrand.ui.AppBrandLauncherUI", "com.tencent.mm:appbrand"), new y61("com.tencent.mm.plugin.appbrand.launching.AppBrandLaunchProxyUI", "com.tencent.mm:appbrand"), new y61("com.tencent.mm.plugin.appbrand.ui.AppBrandPluginUI", "com.tencent.mm:appbrand"), new y61("com.tencent.mm.plugin.appbrand.ui.AppBrandUI", "com.tencent.mm:appbrand"), new y61("com.tencent.mm.plugin.appbrand.ui.AppBrandUI00", "com.tencent.mm:appbrand"), new y61("com.tencent.mm.plugin.appbrand.ui.AppBrandUI01", "com.tencent.mm:appbrand"), new y61("com.tencent.mm.plugin.appbrand.ui.AppBrandUI02", "com.tencent.mm:appbrand"), new y61("com.tencent.mm.plugin.appbrand.ui.AppBrandUI03", "com.tencent.mm:appbrand"), new y61("com.tencent.mm.plugin.appbrand.ui.AppBrandUI04", "com.tencent.mm:appbrand")};
        LinkedHashMap linkedHashMap = new LinkedHashMap(xk1.G0(9));
        sq.i2(linkedHashMap, y61VarArr);
        this.s = linkedHashMap;
        this.t = xk1.t1("com.tencent.mm.plugin.appbrand.ui.AppBrandLauncherUI", "com.tencent.mm.plugin.appbrand.launching.AppBrandLaunchProxyUI", "com.tencent.mm.plugin.appbrand.ui.AppBrandPluginUI", "com.tencent.mm.plugin.appbrand.ui.AppBrandUI", "com.tencent.mm.plugin.appbrand.ui.AppBrandUI00", "com.tencent.mm.plugin.appbrand.ui.AppBrandUI01", "com.tencent.mm.plugin.appbrand.ui.AppBrandUI02", "com.tencent.mm.plugin.appbrand.ui.AppBrandUI03", "com.tencent.mm.plugin.appbrand.ui.AppBrandUI04", "com.tencent.mm.plugin.scanner.ui.BaseScanUI", "com.tencent.mm.plugin.recordvideo.activity.MMRecordUI", "com.tencent.wework.login.controller.LoginScannerActivity", "com.tencent.mobileqq.olympic.activity.ScanTorchActivity", "com.tencent.aelight.camera.aebase.QIMCameraCaptureActivity", "dov.com.qq.im.QIMCameraCaptureActivity", "com.alipay.mobile.scan.as.main.MainCaptureActivity", "com.jd.lib.scan.lib.zxing.client.android.CaptureActivity", "com.jd.lib.scan.lib.zxing.client.android.NewCaptureActivity", "com.etao.feimagesearch.capture.CaptureActivity", "com.bilibili.app.qrcode.QRcodeCaptureActivity", "com.oplus.scanner.ui.main.CameraActivity", "com.xiaomi.scanner.app.ScanActivity", "com.flyme.scanner.CaptureActivity", "kt.com.fcbox.hiveconsumer.app.business.scan.ScanActivity");
        this.u = new LruCache(10);
        this.v = new ym1(o0.d);
        this.y = 7000L;
        this.z = 3000L;
    }

    public static void e(AccessibilitySceneMode accessibilitySceneMode) {
        accessibilitySceneMode.f();
        synchronized (accessibilitySceneMode) {
            accessibilitySceneMode.x = System.currentTimeMillis();
            if (accessibilitySceneMode.w == null) {
                Timer timer = new Timer("ActivityContentAnalyser");
                ms msVar = new ms(1, accessibilitySceneMode);
                long j = accessibilitySceneMode.z;
                timer.schedule(msVar, j, j);
                accessibilitySceneMode.w = timer;
            }
        }
    }

    public final void a() {
        Object systemService = getSystemService("window");
        xk1.y(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Point point = new Point();
        ((WindowManager) systemService).getDefaultDisplay().getRealSize(point);
        int i = point.x;
        if (i != this.f || point.y != this.g) {
            this.f = i;
            this.g = point.y;
        }
        this.h = (getResources().getConfiguration().screenLayout & 15) >= 3;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:211|(5:231|(1:233)|(2:219|(1:221))|222|(2:224|225)(1:226))|214|215|216|217|(0)|222|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x04b6, code lost:
    
        r16 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:219:0x04bc A[Catch: Exception -> 0x053d, TRY_ENTER, TryCatch #1 {Exception -> 0x053d, blocks: (B:197:0x0481, B:199:0x048c, B:208:0x047c, B:219:0x04bc, B:221:0x04ea, B:222:0x04ed, B:224:0x0509, B:229:0x0496, B:231:0x049c, B:233:0x04a2, B:237:0x051a, B:238:0x0532, B:240:0x0536), top: B:187:0x043e }] */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0509 A[Catch: Exception -> 0x053d, TryCatch #1 {Exception -> 0x053d, blocks: (B:197:0x0481, B:199:0x048c, B:208:0x047c, B:219:0x04bc, B:221:0x04ea, B:222:0x04ed, B:224:0x0509, B:229:0x0496, B:231:0x049c, B:233:0x04a2, B:237:0x051a, B:238:0x0532, B:240:0x0536), top: B:187:0x043e }] */
    /* JADX WARN: Removed duplicated region for block: B:226:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x051a A[Catch: Exception -> 0x053d, TryCatch #1 {Exception -> 0x053d, blocks: (B:197:0x0481, B:199:0x048c, B:208:0x047c, B:219:0x04bc, B:221:0x04ea, B:222:0x04ed, B:224:0x0509, B:229:0x0496, B:231:0x049c, B:233:0x04a2, B:237:0x051a, B:238:0x0532, B:240:0x0536), top: B:187:0x043e }] */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0536 A[Catch: Exception -> 0x053d, TRY_LEAVE, TryCatch #1 {Exception -> 0x053d, blocks: (B:197:0x0481, B:199:0x048c, B:208:0x047c, B:219:0x04bc, B:221:0x04ea, B:222:0x04ed, B:224:0x0509, B:229:0x0496, B:231:0x049c, B:233:0x04a2, B:237:0x051a, B:238:0x0532, B:240:0x0536), top: B:187:0x043e }] */
    /* JADX WARN: Removed duplicated region for block: B:242:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x015a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x006c A[Catch: Exception -> 0x0053, TRY_LEAVE, TryCatch #5 {Exception -> 0x0053, blocks: (B:259:0x004c, B:23:0x005a, B:25:0x005e, B:26:0x0066, B:31:0x0075, B:33:0x009d, B:35:0x00a5, B:37:0x00a9, B:38:0x00b4, B:40:0x00b8, B:41:0x00bd, B:43:0x00c2, B:49:0x00d2, B:50:0x00df, B:52:0x00e5, B:53:0x00eb, B:58:0x0118, B:59:0x00af, B:60:0x013c, B:61:0x0140, B:63:0x0146, B:65:0x0153, B:72:0x015e, B:73:0x0167, B:79:0x0177, B:126:0x0199, B:131:0x01ba, B:256:0x006c), top: B:258:0x004c }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0075 A[Catch: Exception -> 0x0053, TRY_ENTER, TryCatch #5 {Exception -> 0x0053, blocks: (B:259:0x004c, B:23:0x005a, B:25:0x005e, B:26:0x0066, B:31:0x0075, B:33:0x009d, B:35:0x00a5, B:37:0x00a9, B:38:0x00b4, B:40:0x00b8, B:41:0x00bd, B:43:0x00c2, B:49:0x00d2, B:50:0x00df, B:52:0x00e5, B:53:0x00eb, B:58:0x0118, B:59:0x00af, B:60:0x013c, B:61:0x0140, B:63:0x0146, B:65:0x0153, B:72:0x015e, B:73:0x0167, B:79:0x0177, B:126:0x0199, B:131:0x01ba, B:256:0x006c), top: B:258:0x004c }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0146 A[Catch: Exception -> 0x0053, TryCatch #5 {Exception -> 0x0053, blocks: (B:259:0x004c, B:23:0x005a, B:25:0x005e, B:26:0x0066, B:31:0x0075, B:33:0x009d, B:35:0x00a5, B:37:0x00a9, B:38:0x00b4, B:40:0x00b8, B:41:0x00bd, B:43:0x00c2, B:49:0x00d2, B:50:0x00df, B:52:0x00e5, B:53:0x00eb, B:58:0x0118, B:59:0x00af, B:60:0x013c, B:61:0x0140, B:63:0x0146, B:65:0x0153, B:72:0x015e, B:73:0x0167, B:79:0x0177, B:126:0x0199, B:131:0x01ba, B:256:0x006c), top: B:258:0x004c }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x015d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x015e A[Catch: Exception -> 0x0053, TryCatch #5 {Exception -> 0x0053, blocks: (B:259:0x004c, B:23:0x005a, B:25:0x005e, B:26:0x0066, B:31:0x0075, B:33:0x009d, B:35:0x00a5, B:37:0x00a9, B:38:0x00b4, B:40:0x00b8, B:41:0x00bd, B:43:0x00c2, B:49:0x00d2, B:50:0x00df, B:52:0x00e5, B:53:0x00eb, B:58:0x0118, B:59:0x00af, B:60:0x013c, B:61:0x0140, B:63:0x0146, B:65:0x0153, B:72:0x015e, B:73:0x0167, B:79:0x0177, B:126:0x0199, B:131:0x01ba, B:256:0x006c), top: B:258:0x004c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(AccessibilityEvent accessibilityEvent) {
        ArrayList arrayList;
        boolean z;
        StringBuilder sb;
        Iterator it;
        Object obj;
        LruCache lruCache;
        int i;
        AccessibilityWindowInfo accessibilityWindowInfo;
        w31 w31Var;
        CharSequence packageName;
        w31 w31Var2;
        boolean z2;
        int i2;
        LruCache lruCache2;
        AccessibilityWindowInfo accessibilityWindowInfo2;
        int i3;
        StringBuilder sb2;
        int i4;
        CharSequence charSequence;
        CharSequence charSequence2;
        AccessibilitySceneMode accessibilitySceneMode = this;
        List<AccessibilityWindowInfo> windows = getWindows();
        if (windows == null || windows.size() <= 1) {
            arrayList = new ArrayList();
        } else {
            arrayList = new ArrayList();
            for (Object obj2 : windows) {
                if (!accessibilitySceneMode.r.contains(Integer.valueOf(((AccessibilityWindowInfo) obj2).getType()))) {
                    arrayList.add(obj2);
                }
            }
        }
        if (!(!arrayList.isEmpty())) {
            if (Build.VERSION.SDK_INT >= 28) {
                long currentTimeMillis = System.currentTimeMillis();
                C = currentTimeMillis;
                q30.K0(q30.b(za0.b), null, new p0(currentTimeMillis, accessibilitySceneMode, null), 3);
                return;
            }
            return;
        }
        boolean z3 = accessibilitySceneMode.d;
        boolean z4 = false;
        if (!z3) {
            try {
                if (!accessibilitySceneMode.c) {
                    z = false;
                    int i5 = (z || accessibilitySceneMode.h) ? 0 : (accessibilitySceneMode.g * accessibilitySceneMode.f) / 2;
                    sb = accessibilitySceneMode.i != null ? null : new StringBuilder();
                    if (sb != null) {
                        String[] strArr = {"Scene窗口检测\n", "屏幕: " + accessibilitySceneMode.g + "x" + accessibilitySceneMode.f};
                        for (int i6 = 0; i6 < 2; i6++) {
                            sb.append(strArr[i6]);
                        }
                        if (accessibilitySceneMode.c) {
                            sb.append(" 横向");
                        } else {
                            sb.append(" 竖向");
                        }
                        if (accessibilitySceneMode.h) {
                            sb.append(" Tablet");
                        }
                        sb.append("\n");
                        if (accessibilityEvent != null) {
                            int eventType = accessibilityEvent.getEventType();
                            String valueOf = eventType != 32 ? eventType != 2048 ? eventType != 4194304 ? String.valueOf(eventType) : "TYPE_WINDOWS_CHANGED" : "TYPE_WINDOW_CONTENT_CHANGED" : "TYPE_WINDOW_STATE_CHANGED";
                            AccessibilityNodeInfo source = accessibilityEvent.getSource();
                            sb.append("事件: " + valueOf + " " + ((Object) (source != null ? source.getPackageName() : null)) + "\n");
                            xl1.Y1(sb, "来源：", accessibilityEvent.getClassName());
                        } else {
                            sb.append("事件: 主动轮询 " + (new Date().getTime() / 1000) + "\n");
                        }
                    }
                    it = arrayList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        AccessibilityWindowInfo accessibilityWindowInfo3 = (AccessibilityWindowInfo) obj;
                        if (accessibilityWindowInfo3.isActive() || accessibilityWindowInfo3.isFocused()) {
                            break;
                        }
                    }
                    if (obj != null) {
                        return;
                    }
                    Iterator it2 = arrayList.iterator();
                    int i7 = 0;
                    int i8 = 0;
                    boolean z5 = false;
                    AccessibilityWindowInfo accessibilityWindowInfo4 = null;
                    AccessibilityWindowInfo accessibilityWindowInfo5 = null;
                    while (true) {
                        boolean hasNext = it2.hasNext();
                        lruCache = accessibilitySceneMode.u;
                        if (!hasNext) {
                            break;
                        }
                        try {
                            AccessibilityWindowInfo accessibilityWindowInfo6 = (AccessibilityWindowInfo) it2.next();
                            Iterator it3 = it2;
                            boolean z6 = z3;
                            int i9 = i5;
                            AccessibilityWindowInfo accessibilityWindowInfo7 = accessibilityWindowInfo5;
                            AccessibilityWindowInfo accessibilityWindowInfo8 = accessibilityWindowInfo4;
                            if ((z3 || accessibilitySceneMode.c) ? true : z4) {
                                Rect rect = new Rect();
                                accessibilityWindowInfo6.getBoundsInScreen(rect);
                                z2 = z5;
                                i2 = i7;
                                int i10 = i8;
                                i7 = (rect.bottom - rect.top) * (rect.right - rect.left);
                                if (sb != null) {
                                    boolean z7 = accessibilityWindowInfo6.isActive() || accessibilityWindowInfo6.isFocused();
                                    try {
                                        charSequence = (String) lruCache.get(Integer.valueOf(accessibilityWindowInfo6.getId()));
                                    } catch (Exception unused) {
                                    }
                                    if (charSequence == null) {
                                        AccessibilityNodeInfo root = accessibilityWindowInfo6.getRoot();
                                        if (root != null) {
                                            charSequence = root.getPackageName();
                                        }
                                        charSequence = null;
                                    }
                                    int layer = accessibilityWindowInfo6.getLayer();
                                    lruCache2 = lruCache;
                                    int type = accessibilityWindowInfo6.getType();
                                    StringBuilder sb3 = sb;
                                    int i11 = rect.left;
                                    int i12 = rect.top;
                                    int i13 = rect.right;
                                    int i14 = rect.bottom;
                                    int id = accessibilityWindowInfo6.getId();
                                    accessibilityWindowInfo2 = accessibilityWindowInfo6;
                                    StringBuilder sb4 = new StringBuilder();
                                    sb4.append("\n层级: ");
                                    sb4.append(layer);
                                    sb4.append(" ");
                                    sb4.append((Object) charSequence);
                                    sb4.append(" Focused：");
                                    sb4.append(z7);
                                    sb4.append("\n类型: ");
                                    sb4.append(type);
                                    sb4.append(" Rect[");
                                    sb4.append(i11);
                                    sb4.append(",");
                                    sb4.append(i12);
                                    sb4.append(",");
                                    sb4.append(i13);
                                    sb4.append(",");
                                    sb4.append(i14);
                                    sb4.append("] $");
                                    sb4.append(id);
                                    sb4.append(" size:");
                                    i7 = i7;
                                    sb4.append(i7);
                                    sb = sb3;
                                    sb.append(sb4.toString());
                                } else {
                                    lruCache2 = lruCache;
                                    accessibilityWindowInfo2 = accessibilityWindowInfo6;
                                }
                                String str = (String) lruCache2.get(Integer.valueOf(accessibilityWindowInfo2.getId()));
                                if (str == null) {
                                    str = "";
                                }
                                try {
                                    if (xk1.g(str, (String) this.v.a())) {
                                        if (i7 >= i10) {
                                            accessibilitySceneMode = this;
                                            i8 = i7;
                                            it2 = it3;
                                            z3 = z6;
                                            i5 = i9;
                                            accessibilityWindowInfo5 = accessibilityWindowInfo7;
                                            z5 = z2;
                                            i7 = i2;
                                            accessibilityWindowInfo4 = accessibilityWindowInfo2;
                                        } else {
                                            i3 = i10;
                                            sb2 = sb;
                                            i4 = i2;
                                            accessibilitySceneMode = this;
                                            sb = sb2;
                                            i7 = i4;
                                            it2 = it3;
                                            z3 = z6;
                                            i5 = i9;
                                            accessibilityWindowInfo5 = accessibilityWindowInfo7;
                                            accessibilityWindowInfo4 = accessibilityWindowInfo8;
                                            z5 = z2;
                                            i8 = i3;
                                        }
                                    } else if (i7 < i2 || !(i7 > i2 || accessibilityWindowInfo2.isActive() || accessibilityWindowInfo2.isFocused())) {
                                        i3 = i10;
                                        sb2 = sb;
                                        i4 = i2;
                                        accessibilitySceneMode = this;
                                        sb = sb2;
                                        i7 = i4;
                                        it2 = it3;
                                        z3 = z6;
                                        i5 = i9;
                                        accessibilityWindowInfo5 = accessibilityWindowInfo7;
                                        accessibilityWindowInfo4 = accessibilityWindowInfo8;
                                        z5 = z2;
                                        i8 = i3;
                                    } else {
                                        accessibilitySceneMode = this;
                                        i8 = i10;
                                        it2 = it3;
                                        z3 = z6;
                                        i5 = i9;
                                        accessibilityWindowInfo4 = accessibilityWindowInfo8;
                                        z5 = z2;
                                        accessibilityWindowInfo5 = accessibilityWindowInfo2;
                                    }
                                } catch (Exception unused2) {
                                    return;
                                }
                            } else {
                                z2 = z5;
                                AccessibilityWindowInfo accessibilityWindowInfo9 = accessibilityWindowInfo6;
                                int i15 = i8;
                                int i16 = i7;
                                boolean z8 = accessibilityWindowInfo9.isActive() || accessibilityWindowInfo9.isFocused();
                                if (sb != null) {
                                    Rect rect2 = new Rect();
                                    accessibilityWindowInfo9.getBoundsInScreen(rect2);
                                    try {
                                        charSequence2 = (String) lruCache.get(Integer.valueOf(accessibilityWindowInfo9.getId()));
                                    } catch (Exception unused3) {
                                    }
                                    if (charSequence2 == null) {
                                        AccessibilityNodeInfo root2 = accessibilityWindowInfo9.getRoot();
                                        if (root2 != null) {
                                            charSequence2 = root2.getPackageName();
                                        }
                                        charSequence2 = null;
                                    }
                                    i3 = i15;
                                    i2 = i16;
                                    int i17 = (rect2.bottom - rect2.top) * (rect2.right - rect2.left);
                                    int layer2 = accessibilityWindowInfo9.getLayer();
                                    int type2 = accessibilityWindowInfo9.getType();
                                    StringBuilder sb5 = sb;
                                    int i18 = rect2.left;
                                    int i19 = rect2.top;
                                    int i20 = rect2.right;
                                    int i21 = rect2.bottom;
                                    int id2 = accessibilityWindowInfo9.getId();
                                    accessibilityWindowInfo9 = accessibilityWindowInfo9;
                                    sb2 = sb5;
                                    sb2.append("\n层级: " + layer2 + " " + ((Object) charSequence2) + " Focused：" + z8 + "\n类型: " + type2 + " Rect[" + i18 + "," + i19 + "," + i20 + "," + i21 + "] $" + id2 + " size:" + i17);
                                } else {
                                    i3 = i15;
                                    sb2 = sb;
                                    i2 = i16;
                                }
                                if (!z2 || z8) {
                                    Rect rect3 = new Rect();
                                    AccessibilityWindowInfo accessibilityWindowInfo10 = accessibilityWindowInfo9;
                                    accessibilityWindowInfo10.getBoundsInScreen(rect3);
                                    int i22 = (rect3.bottom - rect3.top) * (rect3.right - rect3.left);
                                    i4 = i2;
                                    if (i22 < i4) {
                                        if (z8 && !z2) {
                                        }
                                        accessibilitySceneMode = this;
                                        sb = sb2;
                                        i7 = i4;
                                        it2 = it3;
                                        z3 = z6;
                                        i5 = i9;
                                        accessibilityWindowInfo5 = accessibilityWindowInfo7;
                                        accessibilityWindowInfo4 = accessibilityWindowInfo8;
                                        z5 = z2;
                                        i8 = i3;
                                    }
                                    sb = sb2;
                                    z5 = z8;
                                    accessibilityWindowInfo5 = accessibilityWindowInfo10;
                                    it2 = it3;
                                    z3 = z6;
                                    i5 = i9;
                                    accessibilityWindowInfo4 = accessibilityWindowInfo8;
                                    i8 = i3;
                                    z4 = false;
                                    i7 = i22;
                                    accessibilitySceneMode = this;
                                } else {
                                    i4 = i2;
                                    accessibilitySceneMode = this;
                                    sb = sb2;
                                    i7 = i4;
                                    it2 = it3;
                                    z3 = z6;
                                    i5 = i9;
                                    accessibilityWindowInfo5 = accessibilityWindowInfo7;
                                    accessibilityWindowInfo4 = accessibilityWindowInfo8;
                                    z5 = z2;
                                    i8 = i3;
                                }
                            }
                            z4 = false;
                        } catch (Exception unused4) {
                            return;
                        }
                        return;
                    }
                    AccessibilityWindowInfo accessibilityWindowInfo11 = accessibilityWindowInfo4;
                    AccessibilityWindowInfo accessibilityWindowInfo12 = accessibilityWindowInfo5;
                    int i23 = i5;
                    StringBuilder sb6 = sb;
                    int i24 = i7;
                    int i25 = i8;
                    if (sb6 != null) {
                        sb6.append("\n\n");
                        if (accessibilityWindowInfo11 != null) {
                            xl1.Y1(sb6, "结果：$", Integer.valueOf(accessibilityWindowInfo11.getId()), " launcher\n");
                        }
                        if (accessibilityWindowInfo12 != null) {
                            xl1.Y1(sb6, "结果：$", Integer.valueOf(accessibilityWindowInfo12.getId()), " window\n");
                        }
                    }
                    try {
                        if (accessibilityWindowInfo12 != null && (accessibilityWindowInfo11 == null || i24 >= (i25 * 7) / 10)) {
                            i = i24;
                            accessibilityWindowInfo = accessibilityWindowInfo12;
                            if (accessibilityWindowInfo != null || i < i23) {
                                if (sb6 != null) {
                                    ym1 ym1Var = jt0.c;
                                    sb6.append("\n现在: " + jt0.b());
                                }
                                w31Var = this.i;
                                if (w31Var == null) {
                                    w31Var.e(String.valueOf(sb6));
                                    return;
                                }
                                return;
                            }
                            Integer valueOf2 = accessibilityEvent != null ? Integer.valueOf(accessibilityEvent.getWindowId()) : null;
                            int id3 = accessibilityWindowInfo.getId();
                            if (sb6 == null) {
                                if (valueOf2 != null && valueOf2.intValue() == id3 && accessibilityEvent.getPackageName() != null) {
                                    lruCache.put(valueOf2, accessibilityEvent.getPackageName().toString());
                                    c(accessibilityEvent.getPackageName().toString());
                                    return;
                                }
                                long currentTimeMillis2 = System.currentTimeMillis();
                                C = currentTimeMillis2;
                                h(accessibilityWindowInfo, currentTimeMillis2);
                                if (accessibilityEvent != null) {
                                    e(this);
                                    return;
                                }
                                return;
                            }
                            if (valueOf2 != null && valueOf2.intValue() == id3) {
                                packageName = accessibilityEvent.getPackageName();
                                if (packageName == null) {
                                    packageName = accessibilityWindowInfo.getRoot().getPackageName();
                                }
                                if (packageName != null) {
                                    lruCache.put(Integer.valueOf(id3), packageName.toString());
                                    ym1 ym1Var2 = jt0.c;
                                    sb6.append("\n此前: " + jt0.b());
                                    c(packageName.toString());
                                    if (accessibilityEvent != null) {
                                        e(this);
                                    }
                                }
                                ym1 ym1Var3 = jt0.c;
                                sb6.append("\n现在: " + jt0.b());
                                w31Var2 = this.i;
                                if (w31Var2 == null) {
                                    String sb7 = sb6.toString();
                                    xk1.z(sb7, "logs.toString()");
                                    w31Var2.e(sb7);
                                    return;
                                }
                                return;
                            }
                            CharSequence charSequence3 = accessibilityWindowInfo.getRoot().getPackageName();
                            packageName = charSequence3;
                            if (packageName != null) {
                            }
                            ym1 ym1Var32 = jt0.c;
                            sb6.append("\n现在: " + jt0.b());
                            w31Var2 = this.i;
                            if (w31Var2 == null) {
                            }
                        }
                        if (accessibilityWindowInfo != null) {
                        }
                        if (sb6 != null) {
                        }
                        w31Var = this.i;
                        if (w31Var == null) {
                        }
                    } catch (Exception unused5) {
                        return;
                    }
                    accessibilityWindowInfo = accessibilityWindowInfo11;
                    i = i25;
                }
            } catch (Exception unused6) {
                return;
            }
        }
        z = true;
        if (z) {
        }
        if (accessibilitySceneMode.i != null) {
        }
        if (sb != null) {
        }
        it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
            }
        }
        if (obj != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d1, code lost:
    
        if (a.am1.z2(r5, "com.tencent.mobileqq:mini") != false) goto L52;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(String str) {
        String str2;
        String str3;
        int i2 = am1.i2(str, ':', false, 6);
        if (i2 > -1) {
            str2 = str.substring(0, i2);
            xk1.z(str2, "this as java.lang.String…ing(startIndex, endIndex)");
        } else {
            str2 = str;
        }
        if (xk1.g(a41.c.y(), "standby")) {
            fq fqVar = Scene.e;
            if (fqVar == null) {
                xk1.C1("appSwitchHandler");
                throw null;
            }
            if ((fqVar.x.contains(str2) || fqVar.w.contains(str2) || xk1.g(fqVar.v.getString(str2, ""), a41.o)) && (str3 = (String) this.v.a()) != null) {
                str2 = str3;
            }
        }
        if ((this.d || this.c) && this.e.contains(str2)) {
            return;
        }
        if (ww.v2(this.t, this.p)) {
            String str4 = (String) this.s.get(this.p);
            ym1 ym1Var = jt0.c;
            if (str4 == null) {
                str4 = this.p;
            }
            jt0.j = str2;
            jt0.k = str4;
        } else if (xk1.g(str2, "com.tencent.mm") || xk1.g(str2, "com.tencent.tim") || xk1.g(str2, "com.tencent.mobileqq")) {
            ym1 ym1Var2 = jt0.c;
            String str5 = am1.z2(str, "com.tencent.mm:appbrand") ? "com.tencent.mm:appbrand" : "com.tencent.mobileqq:mini";
            str = str5;
            jt0.j = str;
            jt0.k = null;
        } else {
            fq fqVar2 = Scene.e;
            String str6 = Scene.j;
            if (str6 == null) {
                xk1.C1("self");
                throw null;
            }
            if (xk1.g(str2, str6)) {
                return;
            }
            ym1 ym1Var3 = jt0.c;
            jt0.j = str2;
            jt0.k = null;
        }
        ArrayList arrayList = ge0.f180a;
        ge0.a(ne0.l, null);
    }

    public final boolean d() {
        w31 w31Var;
        fq fqVar = Scene.e;
        boolean t = nv1.t("scene_logview", false);
        if (t && this.i == null) {
            this.i = new w31(this);
            return true;
        }
        if (!t && (w31Var = this.i) != null) {
            if (w31Var.f671a) {
                ((WindowManager) w31Var.f).removeView((View) w31Var.c);
                w31Var.f671a = false;
            }
            this.i = null;
        }
        return false;
    }

    @Override // a.tu0
    public final boolean eventFilter(ne0 ne0Var) {
        return ne0Var == ne0.p || ne0Var == ne0.q || ne0Var == ne0.j || ne0Var == ne0.r;
    }

    public final void f() {
        synchronized (this) {
            try {
                Timer timer = this.w;
                if (timer != null) {
                    if (timer != null) {
                        timer.cancel();
                    }
                    Timer timer2 = this.w;
                    if (timer2 != null) {
                        timer2.purge();
                    }
                    this.w = null;
                    g(false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(boolean z) {
        int i;
        if (z) {
            fq fqVar = Scene.e;
            if (nv1.t("is_auto_install", false) || nv1.t("is_skip_ad", false) || nv1.t("is_auto_allow", false)) {
                i = this.m;
                if (this.k != i) {
                    return;
                }
                this.k = i;
                AccessibilityServiceInfo serviceInfo = getServiceInfo();
                if (serviceInfo == null) {
                    return;
                }
                serviceInfo.eventTypes = i;
                serviceInfo.feedbackType = 16;
                serviceInfo.notificationTimeout = 0L;
                serviceInfo.packageNames = null;
                serviceInfo.flags = 82;
                setServiceInfo(serviceInfo);
                return;
            }
        }
        i = this.l;
        if (this.k != i) {
        }
    }

    public final void h(AccessibilityWindowInfo accessibilityWindowInfo, long j) {
        int id = accessibilityWindowInfo.getId();
        String str = (String) this.u.get(Integer.valueOf(id));
        if (str != null) {
            if (!xk1.g((String) this.v.a(), str) || (accessibilityWindowInfo.isFocused() && accessibilityWindowInfo.isActive())) {
                c(str);
                return;
            }
            return;
        }
        c00 c00Var = za0.b;
        t0 t0Var = new t0(accessibilityWindowInfo, j, this, id, null);
        int i = 2 & 1;
        c00 c00Var2 = sd0.c;
        if (i != 0) {
            c00Var = c00Var2;
        }
        int i2 = (2 & 2) != 0 ? 1 : 0;
        c00 O = q30.O(c00Var2, c00Var, true);
        j40 j40Var = za0.f763a;
        if (O != j40Var && O.g(mz.c) == null) {
            O = O.c(j40Var);
        }
        f zx0Var = i2 == 2 ? new zx0(O, t0Var) : new sl1(O, true);
        zx0Var.S(i2, zx0Var, t0Var);
    }

    @Override // a.tu0
    public final boolean isAsync() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:173:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0591  */
    /* JADX WARN: Removed duplicated region for block: B:226:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:269:0x04c1 A[Catch: Exception -> 0x03e7, TryCatch #5 {Exception -> 0x03e7, blocks: (B:228:0x036c, B:230:0x0372, B:232:0x0379, B:235:0x03ac, B:238:0x03ec, B:240:0x0422, B:242:0x042a, B:244:0x0432, B:247:0x043b, B:250:0x0477, B:251:0x0458, B:253:0x0462, B:255:0x046a, B:259:0x0487, B:261:0x0496, B:265:0x04b2, B:267:0x04b8, B:269:0x04c1, B:270:0x04dd, B:272:0x04ea, B:274:0x04ef, B:278:0x052c, B:280:0x0532, B:281:0x04fb, B:283:0x0501, B:289:0x03c5), top: B:227:0x036c }] */
    /* JADX WARN: Removed duplicated region for block: B:270:0x04dd A[Catch: Exception -> 0x03e7, TryCatch #5 {Exception -> 0x03e7, blocks: (B:228:0x036c, B:230:0x0372, B:232:0x0379, B:235:0x03ac, B:238:0x03ec, B:240:0x0422, B:242:0x042a, B:244:0x0432, B:247:0x043b, B:250:0x0477, B:251:0x0458, B:253:0x0462, B:255:0x046a, B:259:0x0487, B:261:0x0496, B:265:0x04b2, B:267:0x04b8, B:269:0x04c1, B:270:0x04dd, B:272:0x04ea, B:274:0x04ef, B:278:0x052c, B:280:0x0532, B:281:0x04fb, B:283:0x0501, B:289:0x03c5), top: B:227:0x036c }] */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0532 A[Catch: Exception -> 0x03e7, TRY_LEAVE, TryCatch #5 {Exception -> 0x03e7, blocks: (B:228:0x036c, B:230:0x0372, B:232:0x0379, B:235:0x03ac, B:238:0x03ec, B:240:0x0422, B:242:0x042a, B:244:0x0432, B:247:0x043b, B:250:0x0477, B:251:0x0458, B:253:0x0462, B:255:0x046a, B:259:0x0487, B:261:0x0496, B:265:0x04b2, B:267:0x04b8, B:269:0x04c1, B:270:0x04dd, B:272:0x04ea, B:274:0x04ef, B:278:0x052c, B:280:0x0532, B:281:0x04fb, B:283:0x0501, B:289:0x03c5), top: B:227:0x036c }] */
    @Override // android.accessibilityservice.AccessibilityService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        Object obj;
        Object obj2;
        String str;
        CharSequence className;
        String obj3;
        ar arVar;
        AccessibilityNodeInfo source;
        long j;
        String str2;
        String str3;
        boolean z;
        long j2;
        AccessibilityService accessibilityService;
        String str4;
        List<AccessibilityNodeInfo> findAccessibilityNodeInfosByViewId;
        int size;
        int i;
        SQLiteDatabase readableDatabase;
        Cursor rawQuery;
        Object obj4;
        Object obj5;
        Object obj6;
        AccessibilitySceneMode accessibilitySceneMode = this;
        xk1.A(accessibilityEvent, "event");
        if (accessibilityEvent.getEventType() == 4194304 || accessibilityEvent.getEventType() == 32) {
            if (xk1.g(accessibilityEvent.getPackageName(), "com.android.systemui") && accessibilityEvent.getEventTime() - B > 50000) {
                B = accessibilityEvent.getEventTime();
                zl zlVar = zl.c;
                zl.f(true);
            }
            accessibilitySceneMode.g(true);
        }
        CharSequence packageName = accessibilityEvent.getPackageName();
        if (packageName != null) {
            if (xk1.g(packageName, "com.omarea.gesture") || xk1.g(packageName, "com.omarea.filter")) {
                return;
            }
            if (am1.d2(packageName, "packageinstaller")) {
                if (xk1.g(accessibilityEvent.getClassName(), "com.android.packageinstaller.permission.ui.GrantPermissionsActivity")) {
                    return;
                }
                f30 f30Var = f30.f142a;
                if (xk1.g(f30.u(), "root") || xk1.g(f30.u(), "adb")) {
                    try {
                        new yq().B(accessibilitySceneMode, accessibilityEvent);
                    } catch (Exception unused) {
                    }
                }
            } else {
                if (!xk1.g(packageName, "com.android.settings")) {
                    if (xk1.g(packageName, "com.lbe.security.miui") || xk1.g(packageName, "com.miui.securitycenter")) {
                        try {
                            yq.A(this, accessibilityEvent);
                        } catch (Exception unused2) {
                        }
                        try {
                            try {
                                new wq().x(this, accessibilityEvent);
                                return;
                            } catch (Exception unused3) {
                                return;
                            }
                        } catch (Exception unused4) {
                            return;
                        }
                    }
                    if (xk1.g(packageName, "com.android.permissioncontroller")) {
                        try {
                            new wq().x(accessibilitySceneMode, accessibilityEvent);
                            return;
                        } catch (Exception unused5) {
                            return;
                        }
                    }
                    fq fqVar = Scene.e;
                    if (nv1.t("is_skip_ad", false) && System.currentTimeMillis() - accessibilitySceneMode.n < 3000) {
                        if (accessibilitySceneMode.q == null) {
                            accessibilitySceneMode.q = new ar(accessibilitySceneMode);
                        }
                        CharSequence packageName2 = accessibilityEvent.getPackageName();
                        if (packageName2 != null && !ww.v2(accessibilitySceneMode.j, packageName2) && accessibilityEvent.getClassName() != "android.widget.EditText" && (arVar = accessibilitySceneMode.q) != null) {
                            boolean t = nv1.t("is_skip_ad_precise2", false);
                            int i2 = accessibilitySceneMode.f;
                            int i3 = accessibilitySceneMode.g;
                            arVar.c = i2;
                            arVar.d = i3;
                            CharSequence packageName3 = accessibilityEvent.getPackageName();
                            String obj7 = packageName3 != null ? packageName3.toString() : null;
                            if (obj7 != null && !arVar.g.contains(obj7) && !arVar.e.contains(obj7) && (source = accessibilityEvent.getSource()) != null) {
                                long eventTime = accessibilityEvent.getEventTime();
                                String str5 = obj7;
                                long j3 = arVar.j;
                                if (j3 == eventTime || eventTime <= j3) {
                                    obj = "com.android.systemui";
                                } else {
                                    if (accessibilityEvent.getEventType() == 32) {
                                        CharSequence className2 = accessibilityEvent.getClassName();
                                        ar.n = className2 != null ? className2.toString() : null;
                                    }
                                    AccessibilityNodeInfo accessibilityNodeInfo = ar.k;
                                    ga1 ga1Var = arVar.f;
                                    AccessibilityService accessibilityService2 = arVar.f27a;
                                    String str6 = ")";
                                    if (t) {
                                        String str7 = ar.n;
                                        obj = "com.android.systemui";
                                        g3 g3Var = arVar.b;
                                        g3Var.getClass();
                                        try {
                                            readableDatabase = g3Var.getReadableDatabase();
                                            rawQuery = readableDatabase.rawQuery("select viewId from auto_skip_ids where activity = ?", new String[]{str7});
                                        } catch (Exception unused6) {
                                        }
                                        try {
                                            if (rawQuery.moveToNext()) {
                                                str4 = rawQuery.getString(0);
                                                rawQuery.close();
                                                readableDatabase.close();
                                                if (str4 != null && (findAccessibilityNodeInfosByViewId = source.findAccessibilityNodeInfosByViewId(str4)) != null) {
                                                    size = findAccessibilityNodeInfosByViewId.size();
                                                    for (i = 0; i < size; i++) {
                                                        AccessibilityNodeInfo accessibilityNodeInfo2 = findAccessibilityNodeInfosByViewId.get(i);
                                                        if (!xk1.g(ar.k, accessibilityNodeInfo2)) {
                                                            ar.k = accessibilityNodeInfo2;
                                                            ar.l = accessibilityNodeInfo2 != null ? accessibilityNodeInfo2.getText() : null;
                                                            CharSequence packageName4 = source.getPackageName();
                                                            ar.m = packageName4 != null ? packageName4.toString() : null;
                                                            xk1.z(accessibilityNodeInfo2, "node");
                                                            ga1Var.getClass();
                                                            if (!ga1.c(accessibilityNodeInfo2)) {
                                                                ga1.u(accessibilityNodeInfo2, accessibilityService2);
                                                            }
                                                            fq fqVar2 = Scene.e;
                                                            nv1.Y("Scene自动点了(" + str4 + ")", 0);
                                                        }
                                                    }
                                                }
                                            } else {
                                                rawQuery.close();
                                                readableDatabase.close();
                                                str4 = null;
                                                if (str4 != null) {
                                                    size = findAccessibilityNodeInfosByViewId.size();
                                                    while (i < size) {
                                                    }
                                                }
                                            }
                                        } finally {
                                            rawQuery.close();
                                            readableDatabase.close();
                                        }
                                    } else {
                                        obj = "com.android.systemui";
                                    }
                                    try {
                                        List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText = source.findAccessibilityNodeInfosByText("跳过");
                                        if (findAccessibilityNodeInfosByText != null) {
                                            int size2 = findAccessibilityNodeInfosByText.size();
                                            int i4 = 0;
                                            while (i4 < size2) {
                                                AccessibilityNodeInfo accessibilityNodeInfo3 = findAccessibilityNodeInfosByText.get(i4);
                                                xk1.z(accessibilityNodeInfo3, "get(i)");
                                                AccessibilityNodeInfo accessibilityNodeInfo4 = accessibilityNodeInfo3;
                                                String obj8 = accessibilityNodeInfo4.getClassName().toString();
                                                List<AccessibilityNodeInfo> list = findAccessibilityNodeInfosByText;
                                                Locale locale = Locale.getDefault();
                                                xk1.z(locale, "getDefault()");
                                                String lowerCase = obj8.toLowerCase(locale);
                                                xk1.z(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                                                int i5 = size2;
                                                AccessibilityService accessibilityService3 = accessibilityService2;
                                                if (xk1.g(lowerCase, "android.widget.textview")) {
                                                    j = eventTime;
                                                } else {
                                                    Locale locale2 = Locale.getDefault();
                                                    xk1.z(locale2, "getDefault()");
                                                    String lowerCase2 = lowerCase.toLowerCase(locale2);
                                                    xk1.z(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                                                    j = eventTime;
                                                    if (!am1.d2(lowerCase2, "button")) {
                                                        Log.d("@Scene", "SkipAD -> " + lowerCase + "；" + ((Object) accessibilityNodeInfo4.getText()));
                                                        str2 = str6;
                                                        str3 = str5;
                                                        i4++;
                                                        str5 = str3;
                                                        findAccessibilityNodeInfosByText = list;
                                                        size2 = i5;
                                                        accessibilityService2 = accessibilityService3;
                                                        eventTime = j;
                                                        str6 = str2;
                                                    }
                                                }
                                                CharSequence text = accessibilityNodeInfo4.getText();
                                                xk1.z(text, "node.text");
                                                CharSequence D2 = am1.D2(text);
                                                Pattern compile = Pattern.compile("[\nsS秒]", 8);
                                                xk1.z(compile, "compile(pattern, ensureUnicodeCase(option.value))");
                                                str2 = str6;
                                                xk1.A(D2, "input");
                                                String replaceAll = compile.matcher(D2).replaceAll("");
                                                xk1.z(replaceAll, "nativePattern.matcher(in…).replaceAll(replacement)");
                                                if (!xk1.g(replaceAll, "跳过") && !xk1.g(replaceAll, "跳过广告") && !arVar.h.c(replaceAll) && !arVar.i.c(replaceAll)) {
                                                    Log.d("@Scene", "SkipAD -> " + lowerCase + "；" + ((Object) accessibilityNodeInfo4.getText()));
                                                    str3 = str5;
                                                    i4++;
                                                    str5 = str3;
                                                    findAccessibilityNodeInfosByText = list;
                                                    size2 = i5;
                                                    accessibilityService2 = accessibilityService3;
                                                    eventTime = j;
                                                    str6 = str2;
                                                }
                                                str3 = str5;
                                                if (xk1.g(ar.m, str3) && xk1.g(ar.k, accessibilityNodeInfo4) && xk1.g(ar.l, accessibilityNodeInfo4.getText())) {
                                                    i4++;
                                                    str5 = str3;
                                                    findAccessibilityNodeInfosByText = list;
                                                    size2 = i5;
                                                    accessibilityService2 = accessibilityService3;
                                                    eventTime = j;
                                                    str6 = str2;
                                                }
                                                accessibilityNodeInfo4.getViewIdResourceName();
                                                Rect rect = new Rect();
                                                accessibilityNodeInfo4.getBoundsInScreen(rect);
                                                String str8 = ar.n;
                                                if (str8 != null) {
                                                    Locale locale3 = Locale.getDefault();
                                                    xk1.z(locale3, "getDefault()");
                                                    String lowerCase3 = str8.toLowerCase(locale3);
                                                    xk1.z(lowerCase3, "this as java.lang.String).toLowerCase(locale)");
                                                    if (am1.d2(lowerCase3, "splash")) {
                                                        z = true;
                                                        if (!z || arVar.a(rect)) {
                                                            ga1Var.getClass();
                                                            if (ga1.c(accessibilityNodeInfo4)) {
                                                                Rect rect2 = new Rect();
                                                                AccessibilityNodeInfo parent = accessibilityNodeInfo4.getParent();
                                                                if (parent != null) {
                                                                    parent.getBoundsInScreen(rect2);
                                                                    if (!z && !arVar.a(rect2)) {
                                                                        accessibilityService = accessibilityService3;
                                                                        j2 = j;
                                                                        if (ga1.u(accessibilityNodeInfo4, accessibilityService)) {
                                                                            ar.m = str3;
                                                                            ar.k = accessibilityNodeInfo4;
                                                                            ar.l = accessibilityNodeInfo4.getText();
                                                                            arVar.j = j2;
                                                                            fq fqVar3 = Scene.e;
                                                                            nv1.Y("Scene尝试触摸了(" + replaceAll + str2, 0);
                                                                        }
                                                                    }
                                                                    if (ga1.c(parent)) {
                                                                        ar.m = str3;
                                                                        ar.k = accessibilityNodeInfo4;
                                                                        ar.l = accessibilityNodeInfo4.getText();
                                                                        arVar.j = j;
                                                                        fq fqVar4 = Scene.e;
                                                                        nv1.Y("Scene自动点了(" + replaceAll + str2, 0);
                                                                    }
                                                                }
                                                                j2 = j;
                                                                accessibilityService = accessibilityService3;
                                                                if (ga1.u(accessibilityNodeInfo4, accessibilityService)) {
                                                                }
                                                            } else {
                                                                fq fqVar5 = Scene.e;
                                                                nv1.Y("Scene自动点了(" + replaceAll + str2, 0);
                                                            }
                                                        }
                                                    }
                                                }
                                                z = false;
                                                if (!z) {
                                                }
                                                ga1Var.getClass();
                                                if (ga1.c(accessibilityNodeInfo4)) {
                                                }
                                            }
                                        }
                                    } catch (Exception e) {
                                        Log.e("@Scene", "SkipAD Error -> " + e.getMessage());
                                    }
                                }
                                accessibilitySceneMode = this;
                                if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 1) {
                                    return;
                                }
                                long eventTime2 = accessibilityEvent.getEventTime();
                                CharSequence packageName5 = accessibilityEvent.getPackageName();
                                if (packageName5 != null) {
                                    str = packageName5.toString();
                                    obj2 = obj;
                                } else {
                                    obj2 = obj;
                                    str = null;
                                }
                                if (!xk1.g(str, obj2) && !xk1.g(str, "com.oplus.pscanvas")) {
                                    fq fqVar6 = Scene.e;
                                    String str9 = Scene.j;
                                    if (str9 == null) {
                                        xk1.C1("self");
                                        throw null;
                                    }
                                    if (!xk1.g(str, str9) && (className = accessibilityEvent.getClassName()) != null && (obj3 = className.toString()) != null && !am1.z2(obj3, "android.widget")) {
                                        accessibilitySceneMode.p = obj3;
                                    }
                                }
                                long j4 = accessibilitySceneMode.o;
                                if (j4 == eventTime2 || eventTime2 <= j4) {
                                    return;
                                }
                                accessibilitySceneMode.o = eventTime2;
                                accessibilitySceneMode.n = System.currentTimeMillis();
                                b(accessibilityEvent);
                                return;
                            }
                        }
                    }
                    obj = "com.android.systemui";
                    accessibilitySceneMode = this;
                    if (accessibilityEvent.getEventType() == 2048) {
                        return;
                    } else {
                        return;
                    }
                }
                CharSequence className3 = accessibilityEvent.getClassName();
                ym1 ym1Var = jt0.c;
                String b = jt0.b();
                String y = a41.c.y();
                if (xk1.g(b, "com.android.packageinstaller")) {
                    b = y;
                }
                if (b.length() > 0 && !xk1.g(b, "android") && !xk1.g(b, getPackageName())) {
                    fq fqVar7 = Scene.e;
                    if (nv1.t("quickly_grant", false)) {
                        f30 f30Var2 = f30.f142a;
                        if (!xk1.g(f30.u(), "basic")) {
                            if (xk1.g(className3, "com.android.settings.Settings$ManageAppExternalSourcesActivity") || xk1.g(className3, "com.android.settings.Settings$ManageExternalSourcesActivity")) {
                                Context applicationContext = getApplicationContext();
                                xk1.z(applicationContext, "this.applicationContext");
                                Iterator it = new ql(applicationContext, 11).w(b).iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        obj4 = null;
                                        break;
                                    }
                                    obj4 = it.next();
                                    String str10 = ((i81) obj4).b;
                                    if (str10 == null) {
                                        xk1.C1("fullName");
                                        throw null;
                                    }
                                    if (xk1.g(str10, "android.permission.REQUEST_INSTALL_PACKAGES")) {
                                        break;
                                    }
                                }
                                i81 i81Var = (i81) obj4;
                                if (i81Var != null) {
                                    int i6 = i81Var.c;
                                    if (i6 == 0) {
                                        xk1.C1("mode");
                                        throw null;
                                    }
                                    if (i6 != 2) {
                                        new xj0(accessibilitySceneMode).b(b, "android.permission.REQUEST_INSTALL_PACKAGES");
                                    }
                                }
                            } else if (xk1.g(className3, "com.android.settings.Settings$AppDrawOverlaySettingsActivity") || xk1.g(className3, "com.android.settings.Settings$OverlaySettingsActivity")) {
                                Context applicationContext2 = getApplicationContext();
                                xk1.z(applicationContext2, "this.applicationContext");
                                Iterator it2 = new ql(applicationContext2, 11).w(b).iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        obj5 = null;
                                        break;
                                    }
                                    obj5 = it2.next();
                                    String str11 = ((i81) obj5).b;
                                    if (str11 == null) {
                                        xk1.C1("fullName");
                                        throw null;
                                    }
                                    if (xk1.g(str11, "android.permission.SYSTEM_ALERT_WINDOW")) {
                                        break;
                                    }
                                }
                                i81 i81Var2 = (i81) obj5;
                                if (i81Var2 != null) {
                                    int i7 = i81Var2.c;
                                    if (i7 == 0) {
                                        xk1.C1("mode");
                                        throw null;
                                    }
                                    if (i7 != 2) {
                                        new xj0(accessibilitySceneMode).b(b, "android.permission.SYSTEM_ALERT_WINDOW");
                                    }
                                }
                            } else if (xk1.g(className3, "com.android.settings.Settings$AppManageExternalStorageActivity")) {
                                Context applicationContext3 = getApplicationContext();
                                xk1.z(applicationContext3, "this.applicationContext");
                                Iterator it3 = new ql(applicationContext3, 11).w(b).iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        obj6 = null;
                                        break;
                                    }
                                    obj6 = it3.next();
                                    String str12 = ((i81) obj6).b;
                                    if (str12 == null) {
                                        xk1.C1("fullName");
                                        throw null;
                                    }
                                    if (xk1.g(str12, "android.permission.MANAGE_EXTERNAL_STORAGE")) {
                                        break;
                                    }
                                }
                                i81 i81Var3 = (i81) obj6;
                                if (i81Var3 != null) {
                                    int i8 = i81Var3.c;
                                    if (i8 == 0) {
                                        xk1.C1("mode");
                                        throw null;
                                    }
                                    if (i8 != 2) {
                                        new xj0(accessibilitySceneMode).b(b, "android.permission.MANAGE_EXTERNAL_STORAGE");
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        obj = "com.android.systemui";
        if (accessibilityEvent.getEventType() == 2048) {
        }
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        xk1.A(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        int i = configuration.orientation;
        if (i == 1) {
            this.c = false;
        } else if (i == 2) {
            this.c = true;
        }
        a();
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        ArrayList arrayList = ge0.f180a;
        ge0.c(this);
        ge0.a(ne0.o, null);
    }

    @Override // android.accessibilityservice.AccessibilityService
    public final void onInterrupt() {
    }

    @Override // a.tu0
    public final void onReceive(ne0 ne0Var, HashMap hashMap) {
        if (ne0Var == ne0.p) {
            if (d()) {
                b(null);
                return;
            }
            return;
        }
        if (ne0Var == ne0.j) {
            fq fqVar = Scene.e;
            Scene.g.postDelayed(new lx(24, this), 2000L);
        } else {
            if (ne0Var == ne0.r) {
                b(null);
                return;
            }
            if (ne0Var == ne0.q) {
                g(false);
                fq fqVar2 = Scene.e;
                String string = getString(R.string.accessibility_updated);
                xk1.z(string, "getString(R.string.accessibility_updated)");
                nv1.Y(string, 0);
            }
        }
    }

    @Override // android.accessibilityservice.AccessibilityService
    public final void onServiceConnected() {
        super.onServiceConnected();
        fq fqVar = Scene.e;
        Scene.f = this;
        B = SystemClock.uptimeMillis();
        if (nv1.E().getBoolean("daemon_auto", false) && !nv1.t("is_auto_install", false) && !nv1.t("is_auto_allow", false) && !nv1.t("is_skip_ad", false)) {
            q30.K0(q30.b(za0.b), null, new q0(2, null), 3);
        }
        Configuration configuration = getResources().getConfiguration();
        xk1.z(configuration, "this.resources.configuration");
        int i = configuration.orientation;
        if (i == 1) {
            this.c = false;
        } else if (i == 2) {
            this.c = true;
        }
        a();
        this.A = true;
        g(false);
        a();
        d();
        boolean t = nv1.t("is_skip_ad", false);
        ft0 ft0Var = ft0.c;
        if (t && nv1.t("is_skip_ad_precise2", false)) {
            q30.K0(ft0Var, za0.b, new br(false, this, null), 2);
        }
        q30.K0(ft0Var, za0.b, new r0(this, null), 2);
    }

    @Override // a.tu0
    public final void onSubscribe() {
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        this.A = false;
        ArrayList arrayList = ge0.f180a;
        ge0.d(this);
        f();
        stopSelf();
        Scene.f = null;
        stopSelf();
        ym1 ym1Var = jt0.c;
        jt0.j = "";
        jt0.k = null;
        q30.K0(q30.b(za0.b), null, new s0(2, null), 3);
        return super.onUnbind(intent);
    }

    @Override // a.tu0
    public final void onUnsubscribe() {
    }
}
