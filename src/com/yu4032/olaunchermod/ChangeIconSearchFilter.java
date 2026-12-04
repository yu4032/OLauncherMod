package com.yu4032.olaunchermod;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/**
 * Pure, testable search and ranking filter for ColorOS Launcher's built-in
 * icon pack picker ({@code UxChangeIconPanelFragment}).
 */
final class ChangeIconSearchFilter {
    record Entry<T>(T rawItem, String drawableName, List<String> aliases) {}

    private record Ranked<T>(int rank, String sortKey, Entry<T> entry) {}

    static <T> List<Entry<T>> filter(List<Entry<T>> entries, String rawQuery) {
        if (entries == null || entries.isEmpty()) return Collections.emptyList();
        String query = rawQuery == null ? "" : rawQuery.trim().toLowerCase(Locale.ROOT);
        if (query.isEmpty()) return new ArrayList<>(entries);

        String[] tokens = query.split("\\s+");
        List<Ranked<T>> matched = new ArrayList<>();
        for (Entry<T> entry : entries) {
            int rank = matchRank(entry, query, tokens);
            if (rank >= 0) {
                String name = entry.drawableName == null ? "" : entry.drawableName;
                matched.add(new Ranked<>(rank, name.toLowerCase(Locale.ROOT), entry));
            }
        }
        matched.sort(Comparator.comparingInt((Ranked<T> r) -> r.rank)
                .thenComparing(r -> r.sortKey));
        List<Entry<T>> result = new ArrayList<>(matched.size());
        for (Ranked<T> item : matched) {
            result.add(item.entry);
        }
        return result;
    }

    private static <T> int matchRank(Entry<T> entry, String query, String[] tokens) {
        String name = entry.drawableName == null ? "" : entry.drawableName.toLowerCase(Locale.ROOT);
        List<String> aliases = entry.aliases == null ? Collections.emptyList() : entry.aliases;

        // Every whitespace-separated token must match either drawableName or at least one alias.
        for (String token : tokens) {
            if (token.isEmpty()) continue;
            if (!name.contains(token) && !anyAliasContains(aliases, token)) {
                return -1;
            }
        }

        if (name.equals(query) || anyAliasEquals(aliases, query)) return 0;
        if (name.startsWith(query) || anyAliasStartsWith(aliases, query)) return 1;
        if (name.contains(query) || anyAliasContains(aliases, query)) return 2;
        return 3;
    }

    private static boolean anyAliasEquals(List<String> aliases, String q) {
        for (String alias : aliases) {
            if (alias != null && alias.toLowerCase(Locale.ROOT).equals(q)) return true;
        }
        return false;
    }

    private static boolean anyAliasStartsWith(List<String> aliases, String q) {
        for (String alias : aliases) {
            if (alias != null && alias.toLowerCase(Locale.ROOT).startsWith(q)) return true;
        }
        return false;
    }

    private static boolean anyAliasContains(List<String> aliases, String q) {
        for (String alias : aliases) {
            if (alias != null && alias.toLowerCase(Locale.ROOT).contains(q)) return true;
        }
        return false;
    }

    private ChangeIconSearchFilter() {}
}
