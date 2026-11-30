package a;

import android.animation.Animator;
import android.app.Activity;
import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.hardware.Camera;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.webkit.URLUtil;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.cardview.widget.CardView;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.omarea.Scene;
import com.omarea.krscript.model.PageNode;
import com.omarea.model.ProcessInfo;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityActionPage;
import com.omarea.vtools.activities.ActivityAddinOnline;
import com.omarea.vtools.activities.ActivityAppDetails;
import de.robv.android.xposed.XposedBridge;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Serializable;
import java.io.Writer;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class sn implements hu, z51 {
    public final /* synthetic */ int c;
    public Object d;
    public Object e;

    public sn(int i) {
        this.c = i;
        if (i == 16) {
            this.d = sn.class.getSimpleName();
            this.e = new ArrayList();
            return;
        }
        if (i == 21) {
            fq fqVar = Scene.e;
            this.d = nv1.u().getSharedPreferences("powercfg", 0);
            this.e = nv1.u().getResources();
            return;
        }
        int i2 = 17;
        if (i == 24) {
            this.d = new mz();
            this.e = new int[]{5, 10, 15, 30, 45, 60, 90, 120, 150, 250, 300, 450, 600, 900, 1200, 1800, 2400};
            return;
        }
        if (i != 26) {
            this.d = new Rect();
            this.e = new Rect();
            return;
        }
        bu buVar = new bu();
        char c = 65535;
        buVar.b = -1;
        buVar.c = false;
        String str = Build.MODEL;
        str.getClass();
        int hashCode = str.hashCode();
        if (hashCode != 2365109) {
            if (hashCode != 193560386) {
                if (hashCode == 654956528 && str.equals("Mi 10 Pro")) {
                    c = 2;
                }
            } else if (str.equals("MI CC9 Pro")) {
                c = 1;
            }
        } else if (str.equals("MI 9")) {
            c = 0;
        }
        if (c == 0) {
            buVar.f58a = new pv1[]{new pv1("❶", 0), new pv1("❷", 2)};
        } else if (c == 1) {
            buVar.f58a = new pv1[]{new pv1("❶", 0), new pv1("❷", 2), new pv1("❹", 5)};
        } else if (c != 2) {
            pv1 pv1Var = new pv1();
            pv1Var.f475a = 0;
            pv1Var.b = "1.0×";
            buVar.f58a = new pv1[]{pv1Var};
            XposedBridge.log("Scene: 摄像头数量 " + Camera.getNumberOfCameras());
            for (int i3 = 0; i3 < Camera.getNumberOfCameras(); i3++) {
                Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                Camera.getCameraInfo(i3, cameraInfo);
                if (cameraInfo.facing == 0) {
                    XposedBridge.log("Scene [Dump CameraInfo] cameraId: " + i3);
                }
            }
        } else {
            buVar.f58a = new pv1[]{new pv1("❶", 0)};
        }
        this.d = buVar;
        this.e = new uh0(i2);
    }

    public sn(int i, int i2) {
        this.c = 3;
        this.d = new int[]{i, i2};
        this.e = new float[]{0.0f, 1.0f};
    }

    public sn(int i, int i2, int i3) {
        this.c = 3;
        this.d = new int[]{i, i2, i3};
        this.e = new float[]{0.0f, 0.5f, 1.0f};
    }

    public /* synthetic */ sn(int i, Object obj) {
        this.c = i;
    }

    public sn(ge1 ge1Var, ql qlVar) {
        this.c = 22;
        this.d = ge1Var;
        this.e = qlVar;
    }

    public sn(nx0 nx0Var, nx0 nx0Var2) {
        this.c = 10;
        nx0Var.getClass();
        nx0Var2.getClass();
        if (0.0f > 0.0f) {
            throw new IllegalArgumentException();
        }
        this.d = nx0Var;
        this.e = nx0Var2;
    }

    public sn(oo0 oo0Var) {
        this.c = 7;
        this.d = new CopyOnWriteArrayList();
        this.e = oo0Var;
    }

    public sn(v50 v50Var, String str) {
        this.c = 14;
        this.d = v50Var;
        this.e = str;
    }

    public sn(xm0 xm0Var) {
        this.c = 27;
        xk1.A(xm0Var, "activity");
        this.d = xm0Var;
        this.e = new Handler(Looper.getMainLooper());
    }

    public sn(Context context, int i) {
        this.c = i;
        if (i == 19) {
            xk1.A(context, "context");
            this.d = context;
            this.e = context.getSharedPreferences("GeneralPermissions", 0);
        } else if (i != 20) {
            xk1.A(context, "context");
            this.d = context;
            this.e = new g3((Context) this.d, 2);
        } else {
            xk1.A(context, "context");
            this.d = context;
            this.e = new z2(2);
        }
    }

    public sn(Context context, Activity activity) {
        this.c = 17;
        xk1.A(context, "context");
        this.d = context;
        this.e = activity;
    }

    public sn(Bitmap bitmap, Bitmap bitmap2) {
        this.c = 23;
        this.d = bitmap;
        this.e = bitmap2;
    }

    public sn(Handler handler) {
        this.c = 15;
        this.d = handler;
    }

    public sn(EditText editText) {
        this.c = 0;
        this.d = editText;
        this.e = new cd0(editText);
    }

    public sn(TextView textView) {
        this.c = 1;
        textView.getClass();
        this.d = textView;
    }

    public sn(CardView cardView) {
        this.c = 2;
        this.e = cardView;
    }

    public sn(ViewPager viewPager) {
        this.c = 8;
        this.e = viewPager;
        this.d = new Rect();
    }

    public sn(ActivityAppDetails activityAppDetails, List list) {
        this.c = 25;
        this.d = activityAppDetails;
        this.e = list;
    }

    public /* synthetic */ sn(Object obj, int i, Object obj2) {
        this.c = i;
        this.d = obj;
        this.e = obj2;
    }

    public /* synthetic */ sn(Object obj, Animator animator) {
        this.c = 6;
        this.e = obj;
        this.d = animator;
    }

    public sn(ArrayList arrayList, ArrayList arrayList2) {
        this.c = 3;
        int size = arrayList.size();
        this.d = new int[size];
        this.e = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.d)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.e)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public static boolean H(hw0 hw0Var) {
        int size = hw0Var.f227a.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            String d = hw0Var.d(i);
            if (xk1.g(mz.B(), d) || xk1.g(mz.w(), d)) {
                z = true;
            }
        }
        return z;
    }

    public static double q(jw0 jw0Var, String str, double d) {
        if (jw0Var.f295a.containsKey(str)) {
            try {
                return Double.parseDouble(jw0Var.a(str).toString());
            } catch (Exception unused) {
            }
        }
        return d;
    }

    public final InputConnection A(InputConnection inputConnection, EditorInfo editorInfo) {
        cd0 cd0Var = (cd0) this.e;
        if (inputConnection != null) {
            return cd0Var.f75a.A(inputConnection, editorInfo);
        }
        cd0Var.getClass();
        return null;
    }

    public final void B(il0 il0Var) {
        int i = il0Var.b;
        if (i != 0) {
            ((Handler) this.e).post(new ox(this, (ux0) this.d, i, 3));
        } else {
            ux0 ux0Var = (ux0) this.d;
            ((Handler) this.e).post(new zt(this, ux0Var, il0Var.f247a, 0));
        }
    }

    public final void C(PageNode pageNode, String str) {
        Intent intent;
        xk1.A(pageNode, "pageNode");
        if (!q30.O) {
            new bk().b(((Activity) this.d).getApplicationContext());
        }
        try {
            if (pageNode.getOnlineHtmlPage().length() == 0) {
                intent = null;
            } else {
                intent = new Intent((Activity) this.d, (Class<?>) ActivityAddinOnline.class);
                intent.addFlags(268435456);
                intent.putExtra("url", pageNode.getOnlineHtmlPage());
            }
            if (pageNode.getPageConfigSh().length() != 0) {
                if (intent == null) {
                    intent = new Intent((Activity) this.d, (Class<?>) ActivityActionPage.class);
                }
                intent.addFlags(268435456);
            }
            if (pageNode.getPageConfigPath().length() != 0) {
                if (intent == null) {
                    intent = new Intent((Activity) this.d, (Class<?>) ActivityActionPage.class);
                }
                intent.addFlags(268435456);
            }
            if (intent != null) {
                intent.putExtra("page", pageNode);
                if (str != null) {
                    intent.putExtra("autoRunItemId", str);
                }
                ((Activity) this.d).startActivity(intent);
            }
        } catch (Exception e) {
            Toast.makeText((Activity) this.d, e.getMessage(), 0).show();
        }
    }

    public final ProcessInfo D(String str) {
        List w2 = am1.w2(str, new String[]{"|"}, 0, 6);
        try {
            ProcessInfo processInfo = new ProcessInfo();
            processInfo.cpu = Float.parseFloat((String) w2.get(0));
            processInfo.res = I((String) w2.get(1));
            processInfo.shr = I((String) w2.get(2));
            processInfo.swap = I((String) w2.get(3));
            String str2 = (String) w2.get(4);
            processInfo.name = str2;
            if (((ArrayList) this.e).contains(str2)) {
                return null;
            }
            processInfo.pid = Integer.parseInt((String) w2.get(5));
            processInfo.user = (String) w2.get(6);
            processInfo.state = (String) w2.get(7);
            processInfo.command = (String) w2.get(8);
            processInfo.cmdline = (String) w2.get(9);
            return processInfo;
        } catch (Exception unused) {
            return null;
        }
    }

    public final void E() {
        ((Bitmap) this.d).recycle();
        ((Bitmap) this.e).recycle();
    }

    public final void F(int i, int i2, int i3, int i4) {
        ((CardView) this.e).f.set(i, i2, i3, i4);
        Object obj = this.e;
        super/*android.view.View*/.setPadding(i + ((CardView) obj).e.left, i2 + ((CardView) obj).e.top, i3 + ((CardView) obj).e.right, i4 + ((CardView) obj).e.bottom);
    }

    public final void G(Integer num, m4 m4Var) {
        String str;
        if (num == null || (str = num.toString()) == null) {
            str = "";
        }
        List<md1> list = (List) this.e;
        ArrayList arrayList = new ArrayList(sq.Y1(list, 10));
        for (md1 md1Var : list) {
            mj1 mj1Var = new mj1();
            mj1Var.f378a = dl1.d(Math.round(md1Var.d), "Hz");
            mj1Var.c = String.valueOf(Math.round(md1Var.d));
            arrayList.add(mj1Var);
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        mj1 mj1Var2 = new mj1();
        mj1Var2.f378a = ((Context) this.d).getString(R.string._default);
        mj1Var2.c = "";
        arrayList2.add(0, mj1Var2);
        Context context = (Context) this.d;
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (xk1.g(((mj1) next).c, str)) {
                arrayList3.add(next);
            }
        }
        d90 d90Var = new d90(context, arrayList2, new ArrayList(arrayList3), false);
        String string = ((Context) this.d).getString(R.string.detail_refresh_rate);
        xk1.z(string, "context.getString(R.string.detail_refresh_rate)");
        d90Var.j = string;
        d90Var.e();
        d90Var.l = new c90(m4Var, 1);
        d90Var.c();
    }

    public final long I(String str) {
        double parseDouble;
        double d;
        double d2;
        if (str.length() == 0) {
            return 0L;
        }
        if (am1.d2(str, "K")) {
            String substring = str.substring(0, am1.j2(str, "K", 0, false, 6));
            xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            d2 = Double.parseDouble(substring);
        } else {
            if (am1.d2(str, "M")) {
                String substring2 = str.substring(0, am1.j2(str, "M", 0, false, 6));
                xk1.z(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                parseDouble = Double.parseDouble(substring2);
                d = 1024;
            } else {
                if (!am1.d2(str, "G")) {
                    return Long.parseLong(str) / 1024;
                }
                String substring3 = str.substring(0, am1.j2(str, "G", 0, false, 6));
                xk1.z(substring3, "this as java.lang.String…ing(startIndex, endIndex)");
                parseDouble = Double.parseDouble(substring3);
                d = 1048576;
            }
            d2 = parseDouble * d;
        }
        return (long) d2;
    }

    public final void J() {
        switch (this.c) {
            case 14:
                break;
            default:
                Process process = (Process) this.e;
                if (process != null) {
                    OutputStream outputStream = process.getOutputStream();
                    xk1.z(outputStream, "outputStream");
                    Writer outputStreamWriter = new OutputStreamWriter(outputStream, gv.f197a);
                    BufferedWriter bufferedWriter = outputStreamWriter instanceof BufferedWriter ? (BufferedWriter) outputStreamWriter : new BufferedWriter(outputStreamWriter, 8192);
                    bufferedWriter.write("exit\nexit\nexit\n");
                    bufferedWriter.write("\n\n");
                    bufferedWriter.flush();
                    new Thread(new tq(this, 2)).start();
                    break;
                }
                break;
        }
    }

    public final void a(boolean z) {
        tm0 tm0Var = ((oo0) this.e).s;
        if (tm0Var != null) {
            tm0Var.h().n.a(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        if (it.hasNext()) {
            dl1.t(it.next());
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    public final void b(boolean z) {
        oo0 oo0Var = (oo0) this.e;
        Context context = oo0Var.q.W;
        tm0 tm0Var = oo0Var.s;
        if (tm0Var != null) {
            tm0Var.h().n.b(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        if (it.hasNext()) {
            dl1.t(it.next());
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    public final void c(boolean z) {
        tm0 tm0Var = ((oo0) this.e).s;
        if (tm0Var != null) {
            tm0Var.h().n.c(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        if (it.hasNext()) {
            dl1.t(it.next());
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    @Override // a.hu
    public final void d() {
        ((Animator) this.d).end();
    }

    public final void e(boolean z) {
        tm0 tm0Var = ((oo0) this.e).s;
        if (tm0Var != null) {
            tm0Var.h().n.e(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        if (it.hasNext()) {
            dl1.t(it.next());
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    public final void f(boolean z) {
        tm0 tm0Var = ((oo0) this.e).s;
        if (tm0Var != null) {
            tm0Var.h().n.f(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        if (it.hasNext()) {
            dl1.t(it.next());
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    public final void g(boolean z) {
        tm0 tm0Var = ((oo0) this.e).s;
        if (tm0Var != null) {
            tm0Var.h().n.g(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        if (it.hasNext()) {
            dl1.t(it.next());
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    public final void h(boolean z) {
        oo0 oo0Var = (oo0) this.e;
        Context context = oo0Var.q.W;
        tm0 tm0Var = oo0Var.s;
        if (tm0Var != null) {
            tm0Var.h().n.h(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        if (it.hasNext()) {
            dl1.t(it.next());
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    public final void i(boolean z) {
        tm0 tm0Var = ((oo0) this.e).s;
        if (tm0Var != null) {
            tm0Var.h().n.i(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        if (it.hasNext()) {
            dl1.t(it.next());
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    public final void j(boolean z) {
        tm0 tm0Var = ((oo0) this.e).s;
        if (tm0Var != null) {
            tm0Var.h().n.j(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        if (it.hasNext()) {
            dl1.t(it.next());
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    public final void k(boolean z) {
        tm0 tm0Var = ((oo0) this.e).s;
        if (tm0Var != null) {
            tm0Var.h().n.k(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        if (it.hasNext()) {
            dl1.t(it.next());
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    public final void l(boolean z) {
        tm0 tm0Var = ((oo0) this.e).s;
        if (tm0Var != null) {
            tm0Var.h().n.l(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        if (it.hasNext()) {
            dl1.t(it.next());
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    public final void m(boolean z) {
        tm0 tm0Var = ((oo0) this.e).s;
        if (tm0Var != null) {
            tm0Var.h().n.m(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        if (it.hasNext()) {
            dl1.t(it.next());
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    public final void n(boolean z) {
        tm0 tm0Var = ((oo0) this.e).s;
        if (tm0Var != null) {
            tm0Var.h().n.n(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        if (it.hasNext()) {
            dl1.t(it.next());
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    public final void o(boolean z) {
        tm0 tm0Var = ((oo0) this.e).s;
        if (tm0Var != null) {
            tm0Var.h().n.o(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        if (it.hasNext()) {
            dl1.t(it.next());
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    public final void p(String str, String str2, String str3, boolean z) {
        xk1.A(str2, "contentDisposition");
        try {
            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
            request.allowScanningByMediaScanner();
            request.setNotificationVisibility(1);
            request.setAllowedOverMetered(true);
            request.setVisibleInDownloadsUi(true);
            request.setAllowedOverRoaming(true);
            if (str3.length() == 0) {
                str3 = URLUtil.guessFileName(str, str2, "application/zip");
            }
            request.setDescription(str3);
            request.setTitle(str3);
            Object obj = this.d;
            Toast.makeText((Context) obj, ((Context) obj).getString(R.string.kr_download_create_success), 0).show();
            v01 v01Var = v01.f630a;
            Context applicationContext = ((Context) this.d).getApplicationContext();
            xk1.z(applicationContext, "context.applicationContext");
            if (v01.f630a == null) {
                v01.f630a = new v01();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.DOWNLOAD_COMPLETE");
                applicationContext.registerReceiver(v01.f630a, intentFilter);
            }
            Object systemService = ((Context) this.d).getSystemService("download");
            xk1.y(systemService, "null cannot be cast to non-null type android.app.DownloadManager");
            DownloadManager downloadManager = (DownloadManager) systemService;
            if (!z) {
                request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, str3);
                downloadManager.enqueue(request);
                return;
            }
            long enqueue = downloadManager.enqueue(request);
            SharedPreferences.Editor edit = ((Context) this.d).getSharedPreferences("MagiskReCompress", 0).edit();
            StringBuilder sb = new StringBuilder();
            sb.append(enqueue);
            edit.putString(sb.toString(), str3).apply();
        } catch (Exception e) {
            int i = w80.f674a;
            Context context = (Context) this.d;
            String string = context.getString(R.string.kr_download_create_fail);
            xk1.z(string, "context.getString(R.stri….kr_download_create_fail)");
            nv1.G(context, string, e.getMessage(), null);
        }
    }

    public final String r(File file, Context context) {
        String[] strArr;
        if (((List) this.e).size() > 0) {
            strArr = (String[]) ((List) this.e).toArray(new String[0]);
        } else {
            for (File file2 : context.getExternalFilesDirs("external")) {
                if (file2 != null && !file2.equals(context.getExternalFilesDir("external"))) {
                    int lastIndexOf = file2.getAbsolutePath().lastIndexOf("/Android/data");
                    if (lastIndexOf < 0) {
                        Log.w((String) this.d, "Unexpected external file dir: " + file2.getAbsolutePath());
                    } else {
                        String substring = file2.getAbsolutePath().substring(0, lastIndexOf);
                        try {
                            substring = new File(substring).getCanonicalPath();
                        } catch (IOException unused) {
                        }
                        ((List) this.e).add(substring);
                    }
                }
            }
            if (((List) this.e).isEmpty()) {
                ((List) this.e).add("/storage/sdcard1");
            }
            strArr = (String[]) ((List) this.e).toArray(new String[0]);
        }
        for (int i = 0; i < strArr.length; i++) {
            try {
                if (file.getCanonicalPath().startsWith(strArr[i])) {
                    return strArr[i];
                }
            } catch (IOException unused2) {
            }
        }
        return null;
    }

    public final KeyListener s(KeyListener keyListener) {
        return (keyListener instanceof NumberKeyListener) ^ true ? ((cd0) this.e).f75a.z(keyListener) : keyListener;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(int i, kz kzVar) {
        da1 da1Var;
        int i2;
        ProcessInfo processInfo;
        if (kzVar instanceof da1) {
            da1Var = (da1) kzVar;
            int i3 = da1Var.i;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                da1Var.i = i3 - Integer.MIN_VALUE;
                Object obj = da1Var.g;
                m00 m00Var = m00.c;
                i2 = da1Var.i;
                if (i2 != 0) {
                    xk1.B1(obj);
                    xw0 xw0Var = new xw0();
                    xw0Var.o(Integer.valueOf(i), "pid");
                    xw0Var.o(Boolean.TRUE, "mem");
                    String jw0Var = xw0Var.toString();
                    xk1.z(jw0Var, "pid: Int): ProcessInfo? …true\n        }.toString()");
                    f30 f30Var = f30.f142a;
                    String str = (String) ww.y2(am1.w2(f30.M("top", jw0Var, new Long(300L)), new String[]{"\n"}, 0, 6));
                    if (str == null) {
                        return null;
                    }
                    ProcessInfo D = D(str);
                    if (D == null) {
                        return D;
                    }
                    lx0 lx0Var = lx0.f363a;
                    String[] strArr = {dl1.f("/proc/", i, "/cpuset"), dl1.f("/proc/", i, "/cgroup"), dl1.f("/proc/", i, "/oom_adj"), dl1.f("/proc/", i, "/oom_score"), dl1.f("/proc/", i, "/oom_score_adj"), dl1.f("/proc/", i, "/status")};
                    da1Var.f = D;
                    da1Var.i = 1;
                    Serializable f = lx0Var.f(strArr, da1Var);
                    if (f == m00Var) {
                        return m00Var;
                    }
                    obj = f;
                    processInfo = D;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    processInfo = da1Var.f;
                    xk1.B1(obj);
                }
                String[] strArr2 = (String[]) obj;
                processInfo.cpuSet = strArr2[0];
                processInfo.cGroup = strArr2[1];
                processInfo.oomAdj = strArr2[2];
                processInfo.oomScore = strArr2[3];
                processInfo.oomScoreAdj = strArr2[4];
                String str2 = strArr2[5];
                for (String str3 : str2 == null ? am1.w2(str2, new String[]{"\n"}, 0, 6) : ud0.c) {
                    if (am1.z2(str3, "Cpus_allowed")) {
                        String substring = str3.substring(am1.j2(str3, ":", 0, false, 6) + 1);
                        xk1.z(substring, "this as java.lang.String).substring(startIndex)");
                        processInfo.cpusAllowed = am1.D2(substring).toString();
                    } else if (am1.z2(str3, "PPid")) {
                        String substring2 = str3.substring(am1.j2(str3, ":", 0, false, 6) + 1);
                        xk1.z(substring2, "this as java.lang.String).substring(startIndex)");
                        processInfo.ppid = Integer.parseInt(am1.D2(substring2).toString());
                    } else if (am1.z2(str3, "State")) {
                        String substring3 = str3.substring(am1.j2(str3, ":", 0, false, 6) + 1);
                        xk1.z(substring3, "this as java.lang.String).substring(startIndex)");
                        String obj2 = am1.D2(substring3).toString();
                        if (am1.d2(obj2, "(")) {
                            obj2 = am1.D2((String) am1.w2(obj2, new String[]{"("}, 0, 6).get(0)).toString();
                        }
                        processInfo.state = obj2;
                    } else if (am1.z2(str3, "VmSwap:")) {
                        String substring4 = str3.substring(am1.j2(str3, ":", 0, false, 6) + 1);
                        xk1.z(substring4, "this as java.lang.String).substring(startIndex)");
                        String obj3 = am1.D2(substring4).toString();
                        String substring5 = obj3.substring(0, am1.j2(obj3, " ", 0, false, 6));
                        xk1.z(substring5, "this as java.lang.String…ing(startIndex, endIndex)");
                        processInfo.swap = Long.parseLong(substring5);
                    }
                }
                return processInfo;
            }
        }
        da1Var = new da1(this, kzVar);
        Object obj4 = da1Var.g;
        m00 m00Var2 = m00.c;
        i2 = da1Var.i;
        if (i2 != 0) {
        }
        String[] strArr22 = (String[]) obj4;
        processInfo.cpuSet = strArr22[0];
        processInfo.cGroup = strArr22[1];
        processInfo.oomAdj = strArr22[2];
        processInfo.oomScore = strArr22[3];
        processInfo.oomScoreAdj = strArr22[4];
        String str22 = strArr22[5];
        while (r2.hasNext()) {
        }
        return processInfo;
    }

    public final String toString() {
        switch (this.c) {
            case 5:
                return "Bounds{lower=" + ((lv0) this.d) + " upper=" + ((lv0) this.e) + "}";
            case 28:
                StringBuilder sb = new StringBuilder("RomInfo{name=");
                sb.append((String) this.d);
                sb.append(", version=");
                return dl1.k(sb, (String) this.e, "}");
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0095, code lost:
    
        if (r11 != false) goto L37;
     */
    @Override // a.z51
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final lx1 u(View view, lx1 lx1Var) {
        boolean z;
        switch (this.c) {
            case 8:
                lx1 j = qt1.j(view, lx1Var);
                if (j.f364a.m()) {
                    return j;
                }
                Rect rect = (Rect) this.d;
                rect.left = j.b();
                rect.top = j.d();
                rect.right = j.c();
                rect.bottom = j.a();
                int childCount = ((ViewPager) this.e).getChildCount();
                for (int i = 0; i < childCount; i++) {
                    lx1 b = qt1.b(((ViewPager) this.e).getChildAt(i), j);
                    rect.left = Math.min(b.b(), rect.left);
                    rect.top = Math.min(b.d(), rect.top);
                    rect.right = Math.min(b.c(), rect.right);
                    rect.bottom = Math.min(b.a(), rect.bottom);
                }
                return j.f(rect.left, rect.top, rect.right, rect.bottom);
            default:
                dq1 dq1Var = (dq1) this.d;
                ac1 ac1Var = (ac1) this.e;
                int i2 = ac1Var.f20a;
                int i3 = ac1Var.c;
                int i4 = ac1Var.d;
                dq1Var.getClass();
                ix1 ix1Var = lx1Var.f364a;
                lv0 f = ix1Var.f(7);
                lv0 f2 = ix1Var.f(32);
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) dq1Var.d;
                bottomSheetBehavior.w = f.b;
                boolean G0 = q30.G0(view);
                int paddingBottom = view.getPaddingBottom();
                int paddingLeft = view.getPaddingLeft();
                int paddingRight = view.getPaddingRight();
                boolean z2 = bottomSheetBehavior.o;
                if (z2) {
                    int a2 = lx1Var.a();
                    bottomSheetBehavior.v = a2;
                    paddingBottom = a2 + i4;
                }
                boolean z3 = bottomSheetBehavior.p;
                int i5 = f.f361a;
                if (z3) {
                    paddingLeft = (G0 ? i3 : i2) + i5;
                }
                boolean z4 = bottomSheetBehavior.q;
                int i6 = i2;
                int i7 = f.c;
                if (z4) {
                    if (!G0) {
                        i6 = i3;
                    }
                    paddingRight = i6 + i7;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                boolean z5 = true;
                if (!bottomSheetBehavior.s || marginLayoutParams.leftMargin == i5) {
                    z = false;
                } else {
                    marginLayoutParams.leftMargin = i5;
                    z = true;
                }
                if (!bottomSheetBehavior.t || marginLayoutParams.rightMargin == i7) {
                    z5 = z;
                } else {
                    marginLayoutParams.rightMargin = i7;
                }
                if (bottomSheetBehavior.u) {
                    int i8 = marginLayoutParams.topMargin;
                    int i9 = f.b;
                    if (i8 != i9) {
                        marginLayoutParams.topMargin = i9;
                        view.setLayoutParams(marginLayoutParams);
                        view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
                        boolean z6 = dq1Var.c;
                        if (z6) {
                            bottomSheetBehavior.m = f2.d;
                        }
                        if (z2 || z6) {
                            bottomSheetBehavior.H();
                        }
                        return lx1Var;
                    }
                }
                break;
        }
    }

    public final String v(jw0 jw0Var, String str, String str2) {
        return jw0Var.f295a.containsKey(str) ? ((ge1) this.d).a(jw0Var.a(str).toString(), false) : str2;
    }

    public final Object w(kz kzVar) {
        URLConnection openConnection = new URL("https://magisk-modules-repo.github.io/submission/modules.json").openConnection();
        openConnection.connect();
        InputStream inputStream = openConnection.getInputStream();
        xk1.z(inputStream, "connection.getInputStream()");
        hw0 e = new jw0(new String(xk1.Y0(inputStream), gv.f197a)).e("modules");
        int size = e.f227a.size();
        g3 g3Var = (g3) this.e;
        g3Var.getClass();
        try {
            g3Var.getWritableDatabase().delete("modules", " 1 = 1", new String[0]);
        } catch (Exception unused) {
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < size; i++) {
            jw0 c = e.c(i);
            b41 b41Var = new b41();
            b41Var.setId(c.h("id"));
            b41Var.setLastUpdate(c.g("last_update"));
            b41Var.setPropUrl(c.h("prop_url"));
            b41Var.setZipUrl(c.h("zip_url"));
            b41Var.setNotesUrl(c.h("notes_url"));
            arrayList.add(b41Var);
        }
        Object L1 = q30.L1(za0.b, new x01(arrayList, this, null), kzVar);
        return L1 == m00.c ? L1 : ur1.f627a;
    }

    public final void x() {
        SharedPreferences.Editor edit = ((SharedPreferences) this.d).edit();
        String[] stringArray = ((Resources) this.e).getStringArray(R.array.config_powercfg_igoned);
        xk1.z(stringArray, "res.getStringArray(R.array.config_powercfg_igoned)");
        for (String str : stringArray) {
            ql qlVar = a41.c;
            edit.putString(str, a41.o);
        }
        String[] stringArray2 = ((Resources) this.e).getStringArray(R.array.config_powercfg_fast);
        xk1.z(stringArray2, "res.getStringArray(R.array.config_powercfg_fast)");
        for (String str2 : stringArray2) {
            ql qlVar2 = a41.c;
            edit.putString(str2, a41.k);
        }
        String[] stringArray3 = ((Resources) this.e).getStringArray(R.array.config_powercfg_performance);
        xk1.z(stringArray3, "res.getStringArray(R.arr…fig_powercfg_performance)");
        for (String str3 : stringArray3) {
            ql qlVar3 = a41.c;
            edit.putString(str3, a41.j);
        }
        String[] stringArray4 = ((Resources) this.e).getStringArray(R.array.config_powercfg_balance);
        xk1.z(stringArray4, "res.getStringArray(R.arr….config_powercfg_balance)");
        for (String str4 : stringArray4) {
            ql qlVar4 = a41.c;
            edit.putString(str4, a41.l);
        }
        String[] stringArray5 = ((Resources) this.e).getStringArray(R.array.config_powercfg_powersave);
        xk1.z(stringArray5, "res.getStringArray(R.arr…onfig_powercfg_powersave)");
        for (String str5 : stringArray5) {
            ql qlVar5 = a41.c;
            edit.putString(str5, a41.i);
        }
        edit.apply();
    }

    public final ArrayList y() {
        g3 g3Var = (g3) this.e;
        g3Var.getClass();
        ArrayList arrayList = new ArrayList();
        try {
            SQLiteDatabase readableDatabase = g3Var.getReadableDatabase();
            Cursor rawQuery = readableDatabase.rawQuery("select id, name, description, version_name, version_code, author, prop_url, zip_url, notes_url from modules", new String[0]);
            xk1.z(rawQuery, "sqLiteDatabase.rawQuery(…from modules\", arrayOf())");
            while (rawQuery.moveToNext()) {
                c41 c41Var = new c41();
                String string = rawQuery.getString(0);
                xk1.z(string, "cursor.getString(0)");
                c41Var.setId(string);
                c41Var.setName(rawQuery.getString(1));
                c41Var.setDescription(rawQuery.getString(2));
                c41Var.setVersionName(rawQuery.getString(3));
                c41Var.setVersionCode(rawQuery.getString(4));
                c41Var.setAuthor(rawQuery.getString(5));
                String string2 = rawQuery.getString(6);
                xk1.z(string2, "cursor.getString(6)");
                c41Var.setPropUrl(string2);
                String string3 = rawQuery.getString(7);
                xk1.z(string3, "cursor.getString(7)");
                c41Var.setZipUrl(string3);
                String string4 = rawQuery.getString(8);
                xk1.z(string4, "cursor.getString(8)");
                c41Var.setNotesUrl(string4);
                arrayList.add(c41Var);
            }
            rawQuery.close();
            readableDatabase.close();
        } catch (Exception unused) {
        }
        return arrayList;
    }

    public final void z(AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = ((EditText) this.d).getContext().obtainStyledAttributes(attributeSet, mb1.i, i, 0);
        try {
            boolean z = obtainStyledAttributes.hasValue(14) ? obtainStyledAttributes.getBoolean(14, true) : true;
            obtainStyledAttributes.recycle();
            ((cd0) this.e).f75a.w(z);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }
}
