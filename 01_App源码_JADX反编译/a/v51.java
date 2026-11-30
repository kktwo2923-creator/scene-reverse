package a;

import android.util.Log;
import com.omarea.Scene;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* loaded from: classes.dex */
public final class v51 {
    public static final String b = wk1.e("/data/system/orms", "/orms_core_config.xml");

    /* renamed from: a, reason: collision with root package name */
    public final Charset f634a = StandardCharsets.UTF_8;

    public static String b(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b2 : bArr) {
            String hexString = Integer.toHexString(b2 & 255);
            if (hexString.length() == 1) {
                stringBuffer.append("0");
            }
            stringBuffer.append(hexString);
        }
        return stringBuffer.toString();
    }

    public static void c(Element element) {
        Node item;
        NamedNodeMap attributes = element.getAttributes();
        int length = element.getAttributes().getLength();
        for (int i = 0; i < length; i++) {
            item = attributes.item(i);
            String nodeName = item.getNodeName();
            nodeName.getClass();
            switch (nodeName) {
                case "maxCpuCore":
                case "maxCpuFreq":
                case "maxCpuCoreHigh":
                case "minCpuCore":
                case "minCpuFreq":
                case "maxCpuFreqHigh":
                    item.setNodeValue("-1,-1,-1");
                    break;
                case "cpuBouncingEnable":
                    item.setNodeValue("0");
                    break;
                case "minGpuCore":
                case "minGpuFreq":
                case "maxGpuCore":
                case "maxGpuFreq":
                    item.setNodeValue("-1");
                    break;
            }
        }
    }

    public static String f() {
        String str = "";
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update("ORMS".getBytes("UTF-8"));
            str = b(messageDigest.digest());
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        } catch (NoSuchAlgorithmException e2) {
            e2.printStackTrace();
        }
        return str.substring(0, 16);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:0|1|(2:3|(13:5|6|7|8|9|(8:12|(1:14)|15|16|(1:18)|19|20|10)|21|22|(4:26|27|(1:29)|30)|35|(1:37)(1:41)|38|39))|44|6|7|8|9|(1:10)|21|22|(5:24|26|27|(0)|30)|35|(0)(0)|38|39) */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0032, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c3 A[Catch: Exception -> 0x00d9, TryCatch #0 {Exception -> 0x00d9, blocks: (B:27:0x009b, B:29:0x00c3, B:30:0x00db), top: B:26:0x009b }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String a() {
        String d;
        Document document;
        NodeList elementsByTagName;
        int i;
        String e;
        File file;
        String str = b;
        if (!mz.p(str)) {
            str = "/odm/etc/orms/orms_core_config.xml";
            if (!mz.p("/odm/etc/orms/orms_core_config.xml")) {
                d = "";
                document = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new ByteArrayInputStream(d.getBytes()));
                elementsByTagName = document.getDocumentElement().getElementsByTagName("config");
                for (i = 0; i < elementsByTagName.getLength(); i++) {
                    Element element = (Element) elementsByTagName.item(i);
                    NodeList elementsByTagName2 = element.getElementsByTagName("level");
                    int length = elementsByTagName2.getLength();
                    for (int i2 = 0; i2 < length; i2++) {
                        c((Element) elementsByTagName2.item(i2));
                    }
                    NodeList elementsByTagName3 = element.getElementsByTagName("mode");
                    int length2 = elementsByTagName3.getLength();
                    for (int i3 = 0; i3 < length2; i3++) {
                        c((Element) elementsByTagName3.item(i3));
                    }
                }
                String str2 = sg0.f545a;
                e = wk1.e(sg0.d(Scene.h, "orms_core_config.xml"), ".cache.xml");
                if (e != null && !e.isEmpty()) {
                    try {
                        Transformer newTransformer = TransformerFactory.newInstance().newTransformer();
                        newTransformer.setOutputProperty("encoding", "utf-8");
                        newTransformer.setOutputProperty("version", document.getXmlVersion());
                        DOMSource dOMSource = new DOMSource(document);
                        file = new File(e);
                        if (!file.exists()) {
                            Log.i("XmlUtils", "saveXmlWithDom,createNewFile:" + file.createNewFile());
                        }
                        newTransformer.transform(dOMSource, new StreamResult(new FileOutputStream(file)));
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
                String str3 = sg0.f545a;
                File file2 = new File(e);
                String str4 = new String(!file2.exists() ? xk1.X0(file2) : new byte[0], gv.f197a);
                new File(e).delete();
                return str4;
            }
        }
        d = d(lx0.d(str));
        document = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new ByteArrayInputStream(d.getBytes()));
        elementsByTagName = document.getDocumentElement().getElementsByTagName("config");
        while (i < elementsByTagName.getLength()) {
        }
        String str22 = sg0.f545a;
        e = wk1.e(sg0.d(Scene.h, "orms_core_config.xml"), ".cache.xml");
        if (e != null) {
            Transformer newTransformer2 = TransformerFactory.newInstance().newTransformer();
            newTransformer2.setOutputProperty("encoding", "utf-8");
            newTransformer2.setOutputProperty("version", document.getXmlVersion());
            DOMSource dOMSource2 = new DOMSource(document);
            file = new File(e);
            if (!file.exists()) {
            }
            newTransformer2.transform(dOMSource2, new StreamResult(new FileOutputStream(file)));
        }
        String str32 = sg0.f545a;
        File file22 = new File(e);
        String str42 = new String(!file22.exists() ? xk1.X0(file22) : new byte[0], gv.f197a);
        new File(e).delete();
        return str42;
    }

    public final String d(String str) {
        byte[] bytes = f().getBytes();
        try {
            ByteBuffer wrap = ByteBuffer.wrap(Base64.getMimeDecoder().decode(str));
            byte[] bArr = new byte[wrap.get()];
            wrap.get(bArr);
            byte[] bArr2 = new byte[wrap.remaining()];
            wrap.get(bArr2);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, new SecretKeySpec(bytes, "AES"), new GCMParameterSpec(128, bArr));
            byte[] doFinal = cipher.doFinal(bArr2);
            Arrays.fill(bArr, (byte) 0);
            Arrays.fill(bArr2, (byte) 0);
            return new String(doFinal, this.f634a);
        } catch (Exception e) {
            throw new Exception("could not decrypt", e);
        }
    }

    public final String e(String str) {
        byte[] bytes = f().getBytes();
        try {
            byte[] bArr = new byte[12];
            new SecureRandom().nextBytes(bArr);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, new SecretKeySpec(bytes, "AES"), new GCMParameterSpec(128, bArr));
            byte[] doFinal = cipher.doFinal(str.getBytes(this.f634a));
            ByteBuffer allocate = ByteBuffer.allocate(13 + doFinal.length);
            allocate.put((byte) 12);
            allocate.put(bArr);
            allocate.put(doFinal);
            return Base64.getEncoder().encodeToString(allocate.array());
        } catch (Exception e) {
            throw new Exception(e);
        }
    }
}
