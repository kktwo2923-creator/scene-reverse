package a;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageManager;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.Toast;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.AppInfo;
import com.omarea.model.ProcessInfo;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityAppActivities;
import com.omarea.vtools.activities.ActivityAppComponents;
import com.omarea.vtools.activities.ActivityAppContents;
import java.io.Serializable;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final /* synthetic */ class t3 implements AdapterView.OnItemClickListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ t3(KeyEvent.Callback callback, Object obj, Serializable serializable, int i) {
        this.c = i;
        this.e = callback;
        this.d = obj;
        this.f = serializable;
    }

    public /* synthetic */ t3(WeakReference weakReference, ActivityAppContents activityAppContents, String str) {
        this.c = 1;
        this.e = weakReference;
        this.f = activityAppContents;
        this.d = str;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(4:14|(2:16|(5:18|19|(1:21)|22|23))|25|26) */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00b0, code lost:
    
        if (r6.getPackageInfo(r4, 0) != null) goto L22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v5 */
    @Override // android.widget.AdapterView.OnItemClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        uk ukVar;
        ProcessInfo processInfo;
        ql qlVar;
        String str;
        ?? r7;
        int i2 = this.c;
        Object obj = this.f;
        Object obj2 = this.d;
        Object obj3 = this.e;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ActivityAppComponents activityAppComponents = (ActivityAppComponents) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                ex0[] ex0VarArr = ActivityAppComponents.f;
                xk1.A(activityAppComponents, "this$0");
                Adapter adapter = adapterView.getAdapter();
                xk1.y(adapter, "null cannot be cast to non-null type com.omarea.ui.contents.AdapterComponents");
                nj njVar = (nj) adapter;
                ComponentInfo item = njVar.getItem(i);
                f30 f30Var = f30.f142a;
                if (!xk1.g(f30.u(), "basic")) {
                    q30.K0(q30.b(za0.b), null, new v3(activityAppComponents, item, str2, str3, njVar, null), 3);
                    break;
                } else {
                    fq fqVar = Scene.e;
                    String string = activityAppComponents.getString(R.string.only_adb_or_root_mode);
                    xk1.z(string, "getString(R.string.only_adb_or_root_mode)");
                    nv1.Y(string, 0);
                    break;
                }
            case 1:
                WeakReference weakReference = (WeakReference) obj3;
                ActivityAppContents activityAppContents = (ActivityAppContents) obj;
                String str4 = (String) obj2;
                ex0[] ex0VarArr2 = ActivityAppContents.q;
                xk1.A(weakReference, "$adapterAppList");
                xk1.A(activityAppContents, "this$0");
                xk1.A(str4, "$type");
                uh uhVar = (uh) weakReference.get();
                if (uhVar != null) {
                    AppInfo item2 = uhVar.getItem(i);
                    Intent intent = new Intent(activityAppContents.getContext(), (Class<?>) (xk1.g(str4, "activity") ? ActivityAppActivities.class : ActivityAppComponents.class));
                    intent.putExtra("packageName", item2.getPackageName());
                    intent.putExtra("appName", item2.getAppName());
                    intent.putExtra("keyword", activityAppContents.p);
                    intent.putExtra("type", str4);
                    activityAppContents.startActivity(intent);
                    break;
                }
                break;
            default:
                ListView listView = (ListView) obj3;
                bk0 bk0Var = (bk0) obj2;
                ed1 ed1Var = (ed1) obj;
                uh0 uh0Var = bk0.g;
                xk1.A(listView, "$process_list");
                xk1.A(bk0Var, "this$0");
                xk1.A(ed1Var, "$lastClick");
                long currentTimeMillis = System.currentTimeMillis();
                ListAdapter adapter2 = listView.getAdapter();
                xk1.y(adapter2, "null cannot be cast to non-null type com.omarea.ui.procs.AdapterProcessMini");
                ukVar = (uk) adapter2;
                Object obj4 = ukVar.l.get(i);
                xk1.z(obj4, "list[position]");
                processInfo = (ProcessInfo) obj4;
                String str5 = processInfo.name;
                Context context = bk0Var.f50a;
                if (!str5.equals(context.getPackageName())) {
                    if (currentTimeMillis - bk0.j <= 1500) {
                        int i3 = processInfo.pid;
                        Integer num = (Integer) ed1Var.c;
                        if (num != null && i3 == num.intValue()) {
                            String str6 = processInfo.command;
                            xk1.z(str6, "processInfo.command");
                            boolean d2 = am1.d2(str6, "app_process");
                            qlVar = bk0Var.c;
                            if (d2) {
                                String str7 = processInfo.name;
                                xk1.z(str7, "processInfo.name");
                                if (bk0Var.e.c(str7)) {
                                    r7 = 0;
                                    qlVar.getClass();
                                    String str8 = processInfo.name;
                                    xk1.z(str8, "name");
                                    boolean d22 = am1.d2(str8, ":");
                                    String str9 = str8;
                                    if (d22) {
                                        String substring = str8.substring(r7, am1.j2(str8, ":", r7, r7, 6));
                                        xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                                        str9 = substring;
                                    }
                                    f30 f30Var2 = f30.f142a;
                                    f30.l(3000L, dl1.m(new Object[]{str9, str9, str9}, 3, "killall -9 %s;am force-stop %s;am kill %s", "format(format, *args)"));
                                    f30.l(3000L, "kill -9 " + processInfo.pid);
                                    ukVar.l.remove(i);
                                    ukVar.notifyDataSetChanged();
                                    break;
                                }
                            }
                            String str10 = processInfo.name;
                            xk1.z(str10, "processInfo.name");
                            String C2 = am1.C2(str10, ":");
                            PackageManager packageManager = bk0Var.f;
                            r7 = 0;
                            break;
                        }
                    }
                    bk0.j = System.currentTimeMillis();
                    ed1Var.c = Integer.valueOf(processInfo.pid);
                    Toast.makeText(context, context.getText(R.string.process_kill_tip), 0).show();
                    break;
                } else {
                    dl1.r(context, R.string.process_kill_scene, context, 0);
                    break;
                }
                break;
        }
        return;
        qlVar.getClass();
        String str11 = processInfo.command;
        xk1.z(str11, "processInfo.command");
        if (am1.d2(str11, "app_process")) {
            String str12 = processInfo.name;
            xk1.z(str12, "processInfo.name");
            if (((sd1) qlVar.f).c(str12)) {
                String str13 = processInfo.name;
                xk1.z(str13, "processInfo.name");
                if (am1.d2(str13, ":")) {
                    String str14 = processInfo.name;
                    xk1.z(str14, "processInfo.name");
                    String str15 = processInfo.name;
                    xk1.z(str15, "processInfo.name");
                    str = str14.substring(0, am1.j2(str15, ":", 0, false, 6));
                    xk1.z(str, "this as java.lang.String…ing(startIndex, endIndex)");
                } else {
                    str = processInfo.name;
                }
                f30 f30Var3 = f30.f142a;
                f30.l(3000L, dl1.m(new Object[]{str, str, str}, 3, "killall -9 %s;am force-stop %s;am kill %s", "format(format, *args)"));
                ukVar.l.remove(i);
                ukVar.notifyDataSetChanged();
            }
        }
        int i4 = processInfo.pid;
        f30 f30Var4 = f30.f142a;
        f30.l(3000L, "kill -9 " + i4);
        ukVar.l.remove(i);
        ukVar.notifyDataSetChanged();
    }
}
