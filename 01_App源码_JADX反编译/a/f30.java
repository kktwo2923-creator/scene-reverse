package a;

import android.os.Looper;
import android.os.Process;
import android.os.StrictMode;
import android.util.Base64;
import android.util.Log;
import com.omarea.Scene;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.Thread;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public final class f30 implements j30 {

    /* renamed from: a, reason: collision with root package name */
    public static final f30 f142a = new f30();
    public static String b = "";
    public static int c = 8788;
    public static String d = "0.0.0";
    public static String e = "";
    public static String f = "omarea.com";
    public static mg1 g = null;
    public static boolean h = false;
    public static final Object i;
    public static final vr1 j;
    public static String k = null;
    public static int l = 0;
    public static long m = 0;
    public static volatile SocketChannel n = null;
    public static final g30 o;
    public static final Looper p;
    public static final ConcurrentHashMap q;
    public static final ConcurrentHashMap r;
    public static boolean s = false;
    public static boolean t = false;
    public static final g00 u;
    public static String v = null;
    public static boolean w = false;
    public static int x = 1;

    static {
        xk1.z("omarea.com".getBytes(gv.f197a), "this as java.lang.String).getBytes(charset)");
        i = new Object();
        j = new vr1();
        k = "basic";
        o = new g30();
        p = Looper.getMainLooper();
        q = new ConcurrentHashMap();
        r = new ConcurrentHashMap();
        za0.b.getClass();
        u = wr1.e.l(1);
        v = "";
    }

    public static String A(String str) {
        xk1.A(str, "action");
        return M("scheduler-refresh", str, 2000L);
    }

    public static void E(Boolean bool) {
        if (bool != null) {
            s = xk1.g(bool, Boolean.TRUE);
        }
        if (r()) {
            q30.K0(q30.b(za0.b), null, new o20(bool, null), 3);
        }
    }

    public static void F(String str, i30 i30Var) {
        xk1.A(i30Var, "config");
        b = str;
        d = i30Var.b;
        int i2 = i30Var.f236a;
        if (1 <= i2 && i2 < 65535) {
            c = i2;
        }
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().permitAll().build());
    }

    public static /* synthetic */ Object L(f30 f30Var, String str, String str2, Long l2, kz kzVar, int i2) {
        if ((i2 & 4) != 0) {
            l2 = null;
        }
        return f30Var.K(str, str2, l2, null, kzVar);
    }

    public static String M(String str, String str2, Long l2) {
        xk1.A(str2, "content");
        if ((l2 != null ? l2.longValue() : 9999L) > 5000 && xk1.g(Looper.myLooper(), p)) {
            Log.e("@Scene", "在主线程上执行耗时调用！".concat(str));
        }
        return (String) q30.r1(new u20(str, str2, l2, null));
    }

    public static void P(boolean z) {
        t = z;
        q30.K0(q30.b(za0.b), null, new a30(z, null), 3);
    }

    public static void Q() {
        Log.d("@Scene", "tryReconnect");
        if (w) {
            return;
        }
        w = true;
        h();
        q30.K0(q30.b(za0.b), null, new b30(2, null), 3);
    }

    public static boolean U(long j2) {
        FutureTask futureTask = new FutureTask(new w10());
        c00 c00Var = za0.b;
        e30 e30Var = new e30(j2, futureTask, null);
        int i2 = 2 & 1;
        c00 c00Var2 = sd0.c;
        if (i2 != 0) {
            c00Var = c00Var2;
        }
        int i3 = (2 & 2) != 0 ? 1 : 0;
        c00 O = q30.O(c00Var2, c00Var, true);
        j40 j40Var = za0.f763a;
        if (O != j40Var && O.g(mz.c) == null) {
            O = O.c(j40Var);
        }
        f zx0Var = i3 == 2 ? new zx0(O, e30Var) : new sl1(O, true);
        zx0Var.S(i3, zx0Var, e30Var);
        try {
            Boolean bool = (Boolean) futureTask.get();
            xk1.z(bool, "r");
            if (bool.booleanValue()) {
                x = 3;
            }
            return bool.booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    public static String g(String str) {
        xk1.A(str, "code");
        Charset defaultCharset = Charset.defaultCharset();
        xk1.z(defaultCharset, "defaultCharset()");
        byte[] bytes = str.getBytes(defaultCharset);
        xk1.z(bytes, "this as java.lang.String).getBytes(charset)");
        long currentTimeMillis = System.currentTimeMillis();
        do {
            String M = M("activate", new String(bytes, gv.f197a), 2500L);
            if (!xk1.g(M, "error")) {
                return M;
            }
            Thread.sleep(300L);
        } while (System.currentTimeMillis() - currentTimeMillis < 6000);
        return "error";
    }

    public static void h() {
        try {
            SocketChannel socketChannel = n;
            if (socketChannel != null) {
                socketChannel.close();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        n = null;
        l = 0;
    }

    public static byte[] j(String str) {
        Charset charset = gv.f197a;
        byte[] bytes = str.getBytes(charset);
        xk1.z(bytes, "this as java.lang.String).getBytes(charset)");
        byte[] bytes2 = f.getBytes(charset);
        xk1.z(bytes2, "this as java.lang.String).getBytes(charset)");
        o.getClass();
        Cipher cipher = Cipher.getInstance(g30.b);
        cipher.init(1, new SecretKeySpec(bytes2, g30.f172a), new IvParameterSpec(g30.c));
        byte[] encode = Base64.encode(cipher.doFinal(bytes), 11);
        xk1.z(encode, "encode(\n            daem…Base64.URL_SAFE\n        )");
        return encode;
    }

    public static void k(String str) {
        c00 c00Var = za0.b;
        x10 x10Var = new x10(str, null);
        int i2 = 2 & 1;
        c00 c00Var2 = sd0.c;
        if (i2 != 0) {
            c00Var = c00Var2;
        }
        int i3 = (2 & 2) != 0 ? 1 : 0;
        c00 O = q30.O(c00Var2, c00Var, true);
        j40 j40Var = za0.f763a;
        if (O != j40Var && O.g(mz.c) == null) {
            O = O.c(j40Var);
        }
        f zx0Var = i3 == 2 ? new zx0(O, x10Var) : new sl1(O, true);
        zx0Var.S(i3, zx0Var, x10Var);
    }

    public static String l(long j2, String str) {
        xk1.A(str, "shell");
        return M("exec-shell", str, Long.valueOf(j2));
    }

    public static String m(String str) {
        xk1.A(str, "shell");
        return M("exec-shell", str, null);
    }

    public static String o() {
        return s(500L, "daemon-version", "");
    }

    public static jw0 p(long j2, String str, String str2) {
        String M = M(str, str2, Long.valueOf(j2));
        if (M.length() > 0 && !xk1.g(M, "error")) {
            try {
                return new jw0(M);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static SocketChannel q() {
        SocketChannel socketChannel = n;
        if (socketChannel == null || !socketChannel.isConnected()) {
            return null;
        }
        return socketChannel;
    }

    public static boolean r() {
        if (q() == null) {
            vr1 vr1Var = j;
            if ((!vr1Var.f659a.isConnected() || vr1Var.b) && (x != 3 || w)) {
                return false;
            }
        }
        return true;
    }

    public static String s(long j2, String str, String str2) {
        String M = M(str, str2, Long.valueOf(j2));
        if (M.length() <= 0 || xk1.g(M, "error")) {
            return null;
        }
        return M;
    }

    public static String u() {
        return r() ? k : "basic";
    }

    public static boolean v(j30 j30Var, String str) {
        xk1.A(str, "shellCommand");
        xk1.A(j30Var, "connectHandler");
        if (q() != null) {
            M("connect", "", null);
        }
        SocketChannel open = SocketChannel.open();
        open.configureBlocking(true);
        Socket socket = open.socket();
        socket.setTrafficClass(20);
        socket.setSendBufferSize(4096);
        socket.setReceiveBufferSize(40960);
        socket.setTcpNoDelay(true);
        socket.setKeepAlive(true);
        try {
            open.connect(new InetSocketAddress("127.0.0.1", c));
            j30Var.c(open, new a20(open));
            new q20(open, j30Var).start();
            byte[] j2 = j(str);
            ByteBuffer put = ByteBuffer.allocate(j2.length + 4).put(xk1.z0(j2.length)).put(j2);
            put.flip();
            q30.K0(q30.b(za0.b), null, new v20(open, put, null), 3);
            return true;
        } catch (IOException e2) {
            if ((e2 instanceof ConnectException) && xk1.g(e2.getMessage(), "Permission denied") && System.currentTimeMillis() - m > 5000) {
                if (g != null) {
                    fq fqVar = Scene.e;
                    nv1.Y("请不要禁止Scene连接网络!\nDo not deny Scene access to the network!", 1);
                }
                m = System.currentTimeMillis();
            }
            j30Var.a(open);
            return false;
        }
    }

    public static void w(String str, String str2) {
        ConcurrentHashMap concurrentHashMap = q;
        fu fuVar = (fu) concurrentHashMap.get(str);
        if (fuVar != null) {
            concurrentHashMap.remove(str);
            r.remove(str);
            ((gu) fuVar).j(str2);
        } else {
            Log.e("@Scene", "ApiRequest " + str + " Callback Removed!");
        }
    }

    public static void z(String[]... strArr) {
        String str;
        ArrayList arrayList = new ArrayList();
        for (String[] strArr2 : strArr) {
            hw0 hw0Var = new hw0();
            for (String str2 : strArr2) {
                hw0Var.e(str2);
            }
            arrayList.add(hw0Var);
        }
        try {
            ql qlVar = new ql(6, 0);
            kw0 kw0Var = kw0.c;
            qlVar.I(kw0Var, "[");
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                qlVar.X(it.next());
            }
            qlVar.d(kw0Var, kw0.d, "]");
            str = qlVar.toString();
        } catch (iw0 unused) {
            str = null;
        }
        xk1.z(str, "calls.toString()");
        M("scheduler-func", str, 2000L);
    }

    public final Object C(String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, kz kzVar) {
        jw0 jw0Var = new jw0();
        jw0Var.o(str5, "source");
        jw0Var.o(str, "category");
        jw0Var.o(str2, "scene");
        jw0Var.o(str3, "mode");
        jw0Var.q("force", z);
        jw0Var.o(str4, "reason");
        jw0Var.q("logger", z2);
        String jw0Var2 = jw0Var.toString();
        xk1.z(jw0Var2, "JSONObject().apply {\n   …er)\n        }).toString()");
        return L(this, "mode-switch", jw0Var2, new Long(2000L), kzVar, 8);
    }

    public final Object G(boolean z, kz kzVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(z);
        Object L = L(this, "frame-time", sb.toString(), new Long(2000L), kzVar, 8);
        return L == m00.c ? L : ur1.f627a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object H(String str, kz kzVar) {
        r20 r20Var;
        Object obj;
        int i2;
        if (kzVar instanceof r20) {
            r20Var = (r20) kzVar;
            int i3 = r20Var.i;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                r20Var.i = i3 - Integer.MIN_VALUE;
                obj = r20Var.g;
                Object obj2 = m00.c;
                i2 = r20Var.i;
                if (i2 != 0) {
                    xk1.B1(obj);
                    int hashCode = str.hashCode();
                    if (hashCode == 96415 ? !str.equals("adb") : hashCode == 3506402 ? !str.equals("root") : !(hashCode == 93508654 && str.equals("basic"))) {
                        k = "basic";
                        return Boolean.FALSE;
                    }
                    r20Var.getClass();
                    r20Var.f = str;
                    r20Var.i = 1;
                    obj = R(str, r20Var);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = r20Var.f;
                    xk1.B1(obj);
                }
                if (!((Boolean) obj).booleanValue()) {
                    k = str;
                    return Boolean.TRUE;
                }
                Log.e("Scene", "setWorkingMode(" + str + ") Fail!");
                return Boolean.FALSE;
            }
        }
        r20Var = new r20(this, kzVar);
        obj = r20Var.g;
        Object obj22 = m00.c;
        i2 = r20Var.i;
        if (i2 != 0) {
        }
        if (!((Boolean) obj).booleanValue()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object I(int i2, String[] strArr, String str, kz kzVar) {
        s20 s20Var;
        int i3;
        if (kzVar instanceof s20) {
            s20Var = (s20) kzVar;
            int i4 = s20Var.h;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                s20Var.h = i4 - Integer.MIN_VALUE;
                s20 s20Var2 = s20Var;
                Object obj = s20Var2.f;
                m00 m00Var = m00.c;
                i3 = s20Var2.h;
                if (i3 != 0) {
                    xk1.B1(obj);
                    xw0 xw0Var = new xw0();
                    xw0Var.o(Integer.valueOf(i2), "id");
                    xw0Var.x("list", strArr);
                    xw0Var.o(str, "log");
                    String jw0Var = xw0Var.toString();
                    xk1.z(jw0Var, "taskId: Int, shellList: …tput\n        }.toString()");
                    s20Var2.h = 1;
                    obj = L(this, "shell-bg-add", jw0Var, null, s20Var2, 12);
                    if (obj == m00Var) {
                        return m00Var;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    xk1.B1(obj);
                }
                return Boolean.valueOf(!xk1.g(obj, "error"));
            }
        }
        s20Var = new s20(this, kzVar);
        s20 s20Var22 = s20Var;
        Object obj2 = s20Var22.f;
        m00 m00Var2 = m00.c;
        i3 = s20Var22.h;
        if (i3 != 0) {
        }
        return Boolean.valueOf(!xk1.g(obj2, "error"));
    }

    public final Object J(int i2, kz kzVar) {
        Object L = L(this, "short-boost", String.valueOf(i2), null, kzVar, 12);
        return L == m00.c ? L : ur1.f627a;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object K(String str, String str2, Long l2, wr0 wr0Var, kz kzVar) {
        t20 t20Var;
        int i2;
        if (kzVar instanceof t20) {
            t20Var = (t20) kzVar;
            int i3 = t20Var.h;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                t20Var.h = i3 - Integer.MIN_VALUE;
                t20 t20Var2 = t20Var;
                Object obj = t20Var2.f;
                Object obj2 = m00.c;
                i2 = t20Var2.h;
                if (i2 == 0) {
                    if (i2 == 1) {
                        xk1.B1(obj);
                        String str3 = (String) obj;
                        return str3 != null ? "error" : str3;
                    }
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    xk1.B1(obj);
                    String str4 = (String) obj;
                    return str4 != null ? "error" : str4;
                }
                xk1.B1(obj);
                vr1 vr1Var = j;
                if (!vr1Var.f659a.isConnected() || vr1Var.b) {
                    if (!w) {
                        Object q2 = q();
                        if (q2 != null) {
                            t20Var2.h = 2;
                            obj = N(q2, str, str2, l2, wr0Var, t20Var2);
                            if (obj == obj2) {
                                return obj2;
                            }
                            String str42 = (String) obj;
                            if (str42 != null) {
                            }
                        } else {
                            Q();
                        }
                    }
                    return "error";
                }
                t20Var2.h = 1;
                obj = N(vr1Var, str, str2, l2, wr0Var, t20Var2);
                if (obj == obj2) {
                    return obj2;
                }
                String str32 = (String) obj;
                if (str32 != null) {
                }
            }
        }
        t20Var = new t20(this, kzVar);
        t20 t20Var22 = t20Var;
        Object obj3 = t20Var22.f;
        Object obj22 = m00.c;
        i2 = t20Var22.h;
        if (i2 == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object N(Object obj, String str, String str2, Long l2, wr0 wr0Var, kz kzVar) {
        x20 x20Var;
        int i2;
        f30 f30Var;
        String str3;
        ed1 ed1Var;
        String str4;
        String str5;
        Object obj2;
        wr0 wr0Var2 = wr0Var;
        if (kzVar instanceof x20) {
            x20Var = (x20) kzVar;
            int i3 = x20Var.m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                x20Var.m = i3 - Integer.MIN_VALUE;
                x20 x20Var2 = x20Var;
                Object obj3 = x20Var2.k;
                m00 m00Var = m00.c;
                i2 = x20Var2.m;
                if (i2 != 0) {
                    xk1.B1(obj3);
                    if (!(obj instanceof vr1) && !(obj instanceof SocketChannel)) {
                        return null;
                    }
                    int i4 = nk1.f413a;
                    SecureRandom secureRandom = new SecureRandom();
                    StringBuilder sb = new StringBuilder(8);
                    while (sb.length() < 8) {
                        int nextInt = secureRandom.nextInt(nk1.f413a);
                        xk1.B(36);
                        String num = Integer.toString(nextInt, 36);
                        xk1.z(num, "toString(this, checkRadix(radix))");
                        sb.append(num);
                    }
                    String sb2 = sb.toString();
                    xk1.z(sb2, "sb.toString()");
                    ed1 ed1Var2 = new ed1();
                    y20 y20Var = new y20(ed1Var2, sb2, wr0Var, str, str2, obj);
                    if ((l2 != null ? l2.longValue() : 0L) > 0) {
                        xk1.x(l2);
                        long longValue = l2.longValue();
                        z20 z20Var = new z20(y20Var, null);
                        x20Var2.f = this;
                        x20Var2.g = str;
                        x20Var2.h = wr0Var2;
                        x20Var2.i = sb2;
                        x20Var2.j = ed1Var2;
                        x20Var2.m = 1;
                        obj3 = q30.M1(longValue, z20Var, x20Var2);
                        if (obj3 == m00Var) {
                            return m00Var;
                        }
                        f30Var = this;
                        str3 = str;
                        ed1Var = ed1Var2;
                        str4 = sb2;
                        str5 = (String) obj3;
                        if (str5 == null) {
                        }
                    } else {
                        x20Var2.f = this;
                        x20Var2.g = str;
                        x20Var2.h = wr0Var2;
                        x20Var2.i = sb2;
                        x20Var2.j = ed1Var2;
                        x20Var2.getClass();
                        x20Var2.m = 2;
                        gu guVar = new gu(xk1.A0(x20Var2));
                        guVar.p();
                        y20Var.i(guVar);
                        obj3 = guVar.o();
                        if (obj3 == m00Var) {
                            return m00Var;
                        }
                        f30Var = this;
                        str3 = str;
                        ed1Var = ed1Var2;
                        str4 = sb2;
                        str5 = (String) obj3;
                    }
                } else if (i2 == 1) {
                    ed1Var = x20Var2.j;
                    str4 = x20Var2.i;
                    wr0 wr0Var3 = x20Var2.h;
                    str3 = x20Var2.g;
                    f30Var = x20Var2.f;
                    xk1.B1(obj3);
                    wr0Var2 = wr0Var3;
                    str5 = (String) obj3;
                    if (str5 == null) {
                        str5 = "error";
                    }
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ed1Var = x20Var2.j;
                    str4 = x20Var2.i;
                    wr0 wr0Var4 = x20Var2.h;
                    str3 = x20Var2.g;
                    f30Var = x20Var2.f;
                    xk1.B1(obj3);
                    wr0Var2 = wr0Var4;
                    str5 = (String) obj3;
                }
                obj2 = ed1Var.c;
                xk1.x(obj2);
                if (gu.i.get((gu) ((fu) obj2)) instanceof ju) {
                    f30Var.getClass();
                    Log.e("@Scene", "api:" + str3);
                    if (l > 14) {
                        l = 0;
                        SocketChannel socketChannel = n;
                        if (socketChannel != null) {
                            socketChannel.close();
                        }
                    } else {
                        int activeCount = Thread.activeCount();
                        int size = q.size();
                        Thread[] threadArr = new Thread[activeCount];
                        ThreadGroup threadGroup = Thread.currentThread().getThreadGroup();
                        if (threadGroup != null) {
                            threadGroup.enumerate(threadArr);
                        }
                        StringBuilder sb3 = new StringBuilder();
                        boolean z = false;
                        int i5 = 0;
                        int i6 = 0;
                        for (int i7 = 0; i7 < activeCount; i7++) {
                            Thread thread = threadArr[i7];
                            if (thread != null && thread.getState() == Thread.State.BLOCKED) {
                                if (xk1.g(thread.getClass().getName(), "kotlinx.coroutines.scheduling.CoroutineScheduler$Worker")) {
                                    i6++;
                                } else {
                                    i5++;
                                    if (xk1.g(thread.getName(), "main")) {
                                        z = true;
                                    }
                                    sb3.append(thread.getName());
                                    sb3.append(",");
                                }
                            }
                        }
                        l += z ? 10 : i5 > 0 ? 5 : 1;
                        if (i6 > 0 || i5 > 0) {
                            Log.e("@Scene", "Blocked, Threads:" + activeCount + "，Suspended Task:" + size + "，Blocked Coroutine:" + i6 + ", Blocking Thread:" + i5 + " " + ((Object) sb3));
                            if (i6 > 20) {
                                Process.killProcess(Process.myPid());
                            } else if (i6 > 5) {
                                h();
                            }
                        }
                    }
                }
                q.remove(str4);
                if (wr0Var2 != null) {
                    r.remove(str4);
                }
                return str5;
            }
        }
        x20Var = new x20(this, kzVar);
        x20 x20Var22 = x20Var;
        Object obj32 = x20Var22.k;
        m00 m00Var2 = m00.c;
        i2 = x20Var22.m;
        if (i2 != 0) {
        }
        obj2 = ed1Var.c;
        xk1.x(obj2);
        if (gu.i.get((gu) ((fu) obj2)) instanceof ju) {
        }
        q.remove(str4);
        if (wr0Var2 != null) {
        }
        return str5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x014c, code lost:
    
        if (0 == 0) goto L62;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean O(boolean z) {
        if (b.length() == 0) {
            Log.e("@Scene", "启动流程错误，在启动Daemon进程前未设置Daemon程序文件路径");
            return false;
        }
        x = 2;
        Process process = null;
        try {
            if (!z) {
                try {
                    U(32L);
                    if (x == 3) {
                        return true;
                    }
                } catch (Exception unused) {
                    x = 4;
                }
            }
            if (xk1.g(q30.m0(false), "xsu")) {
                process = q30.h0("xsu " + ("sh -c 'export port=" + c + ";sh " + b + "'"));
            } else if (xk1.g(q30.m0(false), "mqsas")) {
                process = q30.Q0(b);
            } else {
                Process h0 = q30.h0(q30.m0(false));
                if (h0 != null) {
                    OutputStream outputStream = h0.getOutputStream();
                    if (outputStream != null) {
                        if (h || z) {
                            byte[] bytes = "killall scene-daemon\n".getBytes(gv.f197a);
                            xk1.z(bytes, "this as java.lang.String).getBytes(charset)");
                            outputStream.write(bytes);
                        }
                        byte[] bytes2 = ("export port=" + c + "\nsh " + b + " 2>&1\nsleep 0.3;echo -n 'PID:';pidof scene-daemon;\nexit 0\nexti 0\n").getBytes(gv.f197a);
                        xk1.z(bytes2, "this as java.lang.String).getBytes(charset)");
                        outputStream.write(bytes2);
                        outputStream.flush();
                        outputStream.close();
                    }
                    process = h0;
                }
            }
            if (process == null) {
                return false;
            }
            process.waitFor(10L, TimeUnit.SECONDS);
            String f1 = !process.isAlive() ? xk1.f1(new InputStreamReader(process.getInputStream())) : "wait timeout";
            v = f1;
            h = false;
            if (am1.d2(f1, "Scene-Daemon OK")) {
                String str = v;
                Pattern compile = Pattern.compile("PID:[0-9]+");
                xk1.z(compile, "compile(pattern)");
                xk1.A(str, "input");
                if (compile.matcher(str).find()) {
                    x = 3;
                    if (U(0L)) {
                        process.destroy();
                        return true;
                    }
                    for (int i2 = 0; i2 < 20 && x == 2; i2++) {
                        U(200L);
                    }
                    process.destroy();
                    return x == 3;
                }
            }
            if (g != null) {
                fq fqVar = Scene.e;
                nv1.Y("无法启动scene-daemon\nUnable to start scene-daemon", 1);
            }
            process.destroy();
            return false;
        } catch (Throwable th) {
            if (0 != 0) {
                process.destroy();
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object R(String str, kz kzVar) {
        c30 c30Var;
        Object obj;
        int i2;
        f30 f30Var;
        String str2;
        if (kzVar instanceof c30) {
            c30Var = (c30) kzVar;
            int i3 = c30Var.j;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c30Var.j = i3 - Integer.MIN_VALUE;
                obj = c30Var.h;
                m00 m00Var = m00.c;
                i2 = c30Var.j;
                if (i2 != 0) {
                    xk1.B1(obj);
                    if (h && x == 1) {
                        f30Var = this;
                        if (!xk1.g(str, "root")) {
                            if (xk1.g(str, "adb")) {
                                c30Var.f = null;
                                c30Var.g = null;
                                c30Var.j = 4;
                                obj = f30Var.T(str, c30Var);
                                return obj == m00Var ? m00Var : obj;
                            }
                            return Boolean.TRUE;
                        }
                        c30Var.f = f30Var;
                        c30Var.g = str;
                        c30Var.j = 2;
                        obj = f30Var.S(c30Var);
                        if (obj == m00Var) {
                            return m00Var;
                        }
                        str2 = (String) obj;
                        if (xk1.g(str2, "adb")) {
                        }
                        if (!f30Var.O(xk1.g(str2, "adb"))) {
                        }
                        return Boolean.TRUE;
                    }
                    c30Var.f = this;
                    c30Var.g = str;
                    c30Var.j = 1;
                    obj = T(str, c30Var);
                    if (obj == m00Var) {
                        return m00Var;
                    }
                    f30Var = this;
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                xk1.B1(obj);
                            }
                            if (i2 == 4) {
                                xk1.B1(obj);
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str = c30Var.g;
                        f30Var = c30Var.f;
                        xk1.B1(obj);
                        str2 = (String) obj;
                        if (xk1.g(str2, "adb")) {
                            f30Var.getClass();
                            M("exit", "", null);
                        }
                        if (!f30Var.O(xk1.g(str2, "adb"))) {
                            c30Var.f = null;
                            c30Var.g = null;
                            c30Var.j = 3;
                            obj = f30Var.T(str, c30Var);
                            return obj == m00Var ? m00Var : obj;
                        }
                        return Boolean.TRUE;
                    }
                    str = c30Var.g;
                    f30Var = c30Var.f;
                    xk1.B1(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    return Boolean.TRUE;
                }
                if (!xk1.g(str, "root")) {
                }
            }
        }
        c30Var = new c30(this, kzVar);
        obj = c30Var.h;
        m00 m00Var2 = m00.c;
        i2 = c30Var.j;
        if (i2 != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
        if (!xk1.g(str, "root")) {
        }
    }

    public final Object S(kz kzVar) {
        return L(this, "user-group", "", new Long(1000L), kzVar, 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object T(String str, kz kzVar) {
        d30 d30Var;
        int i2;
        boolean z;
        if (kzVar instanceof d30) {
            d30Var = (d30) kzVar;
            int i3 = d30Var.i;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                d30Var.i = i3 - Integer.MIN_VALUE;
                Object obj = d30Var.g;
                Object obj2 = m00.c;
                i2 = d30Var.i;
                if (i2 != 0) {
                    xk1.B1(obj);
                    U(0L);
                    if (x != 3) {
                        z = false;
                        return Boolean.valueOf(z);
                    }
                    d30Var.f = str;
                    d30Var.i = 1;
                    obj = S(d30Var);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = d30Var.f;
                    xk1.B1(obj);
                }
                z = xk1.g((String) obj, str);
                return Boolean.valueOf(z);
            }
        }
        d30Var = new d30(this, kzVar);
        Object obj3 = d30Var.g;
        Object obj22 = m00.c;
        i2 = d30Var.i;
        if (i2 != 0) {
        }
        z = xk1.g((String) obj3, str);
        return Boolean.valueOf(z);
    }

    @Override // a.j30
    public final void a(SocketChannel socketChannel) {
        Log.e("@Scene", "Daemon [onConnectFail]");
    }

    @Override // a.j30
    public final void b(String str, String str2) {
        xk1.A(str, "type");
        xk1.A(str2, "message");
        if (g != null) {
            try {
                switch (str.hashCode()) {
                    case -884997049:
                        if (!str.equals("@Replay")) {
                            return;
                        }
                        int j2 = am1.j2(str2, ":", 0, false, 6);
                        if (j2 > 0) {
                            String substring = str2.substring(0, j2);
                            xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                            String substring2 = str2.substring(j2 + 1);
                            xk1.z(substring2, "this as java.lang.String).substring(startIndex)");
                            w(substring, substring2);
                            break;
                        }
                        break;
                    case -838369973:
                        if (str.equals("@Notification")) {
                            ed1 ed1Var = new ed1();
                            ed1Var.c = "";
                            ed1 ed1Var2 = new ed1();
                            ed1Var2.c = "";
                            try {
                                if (str2.length() > 0) {
                                    if (am1.d2(str2, "|")) {
                                        int j22 = am1.j2(str2, "|", 0, false, 6);
                                        String substring3 = str2.substring(0, j22);
                                        xk1.z(substring3, "this as java.lang.String…ing(startIndex, endIndex)");
                                        byte[] decode = Base64.decode(substring3, 11);
                                        xk1.z(decode, "decode(\n                …                        )");
                                        Charset charset = gv.f197a;
                                        ed1Var.c = new String(decode, charset);
                                        String substring4 = str2.substring(j22 + 1);
                                        xk1.z(substring4, "this as java.lang.String).substring(startIndex)");
                                        byte[] decode2 = Base64.decode(substring4, 11);
                                        xk1.z(decode2, "decode(\n                …                        )");
                                        ed1Var2.c = new String(decode2, charset);
                                    } else {
                                        byte[] decode3 = Base64.decode(str2, 11);
                                        xk1.z(decode3, "decode(\n                …                        )");
                                        ed1Var.c = new String(decode3, gv.f197a);
                                    }
                                }
                            } catch (Exception unused) {
                            }
                            q30.K0(q30.b(za0.b), null, new h20(ed1Var, ed1Var2, null), 3);
                            return;
                        }
                        return;
                    case -414679454:
                        if (str.equals("@TaskResult")) {
                            String substring5 = str2.substring(am1.j2(str2, ":", 0, false, 6) + 1, am1.j2(str2, "=", 0, false, 6));
                            xk1.z(substring5, "this as java.lang.String…ing(startIndex, endIndex)");
                            String substring6 = str2.substring(am1.j2(str2, "=", 0, false, 6) + 1, str2.length());
                            xk1.z(substring6, "this as java.lang.String…ing(startIndex, endIndex)");
                            q30.K0(q30.b(za0.b), null, new d20(substring5, substring6.length() > 0 ? Base64.decode(substring6, 11) : new byte[0], null), 3);
                            return;
                        }
                        return;
                    case 457279788:
                        if (str.equals("@FasStat")) {
                            q30.K0(q30.b(za0.b), null, new f20(str2, null), 3);
                            return;
                        }
                        return;
                    case 1857247803:
                        if (!str.equals("@Replaying")) {
                            return;
                        }
                        int j23 = am1.j2(str2, ":", 0, false, 6);
                        if (j23 > 0) {
                            String substring7 = str2.substring(0, j23);
                            xk1.z(substring7, "this as java.lang.String…ing(startIndex, endIndex)");
                            String substring8 = str2.substring(j23 + 1);
                            xk1.z(substring8, "this as java.lang.String).substring(startIndex)");
                            wr0 wr0Var = (wr0) r.get(substring7);
                            if (wr0Var == null) {
                                Log.e("@Scene", "ApiRequest " + substring7 + " Callback Removed!");
                                break;
                            } else {
                                wr0Var.i(substring8);
                                break;
                            }
                        }
                        break;
                    case 1911967788:
                        if (str.equals("@Scene")) {
                            q30.K0(q30.b(za0.b), null, new g20(str2, null), 3);
                            return;
                        }
                        return;
                    case 1913245127:
                        if (str.equals("@Toast")) {
                            q30.K0(q30.b(za0.b), null, new e20(str2, null), 3);
                            return;
                        }
                        return;
                    default:
                        return;
                }
            } catch (Exception unused2) {
            }
        }
    }

    @Override // a.j30
    public final void c(SocketChannel socketChannel, a20 a20Var) {
        Log.d("@Scene", "Daemon [onConnected]");
        h();
        n = socketChannel;
        x = 3;
        Log.i("Scene", "Daemon [onConnected]");
        q30.K0(q30.b(za0.b), null, new c20(2, null), 3);
    }

    @Override // a.j30
    public final void d(SocketChannel socketChannel) {
        xk1.A(socketChannel, "socketChannel");
        Log.e("@Scene", "Daemon [onDisconnect]");
        if (n == socketChannel) {
            n = null;
            ConcurrentHashMap concurrentHashMap = q;
            Collection values = concurrentHashMap.values();
            xk1.z(values, "replayListening.values");
            if (!values.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(values);
                concurrentHashMap.clear();
                new Thread(new lx(8, arrayList)).start();
            }
            x = 1;
        }
        Log.e("Scene", "Daemon [onDisconnect]");
    }

    @Override // a.j30
    public final void e(String str, String str2) {
        xk1.A(str, "type");
        xk1.A(str2, "error");
        if (xk1.g(str2, "exit")) {
            x = 1;
        } else if (xk1.g(str2, "license")) {
            xk1.g(k, "root");
        }
    }

    @Override // a.j30
    public final void f(int i2) {
    }

    public final Object i(String str, String[] strArr, kz kzVar) {
        String str2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        for (String str3 : strArr) {
            arrayList.add(str3);
        }
        try {
            ql qlVar = new ql(6, 0);
            kw0 kw0Var = kw0.c;
            qlVar.I(kw0Var, "[");
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                qlVar.X(it.next());
            }
            qlVar.d(kw0Var, kw0.d, "]");
            str2 = qlVar.toString();
        } catch (iw0 unused) {
            str2 = null;
        }
        String str4 = str2;
        xk1.z(str4, "dumpArgs.toString()");
        return L(this, "dumpsys", str4, new Long(5000L), kzVar, 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007c A[Catch: Exception -> 0x0090, LOOP:0: B:17:0x0076->B:19:0x007c, LOOP_END, TRY_LEAVE, TryCatch #0 {Exception -> 0x0090, blocks: (B:16:0x0066, B:17:0x0076, B:19:0x007c), top: B:15:0x0066 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable n(kz kzVar) {
        y10 y10Var;
        int i2;
        ArrayList arrayList;
        String str;
        Iterator it;
        if (kzVar instanceof y10) {
            y10Var = (y10) kzVar;
            int i3 = y10Var.i;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                y10Var.i = i3 - Integer.MIN_VALUE;
                y10 y10Var2 = y10Var;
                Object obj = y10Var2.g;
                m00 m00Var = m00.c;
                i2 = y10Var2.i;
                if (i2 != 0) {
                    xk1.B1(obj);
                    ArrayList arrayList2 = new ArrayList();
                    Long l2 = new Long(2000L);
                    y10Var2.f = arrayList2;
                    y10Var2.i = 1;
                    Object L = L(this, "cpu-cycles", "", l2, y10Var2, 8);
                    if (L == m00Var) {
                        return m00Var;
                    }
                    arrayList = arrayList2;
                    obj = L;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    arrayList = y10Var2.f;
                    xk1.B1(obj);
                }
                str = (String) obj;
                if (str.length() > 0 && !xk1.g(str, "error")) {
                    try {
                        it = am1.w2(str, new String[]{"\n"}, 0, 6).iterator();
                        while (it.hasNext()) {
                            arrayList.add(new Integer((int) Long.parseLong((String) it.next())));
                        }
                    } catch (Exception unused) {
                    }
                }
                return arrayList;
            }
        }
        y10Var = new y10(this, kzVar);
        y10 y10Var22 = y10Var;
        Object obj2 = y10Var22.g;
        m00 m00Var2 = m00.c;
        i2 = y10Var22.i;
        if (i2 != 0) {
        }
        str = (String) obj2;
        if (str.length() > 0) {
            it = am1.w2(str, new String[]{"\n"}, 0, 6).iterator();
            while (it.hasNext()) {
            }
        }
        return arrayList;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|1|(2:3|(10:5|6|7|(1:(1:10)(2:26|27))(2:28|(1:30))|11|12|13|(1:(1:22)(1:23))(1:17)|18|19))|31|6|7|(0)(0)|11|12|13|(1:15)|(0)(0)|18|19) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005b, code lost:
    
        r11 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(String str, Double d2, kz kzVar) {
        b20 b20Var;
        int i2;
        if (kzVar instanceof b20) {
            b20Var = (b20) kzVar;
            int i3 = b20Var.i;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                b20Var.i = i3 - Integer.MIN_VALUE;
                b20 b20Var2 = b20Var;
                Object obj = b20Var2.g;
                m00 m00Var = m00.c;
                i2 = b20Var2.i;
                if (i2 != 0) {
                    xk1.B1(obj);
                    Long l2 = new Long(1000L);
                    b20Var2.f = d2;
                    b20Var2.i = 1;
                    obj = L(this, "temperature", str, l2, b20Var2, 8);
                    if (obj == m00Var) {
                        return m00Var;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    d2 = b20Var2.f;
                    xk1.B1(obj);
                }
                Integer num = new Integer(Integer.parseInt((String) obj));
                return new Double((num != null || num.intValue() == -1) ? d2 == null ? d2.doubleValue() : -1.0d : (num.intValue() / 100) / 10.0d);
            }
        }
        b20Var = new b20(this, kzVar);
        b20 b20Var22 = b20Var;
        Object obj2 = b20Var22.g;
        m00 m00Var2 = m00.c;
        i2 = b20Var22.i;
        if (i2 != 0) {
        }
        Integer num2 = new Integer(Integer.parseInt((String) obj2));
        return new Double((num2 != null || num2.intValue() == -1) ? d2 == null ? d2.doubleValue() : -1.0d : (num2.intValue() / 100) / 10.0d);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object x(kz kzVar) {
        j20 j20Var;
        int i2;
        if (kzVar instanceof j20) {
            j20Var = (j20) kzVar;
            int i3 = j20Var.h;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                j20Var.h = i3 - Integer.MIN_VALUE;
                j20 j20Var2 = j20Var;
                Object obj = j20Var2.f;
                m00 m00Var = m00.c;
                i2 = j20Var2.h;
                if (i2 != 0) {
                    xk1.B1(obj);
                    Long l2 = new Long(2000L);
                    j20Var2.h = 1;
                    obj = L(this, "ping", "", l2, j20Var2, 8);
                    if (obj == m00Var) {
                        return m00Var;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    xk1.B1(obj);
                }
                return Boolean.valueOf(!xk1.g(obj, "error"));
            }
        }
        j20Var = new j20(this, kzVar);
        j20 j20Var22 = j20Var;
        Object obj2 = j20Var22.f;
        m00 m00Var2 = m00.c;
        i2 = j20Var22.h;
        if (i2 != 0) {
        }
        return Boolean.valueOf(!xk1.g(obj2, "error"));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object y(int i2, String str, kz kzVar) {
        l20 l20Var;
        int i3;
        if (kzVar instanceof l20) {
            l20Var = (l20) kzVar;
            int i4 = l20Var.h;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                l20Var.h = i4 - Integer.MIN_VALUE;
                l20 l20Var2 = l20Var;
                Object obj = l20Var2.f;
                m00 m00Var = m00.c;
                i3 = l20Var2.h;
                if (i3 != 0) {
                    xk1.B1(obj);
                    String f2 = wk1.f(dl1.A(i2), "|", str);
                    Long l2 = new Long(1000L);
                    l20Var2.h = 1;
                    obj = L(this, "event", f2, l2, l20Var2, 8);
                    if (obj == m00Var) {
                        return m00Var;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    xk1.B1(obj);
                }
                return Boolean.valueOf(xk1.g(obj, "success"));
            }
        }
        l20Var = new l20(this, kzVar);
        l20 l20Var22 = l20Var;
        Object obj2 = l20Var22.f;
        m00 m00Var2 = m00.c;
        i3 = l20Var22.h;
        if (i3 != 0) {
        }
        return Boolean.valueOf(xk1.g(obj2, "success"));
    }
}
