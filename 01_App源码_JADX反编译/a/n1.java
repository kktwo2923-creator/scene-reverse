package a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.omarea.Scene;
import com.omarea.common.ui.InputView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* loaded from: classes.dex */
public final class n1 implements wc0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f396a;
    public final Context b;

    public n1(Context context, int i) {
        this.f396a = i;
        switch (i) {
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                xk1.A(context, "context");
                this.b = context;
                break;
            case 3:
            default:
                this.b = context.getApplicationContext();
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                xk1.A(context, "context");
                this.b = context;
                break;
            case 5:
                xk1.A(context, "context");
                this.b = context;
                break;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                xk1.A(context, "context");
                this.b = context;
                break;
            case 7:
                xk1.A(context, "context");
                this.b = context;
                break;
            case 8:
                xk1.A(context, "context");
                this.b = context;
                break;
            case 9:
                xk1.A(context, "ctx");
                this.b = context;
                break;
            case 10:
                xk1.A(context, "ctx");
                this.b = context;
                break;
            case 11:
                xk1.A(context, "context");
                this.b = context;
                break;
            case 12:
                xk1.A(context, "context");
                this.b = context;
                break;
            case 13:
                xk1.A(context, "context");
                this.b = context;
                break;
            case 14:
                xk1.A(context, "context");
                this.b = context;
                break;
            case 15:
                xk1.A(context, "context");
                this.b = context;
                break;
            case 16:
                xk1.A(context, "context");
                this.b = context;
                break;
            case 17:
                xk1.A(context, "context");
                this.b = context;
                break;
        }
    }

    public static final ww0 b(n1 n1Var) {
        n1Var.getClass();
        new rt();
        String[] split = lx0.d("/sys/devices/system/cpu/cpu0/cpufreq/scaling_available_governors").split("[ ]+");
        String B = mz.B();
        String[] strArr = (xk1.g(B, "mt6991") || xk1.g(B, "mt6993")) ? new String[]{"sugov_ext", "performance", "conservative"} : new String[]{"uag", "walt", "sugov_ext", "schedutil", "performance", "conservative"};
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            xk1.z(split, "availableGovernors");
            if (sq.Z1(split, str)) {
                arrayList.add(str);
            }
        }
        ArrayList Q2 = ww.Q2(arrayList);
        Q2.add(0, "auto");
        String[] strArr2 = (String[]) Q2.toArray(new String[0]);
        return new ww0(Arrays.copyOf(strArr2, strArr2.length));
    }

    public static boolean g(int i, int i2) {
        Integer Z1;
        Integer Z12;
        lx0 lx0Var = lx0.f363a;
        List w2 = am1.w2(lx0.c(), new String[]{"."}, 0, 6);
        String str = (String) ww.z2(w2, 0);
        if (str == null || (Z1 = yl1.Z1(str)) == null) {
            return false;
        }
        int intValue = Z1.intValue();
        String str2 = (String) ww.z2(w2, 1);
        return intValue > i || (intValue == i && ((str2 == null || (Z12 = yl1.Z1(str2)) == null) ? 0 : Z12.intValue()) >= i2);
    }

    public static String k(String str) {
        return dl1.i("'", am1.t2(str, "'", "'\\''"), "'");
    }

    public static String n(String str) {
        int m2 = am1.m2(str, '.');
        if (am1.z2(str, "split_") && m2 > 6) {
            String substring = str.substring(6, m2);
            xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            return substring;
        }
        if (xk1.g(str, "base.apk")) {
            return "master";
        }
        if (m2 <= 0) {
            return str;
        }
        String substring2 = str.substring(0, m2);
        xk1.z(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring2;
    }

    @Override // a.wc0
    public final void a(xk1 xk1Var) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new xx("EmojiCompatInitializer"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new yc0(this, xk1Var, threadPoolExecutor, 0));
    }

    public final ArrayList c() {
        try {
            String string = Settings.Secure.getString(this.b.getContentResolver(), "enabled_input_methods");
            if (string != null && string.length() != 0) {
                ArrayList arrayList = new ArrayList();
                List w2 = am1.w2(string, new String[]{":"}, 0, 6);
                ArrayList arrayList2 = new ArrayList(sq.Y1(w2, 10));
                Iterator it = w2.iterator();
                while (it.hasNext()) {
                    arrayList2.add((String) ww.w2(am1.w2((String) it.next(), new String[]{"/"}, 0, 6)));
                }
                ww.O2(arrayList2, arrayList);
                return arrayList;
            }
        } catch (Exception unused) {
        }
        ArrayList arrayList3 = new ArrayList();
        InputMethodManager inputMethodManager = (InputMethodManager) this.b.getSystemService("input_method");
        if (inputMethodManager != null) {
            List<InputMethodInfo> inputMethodList = inputMethodManager.getInputMethodList();
            xk1.z(inputMethodList, "im.inputMethodList");
            Iterator<InputMethodInfo> it2 = inputMethodList.iterator();
            while (it2.hasNext()) {
                arrayList3.add(it2.next().getPackageName());
            }
        }
        return arrayList3;
    }

    public final ww0 d() {
        boolean z;
        int i = 3;
        int i2 = 2;
        int i3 = 0;
        int i4 = 1;
        switch (this.f396a) {
            case 9:
                return new ww0(new xz(this, i2), new yz(this, g(6, 12), i4), new yz(this, g(4, 19), i));
            default:
                boolean Z1 = sq.Z1(new String[]{"waipio", "lahaina", "cliffs", "mt6893", "mt6895", "mt6897", "mt6899", "mt6983", "mt6985", "zuma", "kera", "kona", "msmnile"}, mz.w());
                f30 f30Var = f30.f142a;
                String s = f30.s(1000L, "fas-supported", "");
                String str = xk1.g(s != null ? s : "", "FASLite") ? "never" : "always";
                String str2 = Build.MANUFACTURER;
                if (str2 != null) {
                    String lowerCase = str2.toLowerCase(Locale.ROOT);
                    xk1.z(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                    if (xk1.g(lowerCase, "xiaomi") || xk1.g(lowerCase, "poco")) {
                        z = true;
                        new rt();
                        return new ww0(new bf0(this, str, i3), new bf0(this, str, i4), new ef0(this, str, rt.d().size(), z, Z1), new af0(this, 20), new af0(this, 23));
                    }
                }
                z = false;
                new rt();
                return new ww0(new bf0(this, str, i3), new bf0(this, str, i4), new ef0(this, str, rt.d().size(), z, Z1), new af0(this, 20), new af0(this, 23));
        }
    }

    public final wl e(String str) {
        int i;
        Object obj;
        xk1.A(str, "apks");
        ZipFile zipFile = new ZipFile(str);
        try {
            Enumeration<? extends ZipEntry> entries = zipFile.entries();
            xk1.z(entries, "zip.entries()");
            ArrayList<ZipEntry> list = Collections.list(entries);
            xk1.z(list, "list(this)");
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                ZipEntry zipEntry = (ZipEntry) obj;
                if (xk1.g(zipEntry.getName(), "toc.json")) {
                    break;
                }
                String name = zipEntry.getName();
                xk1.z(name, "it.name");
                if (am1.e2(name, "/toc.json", false)) {
                    break;
                }
            }
            ZipEntry zipEntry2 = (ZipEntry) obj;
            wl wlVar = new wl(6);
            if (zipEntry2 != null) {
                try {
                    InputStream inputStream = zipFile.getInputStream(zipEntry2);
                    xk1.z(inputStream, "zip.getInputStream(tocEntry)");
                    Reader inputStreamReader = new InputStreamReader(inputStream, gv.f197a);
                    BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                    try {
                        String f1 = xk1.f1(bufferedReader);
                        xk1.D(bufferedReader, null);
                        jw0 jw0Var = new jw0(f1);
                        wlVar.d = jw0Var.k("formatVersion", 1);
                        hw0 l = jw0Var.l("splits");
                        if (l != null) {
                            int size = l.f227a.size();
                            for (i = 0; i < size; i++) {
                                jw0 c = l.c(i);
                                String n = c.n("fileName");
                                if (n.length() != 0) {
                                    String n2 = c.n("id");
                                    if (n2.length() == 0) {
                                        String name2 = new File(n).getName();
                                        xk1.z(name2, "File(fileName).name");
                                        n2 = n(name2);
                                    }
                                    String n3 = c.n("targeting");
                                    if (n3.length() == 0) {
                                        n3 = o(n2);
                                    }
                                    ArrayList arrayList = (ArrayList) wlVar.e;
                                    im imVar = new im();
                                    imVar.f248a = n;
                                    imVar.b = n2;
                                    imVar.c = n3;
                                    arrayList.add(imVar);
                                }
                            }
                        }
                    } finally {
                    }
                } catch (Exception unused) {
                }
            }
            HashSet hashSet = new HashSet();
            Iterator it2 = ((ArrayList) wlVar.e).iterator();
            while (it2.hasNext()) {
                String str2 = ((im) it2.next()).f248a;
                if (str2 != null) {
                    hashSet.add(str2);
                    hashSet.add(new File(str2).getName());
                }
            }
            for (ZipEntry zipEntry3 : list) {
                if (!zipEntry3.isDirectory()) {
                    String name3 = zipEntry3.getName();
                    xk1.z(name3, "entry.name");
                    if (am1.e2(name3, ".apk", true)) {
                        String name4 = new File(zipEntry3.getName()).getName();
                        if (!hashSet.contains(zipEntry3.getName()) && !hashSet.contains(name4)) {
                            xk1.z(name4, "name");
                            String n4 = n(name4);
                            ArrayList arrayList2 = (ArrayList) wlVar.e;
                            im imVar2 = new im();
                            imVar2.f248a = zipEntry3.getName();
                            imVar2.b = n4;
                            imVar2.c = o(n4);
                            arrayList2.add(imVar2);
                            hashSet.add(zipEntry3.getName());
                            hashSet.add(name4);
                        }
                    }
                }
            }
            ArrayList arrayList3 = (ArrayList) wlVar.e;
            if (arrayList3.size() > 1) {
                uw.q2(arrayList3, new vz(7));
            }
            xk1.D(zipFile, null);
            return wlVar;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                xk1.D(zipFile, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Finally extract failed */
    public final ag0 f(String str, String[] strArr) {
        xk1.A(str, "apks");
        xk1.A(strArr, "splits");
        if (strArr.length == 0) {
            ag0 ag0Var = new ag0();
            ag0Var.d = "error";
            String string = this.b.getString(R.string.apks_no_split_selected);
            xk1.z(string, "context.getString(R.string.apks_no_split_selected)");
            ag0Var.f22a = string;
            return ag0Var;
        }
        File file = new File(System.getProperty("java.io.tmpdir"), "scene_apks_install");
        try {
            try {
                tg0.X1(file);
                file.mkdirs();
                HashSet hashSet = new HashSet(xk1.G0(strArr.length));
                sq.m2(hashSet, strArr);
                ArrayList arrayList = new ArrayList();
                ZipFile zipFile = new ZipFile(str);
                try {
                    Enumeration<? extends ZipEntry> entries = zipFile.entries();
                    xk1.z(entries, "zip.entries()");
                    while (entries.hasMoreElements()) {
                        ZipEntry nextElement = entries.nextElement();
                        if (!nextElement.isDirectory()) {
                            String name = nextElement.getName();
                            xk1.z(name, "entry.name");
                            if (am1.e2(name, ".apk", true)) {
                                String name2 = new File(nextElement.getName()).getName();
                                xk1.z(name2, "name");
                                String n = n(name2);
                                if (!hashSet.contains(nextElement.getName()) && !hashSet.contains(name2) && !hashSet.contains(n)) {
                                }
                                File file2 = new File(file, name2);
                                InputStream inputStream = zipFile.getInputStream(nextElement);
                                try {
                                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                    try {
                                        xk1.z(inputStream, "input");
                                        xk1.M(inputStream, fileOutputStream);
                                        xk1.D(fileOutputStream, null);
                                        xk1.D(inputStream, null);
                                        arrayList.add(file2);
                                    } finally {
                                    }
                                } finally {
                                }
                            }
                        }
                    }
                    xk1.D(zipFile, null);
                    if (arrayList.isEmpty()) {
                        ag0 ag0Var2 = new ag0();
                        ag0Var2.d = "error";
                        String string2 = this.b.getString(R.string.apks_split_not_found);
                        xk1.z(string2, "context.getString(R.string.apks_split_not_found)");
                        ag0Var2.f22a = string2;
                        return ag0Var2;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("rm -rf ");
                    sb.append(k("/data/local/tmp/scene_apks_install"));
                    sb.append('\n');
                    sb.append("mkdir -p ");
                    sb.append(k("/data/local/tmp/scene_apks_install"));
                    sb.append('\n');
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        File file3 = (File) it.next();
                        String str2 = "/data/local/tmp/scene_apks_install/" + file3.getName();
                        sb.append("cp ");
                        String absolutePath = file3.getAbsolutePath();
                        xk1.z(absolutePath, "file.absolutePath");
                        sb.append(k(absolutePath));
                        sb.append(' ');
                        sb.append(k(str2));
                        sb.append('\n');
                        sb.append("chmod 644 ");
                        sb.append(k(str2));
                        sb.append('\n');
                    }
                    sb.append("session=$(pm install-create -r -d | sed 's/.*\\[\\(.*\\)\\].*/\\1/')\n");
                    sb.append("if [ -z \"$session\" ]; then echo \"create install session failed\" >&2; exit 1; fi\n");
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        File file4 = (File) it2.next();
                        String str3 = "/data/local/tmp/scene_apks_install/" + file4.getName();
                        sb.append("size=$(wc -c < ");
                        sb.append(k(str3));
                        sb.append(" | tr -d ' ')\n");
                        sb.append("pm install-write -S \"$size\" \"$session\" ");
                        String name3 = file4.getName();
                        xk1.z(name3, "file.name");
                        sb.append(k(name3));
                        sb.append(' ');
                        sb.append(k(str3));
                        sb.append(" || {\n");
                        sb.append("  echo \"install-write failed\" >&2\n");
                        sb.append("  pm install-abandon \"$session\" 2>/dev/null\n");
                        sb.append("  exit 1\n");
                        sb.append("}\n");
                    }
                    sb.append("pm install-commit \"$session\" || {\n");
                    sb.append("  echo \"install-commit failed\" >&2\n");
                    sb.append("  exit 1\n");
                    sb.append("}\n");
                    sb.append("rm -rf ");
                    sb.append(k("/data/local/tmp/scene_apks_install"));
                    sb.append('\n');
                    String sb2 = sb.toString();
                    xk1.z(sb2, "sb.toString()");
                    ag0 n2 = mz.n(sb2);
                    try {
                        tg0.X1(file);
                    } catch (Exception unused) {
                    }
                    return n2;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        xk1.D(zipFile, th);
                        throw th2;
                    }
                }
            } catch (Exception e) {
                ag0 ag0Var3 = new ag0();
                ag0Var3.d = "error";
                String message = e.getMessage();
                if (message == null) {
                    message = this.b.getString(R.string.apks_install_failed);
                    xk1.z(message, "context.getString(R.string.apks_install_failed)");
                }
                ag0Var3.f22a = message;
                try {
                    tg0.X1(file);
                } catch (Exception unused2) {
                }
                return ag0Var3;
            }
        } finally {
            try {
                tg0.X1(file);
            } catch (Exception unused3) {
            }
        }
    }

    public final ArrayList h() {
        List list;
        new ye0(this.b).c("custom-command");
        String str = sg0.f545a;
        File file = new File(sg0.d(this.b, "custom-command"));
        if (!file.exists()) {
            return new ArrayList();
        }
        File[] listFiles = file.listFiles(new l10());
        if (listFiles != null) {
            ArrayList arrayList = new ArrayList(listFiles.length);
            for (File file2 : listFiles) {
                h30 h30Var = new h30();
                String decode = URLDecoder.decode(file2.getName());
                xk1.z(decode, "decode(it.name)");
                h30Var.c = decode;
                String absolutePath = file2.getAbsolutePath();
                xk1.z(absolutePath, "it.absolutePath");
                h30Var.d = absolutePath;
                arrayList.add(h30Var);
            }
            list = ww.L2(arrayList, new vz(8));
        } else {
            list = null;
        }
        return new ArrayList(list);
    }

    public final void i(final int i) {
        View inflate = LayoutInflater.from(this.b).inflate(R.layout.dialog_addin_mac, (ViewGroup) null);
        View findViewById = inflate.findViewById(R.id.dialog_addin_mac_input);
        xk1.y(findViewById, "null cannot be cast to non-null type com.omarea.common.ui.InputView");
        InputView inputView = (InputView) findViewById;
        View findViewById2 = inflate.findViewById(R.id.dialog_addin_mac_autochange);
        xk1.y(findViewById2, "null cannot be cast to non-null type android.widget.CheckBox");
        CheckBox checkBox = (CheckBox) findViewById2;
        fq fqVar = Scene.e;
        String F = nv1.F("wifi_mac", "ec:d0:9f:af:95:01");
        if (F == null) {
            F = "";
        }
        inputView.setText(F);
        checkBox.setChecked(Integer.valueOf(nv1.E().getInt("wifi_mac_autochange_mode", 0)).equals(Integer.valueOf(i)));
        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: a.n60
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                xk1.A(compoundButton, "<anonymous parameter 0>");
                if (z) {
                    fq fqVar2 = Scene.e;
                    nv1.E().edit().putInt("wifi_mac_autochange_mode", i).apply();
                } else {
                    fq fqVar3 = Scene.e;
                    nv1.E().edit().remove("wifi_mac_autochange_mode").apply();
                }
            }
        });
        int i2 = w80.f674a;
        Context context = this.b;
        String string = context.getString(R.string.dialog_mac_custom);
        xk1.z(string, "context.getString(R.string.dialog_mac_custom)");
        nv1.i(context, string, "", inflate, new b50(inputView, this, i, 4), null);
    }

    public final void j(String str) {
        Context context = this.b;
        try {
            if (am1.z2(str, "alipayqr://") || am1.z2(str, "alipays://")) {
                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            } else {
                try {
                    String encode = URLEncoder.encode(str, "utf-8");
                    xk1.z(encode, "encode(qrcode, \"utf-8\")");
                    str = encode;
                } catch (Exception unused) {
                }
                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("alipayqr://platformapi/startapp?saId=10000007&qrcode=".concat(str) + "%3F_s%3Dweb-other&_t=" + System.currentTimeMillis())));
            }
        } catch (Exception unused2) {
        }
    }

    public final void l() {
        Node namedItem;
        switch (this.f396a) {
            case 13:
                String str = Build.VERSION.SDK_INT >= 30 ? "/data/misc/apexdata/com.android.wifi/WifiConfigStore.xml" : "/data/misc/wifi/WifiConfigStore.xml";
                lx0 lx0Var = lx0.f363a;
                String d = lx0.d(str);
                if (d.length() > 0) {
                    DocumentBuilder newDocumentBuilder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
                    byte[] bytes = d.getBytes(gv.f197a);
                    xk1.z(bytes, "this as java.lang.String).getBytes(charset)");
                    NodeList elementsByTagName = newDocumentBuilder.parse(new ByteArrayInputStream(bytes)).getElementsByTagName("WifiConfiguration");
                    StringBuilder sb = new StringBuilder();
                    int length = elementsByTagName.getLength();
                    for (int i = 0; i < length; i++) {
                        NodeList childNodes = elementsByTagName.item(i).getChildNodes();
                        int length2 = childNodes.getLength();
                        for (int i2 = 0; i2 < length2; i2++) {
                            if (childNodes.item(i2).hasChildNodes() && (namedItem = childNodes.item(i2).getAttributes().getNamedItem("name")) != null) {
                                if (xk1.g(namedItem.getNodeValue(), "SSID")) {
                                    sb.append(this.b.getString(R.string.dialog_addin_wlan_ssid));
                                    sb.append(childNodes.item(i2).getTextContent());
                                    sb.append("\n");
                                } else if (xk1.g(namedItem.getNodeValue(), "PreSharedKey")) {
                                    sb.append(this.b.getString(R.string.dialog_addin_wlan_pwd));
                                    sb.append(childNodes.item(i2).getTextContent());
                                    sb.append("\n");
                                }
                            }
                        }
                        sb.append("\n\n");
                    }
                    int i3 = w80.f674a;
                    Context context = this.b;
                    String string = context.getString(R.string.dialog_addin_wlan_log);
                    xk1.z(string, "context.getString(R.string.dialog_addin_wlan_log)");
                    String sb2 = sb.toString();
                    xk1.z(sb2, "stringBuild.toString()");
                    nv1.G(context, string, am1.D2(sb2).toString(), null);
                    break;
                } else {
                    String d2 = lx0.d("/data/misc/wifi/wpa_supplicant.conf");
                    if (d2.length() > 0) {
                        List<String> w2 = am1.w2(d2, new String[]{"\n\n"}, 0, 6);
                        StringBuilder sb3 = new StringBuilder();
                        for (String str2 : w2) {
                            if (am1.z2(am1.D2(str2).toString(), "network=")) {
                                sb3.append(str2);
                            }
                        }
                        String sb4 = sb3.toString();
                        xk1.z(sb4, "sb.toString()");
                        Pattern compile = Pattern.compile("[\\s\\t]{0,}network=\\{");
                        xk1.z(compile, "compile(pattern)");
                        String replaceAll = compile.matcher(sb4).replaceAll("\n");
                        xk1.z(replaceAll, "nativePattern.matcher(in…).replaceAll(replacement)");
                        Pattern compile2 = Pattern.compile("[\\s\\t]{0,}bssid=.*");
                        xk1.z(compile2, "compile(pattern)");
                        String replaceAll2 = compile2.matcher(replaceAll).replaceAll("");
                        xk1.z(replaceAll2, "nativePattern.matcher(in…).replaceAll(replacement)");
                        Pattern compile3 = Pattern.compile("[\\s\\t]{0,}ssid=");
                        xk1.z(compile3, "compile(pattern)");
                        String str3 = "\n" + this.b.getString(R.string.dialog_addin_wlan_ssid);
                        xk1.A(str3, "replacement");
                        String replaceAll3 = compile3.matcher(replaceAll2).replaceAll(str3);
                        xk1.z(replaceAll3, "nativePattern.matcher(in…).replaceAll(replacement)");
                        Pattern compile4 = Pattern.compile("[\\s\\t]{0,}psk=");
                        xk1.z(compile4, "compile(pattern)");
                        String str4 = "\n" + this.b.getString(R.string.dialog_addin_wlan_pwd);
                        xk1.A(str4, "replacement");
                        String replaceAll4 = compile4.matcher(replaceAll3).replaceAll(str4);
                        xk1.z(replaceAll4, "nativePattern.matcher(in…).replaceAll(replacement)");
                        Pattern compile5 = Pattern.compile("[\\s\\t]{0,}priority=.*");
                        xk1.z(compile5, "compile(pattern)");
                        String replaceAll5 = compile5.matcher(replaceAll4).replaceAll("");
                        xk1.z(replaceAll5, "nativePattern.matcher(in…).replaceAll(replacement)");
                        Pattern compile6 = Pattern.compile("[\\s\\t]{0,}priority=.*");
                        xk1.z(compile6, "compile(pattern)");
                        String replaceAll6 = compile6.matcher(replaceAll5).replaceAll("");
                        xk1.z(replaceAll6, "nativePattern.matcher(in…).replaceAll(replacement)");
                        Pattern compile7 = Pattern.compile("[\\s\\t]{0,}key_mgmt=.*");
                        xk1.z(compile7, "compile(pattern)");
                        String replaceAll7 = compile7.matcher(replaceAll6).replaceAll("");
                        xk1.z(replaceAll7, "nativePattern.matcher(in…).replaceAll(replacement)");
                        Pattern compile8 = Pattern.compile("[\\s\\t]{0,}disabled=.*");
                        xk1.z(compile8, "compile(pattern)");
                        String replaceAll8 = compile8.matcher(replaceAll7).replaceAll("");
                        xk1.z(replaceAll8, "nativePattern.matcher(in…).replaceAll(replacement)");
                        String obj = am1.D2(am1.t2(am1.t2(replaceAll8, "}", ""), "\"", "")).toString();
                        sb3.setLength(0);
                        for (String str5 : am1.w2(obj, new String[]{"\n"}, 0, 6)) {
                            if (am1.z2(am1.D2(str5).toString(), "id_str=")) {
                                String substring = str5.substring(am1.j2(str5, "=", 0, false, 6));
                                xk1.z(substring, "this as java.lang.String).substring(startIndex)");
                                try {
                                    jw0 jw0Var = new jw0(URLDecoder.decode(substring, "UTF-8"));
                                    if (jw0Var.f295a.containsKey("configKey")) {
                                        sb3.append("IDStr:");
                                        sb3.append(jw0Var.h("configKey"));
                                        sb3.append("\n");
                                    }
                                } catch (Exception unused) {
                                }
                            } else {
                                sb3.append(str5);
                                sb3.append("\n");
                            }
                        }
                        int i4 = w80.f674a;
                        Context context2 = this.b;
                        String string2 = context2.getString(R.string.dialog_addin_wlan_log);
                        xk1.z(string2, "context.getString(R.string.dialog_addin_wlan_log)");
                        String sb5 = sb3.toString();
                        xk1.z(sb5, "sb.toString()");
                        nv1.G(context2, string2, sb5, null);
                        break;
                    } else {
                        Context context3 = this.b;
                        dl1.r(context3, R.string.dialog_addin_wlan_none, context3, 1);
                        break;
                    }
                }
                break;
            default:
                View inflate = LayoutInflater.from(this.b).inflate(R.layout.dialog_faq, (ViewGroup) null);
                int i5 = w80.f674a;
                Context context4 = this.b;
                xk1.z(inflate, "view");
                inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(nv1.m(context4, inflate, true), 19));
                inflate.findViewById(R.id.btn_confirm).setOnClickListener(new mw(28, this));
                break;
        }
    }

    public final void m(final u5 u5Var) {
        int i;
        int i2;
        int i3;
        int i4;
        ed1 ed1Var = new ed1();
        View inflate = LayoutInflater.from(this.b).inflate(R.layout.dialog_number_input, (ViewGroup) null);
        final TextView textView = (TextView) inflate.findViewById(R.id.number_input_value);
        final cd1 cd1Var = new cd1();
        int i5 = u5Var.f606a;
        switch (i5) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                i = u5Var.d;
                break;
            default:
                i = u5Var.d;
                break;
        }
        cd1Var.c = i;
        final int i6 = 0;
        inflate.findViewById(R.id.number_input_minus).setOnClickListener(new View.OnClickListener() { // from class: a.v90
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7;
                int i8;
                int i9 = i6;
                TextView textView2 = textView;
                w90 w90Var = u5Var;
                cd1 cd1Var2 = cd1Var;
                switch (i9) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(cd1Var2, "$current");
                        xk1.A(w90Var, "$dialogRequest");
                        int i10 = cd1Var2.c;
                        u5 u5Var2 = (u5) w90Var;
                        switch (u5Var2.f606a) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                i7 = u5Var2.b;
                                break;
                            default:
                                i7 = u5Var2.b;
                                break;
                        }
                        if (i10 > i7) {
                            cd1Var2.c = i10 - 1;
                        }
                        textView2.setText(String.valueOf(cd1Var2.c));
                        break;
                    default:
                        xk1.A(cd1Var2, "$current");
                        xk1.A(w90Var, "$dialogRequest");
                        int i11 = cd1Var2.c;
                        u5 u5Var3 = (u5) w90Var;
                        switch (u5Var3.f606a) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                i8 = u5Var3.c;
                                break;
                            default:
                                i8 = u5Var3.c;
                                break;
                        }
                        if (i11 < i8) {
                            cd1Var2.c = i11 + 1;
                        }
                        textView2.setText(String.valueOf(cd1Var2.c));
                        break;
                }
            }
        });
        final int i7 = 1;
        inflate.findViewById(R.id.number_input_plus).setOnClickListener(new View.OnClickListener() { // from class: a.v90
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i72;
                int i8;
                int i9 = i7;
                TextView textView2 = textView;
                w90 w90Var = u5Var;
                cd1 cd1Var2 = cd1Var;
                switch (i9) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(cd1Var2, "$current");
                        xk1.A(w90Var, "$dialogRequest");
                        int i10 = cd1Var2.c;
                        u5 u5Var2 = (u5) w90Var;
                        switch (u5Var2.f606a) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                i72 = u5Var2.b;
                                break;
                            default:
                                i72 = u5Var2.b;
                                break;
                        }
                        if (i10 > i72) {
                            cd1Var2.c = i10 - 1;
                        }
                        textView2.setText(String.valueOf(cd1Var2.c));
                        break;
                    default:
                        xk1.A(cd1Var2, "$current");
                        xk1.A(w90Var, "$dialogRequest");
                        int i11 = cd1Var2.c;
                        u5 u5Var3 = (u5) w90Var;
                        switch (u5Var3.f606a) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                i8 = u5Var3.c;
                                break;
                            default:
                                i8 = u5Var3.c;
                                break;
                        }
                        if (i11 < i8) {
                            cd1Var2.c = i11 + 1;
                        }
                        textView2.setText(String.valueOf(cd1Var2.c));
                        break;
                }
            }
        });
        TextView textView2 = (TextView) inflate.findViewById(R.id.number_input_help);
        switch (i5) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                i2 = u5Var.b;
                break;
            default:
                i2 = u5Var.b;
                break;
        }
        switch (i5) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                i3 = u5Var.c;
                break;
            default:
                i3 = u5Var.c;
                break;
        }
        textView2.setText(i2 + " ~ " + i3);
        switch (i5) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                i4 = u5Var.d;
                break;
            default:
                i4 = u5Var.d;
                break;
        }
        textView.setText(String.valueOf(i4));
        int i8 = w80.f674a;
        Context context = this.b;
        String string = context.getString(R.string.btn_confirm);
        xk1.z(string, "context.getString(R.string.btn_confirm)");
        ed1Var.c = nv1.k(context, inflate, new t80(string, (Runnable) new w1(textView, cd1Var, u5Var, ed1Var, 8), false));
    }

    public final String o(String str) {
        if (xk1.g(str, "master")) {
            String string = this.b.getString(R.string.apks_split_master);
            xk1.z(string, "{\n            context.ge…s_split_master)\n        }");
            return string;
        }
        String str2 = (String) ww.E2(am1.w2(str, new String[]{"."}, 0, 6));
        if (str2 == null) {
            str2 = "";
        }
        if (am1.d2(str2, "dpi")) {
            str = this.b.getString(R.string.apks_split_density, str2);
        } else if (am1.z2(str2, "arm") || am1.z2(str2, "x86") || am1.z2(str2, "mips")) {
            str = this.b.getString(R.string.apks_split_abi, str2);
        } else if (xk1.g(str2, "zh") || xk1.g(str2, "en")) {
            str = this.b.getString(R.string.apks_split_language, str2);
        } else if (xk1.g(str, "workload_pack")) {
            str = this.b.getString(R.string.apks_split_ondemand);
        }
        xk1.z(str, "{\n            val subId …d\n            }\n        }");
        return str;
    }

    public final void p(Intent intent) {
        if (intent == null) {
            return;
        }
        ComponentName component = intent.getComponent();
        String className = component != null ? component.getClassName() : null;
        ComponentName component2 = intent.getComponent();
        String packageName = component2 != null ? component2.getPackageName() : null;
        f30 f30Var = f30.f142a;
        if (xk1.g(f30.u(), "root") && className != null) {
            q30.K0(q30.b(za0.b), null, new bb(packageName, className, null), 3);
            return;
        }
        intent.setFlags((intent.getFlags() & (-2097153)) | 268500992);
        intent.addFlags(1048576);
        intent.setPackage(null);
        this.b.startActivity(intent);
    }

    public final String q(int i) {
        switch (this.f396a) {
            case 9:
                String string = this.b.getString(i);
                xk1.z(string, "ctx.getString(id)");
                return string;
            default:
                String string2 = this.b.getString(i);
                xk1.z(string2, "ctx.getString(id)");
                return string2;
        }
    }
}
