package a;

import android.accessibilityservice.AccessibilityService;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.TextView;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.AccessibilitySceneMode;
import com.omarea.vtools.R;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class w31 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f671a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public w31() {
        String obj;
        String property;
        this.b = "thermalopenssl.h";
        this.c = "6bc1bee22e409f96e93d7e117393172a";
        this.d = "UTF-8";
        this.e = "AES";
        this.f = "AES/CBC/PKCS5Padding";
        this.f671a = false;
        try {
            property = System.getProperty("persist.vendor.aes_whitebox.encrypt");
        } catch (Exception unused) {
        }
        if (property != null && property.length() != 0) {
            obj = am1.E2(property).toString();
            if (!obj.equals("true") || obj.equals("1")) {
                this.f671a = true;
            }
            return;
        }
        f30 f30Var = f30.f142a;
        String M = f30.M("get-prop", "persist.vendor.aes_whitebox.encrypt", null);
        obj = xk1.g(M, "error") ? "" : am1.E2(M).toString();
        if (obj.equals("true")) {
        }
        this.f671a = true;
    }

    public w31(Activity activity, w60 w60Var, ta1 ta1Var) {
        xk1.A(activity, "context");
        xk1.A(w60Var, "exchangeHandler");
        xk1.A(ta1Var, "progressBarDialog");
        this.d = activity;
        this.e = w60Var;
        this.f = ta1Var;
        this.f671a = true;
        this.b = "https://www.paypal.me/duduski";
        this.c = "https://vtools.oss-cn-beijing.aliyuncs.com/";
        q30.K0(q30.b(za0.b), null, new ba0(this, null), 3);
    }

    public w31(Context context) {
        xk1.A(context, "context");
        AccessibilitySceneMode accessibilitySceneMode = Scene.f;
        context = accessibilitySceneMode != null ? accessibilitySceneMode : context;
        this.b = context;
        View inflate = LayoutInflater.from(context).inflate(R.layout.fw_logview, (ViewGroup) null);
        xk1.z(inflate, "from(mContext).inflate(R.layout.fw_logview, null)");
        this.c = inflate;
        View findViewById = inflate.findViewById(R.id.fw_logs);
        xk1.z(findViewById, "view.findViewById(R.id.fw_logs)");
        this.d = (TextView) findViewById;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.height = -1;
        layoutParams.width = -1;
        layoutParams.screenOrientation = -1;
        layoutParams.type = 2003;
        if (context instanceof AccessibilityService) {
            layoutParams.type = 2032;
        } else {
            layoutParams.type = 2038;
        }
        layoutParams.format = -3;
        layoutParams.x = 0;
        layoutParams.y = 0;
        layoutParams.flags = 56;
        if (Build.VERSION.SDK_INT >= 28) {
            layoutParams.layoutInDisplayCutoutMode = 1;
        }
        this.e = layoutParams;
        Object systemService = context.getSystemService("window");
        xk1.y(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.f = (WindowManager) systemService;
    }

    public static byte[] b() {
        byte[] bArr = new byte[16];
        for (int i = 0; i < 32; i += 2) {
            bArr[i / 2] = (byte) (Character.digit("6bc1bee22e409f96e93d7e117393172a".charAt(i + 1), 16) + (Character.digit("6bc1bee22e409f96e93d7e117393172a".charAt(i), 16) << 4));
        }
        return bArr;
    }

    public final void a(String str, z90 z90Var) {
        Object valueOf;
        long longVersionCode;
        int length = ga1.f().length();
        Object obj = this.d;
        if (length <= 0) {
            int i = w80.f674a;
            Activity activity = (Activity) obj;
            String string = activity.getString(R.string.user_sn_null);
            xk1.z(string, "context.getString(R.string.user_sn_null)");
            String string2 = activity.getString(R.string.user_sn_root);
            xk1.z(string2, "context.getString(R.string.user_sn_root)");
            nv1.a(activity, string, string2, null);
            return;
        }
        Activity activity2 = (Activity) obj;
        View inflate = LayoutInflater.from(activity2).inflate(R.layout.dialog_key_payment, (ViewGroup) null);
        WebView webView = (WebView) inflate.findViewById(R.id.payment_guide);
        final int i2 = 1;
        webView.getSettings().setJavaScriptEnabled(true);
        final int i3 = 0;
        PackageInfo packageInfo = webView.getContext().getPackageManager().getPackageInfo(webView.getContext().getPackageName(), 0);
        if (Build.VERSION.SDK_INT >= 28) {
            longVersionCode = packageInfo.getLongVersionCode();
            valueOf = Long.valueOf(longVersionCode);
        } else {
            valueOf = Integer.valueOf(packageInfo.versionCode);
        }
        String str2 = xk1.g(str, "paypal") ? "payment-guide-paypal.html" : xk1.g(str, "wechat") ? "payment-guide-wx.html" : "payment-guide.html";
        String str3 = str2 + "?t=" + ((System.currentTimeMillis() / 1000) / 60) + "&version=" + valueOf;
        String str4 = (!this.f671a || am1.d2(str3, "paypal")) ? (String) this.c : "file:///android_asset/addin/pay/";
        webView.setWebViewClient(new v2(1, this));
        webView.loadUrl(str4 + str3);
        int i4 = w80.f674a;
        final u80 m = nv1.m(activity2, inflate, true);
        View findViewById = inflate.findViewById(R.id.btn_confirm);
        findViewById.setOnClickListener(new j60(z90Var, 2));
        if (xk1.g(str, "paypal")) {
            findViewById.setVisibility(8);
        }
        if (xk1.g(str, "paypal")) {
            inflate.findViewById(R.id.btn_cancel).setOnClickListener(new View.OnClickListener(this) { // from class: a.aa0
                public final /* synthetic */ w31 d;

                {
                    this.d = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i5 = i3;
                    u80 u80Var = m;
                    w31 w31Var = this.d;
                    switch (i5) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            xk1.A(w31Var, "this$0");
                            Object obj2 = w31Var.d;
                            xk1.A(u80Var, "$d");
                            try {
                                Intent intent = new Intent("android.intent.action.SENDTO");
                                intent.setData(Uri.parse("mailto:1191634433@qq.com"));
                                intent.putExtra("android.intent.extra.SUBJECT", "Scene(Paypal)");
                                intent.putExtra("android.intent.extra.TEXT", "I have finished the payment, please send the activation to me as soon as possible.\nHere is my payment information:\nOrderID: XXXXXX\nTime: YYYY/MM/DD");
                                ((Activity) obj2).startActivity(Intent.createChooser(intent, "Send payment information"));
                            } catch (Exception unused) {
                                int i6 = w80.f674a;
                                nv1.H((Activity) obj2, "Failed to launch the mail app on your phone, Please send email to helloklf@outlook.com in the following format\n\nI have finished the payment, please send the activation to me as soon as possible.\nHere is my payment information:\nOrderID: XXXXXX\nTime: YYYY/MM/DD", null);
                            }
                            u80Var.a();
                            break;
                        default:
                            xk1.A(w31Var, "this$0");
                            xk1.A(u80Var, "$d");
                            new c70((Activity) w31Var.d, (w60) w31Var.e, (ta1) w31Var.f).c();
                            u80Var.a();
                            break;
                    }
                }
            });
        } else {
            inflate.findViewById(R.id.btn_cancel).setOnClickListener(new View.OnClickListener(this) { // from class: a.aa0
                public final /* synthetic */ w31 d;

                {
                    this.d = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i5 = i2;
                    u80 u80Var = m;
                    w31 w31Var = this.d;
                    switch (i5) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            xk1.A(w31Var, "this$0");
                            Object obj2 = w31Var.d;
                            xk1.A(u80Var, "$d");
                            try {
                                Intent intent = new Intent("android.intent.action.SENDTO");
                                intent.setData(Uri.parse("mailto:1191634433@qq.com"));
                                intent.putExtra("android.intent.extra.SUBJECT", "Scene(Paypal)");
                                intent.putExtra("android.intent.extra.TEXT", "I have finished the payment, please send the activation to me as soon as possible.\nHere is my payment information:\nOrderID: XXXXXX\nTime: YYYY/MM/DD");
                                ((Activity) obj2).startActivity(Intent.createChooser(intent, "Send payment information"));
                            } catch (Exception unused) {
                                int i6 = w80.f674a;
                                nv1.H((Activity) obj2, "Failed to launch the mail app on your phone, Please send email to helloklf@outlook.com in the following format\n\nI have finished the payment, please send the activation to me as soon as possible.\nHere is my payment information:\nOrderID: XXXXXX\nTime: YYYY/MM/DD", null);
                            }
                            u80Var.a();
                            break;
                        default:
                            xk1.A(w31Var, "this$0");
                            xk1.A(u80Var, "$d");
                            new c70((Activity) w31Var.d, (w60) w31Var.e, (ta1) w31Var.f).c();
                            u80Var.a();
                            break;
                    }
                }
            });
        }
    }

    public final void c(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addFlags(268435456);
            ((Activity) this.d).startActivity(intent);
        } catch (Exception unused) {
        }
    }

    public final void d() {
        View inflate = LayoutInflater.from((Activity) this.d).inflate(R.layout.dialog_key_payment_methods, (ViewGroup) null);
        final int i = 0;
        inflate.findViewById(R.id.pay_alipay).setOnClickListener(new View.OnClickListener(this) { // from class: a.y90
            public final /* synthetic */ w31 d;

            {
                this.d = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r4v2, types: [a.z90] */
            /* JADX WARN: Type inference failed for: r4v3, types: [a.z90] */
            /* JADX WARN: Type inference failed for: r4v4, types: [a.z90] */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = i;
                final w31 w31Var = this.d;
                switch (i2) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(w31Var, "this$0");
                        final int i3 = 0;
                        w31Var.a("alipay", new Runnable() { // from class: a.z90
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i4 = i3;
                                w31 w31Var2 = w31Var;
                                switch (i4) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        xk1.A(w31Var2, "this$0");
                                        n1 n1Var = new n1((Activity) w31Var2.d, 12);
                                        try {
                                            FutureTask futureTask = new FutureTask(new bi1(new ji1(n1Var.b), 2));
                                            q30.K0(q30.b(za0.b), null, new gi1(futureTask, null), 3);
                                            String str = (String) futureTask.get(5L, TimeUnit.SECONDS);
                                            if (str != null && str.length() != 0) {
                                                n1Var.j(str);
                                                break;
                                            }
                                        } catch (Exception unused) {
                                            return;
                                        }
                                        break;
                                    case 1:
                                        xk1.A(w31Var2, "this$0");
                                        q30.K0(q30.b(za0.b), null, new da0(w31Var2, null), 3);
                                        break;
                                    default:
                                        xk1.A(w31Var2, "this$0");
                                        ((Activity) w31Var2.d).startActivity(new Intent("android.intent.action.VIEW", Uri.parse((String) w31Var2.b)));
                                        break;
                                }
                            }
                        });
                        break;
                    case 1:
                        xk1.A(w31Var, "this$0");
                        final int i4 = 1;
                        w31Var.a("wechat", new Runnable() { // from class: a.z90
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i42 = i4;
                                w31 w31Var2 = w31Var;
                                switch (i42) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        xk1.A(w31Var2, "this$0");
                                        n1 n1Var = new n1((Activity) w31Var2.d, 12);
                                        try {
                                            FutureTask futureTask = new FutureTask(new bi1(new ji1(n1Var.b), 2));
                                            q30.K0(q30.b(za0.b), null, new gi1(futureTask, null), 3);
                                            String str = (String) futureTask.get(5L, TimeUnit.SECONDS);
                                            if (str != null && str.length() != 0) {
                                                n1Var.j(str);
                                                break;
                                            }
                                        } catch (Exception unused) {
                                            return;
                                        }
                                        break;
                                    case 1:
                                        xk1.A(w31Var2, "this$0");
                                        q30.K0(q30.b(za0.b), null, new da0(w31Var2, null), 3);
                                        break;
                                    default:
                                        xk1.A(w31Var2, "this$0");
                                        ((Activity) w31Var2.d).startActivity(new Intent("android.intent.action.VIEW", Uri.parse((String) w31Var2.b)));
                                        break;
                                }
                            }
                        });
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        xk1.A(w31Var, "this$0");
                        final int i5 = 2;
                        w31Var.a("paypal", new Runnable() { // from class: a.z90
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i42 = i5;
                                w31 w31Var2 = w31Var;
                                switch (i42) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        xk1.A(w31Var2, "this$0");
                                        n1 n1Var = new n1((Activity) w31Var2.d, 12);
                                        try {
                                            FutureTask futureTask = new FutureTask(new bi1(new ji1(n1Var.b), 2));
                                            q30.K0(q30.b(za0.b), null, new gi1(futureTask, null), 3);
                                            String str = (String) futureTask.get(5L, TimeUnit.SECONDS);
                                            if (str != null && str.length() != 0) {
                                                n1Var.j(str);
                                                break;
                                            }
                                        } catch (Exception unused) {
                                            return;
                                        }
                                        break;
                                    case 1:
                                        xk1.A(w31Var2, "this$0");
                                        q30.K0(q30.b(za0.b), null, new da0(w31Var2, null), 3);
                                        break;
                                    default:
                                        xk1.A(w31Var2, "this$0");
                                        ((Activity) w31Var2.d).startActivity(new Intent("android.intent.action.VIEW", Uri.parse((String) w31Var2.b)));
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        xk1.A(w31Var, "this$0");
                        w31Var.c("https://play.google.com/store/apps/details?id=" + ((Activity) w31Var.d).getPackageName());
                        break;
                }
            }
        });
        final int i2 = 1;
        inflate.findViewById(R.id.pay_wxpay).setOnClickListener(new View.OnClickListener(this) { // from class: a.y90
            public final /* synthetic */ w31 d;

            {
                this.d = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r4v2, types: [a.z90] */
            /* JADX WARN: Type inference failed for: r4v3, types: [a.z90] */
            /* JADX WARN: Type inference failed for: r4v4, types: [a.z90] */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i22 = i2;
                final w31 w31Var = this.d;
                switch (i22) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(w31Var, "this$0");
                        final int i3 = 0;
                        w31Var.a("alipay", new Runnable() { // from class: a.z90
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i42 = i3;
                                w31 w31Var2 = w31Var;
                                switch (i42) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        xk1.A(w31Var2, "this$0");
                                        n1 n1Var = new n1((Activity) w31Var2.d, 12);
                                        try {
                                            FutureTask futureTask = new FutureTask(new bi1(new ji1(n1Var.b), 2));
                                            q30.K0(q30.b(za0.b), null, new gi1(futureTask, null), 3);
                                            String str = (String) futureTask.get(5L, TimeUnit.SECONDS);
                                            if (str != null && str.length() != 0) {
                                                n1Var.j(str);
                                                break;
                                            }
                                        } catch (Exception unused) {
                                            return;
                                        }
                                        break;
                                    case 1:
                                        xk1.A(w31Var2, "this$0");
                                        q30.K0(q30.b(za0.b), null, new da0(w31Var2, null), 3);
                                        break;
                                    default:
                                        xk1.A(w31Var2, "this$0");
                                        ((Activity) w31Var2.d).startActivity(new Intent("android.intent.action.VIEW", Uri.parse((String) w31Var2.b)));
                                        break;
                                }
                            }
                        });
                        break;
                    case 1:
                        xk1.A(w31Var, "this$0");
                        final int i4 = 1;
                        w31Var.a("wechat", new Runnable() { // from class: a.z90
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i42 = i4;
                                w31 w31Var2 = w31Var;
                                switch (i42) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        xk1.A(w31Var2, "this$0");
                                        n1 n1Var = new n1((Activity) w31Var2.d, 12);
                                        try {
                                            FutureTask futureTask = new FutureTask(new bi1(new ji1(n1Var.b), 2));
                                            q30.K0(q30.b(za0.b), null, new gi1(futureTask, null), 3);
                                            String str = (String) futureTask.get(5L, TimeUnit.SECONDS);
                                            if (str != null && str.length() != 0) {
                                                n1Var.j(str);
                                                break;
                                            }
                                        } catch (Exception unused) {
                                            return;
                                        }
                                        break;
                                    case 1:
                                        xk1.A(w31Var2, "this$0");
                                        q30.K0(q30.b(za0.b), null, new da0(w31Var2, null), 3);
                                        break;
                                    default:
                                        xk1.A(w31Var2, "this$0");
                                        ((Activity) w31Var2.d).startActivity(new Intent("android.intent.action.VIEW", Uri.parse((String) w31Var2.b)));
                                        break;
                                }
                            }
                        });
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        xk1.A(w31Var, "this$0");
                        final int i5 = 2;
                        w31Var.a("paypal", new Runnable() { // from class: a.z90
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i42 = i5;
                                w31 w31Var2 = w31Var;
                                switch (i42) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        xk1.A(w31Var2, "this$0");
                                        n1 n1Var = new n1((Activity) w31Var2.d, 12);
                                        try {
                                            FutureTask futureTask = new FutureTask(new bi1(new ji1(n1Var.b), 2));
                                            q30.K0(q30.b(za0.b), null, new gi1(futureTask, null), 3);
                                            String str = (String) futureTask.get(5L, TimeUnit.SECONDS);
                                            if (str != null && str.length() != 0) {
                                                n1Var.j(str);
                                                break;
                                            }
                                        } catch (Exception unused) {
                                            return;
                                        }
                                        break;
                                    case 1:
                                        xk1.A(w31Var2, "this$0");
                                        q30.K0(q30.b(za0.b), null, new da0(w31Var2, null), 3);
                                        break;
                                    default:
                                        xk1.A(w31Var2, "this$0");
                                        ((Activity) w31Var2.d).startActivity(new Intent("android.intent.action.VIEW", Uri.parse((String) w31Var2.b)));
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        xk1.A(w31Var, "this$0");
                        w31Var.c("https://play.google.com/store/apps/details?id=" + ((Activity) w31Var.d).getPackageName());
                        break;
                }
            }
        });
        final int i3 = 2;
        inflate.findViewById(R.id.pay_paypal).setOnClickListener(new View.OnClickListener(this) { // from class: a.y90
            public final /* synthetic */ w31 d;

            {
                this.d = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r4v2, types: [a.z90] */
            /* JADX WARN: Type inference failed for: r4v3, types: [a.z90] */
            /* JADX WARN: Type inference failed for: r4v4, types: [a.z90] */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i22 = i3;
                final w31 w31Var = this.d;
                switch (i22) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(w31Var, "this$0");
                        final int i32 = 0;
                        w31Var.a("alipay", new Runnable() { // from class: a.z90
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i42 = i32;
                                w31 w31Var2 = w31Var;
                                switch (i42) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        xk1.A(w31Var2, "this$0");
                                        n1 n1Var = new n1((Activity) w31Var2.d, 12);
                                        try {
                                            FutureTask futureTask = new FutureTask(new bi1(new ji1(n1Var.b), 2));
                                            q30.K0(q30.b(za0.b), null, new gi1(futureTask, null), 3);
                                            String str = (String) futureTask.get(5L, TimeUnit.SECONDS);
                                            if (str != null && str.length() != 0) {
                                                n1Var.j(str);
                                                break;
                                            }
                                        } catch (Exception unused) {
                                            return;
                                        }
                                        break;
                                    case 1:
                                        xk1.A(w31Var2, "this$0");
                                        q30.K0(q30.b(za0.b), null, new da0(w31Var2, null), 3);
                                        break;
                                    default:
                                        xk1.A(w31Var2, "this$0");
                                        ((Activity) w31Var2.d).startActivity(new Intent("android.intent.action.VIEW", Uri.parse((String) w31Var2.b)));
                                        break;
                                }
                            }
                        });
                        break;
                    case 1:
                        xk1.A(w31Var, "this$0");
                        final int i4 = 1;
                        w31Var.a("wechat", new Runnable() { // from class: a.z90
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i42 = i4;
                                w31 w31Var2 = w31Var;
                                switch (i42) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        xk1.A(w31Var2, "this$0");
                                        n1 n1Var = new n1((Activity) w31Var2.d, 12);
                                        try {
                                            FutureTask futureTask = new FutureTask(new bi1(new ji1(n1Var.b), 2));
                                            q30.K0(q30.b(za0.b), null, new gi1(futureTask, null), 3);
                                            String str = (String) futureTask.get(5L, TimeUnit.SECONDS);
                                            if (str != null && str.length() != 0) {
                                                n1Var.j(str);
                                                break;
                                            }
                                        } catch (Exception unused) {
                                            return;
                                        }
                                        break;
                                    case 1:
                                        xk1.A(w31Var2, "this$0");
                                        q30.K0(q30.b(za0.b), null, new da0(w31Var2, null), 3);
                                        break;
                                    default:
                                        xk1.A(w31Var2, "this$0");
                                        ((Activity) w31Var2.d).startActivity(new Intent("android.intent.action.VIEW", Uri.parse((String) w31Var2.b)));
                                        break;
                                }
                            }
                        });
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        xk1.A(w31Var, "this$0");
                        final int i5 = 2;
                        w31Var.a("paypal", new Runnable() { // from class: a.z90
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i42 = i5;
                                w31 w31Var2 = w31Var;
                                switch (i42) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        xk1.A(w31Var2, "this$0");
                                        n1 n1Var = new n1((Activity) w31Var2.d, 12);
                                        try {
                                            FutureTask futureTask = new FutureTask(new bi1(new ji1(n1Var.b), 2));
                                            q30.K0(q30.b(za0.b), null, new gi1(futureTask, null), 3);
                                            String str = (String) futureTask.get(5L, TimeUnit.SECONDS);
                                            if (str != null && str.length() != 0) {
                                                n1Var.j(str);
                                                break;
                                            }
                                        } catch (Exception unused) {
                                            return;
                                        }
                                        break;
                                    case 1:
                                        xk1.A(w31Var2, "this$0");
                                        q30.K0(q30.b(za0.b), null, new da0(w31Var2, null), 3);
                                        break;
                                    default:
                                        xk1.A(w31Var2, "this$0");
                                        ((Activity) w31Var2.d).startActivity(new Intent("android.intent.action.VIEW", Uri.parse((String) w31Var2.b)));
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        xk1.A(w31Var, "this$0");
                        w31Var.c("https://play.google.com/store/apps/details?id=" + ((Activity) w31Var.d).getPackageName());
                        break;
                }
            }
        });
        final int i4 = 3;
        inflate.findViewById(R.id.pay_google).setOnClickListener(new View.OnClickListener(this) { // from class: a.y90
            public final /* synthetic */ w31 d;

            {
                this.d = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r4v2, types: [a.z90] */
            /* JADX WARN: Type inference failed for: r4v3, types: [a.z90] */
            /* JADX WARN: Type inference failed for: r4v4, types: [a.z90] */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i22 = i4;
                final w31 w31Var = this.d;
                switch (i22) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(w31Var, "this$0");
                        final int i32 = 0;
                        w31Var.a("alipay", new Runnable() { // from class: a.z90
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i42 = i32;
                                w31 w31Var2 = w31Var;
                                switch (i42) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        xk1.A(w31Var2, "this$0");
                                        n1 n1Var = new n1((Activity) w31Var2.d, 12);
                                        try {
                                            FutureTask futureTask = new FutureTask(new bi1(new ji1(n1Var.b), 2));
                                            q30.K0(q30.b(za0.b), null, new gi1(futureTask, null), 3);
                                            String str = (String) futureTask.get(5L, TimeUnit.SECONDS);
                                            if (str != null && str.length() != 0) {
                                                n1Var.j(str);
                                                break;
                                            }
                                        } catch (Exception unused) {
                                            return;
                                        }
                                        break;
                                    case 1:
                                        xk1.A(w31Var2, "this$0");
                                        q30.K0(q30.b(za0.b), null, new da0(w31Var2, null), 3);
                                        break;
                                    default:
                                        xk1.A(w31Var2, "this$0");
                                        ((Activity) w31Var2.d).startActivity(new Intent("android.intent.action.VIEW", Uri.parse((String) w31Var2.b)));
                                        break;
                                }
                            }
                        });
                        break;
                    case 1:
                        xk1.A(w31Var, "this$0");
                        final int i42 = 1;
                        w31Var.a("wechat", new Runnable() { // from class: a.z90
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i422 = i42;
                                w31 w31Var2 = w31Var;
                                switch (i422) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        xk1.A(w31Var2, "this$0");
                                        n1 n1Var = new n1((Activity) w31Var2.d, 12);
                                        try {
                                            FutureTask futureTask = new FutureTask(new bi1(new ji1(n1Var.b), 2));
                                            q30.K0(q30.b(za0.b), null, new gi1(futureTask, null), 3);
                                            String str = (String) futureTask.get(5L, TimeUnit.SECONDS);
                                            if (str != null && str.length() != 0) {
                                                n1Var.j(str);
                                                break;
                                            }
                                        } catch (Exception unused) {
                                            return;
                                        }
                                        break;
                                    case 1:
                                        xk1.A(w31Var2, "this$0");
                                        q30.K0(q30.b(za0.b), null, new da0(w31Var2, null), 3);
                                        break;
                                    default:
                                        xk1.A(w31Var2, "this$0");
                                        ((Activity) w31Var2.d).startActivity(new Intent("android.intent.action.VIEW", Uri.parse((String) w31Var2.b)));
                                        break;
                                }
                            }
                        });
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        xk1.A(w31Var, "this$0");
                        final int i5 = 2;
                        w31Var.a("paypal", new Runnable() { // from class: a.z90
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i422 = i5;
                                w31 w31Var2 = w31Var;
                                switch (i422) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        xk1.A(w31Var2, "this$0");
                                        n1 n1Var = new n1((Activity) w31Var2.d, 12);
                                        try {
                                            FutureTask futureTask = new FutureTask(new bi1(new ji1(n1Var.b), 2));
                                            q30.K0(q30.b(za0.b), null, new gi1(futureTask, null), 3);
                                            String str = (String) futureTask.get(5L, TimeUnit.SECONDS);
                                            if (str != null && str.length() != 0) {
                                                n1Var.j(str);
                                                break;
                                            }
                                        } catch (Exception unused) {
                                            return;
                                        }
                                        break;
                                    case 1:
                                        xk1.A(w31Var2, "this$0");
                                        q30.K0(q30.b(za0.b), null, new da0(w31Var2, null), 3);
                                        break;
                                    default:
                                        xk1.A(w31Var2, "this$0");
                                        ((Activity) w31Var2.d).startActivity(new Intent("android.intent.action.VIEW", Uri.parse((String) w31Var2.b)));
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        xk1.A(w31Var, "this$0");
                        w31Var.c("https://play.google.com/store/apps/details?id=" + ((Activity) w31Var.d).getPackageName());
                        break;
                }
            }
        });
        q30.K0(q30.b(za0.b), null, new fa0(this, inflate, null), 3);
    }

    public final void e(String str) {
        if (!this.f671a) {
            ((WindowManager) this.f).addView((View) this.c, (WindowManager.LayoutParams) this.e);
            this.f671a = true;
        }
        ((TextView) this.d).post(new zb(this, str, 20));
    }
}
