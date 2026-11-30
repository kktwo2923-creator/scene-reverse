package a;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.os.UserManager;
import android.util.SparseArray;
import android.view.ActionMode;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* loaded from: classes.dex */
public final class hm1 implements p2, hu, mt0 {
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public hm1(int i) {
        if (i == 2) {
            this.c = new q81(10, 1);
            this.f = new sk1();
            this.e = new ArrayList();
            this.d = new HashSet();
            return;
        }
        if (i == 5) {
            this.c = new nq();
            this.d = new SparseArray();
            this.e = new r01();
            this.f = new nq();
            return;
        }
        int i2 = 6;
        if (i != 6) {
            this.c = new q81(256, 0);
            this.d = new q81(256, 0);
            this.e = new q81(256, 0);
            this.f = new el1[32];
            return;
        }
        this.e = new ArrayList();
        this.c = null;
        this.d = null;
        this.f = new j1(i2, this);
    }

    public hm1(int i, Context context, String str) {
        if (i == 9) {
            xk1.A(context, "context");
            xk1.A(str, "parentDir");
            this.d = context;
            this.c = str;
            this.e = "file:///android_asset/";
            this.f = "";
            return;
        }
        xk1.A(context, "context");
        xk1.A(str, "zipOutPath");
        this.d = context;
        this.c = str;
        this.f = new HashSet();
        File file = new File((String) this.c);
        if (file.exists()) {
            file.delete();
        }
        this.e = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream((String) this.c)));
    }

    public hm1(p5 p5Var, so1 so1Var) {
        xk1.A(p5Var, "context");
        xk1.A(so1Var, "themeMode");
        this.d = p5Var;
        this.c = so1Var;
    }

    public hm1(Activity activity, ta1 ta1Var, n90 n90Var) {
        xk1.A(activity, "context");
        xk1.A(ta1Var, "progressBarDialog");
        xk1.A(n90Var, "callback");
        this.d = activity;
        this.c = ta1Var;
        this.e = n90Var;
    }

    public hm1(Context context) {
        xk1.A(context, "context");
        this.d = context;
        Object systemService = context.getSystemService("keyguard");
        xk1.y(systemService, "null cannot be cast to non-null type android.app.KeyguardManager");
        this.c = (KeyguardManager) systemService;
        Object systemService2 = ((Context) this.d).getSystemService("window");
        xk1.y(systemService2, "null cannot be cast to non-null type android.view.WindowManager");
        this.e = (WindowManager) systemService2;
        int[] iArr = {1, 3, 4, 6};
        Integer[] numArr = new Integer[4];
        for (int i = 0; i < 4; i++) {
            numArr[i] = Integer.valueOf(iArr[i]);
        }
        this.f = numArr;
    }

    public hm1(Typeface typeface, t31 t31Var) {
        int i;
        int i2;
        this.f = typeface;
        this.c = t31Var;
        this.e = new v31(1024);
        t31 t31Var2 = (t31) this.c;
        int a2 = t31Var2.a(6);
        if (a2 != 0) {
            int i3 = a2 + t31Var2.f416a;
            i = t31Var2.b.getInt(t31Var2.b.getInt(i3) + i3);
        } else {
            i = 0;
        }
        this.d = new char[i * 2];
        t31 t31Var3 = (t31) this.c;
        int a3 = t31Var3.a(6);
        if (a3 != 0) {
            int i4 = a3 + t31Var3.f416a;
            i2 = t31Var3.b.getInt(t31Var3.b.getInt(i4) + i4);
        } else {
            i2 = 0;
        }
        for (int i5 = 0; i5 < i2; i5++) {
            id0 id0Var = new id0(this, i5);
            s31 c = id0Var.c();
            int a4 = c.a(4);
            Character.toChars(a4 != 0 ? c.b.getInt(a4 + c.f416a) : 0, (char[]) this.d, i5 * 2);
            q30.l("invalid metadata codepoint length", id0Var.b() > 0);
            ((v31) this.e).a(id0Var, 0, id0Var.b() - 1);
        }
    }

    public hm1(Drawable drawable, String str, String str2, String str3) {
        xk1.A(str, "label");
        this.c = drawable;
        this.d = str;
        this.e = str2;
        this.f = str3;
    }

    public /* synthetic */ hm1(Object obj, View view, View view2, Object obj2) {
        this.f = obj;
        this.c = view;
        this.d = view2;
        this.e = obj2;
    }

    @Override // a.p2
    public final boolean a(q2 q2Var, o21 o21Var) {
        return ((ActionMode.Callback) this.c).onPrepareActionMode(o(q2Var), q(o21Var));
    }

    @Override // a.p2
    public final void b(q2 q2Var) {
        ((ActionMode.Callback) this.c).onDestroyActionMode(o(q2Var));
    }

    @Override // a.mt0
    public final void c(kt0 kt0Var) {
        ((ViewGroup) this.c).getRootView().post(new i2(this, 13, kt0Var));
    }

    @Override // a.hu
    public final void d() {
        ((View) this.c).clearAnimation();
        ((ViewGroup) this.d).endViewTransition((View) this.c);
        ((n40) this.e).b();
    }

    @Override // a.p2
    public final boolean e(q2 q2Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.c).onActionItemClicked(o(q2Var), new c31((Context) this.d, (nm1) menuItem));
    }

    @Override // a.p2
    public final boolean f(q2 q2Var, o21 o21Var) {
        return ((ActionMode.Callback) this.c).onCreateActionMode(o(q2Var), q(o21Var));
    }

    public final void g(String str, FileInputStream fileInputStream) {
        if (am1.z2(str, "/")) {
            str = str.substring(1);
            xk1.z(str, "this as java.lang.String).substring(startIndex)");
        }
        ((ZipOutputStream) this.e).putNextEntry(new ZipEntry(str));
        try {
            xk1.M(fileInputStream, (ZipOutputStream) this.e);
            xk1.D(fileInputStream, null);
            ((ZipOutputStream) this.e).closeEntry();
        } finally {
        }
    }

    public final void h(String str, String str2) {
        if (am1.z2(str, "/")) {
            str = str.substring(1);
            xk1.z(str, "this as java.lang.String).substring(startIndex)");
        }
        ((ZipOutputStream) this.e).putNextEntry(new ZipEntry(str));
        ZipOutputStream zipOutputStream = (ZipOutputStream) this.e;
        byte[] bytes = str2.getBytes(gv.f197a);
        xk1.z(bytes, "this as java.lang.String).getBytes(charset)");
        zipOutputStream.write(bytes);
        ((ZipOutputStream) this.e).closeEntry();
    }

    public final void i(int[] iArr, ValueAnimator valueAnimator) {
        mz mzVar = new mz(iArr, valueAnimator);
        valueAnimator.addListener((Animator.AnimatorListener) this.f);
        ((ArrayList) this.e).add(mzVar);
    }

    public final void j(String str) {
        AlertDialog alertDialog;
        u80 u80Var = (u80) this.f;
        if (u80Var == null || (alertDialog = u80Var.f609a) == null) {
            return;
        }
        Window window = alertDialog.getWindow();
        xk1.x(window);
        Button button = (Button) window.getDecorView().findViewById(R.id.btn_confirm);
        Object tag = button.getTag();
        if ((tag != null ? tag.toString() : null) == str) {
            return;
        }
        button.setTag(str);
        Pattern compile = Pattern.compile("^[a-zA-Z0-9_.-]+@[a-zA-Z0-9-]+(\\.[a-zA-Z0-9-]+)*\\.[a-zA-Z0-9]{2,6}$");
        xk1.z(compile, "compile(pattern)");
        xk1.A(str, "input");
        if (compile.matcher(str).matches()) {
            q30.K0(q30.b(za0.b), null, new q90(alertDialog, str, button, null), 3);
        } else {
            button.setText(R.string.btn_confirm);
        }
    }

    public final void k(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) ((sk1) this.f).getOrDefault(obj, null);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                k(arrayList2.get(i), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    public final void l(View view, String str) {
        xk1.A(view, "view");
        xk1.A(str, "fileName");
        if (Build.VERSION.SDK_INT < 29 && gz.a((Context) this.d, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            fq fqVar = Scene.e;
            String string = ((Context) this.d).getString(R.string.kr_write_external_storage);
            xk1.z(string, "context.getString(R.stri…r_write_external_storage)");
            nv1.Y(string, 0);
            return;
        }
        Runnable runnable = (Runnable) this.f;
        if (runnable != null) {
            runnable.run();
        }
        bt.m = true;
        int i = w80.f674a;
        v80 K = nv1.K((Context) this.d, null);
        Drawable background = view.getBackground();
        view.setBackground(new ColorDrawable(((so1) this.c).f553a ? Color.rgb(30, 30, 30) : Color.rgb(240, 240, 240)));
        q30.K0(q30.b(za0.b), null, new te0(view, str, this, background, K, null), 3);
    }

    public final InputStream m(String str) {
        String u = u((String) this.c, str);
        try {
            try {
                String substring = u.substring(((String) this.e).length());
                xk1.z(substring, "this as java.lang.String).substring(startIndex)");
                InputStream open = ((Context) this.d).getAssets().open(substring);
                this.f = u;
                return open;
            } catch (Exception unused) {
                return null;
            }
        } catch (Exception unused2) {
            InputStream open2 = ((Context) this.d).getAssets().open(str);
            this.f = ((String) this.e) + str;
            return open2;
        }
    }

    public final FileInputStream n(String str) {
        if (((String) this.c).length() > 0) {
            String u = u((String) this.c, str);
            File file = new File(u);
            if (file.exists() && file.canRead()) {
                String absolutePath = file.getAbsolutePath();
                xk1.z(absolutePath, "absolutePath");
                this.f = absolutePath;
                return new FileInputStream(file);
            }
            FileInputStream w = w(u);
            if (w != null) {
                return w;
            }
        }
        String str2 = sg0.f545a;
        String absolutePath2 = new File(u(sg0.c((Context) this.d), str)).getAbsolutePath();
        File file2 = new File(absolutePath2);
        if (file2.exists() && file2.canRead()) {
            String absolutePath3 = file2.getAbsolutePath();
            xk1.z(absolutePath3, "absolutePath");
            this.f = absolutePath3;
            return new FileInputStream(file2);
        }
        xk1.z(absolutePath2, "privatePath");
        FileInputStream w2 = w(absolutePath2);
        if (w2 != null) {
            return w2;
        }
        return null;
    }

    public final im1 o(q2 q2Var) {
        int size = ((ArrayList) this.e).size();
        for (int i = 0; i < size; i++) {
            im1 im1Var = (im1) ((ArrayList) this.e).get(i);
            if (im1Var != null && im1Var.b == q2Var) {
                return im1Var;
            }
        }
        im1 im1Var2 = new im1((Context) this.d, q2Var);
        ((ArrayList) this.e).add(im1Var2);
        return im1Var2;
    }

    public final InputStream p(String str) {
        try {
            if (!am1.z2(str, "/")) {
                return (((String) this.c).length() <= 0 || !am1.z2((String) this.c, (String) this.e)) ? n(str) : m(str);
            }
            this.f = str;
            File file = new File(str);
            return (file.exists() && file.canRead()) ? new FileInputStream(file) : w(str);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final Menu q(o21 o21Var) {
        Menu menu = (Menu) ((sk1) this.f).getOrDefault(o21Var, null);
        if (menu != null) {
            return menu;
        }
        r31 r31Var = new r31((Context) this.d, o21Var);
        ((sk1) this.f).put(o21Var, r31Var);
        return r31Var;
    }

    public final boolean r() {
        if (!s() || ((KeyguardManager) this.c).isDeviceLocked()) {
            return true;
        }
        try {
            return ((KeyguardManager) this.c).isKeyguardLocked();
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean s() {
        Display defaultDisplay;
        Integer[] numArr = (Integer[]) this.f;
        Context context = (Context) this.d;
        if (!(context instanceof Activity) || Build.VERSION.SDK_INT <= 29) {
            defaultDisplay = ((WindowManager) this.e).getDefaultDisplay();
            xk1.z(defaultDisplay, "windowManager.defaultDisplay");
        } else {
            defaultDisplay = context.getDisplay();
            if (defaultDisplay == null) {
                defaultDisplay = ((WindowManager) this.e).getDefaultDisplay();
                xk1.z(defaultDisplay, "windowManager.defaultDisplay");
            }
        }
        return !sq.Z1(numArr, Integer.valueOf(defaultDisplay.getState()));
    }

    public final InputStream t(String str) {
        xk1.A(str, "filePath");
        try {
            if (!am1.z2(str, (String) this.e)) {
                return p(str);
            }
            this.f = str;
            AssetManager assets = ((Context) this.d).getAssets();
            String substring = str.substring(((String) this.e).length());
            xk1.z(substring, "this as java.lang.String).substring(startIndex)");
            return assets.open(substring);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0074, code lost:
    
        r10 = (java.lang.String) r17.e;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String u(String str, String str2) {
        String str3;
        String str4 = str;
        String str5 = str2;
        boolean z2 = am1.z2(str4, (String) this.e);
        if (z2) {
            str4 = str4.substring(((String) this.e).length());
            xk1.z(str4, "this as java.lang.String).substring(startIndex)");
        }
        ArrayList arrayList = new ArrayList(am1.w2(str4, new String[]{"/"}, 0, 6));
        str3 = "";
        if (!am1.z2(str5, "../") || arrayList.size() <= 0) {
            str3 = z2 ? (String) this.e : "";
            if (str4.length() != 0 && !am1.e2(str4, "/", false)) {
                str4 = str4.concat("/");
            }
            if (am1.z2(str5, "./")) {
                str5 = str5.substring(2);
                xk1.z(str5, "this as java.lang.String).substring(startIndex)");
            }
            return wk1.f(str3, str4, str5);
        }
        ArrayList arrayList2 = new ArrayList(am1.w2(str5, new String[]{"/"}, 0, 6));
        while (true) {
            String str6 = (String) ww.y2(arrayList2);
            if (str6 == null || !xk1.g(str6, "..") || arrayList.size() <= 0) {
                break;
            }
            arrayList.remove(arrayList.size() - 1);
            arrayList2.remove(0);
        }
        return u(wk1.e(str3, ww.B2(arrayList, "/", null, null, null, 62)), ww.B2(arrayList2, "/", null, null, null, 62));
    }

    public final void v() {
        u80 u80Var = (u80) this.f;
        if (u80Var != null) {
            u80Var.a();
        }
        this.f = null;
        View inflate = LayoutInflater.from((Context) this.d).inflate(R.layout.dialog_login, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.dialog_email);
        TextView textView2 = (TextView) inflate.findViewById(R.id.dialog_password);
        fq fqVar = Scene.e;
        textView.setText(nv1.E().getString("user_name", ""));
        final int i = 0;
        inflate.findViewById(R.id.reset_pwd).setOnClickListener(new View.OnClickListener(this) { // from class: a.m90
            public final /* synthetic */ hm1 d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = i;
                hm1 hm1Var = this.d;
                switch (i2) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(hm1Var, "this$0");
                        try {
                            ((Context) hm1Var.d).startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://vtools.omarea.com/#/email")));
                            break;
                        } catch (Exception unused) {
                            Toast.makeText((Context) hm1Var.d, R.string.home_browser_error, 0).show();
                            return;
                        }
                    default:
                        xk1.A(hm1Var, "this$0");
                        new n1((Context) hm1Var.d, 14).l();
                        break;
                }
            }
        });
        final int i2 = 1;
        inflate.findViewById(R.id.user_contact).setOnClickListener(new View.OnClickListener(this) { // from class: a.m90
            public final /* synthetic */ hm1 d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i22 = i2;
                hm1 hm1Var = this.d;
                switch (i22) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(hm1Var, "this$0");
                        try {
                            ((Context) hm1Var.d).startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://vtools.omarea.com/#/email")));
                            break;
                        } catch (Exception unused) {
                            Toast.makeText((Context) hm1Var.d, R.string.home_browser_error, 0).show();
                            return;
                        }
                    default:
                        xk1.A(hm1Var, "this$0");
                        new n1((Context) hm1Var.d, 14).l();
                        break;
                }
            }
        });
        int i3 = w80.f674a;
        Context context = (Context) this.d;
        String string = context.getString(R.string.btn_confirm);
        xk1.z(string, "context.getString(R.string.btn_confirm)");
        u80 k = nv1.k(context, inflate, new t80(string, (Runnable) new yc0(textView, textView2, this, 26), false));
        k.b(false);
        this.f = k;
        textView.setOnFocusChangeListener(new tl0(this, i2, textView));
        textView.setOnEditorActionListener(new y4(this, i2, textView));
        String obj = textView.getText().toString();
        if (obj.length() > 0) {
            j(obj);
        }
    }

    public final FileInputStream w(String str) {
        int i;
        if (!mz.p(str)) {
            return null;
        }
        String str2 = sg0.f545a;
        File file = new File(sg0.d((Context) this.d, "kr-script"));
        if (!file.exists()) {
            file.mkdirs();
        }
        String d = sg0.d((Context) this.d, "kr-script/outside_file.cache");
        try {
            i = (int) ((UserManager) ((Context) this.d).getSystemService("user")).getSerialNumberForUser(Process.myUserHandle());
        } catch (Exception unused) {
            i = 0;
        }
        StringBuilder sb = new StringBuilder("u");
        sb.append(i);
        sb.append("_a");
        sb.append((Process.myUid() % 100000) - 10000);
        String sb2 = sb.toString();
        String str3 = "cp -f \"" + str + "\" \"" + d + "\"\nchmod 777 \"" + d + "\"\nchown " + sb2 + ":" + sb2 + " \"" + d + "\"\n";
        xk1.A(str3, "shell");
        f30 f30Var = f30.f142a;
        f30.m(str3);
        File file2 = new File(d);
        if (file2.exists() && file2.canRead()) {
            return new FileInputStream(file2);
        }
        return null;
    }
}
