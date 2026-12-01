package net.lainy.servermodarmors.item;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

public final class ImportedArmorClassLoader extends ClassLoader {
    private static final ImportedArmorClassLoader INSTANCE = new ImportedArmorClassLoader();
    private static final Map<String, String> METHOD_NAMES = Map.ofEntries(
            Map.entry("m_171576_", "getRoot"),
            Map.entry("m_171558_", "create"),
            Map.entry("m_171514_", "texOffs"),
            Map.entry("m_171488_", "addBox"),
            Map.entry("m_171419_", "offset"),
            Map.entry("m_171423_", "offsetAndRotation"),
            Map.entry("m_171599_", "addOrReplaceChild"),
            Map.entry("m_171565_", "create"),
            Map.entry("m_171480_", "mirror"),
            Map.entry("m_171555_", "mirror"),
            Map.entry("m_6973_", "setupAnim"),
            Map.entry("m_7695_", "renderToBuffer"),
            Map.entry("m_104306_", "render"));

    private ImportedArmorClassLoader() {
        super(ImportedArmorClassLoader.class.getClassLoader());
    }

    public static Class<?> load(String className) throws ClassNotFoundException {
        return Class.forName(className, true, INSTANCE);
    }

    @Override
    protected Class<?> loadClass(String name, boolean resolve) throws ClassNotFoundException {
        return super.loadClass(name, resolve);
    }

    @Override
    protected Class<?> findClass(String name) throws ClassNotFoundException {
        String resourceName = name.replace('.', '/') + ".class";
        InputStream stream = getResourceAsStream(resourceName);
        if (stream == null) {
            stream = ImportedArmorClassLoader.class.getResourceAsStream("/" + resourceName);
        }
        if (stream == null) {
            throw new ClassNotFoundException(name);
        }
        try (InputStream classStream = stream) {
            byte[] bytes = remapMethodNames(classStream.readAllBytes());
            return defineClass(name, bytes, 0, bytes.length);
        } catch (IOException exception) {
            throw new ClassNotFoundException(name, exception);
        }
    }

    private static byte[] remapMethodNames(byte[] classBytes) throws IOException {
        DataInputStream input = new DataInputStream(new ByteArrayInputStream(classBytes));
        ByteArrayOutputStream byteOutput = new ByteArrayOutputStream(classBytes.length);
        DataOutputStream output = new DataOutputStream(byteOutput);

        output.writeInt(input.readInt());
        output.writeShort(input.readUnsignedShort());
        output.writeShort(input.readUnsignedShort());
        int constantPoolCount = input.readUnsignedShort();
        output.writeShort(constantPoolCount);

        for (int index = 1; index < constantPoolCount; index++) {
            int tag = input.readUnsignedByte();
            output.writeByte(tag);
            switch (tag) {
                case 1 -> {
                    String value = input.readUTF();
                    output.writeUTF(METHOD_NAMES.getOrDefault(value, value));
                }
                case 3, 4 -> output.writeInt(input.readInt());
                case 5, 6 -> {
                    output.writeLong(input.readLong());
                    index++;
                }
                case 7, 8, 16, 19, 20 -> output.writeShort(input.readUnsignedShort());
                case 9, 10, 11, 12, 17, 18 -> {
                    output.writeShort(input.readUnsignedShort());
                    output.writeShort(input.readUnsignedShort());
                }
                case 15 -> {
                    output.writeByte(input.readUnsignedByte());
                    output.writeShort(input.readUnsignedShort());
                }
                default -> throw new IOException("Unsupported class constant pool tag: " + tag);
            }
        }
        output.write(input.readAllBytes());
        return byteOutput.toByteArray();
    }
}
