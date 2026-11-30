package a;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.AppInfo;
import com.omarea.ui.SwitchOptionItemView;
import com.omarea.vtools.R;
import java.io.File;
import java.io.FileInputStream;
import java.util.LinkedHashMap;
import java.util.zip.ZipOutputStream;

/* loaded from: classes.dex */
public final /* synthetic */ class ja0 implements View.OnClickListener {
    public final /* synthetic */ int c = 1;
    public final /* synthetic */ u80 d;
    public final /* synthetic */ SwitchOptionItemView e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ ja0(u80 u80Var, pb1 pb1Var, SwitchOptionItemView switchOptionItemView, boolean z, oa0 oa0Var) {
        this.d = u80Var;
        this.g = pb1Var;
        this.e = switchOptionItemView;
        this.f = z;
        this.h = oa0Var;
    }

    public /* synthetic */ ja0(u80 u80Var, boolean z, pn pnVar, SwitchOptionItemView switchOptionItemView, SwitchOptionItemView switchOptionItemView2) {
        this.d = u80Var;
        this.f = z;
        this.g = pnVar;
        this.e = switchOptionItemView;
        this.h = switchOptionItemView2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0210, code lost:
    
        if (r1 != false) goto L38;
     */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        Object obj;
        boolean J1;
        int i = this.c;
        boolean z = this.f;
        SwitchOptionItemView switchOptionItemView = this.e;
        u80 u80Var = this.d;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                pn pnVar = (pn) obj3;
                SwitchOptionItemView switchOptionItemView2 = (SwitchOptionItemView) obj2;
                xk1.A(u80Var, "$dialog");
                xk1.A(pnVar, "this$0");
                u80Var.a();
                if (z) {
                    new ql((Activity) pnVar.f467a, (String) pnVar.b).N("enable", switchOptionItemView.i ? "1" : "0");
                }
                new ql((Activity) pnVar.f467a, (String) pnVar.c).N("enable", switchOptionItemView2.i ? "1" : "0");
                break;
            default:
                pb1 pb1Var = (pb1) obj3;
                oa0 oa0Var = (oa0) obj2;
                xk1.A(u80Var, "$dialog");
                xk1.A(pb1Var, "$radios");
                xk1.A(oa0Var, "this$0");
                u80Var.a();
                SwitchOptionItemView switchOptionItemView3 = (SwitchOptionItemView) pb1Var.b();
                if (switchOptionItemView3 == null || (obj = switchOptionItemView3.getTag()) == null) {
                    obj = "app";
                }
                String obj4 = obj.toString();
                boolean z2 = switchOptionItemView.i;
                AppInfo appInfo = oa0Var.e;
                if (!z2 || !z) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("busybox mount -o rw,remount / 2>/dev/null\nmount -o rw,remount /system 2>/dev/null\nbusybox mount -o rw,remount / 2>/dev/null\nmount -o rw,remount /system 2>/dev/null\nbusybox mount -o remount,rw /dev/block/bootdevice/by-name/system /system 2>/dev/null\nmount -o remount,rw /dev/block/bootdevice/by-name/system /system 2>/dev/null\nbusybox mount -o rw,remount /vendor 2>/dev/null\nmount -o rw,remount /vendor 2>/dev/null\n");
                    String parent = new File(appInfo.path.toString()).getParent();
                    if (xk1.g(parent, "/data/app")) {
                        String h = dl1.h("/system/app/", new File(appInfo.path.toString()).getName());
                        sb.append("busybox cp '" + ((Object) appInfo.path) + "' '" + h + "'\n");
                        StringBuilder sb2 = new StringBuilder("chmod 0755 '");
                        sb2.append(h);
                        sb2.append("'\n");
                        sb.append(sb2.toString());
                        sb.append("chown -R system:system '" + h + "'\n");
                        sb.append("busybox chown -R system:system '" + h + "'\n");
                        sb.append("if [[ ! -e '" + h + "' ]]\n then exit 1\n else rm -f '" + ((Object) appInfo.path) + "'\n fi\n\n");
                    } else {
                        String str = "/system/" + obj4 + "/" + new File(parent).getName();
                        sb.append(dl1.j("busybox cp -pdrf '", parent, "' '/system/", obj4, "/'\n"));
                        sb.append("chmod -R 0755 '" + str + "'\n");
                        sb.append("chown -R system:system '" + str + "'\n");
                        sb.append("busybox chown -R system:system '" + str + "'\n");
                        sb.append("if [[ ! -e '" + str + "' ]]\n then exit 1\n exit 1\n else exit 0\n fi\n\n");
                    }
                    sb.append("sync\nsleep 1\necho '[operation completed]'\n");
                    oa0Var.l(sb);
                    break;
                } else {
                    boolean z3 = (!xk1.L0() || xk1.C || xk1.D) ? false : true;
                    Activity activity = oa0Var.f127a;
                    if (!z3) {
                        String d = sg0.d(activity, "module.zip");
                        hm1 hm1Var = new hm1(7, activity, d);
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("id", appInfo.getPackageName());
                        linkedHashMap.put("name", appInfo.getAppName());
                        String str2 = appInfo.versionName;
                        if (str2 == null) {
                            str2 = "";
                        }
                        linkedHashMap.put("version", str2);
                        int i2 = appInfo.versionCode;
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(i2);
                        linkedHashMap.put("versionCode", sb3.toString());
                        linkedHashMap.put("author", "嘟嘟ski(SCENE)");
                        linkedHashMap.put("description", "用于将第三方应用转换成系统应用的模块，由Scene创建并添加");
                        String U0 = xk1.U0(linkedHashMap);
                        String j = dl1.j("/system/", obj4, "/", appInfo.getPackageName(), ".apk");
                        String obj5 = appInfo.path.toString();
                        xk1.A(j, "fileName");
                        xk1.A(obj5, "sourceFilePath");
                        File file = new File(obj5);
                        if (file.canRead()) {
                            hm1Var.g(j, new FileInputStream(file));
                        } else {
                            String d2 = sg0.d((Context) hm1Var.d, "zip_copy_temp");
                            xk1.A(d2, "dst");
                            f30 f30Var = f30.f142a;
                            xk1.g(f30.M("copy", obj5 + ":" + d2, null), "true");
                            File file2 = new File(d2);
                            FileInputStream fileInputStream = new FileInputStream(file2);
                            hm1Var.g(j, fileInputStream);
                            fileInputStream.close();
                            file2.delete();
                        }
                        hm1Var.h("module.prop", U0);
                        hm1Var.h("META-INF/com/google/android/update-script", "#MAGISK");
                        hm1Var.h("META-INF/com/google/android/update-binary", "#!/sbin/sh\n\n#################\n# Initialization\n#################\n\numask 022\n\n# echo before loading util_functions\nui_print() { echo \"$1\"; }\n\nrequire_new_magisk() {\n  ui_print \"*******************************\"\n  ui_print \" Please install Magisk v20.4+! \"\n  ui_print \"*******************************\"\n  exit 1\n}\n\n#########################\n# Load util_functions.sh\n#########################\n\nOUTFD=$2\nZIPFILE=$3\n\nmount /data 2>/dev/null\n\n[ -f /data/adb/magisk/util_functions.sh ] || require_new_magisk\n. /data/adb/magisk/util_functions.sh\n[ $MAGISK_VER_CODE -lt 20400 ] && require_new_magisk\n\ninstall_module\nexit 0\n");
                        ((ZipOutputStream) hm1Var.e).finish();
                        ((ZipOutputStream) hm1Var.e).close();
                        if (!xk1.y0((String) hm1Var.c)) {
                            String str3 = sg0.f545a + "/[Magisk]" + appInfo.getAppName() + appInfo.versionName + ".zip";
                            xk1.A(str3, "dst");
                            f30 f30Var2 = f30.f142a;
                            xk1.g(f30.M("copy", d + ":" + str3, null), "true");
                            new File(d).delete();
                            int i3 = w80.f674a;
                            String string = activity.getString(R.string.apps_op_magisk_fail);
                            xk1.z(string, "context.getString(R.string.apps_op_magisk_fail)");
                            nv1.G(activity, string, "", null);
                            break;
                        } else {
                            new File((String) hm1Var.c).delete();
                            int i4 = w80.f674a;
                            String string2 = activity.getString(R.string.apps_op_magisk_reboot);
                            xk1.z(string2, "context.getString(R.string.apps_op_magisk_reboot)");
                            nv1.G(activity, string2, "", null);
                            break;
                        }
                    } else {
                        String parent2 = new File(appInfo.path.toString()).getParent();
                        if (!xk1.g(parent2, "/data/app")) {
                            String str4 = "/system/" + obj4 + "/" + appInfo.getPackageName();
                            Activity activity2 = oa0Var.f127a;
                            xk1.z(parent2, "appDir");
                            J1 = xk1.J1(activity2, str4, parent2, appInfo.getPackageName(), appInfo.getAppName(), appInfo.versionName, appInfo.versionCode);
                            break;
                        } else {
                            J1 = xk1.J1(oa0Var.f127a, dl1.i("/system/", obj4, "/"), appInfo.path.toString(), appInfo.getPackageName(), appInfo.getAppName(), appInfo.versionName, appInfo.versionCode);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
