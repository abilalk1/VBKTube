package com.vidownphone.app.engine;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;

/** Link formats Instagram hands out (copy link, share sheet, login wall) must map to the right post. */
public class InstagramUrlParsingTest {

    private static String sc(String url) {
        return SocialPlatformExtractor.extractInstagramShortcode(url);
    }

    @Test
    public void plainPostAndReelLinks() {
        assertEquals("C9abcDEF_1-", sc("https://www.instagram.com/p/C9abcDEF_1-/"));
        assertEquals("C9abcDEF_1-", sc("https://www.instagram.com/p/C9abcDEF_1-/?img_index=3&igsh=MTc4"));
        assertEquals("DAbc123xyz0", sc("https://www.instagram.com/reel/DAbc123xyz0/?utm_source=ig_web_copy_link"));
        assertEquals("DAbc123xyz0", sc("https://instagram.com/reels/DAbc123xyz0"));
        assertEquals("DAbc123xyz0", sc("https://m.instagram.com/tv/DAbc123xyz0/"));
    }

    @Test
    public void usernamePrefixedLinks() {
        assertEquals("C9abcDEF_1-", sc("https://www.instagram.com/some.user_1/p/C9abcDEF_1-/"));
        assertEquals("DAbc123xyz0", sc("https://www.instagram.com/some.user_1/reel/DAbc123xyz0/"));
    }

    @Test
    public void shortDomain() {
        assertEquals("C9abcDEF_1-", sc("https://instagr.am/p/C9abcDEF_1-/"));
    }

    @Test
    public void shareTokensAreNotShortcodes() {
        // Before the fix these returned the share token ("BAxyzTOKEN") as if it were the post code.
        assertNull(sc("https://www.instagram.com/share/p/BAxyzTOKEN/"));
        assertNull(sc("https://www.instagram.com/share/reel/BAxyzTOKEN/"));
        assertNull(sc("https://www.instagram.com/share/BAxyzTOKEN"));
    }

    @Test
    public void loginWallKeepsThePost() {
        assertEquals("C9abcDEF_1-", sc("https://www.instagram.com/accounts/login/?next=%2Fp%2FC9abcDEF_1-%2F%3Figsh%3Dabc"));
        assertEquals("DAbc123xyz0", sc("https://www.instagram.com/accounts/login/?next=https%3A%2F%2Fwww.instagram.com%2Freel%2FDAbc123xyz0%2F"));
        assertNull(sc("https://www.instagram.com/accounts/login/"));
    }

    @Test
    public void audioPagesAreNotPosts() {
        assertNull(sc("https://www.instagram.com/reels/audio/123456789/"));
    }

    @Test
    public void longPrivateShortcodeUsesRealPart() {
        String base = "C9abcDEF_1-";
        String longCode = base + "ABCDEFGHIJKLMNOPQRSTUVWXYZab"; // +28 chars
        assertEquals(SocialPlatformExtractor.shortcodeToMediaId(base),
                SocialPlatformExtractor.shortcodeToMediaId(longCode));
    }

    @Test
    public void knownShortcodeToMediaId() {
        // "B" = 1, "BA" = 64
        assertEquals("1", SocialPlatformExtractor.shortcodeToMediaId("B"));
        assertEquals("64", SocialPlatformExtractor.shortcodeToMediaId("BA"));
    }
}
