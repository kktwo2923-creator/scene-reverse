package a;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.widget.Toast;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;

/* loaded from: classes.dex */
public final class e3 extends XC_MethodHook {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f125a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e3(int i, Object obj) {
        this.f125a = i;
        this.b = obj;
    }

    public final void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        ActivityManager activityManager;
        switch (this.f125a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                super.afterHookedMethod(methodHookParam);
                methodHookParam.setResult(Boolean.TRUE);
                break;
            case 1:
            default:
                super.afterHookedMethod(methodHookParam);
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                super.afterHookedMethod(methodHookParam);
                Activity activity = (Activity) methodHookParam.thisObject;
                if (activity != null && (activityManager = (ActivityManager) activity.getSystemService("activity")) != null) {
                    for (ActivityManager.AppTask appTask : activityManager.getAppTasks()) {
                        if (appTask.getTaskInfo().id == activity.getTaskId()) {
                            appTask.setExcludeFromRecents(true);
                        }
                    }
                    break;
                }
                break;
        }
    }

    public final void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        Object obj;
        switch (this.f125a) {
            case 1:
                Object[] objArr = methodHookParam.args;
                if (objArr.length > 0 && (obj = objArr[4]) != null) {
                    Intent intent = (Intent) obj;
                    String str = intent.getPackage();
                    ComponentName component = intent.getComponent();
                    if (str == null && component != null) {
                        str = component.getPackageName();
                    }
                    Context context = (Context) methodHookParam.args[0];
                    if (str != null && !str.equals(context.getPackageName())) {
                        of ofVar = (of) this.b;
                        ofVar.getClass();
                        try {
                            if (((PackageManager) ofVar.c) == null) {
                                ofVar.c = context.getApplicationContext().getPackageManager();
                            }
                            if (((Boolean) ((PackageManager) ofVar.c).getClass().getMethod("isPackageSuspended", String.class).invoke((PackageManager) ofVar.c, str)).booleanValue()) {
                                try {
                                    Uri parse = Uri.parse("content://com.omarea.vtools.SceneFreezeProvider");
                                    ContentResolver contentResolver = context.getContentResolver();
                                    ContentValues contentValues = new ContentValues();
                                    contentValues.put("packageName", str);
                                    if (contentResolver.insert(parse, contentValues) != null) {
                                        Toast.makeText(context, context.getString(R.string.freeze_thawed_by_scene) + str, 0).show();
                                        break;
                                    }
                                } catch (Exception e) {
                                    XposedBridge.log(e);
                                }
                                Toast.makeText(context, "Fail to unfreeze: ".concat(str), 0).show();
                                break;
                            }
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
                break;
            default:
                super.beforeHookedMethod(methodHookParam);
                break;
        }
    }
}
