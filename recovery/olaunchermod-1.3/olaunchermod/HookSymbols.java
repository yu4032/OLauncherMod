package com.yu4032.olaunchermod;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: OLauncherMod-1.3.apk!classes3.dex */
final class HookSymbols {
    private HookSymbols() {
    }

    static void requireVisualGridMethods(Class<?> idpClass, Class<?> cellClass) throws ReflectiveOperationException {
        method(idpClass, "setColumnsAndRows", Void.TYPE, false, false, Integer.TYPE, Integer.TYPE);
        method(cellClass, "setGridSize", Void.TYPE, false, false, Integer.TYPE, Integer.TYPE);
    }

    static Class<?> classByAnyName(ClassLoader loader, String... knownNames) throws ClassNotFoundException {
        if (loader == null || knownNames == null || knownNames.length == 0) {
            throw new IllegalArgumentException("missing known owner names");
        }
        ClassNotFoundException last = null;
        int length = knownNames.length;
        for (int i = 0; i < length; i++) {
            String owner = knownNames[i];
            if (owner == null || owner.isEmpty()) {
                throw new IllegalArgumentException("blank owner name");
            }
            try {
                return Class.forName(owner, false, loader);
            } catch (ClassNotFoundException e) {
                last = e;
            }
        }
        throw new ClassNotFoundException("No verified owner found among " + Arrays.toString(knownNames), last);
    }

    static Method method(Class<?> owner, String name, Class<?> result, boolean staticMethod, boolean allowUniqueFallback, Class<?>... parameters) throws ReflectiveOperationException {
        if (owner == null || name == null || result == null || parameters == null) {
            throw new IllegalArgumentException("null symbol specification");
        }
        for (Class<?> current = owner; current != null; current = current.getSuperclass()) {
            Method exact = null;
            try {
                exact = current.getDeclaredMethod(name, parameters);
            } catch (NoSuchMethodException e) {
            }
            if (exact != null) {
                if (!compatible(exact, result, staticMethod, parameters)) {
                    throw new NoSuchMethodException("Incompatible named symbol: " + exact + " expected result=" + result.getName() + " static=" + staticMethod);
                }
                exact.setAccessible(true);
                return exact;
            }
        }
        if (!allowUniqueFallback) {
            throw new NoSuchMethodException("Missing named symbol: " + owner.getName() + "#" + name + Arrays.toString(parameters));
        }
        List<Method> matches = new ArrayList<>();
        for (Method candidate : owner.getDeclaredMethods()) {
            if (!candidate.isBridge() && !candidate.isSynthetic() && compatible(candidate, result, staticMethod, parameters)) {
                matches.add(candidate);
            }
        }
        if (matches.size() != 1) {
            throw new NoSuchMethodException("Unresolved/ambiguous signature: " + owner.getName() + "#" + name + Arrays.toString(parameters) + " -> " + result.getName() + " static=" + staticMethod + " matches=" + matches.size() + " " + matches);
        }
        Method resolved = matches.get(0);
        resolved.setAccessible(true);
        return resolved;
    }

    private static boolean compatible(Method method, Class<?> result, boolean staticMethod, Class<?>[] parameters) {
        return method.getReturnType() == result && Modifier.isStatic(method.getModifiers()) == staticMethod && Arrays.equals(method.getParameterTypes(), parameters);
    }

    static Field field(Class<?> owner, String name, Class<?> type, boolean staticField, boolean allowUniqueFallback) throws ReflectiveOperationException {
        if (owner == null || name == null || type == null) {
            throw new IllegalArgumentException("null field specification");
        }
        try {
            Field exact = owner.getDeclaredField(name);
            if (!compatible(exact, type, staticField)) {
                throw new NoSuchFieldException("Incompatible named field: " + exact);
            }
            exact.setAccessible(true);
            return exact;
        } catch (NoSuchFieldException e) {
            if (!allowUniqueFallback || (e.getMessage() != null && e.getMessage().startsWith("Incompatible"))) {
                throw e;
            }
            List<Field> matches = new ArrayList<>();
            for (Field candidate : owner.getDeclaredFields()) {
                if (!candidate.isSynthetic() && compatible(candidate, type, staticField)) {
                    matches.add(candidate);
                }
            }
            if (matches.size() != 1) {
                throw new NoSuchFieldException("Unresolved/ambiguous field: " + owner.getName() + "#" + name + " -> " + type.getName() + " matches=" + matches.size());
            }
            Field resolved = matches.get(0);
            resolved.setAccessible(true);
            return resolved;
        }
    }

    private static boolean compatible(Field field, Class<?> type, boolean staticField) {
        return field.getType() == type && Modifier.isStatic(field.getModifiers()) == staticField;
    }
}
