package com.vidownphone.app.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import com.vidownphone.app.model.MediaFormatOption;

import java.util.Arrays;
import java.util.List;

import org.junit.Test;

public class RefreshedOptionTest {

    private static MediaFormatOption opt(String id, String label, String ext, boolean audio) {
        return new MediaFormatOption(id, label, "", ext, 0, audio, true);
    }

    @Test
    public void carouselSlideMatchesSameIndexOnly() {
        List<MediaFormatOption> fresh = Arrays.asList(
                opt("direct_url:https://n/1", "Kaydırma #1 • HD Fotoğraf (JPG)", "jpg", false),
                opt("direct_url:https://n/3", "Kaydırma #3 • HD Fotoğraf (JPG)", "jpg", false));
        MediaFormatOption m = DownloadService.pickRefreshedOption(fresh,
                "Kaydırma #3 • HD Fotoğraf (JPG)", "direct_url:https://old/3", false, "jpg");
        assertEquals("direct_url:https://n/3", m.getFormatId());
    }

    @Test
    public void missingSlideGivesUpInsteadOfPickingAnother() {
        List<MediaFormatOption> fresh = Arrays.asList(
                opt("direct_url:https://n/1", "Kaydırma #1 • HD Fotoğraf (JPG)", "jpg", false));
        assertNull(DownloadService.pickRefreshedOption(fresh,
                "Kaydırma #3 • HD Fotoğraf (JPG)", "direct_url:https://old/3", false, "jpg"));
    }

    @Test
    public void prefersSameLabelAndPrefix() {
        List<MediaFormatOption> fresh = Arrays.asList(
                opt("newpipe_mux:a|b", "HD Video", "mp4", false),
                opt("direct_url:https://n/v", "HD Video", "mp4", false));
        MediaFormatOption m = DownloadService.pickRefreshedOption(fresh,
                "HD Video", "direct_url:https://old", false, "mp4");
        assertEquals("direct_url:https://n/v", m.getFormatId());
    }

    @Test
    public void sameLabelDifferentPrefixAccepted() {
        List<MediaFormatOption> fresh = Arrays.asList(
                opt("newpipe_mux:a|b", "HD Video", "mp4", false));
        MediaFormatOption m = DownloadService.pickRefreshedOption(fresh,
                "HD Video", "direct_url:https://old", false, "mp4");
        assertEquals("newpipe_mux:a|b", m.getFormatId());
    }

    @Test
    public void nonCarouselFallsBackToKind() {
        List<MediaFormatOption> fresh = Arrays.asList(
                opt("direct_url:https://n/a", "Ses", "m4a", true),
                opt("direct_url:https://n/img", "Foto", "jpg", false),
                opt("direct_url:https://n/v", "Video 720p", "mp4", false));
        MediaFormatOption m = DownloadService.pickRefreshedOption(fresh,
                "Video 1080p", "direct_url:https://old", false, "mp4");
        assertEquals("direct_url:https://n/v", m.getFormatId());
    }

    @Test
    public void nullOptionsGiveNull() {
        assertNull(DownloadService.pickRefreshedOption(null, "x", "direct_url:a", false, "mp4"));
    }
}
