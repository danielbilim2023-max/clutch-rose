/*
 * Decompiled with CFR 0.152.
 */
package kr;

import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidClassException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.lang.reflect.Array;
import kr.ResourceOpener;

public class SerialHelper {
    private static ResourceOpener cx = null;

    public static Object txn(InputStream in, Class cls) throws IOException {
        if (cls == null) {
            throw new NullPointerException("cls");
        }
        Object obj = SerialHelper.txn(in, cls);
        if (!cls.isInstance(obj)) {
            throw new InvalidObjectException("type of deserialized instance not of required class.");
        }
        return obj;
    }

    public static Object en(InputStream in) throws IOException {
        if (in == null) {
            throw new NullPointerException("in");
        }
        ObjectInputStream objIn = new ObjectInputStream(in);
        try {
            return objIn.readObject();
        }
        catch (ClassNotFoundException ex) {
            throw new InvalidClassException(ex.toString());
        }
    }

    public static Object dnb(InputStream in, Class elemType, int length) throws IOException {
        int arrayLength;
        if (elemType == null) {
            throw new NullPointerException("elemType");
        }
        if (length < -1) {
            throw new IllegalArgumentException("length");
        }
        Object obj = SerialHelper.en(in);
        Class<?> cls = obj.getClass();
        if (!cls.isArray()) {
            throw new InvalidObjectException("object is not an array");
        }
        Class<?> arrayElemType = cls.getComponentType();
        if (arrayElemType != elemType) {
            throw new InvalidObjectException("unexpected array component type");
        }
        if (length != -1 && (arrayLength = Array.getLength(obj)) != length) {
            throw new InvalidObjectException("array length mismatch");
        }
        return obj;
    }

    public static Object obr(String name, Class elemType, int length) throws IOException {
        InputStream str = SerialHelper.rfg(name);
        if (str == null) {
            throw new IOException("unable to load resource '" + name + "'");
        }
        return SerialHelper.dnb(str, elemType, length);
    }

    public static void gns(OutputStream out, Object obj) throws IOException {
        if (out == null) {
            throw new NullPointerException("out");
        }
        if (obj == null) {
            throw new NullPointerException("obj");
        }
        ObjectOutputStream objOut = new ObjectOutputStream(out);
        objOut.writeObject(obj);
    }

    public static synchronized void iuh(ResourceOpener hook0) {
        cx = hook0;
    }

    public static synchronized ResourceOpener nef() {
        return cx;
    }

    public static synchronized InputStream rfg(String name) {
        InputStream is = null;
        if (cx != null) {
            is = cx.uc(name);
        } else {
            Class<SerialHelper> cls = SerialHelper.class;
            is = cls.getResourceAsStream(name);
        }
        return is;
    }
}

