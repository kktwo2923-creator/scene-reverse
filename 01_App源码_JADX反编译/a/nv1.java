package a;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Application;
import android.app.UiModeManager;
import android.content.ContentUris;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.SystemClock;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.text.Editable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.material.tabs.TabLayout;
import com.omarea.Scene;
import com.omarea.krscript.model.ActionParamInfo;
import com.omarea.krscript.model.ClickableNode;
import com.omarea.krscript.model.RunnableNode;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class nv1 {
    public static Field b;
    public static boolean c;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f422a;

    public /* synthetic */ nv1(int i) {
        this.f422a = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nv1(int i, int i2) {
        this(2);
        this.f422a = i;
        switch (i) {
            case 3:
                this(3);
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
            case 12:
            case 13:
            case 14:
            case 24:
            case 25:
            case 27:
            default:
                break;
            case 5:
                this(5);
                break;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                this(6);
                break;
            case 7:
                this(7);
                break;
            case 8:
                this(8);
                break;
            case 9:
                this(9);
                break;
            case 10:
                this(10);
                break;
            case 11:
                this(11);
                break;
            case 15:
                this(15);
                break;
            case 16:
                this(16);
                break;
            case 17:
                this(17);
                break;
            case 18:
                this(18);
                break;
            case 19:
                this(19);
                break;
            case 20:
                this(20);
                break;
            case 21:
                this(21);
                break;
            case 22:
                this(22);
                break;
            case 23:
                this(23);
                break;
            case 26:
                this(26);
                break;
            case 28:
                this(28);
                break;
            case 29:
                this(29);
                break;
        }
    }

    public static int A(ActionParamInfo actionParamInfo, ArrayList arrayList) {
        xk1.A(actionParamInfo, "actionParamInfo");
        ArrayList arrayList2 = new ArrayList();
        if (actionParamInfo.getValueFromShell() != null) {
            String valueFromShell = actionParamInfo.getValueFromShell();
            xk1.x(valueFromShell);
            arrayList2.add(valueFromShell);
        }
        if (actionParamInfo.getValue() != null) {
            String value = actionParamInfo.getValue();
            xk1.x(value);
            arrayList2.add(value);
        }
        if (arrayList2.size() <= 0) {
            return -1;
        }
        int size = arrayList2.size();
        int i = -1;
        for (int i2 = 0; i2 < size; i2++) {
            Iterator it = arrayList.iterator();
            int i3 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (xk1.g(((mj1) it.next()).c, arrayList2.get(i2))) {
                    i = i3;
                    break;
                }
                i3++;
            }
            if (i > -1) {
                break;
            }
        }
        return i;
    }

    public static ArrayList B(ActionParamInfo actionParamInfo) {
        xk1.A(actionParamInfo, "actionParamInfo");
        String valueFromShell = actionParamInfo.getValueFromShell() != null ? actionParamInfo.getValueFromShell() : actionParamInfo.getValue();
        int i = 0;
        ArrayList Q2 = valueFromShell != null ? ww.Q2(am1.w2(valueFromShell, new String[]{actionParamInfo.getSeparator()}, 0, 6)) : null;
        if (Q2 != null && xk1.g(actionParamInfo.getSeparator(), "\n")) {
            for (Object obj : Q2) {
                int i2 = i + 1;
                if (i < 0) {
                    xk1.A1();
                    throw null;
                }
                Q2.set(i, am1.t2((String) obj, "\r", ""));
                i = i2;
            }
        }
        return Q2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x00ec, code lost:
    
        if (r5.createNewFile() == false) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String C(Context context, Uri uri) {
        File file;
        String str;
        BufferedOutputStream bufferedOutputStream;
        Uri uri2 = null;
        InputStream inputStream = null;
        InputStream inputStream2 = null;
        if (DocumentsContract.isDocumentUri(context, uri)) {
            if ("com.android.externalstorage.documents".equals(uri.getAuthority())) {
                String[] split = DocumentsContract.getDocumentId(uri).split(":");
                if ("primary".equalsIgnoreCase(split[0])) {
                    return Environment.getExternalStorageDirectory() + "/" + split[1];
                }
            } else {
                if ("com.android.providers.downloads.documents".equals(uri.getAuthority())) {
                    String documentId = DocumentsContract.getDocumentId(uri);
                    Pattern compile = Pattern.compile("^[0-9]{1,}");
                    xk1.z(compile, "compile(pattern)");
                    xk1.A(documentId, "input");
                    if (compile.matcher(documentId).matches()) {
                        return x(context, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.parseLong(documentId)), null, null);
                    }
                    String z = z(context, uri);
                    File file2 = new File(context.getCacheDir(), "documents");
                    if (!file2.exists()) {
                        file2.mkdirs();
                    }
                    if (z != null) {
                        file = new File(file2, z);
                        if (file.exists()) {
                            int lastIndexOf = z.lastIndexOf(46);
                            if (lastIndexOf > 0) {
                                String substring = z.substring(0, lastIndexOf);
                                str = z.substring(lastIndexOf);
                                z = substring;
                            } else {
                                str = "";
                            }
                            int i = 0;
                            while (file.exists()) {
                                i++;
                                file = new File(file2, z + '(' + i + ')' + str);
                            }
                        }
                    }
                    file = null;
                    if (file == null) {
                        return null;
                    }
                    String absolutePath = file.getAbsolutePath();
                    try {
                        try {
                            InputStream openInputStream = context.getContentResolver().openInputStream(uri);
                            try {
                                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(absolutePath, false));
                                try {
                                    byte[] bArr = new byte[1024];
                                    openInputStream.read(bArr);
                                    do {
                                        bufferedOutputStream.write(bArr);
                                    } while (openInputStream.read(bArr) != -1);
                                    openInputStream.close();
                                    bufferedOutputStream.close();
                                } catch (IOException unused) {
                                    inputStream = openInputStream;
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    if (bufferedOutputStream != null) {
                                        bufferedOutputStream.close();
                                    }
                                    return absolutePath;
                                } catch (Throwable th) {
                                    th = th;
                                    inputStream2 = openInputStream;
                                    if (inputStream2 != null) {
                                        try {
                                            inputStream2.close();
                                        } catch (IOException e) {
                                            e.printStackTrace();
                                            throw th;
                                        }
                                    }
                                    if (bufferedOutputStream != null) {
                                        bufferedOutputStream.close();
                                    }
                                    throw th;
                                }
                            } catch (IOException unused2) {
                                bufferedOutputStream = null;
                            } catch (Throwable th2) {
                                th = th2;
                                bufferedOutputStream = null;
                            }
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                    } catch (IOException unused3) {
                        bufferedOutputStream = null;
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedOutputStream = null;
                    }
                    return absolutePath;
                }
                if ("com.android.providers.media.documents".equals(uri.getAuthority())) {
                    String[] split2 = DocumentsContract.getDocumentId(uri).split(":");
                    String str2 = split2[0];
                    if ("image".equals(str2)) {
                        uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                    } else if ("video".equals(str2)) {
                        uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                    } else if ("audio".equals(str2)) {
                        uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                    }
                    return x(context, uri2, "_id=?", new String[]{split2[1]});
                }
            }
        } else {
            if ("content".equalsIgnoreCase(uri.getScheme())) {
                return "com.google.android.apps.photos.content".equals(uri.getAuthority()) ? uri.getLastPathSegment() : x(context, uri, null, null);
            }
            if ("file".equalsIgnoreCase(uri.getScheme())) {
                return uri.getPath();
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0033, code lost:
    
        if (r3 >= r2) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
    
        r4 = java.lang.Integer.toHexString(r7[r3] & 255);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0042, code lost:
    
        if (r4.length() >= 2) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0044, code lost:
    
        r1.append(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004a, code lost:
    
        r1.append(r4);
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:?, code lost:
    
        return r1.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        r7 = java.security.MessageDigest.getInstance("MD5");
        r7.update(r2);
        r7 = r7.digest();
        r1 = new java.lang.StringBuilder();
        r2 = r7.length;
        r3 = 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String D(Context context, String str) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 64);
            int i = 0;
            byte[] bArr = null;
            while (true) {
                Signature[] signatureArr = packageInfo.signatures;
                if (i >= signatureArr.length || (bArr = signatureArr[i].toByteArray()) != null) {
                    try {
                        break;
                    } catch (Exception e) {
                        e.printStackTrace();
                        return null;
                    }
                }
                i++;
            }
        } catch (Exception unused) {
            return "";
        }
    }

    public static SharedPreferences E() {
        Object a2 = Scene.k.a();
        xk1.z(a2, "<get-spf>(...)");
        return (SharedPreferences) a2;
    }

    public static String F(String str, String str2) {
        xk1.A(str, "key");
        return E().getString(str, str2);
    }

    public static u80 G(Context context, String str, CharSequence charSequence, Runnable runnable) {
        xk1.A(context, "context");
        xk1.A(str, "title");
        xk1.A(charSequence, "message");
        View inflate = LayoutInflater.from(context).inflate(R.layout.dialog_help_info, (ViewGroup) null);
        View findViewById = inflate.findViewById(R.id.confirm_title);
        xk1.x(findViewById);
        TextView textView = (TextView) findViewById;
        int i = 0;
        if (str.length() > 0) {
            textView.setText(str);
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        View findViewById2 = inflate.findViewById(R.id.confirm_message);
        xk1.x(findViewById2);
        TextView textView2 = (TextView) findViewById2;
        if (charSequence.length() > 0) {
            textView2.setText(charSequence);
            textView2.setVisibility(0);
        } else {
            textView2.setVisibility(8);
        }
        u80 m = m(context, inflate, runnable == null);
        View findViewById3 = inflate.findViewById(R.id.btn_confirm);
        xk1.x(findViewById3);
        if (runnable != null) {
            m.b.add(new o80(i, runnable));
        }
        findViewById3.setOnClickListener(new p80(m, i));
        return m;
    }

    public static u80 H(Context context, String str, Runnable runnable) {
        xk1.A(context, "context");
        String string = context.getString(R.string.help_title);
        xk1.z(string, "context.getString(R.string.help_title)");
        return G(context, string, str, runnable);
    }

    public static void I(Context context, String str, String str2, String str3, wr0 wr0Var) {
        int i = w80.f674a;
        xk1.A(context, "context");
        xk1.A(str3, "initialValue");
        Runnable runnable = null;
        View v = v(context, R.layout.dialog_confirm_input, str, str2, null);
        EditText editText = (EditText) v.findViewById(R.id.input);
        editText.setText(str3);
        Editable text = editText.getText();
        int i2 = 0;
        editText.setSelection(text != null ? text.length() : 0);
        u80 m = m(context, v, true);
        v.findViewById(R.id.btn_cancel).setOnClickListener(new n80(m, runnable, i2));
        v.findViewById(R.id.btn_confirm).setOnClickListener(new vh(wr0Var, editText, m, 3));
        Window window = m.f609a.getWindow();
        if (window != null) {
            window.setSoftInputMode(37);
        }
        editText.setFocusable(true);
        editText.setFocusableInTouchMode(true);
        editText.requestFocus();
        lx lxVar = new lx(9, editText);
        if (editText.hasWindowFocus()) {
            editText.post(lxVar);
        } else {
            editText.getViewTreeObserver().addOnWindowFocusChangeListener(new r80(editText, lxVar));
        }
    }

    public static Drawable J(Context context, ClickableNode clickableNode, boolean z) {
        if (clickableNode.getLogoPath().length() != 0) {
            String pageConfigDir = clickableNode.getPageConfigDir();
            xk1.z(pageConfigDir, "clickableNode.pageConfigDir");
            InputStream t = new hm1(9, context, pageConfigDir).t(clickableNode.getLogoPath());
            if (t != null) {
                Bitmap decodeStream = BitmapFactory.decodeStream(t);
                xk1.z(decodeStream, "decodeStream(this)");
                return new BitmapDrawable(decodeStream);
            }
        }
        if (clickableNode.getIconPath().length() != 0) {
            String pageConfigDir2 = clickableNode.getPageConfigDir();
            xk1.z(pageConfigDir2, "clickableNode.pageConfigDir");
            InputStream t2 = new hm1(9, context, pageConfigDir2).t(clickableNode.getIconPath());
            if (t2 != null) {
                Bitmap decodeStream2 = BitmapFactory.decodeStream(t2);
                xk1.z(decodeStream2, "decodeStream(this)");
                return new BitmapDrawable(decodeStream2);
            }
        }
        if (!z) {
            return null;
        }
        Drawable drawable = context.getDrawable(R.drawable.kr_shortcut_logo);
        xk1.x(drawable);
        return drawable;
    }

    public static v80 K(Context context, String str) {
        xk1.A(context, "context");
        View inflate = LayoutInflater.from(context).inflate(R.layout.dialog_loading, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.dialog_text);
        if (str != null) {
            textView.setText(str);
        }
        u80 m = m(context, inflate, false);
        xk1.z(textView, "textView");
        return new v80(m, textView);
    }

    public static u80 L(Context context, int i, String str, String str2, Runnable runnable, Runnable runnable2) {
        View v = v(context, i, str, str2, null);
        int i2 = 1;
        u80 m = m(context, v, true);
        View findViewById = v.findViewById(R.id.btn_cancel);
        if (findViewById != null) {
            findViewById.setOnClickListener(new n80(m, runnable2, i2));
        }
        View findViewById2 = v.findViewById(R.id.btn_confirm);
        if (findViewById2 != null) {
            findViewById2.setOnClickListener(new n80(m, runnable, 2));
        }
        return m;
    }

    public static void M(Runnable runnable) {
        xk1.A(runnable, "runnable");
        Scene.g.post(runnable);
    }

    public static void N(Bitmap bitmap, String str, Boolean bool) {
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
        try {
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.exists()) {
                parentFile.mkdirs();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            if (bool.booleanValue()) {
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            } else {
                bitmap.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream);
            }
            fileOutputStream.close();
            System.out.println("----------save success-------------------");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void O(String str, boolean z) {
        E().edit().putBoolean(str, z).apply();
    }

    public static void P(String str, String str2) {
        xk1.A(str, "key");
        if (str2 == null) {
            E().edit().remove(str).apply();
        } else {
            E().edit().putString(str, str2).apply();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void R(Window window, Activity activity) {
        Bitmap bitmap;
        xk1.A(activity, "bgActivity");
        boolean z = (activity.getWindow().getAttributes().flags & 1048576) != 0;
        Bitmap bitmap2 = null;
        if (!z) {
            View decorView = activity.getWindow().getDecorView();
            if (decorView.getWidth() > 0 && decorView.getHeight() > 0) {
                try {
                    bitmap = Bitmap.createBitmap(Math.max(1, Math.round(decorView.getWidth() * 0.1f)), Math.max(1, Math.round(decorView.getHeight() * 0.1f)), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(bitmap);
                    canvas.scale(0.1f, 0.1f);
                    decorView.draw(canvas);
                    if (bitmap != null) {
                        try {
                            Bitmap Z = xk1.Z(bitmap, 8, true);
                            if (Z == null) {
                                bitmap.recycle();
                            } else {
                                Bitmap h0 = xk1.h0(Z);
                                if (h0 == null) {
                                    bitmap.recycle();
                                } else {
                                    bitmap.recycle();
                                    Matrix matrix = new Matrix();
                                    matrix.postScale(4.0f, 4.0f);
                                    Bitmap createBitmap = Bitmap.createBitmap(h0, 0, 0, h0.getWidth(), h0.getHeight(), matrix, true);
                                    h0.recycle();
                                    bitmap2 = createBitmap;
                                }
                            }
                        } catch (Exception unused) {
                            if (bitmap != null) {
                                bitmap.recycle();
                            }
                            if (bitmap2 == null) {
                            }
                        }
                    }
                } catch (Exception unused2) {
                    bitmap = null;
                }
            }
        }
        if (bitmap2 == null) {
            window.setBackgroundDrawable(new BitmapDrawable(activity.getResources(), bitmap2));
            return;
        }
        try {
            int i = w80.f674a;
            TypedArray obtainStyledAttributes = activity.obtainStyledAttributes(new int[]{android.R.attr.background});
            xk1.z(obtainStyledAttributes, "context.obtainStyledAttributes(attrsArray)");
            int color = obtainStyledAttributes.getColor(0, 0);
            obtainStyledAttributes.recycle();
            if (color != 0) {
                window.setBackgroundDrawable(new ColorDrawable(color));
                return;
            }
            if (window.isFloating()) {
                window.setBackgroundDrawable(new ColorDrawable(color));
                window.setDimAmount(0.9f);
                return;
            }
            if (!z) {
                Context context = window.getContext();
                xk1.z(context, "context");
                if ((context.getResources().getConfiguration().uiMode & 48) != 32) {
                    int i2 = an.d;
                    if (i2 == -100 || i2 == -1) {
                        Object systemService = context.getSystemService("uimode");
                        xk1.y(systemService, "null cannot be cast to non-null type android.app.UiModeManager");
                        if (((UiModeManager) systemService).getNightMode() == 2) {
                        }
                        window.setBackgroundDrawable(new ColorDrawable(Color.argb(255, 245, 245, 245)));
                        return;
                    }
                    if (i2 != 2) {
                        window.setBackgroundDrawable(new ColorDrawable(Color.argb(255, 245, 245, 245)));
                        return;
                    }
                }
            }
            window.setBackgroundDrawable(new ColorDrawable(Color.argb(255, 18, 18, 18)));
        } catch (Exception unused3) {
            window.setBackgroundDrawable(new ColorDrawable(Color.argb(255, 245, 245, 245)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void S(final ImageView imageView, SpannableString spannableString, CharSequence charSequence) {
        SpannableString spannableString2;
        if (spannableString.length() == 0) {
            return;
        }
        Long l = (Long) jq1.b.get(imageView);
        if (l == null) {
            l = 0L;
        }
        if (SystemClock.uptimeMillis() - l.longValue() < 200) {
            return;
        }
        Context context = imageView.getContext();
        View inflate = LayoutInflater.from(context).inflate(R.layout.view_tooltip, (ViewGroup) null);
        xk1.y(inflate, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) inflate;
        int i = 1;
        if (charSequence == null || charSequence.length() == 0) {
            spannableString2 = spannableString;
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.setSpan(new StyleSpan(1), 0, charSequence.length(), 33);
            spannableStringBuilder.append((CharSequence) "\n");
            spannableStringBuilder.append((CharSequence) spannableString);
            spannableString2 = spannableStringBuilder;
        }
        textView.setText(spannableString2);
        textView.setClipToOutline(true);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int p = p(imageView, 320);
        int p2 = displayMetrics.widthPixels - p(imageView, 32);
        if (p > p2) {
            p = p2;
        }
        textView.measure(View.MeasureSpec.makeMeasureSpec(p, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(p(imageView, 320), Integer.MIN_VALUE));
        int measuredWidth = textView.getMeasuredWidth();
        int measuredHeight = textView.getMeasuredHeight();
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int width = (imageView.getWidth() / 2) + iArr[0];
        int p3 = p(imageView, 16);
        int i2 = width - (measuredWidth / 2);
        int i3 = (displayMetrics.widthPixels - p3) - measuredWidth;
        if (i3 < p3) {
            i3 = p3;
        }
        int F = xk1.F(i2, p3, i3);
        int height = (displayMetrics.heightPixels - iArr[1]) - imageView.getHeight();
        boolean z = height < measuredHeight && iArr[1] > height;
        int p4 = p(imageView, 14);
        int p5 = p(imageView, 7);
        int p6 = p(imageView, 1);
        int p7 = (p6 + p5) - p(imageView, 2);
        PopupWindow popupWindow = new PopupWindow((View) textView, measuredWidth, measuredHeight, false);
        popupWindow.setElevation(p(imageView, 8));
        Object obj = gz.f201a;
        popupWindow.setBackgroundDrawable(ez.b(context, R.drawable.select_popup_bg));
        popupWindow.setOutsideTouchable(true);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.tooltip_arrow);
        TypedValue typedValue = new TypedValue();
        imageView.getContext().getTheme().resolveAttribute(R.attr.cardBg, typedValue, true);
        imageView2.setColorFilter(typedValue.data);
        if (z) {
            imageView2.setRotation(180.0f);
        }
        final PopupWindow popupWindow2 = new PopupWindow((View) imageView2, p4, p5, false);
        popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: a.iq1
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                View view = imageView;
                xk1.A(view, "$anchor");
                PopupWindow popupWindow3 = popupWindow2;
                xk1.A(popupWindow3, "$arrowPopup");
                jq1.b.put(view, Long.valueOf(SystemClock.uptimeMillis()));
                jq1.f289a.remove(view);
                popupWindow3.dismiss();
            }
        });
        WeakHashMap weakHashMap = jq1.f289a;
        PopupWindow popupWindow3 = (PopupWindow) weakHashMap.get(imageView);
        if (popupWindow3 != null) {
            popupWindow3.dismiss();
        }
        weakHashMap.put(imageView, popupWindow);
        if (jq1.c.add(imageView)) {
            imageView.addOnAttachStateChangeListener(new fv1(i));
        }
        if (z) {
            p7 = -(imageView.getHeight() + measuredHeight + p7);
        }
        popupWindow.showAsDropDown(imageView, F - iArr[0], p7);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.card_bg_radius);
        popupWindow2.showAsDropDown(imageView, xk1.F(width - (p4 / 2), F + dimensionPixelSize, ((F + measuredWidth) - dimensionPixelSize) - p4) - iArr[0], z ? -(imageView.getHeight() + p5 + p6) : p6);
    }

    public static d90 T(Context context, ArrayList arrayList, int i, ef1 ef1Var) {
        ArrayList arrayList2;
        xk1.A(context, "context");
        if (i > -1) {
            arrayList2 = new ArrayList();
            arrayList2.add(arrayList.get(i));
        } else {
            arrayList2 = new ArrayList();
        }
        d90 d90Var = new d90(context, arrayList, arrayList2, false);
        d90Var.l = new c90(ef1Var, 0);
        return d90Var;
    }

    public static d90 U(Context context, String[] strArr, int i, ef1 ef1Var) {
        xk1.A(context, "context");
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            mj1 mj1Var = new mj1();
            mj1Var.f378a = str;
            mj1Var.c = str;
            arrayList.add(mj1Var);
        }
        return T(context, new ArrayList(arrayList), i, ef1Var);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static String W(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1924668703:
                    if (str.equals("tar,taz,tgz")) {
                        return "application/x-tar";
                    }
                    break;
                case -218280442:
                    if (str.equals("jpg,jpeg,jpe")) {
                        return "image/jpeg";
                    }
                    break;
                case 3315:
                    if (str.equals("gz")) {
                        return "application/x-gzip";
                    }
                    break;
                case 96796:
                    if (str.equals("apk")) {
                        return "application/vnd.android";
                    }
                    break;
                case 104387:
                    if (str.equals("img")) {
                        return "application/x-img";
                    }
                    break;
                case 111145:
                    if (str.equals("png")) {
                        return "image/png";
                    }
                    break;
                case 112675:
                    if (str.equals("rar")) {
                        return "application/x-rar-compressed";
                    }
                    break;
                case 115312:
                    if (str.equals("txt")) {
                        return "text/plain";
                    }
                    break;
                case 118807:
                    if (str.equals("xml")) {
                        return "text/xml";
                    }
                    break;
                case 120609:
                    if (str.equals("zip")) {
                        return "application/zip";
                    }
                    break;
                case 246323538:
                    if (str.equals("html,htm,shtml")) {
                        return "text/html";
                    }
                    break;
            }
        }
        return "";
    }

    public static void X(final int i, final int i2) {
        Scene.g.post(new Runnable() { // from class: a.hg1
            @Override // java.lang.Runnable
            public final void run() {
                fq fqVar = Scene.e;
                Toast.makeText(nv1.u(), i, i2).show();
            }
        });
    }

    public static void Y(String str, int i) {
        xk1.A(str, "message");
        Scene.g.post(new le1(i, 2, str));
    }

    public static u80 a(Context context, String str, String str2, Runnable runnable) {
        xk1.A(context, "context");
        xk1.A(str, "title");
        xk1.A(str2, "message");
        return L(context, R.layout.dialog_alert, str, str2, runnable, null);
    }

    public static u80 a0(Context context, String str, String str2, Runnable runnable, nt ntVar, int i) {
        String str3 = (i & 2) != 0 ? "" : str;
        String str4 = (i & 4) == 0 ? str2 : "";
        Runnable runnable2 = (i & 8) != 0 ? null : runnable;
        nt ntVar2 = (i & 16) != 0 ? null : ntVar;
        xk1.A(context, "context");
        xk1.A(str3, "title");
        xk1.A(str4, "message");
        return L(context, R.layout.dialog_warning, str3, str4, runnable2, ntVar2);
    }

    public static u80 b(AlertDialog alertDialog) {
        View decorView;
        if (alertDialog != null && !alertDialog.isShowing()) {
            Window window = alertDialog.getWindow();
            if (window != null) {
                window.setWindowAnimations(R.style.windowAnim);
            }
            alertDialog.show();
            Window window2 = alertDialog.getWindow();
            if (window2 != null && (decorView = window2.getDecorView()) != null) {
                int i = w80.f674a;
                c(decorView);
            }
        }
        if (alertDialog != null) {
            return new u80(alertDialog);
        }
        return null;
    }

    public static void c(View view) {
        int i = w80.f674a;
        final boolean z = true;
        final boolean z2 = true;
        xk1.A(view, "view");
        final int paddingLeft = view.getPaddingLeft();
        final int paddingTop = view.getPaddingTop();
        final int paddingRight = view.getPaddingRight();
        final int paddingBottom = view.getPaddingBottom();
        z51 z51Var = new z51() { // from class: a.m80
            @Override // a.z51
            public final lx1 u(View view2, lx1 lx1Var) {
                xk1.A(view2, "v");
                ix1 ix1Var = lx1Var.f364a;
                lv0 f = ix1Var.f(7);
                xk1.z(f, "insets.getInsets(WindowI…Compat.Type.systemBars())");
                int i2 = ix1Var.f(8).d;
                view2.setPadding(paddingLeft, paddingTop + (z ? f.b : 0), paddingRight, paddingBottom + (z2 ? Math.max(f.d, i2) : 0));
                return lx1Var;
            }
        };
        WeakHashMap weakHashMap = qt1.f501a;
        et1.u(view, z51Var);
        ct1.c(view);
    }

    public static void d(wr0 wr0Var) {
        q30.K0(q30.b(za0.b), null, new jg1(wr0Var, null), 3);
    }

    public static String e(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        for (byte b2 : bArr) {
            String hexString = Integer.toHexString(b2 & 255);
            if (hexString.length() < 2) {
                sb.append(0);
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    public static RectF f(TabLayout tabLayout, View view) {
        if (view == null) {
            return new RectF();
        }
        if (tabLayout.G || !(view instanceof ln1)) {
            return new RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
        ln1 ln1Var = (ln1) view;
        int contentWidth = ln1Var.getContentWidth();
        int contentHeight = ln1Var.getContentHeight();
        int M = (int) q30.M(ln1Var.getContext(), 24);
        if (contentWidth < M) {
            contentWidth = M;
        }
        int right = (ln1Var.getRight() + ln1Var.getLeft()) / 2;
        int bottom = (ln1Var.getBottom() + ln1Var.getTop()) / 2;
        int i = contentWidth / 2;
        return new RectF(right - i, bottom - (contentHeight / 2), i + right, (right / 2) + bottom);
    }

    public static u80 g(Context context, String str, String str2, t80 t80Var, t80 t80Var2) {
        xk1.A(context, "context");
        xk1.A(str, "title");
        xk1.A(str2, "message");
        return h(context, str, str2, null, t80Var, t80Var2);
    }

    public static u80 h(Context context, String str, String str2, View view, final t80 t80Var, final t80 t80Var2) {
        xk1.A(context, "context");
        xk1.A(str, "title");
        xk1.A(str2, "message");
        View v = v(context, R.layout.dialog_confirm, str, str2, view);
        final int i = 1;
        final u80 m = m(context, v, true);
        TextView textView = (TextView) v.findViewById(R.id.btn_confirm);
        if (t80Var != null && textView != null) {
            textView.setText(t80Var.f575a);
        }
        if (textView != null) {
            final int i2 = 0;
            textView.setOnClickListener(new View.OnClickListener() { // from class: a.q80
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i3 = i2;
                    t80 t80Var3 = t80Var;
                    u80 u80Var = m;
                    switch (i3) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            xk1.A(u80Var, "$dialog");
                            if (t80Var3 == null) {
                                u80Var.a();
                                break;
                            } else {
                                if (t80Var3.c) {
                                    u80Var.a();
                                }
                                Runnable runnable = t80Var3.b;
                                if (runnable != null) {
                                    runnable.run();
                                    break;
                                }
                            }
                            break;
                        default:
                            xk1.A(u80Var, "$dialog");
                            if (t80Var3 == null) {
                                u80Var.a();
                                break;
                            } else {
                                if (t80Var3.c) {
                                    u80Var.a();
                                }
                                Runnable runnable2 = t80Var3.b;
                                if (runnable2 != null) {
                                    runnable2.run();
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
        }
        TextView textView2 = (TextView) v.findViewById(R.id.btn_cancel);
        if (t80Var2 != null && textView2 != null) {
            textView2.setText(t80Var2.f575a);
        }
        textView2.setOnClickListener(new View.OnClickListener() { // from class: a.q80
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i3 = i;
                t80 t80Var3 = t80Var2;
                u80 u80Var = m;
                switch (i3) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(u80Var, "$dialog");
                        if (t80Var3 == null) {
                            u80Var.a();
                            break;
                        } else {
                            if (t80Var3.c) {
                                u80Var.a();
                            }
                            Runnable runnable = t80Var3.b;
                            if (runnable != null) {
                                runnable.run();
                                break;
                            }
                        }
                        break;
                    default:
                        xk1.A(u80Var, "$dialog");
                        if (t80Var3 == null) {
                            u80Var.a();
                            break;
                        } else {
                            if (t80Var3.c) {
                                u80Var.a();
                            }
                            Runnable runnable2 = t80Var3.b;
                            if (runnable2 != null) {
                                runnable2.run();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        return m;
    }

    public static u80 i(Context context, String str, String str2, View view, Runnable runnable, Runnable runnable2) {
        xk1.A(context, "context");
        xk1.A(str, "title");
        xk1.A(str2, "message");
        View v = v(context, R.layout.dialog_confirm, str, str2, view);
        u80 m = m(context, v, true);
        v.findViewById(R.id.btn_cancel).setOnClickListener(new n80(m, runnable2, 4));
        v.findViewById(R.id.btn_confirm).setOnClickListener(new n80(m, runnable, 5));
        return m;
    }

    public static u80 j(Context context, String str, String str2, Runnable runnable, Runnable runnable2) {
        xk1.A(context, "context");
        xk1.A(str, "title");
        xk1.A(str2, "message");
        return L(context, R.layout.dialog_confirm, str, str2, runnable, runnable2);
    }

    public static u80 k(Context context, View view, t80 t80Var) {
        int i = w80.f674a;
        xk1.A(context, "context");
        return h(context, "", "", view, t80Var, null);
    }

    public static void l(Activity activity, String str, String str2, Runnable runnable) {
        int i = w80.f674a;
        xk1.A(activity, "context");
        xk1.A(str2, "message");
        L(activity, R.layout.dialog_confirm, str, str2, runnable, null);
    }

    public static u80 m(Context context, View view, boolean z) {
        xk1.A(context, "context");
        boolean z2 = context instanceof Activity;
        AlertDialog create = ((z2 && (((Activity) context).getWindow().getAttributes().flags & 1048576) == 0) ? new AlertDialog.Builder(context, R.style.custom_alert_dialog) : new AlertDialog.Builder(context)).setView(view).setCancelable(z).create();
        if (z2) {
            create.show();
            Window window = create.getWindow();
            if (window != null) {
                int i = w80.f674a;
                Activity activity = (Activity) context;
                R(window, activity);
                View decorView = window.getDecorView();
                xk1.z(decorView, "decorView");
                c(decorView);
                window.getDecorView().setSystemUiVisibility(activity.getWindow().getDecorView().getSystemUiVisibility());
            }
        } else {
            Window window2 = create.getWindow();
            if (window2 != null) {
                window2.setWindowAnimations(R.style.windowAnim2);
            }
            create.show();
            Window window3 = create.getWindow();
            if (window3 != null) {
                window3.setBackgroundDrawableResource(android.R.color.transparent);
            }
        }
        xk1.z(create, "dialog");
        u80 u80Var = new u80(create);
        u80Var.b(z);
        Window window4 = u80Var.f609a.getWindow();
        View decorView2 = window4 != null ? window4.getDecorView() : null;
        if (decorView2 != null) {
            decorView2.setOnTouchListener(new s80(u80Var, view));
        }
        return u80Var;
    }

    public static void o(Activity activity, int i) {
        int i2 = w80.f674a;
        xk1.A(activity, "context");
        View inflate = LayoutInflater.from(activity).inflate(i, (ViewGroup) null);
        xk1.z(inflate, "from(context).inflate(view, null)");
        m(activity, inflate, true);
    }

    public static int p(ImageView imageView, int i) {
        return (int) ((i * imageView.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static vf0 q(String str) {
        sf0 sf0Var;
        tf0 tf0Var;
        wf0 wf0Var;
        uf0 uf0Var;
        xk1.A(str, "json");
        jw0 jw0Var = new jw0(str);
        String n = jw0Var.n("mode");
        tf0[] values = tf0.values();
        int length = values.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            sf0Var = null;
            if (i2 >= length) {
                tf0Var = null;
                break;
            }
            tf0Var = values[i2];
            if (xk1.g(tf0Var.c, n)) {
                break;
            }
            i2++;
        }
        tf0 tf0Var2 = tf0Var == null ? tf0.d : tf0Var;
        String n2 = jw0Var.n("transport");
        wf0[] values2 = wf0.values();
        int length2 = values2.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length2) {
                wf0Var = null;
                break;
            }
            wf0Var = values2[i3];
            if (xk1.g(wf0Var.c, n2)) {
                break;
            }
            i3++;
        }
        wf0 wf0Var2 = wf0Var == null ? wf0.d : wf0Var;
        String n3 = jw0Var.n("projectId");
        String n4 = jw0Var.n("phase");
        uf0[] values3 = uf0.values();
        int length3 = values3.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length3) {
                uf0Var = null;
                break;
            }
            uf0Var = values3[i4];
            if (xk1.g(uf0Var.c, n4)) {
                break;
            }
            i4++;
        }
        if (uf0Var == null) {
            uf0Var = uf0.d;
        }
        String n5 = jw0Var.n("exit");
        sf0[] values4 = sf0.values();
        int length4 = values4.length;
        while (true) {
            if (i >= length4) {
                break;
            }
            sf0 sf0Var2 = values4[i];
            if (xk1.g(sf0Var2.c, n5)) {
                sf0Var = sf0Var2;
                break;
            }
            i++;
        }
        if (sf0Var == null) {
            sf0Var = sf0.d;
        }
        return new vf0(tf0Var2, wf0Var2, n3, uf0Var, sf0Var, jw0Var.n("err"), jw0Var.m("totalSize"), jw0Var.m("transSize"), jw0Var.m("speed"));
    }

    public static y51 r(String str) {
        xk1.A(str, "json");
        jw0 jw0Var = new jw0(str);
        ArrayList arrayList = new ArrayList();
        hw0 l = jw0Var.l("apps");
        if (l != null) {
            List list = l.f227a;
            int size = list.size();
            int i = 0;
            while (i < size) {
                String I1 = xk1.I1((i < 0 || i >= list.size()) ? null : list.get(i));
                if (I1 == null) {
                    I1 = "";
                }
                arrayList.add(I1);
                i++;
            }
        }
        String n = jw0Var.n("projectId");
        int k = jw0Var.k("files", 0);
        long m = jw0Var.m("totalSize");
        String n2 = jw0Var.n("dest");
        Boolean D1 = xk1.D1(jw0Var.f295a.get("isApp"));
        boolean booleanValue = D1 != null ? D1.booleanValue() : false;
        y51 y51Var = new y51();
        y51Var.f738a = n;
        y51Var.b = k;
        y51Var.c = m;
        y51Var.d = n2;
        y51Var.e = booleanValue;
        y51Var.f = arrayList;
        return y51Var;
    }

    public static ff1 s(String str) {
        xk1.A(str, "path");
        f30 f30Var = f30.f142a;
        String M = f30.M("path-detail-info", str, 10000L);
        ff1 ff1Var = null;
        if (M.length() > 0 && !xk1.g(M, "error")) {
            try {
                ff1Var = new ff1(new jw0(M));
            } catch (Exception unused) {
            }
        }
        if (ff1Var != null) {
            return ff1Var;
        }
        ff1 ff1Var2 = new ff1();
        ff1Var2.b = "";
        ff1Var2.c = "";
        File file = new File(str);
        String name = file.getName();
        xk1.z(name, "f.name");
        ff1Var2.b = name;
        String absolutePath = file.getAbsolutePath();
        xk1.z(absolutePath, "f.absolutePath");
        ff1Var2.c = absolutePath;
        ff1Var2.e = false;
        return ff1Var2;
    }

    public static boolean t(String str, boolean z) {
        xk1.A(str, "key");
        return E().getBoolean(str, z);
    }

    public static Application u() {
        Application application = Scene.h;
        if (application != null) {
            return application;
        }
        xk1.C1("context");
        throw null;
    }

    public static View v(Context context, int i, String str, String str2, View view) {
        FrameLayout frameLayout;
        View inflate = LayoutInflater.from(context).inflate(i, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.confirm_title);
        if (textView != null) {
            if (str.length() == 0) {
                textView.setVisibility(8);
            } else {
                textView.setText(str);
            }
        }
        TextView textView2 = (TextView) inflate.findViewById(R.id.confirm_message);
        if (textView2 != null) {
            if (str2.length() == 0) {
                textView2.setVisibility(8);
            } else {
                textView2.setText(str2);
            }
        }
        if (view != null && (frameLayout = (FrameLayout) inflate.findViewById(R.id.confirm_custom_view)) != null) {
            frameLayout.addView(view);
        }
        return inflate;
    }

    public static i30 w() {
        return (i30) ls1.b.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x003a, code lost:
    
        if (r8 == null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x002a, code lost:
    
        if (r8 != null) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x002c, code lost:
    
        r8.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x003d, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String x(Context context, Uri uri, String str, String[] strArr) {
        Cursor cursor;
        Cursor cursor2 = null;
        try {
            cursor = context.getContentResolver().query(uri, new String[]{"_data"}, str, strArr, null);
            if (cursor != null) {
                try {
                    if (cursor.moveToFirst()) {
                        String string = cursor.getString(cursor.getColumnIndexOrThrow("_data"));
                        cursor.close();
                        return string;
                    }
                } catch (Exception unused) {
                } catch (Throwable th) {
                    th = th;
                    cursor2 = cursor;
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    throw th;
                }
            }
        } catch (Exception unused2) {
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String y(File file) {
        if (!file.isFile()) {
            return null;
        }
        byte[] bArr = new byte[1024];
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            FileInputStream fileInputStream = new FileInputStream(file);
            while (true) {
                int read = fileInputStream.read(bArr, 0, 1024);
                if (read == -1) {
                    fileInputStream.close();
                    return e(messageDigest.digest());
                }
                messageDigest.update(bArr, 0, read);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String z(Context context, Uri uri) {
        if (context.getContentResolver().getType(uri) == null) {
            String C = C(context, uri);
            if (C != null) {
                return new File(C).getName();
            }
            String uri2 = uri.toString();
            if (uri2 == null) {
                return null;
            }
            return uri2.substring(uri2.lastIndexOf(47) + 1);
        }
        Cursor query = context.getContentResolver().query(uri, null, null, null, null);
        if (query == null) {
            return null;
        }
        int columnIndex = query.getColumnIndex("_display_name");
        query.moveToFirst();
        String string = query.getString(columnIndex);
        query.close();
        return string;
    }

    public void Q(View view, int i) {
        if (!c) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                b = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtilsBase", "fetchViewFlagsField: ");
            }
            c = true;
        }
        Field field = b;
        if (field != null) {
            try {
                b.setInt(view, i | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    public final void V(Context context, String str, HashMap hashMap, RunnableNode runnableNode, final Runnable runnable, final t1 t1Var) {
        final int i = 1;
        switch (this.f422a) {
            case 22:
                xk1.A(runnableNode, "nodeInfo");
                xk1.A(runnable, "onExit");
                Context applicationContext = context.getApplicationContext();
                us.e++;
                xk1.z(applicationContext, "applicationContext");
                final int i2 = 0;
                new lk1().a(context, runnableNode, str, new Runnable() { // from class: a.ss
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i3 = i2;
                        Runnable runnable2 = t1Var;
                        Runnable runnable3 = runnable;
                        switch (i3) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                xk1.A(runnable3, "$onExit");
                                xk1.A(runnable2, "$onDismiss");
                                try {
                                    runnable3.run();
                                    runnable2.run();
                                    break;
                                } catch (Exception unused) {
                                    return;
                                }
                            default:
                                xk1.A(runnable3, "$onExit");
                                xk1.A(runnable2, "$onDismiss");
                                try {
                                    runnable3.run();
                                    runnable2.run();
                                    break;
                                } catch (Exception unused2) {
                                    return;
                                }
                        }
                    }
                }, hashMap, new ts(applicationContext, runnableNode, us.e));
                Bundle bundle = new Bundle();
                if (hashMap != null) {
                    bundle.putSerializable("params", hashMap);
                }
                int i3 = w80.f674a;
                String string = context.getString(R.string.kr_bg_task_start);
                xk1.z(string, "context.getString(R.string.kr_bg_task_start)");
                String string2 = context.getString(R.string.kr_bg_task_start_desc);
                xk1.z(string2, "context.getString(R.string.kr_bg_task_start_desc)");
                G(context, string, string2, null);
                break;
            default:
                xk1.A(runnableNode, "nodeInfo");
                xk1.A(runnable, "onExit");
                Context applicationContext2 = context.getApplicationContext();
                nv1 nv1Var = ju0.c;
                xk1.z(applicationContext2, "applicationContext");
                new lk1().a(context, runnableNode, str, new Runnable() { // from class: a.ss
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i32 = i;
                        Runnable runnable2 = t1Var;
                        Runnable runnable3 = runnable;
                        switch (i32) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                xk1.A(runnable3, "$onExit");
                                xk1.A(runnable2, "$onDismiss");
                                try {
                                    runnable3.run();
                                    runnable2.run();
                                    break;
                                } catch (Exception unused) {
                                    return;
                                }
                            default:
                                xk1.A(runnable3, "$onExit");
                                xk1.A(runnable2, "$onDismiss");
                                try {
                                    runnable3.run();
                                    runnable2.run();
                                    break;
                                } catch (Exception unused2) {
                                    return;
                                }
                        }
                    }
                }, hashMap, new iu0(applicationContext2));
                Bundle bundle2 = new Bundle();
                if (hashMap != null) {
                    bundle2.putSerializable("params", hashMap);
                    break;
                }
                break;
        }
    }

    public void Z(TabLayout tabLayout, View view, View view2, float f, Drawable drawable) {
        RectF f2 = f(tabLayout, view);
        RectF f3 = f(tabLayout, view2);
        drawable.setBounds(hm.c(f, (int) f2.left, (int) f3.left), drawable.getBounds().top, hm.c(f, (int) f2.right, (int) f3.right), drawable.getBounds().bottom);
    }

    public final boolean equals(Object obj) {
        switch (this.f422a) {
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                return obj == this || obj == null;
            default:
                return super.equals(obj);
        }
    }

    public final int hashCode() {
        switch (this.f422a) {
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                return 0;
            default:
                return super.hashCode();
        }
    }

    public final String toString() {
        switch (this.f422a) {
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                return "null";
            default:
                return super.toString();
        }
    }
}
