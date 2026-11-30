package a;

import android.app.Activity;
import android.hardware.Camera;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.omarea.krscript.model.ShellHandlerBase;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;

/* loaded from: classes.dex */
public final class vv1 extends XC_MethodHook {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f663a;
    public final /* synthetic */ sn b;

    public /* synthetic */ vv1(sn snVar, int i) {
        this.f663a = i;
        this.b = snVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        RelativeLayout f;
        int i = this.f663a;
        sn snVar = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                super.beforeHookedMethod(methodHookParam);
                bu buVar = (bu) snVar.d;
                int i2 = buVar.b;
                pv1[] pv1VarArr = buVar.f58a;
                methodHookParam.args[0] = Integer.valueOf((i2 > -1 ? pv1VarArr[i2] : pv1VarArr[0]).f475a);
                XposedBridge.log("Scene: 微信启动相机 CameraId [" + methodHookParam.args[0] + "] Total: " + Camera.getNumberOfCameras());
                break;
            case 1:
                super.beforeHookedMethod(methodHookParam);
                if (methodHookParam.thisObject.getClass().getName().equals("com.tencent.mm.plugin.scanner.ui.BaseScanUI") && ((bu) snVar.d).f58a.length > 1) {
                    Activity activity = (Activity) methodHookParam.thisObject;
                    ((uh0) snVar.e).getClass();
                    XposedBridge.log("Scene WeChat BaseScanUI onResume -> getInjectContainer");
                    View decorView = activity.getWindow().getDecorView();
                    if (activity.getPackageManager().getPackageInfo(activity.getPackageName(), 0).versionCode < 1841) {
                        f = uh0.e(decorView, 0);
                        if (f == null) {
                            TextView textView = new TextView(f.getContext());
                            textView.setTextColor(-1);
                            textView.setPadding(100, 0, 100, 0);
                            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                            textView.setTextSize(40.0f);
                            layoutParams.addRule(13);
                            bu buVar2 = (bu) snVar.d;
                            int i3 = buVar2.b;
                            pv1[] pv1VarArr2 = buVar2.f58a;
                            textView.setText((i3 > -1 ? pv1VarArr2[i3] : pv1VarArr2[0]).b);
                            f.addView(textView, layoutParams);
                            textView.setOnClickListener(new h1(snVar, 3, activity));
                            break;
                        }
                    }
                    f = uh0.f(decorView, 0);
                    if (f == null) {
                    }
                }
                break;
            default:
                super.beforeHookedMethod(methodHookParam);
                if (methodHookParam.thisObject.getClass().getName().equals("com.tencent.mm.plugin.scanner.ui.BaseScanUI")) {
                    bu buVar3 = (bu) snVar.d;
                    if (!buVar3.c) {
                        buVar3.b = -1;
                        buVar3.c = true;
                        XposedBridge.log("Scene: 切换摄像头 -1");
                        break;
                    } else {
                        buVar3.c = false;
                        break;
                    }
                }
                break;
        }
    }
}
