package a;

import android.util.Base64;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.zip.GZIPOutputStream;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public abstract class nu0 {

    /* renamed from: a, reason: collision with root package name */
    public final Proxy f420a = null;
    public final byte[] b = {52, 49, 66, 55, 69, 53, 57, 52, 66, 50, 65, 66, 51, 65, 65, 51, 54, 53, 50, 68, 49, 48, 51, 50, 49, 68, 70, 55, 51, 49, 55, 49};
    public final int c = 3000;
    public final int d = 5000;

    public static byte[] b(ph1 ph1Var, String str) {
        HttpURLConnection httpURLConnection;
        xk1.A(str, "url");
        Proxy proxy = ph1Var.f420a;
        if (proxy == null) {
            URLConnection openConnection = new URL(str).openConnection();
            xk1.y(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            httpURLConnection = (HttpURLConnection) openConnection;
        } else {
            URLConnection openConnection2 = new URL(str).openConnection(proxy);
            xk1.y(openConnection2, "null cannot be cast to non-null type java.net.HttpURLConnection");
            httpURLConnection = (HttpURLConnection) openConnection2;
        }
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.setConnectTimeout(ph1Var.f);
        httpURLConnection.setReadTimeout(ph1Var.g);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setUseCaches(false);
        InputStream inputStream = ph1Var.a(httpURLConnection).getInputStream();
        xk1.z(inputStream, "beforeReadResponse(connection).inputStream");
        byte[] Y0 = xk1.Y0(inputStream);
        httpURLConnection.disconnect();
        return Y0;
    }

    public static jw0 h(nu0 nu0Var, String str, jw0 jw0Var) {
        nu0Var.getClass();
        xk1.A(str, "url");
        String i = nu0Var.i(str, jw0Var, 5L);
        if (i == null) {
            return null;
        }
        try {
            if (i.length() > 0) {
                return new jw0(i);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String j(nu0 nu0Var, String str, byte[] bArr) {
        nu0Var.getClass();
        xk1.A(str, "url");
        HttpURLConnection e = nu0Var.e(str, "application/json");
        e.setRequestMethod("POST");
        e.setRequestProperty("Content-Encoding", "gzip");
        e.setDoOutput(true);
        OutputStream outputStream = e.getOutputStream();
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
            try {
                gZIPOutputStream.write(bArr);
                xk1.D(gZIPOutputStream, null);
                xk1.D(outputStream, null);
                return nu0Var.l(e);
            } finally {
            }
        } finally {
        }
    }

    public final HttpURLConnection a(HttpURLConnection httpURLConnection) {
        int responseCode = httpURLConnection.getResponseCode();
        if (responseCode != 307 && responseCode != 308) {
            switch (responseCode) {
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    return httpURLConnection;
            }
        }
        String headerField = httpURLConnection.getHeaderField("Location");
        if (headerField == null || headerField.length() == 0) {
            return httpURLConnection;
        }
        httpURLConnection.disconnect();
        String url = httpURLConnection.getURL().toString();
        xk1.z(url, "connection.url.toString()");
        String url2 = new URL(new URL(url), headerField).toString();
        xk1.z(url2, "URL(URL(url), location).toString()");
        if (xk1.g(url2, url)) {
            return httpURLConnection;
        }
        httpURLConnection.disconnect();
        String contentType = httpURLConnection.getContentType();
        xk1.z(contentType, "connection.contentType");
        return e(url2, contentType);
    }

    public int c() {
        return this.c;
    }

    public int d() {
        return this.d;
    }

    public final HttpURLConnection e(String str, String str2) {
        HttpURLConnection httpURLConnection;
        Proxy proxy = this.f420a;
        if (proxy == null) {
            URLConnection openConnection = new URL(str).openConnection();
            xk1.y(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            httpURLConnection = (HttpURLConnection) openConnection;
        } else {
            URLConnection openConnection2 = new URL(str).openConnection(proxy);
            xk1.y(openConnection2, "null cannot be cast to non-null type java.net.HttpURLConnection");
            httpURLConnection = (HttpURLConnection) openConnection2;
        }
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setConnectTimeout(c());
        httpURLConnection.setReadTimeout(d());
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setRequestProperty("Content-Type", str2);
        return httpURLConnection;
    }

    public final String f(String str) {
        byte[] decode = Base64.decode(str, 11);
        Cipher cipher = Cipher.getInstance(g30.b);
        cipher.init(2, new SecretKeySpec(this.b, g30.f172a), new IvParameterSpec(g30.c));
        byte[] doFinal = cipher.doFinal(decode);
        xk1.z(doFinal, "decrypted");
        return new String(doFinal, gv.f197a);
    }

    public final String g(jw0 jw0Var, String str) {
        xk1.A(str, "url");
        HttpURLConnection e = e(str, "text/plain");
        OutputStream outputStream = e.getOutputStream();
        String r = jw0Var.r(0);
        xk1.z(r, "str");
        byte[] bytes = r.getBytes(gv.f197a);
        xk1.z(bytes, "this as java.lang.String).getBytes(charset)");
        outputStream.write(Base64.encode(bytes, 11));
        outputStream.flush();
        outputStream.close();
        return l(e);
    }

    public final String i(String str, jw0 jw0Var, long j) {
        xk1.A(str, "url");
        FutureTask futureTask = new FutureTask(new lu0(this, str, jw0Var, 0));
        q30.K0(q30.b(za0.b), null, new mu0(futureTask, null), 3);
        try {
            return (String) futureTask.get(j, TimeUnit.SECONDS);
        } catch (Exception unused) {
            return null;
        }
    }

    public final String k(String str, String str2) {
        xk1.A(str, "url");
        byte[] bytes = str2.getBytes(gv.f197a);
        xk1.z(bytes, "this as java.lang.String).getBytes(charset)");
        HttpURLConnection e = e(str, "text/plain");
        OutputStream outputStream = e.getOutputStream();
        outputStream.write(bytes);
        outputStream.flush();
        outputStream.close();
        return l(e);
    }

    public final String l(HttpURLConnection httpURLConnection) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(a(httpURLConnection).getInputStream()));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    String sb2 = sb.toString();
                    xk1.z(sb2, "stringBuilder.toString()");
                    httpURLConnection.disconnect();
                    return sb2;
                }
                sb.append(readLine);
                sb.append("\n");
            }
        } catch (Throwable th) {
            httpURLConnection.disconnect();
            throw th;
        }
    }
}
