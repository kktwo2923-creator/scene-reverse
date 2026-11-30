package a;

import android.view.View;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.AppInfo;
import com.omarea.model.FpsWatchSession;
import com.omarea.ui.fw.FloatMonitorRender;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityFpsSessions;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final /* synthetic */ class bi implements View.OnClickListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ bi(int i, int i2, Object obj) {
        this.c = i2;
        this.e = obj;
        this.d = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String appName;
        int i = this.c;
        int i2 = this.d;
        Object obj = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ii iiVar = (ii) obj;
                xk1.A(iiVar, "this$0");
                ei eiVar = iiVar.m;
                if (eiVar != null) {
                    xk1.z(view, "it");
                    eiVar.a(view, i2);
                    break;
                }
                break;
            case 1:
                mi miVar = (mi) obj;
                xk1.A(miVar, "this$0");
                ha haVar = miVar.n;
                if (haVar != null) {
                    xk1.z(view, "it");
                    ex0[] ex0VarArr = ActivityFpsSessions.t;
                    ActivityFpsSessions activityFpsSessions = haVar.c;
                    wb1 adapter = activityFpsSessions.s().getAdapter();
                    xk1.y(adapter, "null cannot be cast to non-null type com.omarea.ui.apps.AdapterAppIconList");
                    mi miVar2 = (mi) adapter;
                    AppInfo p = miVar2.p(i2);
                    String packageName = p.getPackageName();
                    if (activityFpsSessions.r) {
                        if (xk1.g(p.getPackageName(), "android")) {
                            appName = activityFpsSessions.getString(R.string.fps_all_apps);
                            xk1.z(appName, "getString(R.string.fps_all_apps)");
                        } else {
                            appName = p.getAppName().length() > 0 ? p.getAppName() : p.getPackageName();
                        }
                        int i3 = w80.f674a;
                        String string = activityFpsSessions.getString(R.string.fps_delete);
                        xk1.z(string, "getString(R.string.fps_delete)");
                        String string2 = activityFpsSessions.getString(R.string.fps_delete_desc);
                        xk1.z(string2, "getString(R.string.fps_delete_desc)");
                        nv1.j(activityFpsSessions, string, dl1.m(new Object[]{appName}, 1, string2, "format(format, *args)"), new vp(activityFpsSessions, 26, p), new aa(activityFpsSessions, 0));
                        break;
                    } else {
                        xk1.A(packageName, "selected");
                        if (!xk1.g(packageName, miVar2.l)) {
                            String str = miVar2.l;
                            miVar2.l = packageName;
                            ArrayList arrayList = miVar2.g;
                            ArrayList arrayList2 = new ArrayList(sq.Y1(arrayList, 10));
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                arrayList2.add(((AppInfo) it.next()).getPackageName());
                            }
                            int indexOf = arrayList2.indexOf(str);
                            if (indexOf > -1) {
                                miVar2.g(indexOf);
                            }
                            ArrayList arrayList3 = new ArrayList(sq.Y1(arrayList, 10));
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                arrayList3.add(((AppInfo) it2.next()).getPackageName());
                            }
                            int indexOf2 = arrayList3.indexOf(packageName);
                            if (indexOf2 > -1) {
                                miVar2.g(indexOf2);
                            }
                        }
                        wb1 adapter2 = activityFpsSessions.t().getAdapter();
                        xk1.y(adapter2, "null cannot be cast to non-null type com.omarea.ui.fps.AdapterSessions");
                        gl glVar = (gl) adapter2;
                        int length = packageName.length();
                        ArrayList arrayList4 = glVar.g;
                        if (length == 0 || xk1.g(packageName, "android")) {
                            glVar.j = arrayList4;
                        } else {
                            ArrayList arrayList5 = new ArrayList();
                            for (Object obj2 : arrayList4) {
                                FpsWatchSession fpsWatchSession = (FpsWatchSession) obj2;
                                if (xk1.g(fpsWatchSession.packageName, packageName) || xk1.g(fpsWatchSession.appName, packageName)) {
                                    arrayList5.add(obj2);
                                }
                            }
                            glVar.j = new ArrayList(arrayList5);
                        }
                        glVar.f();
                        break;
                    }
                }
                break;
            default:
                FloatMonitorRender.b((FloatMonitorRender) obj, i2);
                break;
        }
    }
}
