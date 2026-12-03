package com.yu4032.olaunchermod;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ChangeIconSearchFilterTest {
    private static ChangeIconSearchFilter.Entry<String> entry(String name, String... aliases) {
        return new ChangeIconSearchFilter.Entry<>(name, name, Arrays.asList(aliases));
    }

    @Test
    public void ranksExactThenPrefixThenSubstringMatches() {
        List<ChangeIconSearchFilter.Entry<String>> items = Arrays.asList(
                entry("my_wechat_alt"),
                entry("wechat_dark"),
                entry("wechat"),
                entry("bilibili", "tv.danmaku.bili", "哔哩哔哩")
        );

        List<ChangeIconSearchFilter.Entry<String>> result =
                ChangeIconSearchFilter.filter(items, "wechat");

        assertEquals(3, result.size());
        assertEquals("wechat", result.get(0).drawableName());
        assertEquals("wechat_dark", result.get(1).drawableName());
        assertEquals("my_wechat_alt", result.get(2).drawableName());
    }

    @Test
    public void matchesChineseAppLabelAndPackageNameAliases() {
        List<ChangeIconSearchFilter.Entry<String>> items = Arrays.asList(
                entry("ic_mm", "com.tencent.mm", "微信"),
                entry("ic_bili", "tv.danmaku.bili", "哔哩哔哩"),
                entry("ic_note", "com.coloros.note", "便签")
        );

        List<ChangeIconSearchFilter.Entry<String>> byChinese =
                ChangeIconSearchFilter.filter(items, "微信");
        assertEquals(1, byChinese.size());
        assertEquals("ic_mm", byChinese.get(0).drawableName());

        List<ChangeIconSearchFilter.Entry<String>> byPkg =
                ChangeIconSearchFilter.filter(items, "danmaku");
        assertEquals(1, byPkg.size());
        assertEquals("ic_bili", byPkg.get(0).drawableName());
    }

    @Test
    public void supportsMultiTokenSearchAcrossNameAndAliases() {
        List<ChangeIconSearchFilter.Entry<String>> items = Arrays.asList(
                entry("wechat_alt", "com.tencent.mm", "微信"),
                entry("wechat_main", "com.tencent.mm", "微信"),
                entry("qq_alt", "com.tencent.mobileqq", "QQ")
        );

        List<ChangeIconSearchFilter.Entry<String>> result =
                ChangeIconSearchFilter.filter(items, "微信 alt");
        assertEquals(1, result.size());
        assertEquals("wechat_alt", result.get(0).drawableName());
    }

    @Test
    public void emptyOrBlankQueryReturnsAllEntries() {
        List<ChangeIconSearchFilter.Entry<String>> items = Arrays.asList(
                entry("a"), entry("b")
        );
        assertEquals(2, ChangeIconSearchFilter.filter(items, "   ").size());
        assertTrue(ChangeIconSearchFilter.filter(Collections.emptyList(), "a").isEmpty());
    }
}
